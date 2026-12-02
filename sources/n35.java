// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public abstract class n35 extends fh0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n35(int i, zf4 zf4Var, u35 u35Var, v35 v35Var, Context context, Looper looper) {
        super(context, looper, r5, i, new gw8((Object) u35Var, (byte) 25), new v59(v35Var, (byte) 22), (String) zf4Var.e);
        skf skfVar;
        synchronized (skf.g) {
            skf skfVar2 = skf.h;
            if (skfVar2 == null) {
                skfVar2 = new skf(context.getApplicationContext(), context.getMainLooper());
                skf.h = skfVar2;
            }
            skfVar = skfVar2;
        }
        Object obj = s35.d;
        v2f.h(u35Var);
        v2f.h(v35Var);
        Set set = (Set) zf4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                knb.g("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
