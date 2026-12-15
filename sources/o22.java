// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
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
                ag9 ag9Var = (ag9) p22Var.y;
                int width = ag9Var.getWidth();
                int height = ag9Var.getHeight();
                if ((ag9Var.getParent() instanceof ViewGroup) && ((ViewGroup) ag9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (ag9Var.getClipToPadding()) {
                    canvas.clipRect(ag9Var.getPaddingLeft(), ag9Var.getPaddingTop(), width - ag9Var.getPaddingRight(), height - ag9Var.getPaddingBottom());
                }
                ag9Var.e(canvas, rectF);
                break;
            default:
                p22Var.f(canvas, rectF);
                break;
        }
    }
}
