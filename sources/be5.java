// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class be5 extends mx3 {
    public final /* synthetic */ vf5 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public be5(vf5 vf5Var, LaunchActivity launchActivity, cf5 cf5Var, e eVar, ayb aybVar) {
        super(launchActivity, cf5Var, eVar, 5, true, aybVar);
        this.d0 = vf5Var;
    }

    @Override // mx3
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        vf5 vf5Var = this.d0;
        vf5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - vf5Var.m5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // mx3
    public final void g() {
        super.g();
        p54 emojiView = getEmojiView();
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
        rb4 rb4Var = this.d0.m5;
        if (rb4Var.f == 0.0f) {
            rb4Var.c(getMeasuredHeight());
        } else {
            rb4Var.a(getMeasuredHeight());
        }
    }

    @Override // mx3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.N ? Math.max(0, getKeyboardHeight()) : 0;
        xdd xddVar = this.d0.s3;
        if (max > 0) {
            xddVar.g(max);
        } else {
            xddVar.i(false);
        }
    }
}
