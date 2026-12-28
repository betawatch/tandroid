// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final class ura {
    public final vra a;

    public ura(Context context, ShortcutInfo shortcutInfo) {
        of8[] of8VarArr;
        String string;
        vra vraVar = new vra();
        this.a = vraVar;
        vraVar.a = context;
        vraVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        vraVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        vraVar.d = shortcutInfo.getActivity();
        vraVar.e = shortcutInfo.getShortLabel();
        vraVar.f = shortcutInfo.getLongLabel();
        vraVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        vraVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        vk6 vk6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            of8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            of8VarArr = new of8[i];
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
                of8 of8Var = new of8();
                of8Var.a = string2;
                of8Var.b = null;
                of8Var.c = string3;
                of8Var.d = string4;
                of8Var.e = z;
                of8Var.f = z2;
                of8VarArr[i2] = of8Var;
                i2 = i3;
            }
        }
        vraVar.i = of8VarArr;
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
        vra vraVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                vk6Var = new vk6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            kvh.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                ji6.l("id cannot be empty");
                throw null;
            }
            vk6Var = new vk6(id);
        }
        vraVar2.k = vk6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final vra a() {
        vra vraVar = this.a;
        if (TextUtils.isEmpty(vraVar.e)) {
            ji6.l("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = vraVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return vraVar;
        }
        ji6.l("Shortcut must have an intent");
        return null;
    }
}
