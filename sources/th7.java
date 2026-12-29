// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class th7 implements vm7 {
    public final /* synthetic */ mk7 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ g8c e;
    public final /* synthetic */ long f;

    public /* synthetic */ th7(mk7 mk7Var, long j, int i, boolean z, g8c g8cVar, long j2) {
        this.a = mk7Var;
        this.b = j;
        this.c = i;
        this.d = z;
        this.e = g8cVar;
        this.f = j2;
    }

    @Override // vm7
    public final void a(int i) {
        mk7 mk7Var = this.a;
        long e = mk7Var.getUserConfig().e();
        long j = this.b;
        if (j == e) {
            mk7Var.J1().b();
        }
        mk7Var.W(j, 2, this.c, Math.max(0, i), this.d, this.e, this.f);
        mk7Var.H(1);
    }
}
