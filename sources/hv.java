// default package

import org.telegram.ui.l;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class hv extends d0i {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;

    public /* synthetic */ hv(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override // d0i
    public final void a(boolean z) {
        byte b = this.a;
        l lVar = this.b;
        switch (b) {
            case 0:
                if (z) {
                    lVar.l0.h(false);
                    break;
                }
                break;
            default:
                dz0 dz0Var = lVar.M;
                if (dz0Var != null) {
                    dz0Var.F0 = z;
                    break;
                }
                break;
        }
    }

    @Override // d0i
    public final void b() {
        switch (this.a) {
            case 0:
                if (nm.H3()) {
                    new u41(this.b.k0, null).i(ki6.M0(2131743643, null)).j();
                    break;
                }
                break;
        }
    }
}
