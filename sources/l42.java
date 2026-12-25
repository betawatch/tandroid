// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class l42 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m42 b;

    public /* synthetic */ l42(m42 m42Var, byte b) {
        this.a = b;
        this.b = m42Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        m42 m42Var = this.b;
        switch (b) {
            case 0:
                m42Var.g(canvas, rectF);
                break;
            case 1:
                un9 un9Var = (un9) m42Var.y;
                int width = un9Var.getWidth();
                int height = un9Var.getHeight();
                if ((un9Var.getParent() instanceof ViewGroup) && ((ViewGroup) un9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (un9Var.getClipToPadding()) {
                    canvas.clipRect(un9Var.getPaddingLeft(), un9Var.getPaddingTop(), width - un9Var.getPaddingRight(), height - un9Var.getPaddingBottom());
                }
                un9Var.e(canvas, rectF);
                break;
            default:
                m42Var.f(canvas, rectF);
                break;
        }
    }
}
