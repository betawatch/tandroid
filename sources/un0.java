// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class un0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ shc b;

    public /* synthetic */ un0(shc shcVar, byte b) {
        this.a = b;
        this.b = shcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        shc shcVar = this.b;
        switch (b) {
            case 0:
                shcVar.a(null);
                break;
            case 1:
                shcVar.a(null);
                break;
            case 2:
                gl.d3(new un0(shcVar, b2));
                break;
            case 3:
                l71.i0 = false;
                long m0 = l71.m0(vd4.k(4), 5);
                long m02 = l71.m0(vd4.k(4), 4);
                long m03 = l71.m0(vd4.k(100), 0) + l71.m0(vd4.k(0), 0);
                long m04 = l71.m0(vd4.k(101), 0) + l71.m0(vd4.k(2), 0);
                long m05 = l71.m0(vd4.k(5), 1) + l71.m0(vd4.k(3), 1);
                long m06 = l71.m0(vd4.k(5), 2) + l71.m0(vd4.k(3), 2);
                long m07 = l71.m0(vd4.k(4), 3) + l71.m0(new File(vd4.k(4), "acache"), 0);
                long m08 = l71.m0(vd4.k(1), 0);
                long m09 = l71.m0(vd4.k(6), 0);
                long m010 = l71.m0(gl.P0(), 1);
                boolean z = r11.a;
                long j = m0 + m02 + m04 + m08 + m03 + m05 + m06 + m07 + m09 + m010;
                l71.k0 = Long.valueOf(j);
                l71.j0 = System.currentTimeMillis();
                if (!l71.i0) {
                    gl.d3(new ue(shcVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (shcVar != null) {
                    shcVar.a(null);
                    break;
                }
                break;
            case 5:
                if (shcVar != null) {
                    shcVar.a(null);
                    break;
                }
                break;
            case 6:
                if (shcVar != null) {
                    shcVar.a(null);
                    break;
                }
                break;
            case 7:
                if (shcVar != null) {
                    shcVar.a(null);
                    break;
                }
                break;
            case 8:
                if (shcVar != null) {
                    shcVar.a(null);
                    break;
                }
                break;
            case 9:
                shcVar.a(null);
                break;
            case 10:
                if (shcVar != null) {
                    shcVar.a(null);
                    break;
                }
                break;
            case 11:
                if (shcVar != null) {
                    shcVar.a(null);
                    break;
                }
                break;
            case 12:
                shcVar.a(new l4b());
                break;
            case 13:
                int i = ShortcutResultReceiver.a;
                shcVar.a(Boolean.TRUE);
                break;
            case 14:
                shcVar.a(LaunchActivity.S());
                break;
            case 15:
                shcVar.a("Wallet engine is closed");
                break;
            case 16:
                shcVar.a(null);
                break;
            default:
                shcVar.a(null);
                break;
        }
    }
}
