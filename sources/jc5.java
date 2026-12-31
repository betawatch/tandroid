// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class jc5 extends jw3 {
    public final /* synthetic */ rd5 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jc5(rd5 rd5Var, LaunchActivity launchActivity, ad5 ad5Var, e eVar, wue wueVar) {
        super(launchActivity, ad5Var, eVar, 5, true, wueVar);
        this.g0 = rd5Var;
    }

    @Override // jw3
    public final void C() {
        this.g0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        rd5 rd5Var = this.g0;
        rd5Var.z1.getEditText().setTranslationY(view.getMeasuredHeight() - rd5Var.p5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // jw3
    public final void g() {
        super.g();
        w34 emojiView = getEmojiView();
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
        la4 la4Var = this.g0.p5;
        if (la4Var.f == 0.0f) {
            la4Var.c(getMeasuredHeight());
        } else {
            la4Var.a(getMeasuredHeight());
        }
    }

    @Override // jw3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.Q ? Math.max(0, getKeyboardHeight()) : 0;
        ybg ybgVar = this.g0.v3;
        if (max > 0) {
            ybgVar.g(max);
        } else {
            ybgVar.i(false);
        }
    }
}
