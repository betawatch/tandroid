// default package

import java.util.List;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes.dex */
public abstract class sjb extends ab3 implements ljb {
    public ljb a;
    public long b;

    @Override // ab3, i11
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // ljb
    public final int h(long j) {
        ljb ljbVar = this.a;
        ljbVar.getClass();
        return ljbVar.h(j - this.b);
    }

    @Override // ljb
    public final long u(int i) {
        ljb ljbVar = this.a;
        ljbVar.getClass();
        return ljbVar.u(i) + this.b;
    }

    @Override // ljb
    public final List w(long j) {
        ljb ljbVar = this.a;
        ljbVar.getClass();
        return ljbVar.w(j - this.b);
    }

    @Override // ljb
    public final int y() {
        ljb ljbVar = this.a;
        ljbVar.getClass();
        return ljbVar.y();
    }
}
