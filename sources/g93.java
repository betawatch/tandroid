// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class g93 implements cb9, te {
    public final /* synthetic */ k93 a;

    public /* synthetic */ g93(k93 k93Var) {
        this.a = k93Var;
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        int i2;
        int i3;
        int i4;
        k93 k93Var = this.a;
        n93 n93Var = k93Var.z3;
        ArrayList arrayList = k93Var.q3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            j93[] j93VarArr = k93Var.r3;
            if (i5 >= j93VarArr.length) {
                i2 = ((e) n93Var).currentAccount;
                v4b.c(i2).l(0);
                i3 = ((e) n93Var).currentAccount;
                v4b.c(i3).l(1);
                i4 = ((e) n93Var).currentAccount;
                v4b.c(i4).l(2);
                k93Var.i3 = true;
                k93Var.L1();
                k93Var.M1(true);
                return;
            }
            j93 j93Var = j93VarArr[i5];
            if (j93Var.c > 0) {
                arrayList.add(Integer.valueOf(j93Var.d));
            }
            i5++;
        }
    }

    @Override // cb9
    public final int run() {
        k93 k93Var = this.a;
        ArrayList arrayList = k93Var.n3;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((f93) arrayList.get(i)).a == 5) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return -1;
        }
        k93Var.k3.g1(i, pm.M(60.0f));
        return i;
    }
}
