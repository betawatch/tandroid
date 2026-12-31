package j$.util.stream;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class w5 extends i5 {
    public long b;
    public long c;
    public final /* synthetic */ x5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(x5 x5Var, p5 p5Var) {
        super(p5Var);
        this.d = x5Var;
        this.b = x5Var.l;
        long j = x5Var.m;
        this.c = j < 0 ? Long.MAX_VALUE : j;
    }

    @Override // j$.util.stream.m5, j$.util.stream.p5
    public final void accept(double d) {
        long j = this.b;
        if (j != 0) {
            this.b = j - 1;
            return;
        }
        long j2 = this.c;
        if (j2 > 0) {
            this.c = j2 - 1;
            this.a.accept(d);
        }
    }

    @Override // j$.util.stream.i5, j$.util.stream.p5
    public final void n(long j) {
        this.a.n(a6.a(j, this.d.l, this.c));
    }

    @Override // j$.util.stream.i5, j$.util.stream.p5
    public final boolean q() {
        return this.c == 0 || this.a.q();
    }
}
