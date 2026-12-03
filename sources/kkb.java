// default package

import java.util.List;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public abstract class kkb extends tb3 implements dkb {
    public dkb a;
    public long b;

    @Override // dkb
    public final int a(long j) {
        dkb dkbVar = this.a;
        dkbVar.getClass();
        return dkbVar.a(j - this.b);
    }

    @Override // tb3, u11
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // dkb
    public final long d(int i) {
        dkb dkbVar = this.a;
        dkbVar.getClass();
        return dkbVar.d(i) + this.b;
    }

    @Override // dkb
    public final List f(long j) {
        dkb dkbVar = this.a;
        dkbVar.getClass();
        return dkbVar.f(j - this.b);
    }

    @Override // dkb
    public final int g() {
        dkb dkbVar = this.a;
        dkbVar.getClass();
        return dkbVar.g();
    }
}
