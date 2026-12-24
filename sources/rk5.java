// default package

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class rk5 extends a {
    public final /* synthetic */ xl2 L1;
    public final /* synthetic */ yl5 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rk5(yl5 yl5Var, LaunchActivity launchActivity, xl2 xl2Var) {
        super(launchActivity, null);
        this.M1 = yl5Var;
        this.L1 = xl2Var;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - cn.M(1.0f));
            int alpha = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            xl2 xl2Var = this.L1;
            xl2Var.f = alpha;
            xl2Var.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.M1.b.invalidate();
        }
    }
}
