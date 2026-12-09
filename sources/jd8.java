// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final class jd8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ jd8(ie8 ie8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ie8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        ie8 ie8Var = this.b;
        switch (b) {
            case 0:
                if (ie8Var.f2.getVisibility() == 0 && ie8Var.f2.getLayoutParams().width != (x = (int) (((ie8Var.a2.getX() + ie8Var.a2.getMeasuredWidth()) - ie8Var.f2.getX()) + bm.M(10.0f)))) {
                    ie8Var.f2.getLayoutParams().width = x;
                    ie8Var.f2.invalidate();
                    ie8Var.f2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (ie8Var.d1 && ie8Var.r0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ie8Var.r0.c()) - bm.M(6.0f), 0.0f);
                    float e = ie8Var.t0.e(false, ie8Var.v0 ? 1.0f : 0.0f);
                    canvas.scale(e, e, ie8Var.r0.c() / 2.0f, bm.M(20.0f));
                    ho hoVar = ie8Var.r0;
                    hoVar.C = dv7.d4;
                    hoVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (ie8Var.d1 && ie8Var.q0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ie8Var.q0.c()) - bm.M(6.0f), 0.0f);
                    float e2 = ie8Var.s0.e(false, ie8Var.u0 ? 1.0f : 0.0f);
                    canvas.scale(e2, e2, ie8Var.q0.c() / 2.0f, bm.M(20.0f));
                    ho hoVar2 = ie8Var.q0;
                    hoVar2.C = dv7.d4;
                    hoVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        ie8 ie8Var = this.b;
        switch (b) {
            case 1:
                return drawable == ie8Var.r0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == ie8Var.q0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
