// default package

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke2 implements cnc {
    public final /* synthetic */ v06 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ gw1 e;
    public final /* synthetic */ cyb f;

    public /* synthetic */ ke2(v06 v06Var, int i, long j, long j2, gw1 gw1Var, cyb cybVar) {
        this.a = v06Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = gw1Var;
        this.f = cybVar;
    }

    @Override // cnc
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        gw1 gw1Var = this.e;
        cyb cybVar = this.f;
        if (intValue != 0) {
            sx7.n(i).H(j, num.intValue(), j2);
            if (m41.a(gw1Var)) {
                m41.z(gw1Var, 5, num.intValue(), cybVar).j();
                return;
            }
            return;
        }
        if (oj7.s1(i).p2(j, j2, null)) {
            sx7.n(i).G(j, j2, false);
        }
        if (m41.a(gw1Var)) {
            m41.z(gw1Var, 4, num.intValue(), cybVar).j();
        }
    }
}
