// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k05 implements sa4, a25, zi0 {
    public final /* synthetic */ g15 a;

    public /* synthetic */ k05(g15 g15Var) {
        this.a = g15Var;
    }

    @Override // sa4
    public final void D(int i, float f, float f2, ta4 ta4Var) {
        ara araVar = this.a.q2;
        if (araVar != null) {
            araVar.setTitlesAlpha(f);
        }
    }

    @Override // zi0
    public final void f(ej0 ej0Var, List list) {
        int i;
        g15 g15Var = this.a;
        ArrayList arrayList = g15Var.c2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            fu8 fu8Var = (fu8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    xz4 xz4Var = (xz4) obj;
                    if (xz4Var.h() != null && xz4Var.h().equals(fu8Var.c)) {
                        xz4Var.h = fu8Var;
                        if (xz4Var.f() > j) {
                            j = xz4Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((xz4) obj2).g = j;
        }
        ol.d3(new ul4(g15Var, (byte) 18));
    }

    @Override // a25
    public final int g() {
        return wtb.v0(wtb.b6, this.a.H0);
    }

    @Override // sa4
    public final void G(float f, int i) {
    }
}
