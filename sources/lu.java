// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class lu extends o8f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ lu(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // o8f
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

    @Override // o8f
    public final void b() {
        switch (this.a) {
            case 0:
                if (pl.E3()) {
                    new c41(this.b.h0, null).i(ag6.M0(2131743788, null)).j();
                    break;
                }
                break;
        }
    }
}
