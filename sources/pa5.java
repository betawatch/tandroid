// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class pa5 extends uv3 {
    public final /* synthetic */ jc5 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pa5(jc5 jc5Var, LaunchActivity launchActivity, qb5 qb5Var, e eVar, ysb ysbVar) {
        super(launchActivity, qb5Var, eVar, 5, true, ysbVar);
        this.d0 = jc5Var;
    }

    @Override // uv3
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        jc5 jc5Var = this.d0;
        jc5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - jc5Var.m5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // uv3
    public final void g() {
        super.g();
        x34 emojiView = getEmojiView();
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
        aa4 aa4Var = this.d0.m5;
        if (aa4Var.f == 0.0f) {
            aa4Var.c(getMeasuredHeight());
        } else {
            aa4Var.a(getMeasuredHeight());
        }
    }

    @Override // uv3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.N ? Math.max(0, getKeyboardHeight()) : 0;
        o8d o8dVar = this.d0.s3;
        if (max > 0) {
            o8dVar.g(max);
        } else {
            o8dVar.i(false);
        }
    }
}
