// default package

import java.util.List;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public abstract class crb extends kc3 implements vqb {
    public vqb a;
    public long b;

    @Override // vqb
    public final int a(long j) {
        vqb vqbVar = this.a;
        vqbVar.getClass();
        return vqbVar.a(j - this.b);
    }

    @Override // kc3, c21
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // vqb
    public final long e(int i) {
        vqb vqbVar = this.a;
        vqbVar.getClass();
        return vqbVar.e(i) + this.b;
    }

    @Override // vqb
    public final List f(long j) {
        vqb vqbVar = this.a;
        vqbVar.getClass();
        return vqbVar.f(j - this.b);
    }

    @Override // vqb
    public final int g() {
        vqb vqbVar = this.a;
        vqbVar.getClass();
        return vqbVar.g();
    }
}
