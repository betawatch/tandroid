// default package

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class gc5 extends a {
    public final /* synthetic */ wi2 I1;
    public final /* synthetic */ nd5 J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gc5(nd5 nd5Var, LaunchActivity launchActivity, wi2 wi2Var) {
        super(launchActivity, null);
        this.J1 = nd5Var;
        this.I1 = wi2Var;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - pl.M(1.0f));
            int alpha = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            wi2 wi2Var = this.I1;
            wi2Var.f = alpha;
            wi2Var.draw(canvas);
            canvas.restore();
            invalidate();
        }
    }

    @Override // android.view.View
    public final void setAlpha(float f) {
        if (getAlpha() != f) {
            super.setAlpha(f);
            this.J1.b.invalidate();
        }
    }
}
