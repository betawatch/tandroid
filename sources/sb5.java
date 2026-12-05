// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class sb5 extends pw3 {
    public final /* synthetic */ nd5 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sb5(nd5 nd5Var, LaunchActivity launchActivity, tc5 tc5Var, e eVar, hvb hvbVar) {
        super(launchActivity, tc5Var, eVar, 5, true, hvbVar);
        this.d0 = nd5Var;
    }

    @Override // pw3
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        nd5 nd5Var = this.d0;
        nd5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - nd5Var.m5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // pw3
    public final void g() {
        super.g();
        s44 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.d0.b.getPaddingBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ta4 ta4Var = this.d0.m5;
        if (ta4Var.f == 0.0f) {
            ta4Var.c(getMeasuredHeight());
        } else {
            ta4Var.a(getMeasuredHeight());
        }
    }

    @Override // pw3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.N ? Math.max(0, getKeyboardHeight()) : 0;
        cbd cbdVar = this.d0.s3;
        if (max > 0) {
            cbdVar.g(max);
        } else {
            cbdVar.i(false);
        }
    }
}
