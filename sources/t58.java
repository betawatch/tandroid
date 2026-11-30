// default package

import org.telegram.ui.p;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class t58 extends d6 {
    public final /* synthetic */ p a;

    public t58(p pVar) {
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
            hl.u1(pVar.getParentActivity().getCurrentFocus());
        }
        byte b = pVar.v0;
        if (b == 0) {
            pVar.I0(true);
            pVar.E0();
            return;
        }
        int i2 = 0;
        if (b == 1) {
            while (true) {
                w59[] w59VarArr = pVar.h;
                if (i2 >= w59VarArr.length) {
                    break;
                }
                if (w59VarArr[i2].b.f) {
                    pVar.H0 = pVar.F0.shipping_options.get(i2);
                    break;
                }
                i2++;
            }
            pVar.h0();
            return;
        }
        if (b == 2) {
            pVar.C0();
        } else if (b == 3) {
            pVar.Z();
        } else if (b == 6) {
            pVar.F0(false);
        }
    }
}
