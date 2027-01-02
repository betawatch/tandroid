// default package

import android.util.Log;
import java.util.ArrayList;
import java.util.concurrent.CopyOnWriteArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class mq4 {
    public boolean a = false;
    public final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public ls4 c;
    public final /* synthetic */ uq4 d;

    public mq4(uq4 uq4Var) {
        this.d = uq4Var;
    }

    public final void a() {
        boolean K = uq4.K(3);
        uq4 uq4Var = this.d;
        if (K) {
            Log.d("FragmentManager", "handleOnBackCancelled. PREDICTIVE_BACK = true fragment manager " + uq4Var);
        }
        if (uq4.K(3)) {
            Log.d("FragmentManager", "cancelBackStackTransition for transition " + uq4Var.h);
        }
        cf0 cf0Var = uq4Var.h;
        if (cf0Var != null) {
            cf0Var.r = false;
            cf0Var.d();
            cf0 cf0Var2 = uq4Var.h;
            sh4 sh4Var = new sh4(uq4Var, (byte) 12);
            ArrayList arrayList = cf0Var2.p;
            if (arrayList == null) {
                arrayList = new ArrayList();
                cf0Var2.p = arrayList;
            }
            arrayList.add(sh4Var);
            uq4Var.h.e(false, true);
            uq4Var.i = true;
            uq4Var.A(true);
            uq4Var.E();
            uq4Var.i = false;
            uq4Var.h = null;
        }
    }
}
