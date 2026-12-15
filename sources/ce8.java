// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final class ce8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ce8(bf8 bf8Var, Context context, byte b) {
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
                if (bf8Var.g2.getVisibility() == 0 && bf8Var.g2.getLayoutParams().width != (x = (int) (((bf8Var.b2.getX() + bf8Var.b2.getMeasuredWidth()) - bf8Var.g2.getX()) + bm.M(10.0f)))) {
                    bf8Var.g2.getLayoutParams().width = x;
                    bf8Var.g2.invalidate();
                    bf8Var.g2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (bf8Var.e1 && bf8Var.s0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - bf8Var.s0.c()) - bm.M(6.0f), 0.0f);
                    float e = bf8Var.u0.e(false, bf8Var.w0 ? 1.0f : 0.0f);
                    canvas.scale(e, e, bf8Var.s0.c() / 2.0f, bm.M(20.0f));
                    io ioVar = bf8Var.s0;
                    ioVar.C = ov7.d4;
                    ioVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (bf8Var.e1 && bf8Var.r0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - bf8Var.r0.c()) - bm.M(6.0f), 0.0f);
                    float e2 = bf8Var.t0.e(false, bf8Var.v0 ? 1.0f : 0.0f);
                    canvas.scale(e2, e2, bf8Var.r0.c() / 2.0f, bm.M(20.0f));
                    io ioVar2 = bf8Var.r0;
                    ioVar2.C = ov7.d4;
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
        bf8 bf8Var = this.b;
        switch (b) {
            case 1:
                return drawable == bf8Var.s0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == bf8Var.r0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
