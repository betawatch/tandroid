// default package

import org.telegram.ui.m;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p58 implements a68 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;

    public /* synthetic */ p58(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override // a68
    public final boolean A(String str, String str2, boolean z, p2c p2cVar, xlc xlcVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                m mVar = this.b;
                a68 a68Var = mVar.X;
                if (a68Var != null) {
                    a68Var.A(str, str2, z, p2cVar, xlcVar);
                }
                if (mVar.W0) {
                    mVar.removeSelfFromStack();
                }
                if (mVar.X != null) {
                }
                break;
        }
        return false;
    }

    @Override // a68
    public final void D(oed oedVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                this.b.e0 = oedVar;
                break;
        }
    }

    @Override // a68
    public final void Z(nje njeVar) {
        switch (this.a) {
            case 0:
                m mVar = this.b;
                mVar.M0 = njeVar;
                mVar.P0(njeVar.info);
                break;
        }
    }

    @Override // a68
    public final void z() {
        switch (this.a) {
            case 0:
                break;
            default:
                this.b.j0 = null;
                break;
        }
    }

    private final void c() {
    }

    private final void a(oed oedVar) {
    }

    private final void b(nje njeVar) {
    }
}
