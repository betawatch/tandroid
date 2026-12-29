// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ubf b;

    public /* synthetic */ gp0(ubf ubfVar, byte b) {
        this.a = b;
        this.b = ubfVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ubf ubfVar = this.b;
        switch (b) {
            case 0:
                ubfVar.a(null);
                break;
            case 1:
                ubfVar.a(null);
                break;
            case 2:
                nm.h3(new gp0(ubfVar, b2));
                break;
            case 3:
                t81.l0 = false;
                long v0 = t81.v0(pg4.k(4), 5);
                long v02 = t81.v0(pg4.k(4), 4);
                long v03 = t81.v0(pg4.k(100), 0) + t81.v0(pg4.k(0), 0);
                long v04 = t81.v0(pg4.k(101), 0) + t81.v0(pg4.k(2), 0);
                long v05 = t81.v0(pg4.k(5), 1) + t81.v0(pg4.k(3), 1);
                long v06 = t81.v0(pg4.k(5), 2) + t81.v0(pg4.k(3), 2);
                long v07 = t81.v0(pg4.k(4), 3) + t81.v0(new File(pg4.k(4), "acache"), 0);
                long v08 = t81.v0(pg4.k(1), 0);
                long v09 = t81.v0(pg4.k(6), 0);
                long v010 = t81.v0(nm.R0(), 1);
                boolean z = z21.a;
                long j = v0 + v02 + v04 + v08 + v03 + v05 + v06 + v07 + v09 + v010;
                t81.n0 = Long.valueOf(j);
                t81.m0 = System.currentTimeMillis();
                if (!t81.l0) {
                    nm.h3(new lg(ubfVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (ubfVar != null) {
                    ubfVar.a(null);
                    break;
                }
                break;
            case 5:
                if (ubfVar != null) {
                    ubfVar.a(null);
                    break;
                }
                break;
            case 6:
                if (ubfVar != null) {
                    ubfVar.a(null);
                    break;
                }
                break;
            case 7:
                if (ubfVar != null) {
                    ubfVar.a(null);
                    break;
                }
                break;
            case 8:
                if (ubfVar != null) {
                    ubfVar.a(null);
                    break;
                }
                break;
            case 9:
                ubfVar.a(null);
                break;
            case 10:
                if (ubfVar != null) {
                    ubfVar.a(null);
                    break;
                }
                break;
            case 11:
                if (ubfVar != null) {
                    ubfVar.a(null);
                    break;
                }
                break;
            case 12:
                int i = ShortcutResultReceiver.a;
                ubfVar.a(Boolean.TRUE);
                break;
            case 13:
                ubfVar.a(1);
                break;
            case 14:
                ubfVar.a(LaunchActivity.T());
                break;
            case 15:
                ubfVar.a("Wallet engine is closed");
                break;
            case 16:
                ubfVar.a(null);
                break;
            default:
                ubfVar.a(null);
                break;
        }
    }
}
