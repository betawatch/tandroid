// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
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
                ce9 ce9Var = (ce9) p22Var.y;
                int width = ce9Var.getWidth();
                int height = ce9Var.getHeight();
                if ((ce9Var.getParent() instanceof ViewGroup) && ((ViewGroup) ce9Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (ce9Var.getClipToPadding()) {
                    canvas.clipRect(ce9Var.getPaddingLeft(), ce9Var.getPaddingTop(), width - ce9Var.getPaddingRight(), height - ce9Var.getPaddingBottom());
                }
                ce9Var.f(canvas, rectF);
                break;
            default:
                p22Var.f(canvas, rectF);
                break;
        }
    }
}
