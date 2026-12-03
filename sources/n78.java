// default package

import org.telegram.ui.p;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class n78 extends d6 {
    public final /* synthetic */ p a;

    public n78(p pVar) {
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
            ol.u1(pVar.getParentActivity().getCurrentFocus());
        }
        byte b = pVar.v0;
        if (b == 0) {
            pVar.J0(true);
            pVar.F0();
            return;
        }
        int i2 = 0;
        if (b == 1) {
            while (true) {
                r79[] r79VarArr = pVar.h;
                if (i2 >= r79VarArr.length) {
                    break;
                }
                if (r79VarArr[i2].b.f) {
                    pVar.H0 = pVar.F0.shipping_options.get(i2);
                    break;
                }
                i2++;
            }
            pVar.i0();
            return;
        }
        if (b == 2) {
            pVar.D0();
        } else if (b == 3) {
            pVar.a0();
        } else if (b == 6) {
            pVar.G0(false);
        }
    }
}
