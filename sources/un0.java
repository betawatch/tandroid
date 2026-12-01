// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class un0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vhc b;

    public /* synthetic */ un0(vhc vhcVar, byte b) {
        this.a = b;
        this.b = vhcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        vhc vhcVar = this.b;
        switch (b) {
            case 0:
                vhcVar.a(null);
                break;
            case 1:
                vhcVar.a(null);
                break;
            case 2:
                gl.d3(new un0(vhcVar, b2));
                break;
            case 3:
                l71.i0 = false;
                long n0 = l71.n0(ud4.k(4), 5);
                long n02 = l71.n0(ud4.k(4), 4);
                long n03 = l71.n0(ud4.k(100), 0) + l71.n0(ud4.k(0), 0);
                long n04 = l71.n0(ud4.k(101), 0) + l71.n0(ud4.k(2), 0);
                long n05 = l71.n0(ud4.k(5), 1) + l71.n0(ud4.k(3), 1);
                long n06 = l71.n0(ud4.k(5), 2) + l71.n0(ud4.k(3), 2);
                long n07 = l71.n0(ud4.k(4), 3) + l71.n0(new File(ud4.k(4), "acache"), 0);
                long n08 = l71.n0(ud4.k(1), 0);
                long n09 = l71.n0(ud4.k(6), 0);
                long n010 = l71.n0(gl.P0(), 1);
                boolean z = r11.a;
                long j = n0 + n02 + n04 + n08 + n03 + n05 + n06 + n07 + n09 + n010;
                l71.k0 = Long.valueOf(j);
                l71.j0 = System.currentTimeMillis();
                if (!l71.i0) {
                    gl.d3(new ue(vhcVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (vhcVar != null) {
                    vhcVar.a(null);
                    break;
                }
                break;
            case 5:
                if (vhcVar != null) {
                    vhcVar.a(null);
                    break;
                }
                break;
            case 6:
                if (vhcVar != null) {
                    vhcVar.a(null);
                    break;
                }
                break;
            case 7:
                if (vhcVar != null) {
                    vhcVar.a(null);
                    break;
                }
                break;
            case 8:
                if (vhcVar != null) {
                    vhcVar.a(null);
                    break;
                }
                break;
            case 9:
                vhcVar.a(null);
                break;
            case 10:
                if (vhcVar != null) {
                    vhcVar.a(null);
                    break;
                }
                break;
            case 11:
                if (vhcVar != null) {
                    vhcVar.a(null);
                    break;
                }
                break;
            case 12:
                vhcVar.a(new m4b());
                break;
            case 13:
                int i = ShortcutResultReceiver.a;
                vhcVar.a(Boolean.TRUE);
                break;
            case 14:
                vhcVar.a(LaunchActivity.S());
                break;
            case 15:
                vhcVar.a("Wallet engine is closed");
                break;
            case 16:
                vhcVar.a(null);
                break;
            default:
                vhcVar.a(null);
                break;
        }
    }
}
