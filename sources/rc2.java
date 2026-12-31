// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class rc2 implements yjf {
    public final /* synthetic */ wx5 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ wu1 e;
    public final /* synthetic */ wue f;

    public /* synthetic */ rc2(wx5 wx5Var, int i, long j, long j2, wu1 wu1Var, wue wueVar) {
        this.a = wx5Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = wu1Var;
        this.f = wueVar;
    }

    @Override // yjf
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        wu1 wu1Var = this.e;
        wue wueVar = this.f;
        if (intValue != 0) {
            vu7.o(i).K(j, num.intValue(), j2);
            if (j41.a(wu1Var)) {
                j41.z(wu1Var, 5, num.intValue(), wueVar).j();
                return;
            }
            return;
        }
        if (gg7.w1(i).t2(j, j2, null)) {
            vu7.o(i).J(j, j2, false);
        }
        if (j41.a(wu1Var)) {
            j41.z(wu1Var, 4, num.intValue(), wueVar).j();
        }
    }
}
