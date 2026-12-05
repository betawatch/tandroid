// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sa3 implements ed9, nd {
    public final /* synthetic */ wa3 a;

    public /* synthetic */ sa3(wa3 wa3Var) {
        this.a = wa3Var;
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        int i2;
        int i3;
        int i4;
        wa3 wa3Var = this.a;
        za3 za3Var = wa3Var.w3;
        ArrayList arrayList = wa3Var.n3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            va3[] va3VarArr = wa3Var.o3;
            if (i5 >= va3VarArr.length) {
                i2 = ((e) za3Var).currentAccount;
                g9b.c(i2).l(0);
                i3 = ((e) za3Var).currentAccount;
                g9b.c(i3).l(1);
                i4 = ((e) za3Var).currentAccount;
                g9b.c(i4).l(2);
                wa3Var.f3 = true;
                wa3Var.I1();
                wa3Var.J1(true);
                return;
            }
            va3 va3Var = va3VarArr[i5];
            if (va3Var.c > 0) {
                arrayList.add(Integer.valueOf(va3Var.d));
            }
            i5++;
        }
    }

    @Override // ed9
    public final int run() {
        wa3 wa3Var = this.a;
        ArrayList arrayList = wa3Var.k3;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((ra3) arrayList.get(i)).a == 5) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return -1;
        }
        wa3Var.h3.g1(i, pl.M(60.0f));
        return i;
    }
}
