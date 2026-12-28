// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cf5 extends zx3 {
    public final /* synthetic */ mg5 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cf5(mg5 mg5Var, LaunchActivity launchActivity, vf5 vf5Var, e eVar, wie wieVar) {
        super(launchActivity, vf5Var, eVar, 5, true, wieVar);
        this.g0 = mg5Var;
    }

    @Override // zx3
    public final void C() {
        this.g0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        mg5 mg5Var = this.g0;
        mg5Var.z1.getEditText().setTranslationY(view.getMeasuredHeight() - mg5Var.p5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // zx3
    public final void g() {
        super.g();
        t54 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.g0.b.getPaddingBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        lc4 lc4Var = this.g0.p5;
        if (lc4Var.f == 0.0f) {
            lc4Var.c(getMeasuredHeight());
        } else {
            lc4Var.a(getMeasuredHeight());
        }
    }

    @Override // zx3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.Q ? Math.max(0, getKeyboardHeight()) : 0;
        o0g o0gVar = this.g0.v3;
        if (max > 0) {
            o0gVar.g(max);
        } else {
            o0gVar.i(false);
        }
    }
}
