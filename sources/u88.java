// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes3.dex */
public final class u88 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ t98 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ u88(t98 t98Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = t98Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        t98 t98Var = this.b;
        switch (b) {
            case 0:
                if (t98Var.v2.getVisibility() == 0 && t98Var.v2.getLayoutParams().width != (x = (int) (((t98Var.q2.getX() + t98Var.q2.getMeasuredWidth()) - t98Var.v2.getX()) + hl.M(10.0f)))) {
                    t98Var.v2.getLayoutParams().width = x;
                    t98Var.v2.invalidate();
                    t98Var.v2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (t98Var.t1 && t98Var.H0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - t98Var.H0.c()) - hl.M(6.0f), 0.0f);
                    float e = t98Var.J0.e(false, t98Var.L0 ? 1.0f : 0.0f);
                    canvas.scale(e, e, t98Var.H0.c() / 2.0f, hl.M(20.0f));
                    hn hnVar = t98Var.H0;
                    hnVar.C = lq7.d4;
                    hnVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (t98Var.t1 && t98Var.G0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - t98Var.G0.c()) - hl.M(6.0f), 0.0f);
                    float e2 = t98Var.I0.e(false, t98Var.K0 ? 1.0f : 0.0f);
                    canvas.scale(e2, e2, t98Var.G0.c() / 2.0f, hl.M(20.0f));
                    hn hnVar2 = t98Var.G0;
                    hnVar2.C = lq7.d4;
                    hnVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        t98 t98Var = this.b;
        switch (b) {
            case 1:
                return drawable == t98Var.H0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == t98Var.G0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
