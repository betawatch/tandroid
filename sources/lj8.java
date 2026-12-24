// default package

import org.telegram.ui.p;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class lj8 extends d6 {
    public final /* synthetic */ p a;

    public lj8(p pVar) {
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
            cn.x1(pVar.getParentActivity().getCurrentFocus());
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
                ck9[] ck9VarArr = pVar.h;
                if (i2 >= ck9VarArr.length) {
                    break;
                }
                if (ck9VarArr[i2].b.f) {
                    pVar.K0 = pVar.I0.shipping_options.get(i2);
                    break;
                }
                i2++;
            }
            pVar.p0();
            return;
        }
        if (b == 2) {
            pVar.L0();
        } else if (b == 3) {
            pVar.h0();
        } else if (b == 6) {
            pVar.O0(false);
        }
    }
}
