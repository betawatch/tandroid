// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final class a3b {
    public final b3b a;

    public a3b(Context context, ShortcutInfo shortcutInfo) {
        wn8[] wn8VarArr;
        String string;
        b3b b3bVar = new b3b();
        this.a = b3bVar;
        b3bVar.a = context;
        b3bVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        b3bVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        b3bVar.d = shortcutInfo.getActivity();
        b3bVar.e = shortcutInfo.getShortLabel();
        b3bVar.f = shortcutInfo.getLongLabel();
        b3bVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        b3bVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        jr6 jr6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            wn8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            wn8VarArr = new wn8[i];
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
                wn8 wn8Var = new wn8();
                wn8Var.a = string2;
                wn8Var.b = null;
                wn8Var.c = string3;
                wn8Var.d = string4;
                wn8Var.e = z;
                wn8Var.f = z2;
                wn8VarArr[i2] = wn8Var;
                i2 = i3;
            }
        }
        b3bVar.i = wn8VarArr;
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
        b3b b3bVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                jr6Var = new jr6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            elf.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                wo6.j("id cannot be empty");
                throw null;
            }
            jr6Var = new jr6(id);
        }
        b3bVar2.k = jr6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final b3b a() {
        b3b b3bVar = this.a;
        if (TextUtils.isEmpty(b3bVar.e)) {
            wo6.j("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = b3bVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return b3bVar;
        }
        wo6.j("Shortcut must have an intent");
        return null;
    }
}
