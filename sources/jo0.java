// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rfc b;

    public /* synthetic */ jo0(rfc rfcVar, byte b) {
        this.a = b;
        this.b = rfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        rfc rfcVar = this.b;
        switch (b) {
            case 0:
                rfcVar.a(null);
                break;
            case 1:
                rfcVar.a(null);
                break;
            case 2:
                hm.c3(new jo0(rfcVar, b2));
                break;
            case 3:
                z71.i0 = false;
                long n0 = z71.n0(ad4.j(4), 5);
                long n02 = z71.n0(ad4.j(4), 4);
                long n03 = z71.n0(ad4.j(100), 0) + z71.n0(ad4.j(0), 0);
                long n04 = z71.n0(ad4.j(101), 0) + z71.n0(ad4.j(2), 0);
                long n05 = z71.n0(ad4.j(5), 1) + z71.n0(ad4.j(3), 1);
                long n06 = z71.n0(ad4.j(5), 2) + z71.n0(ad4.j(3), 2);
                long n07 = z71.n0(ad4.j(4), 3) + z71.n0(new File(ad4.j(4), "acache"), 0);
                long n08 = z71.n0(ad4.j(1), 0);
                long n09 = z71.n0(ad4.j(6), 0);
                long n010 = z71.n0(hm.O0(), 1);
                boolean z = f21.a;
                long j = n0 + n02 + n04 + n08 + n03 + n05 + n06 + n07 + n09 + n010;
                z71.k0 = Long.valueOf(j);
                z71.j0 = System.currentTimeMillis();
                if (!z71.i0) {
                    hm.c3(new wf(rfcVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (rfcVar != null) {
                    rfcVar.a(null);
                    break;
                }
                break;
            case 5:
                if (rfcVar != null) {
                    rfcVar.a(null);
                    break;
                }
                break;
            case 6:
                if (rfcVar != null) {
                    rfcVar.a(null);
                    break;
                }
                break;
            case 7:
                if (rfcVar != null) {
                    rfcVar.a(null);
                    break;
                }
                break;
            case 8:
                if (rfcVar != null) {
                    rfcVar.a(null);
                    break;
                }
                break;
            case 9:
                rfcVar.a(null);
                break;
            case 10:
                if (rfcVar != null) {
                    rfcVar.a(null);
                    break;
                }
                break;
            case 11:
                if (rfcVar != null) {
                    rfcVar.a(null);
                    break;
                }
                break;
            case 12:
                rfcVar.a(new h2b());
                break;
            case 13:
                int i = ShortcutResultReceiver.a;
                rfcVar.a(Boolean.TRUE);
                break;
            case 14:
                rfcVar.a(LaunchActivity.S());
                break;
            case 15:
                rfcVar.a("Wallet engine is closed");
                break;
            case 16:
                rfcVar.a(null);
                break;
            default:
                rfcVar.a(null);
                break;
        }
    }
}
