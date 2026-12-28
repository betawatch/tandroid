// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class i22 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j22 b;

    public /* synthetic */ i22(j22 j22Var, byte b) {
        this.a = b;
        this.b = j22Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        j22 j22Var = this.b;
        switch (b) {
            case 0:
                j22Var.g(canvas, rectF);
                break;
            case 1:
                kf9 kf9Var = (kf9) j22Var.y;
                int width = kf9Var.getWidth();
                int height = kf9Var.getHeight();
                if ((kf9Var.getParent() instanceof ViewGroup) && ((ViewGroup) kf9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (kf9Var.getClipToPadding()) {
                    canvas.clipRect(kf9Var.getPaddingLeft(), kf9Var.getPaddingTop(), width - kf9Var.getPaddingRight(), height - kf9Var.getPaddingBottom());
                }
                kf9Var.e(canvas, rectF);
                break;
            default:
                j22Var.f(canvas, rectF);
                break;
        }
    }
}
