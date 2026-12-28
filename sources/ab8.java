// default package

import org.telegram.ui.m;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class ab8 implements lb8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;

    public /* synthetic */ ab8(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override // lb8
    public final void N(h7e h7eVar) {
        switch (this.a) {
            case 0:
                m mVar = this.b;
                mVar.M0 = h7eVar;
                mVar.P0(h7eVar.info);
                break;
        }
    }

    @Override // lb8
    public final void t() {
        switch (this.a) {
            case 0:
                break;
            default:
                this.b.j0 = null;
                break;
        }
    }

    @Override // lb8
    public final boolean v(String str, String str2, boolean z, n5c n5cVar, bic bicVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                m mVar = this.b;
                lb8 lb8Var = mVar.X;
                if (lb8Var != null) {
                    lb8Var.v(str, str2, z, n5cVar, bicVar);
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

    @Override // lb8
    public final void w(p3d p3dVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                this.b.e0 = p3dVar;
                break;
        }
    }

    private final void c() {
    }

    private final void a(p3d p3dVar) {
    }

    private final void b(h7e h7eVar) {
    }
}
