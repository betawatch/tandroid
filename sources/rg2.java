// default package

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rg2 implements kyc {
    public final /* synthetic */ g76 a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ yx1 e;
    public final /* synthetic */ h8c f;

    public /* synthetic */ rg2(g76 g76Var, int i, long j, long j2, yx1 yx1Var, h8c h8cVar) {
        this.a = g76Var;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = yx1Var;
        this.f = h8cVar;
    }

    @Override // kyc
    public final void a(Object obj) {
        Integer num = (Integer) obj;
        this.a.v();
        int intValue = num.intValue();
        int i = this.b;
        long j = this.c;
        long j2 = this.d;
        yx1 yx1Var = this.e;
        h8c h8cVar = this.f;
        if (intValue != 0) {
            h58.n(i).H(j, num.intValue(), j2);
            if (d61.a(yx1Var)) {
                d61.z(yx1Var, 5, num.intValue(), h8cVar).j();
                return;
            }
            return;
        }
        if (pq7.v1(i).s2(j, j2, null)) {
            h58.n(i).G(j, j2, false);
        }
        if (d61.a(yx1Var)) {
            d61.z(yx1Var, 4, num.intValue(), h8cVar).j();
        }
    }
}
