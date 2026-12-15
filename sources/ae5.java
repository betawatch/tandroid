// default package

import android.graphics.Canvas;
import android.view.View;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ae5 extends lx3 {
    public final /* synthetic */ uf5 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ae5(uf5 uf5Var, LaunchActivity launchActivity, bf5 bf5Var, e eVar, yxb yxbVar) {
        super(launchActivity, bf5Var, eVar, 5, true, yxbVar);
        this.d0 = uf5Var;
    }

    @Override // lx3
    public final void C() {
        this.d0.b.requestApplyInsets();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        if (view != getEditText()) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        uf5 uf5Var = this.d0;
        uf5Var.w1.getEditText().setTranslationY(view.getMeasuredHeight() - uf5Var.m5.f);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // lx3
    public final void g() {
        super.g();
        o54 emojiView = getEmojiView();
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
        qb4 qb4Var = this.d0.m5;
        if (qb4Var.f == 0.0f) {
            qb4Var.c(getMeasuredHeight());
        } else {
            qb4Var.a(getMeasuredHeight());
        }
    }

    @Override // lx3
    public final void r() {
        int max = this.e ? Math.max(0, getEmojiPadding()) : this.N ? Math.max(0, getKeyboardHeight()) : 0;
        vdd vddVar = this.d0.s3;
        if (max > 0) {
            vddVar.g(max);
        } else {
            vddVar.i(false);
        }
    }
}
