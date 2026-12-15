// default package

import org.telegram.ui.p;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class bb8 extends d6 {
    public final /* synthetic */ p a;

    public bb8(p pVar) {
        this.a = pVar;
    }

    @Override // d6
    public final void b(int i) {
        p pVar = this.a;
        if (i == -1) {
            if (pVar.Q0) {
                return;
            }
            pVar.finishFragment();
            return;
        }
        if (i != 1 || pVar.Q0) {
            return;
        }
        if (pVar.v0 != 3) {
            bm.w1(pVar.getParentActivity().getCurrentFocus());
        }
        byte b = pVar.v0;
        if (b == 0) {
            pVar.K0(true);
            pVar.G0();
            return;
        }
        int i2 = 0;
        if (b == 1) {
            while (true) {
                hb9[] hb9VarArr = pVar.h;
                if (i2 >= hb9VarArr.length) {
                    break;
                }
                if (hb9VarArr[i2].b.f) {
                    pVar.H0 = pVar.F0.shipping_options.get(i2);
                    break;
                }
                i2++;
            }
            pVar.j0();
            return;
        }
        if (b == 2) {
            pVar.E0();
        } else if (b == 3) {
            pVar.b0();
        } else if (b == 6) {
            pVar.H0(false);
        }
    }
}
