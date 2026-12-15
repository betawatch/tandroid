// default package

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke2 implements qmc {
    public final /* synthetic */ q06 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ gw1 e;
    public final /* synthetic */ rxb f;

    public /* synthetic */ ke2(q06 q06Var, int i, long j, long j2, gw1 gw1Var, rxb rxbVar) {
        this.a = q06Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = gw1Var;
        this.f = rxbVar;
    }

    @Override // qmc
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        gw1 gw1Var = this.e;
        rxb rxbVar = this.f;
        if (intValue != 0) {
            mx7.n(i).H(j, num.intValue(), j2);
            if (m41.a(gw1Var)) {
                m41.z(gw1Var, 5, num.intValue(), rxbVar).j();
                return;
            }
            return;
        }
        if (ij7.s1(i).p2(j, j2, null)) {
            mx7.n(i).G(j, j2, false);
        }
        if (m41.a(gw1Var)) {
            m41.z(gw1Var, 4, num.intValue(), rxbVar).j();
        }
    }
}
