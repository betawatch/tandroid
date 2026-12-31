// default package

import java.util.List;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public abstract class rhb extends ka3 implements khb {
    public khb a;
    public long b;

    @Override // khb
    public final long F(int i) {
        khb khbVar = this.a;
        khbVar.getClass();
        return khbVar.F(i) + this.b;
    }

    @Override // khb
    public final List Z(long j) {
        khb khbVar = this.a;
        khbVar.getClass();
        return khbVar.Z(j - this.b);
    }

    @Override // ka3, d21
    public final void clear() {
        super.clear();
        this.a = null;
    }

    @Override // khb
    public final int e(long j) {
        khb khbVar = this.a;
        khbVar.getClass();
        return khbVar.e(j - this.b);
    }

    @Override // khb
    public final int y0() {
        khb khbVar = this.a;
        khbVar.getClass();
        return khbVar.y0();
    }
}
