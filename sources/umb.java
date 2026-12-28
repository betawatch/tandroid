// default package

import java.util.List;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public abstract class umb extends yb3 implements nmb {
    public nmb a;
    public long b;

    @Override // nmb
    public final long G(int i) {
        nmb nmbVar = this.a;
        nmbVar.getClass();
        return nmbVar.G(i) + this.b;
    }

    @Override // nmb
    public final List S(long j) {
        nmb nmbVar = this.a;
        nmbVar.getClass();
        return nmbVar.S(j - this.b);
    }

    @Override // yb3, o21
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // nmb
    public final int g(long j) {
        nmb nmbVar = this.a;
        nmbVar.getClass();
        return nmbVar.g(j - this.b);
    }

    @Override // nmb
    public final int n0() {
        nmb nmbVar = this.a;
        nmbVar.getClass();
        return nmbVar.n0();
    }
}
