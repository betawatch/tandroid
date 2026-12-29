// default package

import org.telegram.ui.l;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class hv extends v3i {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;

    public /* synthetic */ hv(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override // v3i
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

    @Override // v3i
    public final void b() {
        switch (this.a) {
            case 0:
                if (nm.H3()) {
                    new v41(this.b.k0, null).i(fj6.M0(2131743609, null)).j();
                    break;
                }
                break;
        }
    }
}
