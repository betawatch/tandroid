// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class hq0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cxc b;

    public /* synthetic */ hq0(cxc cxcVar, byte b) {
        this.a = b;
        this.b = cxcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        cxc cxcVar = this.b;
        switch (b) {
            case 0:
                cxcVar.a(null);
                break;
            case 1:
                cxcVar.a(null);
                break;
            case 2:
                cn.g3(new hq0(cxcVar, b2));
                break;
            case 3:
                ba1.l0 = false;
                long v0 = ba1.v0(mk4.k(4), 5);
                long v02 = ba1.v0(mk4.k(4), 4);
                long v03 = ba1.v0(mk4.k(100), 0) + ba1.v0(mk4.k(0), 0);
                long v04 = ba1.v0(mk4.k(101), 0) + ba1.v0(mk4.k(2), 0);
                long v05 = ba1.v0(mk4.k(5), 1) + ba1.v0(mk4.k(3), 1);
                long v06 = ba1.v0(mk4.k(5), 2) + ba1.v0(mk4.k(3), 2);
                long v07 = ba1.v0(mk4.k(4), 3) + ba1.v0(new File(mk4.k(4), "acache"), 0);
                long v08 = ba1.v0(mk4.k(1), 0);
                long v09 = ba1.v0(mk4.k(6), 0);
                long v010 = ba1.v0(cn.R0(), 1);
                boolean z = e41.a;
                long j = v0 + v02 + v04 + v08 + v03 + v05 + v06 + v07 + v09 + v010;
                ba1.n0 = Long.valueOf(j);
                ba1.m0 = System.currentTimeMillis();
                if (!ba1.l0) {
                    cn.g3(new rg(cxcVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (cxcVar != null) {
                    cxcVar.a(null);
                    break;
                }
                break;
            case 5:
                if (cxcVar != null) {
                    cxcVar.a(null);
                    break;
                }
                break;
            case 6:
                if (cxcVar != null) {
                    cxcVar.a(null);
                    break;
                }
                break;
            case 7:
                if (cxcVar != null) {
                    cxcVar.a(null);
                    break;
                }
                break;
            case 8:
                if (cxcVar != null) {
                    cxcVar.a(null);
                    break;
                }
                break;
            case 9:
                cxcVar.a(null);
                break;
            case 10:
                if (cxcVar != null) {
                    cxcVar.a(null);
                    break;
                }
                break;
            case 11:
                if (cxcVar != null) {
                    cxcVar.a(null);
                    break;
                }
                break;
            case 12:
                int i = ShortcutResultReceiver.a;
                cxcVar.a(Boolean.TRUE);
                break;
            case 13:
                cxcVar.a(1);
                break;
            case 14:
                cxcVar.a(LaunchActivity.T());
                break;
            case 15:
                cxcVar.a("Wallet engine is closed");
                break;
            case 16:
                cxcVar.a(null);
                break;
            default:
                cxcVar.a(null);
                break;
        }
    }
}
