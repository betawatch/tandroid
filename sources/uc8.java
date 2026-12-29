// default package

import org.telegram.ui.m;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uc8 implements fd8 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m b;

    public /* synthetic */ uc8(m mVar, byte b) {
        this.a = b;
        this.b = mVar;
    }

    @Override // fd8
    public final void N(eae eaeVar) {
        switch (this.a) {
            case 0:
                m mVar = this.b;
                mVar.M0 = eaeVar;
                mVar.P0(eaeVar.info);
                break;
        }
    }

    @Override // fd8
    public final void t() {
        switch (this.a) {
            case 0:
                break;
            default:
                this.b.j0 = null;
                break;
        }
    }

    @Override // fd8
    public final boolean v(String str, String str2, boolean z, e8c e8cVar, tkc tkcVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                m mVar = this.b;
                fd8 fd8Var = mVar.X;
                if (fd8Var != null) {
                    fd8Var.v(str, str2, z, e8cVar, tkcVar);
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

    @Override // fd8
    public final void w(j6d j6dVar) {
        switch (this.a) {
            case 0:
                break;
            default:
                this.b.e0 = j6dVar;
                break;
        }
    }

    private final void c() {
    }

    private final void a(j6d j6dVar) {
    }

    private final void b(eae eaeVar) {
    }
}
