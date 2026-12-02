// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public final class hpa {
    public final ipa a;

    public hpa(Context context, ShortcutInfo shortcutInfo) {
        lb8[] lb8VarArr;
        String string;
        ipa ipaVar = new ipa();
        this.a = ipaVar;
        ipaVar.a = context;
        ipaVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        ipaVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        ipaVar.d = shortcutInfo.getActivity();
        ipaVar.e = shortcutInfo.getShortLabel();
        ipaVar.f = shortcutInfo.getLongLabel();
        ipaVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        ipaVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        fh6 fh6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            lb8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            lb8VarArr = new lb8[i];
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
                lb8 lb8Var = new lb8();
                lb8Var.a = string2;
                lb8Var.b = null;
                lb8Var.c = string3;
                lb8Var.d = string4;
                lb8Var.e = z;
                lb8Var.f = z2;
                lb8VarArr[i2] = lb8Var;
                i2 = i3;
            }
        }
        ipaVar.i = lb8VarArr;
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
        ipa ipaVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                fh6Var = new fh6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            c2f.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                te6.i("id cannot be empty");
                throw null;
            }
            fh6Var = new fh6(id);
        }
        ipaVar2.k = fh6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final ipa a() {
        ipa ipaVar = this.a;
        if (TextUtils.isEmpty(ipaVar.e)) {
            te6.i("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = ipaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return ipaVar;
        }
        te6.i("Shortcut must have an intent");
        return null;
    }
}
