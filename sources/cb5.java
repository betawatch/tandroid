// default package

import android.graphics.Canvas;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class cb5 extends a {
    public final /* synthetic */ ji2 I1;
    public final /* synthetic */ jc5 J1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb5(jc5 jc5Var, LaunchActivity launchActivity, ji2 ji2Var) {
        super(launchActivity, null);
        this.J1 = jc5Var;
        this.I1 = ji2Var;
    }

    @Override // org.telegram.ui.ActionBar.a, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        if (getAdditionalSubtitleTextView().getVisibility() == 0) {
            canvas.save();
            canvas.translate(getSubtitleTextView().getLeft(), getSubtitleTextView().getY() - gl.M(1.0f));
            int alpha = (int) (getAdditionalSubtitleTextView().getAlpha() * 255.0f);
            ji2 ji2Var = this.I1;
            ji2Var.f = alpha;
            ji2Var.draw(canvas);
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
