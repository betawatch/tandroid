// default package

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class be2 implements ubf {
    public final /* synthetic */ h16 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ yv1 e;
    public final /* synthetic */ ule f;

    public /* synthetic */ be2(h16 h16Var, int i, long j, long j2, yv1 yv1Var, ule uleVar) {
        this.a = h16Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = yv1Var;
        this.f = uleVar;
    }

    @Override // ubf
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        yv1 yv1Var = this.e;
        ule uleVar = this.f;
        if (intValue != 0) {
            dz7.n(i).H(j, num.intValue(), j2);
            if (v41.a(yv1Var)) {
                v41.z(yv1Var, 5, num.intValue(), uleVar).j();
                return;
            }
            return;
        }
        if (mk7.w1(i).t2(j, j2, null)) {
            dz7.n(i).G(j, j2, false);
        }
        if (v41.a(yv1Var)) {
            v41.z(yv1Var, 4, num.intValue(), uleVar).j();
        }
    }
}
