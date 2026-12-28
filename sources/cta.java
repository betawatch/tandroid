// default package

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class cta implements d8f {
    public final /* synthetic */ eta a;
    public final /* synthetic */ d8f b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ cta(eta etaVar, d8f d8fVar, long j, boolean z) {
        this.a = etaVar;
        this.b = d8fVar;
        this.c = j;
        this.d = z;
    }

    @Override // d8f
    public final void a(Object obj) {
        zoc zocVar;
        eta etaVar = this.a;
        d8f d8fVar = this.b;
        long j = this.c;
        boolean z = this.d;
        int i = 2;
        if (!((Boolean) obj).booleanValue()) {
            etaVar.l(2, d8fVar);
            return;
        }
        l4d l4dVar = etaVar.c;
        if (!etaVar.a && !etaVar.p() && (l4dVar == null || ((zocVar = l4dVar.prompt) != zoc.a && zocVar != zoc.b))) {
            etaVar.l(0, d8fVar);
            return;
        }
        boolean z2 = true;
        if (l4dVar != null && l4dVar.last_seq >= j) {
            i = 1;
        } else if (!z) {
            StringBuilder o = vs8.o(j, "verify: report ", " not taken, last_seq ");
            o.append(l4dVar != null ? l4dVar.last_seq : 0L);
            etaVar.v(o.toString());
            long d = etaVar.d("recovery", true);
            if (d == 0) {
                etaVar.l(2, d8fVar);
                return;
            } else {
                etaVar.K = d;
                etaVar.L = new cta(etaVar, d8fVar, d, z2);
                return;
            }
        }
        etaVar.l(i, d8fVar);
    }
}
