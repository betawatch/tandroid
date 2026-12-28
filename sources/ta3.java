// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta3 implements ve9, re {
    public final /* synthetic */ xa3 a;

    public /* synthetic */ ta3(xa3 xa3Var) {
        this.a = xa3Var;
    }

    @Override // ve9
    public final int run() {
        xa3 xa3Var = this.a;
        ArrayList arrayList = xa3Var.n3;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((sa3) arrayList.get(i)).a == 5) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return -1;
        }
        xa3Var.k3.g1(i, nm.M(60.0f));
        return i;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        int i2;
        int i3;
        int i4;
        xa3 xa3Var = this.a;
        ab3 ab3Var = xa3Var.z3;
        ArrayList arrayList = xa3Var.q3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            wa3[] wa3VarArr = xa3Var.r3;
            if (i5 >= wa3VarArr.length) {
                i2 = ((e) ab3Var).currentAccount;
                bab.c(i2).l(0);
                i3 = ((e) ab3Var).currentAccount;
                bab.c(i3).l(1);
                i4 = ((e) ab3Var).currentAccount;
                bab.c(i4).l(2);
                xa3Var.i3 = true;
                xa3Var.L1();
                xa3Var.M1(true);
                return;
            }
            wa3 wa3Var = wa3VarArr[i5];
            if (wa3Var.c > 0) {
                arrayList.add(Integer.valueOf(wa3Var.d));
            }
            i5++;
        }
    }
}
