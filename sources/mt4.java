// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final class mt4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public dv4 c;
    public final /* synthetic */ ut4 d;

    public mt4(ut4 ut4Var) {
        this.d = ut4Var;
    }

    public final void a() {
        boolean K = ut4.K(3);
        ut4 ut4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + ut4Var);
        }
        if (ut4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + ut4Var.h);
        }
        se0 se0Var = ut4Var.h;
        if (se0Var != null) {
            se0Var.r = false;
            se0Var.d();
            se0 se0Var2 = ut4Var.h;
            ok4 ok4Var = new ok4(ut4Var, (byte) 12);
            ArrayList arrayList = se0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                se0Var2.p = arrayList;
            }
            arrayList.add(ok4Var);
            ut4Var.h.e(false, true);
            ut4Var.i = true;
            ut4Var.A(true);
            ut4Var.E();
            ut4Var.i = false;
            ut4Var.h = null;
        }
    }
}
