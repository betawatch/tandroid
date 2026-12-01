// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class nia extends uv3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final /* synthetic */ ija h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nia(ija ijaVar, Context context, uia uiaVar, ysb ysbVar) {
        super(context, uiaVar, null, 1, true, ysbVar);
        this.h0 = ijaVar;
    }

    @Override // uv3
    public final void c() {
        this.h0.O0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            gv3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new mia(editText, (byte) 0));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(q53.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override // uv3
    public final void g() {
        super.g();
        x34 emojiView = getEmojiView();
        ija ijaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(ijaVar.x2.d);
        }
        FrameLayout frameLayout = ijaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        lia liaVar = ijaVar.i1;
        if (liaVar != null) {
            liaVar.bringToFront();
        }
        lia liaVar2 = ijaVar.l1;
        if (liaVar2 != null) {
            liaVar2.bringToFront();
        }
    }

    @Override // uv3
    public final void t(int i, int i2) {
        ija ijaVar = this.h0;
        lia liaVar = ijaVar.i1;
        if (TextUtils.isEmpty(getEditText().getText())) {
            getEditText().animate().cancel();
            getEditText().setOffsetY(0.0f);
            this.d0 = false;
        } else {
            this.d0 = true;
            this.e0 = getEditText().getMeasuredHeight();
            this.f0 = getEditText().getScrollY();
            invalidate();
        }
        ijaVar.m2 = liaVar.getTop() + ijaVar.l2;
        liaVar.invalidate();
    }
}
