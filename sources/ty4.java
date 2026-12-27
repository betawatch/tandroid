// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final class ty4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public u05 c;
    public final /* synthetic */ bz4 d;

    public ty4(bz4 bz4Var) {
        this.d = bz4Var;
    }

    public final void a() {
        boolean K = bz4.K(3);
        bz4 bz4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + bz4Var);
        }
        if (bz4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + bz4Var.h);
        }
        cg0 cg0Var = bz4Var.h;
        if (cg0Var != null) {
            cg0Var.r = false;
            cg0Var.d();
            cg0 cg0Var2 = bz4Var.h;
            bp4 bp4Var = new bp4(bz4Var, (byte) 13);
            ArrayList arrayList = cg0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                cg0Var2.p = arrayList;
            }
            arrayList.add(bp4Var);
            bz4Var.h.e(false, true);
            bz4Var.i = true;
            bz4Var.A(true);
            bz4Var.E();
            bz4Var.i = false;
            bz4Var.h = null;
        }
    }
}
