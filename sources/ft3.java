// default package

import android.graphics.Bitmap;
import android.graphics.Canvas;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public final class ft3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gt3 b;

    public /* synthetic */ ft3(gt3 gt3Var, byte b) {
        this.a = b;
        this.b = gt3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        gt3 gt3Var = this.b;
        switch (b) {
            case 0:
                try {
                    int i = gt3Var.x + 0;
                    Bitmap bitmap = gt3Var.b;
                    if (bitmap == null || bitmap.getWidth() != gt3Var.y || gt3Var.b.getHeight() != i) {
                        Bitmap bitmap2 = gt3Var.b;
                        if (bitmap2 != null) {
                            bitmap2.recycle();
                        }
                        gt3Var.b = Bitmap.createBitmap(gt3Var.y, i, Bitmap.Config.ARGB_8888);
                        gt3Var.c = new Canvas(gt3Var.b);
                    }
                    gt3Var.b.eraseColor(0);
                    gt3Var.c.save();
                    gt3Var.c.translate(0.0f, 0);
                    gt3Var.c(gt3Var.c);
                    gt3Var.c.restore();
                    gt3Var.b.prepareToDraw();
                } catch (Exception e) {
                    ve4.g(e, true);
                    gt3Var.F = true;
                }
                ol.d3(gt3Var.I);
                break;
            default:
                gt3Var.f = false;
                gt3Var.g();
                if (!gt3Var.a) {
                    gt3Var.j();
                    break;
                } else if (gt3Var.w == gt3Var.K) {
                    gt3Var.H = true;
                    break;
                }
                break;
        }
    }
}
