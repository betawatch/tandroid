// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s22 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t22 b;

    public /* synthetic */ s22(t22 t22Var, byte b) {
        this.a = b;
        this.b = t22Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        t22 t22Var = this.b;
        switch (b) {
            case 0:
                t22Var.g(canvas, rectF);
                break;
            case 1:
                hf9 hf9Var = (hf9) t22Var.y;
                int width = hf9Var.getWidth();
                int height = hf9Var.getHeight();
                if ((hf9Var.getParent() instanceof ViewGroup) && ((ViewGroup) hf9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (hf9Var.getClipToPadding()) {
                    canvas.clipRect(hf9Var.getPaddingLeft(), hf9Var.getPaddingTop(), width - hf9Var.getPaddingRight(), height - hf9Var.getPaddingBottom());
                }
                hf9Var.f(canvas, rectF);
                break;
            default:
                t22Var.f(canvas, rectF);
                break;
        }
    }
}
