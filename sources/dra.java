// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dra implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ era b;
    public final /* synthetic */ String c;

    public /* synthetic */ dra(era eraVar, String str, byte b) {
        this.a = b;
        this.b = eraVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                era eraVar = this.b;
                String str = this.c;
                eraVar.getClass();
                bm.f3(new dra(eraVar, str, b));
                break;
            default:
                era eraVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                eraVar2.f = null;
                if (!bf2.T(eraVar2.n) && eraVar2.s.g1 != null) {
                    arrayList = new ArrayList(eraVar2.s.g1.participants.participants);
                }
                eraVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new aq9(eraVar2, str2, arrayList, (byte) 26));
                } else {
                    eraVar2.r = 1;
                }
                eraVar2.e.g(str2, false, false, true, false, bf2.T(eraVar2.n) ? eraVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}
