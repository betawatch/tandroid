// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class lu extends u6f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ lu(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // u6f
    public final void a(boolean z) {
        byte b = this.a;
        o oVar = this.b;
        switch (b) {
            case 0:
                if (z) {
                    oVar.i0.h(false);
                    break;
                }
                break;
            default:
                ly0 ly0Var = oVar.J;
                if (ly0Var != null) {
                    ly0Var.C0 = z;
                    break;
                }
                break;
        }
    }

    @Override // u6f
    public final void b() {
        switch (this.a) {
            case 0:
                if (pl.E3()) {
                    new c41(this.b.h0, null).i(qf6.M0(2131743831, null)).j();
                    break;
                }
                break;
        }
    }
}
