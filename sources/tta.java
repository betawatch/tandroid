// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final class tta {
    public final uta a;

    public tta(Context context, ShortcutInfo shortcutInfo) {
        uf8[] uf8VarArr;
        String string;
        uta utaVar = new uta();
        this.a = utaVar;
        utaVar.a = context;
        utaVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        utaVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        utaVar.d = shortcutInfo.getActivity();
        utaVar.e = shortcutInfo.getShortLabel();
        utaVar.f = shortcutInfo.getLongLabel();
        utaVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        utaVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        vk6 vk6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            uf8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            uf8VarArr = new uf8[i];
            int i2 = 0;
            while (i2 < i) {
                StringBuilder sb = new StringBuilder("extraPerson_");
                int i3 = i2 + 1;
                sb.append(i3);
                PersistableBundle persistableBundle = extras.getPersistableBundle(sb.toString());
                String string2 = persistableBundle.getString("name");
                String string3 = persistableBundle.getString("uri");
                String string4 = persistableBundle.getString("key");
                boolean z = persistableBundle.getBoolean("isBot");
                boolean z2 = persistableBundle.getBoolean("isImportant");
                uf8 uf8Var = new uf8();
                uf8Var.a = string2;
                uf8Var.b = null;
                uf8Var.c = string3;
                uf8Var.d = string4;
                uf8Var.e = z;
                uf8Var.f = z2;
                uf8VarArr[i2] = uf8Var;
                i2 = i3;
            }
        }
        utaVar.i = uf8VarArr;
        shortcutInfo.getUserHandle();
        shortcutInfo.getLastChangedTimestamp();
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 30) {
            shortcutInfo.isCached();
        }
        shortcutInfo.isDynamic();
        shortcutInfo.isPinned();
        shortcutInfo.isDeclaredInManifest();
        shortcutInfo.isImmutable();
        shortcutInfo.isEnabled();
        shortcutInfo.hasKeyFieldsOnly();
        uta utaVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                vk6Var = new vk6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            b8f.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                ji6.j("id cannot be empty");
                throw null;
            }
            vk6Var = new vk6(id);
        }
        utaVar2.k = vk6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final uta a() {
        uta utaVar = this.a;
        if (TextUtils.isEmpty(utaVar.e)) {
            ji6.j("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = utaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return utaVar;
        }
        ji6.j("Shortcut must have an intent");
        return null;
    }
}
