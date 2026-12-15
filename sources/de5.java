// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class de5 extends mx3 {
    public final /* synthetic */ xf5 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public de5(xf5 xf5Var, LaunchActivity launchActivity, ef5 ef5Var, e eVar, cyb cybVar) {
        super(launchActivity, ef5Var, eVar, 5, true, cybVar);
        this.d0 = xf5Var;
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
        xf5 xf5Var = this.d0;
        xf5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - xf5Var.m5.f);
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
        zdd zddVar = this.d0.s3;
        if (max > 0) {
            zddVar.g(max);
        } else {
            zddVar.i(false);
        }
    }
}
