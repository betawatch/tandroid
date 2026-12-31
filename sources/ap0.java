// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ap0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ yjf b;

    public /* synthetic */ ap0(yjf yjfVar, byte b) {
        this.a = b;
        this.b = yjfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        yjf yjfVar = this.b;
        switch (b) {
            case 0:
                yjfVar.a(null);
                break;
            case 1:
                yjfVar.a(null);
                break;
            case 2:
                pm.h3(new ap0(yjfVar, b2));
                break;
            case 3:
                h81.l0 = false;
                long u0 = h81.u0(le4.k(4), 5);
                long u02 = h81.u0(le4.k(4), 4);
                long u03 = h81.u0(le4.k(100), 0) + h81.u0(le4.k(0), 0);
                long u04 = h81.u0(le4.k(101), 0) + h81.u0(le4.k(2), 0);
                long u05 = h81.u0(le4.k(5), 1) + h81.u0(le4.k(3), 1);
                long u06 = h81.u0(le4.k(5), 2) + h81.u0(le4.k(3), 2);
                long u07 = h81.u0(le4.k(4), 3) + h81.u0(new File(le4.k(4), "acache"), 0);
                long u08 = h81.u0(le4.k(1), 0);
                long u09 = h81.u0(le4.k(6), 0);
                long u010 = h81.u0(pm.R0(), 1);
                boolean z = n21.a;
                long j = u0 + u02 + u04 + u08 + u03 + u05 + u06 + u07 + u09 + u010;
                h81.n0 = Long.valueOf(j);
                h81.m0 = System.currentTimeMillis();
                if (!h81.l0) {
                    pm.h3(new mg(yjfVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (yjfVar != null) {
                    yjfVar.a(null);
                    break;
                }
                break;
            case 5:
                if (yjfVar != null) {
                    yjfVar.a(null);
                    break;
                }
                break;
            case 6:
                if (yjfVar != null) {
                    yjfVar.a(null);
                    break;
                }
                break;
            case 7:
                if (yjfVar != null) {
                    yjfVar.a(null);
                    break;
                }
                break;
            case 8:
                if (yjfVar != null) {
                    yjfVar.a(null);
                    break;
                }
                break;
            case 9:
                yjfVar.a(null);
                break;
            case 10:
                if (yjfVar != null) {
                    yjfVar.a(null);
                    break;
                }
                break;
            case 11:
                if (yjfVar != null) {
                    yjfVar.a(null);
                    break;
                }
                break;
            case 12:
                int i = ShortcutResultReceiver.a;
                yjfVar.a(Boolean.TRUE);
                break;
            case 13:
                yjfVar.a(1);
                break;
            case 14:
                yjfVar.a(LaunchActivity.T());
                break;
            case 15:
                yjfVar.a("Wallet engine is closed");
                break;
            case 16:
                yjfVar.a(null);
                break;
            default:
                yjfVar.a(null);
                break;
        }
    }
}
