// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class i3b implements cxc {
    public final /* synthetic */ k3b a;
    public final /* synthetic */ cxc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ i3b(k3b k3bVar, cxc cxcVar, long j, boolean z) {
        this.a = k3bVar;
        this.b = cxcVar;
        this.c = j;
        this.d = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if ((r5 instanceof org.telegram.tgnet.tl.TL_account.simBindPromptPermission) == false) goto L15;
     */
    @Override // cxc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        k3b k3bVar = this.a;
        cxc cxcVar = this.b;
        long j = this.c;
        boolean z = this.d;
        int i = 2;
        if (!((Boolean) obj).booleanValue()) {
            k3bVar.l(2, cxcVar);
            return;
        }
        TL_account.simBindState simbindstate = k3bVar.c;
        if (!k3bVar.a && !k3bVar.p()) {
            if (simbindstate != null) {
                TL_account.SimBindPrompt simBindPrompt = simbindstate.prompt;
                if (!(simBindPrompt instanceof TL_account.simBindPromptBind)) {
                }
            }
            k3bVar.l(0, cxcVar);
            return;
        }
        boolean z2 = true;
        if (simbindstate != null && simbindstate.last_seq >= j) {
            i = 1;
        } else if (!z) {
            StringBuilder o = k09.o(j, "verify: report ", " not taken, last_seq ");
            o.append(simbindstate != null ? simbindstate.last_seq : 0L);
            k3bVar.v(o.toString());
            long d = k3bVar.d("recovery", true);
            if (d == 0) {
                k3bVar.l(2, cxcVar);
                return;
            } else {
                k3bVar.K = d;
                k3bVar.L = new i3b(k3bVar, cxcVar, d, z2);
                return;
            }
        }
        k3bVar.l(i, cxcVar);
    }
}
