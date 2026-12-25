// default package

import org.telegram.ui.p;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class ji8 extends d6 {
    public final /* synthetic */ p a;

    public ji8(p pVar) {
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
                cj9[] cj9VarArr = pVar.h;
                if (i2 >= cj9VarArr.length) {
                    break;
                }
                if (cj9VarArr[i2].b.f) {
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
