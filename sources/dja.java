// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class dja extends nw3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final /* synthetic */ yja h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dja(yja yjaVar, Context context, kja kjaVar, rtb rtbVar) {
        super(context, kjaVar, null, 1, true, rtbVar);
        this.h0 = yjaVar;
    }

    @Override // nw3
    public final void c() {
        this.h0.O0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            zv3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new cja(editText, (byte) 0));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(j63.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override // nw3
    public final void g() {
        super.g();
        r44 emojiView = getEmojiView();
        yja yjaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(yjaVar.x2.d);
        }
        FrameLayout frameLayout = yjaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        bja bjaVar = yjaVar.i1;
        if (bjaVar != null) {
            bjaVar.bringToFront();
        }
        bja bjaVar2 = yjaVar.l1;
        if (bjaVar2 != null) {
            bjaVar2.bringToFront();
        }
    }

    @Override // nw3
    public final void t(int i, int i2) {
        yja yjaVar = this.h0;
        bja bjaVar = yjaVar.i1;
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
        yjaVar.m2 = bjaVar.getTop() + yjaVar.l2;
        bjaVar.invalidate();
    }
}
