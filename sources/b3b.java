// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class b3b implements ege {
    public final /* synthetic */ d3b a;
    public final /* synthetic */ ege b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ b3b(d3b d3bVar, ege egeVar, long j, boolean z) {
        this.a = d3bVar;
        this.b = egeVar;
        this.c = j;
        this.d = z;
    }

    @Override // ege
    public final void a(Object obj) {
        n7c n7cVar;
        d3b d3bVar = this.a;
        ege egeVar = this.b;
        long j = this.c;
        boolean z = this.d;
        int i = 2;
        if (!((Boolean) obj).booleanValue()) {
            d3bVar.l(2, egeVar);
            return;
        }
        TL_account.simBindState simbindstate = d3bVar.c;
        if (!d3bVar.a && !d3bVar.p() && (simbindstate == null || ((n7cVar = simbindstate.prompt) != n7c.a && n7cVar != n7c.b))) {
            d3bVar.l(0, egeVar);
            return;
        }
        boolean z2 = true;
        if (simbindstate != null && simbindstate.last_seq >= j) {
            i = 1;
        } else if (!z) {
            StringBuilder o = g09.o(j, "verify: report ", " not taken, last_seq ");
            o.append(simbindstate != null ? simbindstate.last_seq : 0L);
            d3bVar.v(o.toString());
            long d = d3bVar.d("recovery", true);
            if (d == 0) {
                d3bVar.l(2, egeVar);
                return;
            } else {
                d3bVar.K = d;
                d3bVar.L = new b3b(d3bVar, egeVar, d, z2);
                return;
            }
        }
        d3bVar.l(i, egeVar);
    }
}
