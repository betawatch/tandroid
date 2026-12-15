// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final class rta {
    public final sta a;

    public rta(Context context, ShortcutInfo shortcutInfo) {
        sf8[] sf8VarArr;
        String string;
        sta staVar = new sta();
        this.a = staVar;
        staVar.a = context;
        staVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        staVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        staVar.d = shortcutInfo.getActivity();
        staVar.e = shortcutInfo.getShortLabel();
        staVar.f = shortcutInfo.getLongLabel();
        staVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        staVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        tk6 tk6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            sf8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            sf8VarArr = new sf8[i];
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
                sf8 sf8Var = new sf8();
                sf8Var.a = string2;
                sf8Var.b = null;
                sf8Var.c = string3;
                sf8Var.d = string4;
                sf8Var.e = z;
                sf8Var.f = z2;
                sf8VarArr[i2] = sf8Var;
                i2 = i3;
            }
        }
        staVar.i = sf8VarArr;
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
        sta staVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                tk6Var = new tk6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            z7f.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                hi6.j("id cannot be empty");
                throw null;
            }
            tk6Var = new tk6(id);
        }
        staVar2.k = tk6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final sta a() {
        sta staVar = this.a;
        if (TextUtils.isEmpty(staVar.e)) {
            hi6.j("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = staVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return staVar;
        }
        hi6.j("Shortcut must have an intent");
        return null;
    }
}
