// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final class hm8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fn8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hm8(fn8 fn8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = fn8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        fn8 fn8Var = this.b;
        switch (b) {
            case 0:
                if (fn8Var.j2.getVisibility() == 0 && fn8Var.j2.getLayoutParams().width != (x = (int) (((fn8Var.e2.getX() + fn8Var.e2.getMeasuredWidth()) - fn8Var.j2.getX()) + an.M(10.0f)))) {
                    fn8Var.j2.getLayoutParams().width = x;
                    fn8Var.j2.invalidate();
                    fn8Var.j2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (fn8Var.h1 && fn8Var.v0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - fn8Var.v0.c()) - an.M(6.0f), 0.0f);
                    float f = fn8Var.x0.f(false, fn8Var.z0 ? 1.0f : 0.0f);
                    canvas.scale(f, f, fn8Var.v0.c() / 2.0f, an.M(20.0f));
                    hp hpVar = fn8Var.v0;
                    hpVar.C = e38.d4;
                    hpVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (fn8Var.h1 && fn8Var.u0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - fn8Var.u0.c()) - an.M(6.0f), 0.0f);
                    float f2 = fn8Var.w0.f(false, fn8Var.y0 ? 1.0f : 0.0f);
                    canvas.scale(f2, f2, fn8Var.u0.c() / 2.0f, an.M(20.0f));
                    hp hpVar2 = fn8Var.u0;
                    hpVar2.C = e38.d4;
                    hpVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        fn8 fn8Var = this.b;
        switch (b) {
            case 1:
                return drawable == fn8Var.v0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == fn8Var.u0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
