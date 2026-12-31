package j$.util.stream;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes4.dex */
public final class q5 extends l5 {
    public long b;
    public long c;
    public final /* synthetic */ r5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q5(r5 r5Var, p5 p5Var) {
        super(p5Var);
        this.d = r5Var;
        this.b = r5Var.l;
        long j = r5Var.m;
        this.c = j < 0 ? Long.MAX_VALUE : j;
    }

    @Override // java.util.function.Consumer
    /* renamed from: accept */
    public final void x(Object obj) {
        long j = this.b;
        if (j != 0) {
            this.b = j - 1;
            return;
        }
        long j2 = this.c;
        if (j2 > 0) {
            this.c = j2 - 1;
            this.a.x((p5) obj);
        }
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final void n(long j) {
        this.a.n(a6.a(j, this.d.l, this.c));
    }

    @Override // j$.util.stream.l5, j$.util.stream.p5
    public final boolean q() {
        return this.c == 0 || this.a.q();
    }
}
