// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final class ec8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ec8(dd8 dd8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = dd8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        dd8 dd8Var = this.b;
        switch (b) {
            case 0:
                if (dd8Var.f2.getVisibility() == 0 && dd8Var.f2.getLayoutParams().width != (x = (int) (((dd8Var.a2.getX() + dd8Var.a2.getMeasuredWidth()) - dd8Var.f2.getX()) + ul.M(10.0f)))) {
                    dd8Var.f2.getLayoutParams().width = x;
                    dd8Var.f2.invalidate();
                    dd8Var.f2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (dd8Var.d1 && dd8Var.r0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - dd8Var.r0.c()) - ul.M(6.0f), 0.0f);
                    float e = dd8Var.t0.e(false, dd8Var.v0 ? 1.0f : 0.0f);
                    canvas.scale(e, e, dd8Var.r0.c() / 2.0f, ul.M(20.0f));
                    zn znVar = dd8Var.r0;
                    znVar.C = yt7.d4;
                    znVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (dd8Var.d1 && dd8Var.q0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - dd8Var.q0.c()) - ul.M(6.0f), 0.0f);
                    float e2 = dd8Var.s0.e(false, dd8Var.u0 ? 1.0f : 0.0f);
                    canvas.scale(e2, e2, dd8Var.q0.c() / 2.0f, ul.M(20.0f));
                    zn znVar2 = dd8Var.q0;
                    znVar2.C = yt7.d4;
                    znVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        dd8 dd8Var = this.b;
        switch (b) {
            case 1:
                return drawable == dd8Var.r0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == dd8Var.q0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
