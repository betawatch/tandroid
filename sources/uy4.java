// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class uy4 implements d94, k05, ci0 {
    public final /* synthetic */ qz4 a;

    public /* synthetic */ uy4(qz4 qz4Var) {
        this.a = qz4Var;
    }

    @Override // d94
    public final void B(int i, float f, float f2, e94 e94Var) {
        cpa cpaVar = this.a.u2;
        if (cpaVar != null) {
            cpaVar.setTitlesAlpha(f);
        }
    }

    @Override // ci0
    public final void c(gi0 gi0Var, List list) {
        int i;
        qz4 qz4Var = this.a;
        ArrayList arrayList = qz4Var.g2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            ls8 ls8Var = (ls8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    hy4 hy4Var = (hy4) obj;
                    if (hy4Var.h() != null && hy4Var.h().equals(ls8Var.c)) {
                        hy4Var.h = ls8Var;
                        if (hy4Var.f() > j) {
                            j = hy4Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((hy4) obj2).g = j;
        }
        hl.d3(new qm4(qz4Var, (byte) 16));
    }

    @Override // k05
    public final int g() {
        return xrb.v0(xrb.b6, this.a.J0);
    }

    @Override // d94
    public final void X(float f, int i) {
    }
}
