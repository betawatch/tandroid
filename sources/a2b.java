// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final class a2b {
    public final b2b a;

    public a2b(Context context, ShortcutInfo shortcutInfo) {
        wm8[] wm8VarArr;
        String string;
        b2b b2bVar = new b2b();
        this.a = b2bVar;
        b2bVar.a = context;
        b2bVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        b2bVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        b2bVar.d = shortcutInfo.getActivity();
        b2bVar.e = shortcutInfo.getShortLabel();
        b2bVar.f = shortcutInfo.getLongLabel();
        b2bVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        b2bVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        gr6 gr6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            wm8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            wm8VarArr = new wm8[i];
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
                wm8 wm8Var = new wm8();
                wm8Var.a = string2;
                wm8Var.b = null;
                wm8Var.c = string3;
                wm8Var.d = string4;
                wm8Var.e = z;
                wm8Var.f = z2;
                wm8VarArr[i2] = wm8Var;
                i2 = i3;
            }
        }
        b2bVar.i = wm8VarArr;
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
        b2b b2bVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                gr6Var = new gr6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            wjf.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                to6.k("id cannot be empty");
                throw null;
            }
            gr6Var = new gr6(id);
        }
        b2bVar2.k = gr6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final b2b a() {
        b2b b2bVar = this.a;
        if (TextUtils.isEmpty(b2bVar.e)) {
            to6.k("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = b2bVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return b2bVar;
        }
        to6.k("Shortcut must have an intent");
        return null;
    }
}
