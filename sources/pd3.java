// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pd3 implements an9, ve {
    public final /* synthetic */ td3 a;

    public /* synthetic */ pd3(td3 td3Var) {
        this.a = td3Var;
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        int i2;
        int i3;
        int i4;
        td3 td3Var = this.a;
        wd3 wd3Var = td3Var.z3;
        ArrayList arrayList = td3Var.q3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            sd3[] sd3VarArr = td3Var.r3;
            if (i5 >= sd3VarArr.length) {
                i2 = ((e) wd3Var).currentAccount;
                jkb.c(i2).l(0);
                i3 = ((e) wd3Var).currentAccount;
                jkb.c(i3).l(1);
                i4 = ((e) wd3Var).currentAccount;
                jkb.c(i4).l(2);
                td3Var.i3 = true;
                td3Var.L1();
                td3Var.M1(true);
                return;
            }
            sd3 sd3Var = sd3VarArr[i5];
            if (sd3Var.c > 0) {
                arrayList.add(Integer.valueOf(sd3Var.d));
            }
            i5++;
        }
    }

    @Override // an9
    public final int run() {
        td3 td3Var = this.a;
        ArrayList arrayList = td3Var.n3;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((od3) arrayList.get(i)).a == 5) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return -1;
        }
        td3Var.k3.g1(i, an.M(60.0f));
        return i;
    }
}
