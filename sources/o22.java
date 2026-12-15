// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
                gg9 gg9Var = (gg9) p22Var.y;
                int width = gg9Var.getWidth();
                int height = gg9Var.getHeight();
                if ((gg9Var.getParent() instanceof ViewGroup) && ((ViewGroup) gg9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (gg9Var.getClipToPadding()) {
                    canvas.clipRect(gg9Var.getPaddingLeft(), gg9Var.getPaddingTop(), width - gg9Var.getPaddingRight(), height - gg9Var.getPaddingBottom());
                }
                gg9Var.e(canvas, rectF);
                break;
            default:
                p22Var.f(canvas, rectF);
                break;
        }
    }
}
