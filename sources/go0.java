// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class go0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qic b;

    public /* synthetic */ go0(qic qicVar, byte b) {
        this.a = b;
        this.b = qicVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        qic qicVar = this.b;
        switch (b) {
            case 0:
                qicVar.a(null);
                break;
            case 1:
                qicVar.a(null);
                break;
            case 2:
                ol.d3(new go0(qicVar, b2));
                break;
            case 3:
                x71.i0 = false;
                long n0 = x71.n0(qe4.k(4), 5);
                long n02 = x71.n0(qe4.k(4), 4);
                long n03 = x71.n0(qe4.k(100), 0) + x71.n0(qe4.k(0), 0);
                long n04 = x71.n0(qe4.k(101), 0) + x71.n0(qe4.k(2), 0);
                long n05 = x71.n0(qe4.k(5), 1) + x71.n0(qe4.k(3), 1);
                long n06 = x71.n0(qe4.k(5), 2) + x71.n0(qe4.k(3), 2);
                long n07 = x71.n0(qe4.k(4), 3) + x71.n0(new File(qe4.k(4), "acache"), 0);
                long n08 = x71.n0(qe4.k(1), 0);
                long n09 = x71.n0(qe4.k(6), 0);
                long n010 = x71.n0(ol.P0(), 1);
                boolean z = d21.a;
                long j = n0 + n02 + n04 + n08 + n03 + n05 + n06 + n07 + n09 + n010;
                x71.k0 = Long.valueOf(j);
                x71.j0 = System.currentTimeMillis();
                if (!x71.i0) {
                    ol.d3(new cf(qicVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (qicVar != null) {
                    qicVar.a(null);
                    break;
                }
                break;
            case 5:
                if (qicVar != null) {
                    qicVar.a(null);
                    break;
                }
                break;
            case 6:
                if (qicVar != null) {
                    qicVar.a(null);
                    break;
                }
                break;
            case 7:
                if (qicVar != null) {
                    qicVar.a(null);
                    break;
                }
                break;
            case 8:
                if (qicVar != null) {
                    qicVar.a(null);
                    break;
                }
                break;
            case 9:
                qicVar.a(null);
                break;
            case 10:
                if (qicVar != null) {
                    qicVar.a(null);
                    break;
                }
                break;
            case 11:
                if (qicVar != null) {
                    qicVar.a(null);
                    break;
                }
                break;
            case 12:
                qicVar.a(new f5b());
                break;
            case 13:
                int i = ShortcutResultReceiver.a;
                qicVar.a(Boolean.TRUE);
                break;
            case 14:
                qicVar.a(LaunchActivity.S());
                break;
            case 15:
                qicVar.a("Wallet engine is closed");
                break;
            case 16:
                qicVar.a(null);
                break;
            default:
                qicVar.a(null);
                break;
        }
    }
}
