// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jy2 {
    public final iy2 a;
    public long b;
    public boolean c;
    public final p92 d = new p92(this, (byte) 21);

    public jy2(iy2 iy2Var) {
        this.a = iy2Var;
    }

    public final void a(long j) {
        if (this.c && this.b == j) {
            return;
        }
        this.b = j;
        if (j <= 0) {
            b();
            return;
        }
        this.c = true;
        p92 p92Var = this.d;
        pm.r(p92Var);
        pm.i3(p92Var, 1000L);
    }

    public final void b() {
        this.c = false;
        pm.r(this.d);
    }
}
