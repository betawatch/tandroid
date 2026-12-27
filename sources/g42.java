// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h42 b;

    public /* synthetic */ g42(h42 h42Var, byte b) {
        this.a = b;
        this.b = h42Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        h42 h42Var = this.b;
        switch (b) {
            case 0:
                h42Var.g(canvas, rectF);
                break;
            case 1:
                oo9 oo9Var = (oo9) h42Var.y;
                int width = oo9Var.getWidth();
                int height = oo9Var.getHeight();
                if ((oo9Var.getParent() instanceof ViewGroup) && ((ViewGroup) oo9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (oo9Var.getClipToPadding()) {
                    canvas.clipRect(oo9Var.getPaddingLeft(), oo9Var.getPaddingTop(), width - oo9Var.getPaddingRight(), height - oo9Var.getPaddingBottom());
                }
                oo9Var.e(canvas, rectF);
                break;
            default:
                h42Var.f(canvas, rectF);
                break;
        }
    }
}
