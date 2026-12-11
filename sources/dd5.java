// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dd5 extends vw3 {
    public final /* synthetic */ xe5 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dd5(xe5 xe5Var, LaunchActivity launchActivity, ee5 ee5Var, e eVar, ewb ewbVar) {
        super(launchActivity, ee5Var, eVar, 5, true, ewbVar);
        this.d0 = xe5Var;
    }

    @Override // vw3
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        xe5 xe5Var = this.d0;
        xe5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - xe5Var.m5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // vw3
    public final void g() {
        super.g();
        y44 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.d0.b.getPaddingBottom());
        }
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        ab4 ab4Var = this.d0.m5;
        if (ab4Var.f == 0.0f) {
            ab4Var.c(getMeasuredHeight());
        } else {
            ab4Var.a(getMeasuredHeight());
        }
    }

    @Override // vw3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.N ? Math.max(0, getKeyboardHeight()) : 0;
        tbd tbdVar = this.d0.s3;
        if (max > 0) {
            tbdVar.g(max);
        } else {
            tbdVar.i(false);
        }
    }
}
