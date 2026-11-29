// default package

import java.util.List;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public abstract class phb extends cb3 implements ihb {
    public ihb a;
    public long b;

    @Override // ihb
    public final int b(long j) {
        ihb ihbVar = this.a;
        ihbVar.getClass();
        return ihbVar.b(j - this.b);
    }

    @Override // cb3, w11
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // ihb
    public final long i(int i) {
        ihb ihbVar = this.a;
        ihbVar.getClass();
        return ihbVar.i(i) + this.b;
    }

    @Override // ihb
    public final List m(long j) {
        ihb ihbVar = this.a;
        ihbVar.getClass();
        return ihbVar.m(j - this.b);
    }

    @Override // ihb
    public final int q() {
        ihb ihbVar = this.a;
        ihbVar.getClass();
        return ihbVar.q();
    }
}
