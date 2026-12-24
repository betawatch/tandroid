// default package

import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qwa implements cqc {
    public final /* synthetic */ swa a;
    public final /* synthetic */ cqc b;
    public final /* synthetic */ long c;
    public final /* synthetic */ boolean d;

    public /* synthetic */ qwa(swa swaVar, cqc cqcVar, long j, boolean z) {
        this.a = swaVar;
        this.b = cqcVar;
        this.c = j;
        this.d = z;
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002b, code lost:
    
        if ((r5 instanceof org.telegram.tgnet.tl.TL_account.simBindPromptPermission) == false) goto L15;
     */
    @Override // cqc
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Object obj) {
        swa swaVar = this.a;
        cqc cqcVar = this.b;
        long j = this.c;
        boolean z = this.d;
        int i = 2;
        if (!((Boolean) obj).booleanValue()) {
            swaVar.l(2, cqcVar);
            return;
        }
        TL_account.simBindState simbindstate = swaVar.c;
        if (!swaVar.a && !swaVar.p()) {
            if (simbindstate != null) {
                TL_account.SimBindPrompt simBindPrompt = simbindstate.prompt;
                if (!(simBindPrompt instanceof TL_account.simBindPromptBind)) {
                }
            }
            swaVar.l(0, cqcVar);
            return;
        }
        boolean z2 = true;
        if (simbindstate != null && simbindstate.last_seq >= j) {
            i = 1;
        } else if (!z) {
            StringBuilder o = vu8.o(j, "verify: report ", " not taken, last_seq ");
            o.append(simbindstate != null ? simbindstate.last_seq : 0L);
            swaVar.v(o.toString());
            long d = swaVar.d("recovery", true);
            if (d == 0) {
                swaVar.l(2, cqcVar);
                return;
            } else {
                swaVar.H = d;
                swaVar.I = new qwa(swaVar, cqcVar, d, z2);
                return;
            }
        }
        swaVar.l(i, cqcVar);
    }
}
