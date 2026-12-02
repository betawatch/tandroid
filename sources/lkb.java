// default package

import java.util.List;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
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
