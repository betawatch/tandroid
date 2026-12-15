// default package

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ke2 implements zmc {
    public final /* synthetic */ t06 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ gw1 e;
    public final /* synthetic */ ayb f;

    public /* synthetic */ ke2(t06 t06Var, int i, long j, long j2, gw1 gw1Var, ayb aybVar) {
        this.a = t06Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = gw1Var;
        this.f = aybVar;
    }

    @Override // zmc
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        gw1 gw1Var = this.e;
        ayb aybVar = this.f;
        if (intValue != 0) {
            qx7.n(i).H(j, num.intValue(), j2);
            if (m41.a(gw1Var)) {
                m41.z(gw1Var, 5, num.intValue(), aybVar).j();
                return;
            }
            return;
        }
        if (mj7.s1(i).p2(j, j2, null)) {
            qx7.n(i).G(j, j2, false);
        }
        if (m41.a(gw1Var)) {
            m41.z(gw1Var, 4, num.intValue(), aybVar).j();
        }
    }
}
