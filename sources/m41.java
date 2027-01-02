// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class m41 implements p8f {
    public final int a;
    public final wo4 b;
    public final gp3 c = new gp3();
    public wo4 d;
    public p8f e;
    public long f;

    public m41(int i, int i2, wo4 wo4Var) {
        this.a = i2;
        this.b = wo4Var;
    }

    @Override // p8f
    public final void a(long j, int i, int i2, int i3, o8f o8fVar) {
        long j2 = this.f;
        if (j2 != -9223372036854775807L && j >= j2) {
            this.e = this.c;
        }
        p8f p8fVar = this.e;
        String str = ojf.a;
        p8fVar.a(j, i, i2, i3, o8fVar);
    }

    @Override // p8f
    public final void b(r18 r18Var, int i, int i2) {
        p8f p8fVar = this.e;
        String str = ojf.a;
        p8fVar.e(i, r18Var);
    }

    @Override // p8f
    public final int c(h63 h63Var, int i, boolean z) {
        p8f p8fVar = this.e;
        String str = ojf.a;
        return p8fVar.f(h63Var, i, z);
    }

    @Override // p8f
    public final /* synthetic */ void e(int i, r18 r18Var) {
        dja.d(this, r18Var, i);
    }

    @Override // p8f
    public final int f(h63 h63Var, int i, boolean z) {
        return c(h63Var, i, z);
    }

    @Override // p8f
    public final void g(wo4 wo4Var) {
        wo4 wo4Var2 = this.b;
        if (wo4Var2 != null) {
            wo4Var = wo4Var.e(wo4Var2);
        }
        this.d = wo4Var;
        p8f p8fVar = this.e;
        String str = ojf.a;
        p8fVar.g(wo4Var);
    }

    @Override // p8f
    public final void d(long j) {
    }
}
