// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final class nta {
    public final ota a;

    public nta(Context context, ShortcutInfo shortcutInfo) {
        of8[] of8VarArr;
        String string;
        ota otaVar = new ota();
        this.a = otaVar;
        otaVar.a = context;
        otaVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        otaVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        otaVar.d = shortcutInfo.getActivity();
        otaVar.e = shortcutInfo.getShortLabel();
        otaVar.f = shortcutInfo.getLongLabel();
        otaVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        otaVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        qk6 qk6Var = null;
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
        otaVar.i = of8VarArr;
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
        ota otaVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                qk6Var = new qk6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            n7f.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                ei6.j("id cannot be empty");
                throw null;
            }
            qk6Var = new qk6(id);
        }
        otaVar2.k = qk6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final ota a() {
        ota otaVar = this.a;
        if (TextUtils.isEmpty(otaVar.e)) {
            ei6.j("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = otaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return otaVar;
        }
        ei6.j("Shortcut must have an intent");
        return null;
    }
}
