// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final class lm8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ lm8(jn8 jn8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = jn8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        jn8 jn8Var = this.b;
        switch (b) {
            case 0:
                if (jn8Var.j2.getVisibility() == 0 && jn8Var.j2.getLayoutParams().width != (x = (int) (((jn8Var.e2.getX() + jn8Var.e2.getMeasuredWidth()) - jn8Var.j2.getX()) + cn.M(10.0f)))) {
                    jn8Var.j2.getLayoutParams().width = x;
                    jn8Var.j2.invalidate();
                    jn8Var.j2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (jn8Var.h1 && jn8Var.v0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - jn8Var.v0.c()) - cn.M(6.0f), 0.0f);
                    float f = jn8Var.x0.f(false, jn8Var.z0 ? 1.0f : 0.0f);
                    canvas.scale(f, f, jn8Var.v0.c() / 2.0f, cn.M(20.0f));
                    jp jpVar = jn8Var.v0;
                    jpVar.C = j38.d4;
                    jpVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (jn8Var.h1 && jn8Var.u0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - jn8Var.u0.c()) - cn.M(6.0f), 0.0f);
                    float f2 = jn8Var.w0.f(false, jn8Var.y0 ? 1.0f : 0.0f);
                    canvas.scale(f2, f2, jn8Var.u0.c() / 2.0f, cn.M(20.0f));
                    jp jpVar2 = jn8Var.u0;
                    jpVar2.C = j38.d4;
                    jpVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        jn8 jn8Var = this.b;
        switch (b) {
            case 1:
                return drawable == jn8Var.v0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == jn8Var.u0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
