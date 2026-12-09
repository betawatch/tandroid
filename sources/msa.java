// default package

import android.content.Context;
import android.content.Intent;
import android.content.LocusId;
import android.content.pm.ShortcutInfo;
import android.os.Build;
import android.os.PersistableBundle;
import android.text.TextUtils;
import java.util.Arrays;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class msa {
    public final nsa a;

    public msa(Context context, ShortcutInfo shortcutInfo) {
        ve8[] ve8VarArr;
        String string;
        nsa nsaVar = new nsa();
        this.a = nsaVar;
        nsaVar.a = context;
        nsaVar.b = shortcutInfo.getId();
        shortcutInfo.getPackage();
        Intent[] intents = shortcutInfo.getIntents();
        nsaVar.c = (Intent[]) Arrays.copyOf(intents, intents.length);
        nsaVar.d = shortcutInfo.getActivity();
        nsaVar.e = shortcutInfo.getShortLabel();
        nsaVar.f = shortcutInfo.getLongLabel();
        nsaVar.g = shortcutInfo.getDisabledMessage();
        if (Build.VERSION.SDK_INT >= 28) {
            shortcutInfo.getDisabledReason();
        } else {
            shortcutInfo.isEnabled();
        }
        nsaVar.j = shortcutInfo.getCategories();
        PersistableBundle extras = shortcutInfo.getExtras();
        vj6 vj6Var = null;
        if (extras == null || !extras.containsKey("extraPersonCount")) {
            ve8VarArr = null;
        } else {
            int i = extras.getInt("extraPersonCount");
            ve8VarArr = new ve8[i];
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
                ve8 ve8Var = new ve8();
                ve8Var.a = string2;
                ve8Var.b = null;
                ve8Var.c = string3;
                ve8Var.d = string4;
                ve8Var.e = z;
                ve8Var.f = z2;
                ve8VarArr[i2] = ve8Var;
                i2 = i3;
            }
        }
        nsaVar.i = ve8VarArr;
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
        nsa nsaVar2 = this.a;
        if (i4 < 29) {
            PersistableBundle extras2 = shortcutInfo.getExtras();
            if (extras2 != null && (string = extras2.getString("extraLocusId")) != null) {
                vj6Var = new vj6(string);
            }
        } else if (shortcutInfo.getLocusId() != null) {
            LocusId locusId = shortcutInfo.getLocusId();
            r5f.a(locusId, "locusId cannot be null");
            String id = locusId.getId();
            if (TextUtils.isEmpty(id)) {
                jh6.j("id cannot be empty");
                throw null;
            }
            vj6Var = new vj6(id);
        }
        nsaVar2.k = vj6Var;
        this.a.m = shortcutInfo.getRank();
        this.a.n = shortcutInfo.getExtras();
    }

    public final nsa a() {
        nsa nsaVar = this.a;
        if (TextUtils.isEmpty(nsaVar.e)) {
            jh6.j("Shortcut must have a non-empty label");
            return null;
        }
        Intent[] intentArr = nsaVar.c;
        if (intentArr != null && intentArr.length != 0) {
            return nsaVar;
        }
        jh6.j("Shortcut must have an intent");
        return null;
    }
}
