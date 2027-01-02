// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final class j88 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f98 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ j88(f98 f98Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = f98Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        f98 f98Var = this.b;
        switch (b) {
            case 0:
                if (f98Var.j2.getVisibility() == 0 && f98Var.j2.getLayoutParams().width != (x = (int) (((f98Var.e2.getX() + f98Var.e2.getMeasuredWidth()) - f98Var.j2.getX()) + pm.M(10.0f)))) {
                    f98Var.j2.getLayoutParams().width = x;
                    f98Var.j2.invalidate();
                    f98Var.j2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (f98Var.h1 && f98Var.v0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - f98Var.v0.c()) - pm.M(6.0f), 0.0f);
                    float f = f98Var.x0.f(false, f98Var.z0 ? 1.0f : 0.0f);
                    canvas.scale(f, f, f98Var.v0.c() / 2.0f, pm.M(20.0f));
                    wo woVar = f98Var.v0;
                    woVar.C = jq7.d4;
                    woVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (f98Var.h1 && f98Var.u0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - f98Var.u0.c()) - pm.M(6.0f), 0.0f);
                    float f2 = f98Var.w0.f(false, f98Var.y0 ? 1.0f : 0.0f);
                    canvas.scale(f2, f2, f98Var.u0.c() / 2.0f, pm.M(20.0f));
                    wo woVar2 = f98Var.u0;
                    woVar2.C = jq7.d4;
                    woVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        f98 f98Var = this.b;
        switch (b) {
            case 1:
                return drawable == f98Var.v0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == f98Var.u0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
