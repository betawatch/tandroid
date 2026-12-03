// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes3.dex */
public final class oa8 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob8 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ oa8(ob8 ob8Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = ob8Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        ob8 ob8Var = this.b;
        switch (b) {
            case 0:
                if (ob8Var.z2.getVisibility() == 0 && ob8Var.z2.getLayoutParams().width != (x = (int) (((ob8Var.u2.getX() + ob8Var.u2.getMeasuredWidth()) - ob8Var.z2.getX()) + ol.M(10.0f)))) {
                    ob8Var.z2.getLayoutParams().width = x;
                    ob8Var.z2.invalidate();
                    ob8Var.z2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (ob8Var.x1 && ob8Var.L0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ob8Var.L0.c()) - ol.M(6.0f), 0.0f);
                    float e = ob8Var.N0.e(false, ob8Var.P0 ? 1.0f : 0.0f);
                    canvas.scale(e, e, ob8Var.L0.c() / 2.0f, ol.M(20.0f));
                    tn tnVar = ob8Var.L0;
                    tnVar.C = es7.d4;
                    tnVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (ob8Var.x1 && ob8Var.K0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - ob8Var.K0.c()) - ol.M(6.0f), 0.0f);
                    float e2 = ob8Var.M0.e(false, ob8Var.O0 ? 1.0f : 0.0f);
                    canvas.scale(e2, e2, ob8Var.K0.c() / 2.0f, ol.M(20.0f));
                    tn tnVar2 = ob8Var.K0;
                    tnVar2.C = es7.d4;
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
        ob8 ob8Var = this.b;
        switch (b) {
            case 1:
                return drawable == ob8Var.L0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == ob8Var.K0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
