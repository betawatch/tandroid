// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class bb7 implements ag7 {
    public final /* synthetic */ rd7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ r2c e;
    public final /* synthetic */ long f;

    public /* synthetic */ bb7(rd7 rd7Var, long j, int i, boolean z, r2c r2cVar, long j2) {
        this.a = rd7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = r2cVar;
        this.f = j2;
    }

    @Override // ag7
    public final void a(int i) {
        rd7 rd7Var = this.a;
        long e = rd7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            rd7Var.J1().b();
        }
        rd7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        rd7Var.H(1);
    }
}
