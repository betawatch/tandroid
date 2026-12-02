// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class ls3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms3 b;

    public /* synthetic */ ls3(ms3 ms3Var, byte b) {
        this.a = b;
        this.b = ms3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ms3 ms3Var = this.b;
        switch (b) {
            case 0:
                try {
                    int i = ms3Var.x + 0;
                    Bitmap bitmap = ms3Var.b;
                    if (bitmap == null || bitmap.getWidth() != ms3Var.y || ms3Var.b.getHeight() != i) {
                        Bitmap bitmap2 = ms3Var.b;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        ms3Var.b = Bitmap.createBitmap(ms3Var.y, i, Bitmap.Config.ARGB_8888);
                        ms3Var.c = new Canvas(ms3Var.b);
                    }
                    ms3Var.b.eraseColor(0);
                    ms3Var.c.save();
                    ms3Var.c.translate(0.0f, 0);
                    ms3Var.c(ms3Var.c);
                    ms3Var.c.restore();
                    ms3Var.b.prepareToDraw();
                } catch (Exception e) {
                    zd4.g(e, true);
                    ms3Var.F = true;
                }
                gl.d3(ms3Var.I);
                break;
            default:
                ms3Var.f = false;
                ms3Var.g();
                if (!ms3Var.a) {
                    ms3Var.j();
                    break;
                } else if (ms3Var.w == ms3Var.K) {
                    ms3Var.H = true;
                    break;
                }
                break;
        }
    }
}
