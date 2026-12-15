// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cnc b;

    public /* synthetic */ so0(cnc cncVar, byte b) {
        this.a = b;
        this.b = cncVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        cnc cncVar = this.b;
        switch (b) {
            case 0:
                cncVar.a(null);
                break;
            case 1:
                cncVar.a(null);
                break;
            case 2:
                bm.f3(new so0(cncVar, b2));
                break;
            case 3:
                l81.i0 = false;
                long o0 = l81.o0(xf4.k(4), 5);
                long o02 = l81.o0(xf4.k(4), 4);
                long o03 = l81.o0(xf4.k(100), 0) + l81.o0(xf4.k(0), 0);
                long o04 = l81.o0(xf4.k(101), 0) + l81.o0(xf4.k(2), 0);
                long o05 = l81.o0(xf4.k(5), 1) + l81.o0(xf4.k(3), 1);
                long o06 = l81.o0(xf4.k(5), 2) + l81.o0(xf4.k(3), 2);
                long o07 = l81.o0(xf4.k(4), 3) + l81.o0(new File(xf4.k(4), "acache"), 0);
                long o08 = l81.o0(xf4.k(1), 0);
                long o09 = l81.o0(xf4.k(6), 0);
                long o010 = l81.o0(bm.Q0(), 1);
                boolean z = o21.a;
                long j = o0 + o02 + o04 + o08 + o03 + o05 + o06 + o07 + o09 + o010;
                l81.k0 = Long.valueOf(j);
                l81.j0 = System.currentTimeMillis();
                if (!l81.i0) {
                    bm.f3(new qf(cncVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (cncVar != null) {
                    cncVar.a(null);
                    break;
                }
                break;
            case 5:
                if (cncVar != null) {
                    cncVar.a(null);
                    break;
                }
                break;
            case 6:
                if (cncVar != null) {
                    cncVar.a(null);
                    break;
                }
                break;
            case 7:
                if (cncVar != null) {
                    cncVar.a(null);
                    break;
                }
                break;
            case 8:
                if (cncVar != null) {
                    cncVar.a(null);
                    break;
                }
                break;
            case 9:
                cncVar.a(null);
                break;
            case 10:
                if (cncVar != null) {
                    cncVar.a(null);
                    break;
                }
                break;
            case 11:
                if (cncVar != null) {
                    cncVar.a(null);
                    break;
                }
                break;
            case 12:
                int i = ShortcutResultReceiver.a;
                cncVar.a(Boolean.TRUE);
                break;
            case 13:
                cncVar.a(LaunchActivity.S());
                break;
            case 14:
                cncVar.a("Wallet engine is closed");
                break;
            case 15:
                cncVar.a(null);
                break;
            default:
                cncVar.a(null);
                break;
        }
    }
}
