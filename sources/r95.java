// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class r95 extends vu3 {
    public final /* synthetic */ lb5 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r95(lb5 lb5Var, LaunchActivity launchActivity, sa5 sa5Var, e eVar, trb trbVar) {
        super(launchActivity, sa5Var, eVar, 5, true, trbVar);
        this.W = lb5Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        lb5 lb5Var = this.W;
        lb5Var.A1.getEditText().setTranslationY(view.getMeasuredHeight() - lb5Var.q5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // vu3
    public final void f() {
        super.f();
        a34 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.W.b.getPaddingBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        e94 e94Var = this.W.q5;
        if (e94Var.f == 0.0f) {
            e94Var.c(getMeasuredHeight());
        } else {
            e94Var.a(getMeasuredHeight());
        }
    }

    @Override // vu3
    public final void p() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.O ? Math.max(0, getKeyboardHeight()) : 0;
        k7d k7dVar = this.W.w3;
        if (max > 0) {
            k7dVar.g(max);
        } else {
            k7dVar.i(false);
        }
    }

    @Override // vu3
    public final void y() {
        this.W.b.requestApplyInsets();
    }
}
