// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class i4b implements kyc {
    public final /* synthetic */ k4b a;
    public final /* synthetic */ kyc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ i4b(k4b k4bVar, kyc kycVar, long j, boolean z) {
        this.a = k4bVar;
        this.b = kycVar;
        this.c = j;
        this.d = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if ((r5 instanceof org.telegram.tgnet.tl.TL_account.simBindPromptPermission) == false) goto L15;
     */
    @Override // kyc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        k4b k4bVar = this.a;
        kyc kycVar = this.b;
        long j = this.c;
        boolean z = this.d;
        int i = 2;
        if (!((Boolean) obj).booleanValue()) {
            k4bVar.l(2, kycVar);
            return;
        }
        TL_account.simBindState simbindstate = k4bVar.c;
        if (!k4bVar.a && !k4bVar.p()) {
            if (simbindstate != null) {
                TL_account.SimBindPrompt simBindPrompt = simbindstate.prompt;
                if (!(simBindPrompt instanceof TL_account.simBindPromptBind)) {
                }
            }
            k4bVar.l(0, kycVar);
            return;
        }
        boolean z2 = true;
        if (simbindstate != null && simbindstate.last_seq >= j) {
            i = 1;
        } else if (!z) {
            StringBuilder o = j19.o(j, "verify: report ", " not taken, last_seq ");
            o.append(simbindstate != null ? simbindstate.last_seq : 0L);
            k4bVar.v(o.toString());
            long d = k4bVar.d("recovery", true);
            if (d == 0) {
                k4bVar.l(2, kycVar);
                return;
            } else {
                k4bVar.K = d;
                k4bVar.L = new i4b(k4bVar, kycVar, d, z2);
                return;
            }
        }
        k4bVar.l(i, kycVar);
    }
}
