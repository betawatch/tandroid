// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ng7 implements ql7 {
    public final /* synthetic */ gj7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ p5c e;
    public final /* synthetic */ long f;

    public /* synthetic */ ng7(gj7 gj7Var, long j, int i, boolean z, p5c p5cVar, long j2) {
        this.a = gj7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = p5cVar;
        this.f = j2;
    }

    @Override // ql7
    public final void a(int i) {
        gj7 gj7Var = this.a;
        long e = gj7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            gj7Var.J1().b();
        }
        gj7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        gj7Var.H(1);
    }
}
