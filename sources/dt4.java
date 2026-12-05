// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final class dt4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public tu4 c;
    public final /* synthetic */ lt4 d;

    public dt4(lt4 lt4Var) {
        this.d = lt4Var;
    }

    public final void a() {
        boolean K = lt4.K(3);
        lt4 lt4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + lt4Var);
        }
        if (lt4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + lt4Var.h);
        }
        ie0 ie0Var = lt4Var.h;
        if (ie0Var != null) {
            ie0Var.r = false;
            ie0Var.d();
            ie0 ie0Var2 = lt4Var.h;
            qk4 qk4Var = new qk4(lt4Var, (byte) 10);
            ArrayList arrayList = ie0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                ie0Var2.p = arrayList;
            }
            arrayList.add(qk4Var);
            lt4Var.h.e(false, true);
            lt4Var.i = true;
            lt4Var.A(true);
            lt4Var.E();
            lt4Var.i = false;
            lt4Var.h = null;
        }
    }
}
