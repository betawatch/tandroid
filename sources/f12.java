// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class f12 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g12 b;

    public /* synthetic */ f12(g12 g12Var, byte b) {
        this.a = b;
        this.b = g12Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        g12 g12Var = this.b;
        switch (b) {
            case 0:
                g12Var.g(canvas, rectF);
                break;
            case 1:
                rb9 rb9Var = (rb9) g12Var.y;
                int width = rb9Var.getWidth();
                int height = rb9Var.getHeight();
                if ((rb9Var.getParent() instanceof ViewGroup) && ((ViewGroup) rb9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (rb9Var.getClipToPadding()) {
                    canvas.clipRect(rb9Var.getPaddingLeft(), rb9Var.getPaddingTop(), width - rb9Var.getPaddingRight(), height - rb9Var.getPaddingBottom());
                }
                rb9Var.e(canvas, rectF);
                break;
            default:
                g12Var.f(canvas, rectF);
                break;
        }
    }
}
