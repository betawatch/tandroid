package j$.util.stream;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes4.dex */
public final class u5 extends k5 {
    public long b;
    public long c;
    public final /* synthetic */ v5 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u5(v5 v5Var, p5 p5Var) {
        super(p5Var);
        this.d = v5Var;
        this.b = v5Var.l;
        long j = v5Var.m;
        this.c = j < 0 ? Long.MAX_VALUE : j;
    }

    @Override // j$.util.stream.o5, j$.util.stream.p5
    public final void accept(long j) {
        long j2 = this.b;
        if (j2 != 0) {
            this.b = j2 - 1;
            return;
        }
        long j3 = this.c;
        if (j3 > 0) {
            this.c = j3 - 1;
            this.a.accept(j);
        }
    }

    @Override // j$.util.stream.k5, j$.util.stream.p5
    public final void n(long j) {
        this.a.n(a6.a(j, this.d.l, this.c));
    }

    @Override // j$.util.stream.k5, j$.util.stream.p5
    public final boolean q() {
        return this.c == 0 || this.a.q();
    }
}
