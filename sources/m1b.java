// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final class m1b {
    public final n1b a;

    public m1b(Context context, ShortcutInfo shortcutInfo) {
        km8[] km8VarArr;
        String string;
        n1b n1bVar = new n1b();
        this.a = n1bVar;
        n1bVar.a = context;
        n1bVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        n1bVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        n1bVar.d = shortcutInfo.getActivity();
        n1bVar.e = shortcutInfo.getShortLabel();
        n1bVar.f = shortcutInfo.getLongLabel();
        n1bVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        n1bVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        aq6 aq6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            km8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            km8VarArr = new km8[i];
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
                km8 km8Var = new km8();
                km8Var.a = string2;
                km8Var.b = null;
                km8Var.c = string3;
                km8Var.d = string4;
                km8Var.e = z;
                km8Var.f = z2;
                km8VarArr[i2] = km8Var;
                i2 = i3;
            }
        }
        n1bVar.i = km8VarArr;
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
        n1b n1bVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                aq6Var = new aq6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            rif.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                nn6.k("id cannot be empty");
                throw null;
            }
            aq6Var = new aq6(id);
        }
        n1bVar2.k = aq6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final n1b a() {
        n1b n1bVar = this.a;
        if (TextUtils.isEmpty(n1bVar.e)) {
            nn6.k("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = n1bVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return n1bVar;
        }
        nn6.k("Shortcut must have an intent");
        return null;
    }
}
