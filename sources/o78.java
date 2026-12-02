// default package

import org.telegram.ui.p;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class o78 extends d6 {
    public final /* synthetic */ p a;

    public o78(p pVar) {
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
                s79[] s79VarArr = pVar.h;
                if (i2 >= s79VarArr.length) {
                    break;
                }
                if (s79VarArr[i2].b.f) {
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
