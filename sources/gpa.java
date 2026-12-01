// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final class gpa {
    public final hpa a;

    public gpa(Context context, ShortcutInfo shortcutInfo) {
        kb8[] kb8VarArr;
        String string;
        hpa hpaVar = new hpa();
        this.a = hpaVar;
        hpaVar.a = context;
        hpaVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        hpaVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        hpaVar.d = shortcutInfo.getActivity();
        hpaVar.e = shortcutInfo.getShortLabel();
        hpaVar.f = shortcutInfo.getLongLabel();
        hpaVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        hpaVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        gh6 gh6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            kb8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            kb8VarArr = new kb8[i];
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
                kb8 kb8Var = new kb8();
                kb8Var.a = string2;
                kb8Var.b = null;
                kb8Var.c = string3;
                kb8Var.d = string4;
                kb8Var.e = z;
                kb8Var.f = z2;
                kb8VarArr[i2] = kb8Var;
                i2 = i3;
            }
        }
        hpaVar.i = kb8VarArr;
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
        hpa hpaVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                gh6Var = new gh6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            b2f.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                ue6.j("id cannot be empty");
                throw null;
            }
            gh6Var = new gh6(id);
        }
        hpaVar2.k = gh6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final hpa a() {
        hpa hpaVar = this.a;
        if (TextUtils.isEmpty(hpaVar.e)) {
            ue6.j("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = hpaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return hpaVar;
        }
        ue6.j("Shortcut must have an intent");
        return null;
    }
}
