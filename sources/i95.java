// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class i95 extends qv3 {
    public final /* synthetic */ db5 W;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i95(db5 db5Var, LaunchActivity launchActivity, ja5 ja5Var, e eVar, wqb wqbVar) {
        super(launchActivity, ja5Var, eVar, 5, true, wqbVar);
        this.W = db5Var;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        db5 db5Var = this.W;
        db5Var.A1.getEditText().setTranslationY(view.getMeasuredHeight() - db5Var.q5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // qv3
    public final void f() {
        super.f();
        t34 emojiView = getEmojiView();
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
        w94 w94Var = this.W.q5;
        if (w94Var.f == 0.0f) {
            w94Var.c(getMeasuredHeight());
        } else {
            w94Var.a(getMeasuredHeight());
        }
    }

    @Override // qv3
    public final void p() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.O ? Math.max(0, getKeyboardHeight()) : 0;
        d6d d6dVar = this.W.w3;
        if (max > 0) {
            d6dVar.g(max);
        } else {
            d6dVar.i(false);
        }
    }

    @Override // qv3
    public final void y() {
        this.W.b.requestApplyInsets();
    }
}
