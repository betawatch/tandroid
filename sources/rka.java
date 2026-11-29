// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rka implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ska b;
    public final /* synthetic */ String c;

    public /* synthetic */ rka(ska skaVar, String str, byte b) {
        this.a = b;
        this.b = skaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ska skaVar = this.b;
                String str = this.c;
                skaVar.getClass();
                hm.c3(new rka(skaVar, str, b));
                break;
            default:
                ska skaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                skaVar2.f = null;
                if (!de2.T(skaVar2.n) && skaVar2.s.g1 != null) {
                    arrayList = new ArrayList(skaVar2.s.g1.participants.participants);
                }
                skaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.c(new cu9(skaVar2, str2, arrayList, (byte) 16));
                } else {
                    skaVar2.r = 1;
                }
                skaVar2.e.g(str2, false, false, true, false, de2.T(skaVar2.n) ? skaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}
