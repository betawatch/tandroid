// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qla implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rla b;
    public final /* synthetic */ String c;

    public /* synthetic */ qla(rla rlaVar, String str, byte b) {
        this.a = b;
        this.b = rlaVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                rla rlaVar = this.b;
                String str = this.c;
                rlaVar.getClass();
                hl.d3(new qla(rlaVar, str, b));
                break;
            default:
                rla rlaVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                rlaVar2.f = null;
                if (!gd2.T(rlaVar2.n) && rlaVar2.s.g1 != null) {
                    arrayList = new ArrayList(rlaVar2.s.g1.participants.participants);
                }
                rlaVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.c(new oq9(rlaVar2, str2, arrayList, (byte) 22));
                } else {
                    rlaVar2.r = 1;
                }
                rlaVar2.e.g(str2, false, false, true, false, gd2.T(rlaVar2.n) ? rlaVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}
