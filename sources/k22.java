// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class k22 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ l22 b;

    public /* synthetic */ k22(l22 l22Var, byte b) {
        this.a = b;
        this.b = l22Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        l22 l22Var = this.b;
        switch (b) {
            case 0:
                l22Var.g(canvas, rectF);
                break;
            case 1:
                mc9 mc9Var = (mc9) l22Var.y;
                int width = mc9Var.getWidth();
                int height = mc9Var.getHeight();
                if ((mc9Var.getParent() instanceof ViewGroup) && ((ViewGroup) mc9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (mc9Var.getClipToPadding()) {
                    canvas.clipRect(mc9Var.getPaddingLeft(), mc9Var.getPaddingTop(), width - mc9Var.getPaddingRight(), height - mc9Var.getPaddingBottom());
                }
                mc9Var.e(canvas, rectF);
                break;
            default:
                l22Var.f(canvas, rectF);
                break;
        }
    }
}
