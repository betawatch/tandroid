// default package

import java.util.List;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public abstract class lkb extends tb3 implements ekb {
    public ekb a;
    public long b;

    @Override // ekb
    public final int a(long j) {
        ekb ekbVar = this.a;
        ekbVar.getClass();
        return ekbVar.a(j - this.b);
    }

    @Override // tb3, u11
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // ekb
    public final long d(int i) {
        ekb ekbVar = this.a;
        ekbVar.getClass();
        return ekbVar.d(i) + this.b;
    }

    @Override // ekb
    public final List f(long j) {
        ekb ekbVar = this.a;
        ekbVar.getClass();
        return ekbVar.f(j - this.b);
    }

    @Override // ekb
    public final int g() {
        ekb ekbVar = this.a;
        ekbVar.getClass();
        return ekbVar.g();
    }
}
