// default package

import java.util.List;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public abstract class rxb extends bf3 implements kxb {
    public kxb a;
    public long b;

    @Override // bf3, u31
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // kxb
    public final int d(long j) {
        kxb kxbVar = this.a;
        kxbVar.getClass();
        return kxbVar.d(j - this.b);
    }

    @Override // kxb
    public final long j(int i) {
        kxb kxbVar = this.a;
        kxbVar.getClass();
        return kxbVar.j(i) + this.b;
    }

    @Override // kxb
    public final List p(long j) {
        kxb kxbVar = this.a;
        kxbVar.getClass();
        return kxbVar.p(j - this.b);
    }

    @Override // kxb
    public final int q() {
        kxb kxbVar = this.a;
        kxbVar.getClass();
        return kxbVar.q();
    }
}
