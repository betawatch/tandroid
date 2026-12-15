// default package

import org.telegram.ui.p;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class eb8 extends d6 {
    public final /* synthetic */ p a;

    public eb8(p pVar) {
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
                kb9[] kb9VarArr = pVar.h;
                if (i2 >= kb9VarArr.length) {
                    break;
                }
                if (kb9VarArr[i2].b.f) {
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
