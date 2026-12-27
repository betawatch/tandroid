// default package

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ig2 implements qhe {
    public final /* synthetic */ y66 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ rx1 e;
    public final /* synthetic */ krd f;

    public /* synthetic */ ig2(y66 y66Var, int i, long j, long j2, rx1 rx1Var, krd krdVar) {
        this.a = y66Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = rx1Var;
        this.f = krdVar;
    }

    @Override // qhe
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        rx1 rx1Var = this.e;
        krd krdVar = this.f;
        if (intValue != 0) {
            c58.n(i).H(j, num.intValue(), j2);
            if (x51.a(rx1Var)) {
                x51.z(rx1Var, 5, num.intValue(), krdVar).j();
                return;
            }
            return;
        }
        if (kq7.w1(i).t2(j, j2, null)) {
            c58.n(i).G(j, j2, false);
        }
        if (x51.a(rx1Var)) {
            x51.z(rx1Var, 4, num.intValue(), krdVar).j();
        }
    }
}
