// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class f42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g42 b;

    public /* synthetic */ f42(g42 g42Var, byte b) {
        this.a = b;
        this.b = g42Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        g42 g42Var = this.b;
        switch (b) {
            case 0:
                g42Var.g(canvas, rectF);
                break;
            case 1:
                pn9 pn9Var = (pn9) g42Var.y;
                int width = pn9Var.getWidth();
                int height = pn9Var.getHeight();
                if ((pn9Var.getParent() instanceof ViewGroup) && ((ViewGroup) pn9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (pn9Var.getClipToPadding()) {
                    canvas.clipRect(pn9Var.getPaddingLeft(), pn9Var.getPaddingTop(), width - pn9Var.getPaddingRight(), height - pn9Var.getPaddingBottom());
                }
                pn9Var.e(canvas, rectF);
                break;
            default:
                g42Var.f(canvas, rectF);
                break;
        }
    }
}
