// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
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
                mc9 mc9Var = (mc9) k22Var.y;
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
                k22Var.f(canvas, rectF);
                break;
        }
    }
}
