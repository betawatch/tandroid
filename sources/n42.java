// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class n42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ o42 b;

    public /* synthetic */ n42(o42 o42Var, byte b) {
        this.a = b;
        this.b = o42Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        o42 o42Var = this.b;
        switch (b) {
            case 0:
                o42Var.g(canvas, rectF);
                break;
            case 1:
                uo9 uo9Var = (uo9) o42Var.y;
                int width = uo9Var.getWidth();
                int height = uo9Var.getHeight();
                if ((uo9Var.getParent() instanceof ViewGroup) && ((ViewGroup) uo9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (uo9Var.getClipToPadding()) {
                    canvas.clipRect(uo9Var.getPaddingLeft(), uo9Var.getPaddingTop(), width - uo9Var.getPaddingRight(), height - uo9Var.getPaddingBottom());
                }
                uo9Var.e(canvas, rectF);
                break;
            default:
                o42Var.f(canvas, rectF);
                break;
        }
    }
}
