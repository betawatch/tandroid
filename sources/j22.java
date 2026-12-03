// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class j22 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ k22 b;

    public /* synthetic */ j22(k22 k22Var, byte b) {
        this.a = b;
        this.b = k22Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        k22 k22Var = this.b;
        switch (b) {
            case 0:
                k22Var.g(canvas, rectF);
                break;
            case 1:
                lc9 lc9Var = (lc9) k22Var.y;
                int width = lc9Var.getWidth();
                int height = lc9Var.getHeight();
                if ((lc9Var.getParent() instanceof ViewGroup) && ((ViewGroup) lc9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (lc9Var.getClipToPadding()) {
                    canvas.clipRect(lc9Var.getPaddingLeft(), lc9Var.getPaddingTop(), width - lc9Var.getPaddingRight(), height - lc9Var.getPaddingBottom());
                }
                lc9Var.e(canvas, rectF);
                break;
            default:
                k22Var.f(canvas, rectF);
                break;
        }
    }
}
