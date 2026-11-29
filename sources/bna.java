// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final class bna {
    public final cna a;

    public bna(Context context, ShortcutInfo shortcutInfo) {
        k98[] k98VarArr;
        String string;
        cna cnaVar = new cna();
        this.a = cnaVar;
        cnaVar.a = context;
        cnaVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        cnaVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        cnaVar.d = shortcutInfo.getActivity();
        cnaVar.e = shortcutInfo.getShortLabel();
        cnaVar.f = shortcutInfo.getLongLabel();
        cnaVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        cnaVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        yf6 yf6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            k98VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            k98VarArr = new k98[i];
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
                k98 k98Var = new k98();
                k98Var.a = string2;
                k98Var.b = null;
                k98Var.c = string3;
                k98Var.d = string4;
                k98Var.e = z;
                k98Var.f = z2;
                k98VarArr[i2] = k98Var;
                i2 = i3;
            }
        }
        cnaVar.i = k98VarArr;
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
        cna cnaVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                yf6Var = new yf6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            oze.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                no5.i("id cannot be empty");
                throw null;
            }
            yf6Var = new yf6(id);
        }
        cnaVar2.k = yf6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final cna a() {
        cna cnaVar = this.a;
        if (TextUtils.isEmpty(cnaVar.e)) {
            no5.i("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = cnaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return cnaVar;
        }
        no5.i("Shortcut must have an intent");
        return null;
    }
}
