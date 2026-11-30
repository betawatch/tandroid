// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class rr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sr3 b;

    public /* synthetic */ rr3(sr3 sr3Var, byte b) {
        this.a = b;
        this.b = sr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        sr3 sr3Var = this.b;
        switch (b) {
            case 0:
                try {
                    int i = sr3Var.x + 0;
                    Bitmap bitmap = sr3Var.b;
                    if (bitmap == null || bitmap.getWidth() != sr3Var.y || sr3Var.b.getHeight() != i) {
                        Bitmap bitmap2 = sr3Var.b;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        sr3Var.b = Bitmap.createBitmap(sr3Var.y, i, Bitmap.Config.ARGB_8888);
                        sr3Var.c = new Canvas(sr3Var.b);
                    }
                    sr3Var.b.eraseColor(0);
                    sr3Var.c.save();
                    sr3Var.c.translate(0.0f, 0);
                    sr3Var.c(sr3Var.c);
                    sr3Var.c.restore();
                    sr3Var.b.prepareToDraw();
                } catch (Exception e) {
                    ed4.g(e, true);
                    sr3Var.F = true;
                }
                hl.d3(sr3Var.I);
                break;
            default:
                sr3Var.f = false;
                sr3Var.g();
                if (!sr3Var.a) {
                    sr3Var.j();
                    break;
                } else if (sr3Var.w == sr3Var.K) {
                    sr3Var.H = true;
                    break;
                }
                break;
        }
    }
}
