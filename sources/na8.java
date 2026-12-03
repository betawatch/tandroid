// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final class na8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nb8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ na8(nb8 nb8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = nb8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        nb8 nb8Var = this.b;
        switch (b) {
            case 0:
                if (nb8Var.z2.getVisibility() == 0 && nb8Var.z2.getLayoutParams().width != (x = (int) (((nb8Var.u2.getX() + nb8Var.u2.getMeasuredWidth()) - nb8Var.z2.getX()) + ol.M(10.0f)))) {
                    nb8Var.z2.getLayoutParams().width = x;
                    nb8Var.z2.invalidate();
                    nb8Var.z2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (nb8Var.x1 && nb8Var.L0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - nb8Var.L0.c()) - ol.M(6.0f), 0.0f);
                    float e = nb8Var.N0.e(false, nb8Var.P0 ? 1.0f : 0.0f);
                    canvas.scale(e, e, nb8Var.L0.c() / 2.0f, ol.M(20.0f));
                    tn tnVar = nb8Var.L0;
                    tnVar.C = ds7.d4;
                    tnVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (nb8Var.x1 && nb8Var.K0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - nb8Var.K0.c()) - ol.M(6.0f), 0.0f);
                    float e2 = nb8Var.M0.e(false, nb8Var.O0 ? 1.0f : 0.0f);
                    canvas.scale(e2, e2, nb8Var.K0.c() / 2.0f, ol.M(20.0f));
                    tn tnVar2 = nb8Var.K0;
                    tnVar2.C = ds7.d4;
                    tnVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        nb8 nb8Var = this.b;
        switch (b) {
            case 1:
                return drawable == nb8Var.L0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == nb8Var.K0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
