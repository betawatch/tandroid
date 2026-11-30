// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class jn0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ngc b;

    public /* synthetic */ jn0(ngc ngcVar, byte b) {
        this.a = b;
        this.b = ngcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        ngc ngcVar = this.b;
        switch (b) {
            case 0:
                ngcVar.a(null);
                break;
            case 1:
                ngcVar.a(null);
                break;
            case 2:
                hl.d3(new jn0(ngcVar, b2));
                break;
            case 3:
                a71.i0 = false;
                long m0 = a71.m0(zc4.k(4), 5);
                long m02 = a71.m0(zc4.k(4), 4);
                long m03 = a71.m0(zc4.k(100), 0) + a71.m0(zc4.k(0), 0);
                long m04 = a71.m0(zc4.k(101), 0) + a71.m0(zc4.k(2), 0);
                long m05 = a71.m0(zc4.k(5), 1) + a71.m0(zc4.k(3), 1);
                long m06 = a71.m0(zc4.k(5), 2) + a71.m0(zc4.k(3), 2);
                long m07 = a71.m0(zc4.k(4), 3) + a71.m0(new File(zc4.k(4), "acache"), 0);
                long m08 = a71.m0(zc4.k(1), 0);
                long m09 = a71.m0(zc4.k(6), 0);
                long m010 = a71.m0(hl.P0(), 1);
                boolean z = g11.a;
                long j = m0 + m02 + m04 + m08 + m03 + m05 + m06 + m07 + m09 + m010;
                a71.k0 = Long.valueOf(j);
                a71.j0 = System.currentTimeMillis();
                if (!a71.i0) {
                    hl.d3(new ve(ngcVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (ngcVar != null) {
                    ngcVar.a(null);
                    break;
                }
                break;
            case 5:
                if (ngcVar != null) {
                    ngcVar.a(null);
                    break;
                }
                break;
            case 6:
                if (ngcVar != null) {
                    ngcVar.a(null);
                    break;
                }
                break;
            case 7:
                if (ngcVar != null) {
                    ngcVar.a(null);
                    break;
                }
                break;
            case 8:
                if (ngcVar != null) {
                    ngcVar.a(null);
                    break;
                }
                break;
            case 9:
                ngcVar.a(null);
                break;
            case 10:
                if (ngcVar != null) {
                    ngcVar.a(null);
                    break;
                }
                break;
            case 11:
                if (ngcVar != null) {
                    ngcVar.a(null);
                    break;
                }
                break;
            case 12:
                ngcVar.a(new h3b());
                break;
            case 13:
                int i = ShortcutResultReceiver.a;
                ngcVar.a(Boolean.TRUE);
                break;
            case 14:
                ngcVar.a(LaunchActivity.S());
                break;
            case 15:
                ngcVar.a("Wallet engine is closed");
                break;
            case 16:
                ngcVar.a(null);
                break;
            default:
                ngcVar.a(null);
                break;
        }
    }
}
