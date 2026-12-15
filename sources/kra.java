// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kra implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lra b;
    public final /* synthetic */ String c;

    public /* synthetic */ kra(lra lraVar, String str, byte b) {
        this.a = b;
        this.b = lraVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                lra lraVar = this.b;
                String str = this.c;
                lraVar.getClass();
                bm.f3(new kra(lraVar, str, b));
                break;
            default:
                lra lraVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                lraVar2.f = null;
                if (!bf2.T(lraVar2.n) && lraVar2.s.g1 != null) {
                    arrayList = new ArrayList(lraVar2.s.g1.participants.participants);
                }
                lraVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new hq9(lraVar2, str2, arrayList, (byte) 26));
                } else {
                    lraVar2.r = 1;
                }
                lraVar2.e.g(str2, false, false, true, false, bf2.T(lraVar2.n) ? lraVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}
