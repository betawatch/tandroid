// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class ef5 extends ay3 {
    public final /* synthetic */ og5 g0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ef5(og5 og5Var, LaunchActivity launchActivity, xf5 xf5Var, e eVar, ule uleVar) {
        super(launchActivity, xf5Var, eVar, 5, true, uleVar);
        this.g0 = og5Var;
    }

    @Override // ay3
    public final void C() {
        this.g0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        og5 og5Var = this.g0;
        og5Var.z1.getEditText().setTranslationY(view.getMeasuredHeight() - og5Var.p5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // ay3
    public final void g() {
        super.g();
        u54 emojiView = getEmojiView();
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
        mc4 mc4Var = this.g0.p5;
        if (mc4Var.f == 0.0f) {
            mc4Var.c(getMeasuredHeight());
        } else {
            mc4Var.a(getMeasuredHeight());
        }
    }

    @Override // ay3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.Q ? Math.max(0, getKeyboardHeight()) : 0;
        j4g j4gVar = this.g0.v3;
        if (max > 0) {
            j4gVar.g(max);
        } else {
            j4gVar.i(false);
        }
    }
}
