// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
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
                ch9 ch9Var = (ch9) k22Var.y;
                int width = ch9Var.getWidth();
                int height = ch9Var.getHeight();
                if ((ch9Var.getParent() instanceof ViewGroup) && ((ViewGroup) ch9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (ch9Var.getClipToPadding()) {
                    canvas.clipRect(ch9Var.getPaddingLeft(), ch9Var.getPaddingTop(), width - ch9Var.getPaddingRight(), height - ch9Var.getPaddingBottom());
                }
                ch9Var.e(canvas, rectF);
                break;
            default:
                k22Var.f(canvas, rectF);
                break;
        }
    }
}
