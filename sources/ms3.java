// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ms3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ns3 b;

    public /* synthetic */ ms3(ns3 ns3Var, byte b) {
        this.a = b;
        this.b = ns3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ns3 ns3Var = this.b;
        switch (b) {
            case 0:
                try {
                    int i = ns3Var.x + 0;
                    Bitmap bitmap = ns3Var.b;
                    if (bitmap == null || bitmap.getWidth() != ns3Var.y || ns3Var.b.getHeight() != i) {
                        Bitmap bitmap2 = ns3Var.b;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        ns3Var.b = Bitmap.createBitmap(ns3Var.y, i, Bitmap.Config.ARGB_8888);
                        ns3Var.c = new Canvas(ns3Var.b);
                    }
                    ns3Var.b.eraseColor(0);
                    ns3Var.c.save();
                    ns3Var.c.translate(0.0f, 0);
                    ns3Var.c(ns3Var.c);
                    ns3Var.c.restore();
                    ns3Var.b.prepareToDraw();
                } catch (Exception e) {
                    fd4.g(e, true);
                    ns3Var.F = true;
                }
                hm.c3(ns3Var.I);
                break;
            default:
                ns3Var.f = false;
                ns3Var.g();
                if (!ns3Var.a) {
                    ns3Var.j();
                    break;
                } else if (ns3Var.w == ns3Var.K) {
                    ns3Var.H = true;
                    break;
                }
                break;
        }
    }
}
