// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final class ll8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ll8(jm8 jm8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = jm8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        jm8 jm8Var = this.b;
        switch (b) {
            case 0:
                if (jm8Var.j2.getVisibility() == 0 && jm8Var.j2.getLayoutParams().width != (x = (int) (((jm8Var.e2.getX() + jm8Var.e2.getMeasuredWidth()) - jm8Var.j2.getX()) + cn.M(10.0f)))) {
                    jm8Var.j2.getLayoutParams().width = x;
                    jm8Var.j2.invalidate();
                    jm8Var.j2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (jm8Var.h1 && jm8Var.v0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - jm8Var.v0.c()) - cn.M(6.0f), 0.0f);
                    float f = jm8Var.x0.f(false, jm8Var.z0 ? 1.0f : 0.0f);
                    canvas.scale(f, f, jm8Var.v0.c() / 2.0f, cn.M(20.0f));
                    jp jpVar = jm8Var.v0;
                    jpVar.C = v28.d4;
                    jpVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (jm8Var.h1 && jm8Var.u0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - jm8Var.u0.c()) - cn.M(6.0f), 0.0f);
                    float f2 = jm8Var.w0.f(false, jm8Var.y0 ? 1.0f : 0.0f);
                    canvas.scale(f2, f2, jm8Var.u0.c() / 2.0f, cn.M(20.0f));
                    jp jpVar2 = jm8Var.u0;
                    jpVar2.C = v28.d4;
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
        jm8 jm8Var = this.b;
        switch (b) {
            case 1:
                return drawable == jm8Var.v0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == jm8Var.u0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
