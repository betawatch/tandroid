// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class n85 extends su3 {
    public final /* synthetic */ ha5 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n85(ha5 ha5Var, LaunchActivity launchActivity, o95 o95Var, e eVar, kqb kqbVar) {
        super(launchActivity, o95Var, eVar, 5, true, kqbVar);
        this.W = ha5Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        ha5 ha5Var = this.W;
        ha5Var.A1.getEditText().setTranslationY(view.getMeasuredHeight() - ha5Var.q5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // su3
    public final void f() {
        super.f();
        x24 emojiView = getEmojiView();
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
        c94 c94Var = this.W.q5;
        if (c94Var.f == 0.0f) {
            c94Var.c(getMeasuredHeight());
        } else {
            c94Var.a(getMeasuredHeight());
        }
    }

    @Override // su3
    public final void p() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.O ? Math.max(0, getKeyboardHeight()) : 0;
        s5d s5dVar = this.W.w3;
        if (max > 0) {
            s5dVar.g(max);
        } else {
            s5dVar.i(false);
        }
    }

    @Override // su3
    public final void y() {
        this.W.b.requestApplyInsets();
    }
}
