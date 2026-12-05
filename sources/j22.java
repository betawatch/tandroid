// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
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
                td9 td9Var = (td9) k22Var.y;
                int width = td9Var.getWidth();
                int height = td9Var.getHeight();
                if ((td9Var.getParent() instanceof ViewGroup) && ((ViewGroup) td9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (td9Var.getClipToPadding()) {
                    canvas.clipRect(td9Var.getPaddingLeft(), td9Var.getPaddingTop(), width - td9Var.getPaddingRight(), height - td9Var.getPaddingBottom());
                }
                td9Var.e(canvas, rectF);
                break;
            default:
                k22Var.f(canvas, rectF);
                break;
        }
    }
}
