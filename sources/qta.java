// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final class qta {
    public final rta a;

    public qta(Context context, ShortcutInfo shortcutInfo) {
        rf8[] rf8VarArr;
        String string;
        rta rtaVar = new rta();
        this.a = rtaVar;
        rtaVar.a = context;
        rtaVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        rtaVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        rtaVar.d = shortcutInfo.getActivity();
        rtaVar.e = shortcutInfo.getShortLabel();
        rtaVar.f = shortcutInfo.getLongLabel();
        rtaVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        rtaVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        sk6 sk6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            rf8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            rf8VarArr = new rf8[i];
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
                rf8 rf8Var = new rf8();
                rf8Var.a = string2;
                rf8Var.b = null;
                rf8Var.c = string3;
                rf8Var.d = string4;
                rf8Var.e = z;
                rf8Var.f = z2;
                rf8VarArr[i2] = rf8Var;
                i2 = i3;
            }
        }
        rtaVar.i = rf8VarArr;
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
        rta rtaVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                sk6Var = new sk6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            x7f.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                gi6.j("id cannot be empty");
                throw null;
            }
            sk6Var = new sk6(id);
        }
        rtaVar2.k = sk6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final rta a() {
        rta rtaVar = this.a;
        if (TextUtils.isEmpty(rtaVar.e)) {
            gi6.j("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = rtaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return rtaVar;
        }
        gi6.j("Shortcut must have an intent");
        return null;
    }
}
