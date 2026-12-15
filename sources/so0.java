// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class so0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zmc b;

    public /* synthetic */ so0(zmc zmcVar, byte b) {
        this.a = b;
        this.b = zmcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        zmc zmcVar = this.b;
        switch (b) {
            case 0:
                zmcVar.a(null);
                break;
            case 1:
                zmcVar.a(null);
                break;
            case 2:
                bm.f3(new so0(zmcVar, b2));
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
                    bm.f3(new qf(zmcVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (zmcVar != null) {
                    zmcVar.a(null);
                    break;
                }
                break;
            case 5:
                if (zmcVar != null) {
                    zmcVar.a(null);
                    break;
                }
                break;
            case 6:
                if (zmcVar != null) {
                    zmcVar.a(null);
                    break;
                }
                break;
            case 7:
                if (zmcVar != null) {
                    zmcVar.a(null);
                    break;
                }
                break;
            case 8:
                if (zmcVar != null) {
                    zmcVar.a(null);
                    break;
                }
                break;
            case 9:
                zmcVar.a(null);
                break;
            case 10:
                if (zmcVar != null) {
                    zmcVar.a(null);
                    break;
                }
                break;
            case 11:
                if (zmcVar != null) {
                    zmcVar.a(null);
                    break;
                }
                break;
            case 12:
                int i = ShortcutResultReceiver.a;
                zmcVar.a(Boolean.TRUE);
                break;
            case 13:
                zmcVar.a(LaunchActivity.S());
                break;
            case 14:
                zmcVar.a("Wallet engine is closed");
                break;
            case 15:
                zmcVar.a(null);
                break;
            default:
                zmcVar.a(null);
                break;
        }
    }
}
