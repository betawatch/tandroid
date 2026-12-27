// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mza implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nza b;
    public final /* synthetic */ String c;

    public /* synthetic */ mza(nza nzaVar, String str, byte b) {
        this.a = b;
        this.b = nzaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                nza nzaVar = this.b;
                String str = this.c;
                nzaVar.getClass();
                an.h3(new mza(nzaVar, str, b));
                break;
            default:
                nza nzaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                nzaVar2.f = null;
                if (!xg2.T(nzaVar2.n) && nzaVar2.s.W0 != null) {
                    arrayList = new ArrayList(nzaVar2.s.W0.participants.participants);
                }
                nzaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new hxa(nzaVar2, str2, arrayList, (byte) 3));
                } else {
                    nzaVar2.r = 1;
                }
                nzaVar2.e.g(str2, false, false, true, false, xg2.T(nzaVar2.n) ? nzaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}
