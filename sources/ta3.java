// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ta3 implements xb9, nd {
    public final /* synthetic */ xa3 a;

    public /* synthetic */ ta3(xa3 xa3Var) {
        this.a = xa3Var;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        int i2;
        int i3;
        int i4;
        xa3 xa3Var = this.a;
        ab3 ab3Var = xa3Var.w3;
        ArrayList arrayList = xa3Var.n3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            wa3[] wa3VarArr = xa3Var.o3;
            if (i5 >= wa3VarArr.length) {
                i2 = ((e) ab3Var).currentAccount;
                t7b.c(i2).l(0);
                i3 = ((e) ab3Var).currentAccount;
                t7b.c(i3).l(1);
                i4 = ((e) ab3Var).currentAccount;
                t7b.c(i4).l(2);
                xa3Var.f3 = true;
                xa3Var.J1();
                xa3Var.K1(true);
                return;
            }
            wa3 wa3Var = wa3VarArr[i5];
            if (wa3Var.c > 0) {
                arrayList.add(Integer.valueOf(wa3Var.d));
            }
            i5++;
        }
    }

    @Override // xb9
    public final int run() {
        xa3 xa3Var = this.a;
        ArrayList arrayList = xa3Var.k3;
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
        xa3Var.h3.g1(i, pl.M(60.0f));
        return i;
    }
}
