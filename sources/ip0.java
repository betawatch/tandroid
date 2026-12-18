// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ip0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yvc b;

    public /* synthetic */ ip0(yvc yvcVar, byte b) {
        this.a = b;
        this.b = yvcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        yvc yvcVar = this.b;
        switch (b) {
            case 0:
                yvcVar.a(null);
                break;
            case 1:
                yvcVar.a(null);
                break;
            case 2:
                cm.f3(new ip0(yvcVar, b2));
                break;
            case 3:
                c91.l0 = false;
                long u0 = c91.u0(kj4.k(4), 5);
                long u02 = c91.u0(kj4.k(4), 4);
                long u03 = c91.u0(kj4.k(100), 0) + c91.u0(kj4.k(0), 0);
                long u04 = c91.u0(kj4.k(101), 0) + c91.u0(kj4.k(2), 0);
                long u05 = c91.u0(kj4.k(5), 1) + c91.u0(kj4.k(3), 1);
                long u06 = c91.u0(kj4.k(5), 2) + c91.u0(kj4.k(3), 2);
                long u07 = c91.u0(kj4.k(4), 3) + c91.u0(new File(kj4.k(4), "acache"), 0);
                long u08 = c91.u0(kj4.k(1), 0);
                long u09 = c91.u0(kj4.k(6), 0);
                long u010 = c91.u0(cm.Q0(), 1);
                boolean z = g31.a;
                long j = u0 + u02 + u04 + u08 + u03 + u05 + u06 + u07 + u09 + u010;
                c91.n0 = Long.valueOf(j);
                c91.m0 = System.currentTimeMillis();
                if (!c91.l0) {
                    cm.f3(new rf(yvcVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (yvcVar != null) {
                    yvcVar.a(null);
                    break;
                }
                break;
            case 5:
                if (yvcVar != null) {
                    yvcVar.a(null);
                    break;
                }
                break;
            case 6:
                if (yvcVar != null) {
                    yvcVar.a(null);
                    break;
                }
                break;
            case 7:
                if (yvcVar != null) {
                    yvcVar.a(null);
                    break;
                }
                break;
            case 8:
                if (yvcVar != null) {
                    yvcVar.a(null);
                    break;
                }
                break;
            case 9:
                yvcVar.a(null);
                break;
            case 10:
                if (yvcVar != null) {
                    yvcVar.a(null);
                    break;
                }
                break;
            case 11:
                if (yvcVar != null) {
                    yvcVar.a(null);
                    break;
                }
                break;
            case 12:
                int i = ShortcutResultReceiver.a;
                yvcVar.a(Boolean.TRUE);
                break;
            case 13:
                yvcVar.a(LaunchActivity.S());
                break;
            case 14:
                yvcVar.a("Wallet engine is closed");
                break;
            case 15:
                yvcVar.a(null);
                break;
            default:
                yvcVar.a(null);
                break;
        }
    }
}
