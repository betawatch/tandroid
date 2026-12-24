// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qo0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cqc b;

    public /* synthetic */ qo0(cqc cqcVar, byte b) {
        this.a = b;
        this.b = cqcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        cqc cqcVar = this.b;
        switch (b) {
            case 0:
                cqcVar.a(null);
                break;
            case 1:
                cqcVar.a(null);
                break;
            case 2:
                bm.g3(new qo0(cqcVar, b2));
                break;
            case 3:
                i81.i0 = false;
                long n0 = i81.n0(uf4.k(4), 5);
                long n02 = i81.n0(uf4.k(4), 4);
                long n03 = i81.n0(uf4.k(100), 0) + i81.n0(uf4.k(0), 0);
                long n04 = i81.n0(uf4.k(101), 0) + i81.n0(uf4.k(2), 0);
                long n05 = i81.n0(uf4.k(5), 1) + i81.n0(uf4.k(3), 1);
                long n06 = i81.n0(uf4.k(5), 2) + i81.n0(uf4.k(3), 2);
                long n07 = i81.n0(uf4.k(4), 3) + i81.n0(new File(uf4.k(4), "acache"), 0);
                long n08 = i81.n0(uf4.k(1), 0);
                long n09 = i81.n0(uf4.k(6), 0);
                long n010 = i81.n0(bm.R0(), 1);
                boolean z = l21.a;
                long j = n0 + n02 + n04 + n08 + n03 + n05 + n06 + n07 + n09 + n010;
                i81.k0 = Long.valueOf(j);
                i81.j0 = System.currentTimeMillis();
                if (!i81.i0) {
                    bm.g3(new qf(cqcVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (cqcVar != null) {
                    cqcVar.a(null);
                    break;
                }
                break;
            case 5:
                if (cqcVar != null) {
                    cqcVar.a(null);
                    break;
                }
                break;
            case 6:
                if (cqcVar != null) {
                    cqcVar.a(null);
                    break;
                }
                break;
            case 7:
                if (cqcVar != null) {
                    cqcVar.a(null);
                    break;
                }
                break;
            case 8:
                if (cqcVar != null) {
                    cqcVar.a(null);
                    break;
                }
                break;
            case 9:
                cqcVar.a(null);
                break;
            case 10:
                if (cqcVar != null) {
                    cqcVar.a(null);
                    break;
                }
                break;
            case 11:
                if (cqcVar != null) {
                    cqcVar.a(null);
                    break;
                }
                break;
            case 12:
                int i = ShortcutResultReceiver.a;
                cqcVar.a(Boolean.TRUE);
                break;
            case 13:
                cqcVar.a(1);
                break;
            case 14:
                cqcVar.a(LaunchActivity.T());
                break;
            case 15:
                cqcVar.a("Wallet engine is closed");
                break;
            case 16:
                cqcVar.a(null);
                break;
            default:
                cqcVar.a(null);
                break;
        }
    }
}
