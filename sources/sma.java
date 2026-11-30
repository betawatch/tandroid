// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final class sma {
    public final tma a;

    public sma(Context context, ShortcutInfo shortcutInfo) {
        z88[] z88VarArr;
        String string;
        tma tmaVar = new tma();
        this.a = tmaVar;
        tmaVar.a = context;
        tmaVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        tmaVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        tmaVar.d = shortcutInfo.getActivity();
        tmaVar.e = shortcutInfo.getShortLabel();
        tmaVar.f = shortcutInfo.getLongLabel();
        tmaVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        tmaVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        df6 df6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            z88VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            z88VarArr = new z88[i];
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
                z88 z88Var = new z88();
                z88Var.a = string2;
                z88Var.b = null;
                z88Var.c = string3;
                z88Var.d = string4;
                z88Var.e = z;
                z88Var.f = z2;
                z88VarArr[i2] = z88Var;
                i2 = i3;
            }
        }
        tmaVar.i = z88VarArr;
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
        tma tmaVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                df6Var = new df6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            cze.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                kr5.i("id cannot be empty");
                throw null;
            }
            df6Var = new df6(id);
        }
        tmaVar2.k = df6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final tma a() {
        tma tmaVar = this.a;
        if (TextUtils.isEmpty(tmaVar.e)) {
            kr5.i("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = tmaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return tmaVar;
        }
        kr5.i("Shortcut must have an intent");
        return null;
    }
}
