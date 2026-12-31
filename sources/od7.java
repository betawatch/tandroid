// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class od7 implements pi7 {
    public final /* synthetic */ gg7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ h4c e;
    public final /* synthetic */ long f;

    public /* synthetic */ od7(gg7 gg7Var, long j, int i, boolean z, h4c h4cVar, long j2) {
        this.a = gg7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = h4cVar;
        this.f = j2;
    }

    @Override // pi7
    public final void a(int i) {
        gg7 gg7Var = this.a;
        long e = gg7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            gg7Var.J1().b();
        }
        gg7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        gg7Var.H(1);
    }
}
