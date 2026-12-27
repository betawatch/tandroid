// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final class sy4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public t05 c;
    public final /* synthetic */ az4 d;

    public sy4(az4 az4Var) {
        this.d = az4Var;
    }

    public final void a() {
        boolean K = az4.K(3);
        az4 az4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + az4Var);
        }
        if (az4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + az4Var.h);
        }
        cg0 cg0Var = az4Var.h;
        if (cg0Var != null) {
            cg0Var.r = false;
            cg0Var.d();
            cg0 cg0Var2 = az4Var.h;
            ap4 ap4Var = new ap4(az4Var, (byte) 13);
            ArrayList arrayList = cg0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                cg0Var2.p = arrayList;
            }
            arrayList.add(ap4Var);
            az4Var.h.e(false, true);
            az4Var.i = true;
            az4Var.A(true);
            az4Var.E();
            az4Var.i = false;
            az4Var.h = null;
        }
    }
}
