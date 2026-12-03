// default package

import org.telegram.ui.o;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ku extends v6f {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o b;

    public /* synthetic */ ku(o oVar, byte b) {
        this.a = b;
        this.b = oVar;
    }

    @Override // v6f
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

    @Override // v6f
    public final void b() {
        switch (this.a) {
            case 0:
                if (ol.D3()) {
                    new b41(this.b.h0, null).i(pf6.M0(2131743833, null)).j();
                    break;
                }
                break;
        }
    }
}
