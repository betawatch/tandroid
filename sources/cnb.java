// default package

import java.util.List;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public abstract class cnb extends dc3 implements vmb {
    public vmb a;
    public long b;

    @Override // dc3, f21
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // vmb
    public final int g(long j) {
        vmb vmbVar = this.a;
        vmbVar.getClass();
        return vmbVar.g(j - this.b);
    }

    @Override // vmb
    public final long i(int i) {
        vmb vmbVar = this.a;
        vmbVar.getClass();
        return vmbVar.i(i) + this.b;
    }

    @Override // vmb
    public final List m(long j) {
        vmb vmbVar = this.a;
        vmbVar.getClass();
        return vmbVar.m(j - this.b);
    }

    @Override // vmb
    public final int q() {
        vmb vmbVar = this.a;
        vmbVar.getClass();
        return vmbVar.q();
    }
}
