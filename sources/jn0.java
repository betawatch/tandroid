// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gfc b;

    public /* synthetic */ jn0(gfc gfcVar, byte b) {
        this.a = b;
        this.b = gfcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        gfc gfcVar = this.b;
        switch (b) {
            case 0:
                gfcVar.a(null);
                break;
            case 1:
                gfcVar.a(null);
                break;
            case 2:
                gl.d3(new jn0(gfcVar, b2));
                break;
            case 3:
                a71.i0 = false;
                long l0 = a71.l0(tc4.k(4), 5);
                long l02 = a71.l0(tc4.k(4), 4);
                long l03 = a71.l0(tc4.k(100), 0) + a71.l0(tc4.k(0), 0);
                long l04 = a71.l0(tc4.k(101), 0) + a71.l0(tc4.k(2), 0);
                long l05 = a71.l0(tc4.k(5), 1) + a71.l0(tc4.k(3), 1);
                long l06 = a71.l0(tc4.k(5), 2) + a71.l0(tc4.k(3), 2);
                long l07 = a71.l0(tc4.k(4), 3) + a71.l0(new File(tc4.k(4), "acache"), 0);
                long l08 = a71.l0(tc4.k(1), 0);
                long l09 = a71.l0(tc4.k(6), 0);
                long l010 = a71.l0(gl.P0(), 1);
                boolean z = g11.a;
                long j = l0 + l02 + l04 + l08 + l03 + l05 + l06 + l07 + l09 + l010;
                a71.k0 = Long.valueOf(j);
                a71.j0 = System.currentTimeMillis();
                if (!a71.i0) {
                    gl.d3(new ue(gfcVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (gfcVar != null) {
                    gfcVar.a(null);
                    break;
                }
                break;
            case 5:
                if (gfcVar != null) {
                    gfcVar.a(null);
                    break;
                }
                break;
            case 6:
                if (gfcVar != null) {
                    gfcVar.a(null);
                    break;
                }
                break;
            case 7:
                if (gfcVar != null) {
                    gfcVar.a(null);
                    break;
                }
                break;
            case 8:
                if (gfcVar != null) {
                    gfcVar.a(null);
                    break;
                }
                break;
            case 9:
                gfcVar.a(null);
                break;
            case 10:
                if (gfcVar != null) {
                    gfcVar.a(null);
                    break;
                }
                break;
            case 11:
                if (gfcVar != null) {
                    gfcVar.a(null);
                    break;
                }
                break;
            case 12:
                gfcVar.a(new b2b());
                break;
            case 13:
                int i = ShortcutResultReceiver.a;
                gfcVar.a(Boolean.TRUE);
                break;
            case 14:
                gfcVar.a(LaunchActivity.S());
                break;
            case 15:
                gfcVar.a("Wallet engine is closed");
                break;
            case 16:
                gfcVar.a(null);
                break;
            default:
                gfcVar.a(null);
                break;
        }
    }
}
