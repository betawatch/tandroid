// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class oa5 extends tv3 {
    public final /* synthetic */ jc5 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oa5(jc5 jc5Var, LaunchActivity launchActivity, pb5 pb5Var, e eVar, atb atbVar) {
        super(launchActivity, pb5Var, eVar, 5, true, atbVar);
        this.d0 = jc5Var;
    }

    @Override // tv3
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        jc5 jc5Var = this.d0;
        jc5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - jc5Var.m5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // tv3
    public final void g() {
        super.g();
        w34 emojiView = getEmojiView();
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
        z94 z94Var = this.d0.m5;
        if (z94Var.f == 0.0f) {
            z94Var.c(getMeasuredHeight());
        } else {
            z94Var.a(getMeasuredHeight());
        }
    }

    @Override // tv3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.N ? Math.max(0, getKeyboardHeight()) : 0;
        p8d p8dVar = this.d0.s3;
        if (max > 0) {
            p8dVar.g(max);
        } else {
            p8dVar.i(false);
        }
    }
}
