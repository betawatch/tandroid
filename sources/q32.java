// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class q32 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ r32 b;

    public /* synthetic */ q32(r32 r32Var, byte b) {
        this.a = b;
        this.b = r32Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        r32 r32Var = this.b;
        switch (b) {
            case 0:
                r32Var.g(canvas, rectF);
                break;
            case 1:
                bn9 bn9Var = (bn9) r32Var.y;
                int width = bn9Var.getWidth();
                int height = bn9Var.getHeight();
                if ((bn9Var.getParent() instanceof ViewGroup) && ((ViewGroup) bn9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (bn9Var.getClipToPadding()) {
                    canvas.clipRect(bn9Var.getPaddingLeft(), bn9Var.getPaddingTop(), width - bn9Var.getPaddingRight(), height - bn9Var.getPaddingBottom());
                }
                bn9Var.e(canvas, rectF);
                break;
            default:
                r32Var.f(canvas, rectF);
                break;
        }
    }
}
