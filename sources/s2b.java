// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class s2b {
    public final t2b a;

    public s2b(Context context, ShortcutInfo shortcutInfo) {
        sn8[] sn8VarArr;
        String string;
        t2b t2bVar = new t2b();
        this.a = t2bVar;
        t2bVar.a = context;
        t2bVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        t2bVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        t2bVar.d = shortcutInfo.getActivity();
        t2bVar.e = shortcutInfo.getShortLabel();
        t2bVar.f = shortcutInfo.getLongLabel();
        t2bVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        t2bVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        cr6 cr6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            sn8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            sn8VarArr = new sn8[i];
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
                sn8 sn8Var = new sn8();
                sn8Var.a = string2;
                sn8Var.b = null;
                sn8Var.c = string3;
                sn8Var.d = string4;
                sn8Var.e = z;
                sn8Var.f = z2;
                sn8VarArr[i2] = sn8Var;
                i2 = i3;
            }
        }
        t2bVar.i = sn8VarArr;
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
        t2b t2bVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                cr6Var = new cr6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            l4h.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                po6.j("id cannot be empty");
                throw null;
            }
            cr6Var = new cr6(id);
        }
        t2bVar2.k = cr6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final t2b a() {
        t2b t2bVar = this.a;
        if (TextUtils.isEmpty(t2bVar.e)) {
            po6.j("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = t2bVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return t2bVar;
        }
        po6.j("Shortcut must have an intent");
        return null;
    }
}
