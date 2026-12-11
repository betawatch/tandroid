// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final class ad8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ad8(zd8 zd8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = zd8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        zd8 zd8Var = this.b;
        switch (b) {
            case 0:
                if (zd8Var.f2.getVisibility() == 0 && zd8Var.f2.getLayoutParams().width != (x = (int) (((zd8Var.a2.getX() + zd8Var.a2.getMeasuredWidth()) - zd8Var.f2.getX()) + am.M(10.0f)))) {
                    zd8Var.f2.getLayoutParams().width = x;
                    zd8Var.f2.invalidate();
                    zd8Var.f2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (zd8Var.d1 && zd8Var.r0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - zd8Var.r0.c()) - am.M(6.0f), 0.0f);
                    float e = zd8Var.t0.e(false, zd8Var.v0 ? 1.0f : 0.0f);
                    canvas.scale(e, e, zd8Var.r0.c() / 2.0f, am.M(20.0f));
                    ho hoVar = zd8Var.r0;
                    hoVar.C = ru7.d4;
                    hoVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (zd8Var.d1 && zd8Var.q0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - zd8Var.q0.c()) - am.M(6.0f), 0.0f);
                    float e2 = zd8Var.s0.e(false, zd8Var.u0 ? 1.0f : 0.0f);
                    canvas.scale(e2, e2, zd8Var.q0.c() / 2.0f, am.M(20.0f));
                    ho hoVar2 = zd8Var.q0;
                    hoVar2.C = ru7.d4;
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
        zd8 zd8Var = this.b;
        switch (b) {
            case 1:
                return drawable == zd8Var.r0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == zd8Var.q0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
