// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class dk5 extends g14 {
    public final /* synthetic */ yl5 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dk5(yl5 yl5Var, LaunchActivity launchActivity, fl5 fl5Var, e eVar, h8c h8cVar) {
        super(launchActivity, fl5Var, eVar, 5, true, h8cVar);
        this.g0 = yl5Var;
    }

    @Override // g14
    public final void C() {
        this.g0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        yl5 yl5Var = this.g0;
        yl5Var.z1.getEditText().setTranslationY(view.getMeasuredHeight() - yl5Var.p5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // g14
    public final void g() {
        super.g();
        p94 emojiView = getEmojiView();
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
        ig4 ig4Var = this.g0.p5;
        if (ig4Var.f == 0.0f) {
            ig4Var.c(getMeasuredHeight());
        } else {
            ig4Var.a(getMeasuredHeight());
        }
    }

    @Override // g14
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.Q ? Math.max(0, getKeyboardHeight()) : 0;
        zqd zqdVar = this.g0.v3;
        if (max > 0) {
            zqdVar.g(max);
        } else {
            zqdVar.i(false);
        }
    }
}
