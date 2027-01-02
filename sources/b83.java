// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class b83 implements l79, te {
    public final /* synthetic */ f83 a;

    public /* synthetic */ b83(f83 f83Var) {
        this.a = f83Var;
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        int i2;
        int i3;
        int i4;
        f83 f83Var = this.a;
        i83 i83Var = f83Var.z3;
        ArrayList arrayList = f83Var.q3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            e83[] e83VarArr = f83Var.r3;
            if (i5 >= e83VarArr.length) {
                i2 = ((e) i83Var).currentAccount;
                vza.c(i2).l(0);
                i3 = ((e) i83Var).currentAccount;
                vza.c(i3).l(1);
                i4 = ((e) i83Var).currentAccount;
                vza.c(i4).l(2);
                f83Var.i3 = true;
                f83Var.L1();
                f83Var.M1(true);
                return;
            }
            e83 e83Var = e83VarArr[i5];
            if (e83Var.c > 0) {
                arrayList.add(Integer.valueOf(e83Var.d));
            }
            i5++;
        }
    }

    @Override // l79
    public final int run() {
        f83 f83Var = this.a;
        ArrayList arrayList = f83Var.n3;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((a83) arrayList.get(i)).a == 5) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return -1;
        }
        f83Var.k3.g1(i, pm.M(60.0f));
        return i;
    }
}
