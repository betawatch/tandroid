// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ho0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fkc b;

    public /* synthetic */ ho0(fkc fkcVar, byte b) {
        this.a = b;
        this.b = fkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        fkc fkcVar = this.b;
        switch (b) {
            case 0:
                fkcVar.a(null);
                break;
            case 1:
                fkcVar.a(null);
                break;
            case 2:
                pl.e3(new ho0(fkcVar, b2));
                break;
            case 3:
                y71.i0 = false;
                long n0 = y71.n0(ze4.k(4), 5);
                long n02 = y71.n0(ze4.k(4), 4);
                long n03 = y71.n0(ze4.k(100), 0) + y71.n0(ze4.k(0), 0);
                long n04 = y71.n0(ze4.k(101), 0) + y71.n0(ze4.k(2), 0);
                long n05 = y71.n0(ze4.k(5), 1) + y71.n0(ze4.k(3), 1);
                long n06 = y71.n0(ze4.k(5), 2) + y71.n0(ze4.k(3), 2);
                long n07 = y71.n0(ze4.k(4), 3) + y71.n0(new File(ze4.k(4), "acache"), 0);
                long n08 = y71.n0(ze4.k(1), 0);
                long n09 = y71.n0(ze4.k(6), 0);
                long n010 = y71.n0(pl.P0(), 1);
                boolean z = e21.a;
                long j = n0 + n02 + n04 + n08 + n03 + n05 + n06 + n07 + n09 + n010;
                y71.k0 = Long.valueOf(j);
                y71.j0 = System.currentTimeMillis();
                if (!y71.i0) {
                    pl.e3(new df(fkcVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (fkcVar != null) {
                    fkcVar.a(null);
                    break;
                }
                break;
            case 5:
                if (fkcVar != null) {
                    fkcVar.a(null);
                    break;
                }
                break;
            case 6:
                if (fkcVar != null) {
                    fkcVar.a(null);
                    break;
                }
                break;
            case 7:
                if (fkcVar != null) {
                    fkcVar.a(null);
                    break;
                }
                break;
            case 8:
                if (fkcVar != null) {
                    fkcVar.a(null);
                    break;
                }
                break;
            case 9:
                fkcVar.a(null);
                break;
            case 10:
                if (fkcVar != null) {
                    fkcVar.a(null);
                    break;
                }
                break;
            case 11:
                if (fkcVar != null) {
                    fkcVar.a(null);
                    break;
                }
                break;
            case 12:
                fkcVar.a(new t6b());
                break;
            case 13:
                int i = ShortcutResultReceiver.a;
                fkcVar.a(Boolean.TRUE);
                break;
            case 14:
                fkcVar.a(LaunchActivity.S());
                break;
            case 15:
                fkcVar.a("Wallet engine is closed");
                break;
            case 16:
                fkcVar.a(null);
                break;
            default:
                fkcVar.a(null);
                break;
        }
    }
}
