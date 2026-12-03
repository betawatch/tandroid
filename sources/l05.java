// default package

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final /* synthetic */ class l05 implements ta4, b25, zi0 {
    public final /* synthetic */ h15 a;

    public /* synthetic */ l05(h15 h15Var) {
        this.a = h15Var;
    }

    @Override // ta4
    public final void D(int i, float f, float f2, ua4 ua4Var) {
        bra braVar = this.a.q2;
        if (braVar != null) {
            braVar.setTitlesAlpha(f);
        }
    }

    @Override // zi0
    public final void f(ej0 ej0Var, List list) {
        int i;
        h15 h15Var = this.a;
        ArrayList arrayList = h15Var.c2;
        Iterator it = list.iterator();
        long j = 0;
        while (true) {
            i = 0;
            if (!it.hasNext()) {
                break;
            }
            gu8 gu8Var = (gu8) it.next();
            int size = arrayList.size();
            while (true) {
                if (i < size) {
                    Object obj = arrayList.get(i);
                    i++;
                    yz4 yz4Var = (yz4) obj;
                    if (yz4Var.h() != null && yz4Var.h().equals(gu8Var.c)) {
                        yz4Var.h = gu8Var;
                        if (yz4Var.f() > j) {
                            j = yz4Var.f();
                        }
                    }
                }
            }
        }
        int size2 = arrayList.size();
        while (i < size2) {
            Object obj2 = arrayList.get(i);
            i++;
            ((yz4) obj2).g = j;
        }
        ol.d3(new vl4(h15Var, (byte) 18));
    }

    @Override // b25
    public final int g() {
        return xtb.v0(xtb.b6, this.a.H0);
    }

    @Override // ta4
    public final void G(float f, int i) {
    }
}
