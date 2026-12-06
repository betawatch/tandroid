// default package

import java.util.List;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public abstract class gmb extends yb3 implements zlb {
    public zlb a;
    public long b;

    @Override // zlb
    public final int a(long j) {
        zlb zlbVar = this.a;
        zlbVar.getClass();
        return zlbVar.a(j - this.b);
    }

    @Override // yb3, a21
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // zlb
    public final long d(int i) {
        zlb zlbVar = this.a;
        zlbVar.getClass();
        return zlbVar.d(i) + this.b;
    }

    @Override // zlb
    public final List f(long j) {
        zlb zlbVar = this.a;
        zlbVar.getClass();
        return zlbVar.f(j - this.b);
    }

    @Override // zlb
    public final int g() {
        zlb zlbVar = this.a;
        zlbVar.getClass();
        return zlbVar.g();
    }
}
