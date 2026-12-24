// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class ne5 extends nx3 {
    public final /* synthetic */ jg5 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ne5(jg5 jg5Var, LaunchActivity launchActivity, pf5 pf5Var, e eVar, k0c k0cVar) {
        super(launchActivity, pf5Var, eVar, 5, true, k0cVar);
        this.d0 = jg5Var;
    }

    @Override // nx3
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        jg5 jg5Var = this.d0;
        jg5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - jg5Var.m5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // nx3
    public final void g() {
        super.g();
        n54 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.w2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.d0.b.getPaddingBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ob4 ob4Var = this.d0.m5;
        if (ob4Var.f == 0.0f) {
            ob4Var.c(getMeasuredHeight());
        } else {
            ob4Var.a(getMeasuredHeight());
        }
    }

    @Override // nx3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.N ? Math.max(0, getKeyboardHeight()) : 0;
        jhd jhdVar = this.d0.s3;
        if (max > 0) {
            jhdVar.g(max);
        } else {
            jhdVar.i(false);
        }
    }
}
