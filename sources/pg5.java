// default package

import android.os.Bundle;
import java.io.Serializable;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg5 implements wd, wvc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qg5 b;

    public /* synthetic */ pg5(qg5 qg5Var, byte b) {
        this.a = b;
        this.b = qg5Var;
    }

    @Override // wvc
    public final void k(Object obj, Object obj2, Number number, Serializable serializable, Serializable serializable2) {
        zqc zqcVar = (zqc) obj;
        qg5 qg5Var = this.b;
        if (qg5Var.c.h(zqcVar)) {
            return;
        }
        int i = zqcVar.d;
        if (i == 2 || zqcVar.a == 17) {
            Bundle bundle = new Bundle();
            bundle.putLong("user_id", qg5Var.getUserConfig().e());
            bundle.putInt("chatMode", 5);
            bundle.putString("quick_reply", "hello");
            qg5Var.presentFragment(new zw1(bundle));
            return;
        }
        if (i == 1) {
            qg5Var.r = !qg5Var.r;
            qg5Var.b.k3.O(true);
            qg5Var.g0(true);
        } else {
            if (i == 3) {
                u61 u61Var = qg5Var.c;
                qg5Var.s = true;
                u61Var.h = true;
                qg5Var.b.k3.O(true);
                qg5Var.g0(true);
                return;
            }
            if (i == 4) {
                u61 u61Var2 = qg5Var.c;
                qg5Var.s = false;
                u61Var2.h = false;
                qg5Var.b.k3.O(true);
                qg5Var.g0(true);
            }
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        qg5 qg5Var = this.b;
        switch (b) {
            case 0:
                qg5Var.j0();
                break;
            default:
                qg5Var.finishFragment();
                break;
        }
    }
}
