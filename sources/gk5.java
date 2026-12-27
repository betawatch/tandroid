// default package

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gk5 extends a {
    public final /* synthetic */ nl2 L1;
    public final /* synthetic */ nl5 M1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gk5(nl5 nl5Var, LaunchActivity launchActivity, nl2 nl2Var) {
        super(launchActivity, null);
        this.M1 = nl5Var;
        this.L1 = nl2Var;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - an.M(1.0f));
            int alpha = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            nl2 nl2Var = this.L1;
            nl2Var.f = alpha;
            nl2Var.draw(canvas);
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
