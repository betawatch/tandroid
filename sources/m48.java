// default package

import org.telegram.ui.p;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class m48 extends d6 {
    public final /* synthetic */ p a;

    public m48(p pVar) {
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
            gl.u1(pVar.getParentActivity().getCurrentFocus());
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
                q49[] q49VarArr = pVar.h;
                if (i2 >= q49VarArr.length) {
                    break;
                }
                if (q49VarArr[i2].b.f) {
                    pVar.H0 = pVar.F0.shipping_options.get(i2);
                    break;
                }
                i2++;
            }
            pVar.g0();
            return;
        }
        if (b == 2) {
            pVar.C0();
        } else if (b == 3) {
            pVar.Y();
        } else if (b == 6) {
            pVar.F0(false);
        }
    }
}
