// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class uj5 extends b14 {
    public final /* synthetic */ pl5 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uj5(pl5 pl5Var, LaunchActivity launchActivity, wk5 wk5Var, e eVar, krd krdVar) {
        super(launchActivity, wk5Var, eVar, 5, true, krdVar);
        this.g0 = pl5Var;
    }

    @Override // b14
    public final void C() {
        this.g0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        pl5 pl5Var = this.g0;
        pl5Var.z1.getEditText().setTranslationY(view.getMeasuredHeight() - pl5Var.p5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // b14
    public final void g() {
        super.g();
        j94 emojiView = getEmojiView();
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
        bg4 bg4Var = this.g0.p5;
        if (bg4Var.f == 0.0f) {
            bg4Var.c(getMeasuredHeight());
        } else {
            bg4Var.a(getMeasuredHeight());
        }
    }

    @Override // b14
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.Q ? Math.max(0, getKeyboardHeight()) : 0;
        eaf eafVar = this.g0.v3;
        if (max > 0) {
            eafVar.g(max);
        } else {
            eafVar.i(false);
        }
    }
}
