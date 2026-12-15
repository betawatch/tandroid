// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
                dg9 dg9Var = (dg9) p22Var.y;
                int width = dg9Var.getWidth();
                int height = dg9Var.getHeight();
                if ((dg9Var.getParent() instanceof ViewGroup) && ((ViewGroup) dg9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (dg9Var.getClipToPadding()) {
                    canvas.clipRect(dg9Var.getPaddingLeft(), dg9Var.getPaddingTop(), width - dg9Var.getPaddingRight(), height - dg9Var.getPaddingBottom());
                }
                dg9Var.e(canvas, rectF);
                break;
            default:
                p22Var.f(canvas, rectF);
                break;
        }
    }
}
