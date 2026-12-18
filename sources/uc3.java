// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uc3 implements mm9, wd {
    public final /* synthetic */ yc3 a;

    public /* synthetic */ uc3(yc3 yc3Var) {
        this.a = yc3Var;
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        int i2;
        int i3;
        int i4;
        yc3 yc3Var = this.a;
        bd3 bd3Var = yc3Var.A3;
        ArrayList arrayList = yc3Var.r3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            xc3[] xc3VarArr = yc3Var.s3;
            if (i5 >= xc3VarArr.length) {
                i2 = ((e) bd3Var).currentAccount;
                rjb.c(i2).l(0);
                i3 = ((e) bd3Var).currentAccount;
                rjb.c(i3).l(1);
                i4 = ((e) bd3Var).currentAccount;
                rjb.c(i4).l(2);
                yc3Var.j3 = true;
                yc3Var.J1();
                yc3Var.K1(true);
                return;
            }
            xc3 xc3Var = xc3VarArr[i5];
            if (xc3Var.c > 0) {
                arrayList.add(Integer.valueOf(xc3Var.d));
            }
            i5++;
        }
    }

    @Override // mm9
    public final int run() {
        yc3 yc3Var = this.a;
        ArrayList arrayList = yc3Var.o3;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((tc3) arrayList.get(i)).a == 5) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return -1;
        }
        yc3Var.l3.g1(i, cm.M(60.0f));
        return i;
    }
}
