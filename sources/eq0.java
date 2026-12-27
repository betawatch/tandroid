// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class eq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ege b;

    public /* synthetic */ eq0(ege egeVar, byte b) {
        this.a = b;
        this.b = egeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ege egeVar = this.b;
        switch (b) {
            case 0:
                egeVar.a(null);
                break;
            case 1:
                egeVar.a(null);
                break;
            case 2:
                an.h3(new eq0(egeVar, b2));
                break;
            case 3:
                w91.l0 = false;
                long v0 = w91.v0(gk4.k(4), 5);
                long v02 = w91.v0(gk4.k(4), 4);
                long v03 = w91.v0(gk4.k(100), 0) + w91.v0(gk4.k(0), 0);
                long v04 = w91.v0(gk4.k(101), 0) + w91.v0(gk4.k(2), 0);
                long v05 = w91.v0(gk4.k(5), 1) + w91.v0(gk4.k(3), 1);
                long v06 = w91.v0(gk4.k(5), 2) + w91.v0(gk4.k(3), 2);
                long v07 = w91.v0(gk4.k(4), 3) + w91.v0(new File(gk4.k(4), "acache"), 0);
                long v08 = w91.v0(gk4.k(1), 0);
                long v09 = w91.v0(gk4.k(6), 0);
                long v010 = w91.v0(an.R0(), 1);
                boolean z = z31.a;
                long j = v0 + v02 + v04 + v08 + v03 + v05 + v06 + v07 + v09 + v010;
                w91.n0 = Long.valueOf(j);
                w91.m0 = System.currentTimeMillis();
                if (!w91.l0) {
                    an.h3(new qg(egeVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (egeVar != null) {
                    egeVar.a(null);
                    break;
                }
                break;
            case 5:
                if (egeVar != null) {
                    egeVar.a(null);
                    break;
                }
                break;
            case 6:
                if (egeVar != null) {
                    egeVar.a(null);
                    break;
                }
                break;
            case 7:
                if (egeVar != null) {
                    egeVar.a(null);
                    break;
                }
                break;
            case 8:
                if (egeVar != null) {
                    egeVar.a(null);
                    break;
                }
                break;
            case 9:
                egeVar.a(null);
                break;
            case 10:
                if (egeVar != null) {
                    egeVar.a(null);
                    break;
                }
                break;
            case 11:
                if (egeVar != null) {
                    egeVar.a(null);
                    break;
                }
                break;
            case 12:
                int i = ShortcutResultReceiver.a;
                egeVar.a(Boolean.TRUE);
                break;
            case 13:
                egeVar.a(1);
                break;
            case 14:
                egeVar.a(LaunchActivity.T());
                break;
            case 15:
                egeVar.a("Wallet engine is closed");
                break;
            case 16:
                egeVar.a(null);
                break;
            default:
                egeVar.a(null);
                break;
        }
    }
}
