// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class ib5 extends nw3 {
    public final /* synthetic */ dd5 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib5(dd5 dd5Var, LaunchActivity launchActivity, jc5 jc5Var, e eVar, rtb rtbVar) {
        super(launchActivity, jc5Var, eVar, 5, true, rtbVar);
        this.d0 = dd5Var;
    }

    @Override // nw3
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        dd5 dd5Var = this.d0;
        dd5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - dd5Var.m5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // nw3
    public final void g() {
        super.g();
        r44 emojiView = getEmojiView();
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

    @Override // nw3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.N ? Math.max(0, getKeyboardHeight()) : 0;
        n9d n9dVar = this.d0.s3;
        if (max > 0) {
            n9dVar.g(max);
        } else {
            n9dVar.i(false);
        }
    }
}
