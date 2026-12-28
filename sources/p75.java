// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class p75 extends hi0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p75(int i, ai4 ai4Var, w75 w75Var, x75 x75Var, Context context, Looper looper) {
        super(context, looper, r5, i, new vrf((Object) w75Var, (byte) 3), new x6b((Object) x75Var, (byte) 12), (String) ai4Var.e);
        kbi kbiVar;
        synchronized (kbi.g) {
            kbi kbiVar2 = kbi.h;
            if (kbiVar2 == null) {
                kbiVar2 = new kbi(context.getApplicationContext(), context.getMainLooper());
                kbi.h = kbiVar2;
            }
            kbiVar = kbiVar2;
        }
        Object obj = u75.d;
        dvh.h(w75Var);
        dvh.h(x75Var);
        Set set = (Set) ai4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                vce.b("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
