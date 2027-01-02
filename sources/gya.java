// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class gya extends ip4 {
    public final /* synthetic */ qy9 b;
    public final /* synthetic */ mg2 c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gya(mg2 mg2Var, qy9 qy9Var, qy9 qy9Var2) {
        super(qy9Var);
        this.c = mg2Var;
        this.b = qy9Var2;
    }

    @Override // ip4, qy9
    public final py9 f(long j) {
        py9 f = this.b.f(j);
        sy9 sy9Var = f.a;
        long j2 = sy9Var.a;
        long j3 = sy9Var.b;
        long j4 = this.c.b;
        sy9 sy9Var2 = new sy9(j2, j3 + j4);
        sy9 sy9Var3 = f.b;
        return new py9(sy9Var2, new sy9(sy9Var3.a, sy9Var3.b + j4));
    }
}
