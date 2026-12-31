// default package

import org.telegram.ui.l;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class iv extends oci {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;

    public /* synthetic */ iv(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override // oci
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
                sy0 sy0Var = lVar.M;
                if (sy0Var != null) {
                    sy0Var.F0 = z;
                    break;
                }
                break;
        }
    }

    @Override // oci
    public final void b() {
        switch (this.a) {
            case 0:
                if (pm.H3()) {
                    new j41(this.b.k0, null).i(rf6.M0(2131743607, null)).j();
                    break;
                }
                break;
        }
    }
}
