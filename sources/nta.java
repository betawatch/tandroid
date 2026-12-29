// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final class nta {
    public final ota a;

    public nta(Context context, ShortcutInfo shortcutInfo) {
        gh8[] gh8VarArr;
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
        ql6 ql6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            gh8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            gh8VarArr = new gh8[i];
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
                gh8 gh8Var = new gh8();
                gh8Var.a = string2;
                gh8Var.b = null;
                gh8Var.c = string3;
                gh8Var.d = string4;
                gh8Var.e = z;
                gh8Var.f = z2;
                gh8VarArr[i2] = gh8Var;
                i2 = i3;
            }
        }
        otaVar.i = gh8VarArr;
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
                ql6Var = new ql6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            azh.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                ej6.j("id cannot be empty");
                throw null;
            }
            ql6Var = new ql6(id);
        }
        otaVar2.k = ql6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final ota a() {
        ota otaVar = this.a;
        if (TextUtils.isEmpty(otaVar.e)) {
            ej6.j("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = otaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return otaVar;
        }
        ej6.j("Shortcut must have an intent");
        return null;
    }
}
