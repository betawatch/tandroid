// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class ua3 implements ng9, re {
    public final /* synthetic */ ya3 a;

    public /* synthetic */ ua3(ya3 ya3Var) {
        this.a = ya3Var;
    }

    @Override // ng9
    public final int run() {
        ya3 ya3Var = this.a;
        ArrayList arrayList = ya3Var.n3;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((ta3) arrayList.get(i)).a == 5) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return -1;
        }
        ya3Var.k3.g1(i, nm.M(60.0f));
        return i;
    }

    @Override // re
    public final void u(ze zeVar, int i) {
        int i2;
        int i3;
        int i4;
        ya3 ya3Var = this.a;
        bb3 bb3Var = ya3Var.z3;
        ArrayList arrayList = ya3Var.q3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            xa3[] xa3VarArr = ya3Var.r3;
            if (i5 >= xa3VarArr.length) {
                i2 = ((e) bb3Var).currentAccount;
                ubb.c(i2).l(0);
                i3 = ((e) bb3Var).currentAccount;
                ubb.c(i3).l(1);
                i4 = ((e) bb3Var).currentAccount;
                ubb.c(i4).l(2);
                ya3Var.i3 = true;
                ya3Var.L1();
                ya3Var.M1(true);
                return;
            }
            xa3 xa3Var = xa3VarArr[i5];
            if (xa3Var.c > 0) {
                arrayList.add(Integer.valueOf(xa3Var.d));
            }
            i5++;
        }
    }
}
