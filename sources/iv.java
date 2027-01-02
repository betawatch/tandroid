// default package

import org.telegram.ui.l;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class iv extends xdi {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l b;

    public /* synthetic */ iv(l lVar, byte b) {
        this.a = b;
        this.b = lVar;
    }

    @Override // xdi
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
                ny0 ny0Var = lVar.M;
                if (ny0Var != null) {
                    ny0Var.F0 = z;
                    break;
                }
                break;
        }
    }

    @Override // xdi
    public final void b() {
        switch (this.a) {
            case 0:
                if (pm.H3()) {
                    new d41(this.b.k0, null).i(md6.M0(2131743545, null)).j();
                    break;
                }
                break;
        }
    }
}
