// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o22 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p22 b;

    public /* synthetic */ o22(p22 p22Var, byte b) {
        this.a = b;
        this.b = p22Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        p22 p22Var = this.b;
        switch (b) {
            case 0:
                p22Var.g(canvas, rectF);
                break;
            case 1:
                eg9 eg9Var = (eg9) p22Var.y;
                int width = eg9Var.getWidth();
                int height = eg9Var.getHeight();
                if ((eg9Var.getParent() instanceof ViewGroup) && ((ViewGroup) eg9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (eg9Var.getClipToPadding()) {
                    canvas.clipRect(eg9Var.getPaddingLeft(), eg9Var.getPaddingTop(), width - eg9Var.getPaddingRight(), height - eg9Var.getPaddingBottom());
                }
                eg9Var.e(canvas, rectF);
                break;
            default:
                p22Var.f(canvas, rectF);
                break;
        }
    }
}
