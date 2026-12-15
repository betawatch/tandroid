// default package

import java.util.ArrayList;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class hra implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ira b;
    public final /* synthetic */ String c;

    public /* synthetic */ hra(ira iraVar, String str, byte b) {
        this.a = b;
        this.b = iraVar;
        this.c = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ira iraVar = this.b;
                String str = this.c;
                iraVar.getClass();
                bm.f3(new hra(iraVar, str, b));
                break;
            default:
                ira iraVar2 = this.b;
                String str2 = this.c;
                ArrayList arrayList = null;
                iraVar2.f = null;
                if (!bf2.T(iraVar2.n) && iraVar2.s.g1 != null) {
                    arrayList = new ArrayList(iraVar2.s.g1.participants.participants);
                }
                iraVar2.r = 2;
                if (arrayList != null) {
                    Utilities.g.b(new eq9(iraVar2, str2, arrayList, (byte) 26));
                } else {
                    iraVar2.r = 1;
                }
                iraVar2.e.g(str2, false, false, true, false, bf2.T(iraVar2.n) ? iraVar2.n.id : 0L, false, 2, 1);
                break;
        }
    }
}
