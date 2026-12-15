// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final class ie8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ie8(hf8 hf8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = hf8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        hf8 hf8Var = this.b;
        switch (b) {
            case 0:
                if (hf8Var.g2.getVisibility() == 0 && hf8Var.g2.getLayoutParams().width != (x = (int) (((hf8Var.b2.getX() + hf8Var.b2.getMeasuredWidth()) - hf8Var.g2.getX()) + bm.M(10.0f)))) {
                    hf8Var.g2.getLayoutParams().width = x;
                    hf8Var.g2.invalidate();
                    hf8Var.g2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (hf8Var.e1 && hf8Var.s0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - hf8Var.s0.c()) - bm.M(6.0f), 0.0f);
                    float e = hf8Var.u0.e(false, hf8Var.w0 ? 1.0f : 0.0f);
                    canvas.scale(e, e, hf8Var.s0.c() / 2.0f, bm.M(20.0f));
                    io ioVar = hf8Var.s0;
                    ioVar.C = uv7.d4;
                    ioVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (hf8Var.e1 && hf8Var.r0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - hf8Var.r0.c()) - bm.M(6.0f), 0.0f);
                    float e2 = hf8Var.t0.e(false, hf8Var.v0 ? 1.0f : 0.0f);
                    canvas.scale(e2, e2, hf8Var.r0.c() / 2.0f, bm.M(20.0f));
                    io ioVar2 = hf8Var.r0;
                    ioVar2.C = uv7.d4;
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
        hf8 hf8Var = this.b;
        switch (b) {
            case 1:
                return drawable == hf8Var.s0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == hf8Var.r0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
