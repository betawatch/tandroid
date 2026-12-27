// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qhe b;

    public /* synthetic */ eq0(qhe qheVar, byte b) {
        this.a = b;
        this.b = qheVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        qhe qheVar = this.b;
        switch (b) {
            case 0:
                qheVar.a(null);
                break;
            case 1:
                qheVar.a(null);
                break;
            case 2:
                an.h3(new eq0(qheVar, b2));
                break;
            case 3:
                x91.l0 = false;
                long v0 = x91.v0(hk4.k(4), 5);
                long v02 = x91.v0(hk4.k(4), 4);
                long v03 = x91.v0(hk4.k(100), 0) + x91.v0(hk4.k(0), 0);
                long v04 = x91.v0(hk4.k(101), 0) + x91.v0(hk4.k(2), 0);
                long v05 = x91.v0(hk4.k(5), 1) + x91.v0(hk4.k(3), 1);
                long v06 = x91.v0(hk4.k(5), 2) + x91.v0(hk4.k(3), 2);
                long v07 = x91.v0(hk4.k(4), 3) + x91.v0(new File(hk4.k(4), "acache"), 0);
                long v08 = x91.v0(hk4.k(1), 0);
                long v09 = x91.v0(hk4.k(6), 0);
                long v010 = x91.v0(an.R0(), 1);
                boolean z = a41.a;
                long j = v0 + v02 + v04 + v08 + v03 + v05 + v06 + v07 + v09 + v010;
                x91.n0 = Long.valueOf(j);
                x91.m0 = System.currentTimeMillis();
                if (!x91.l0) {
                    an.h3(new qg(qheVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (qheVar != null) {
                    qheVar.a(null);
                    break;
                }
                break;
            case 5:
                if (qheVar != null) {
                    qheVar.a(null);
                    break;
                }
                break;
            case 6:
                if (qheVar != null) {
                    qheVar.a(null);
                    break;
                }
                break;
            case 7:
                if (qheVar != null) {
                    qheVar.a(null);
                    break;
                }
                break;
            case 8:
                if (qheVar != null) {
                    qheVar.a(null);
                    break;
                }
                break;
            case 9:
                qheVar.a(null);
                break;
            case 10:
                if (qheVar != null) {
                    qheVar.a(null);
                    break;
                }
                break;
            case 11:
                if (qheVar != null) {
                    qheVar.a(null);
                    break;
                }
                break;
            case 12:
                int i = ShortcutResultReceiver.a;
                qheVar.a(Boolean.TRUE);
                break;
            case 13:
                qheVar.a(1);
                break;
            case 14:
                qheVar.a(LaunchActivity.T());
                break;
            case 15:
                qheVar.a("Wallet engine is closed");
                break;
            case 16:
                qheVar.a(null);
                break;
            default:
                qheVar.a(null);
                break;
        }
    }
}
