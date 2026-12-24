// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final class kva {
    public final lva a;

    public kva(Context context, ShortcutInfo shortcutInfo) {
        ih8[] ih8VarArr;
        String string;
        lva lvaVar = new lva();
        this.a = lvaVar;
        lvaVar.a = context;
        lvaVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        lvaVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        lvaVar.d = shortcutInfo.getActivity();
        lvaVar.e = shortcutInfo.getShortLabel();
        lvaVar.f = shortcutInfo.getLongLabel();
        lvaVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        lvaVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        hl6 hl6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            ih8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            ih8VarArr = new ih8[i];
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
                ih8 ih8Var = new ih8();
                ih8Var.a = string2;
                ih8Var.b = null;
                ih8Var.c = string3;
                ih8Var.d = string4;
                ih8Var.e = z;
                ih8Var.f = z2;
                ih8VarArr[i2] = ih8Var;
                i2 = i3;
            }
        }
        lvaVar.i = ih8VarArr;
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
        lva lvaVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                hl6Var = new hl6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            xaf.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                vi6.i("id cannot be empty");
                throw null;
            }
            hl6Var = new hl6(id);
        }
        lvaVar2.k = hl6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final lva a() {
        lva lvaVar = this.a;
        if (TextUtils.isEmpty(lvaVar.e)) {
            vi6.i("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = lvaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return lvaVar;
        }
        vi6.i("Shortcut must have an intent");
        return null;
    }
}
