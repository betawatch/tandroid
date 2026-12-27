// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class a4b implements qhe {
    public final /* synthetic */ c4b a;
    public final /* synthetic */ qhe b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ a4b(c4b c4bVar, qhe qheVar, long j, boolean z) {
        this.a = c4bVar;
        this.b = qheVar;
        this.c = j;
        this.d = z;
    }

    @Override // qhe
    public final void a(Object obj) {
        v8c v8cVar;
        c4b c4bVar = this.a;
        qhe qheVar = this.b;
        long j = this.c;
        boolean z = this.d;
        int i = 2;
        if (!((Boolean) obj).booleanValue()) {
            c4bVar.l(2, qheVar);
            return;
        }
        TL_account.simBindState simbindstate = c4bVar.c;
        if (!c4bVar.a && !c4bVar.p() && (simbindstate == null || ((v8cVar = simbindstate.prompt) != v8c.a && v8cVar != v8c.b))) {
            c4bVar.l(0, qheVar);
            return;
        }
        boolean z2 = true;
        if (simbindstate != null && simbindstate.last_seq >= j) {
            i = 1;
        } else if (!z) {
            StringBuilder o = g19.o(j, "verify: report ", " not taken, last_seq ");
            o.append(simbindstate != null ? simbindstate.last_seq : 0L);
            c4bVar.v(o.toString());
            long d = c4bVar.d("recovery", true);
            if (d == 0) {
                c4bVar.l(2, qheVar);
                return;
            } else {
                c4bVar.K = d;
                c4bVar.L = new a4b(c4bVar, qheVar, d, z2);
                return;
            }
        }
        c4bVar.l(i, qheVar);
    }
}
