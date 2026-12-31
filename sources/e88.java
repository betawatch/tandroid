// default package

import org.telegram.ui.m;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class e88 implements q88 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;

    public /* synthetic */ e88(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override // q88
    public final void G0(fje fjeVar) {
        switch (this.a) {
            case 0:
                m mVar = this.b;
                mVar.M0 = fjeVar;
                mVar.P0(fjeVar.info);
                break;
        }
    }

    @Override // q88
    public final void Q() {
        switch (this.a) {
            case 0:
                break;
            default:
                this.b.j0 = null;
                break;
        }
    }

    @Override // q88
    public final boolean R(String str, String str2, boolean z, f4c f4cVar, anc ancVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                m mVar = this.b;
                q88 q88Var = mVar.X;
                if (q88Var != null) {
                    q88Var.R(str, str2, z, f4cVar, ancVar);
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

    @Override // q88
    public final void Y(led ledVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                this.b.e0 = ledVar;
                break;
        }
    }

    private final void c() {
    }

    private final void a(led ledVar) {
    }

    private final void b(fje fjeVar) {
    }
}
