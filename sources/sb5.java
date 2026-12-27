// default package

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Scope;
import java.util.Iterator;
import java.util.Set;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public abstract class sb5 extends aj0 {
    public final Set E;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sb5(int i, tl4 tl4Var, yb5 yb5Var, zb5 zb5Var, Context context, Looper looper) {
        super(context, looper, r5, i, new g9a((Object) yb5Var, (byte) 18), new tee((Object) zb5Var, (byte) 4), (String) tl4Var.e);
        clh clhVar;
        synchronized (clh.g) {
            clh clhVar2 = clh.h;
            if (clhVar2 == null) {
                clhVar2 = new clh(context.getApplicationContext(), context.getMainLooper());
                clh.h = clhVar2;
            }
            clhVar = clhVar2;
        }
        Object obj = wb5.d;
        g4h.h(yb5Var);
        g4h.h(zb5Var);
        Set set = (Set) tl4Var.c;
        Iterator it = set.iterator();
        while (it.hasNext()) {
            if (!set.contains((Scope) it.next())) {
                dld.b("Expanding scopes is not permitted, use implied scopes instead");
                throw null;
            }
        }
        this.E = set;
    }
}
