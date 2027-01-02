// default package

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class jja implements xjf {
    public final /* synthetic */ lja a;
    public final /* synthetic */ xjf b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ jja(lja ljaVar, xjf xjfVar, long j, boolean z) {
        this.a = ljaVar;
        this.b = xjfVar;
        this.c = j;
        this.d = z;
    }

    @Override // xjf
    public final void a(Object obj) {
        xvc xvcVar;
        lja ljaVar = this.a;
        xjf xjfVar = this.b;
        long j = this.c;
        boolean z = this.d;
        int i = 2;
        if (!((Boolean) obj).booleanValue()) {
            ljaVar.l(2, xjfVar);
            return;
        }
        kfd kfdVar = ljaVar.c;
        if (!ljaVar.a && !ljaVar.p() && (kfdVar == null || ((xvcVar = kfdVar.prompt) != xvc.a && xvcVar != xvc.b))) {
            ljaVar.l(0, xjfVar);
            return;
        }
        boolean z2 = true;
        if (kfdVar != null && kfdVar.last_seq >= j) {
            i = 1;
        } else if (!z) {
            StringBuilder o = qm8.o(j, "verify: report ", " not taken, last_seq ");
            o.append(kfdVar != null ? kfdVar.last_seq : 0L);
            ljaVar.v(o.toString());
            long d = ljaVar.d("recovery", true);
            if (d == 0) {
                ljaVar.l(2, xjfVar);
                return;
            } else {
                ljaVar.K = d;
                ljaVar.L = new jja(ljaVar, xjfVar, d, z2);
                return;
            }
        }
        ljaVar.l(i, xjfVar);
    }
}
