// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class go0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pic b;

    public /* synthetic */ go0(pic picVar, byte b) {
        this.a = b;
        this.b = picVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        pic picVar = this.b;
        switch (b) {
            case 0:
                picVar.a(null);
                break;
            case 1:
                picVar.a(null);
                break;
            case 2:
                ol.d3(new go0(picVar, b2));
                break;
            case 3:
                x71.i0 = false;
                long n0 = x71.n0(pe4.k(4), 5);
                long n02 = x71.n0(pe4.k(4), 4);
                long n03 = x71.n0(pe4.k(100), 0) + x71.n0(pe4.k(0), 0);
                long n04 = x71.n0(pe4.k(101), 0) + x71.n0(pe4.k(2), 0);
                long n05 = x71.n0(pe4.k(5), 1) + x71.n0(pe4.k(3), 1);
                long n06 = x71.n0(pe4.k(5), 2) + x71.n0(pe4.k(3), 2);
                long n07 = x71.n0(pe4.k(4), 3) + x71.n0(new File(pe4.k(4), "acache"), 0);
                long n08 = x71.n0(pe4.k(1), 0);
                long n09 = x71.n0(pe4.k(6), 0);
                long n010 = x71.n0(ol.P0(), 1);
                boolean z = d21.a;
                long j = n0 + n02 + n04 + n08 + n03 + n05 + n06 + n07 + n09 + n010;
                x71.k0 = Long.valueOf(j);
                x71.j0 = System.currentTimeMillis();
                if (!x71.i0) {
                    ol.d3(new cf(picVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (picVar != null) {
                    picVar.a(null);
                    break;
                }
                break;
            case 5:
                if (picVar != null) {
                    picVar.a(null);
                    break;
                }
                break;
            case 6:
                if (picVar != null) {
                    picVar.a(null);
                    break;
                }
                break;
            case 7:
                if (picVar != null) {
                    picVar.a(null);
                    break;
                }
                break;
            case 8:
                if (picVar != null) {
                    picVar.a(null);
                    break;
                }
                break;
            case 9:
                picVar.a(null);
                break;
            case 10:
                if (picVar != null) {
                    picVar.a(null);
                    break;
                }
                break;
            case 11:
                if (picVar != null) {
                    picVar.a(null);
                    break;
                }
                break;
            case 12:
                picVar.a(new e5b());
                break;
            case 13:
                int i = ShortcutResultReceiver.a;
                picVar.a(Boolean.TRUE);
                break;
            case 14:
                picVar.a(LaunchActivity.S());
                break;
            case 15:
                picVar.a("Wallet engine is closed");
                break;
            case 16:
                picVar.a(null);
                break;
            default:
                picVar.a(null);
                break;
        }
    }
}
