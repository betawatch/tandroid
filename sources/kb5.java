// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class kb5 extends ow3 {
    public final /* synthetic */ fd5 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kb5(fd5 fd5Var, LaunchActivity launchActivity, lc5 lc5Var, e eVar, stb stbVar) {
        super(launchActivity, lc5Var, eVar, 5, true, stbVar);
        this.d0 = fd5Var;
    }

    @Override // ow3
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        fd5 fd5Var = this.d0;
        fd5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - fd5Var.m5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // ow3
    public final void g() {
        super.g();
        s44 emojiView = getEmojiView();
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
        ua4 ua4Var = this.d0.m5;
        if (ua4Var.f == 0.0f) {
            ua4Var.c(getMeasuredHeight());
        } else {
            ua4Var.a(getMeasuredHeight());
        }
    }

    @Override // ow3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.N ? Math.max(0, getKeyboardHeight()) : 0;
        n9d n9dVar = this.d0.s3;
        if (max > 0) {
            n9dVar.g(max);
        } else {
            n9dVar.i(false);
        }
    }
}
