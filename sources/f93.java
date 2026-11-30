// default package

import java.util.ArrayList;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f93 implements ca9, fd {
    public final /* synthetic */ j93 a;

    public /* synthetic */ f93(j93 j93Var) {
        this.a = j93Var;
    }

    @Override // ca9
    public final int run() {
        j93 j93Var = this.a;
        ArrayList arrayList = j93Var.k3;
        int i = 0;
        while (true) {
            if (i >= arrayList.size()) {
                i = -1;
                break;
            }
            if (((e93) arrayList.get(i)).a == 5) {
                break;
            }
            i++;
        }
        if (i < 0) {
            return -1;
        }
        j93Var.h3.g1(i, hl.M(60.0f));
        return i;
    }

    @Override // fd
    public final void u(id idVar, int i) {
        int i2;
        int i3;
        int i4;
        j93 j93Var = this.a;
        m93 m93Var = j93Var.w3;
        ArrayList arrayList = j93Var.n3;
        arrayList.clear();
        int i5 = 0;
        while (true) {
            i93[] i93VarArr = j93Var.o3;
            if (i5 >= i93VarArr.length) {
                i2 = ((e) m93Var).currentAccount;
                u5b.c(i2).l(0);
                i3 = ((e) m93Var).currentAccount;
                u5b.c(i3).l(1);
                i4 = ((e) m93Var).currentAccount;
                u5b.c(i4).l(2);
                j93Var.f3 = true;
                j93Var.F1();
                j93Var.G1(true);
                return;
            }
            i93 i93Var = i93VarArr[i5];
            if (i93Var.c > 0) {
                arrayList.add(Integer.valueOf(i93Var.d));
            }
            i5++;
        }
    }
}
