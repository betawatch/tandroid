// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class jb5 extends nw3 {
    public final /* synthetic */ ed5 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jb5(ed5 ed5Var, LaunchActivity launchActivity, kc5 kc5Var, e eVar, stb stbVar) {
        super(launchActivity, kc5Var, eVar, 5, true, stbVar);
        this.d0 = ed5Var;
    }

    @Override // nw3
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        ed5 ed5Var = this.d0;
        ed5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - ed5Var.m5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // nw3
    public final void g() {
        super.g();
        r44 emojiView = getEmojiView();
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

    @Override // nw3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.N ? Math.max(0, getKeyboardHeight()) : 0;
        o9d o9dVar = this.d0.s3;
        if (max > 0) {
            o9dVar.g(max);
        } else {
            o9dVar.i(false);
        }
    }
}
