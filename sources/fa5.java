// default package

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class fa5 extends a {
    public final /* synthetic */ qh2 H1;
    public final /* synthetic */ lb5 I1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fa5(lb5 lb5Var, LaunchActivity launchActivity, qh2 qh2Var) {
        super(launchActivity, null);
        this.I1 = lb5Var;
        this.H1 = qh2Var;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - hl.M(1.0f));
            int alpha = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            qh2 qh2Var = this.H1;
            qh2Var.f = alpha;
            qh2Var.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.I1.b.invalidate();
        }
    }
}
