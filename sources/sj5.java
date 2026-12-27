// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class sj5 extends a14 {
    public final /* synthetic */ nl5 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sj5(nl5 nl5Var, LaunchActivity launchActivity, uk5 uk5Var, e eVar, bqd bqdVar) {
        super(launchActivity, uk5Var, eVar, 5, true, bqdVar);
        this.g0 = nl5Var;
    }

    @Override // a14
    public final void C() {
        this.g0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        nl5 nl5Var = this.g0;
        nl5Var.z1.getEditText().setTranslationY(view.getMeasuredHeight() - nl5Var.p5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // a14
    public final void g() {
        super.g();
        i94 emojiView = getEmojiView();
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
        ag4 ag4Var = this.g0.p5;
        if (ag4Var.f == 0.0f) {
            ag4Var.c(getMeasuredHeight());
        } else {
            ag4Var.a(getMeasuredHeight());
        }
    }

    @Override // a14
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.Q ? Math.max(0, getKeyboardHeight()) : 0;
        p8f p8fVar = this.g0.v3;
        if (max > 0) {
            p8fVar.g(max);
        } else {
            p8fVar.i(false);
        }
    }
}
