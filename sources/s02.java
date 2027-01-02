// default package

import android.graphics.Canvas;
import android.graphics.RectF;
import android.view.ViewGroup;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class s02 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t02 b;

    public /* synthetic */ s02(t02 t02Var, byte b) {
        this.a = b;
        this.b = t02Var;
    }

    public final void a(Canvas canvas, RectF rectF) {
        byte b = this.a;
        t02 t02Var = this.b;
        switch (b) {
            case 0:
                t02Var.g(canvas, rectF);
                break;
            case 1:
                a89 a89Var = (a89) t02Var.y;
                int width = a89Var.getWidth();
                int height = a89Var.getHeight();
                if ((a89Var.getParent() instanceof ViewGroup) && ((ViewGroup) a89Var.getParent()).getClipChildren()) {
                    canvas.clipRect(0, 0, width, height);
                }
                if (a89Var.getClipToPadding()) {
                    canvas.clipRect(a89Var.getPaddingLeft(), a89Var.getPaddingTop(), width - a89Var.getPaddingRight(), height - a89Var.getPaddingBottom());
                }
                a89Var.e(canvas, rectF);
                break;
            default:
                t02Var.f(canvas, rectF);
                break;
        }
    }
}
