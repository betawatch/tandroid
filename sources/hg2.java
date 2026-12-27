// default package

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hg2 implements ege {
    public final /* synthetic */ w66 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ qx1 e;
    public final /* synthetic */ bqd f;

    public /* synthetic */ hg2(w66 w66Var, int i, long j, long j2, qx1 qx1Var, bqd bqdVar) {
        this.a = w66Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = qx1Var;
        this.f = bqdVar;
    }

    @Override // ege
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        qx1 qx1Var = this.e;
        bqd bqdVar = this.f;
        if (intValue != 0) {
            o48.n(i).H(j, num.intValue(), j2);
            if (w51.a(qx1Var)) {
                w51.z(qx1Var, 5, num.intValue(), bqdVar).j();
                return;
            }
            return;
        }
        if (wp7.w1(i).t2(j, j2, null)) {
            o48.n(i).G(j, j2, false);
        }
        if (w51.a(qx1Var)) {
            w51.z(qx1Var, 4, num.intValue(), bqdVar).j();
        }
    }
}
