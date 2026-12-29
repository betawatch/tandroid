// default package

import java.util.List;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public abstract class cpb extends zb3 implements vob {
    public vob a;
    public long b;

    @Override // vob
    public final long G(int i) {
        vob vobVar = this.a;
        vobVar.getClass();
        return vobVar.G(i) + this.b;
    }

    @Override // vob
    public final List V(long j) {
        vob vobVar = this.a;
        vobVar.getClass();
        return vobVar.V(j - this.b);
    }

    @Override // zb3, p21
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // vob
    public final int g(long j) {
        vob vobVar = this.a;
        vobVar.getClass();
        return vobVar.g(j - this.b);
    }

    @Override // vob
    public final int o0() {
        vob vobVar = this.a;
        vobVar.getClass();
        return vobVar.o0();
    }
}
