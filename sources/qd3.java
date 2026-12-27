// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qd3 implements zn9, ve {
    public final /* synthetic */ ud3 a;

    public /* synthetic */ qd3(ud3 ud3Var) {
        this.a = ud3Var;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        int i2;
        int i3;
        int i4;
        ud3 ud3Var = this.a;
        xd3 xd3Var = ud3Var.z3;
        ArrayList arrayList = ud3Var.q3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            td3[] td3VarArr = ud3Var.r3;
            if (i5 >= td3VarArr.length) {
                i2 = ((e) xd3Var).currentAccount;
                ilb.c(i2).l(0);
                i3 = ((e) xd3Var).currentAccount;
                ilb.c(i3).l(1);
                i4 = ((e) xd3Var).currentAccount;
                ilb.c(i4).l(2);
                ud3Var.i3 = true;
                ud3Var.L1();
                ud3Var.M1(true);
                return;
            }
            td3 td3Var = td3VarArr[i5];
            if (td3Var.c > 0) {
                arrayList.add(Integer.valueOf(td3Var.d));
            }
            i5++;
        }
    }

    @Override // zn9
    public final int run() {
        ud3 ud3Var = this.a;
        ArrayList arrayList = ud3Var.n3;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((pd3) arrayList.get(i)).a == 5) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return -1;
        }
        ud3Var.k3.g1(i, an.M(60.0f));
        return i;
    }
}
