// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class na5 extends zu3 {
    public final /* synthetic */ vb5 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public na5(vb5 vb5Var, LaunchActivity launchActivity, eb5 eb5Var, e eVar, ave aveVar) {
        super(launchActivity, eb5Var, eVar, 5, true, aveVar);
        this.g0 = vb5Var;
    }

    @Override // zu3
    public final void C() {
        this.g0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        vb5 vb5Var = this.g0;
        vb5Var.z1.getEditText().setTranslationY(view.getMeasuredHeight() - vb5Var.p5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // zu3
    public final void g() {
        super.g();
        d24 emojiView = getEmojiView();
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
        t84 t84Var = this.g0.p5;
        if (t84Var.f == 0.0f) {
            t84Var.c(getMeasuredHeight());
        } else {
            t84Var.a(getMeasuredHeight());
        }
    }

    @Override // zu3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.Q ? Math.max(0, getKeyboardHeight()) : 0;
        vbg vbgVar = this.g0.v3;
        if (max > 0) {
            vbgVar.g(max);
        } else {
            vbgVar.i(false);
        }
    }
}
