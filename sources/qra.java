// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final class qra {
    public final rra a;

    public qra(Context context, ShortcutInfo shortcutInfo) {
        qd8[] qd8VarArr;
        String string;
        rra rraVar = new rra();
        this.a = rraVar;
        rraVar.a = context;
        rraVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        rraVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        rraVar.d = shortcutInfo.getActivity();
        rraVar.e = shortcutInfo.getShortLabel();
        rraVar.f = shortcutInfo.getLongLabel();
        rraVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        rraVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        qi6 qi6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            qd8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            qd8VarArr = new qd8[i];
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
                qd8 qd8Var = new qd8();
                qd8Var.a = string2;
                qd8Var.b = null;
                qd8Var.c = string3;
                qd8Var.d = string4;
                qd8Var.e = z;
                qd8Var.f = z2;
                qd8VarArr[i2] = qd8Var;
                i2 = i3;
            }
        }
        rraVar.i = qd8VarArr;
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
        rra rraVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                qi6Var = new qi6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            w4f.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                eg6.i("id cannot be empty");
                throw null;
            }
            qi6Var = new qi6(id);
        }
        rraVar2.k = qi6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final rra a() {
        rra rraVar = this.a;
        if (TextUtils.isEmpty(rraVar.e)) {
            eg6.i("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = rraVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return rraVar;
        }
        eg6.i("Shortcut must have an intent");
        return null;
    }
}
