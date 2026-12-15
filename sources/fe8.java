// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final class fe8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ fe8(ef8 ef8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ef8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        ef8 ef8Var = this.b;
        switch (b) {
            case 0:
                if (ef8Var.g2.getVisibility() == 0 && ef8Var.g2.getLayoutParams().width != (x = (int) (((ef8Var.b2.getX() + ef8Var.b2.getMeasuredWidth()) - ef8Var.g2.getX()) + bm.M(10.0f)))) {
                    ef8Var.g2.getLayoutParams().width = x;
                    ef8Var.g2.invalidate();
                    ef8Var.g2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (ef8Var.e1 && ef8Var.s0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ef8Var.s0.c()) - bm.M(6.0f), 0.0f);
                    float e = ef8Var.u0.e(false, ef8Var.w0 ? 1.0f : 0.0f);
                    canvas.scale(e, e, ef8Var.s0.c() / 2.0f, bm.M(20.0f));
                    io ioVar = ef8Var.s0;
                    ioVar.C = rv7.d4;
                    ioVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (ef8Var.e1 && ef8Var.r0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ef8Var.r0.c()) - bm.M(6.0f), 0.0f);
                    float e2 = ef8Var.t0.e(false, ef8Var.v0 ? 1.0f : 0.0f);
                    canvas.scale(e2, e2, ef8Var.r0.c() / 2.0f, bm.M(20.0f));
                    io ioVar2 = ef8Var.r0;
                    ioVar2.C = rv7.d4;
                    ioVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        ef8 ef8Var = this.b;
        switch (b) {
            case 1:
                return drawable == ef8Var.s0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == ef8Var.r0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
