// default package

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class pg2 implements cxc {
    public final /* synthetic */ d76 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ wx1 e;
    public final /* synthetic */ z6c f;

    public /* synthetic */ pg2(d76 d76Var, int i, long j, long j2, wx1 wx1Var, z6c z6cVar) {
        this.a = d76Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = wx1Var;
        this.f = z6cVar;
    }

    @Override // cxc
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        wx1 wx1Var = this.e;
        z6c z6cVar = this.f;
        if (intValue != 0) {
            t48.n(i).H(j, num.intValue(), j2);
            if (b61.a(wx1Var)) {
                b61.z(wx1Var, 5, num.intValue(), z6cVar).j();
                return;
            }
            return;
        }
        if (cq7.w1(i).t2(j, j2, null)) {
            t48.n(i).G(j, j2, false);
        }
        if (b61.a(wx1Var)) {
            b61.z(wx1Var, 4, num.intValue(), z6cVar).j();
        }
    }
}
