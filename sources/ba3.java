// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba3 implements f99, fe {
    public final /* synthetic */ fa3 a;

    public /* synthetic */ ba3(fa3 fa3Var) {
        this.a = fa3Var;
    }

    @Override // f99
    public final int run() {
        fa3 fa3Var = this.a;
        ArrayList arrayList = fa3Var.k3;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((aa3) arrayList.get(i)).a == 5) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return -1;
        }
        fa3Var.h3.g1(i, hm.L(60.0f));
        return i;
    }

    @Override // fe
    public final void v(ie ieVar, int i) {
        int i2;
        int i3;
        int i4;
        fa3 fa3Var = this.a;
        ia3 ia3Var = fa3Var.w3;
        ArrayList arrayList = fa3Var.n3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            ea3[] ea3VarArr = fa3Var.o3;
            if (i5 >= ea3VarArr.length) {
                i2 = ((e) ia3Var).currentAccount;
                u4b.c(i2).l(0);
                i3 = ((e) ia3Var).currentAccount;
                u4b.c(i3).l(1);
                i4 = ((e) ia3Var).currentAccount;
                u4b.c(i4).l(2);
                fa3Var.f3 = true;
                fa3Var.E1();
                fa3Var.F1(true);
                return;
            }
            ea3 ea3Var = ea3VarArr[i5];
            if (ea3Var.c > 0) {
                arrayList.add(Integer.valueOf(ea3Var.d));
            }
            i5++;
        }
    }
}
