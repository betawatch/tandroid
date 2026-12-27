// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class t1b {
    public final u1b a;

    public t1b(Context context, ShortcutInfo shortcutInfo) {
        sm8[] sm8VarArr;
        String string;
        u1b u1bVar = new u1b();
        this.a = u1bVar;
        u1bVar.a = context;
        u1bVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        u1bVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        u1bVar.d = shortcutInfo.getActivity();
        u1bVar.e = shortcutInfo.getShortLabel();
        u1bVar.f = shortcutInfo.getLongLabel();
        u1bVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        u1bVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        ar6 ar6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            sm8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            sm8VarArr = new sm8[i];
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
                sm8 sm8Var = new sm8();
                sm8Var.a = string2;
                sm8Var.b = null;
                sm8Var.c = string3;
                sm8Var.d = string4;
                sm8Var.e = z;
                sm8Var.f = z2;
                sm8VarArr[i2] = sm8Var;
                i2 = i3;
            }
        }
        u1bVar.i = sm8VarArr;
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
        u1b u1bVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                ar6Var = new ar6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            b3h.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                no6.j("id cannot be empty");
                throw null;
            }
            ar6Var = new ar6(id);
        }
        u1bVar2.k = ar6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final u1b a() {
        u1b u1bVar = this.a;
        if (TextUtils.isEmpty(u1bVar.e)) {
            no6.j("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = u1bVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return u1bVar;
        }
        no6.j("Shortcut must have an intent");
        return null;
    }
}
