// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dra {
    public final era a;

    public dra(Context context, ShortcutInfo shortcutInfo) {
        jd8[] jd8VarArr;
        String string;
        era eraVar = new era();
        this.a = eraVar;
        eraVar.a = context;
        eraVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        eraVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        eraVar.d = shortcutInfo.getActivity();
        eraVar.e = shortcutInfo.getShortLabel();
        eraVar.f = shortcutInfo.getLongLabel();
        eraVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        eraVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        li6 li6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            jd8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            jd8VarArr = new jd8[i];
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
                jd8 jd8Var = new jd8();
                jd8Var.a = string2;
                jd8Var.b = null;
                jd8Var.c = string3;
                jd8Var.d = string4;
                jd8Var.e = z;
                jd8Var.f = z2;
                jd8VarArr[i2] = jd8Var;
                i2 = i3;
            }
        }
        eraVar.i = jd8VarArr;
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
        era eraVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                li6Var = new li6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            s4f.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                zf6.i("id cannot be empty");
                throw null;
            }
            li6Var = new li6(id);
        }
        eraVar2.k = li6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final era a() {
        era eraVar = this.a;
        if (TextUtils.isEmpty(eraVar.e)) {
            zf6.i("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = eraVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return eraVar;
        }
        zf6.i("Shortcut must have an intent");
        return null;
    }
}
