// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ku extends u6f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ ku(o oVar, byte b) {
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
                ky0 ky0Var = oVar.J;
                if (ky0Var != null) {
                    ky0Var.C0 = z;
                    break;
                }
                break;
        }
    }

    @Override // u6f
    public final void b() {
        switch (this.a) {
            case 0:
                if (ol.D3()) {
                    new b41(this.b.h0, null).i(of6.M0(2131743833, null)).j();
                    break;
                }
                break;
        }
    }
}
