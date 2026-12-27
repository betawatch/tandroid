// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final class hl8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ hl8(fm8 fm8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = fm8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        fm8 fm8Var = this.b;
        switch (b) {
            case 0:
                if (fm8Var.j2.getVisibility() == 0 && fm8Var.j2.getLayoutParams().width != (x = (int) (((fm8Var.e2.getX() + fm8Var.e2.getMeasuredWidth()) - fm8Var.j2.getX()) + an.M(10.0f)))) {
                    fm8Var.j2.getLayoutParams().width = x;
                    fm8Var.j2.invalidate();
                    fm8Var.j2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (fm8Var.h1 && fm8Var.v0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - fm8Var.v0.c()) - an.M(6.0f), 0.0f);
                    float f = fm8Var.x0.f(false, fm8Var.z0 ? 1.0f : 0.0f);
                    canvas.scale(f, f, fm8Var.v0.c() / 2.0f, an.M(20.0f));
                    hp hpVar = fm8Var.v0;
                    hpVar.C = q28.d4;
                    hpVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (fm8Var.h1 && fm8Var.u0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - fm8Var.u0.c()) - an.M(6.0f), 0.0f);
                    float f2 = fm8Var.w0.f(false, fm8Var.y0 ? 1.0f : 0.0f);
                    canvas.scale(f2, f2, fm8Var.u0.c() / 2.0f, an.M(20.0f));
                    hp hpVar2 = fm8Var.u0;
                    hpVar2.C = q28.d4;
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
        fm8 fm8Var = this.b;
        switch (b) {
            case 1:
                return drawable == fm8Var.v0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == fm8Var.u0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
