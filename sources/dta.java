// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dta implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ eta b;
    public final /* synthetic */ String c;

    public /* synthetic */ dta(eta etaVar, String str, byte b) {
        this.a = b;
        this.b = etaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                eta etaVar = this.b;
                String str = this.c;
                etaVar.getClass();
                bm.g3(new dta(etaVar, str, b));
                break;
            default:
                eta etaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                etaVar2.f = null;
                if (!bf2.T(etaVar2.n) && etaVar2.s.T0 != null) {
                    arrayList = new ArrayList(etaVar2.s.T0.participants.participants);
                }
                etaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new dra(etaVar2, str2, arrayList, (byte) 2));
                } else {
                    etaVar2.r = 1;
                }
                etaVar2.e.g(str2, false, false, true, false, bf2.T(etaVar2.n) ? etaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}
