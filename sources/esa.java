// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final class esa {
    public final fsa a;

    public esa(Context context, ShortcutInfo shortcutInfo) {
        me8[] me8VarArr;
        String string;
        fsa fsaVar = new fsa();
        this.a = fsaVar;
        fsaVar.a = context;
        fsaVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        fsaVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        fsaVar.d = shortcutInfo.getActivity();
        fsaVar.e = shortcutInfo.getShortLabel();
        fsaVar.f = shortcutInfo.getLongLabel();
        fsaVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        fsaVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        uj6 uj6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            me8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            me8VarArr = new me8[i];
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
                me8 me8Var = new me8();
                me8Var.a = string2;
                me8Var.b = null;
                me8Var.c = string3;
                me8Var.d = string4;
                me8Var.e = z;
                me8Var.f = z2;
                me8VarArr[i2] = me8Var;
                i2 = i3;
            }
        }
        fsaVar.i = me8VarArr;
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
        fsa fsaVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                uj6Var = new uj6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            i5f.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                ih6.i("id cannot be empty");
                throw null;
            }
            uj6Var = new uj6(id);
        }
        fsaVar2.k = uj6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final fsa a() {
        fsa fsaVar = this.a;
        if (TextUtils.isEmpty(fsaVar.e)) {
            ih6.i("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = fsaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return fsaVar;
        }
        ih6.i("Shortcut must have an intent");
        return null;
    }
}
