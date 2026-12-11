// default package

import java.io.File;
import org.telegram.messenger.ShortcutResultReceiver;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class so0 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xkc b;

    public /* synthetic */ so0(xkc xkcVar, byte b) {
        this.a = b;
        this.b = xkcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 1;
        xkc xkcVar = this.b;
        switch (b) {
            case 0:
                xkcVar.a(null);
                break;
            case 1:
                xkcVar.a(null);
                break;
            case 2:
                am.f3(new so0(xkcVar, b2));
                break;
            case 3:
                i81.i0 = false;
                long o0 = i81.o0(gf4.k(4), 5);
                long o02 = i81.o0(gf4.k(4), 4);
                long o03 = i81.o0(gf4.k(100), 0) + i81.o0(gf4.k(0), 0);
                long o04 = i81.o0(gf4.k(101), 0) + i81.o0(gf4.k(2), 0);
                long o05 = i81.o0(gf4.k(5), 1) + i81.o0(gf4.k(3), 1);
                long o06 = i81.o0(gf4.k(5), 2) + i81.o0(gf4.k(3), 2);
                long o07 = i81.o0(gf4.k(4), 3) + i81.o0(new File(gf4.k(4), "acache"), 0);
                long o08 = i81.o0(gf4.k(1), 0);
                long o09 = i81.o0(gf4.k(6), 0);
                long o010 = i81.o0(am.Q0(), 1);
                boolean z = o21.a;
                long j = o0 + o02 + o04 + o08 + o03 + o05 + o06 + o07 + o09 + o010;
                i81.k0 = Long.valueOf(j);
                i81.j0 = System.currentTimeMillis();
                if (!i81.i0) {
                    am.f3(new pf(xkcVar, j, (byte) 1));
                    break;
                }
                break;
            case 4:
                if (xkcVar != null) {
                    xkcVar.a(null);
                    break;
                }
                break;
            case 5:
                if (xkcVar != null) {
                    xkcVar.a(null);
                    break;
                }
                break;
            case 6:
                if (xkcVar != null) {
                    xkcVar.a(null);
                    break;
                }
                break;
            case 7:
                if (xkcVar != null) {
                    xkcVar.a(null);
                    break;
                }
                break;
            case 8:
                if (xkcVar != null) {
                    xkcVar.a(null);
                    break;
                }
                break;
            case 9:
                xkcVar.a(null);
                break;
            case 10:
                if (xkcVar != null) {
                    xkcVar.a(null);
                    break;
                }
                break;
            case 11:
                if (xkcVar != null) {
                    xkcVar.a(null);
                    break;
                }
                break;
            case 12:
                int i = ShortcutResultReceiver.a;
                xkcVar.a(Boolean.TRUE);
                break;
            case 13:
                xkcVar.a(LaunchActivity.S());
                break;
            case 14:
                xkcVar.a("Wallet engine is closed");
                break;
            case 15:
                xkcVar.a(null);
                break;
            default:
                xkcVar.a(null);
                break;
        }
    }
}
