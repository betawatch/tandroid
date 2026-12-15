// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class eu3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fu3 b;

    public /* synthetic */ eu3(fu3 fu3Var, byte b) {
        this.a = b;
        this.b = fu3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fu3 fu3Var = this.b;
        switch (b) {
            case 0:
                try {
                    int i = fu3Var.x + 0;
                    Bitmap bitmap = fu3Var.b;
                    if (bitmap == null || bitmap.getWidth() != fu3Var.y || fu3Var.b.getHeight() != i) {
                        Bitmap bitmap2 = fu3Var.b;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        fu3Var.b = Bitmap.createBitmap(fu3Var.y, i, Bitmap.Config.ARGB_8888);
                        fu3Var.c = new Canvas(fu3Var.b);
                    }
                    fu3Var.b.eraseColor(0);
                    fu3Var.c.save();
                    fu3Var.c.translate(0.0f, 0);
                    fu3Var.c(fu3Var.c);
                    fu3Var.c.restore();
                    fu3Var.b.prepareToDraw();
                } catch (Exception e) {
                    cg4.g(e, true);
                    fu3Var.F = true;
                }
                bm.f3(fu3Var.I);
                break;
            default:
                fu3Var.f = false;
                fu3Var.g();
                if (!fu3Var.a) {
                    fu3Var.j();
                    break;
                } else if (fu3Var.w == fu3Var.K) {
                    fu3Var.H = true;
                    break;
                }
                break;
        }
    }
}
