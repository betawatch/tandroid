// default package

import org.telegram.ui.p;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class ei8 extends d6 {
    public final /* synthetic */ p a;

    public ei8(p pVar) {
        this.a = pVar;
    }

    @Override // d6
    public final void b(int i) {
        p pVar = this.a;
        if (i == -1) {
            if (pVar.T0) {
                return;
            }
            pVar.finishFragment();
            return;
        }
        if (i != 1 || pVar.T0) {
            return;
        }
        if (pVar.y0 != 3) {
            an.x1(pVar.getParentActivity().getCurrentFocus());
        }
        byte b = pVar.y0;
        if (b == 0) {
            pVar.R0(true);
            pVar.N0();
            return;
        }
        int i2 = 0;
        if (b == 1) {
            while (true) {
                xi9[] xi9VarArr = pVar.h;
                if (i2 >= xi9VarArr.length) {
                    break;
                }
                if (xi9VarArr[i2].b.f) {
                    pVar.K0 = pVar.I0.shipping_options.get(i2);
                    break;
                }
                i2++;
            }
            pVar.q0();
            return;
        }
        if (b == 2) {
            pVar.L0();
        } else if (b == 3) {
            pVar.i0();
        } else if (b == 6) {
            pVar.O0(false);
        }
    }
}
