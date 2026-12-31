// default package

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class foa implements yjf {
    public final /* synthetic */ hoa a;
    public final /* synthetic */ yjf b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ foa(hoa hoaVar, yjf yjfVar, long j, boolean z) {
        this.a = hoaVar;
        this.b = yjfVar;
        this.c = j;
        this.d = z;
    }

    @Override // yjf
    public final void a(Object obj) {
        awc awcVar;
        hoa hoaVar = this.a;
        yjf yjfVar = this.b;
        long j = this.c;
        boolean z = this.d;
        int i = 2;
        if (!((Boolean) obj).booleanValue()) {
            hoaVar.l(2, yjfVar);
            return;
        }
        hfd hfdVar = hoaVar.c;
        if (!hoaVar.a && !hoaVar.p() && (hfdVar == null || ((awcVar = hfdVar.prompt) != awc.a && awcVar != awc.b))) {
            hoaVar.l(0, yjfVar);
            return;
        }
        boolean z2 = true;
        if (hfdVar != null && hfdVar.last_seq >= j) {
            i = 1;
        } else if (!z) {
            StringBuilder o = qp8.o(j, "verify: report ", " not taken, last_seq ");
            o.append(hfdVar != null ? hfdVar.last_seq : 0L);
            hoaVar.v(o.toString());
            long d = hoaVar.d("recovery", true);
            if (d == 0) {
                hoaVar.l(2, yjfVar);
                return;
            } else {
                hoaVar.K = d;
                hoaVar.L = new foa(hoaVar, yjfVar, d, z2);
                return;
            }
        }
        hoaVar.l(i, yjfVar);
    }
}
