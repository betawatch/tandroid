// default package

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke2 implements xmc {
    public final /* synthetic */ s06 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ gw1 e;
    public final /* synthetic */ yxb f;

    public /* synthetic */ ke2(s06 s06Var, int i, long j, long j2, gw1 gw1Var, yxb yxbVar) {
        this.a = s06Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = gw1Var;
        this.f = yxbVar;
    }

    @Override // xmc
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        gw1 gw1Var = this.e;
        yxb yxbVar = this.f;
        if (intValue != 0) {
            px7.n(i).H(j, num.intValue(), j2);
            if (m41.a(gw1Var)) {
                m41.z(gw1Var, 5, num.intValue(), yxbVar).j();
                return;
            }
            return;
        }
        if (lj7.s1(i).p2(j, j2, null)) {
            px7.n(i).G(j, j2, false);
        }
        if (m41.a(gw1Var)) {
            m41.z(gw1Var, 4, num.intValue(), yxbVar).j();
        }
    }
}
