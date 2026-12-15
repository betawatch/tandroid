// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class ana extends mx3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final /* synthetic */ wna h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ana(wna wnaVar, Context context, hna hnaVar, cyb cybVar) {
        super(context, hnaVar, null, 1, true, cybVar);
        this.h0 = wnaVar;
    }

    @Override // mx3
    public final void c() {
        this.h0.O0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            yw3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new gaa(editText, (byte) 7));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(f73.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override // mx3
    public final void g() {
        super.g();
        p54 emojiView = getEmojiView();
        wna wnaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(wnaVar.x2.d);
        }
        FrameLayout frameLayout = wnaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        zma zmaVar = wnaVar.i1;
        if (zmaVar != null) {
            zmaVar.bringToFront();
        }
        zma zmaVar2 = wnaVar.l1;
        if (zmaVar2 != null) {
            zmaVar2.bringToFront();
        }
    }

    @Override // mx3
    public final void t(int i, int i2) {
        wna wnaVar = this.h0;
        zma zmaVar = wnaVar.i1;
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
        wnaVar.m2 = zmaVar.getTop() + wnaVar.l2;
        zmaVar.invalidate();
    }
}
