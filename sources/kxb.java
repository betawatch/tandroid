// default package

import java.util.List;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public abstract class kxb extends ue3 implements dxb {
    public dxb a;
    public long b;

    @Override // dxb
    public final List C(long j) {
        dxb dxbVar = this.a;
        dxbVar.getClass();
        return dxbVar.C(j - this.b);
    }

    @Override // dxb
    public final int Q() {
        dxb dxbVar = this.a;
        dxbVar.getClass();
        return dxbVar.Q();
    }

    @Override // ue3, p31
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // dxb
    public final int d(long j) {
        dxb dxbVar = this.a;
        dxbVar.getClass();
        return dxbVar.d(j - this.b);
    }

    @Override // dxb
    public final long u(int i) {
        dxb dxbVar = this.a;
        dxbVar.getClass();
        return dxbVar.u(i) + this.b;
    }
}
