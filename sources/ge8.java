// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final class ge8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ge8(ff8 ff8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ff8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        ff8 ff8Var = this.b;
        switch (b) {
            case 0:
                if (ff8Var.g2.getVisibility() == 0 && ff8Var.g2.getLayoutParams().width != (x = (int) (((ff8Var.b2.getX() + ff8Var.b2.getMeasuredWidth()) - ff8Var.g2.getX()) + bm.M(10.0f)))) {
                    ff8Var.g2.getLayoutParams().width = x;
                    ff8Var.g2.invalidate();
                    ff8Var.g2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (ff8Var.e1 && ff8Var.s0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ff8Var.s0.c()) - bm.M(6.0f), 0.0f);
                    float e = ff8Var.u0.e(false, ff8Var.w0 ? 1.0f : 0.0f);
                    canvas.scale(e, e, ff8Var.s0.c() / 2.0f, bm.M(20.0f));
                    io ioVar = ff8Var.s0;
                    ioVar.C = sv7.d4;
                    ioVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (ff8Var.e1 && ff8Var.r0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ff8Var.r0.c()) - bm.M(6.0f), 0.0f);
                    float e2 = ff8Var.t0.e(false, ff8Var.v0 ? 1.0f : 0.0f);
                    canvas.scale(e2, e2, ff8Var.r0.c() / 2.0f, bm.M(20.0f));
                    io ioVar2 = ff8Var.r0;
                    ioVar2.C = sv7.d4;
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
        ff8 ff8Var = this.b;
        switch (b) {
            case 1:
                return drawable == ff8Var.s0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == ff8Var.r0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
