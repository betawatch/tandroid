// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class e25 implements ab4, v35, kj0 {
    public final /* synthetic */ a35 a;

    public /* synthetic */ e25(a35 a35Var) {
        this.a = a35Var;
    }

    @Override // kj0
    public final void b(pj0 pj0Var, List list) {
        int i;
        a35 a35Var = this.a;
        ArrayList arrayList = a35Var.c2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            xw8 xw8Var = (xw8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    r15 r15Var = (r15) obj;
                    if (r15Var.h() != null && r15Var.h().equals(xw8Var.c)) {
                        r15Var.h = xw8Var;
                        if (r15Var.f() > j) {
                            j = r15Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((r15) obj2).g = j;
        }
        bm.f3(new ok4(a35Var, (byte) 23));
    }

    @Override // v35
    public final int g() {
        return nwb.w0(nwb.b6, this.a.H0);
    }

    @Override // ab4
    public final void t(int i, float f, float f2, bb4 bb4Var) {
        xta xtaVar = this.a.q2;
        if (xtaVar != null) {
            xtaVar.setTitlesAlpha(f);
        }
    }

    @Override // ab4
    public final void D(float f, int i) {
    }
}
