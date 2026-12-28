// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final class de8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ de8(bf8 bf8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = bf8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                if (bf8Var.j2.getVisibility() == 0 && bf8Var.j2.getLayoutParams().width != (x = (int) (((bf8Var.e2.getX() + bf8Var.e2.getMeasuredWidth()) - bf8Var.j2.getX()) + nm.M(10.0f)))) {
                    bf8Var.j2.getLayoutParams().width = x;
                    bf8Var.j2.invalidate();
                    bf8Var.j2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (bf8Var.h1 && bf8Var.v0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - bf8Var.v0.c()) - nm.M(6.0f), 0.0f);
                    float f = bf8Var.x0.f(false, bf8Var.z0 ? 1.0f : 0.0f);
                    canvas.scale(f, f, bf8Var.v0.c() / 2.0f, nm.M(20.0f));
                    uo uoVar = bf8Var.v0;
                    uoVar.C = yv7.d4;
                    uoVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (bf8Var.h1 && bf8Var.u0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - bf8Var.u0.c()) - nm.M(6.0f), 0.0f);
                    float f2 = bf8Var.w0.f(false, bf8Var.y0 ? 1.0f : 0.0f);
                    canvas.scale(f2, f2, bf8Var.u0.c() / 2.0f, nm.M(20.0f));
                    uo uoVar2 = bf8Var.u0;
                    uoVar2.C = yv7.d4;
                    uoVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        bf8 bf8Var = this.b;
        switch (b) {
            case 1:
                return drawable == bf8Var.v0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == bf8Var.u0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
