// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final class n78 extends FrameLayout {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m88 b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ n78(m88 m88Var, Context context, byte b) {
        super(context);
        this.a = b;
        this.b = m88Var;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        int x;
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                if (m88Var.p2.getVisibility() == 0 && m88Var.p2.getLayoutParams().width != (x = (int) (((m88Var.k2.getX() + m88Var.k2.getMeasuredWidth()) - m88Var.p2.getX()) + gl.M(10.0f)))) {
                    m88Var.p2.getLayoutParams().width = x;
                    m88Var.p2.invalidate();
                    m88Var.p2.requestLayout();
                }
                super.dispatchDraw(canvas);
                break;
            case 1:
                super.dispatchDraw(canvas);
                if (m88Var.n1 && m88Var.B0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - m88Var.B0.c()) - gl.M(6.0f), 0.0f);
                    float e = m88Var.D0.e(false, m88Var.F0 ? 1.0f : 0.0f);
                    canvas.scale(e, e, m88Var.B0.c() / 2.0f, gl.M(20.0f));
                    gn gnVar = m88Var.B0;
                    gnVar.C = ep7.d4;
                    gnVar.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
            default:
                super.dispatchDraw(canvas);
                if (m88Var.n1 && m88Var.A0 != null) {
                    canvas.save();
                    canvas.translate((getMeasuredWidth() - m88Var.A0.c()) - gl.M(6.0f), 0.0f);
                    float e2 = m88Var.C0.e(false, m88Var.E0 ? 1.0f : 0.0f);
                    canvas.scale(e2, e2, m88Var.A0.c() / 2.0f, gl.M(20.0f));
                    gn gnVar2 = m88Var.A0;
                    gnVar2.C = ep7.d4;
                    gnVar2.draw(canvas);
                    canvas.restore();
                    break;
                }
                break;
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 1:
                return drawable == m88Var.B0 || super.verifyDrawable(drawable);
            case 2:
                return drawable == m88Var.A0 || super.verifyDrawable(drawable);
            default:
                return super.verifyDrawable(drawable);
        }
    }
}
