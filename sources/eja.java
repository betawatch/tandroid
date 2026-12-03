// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class eja extends ow3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final /* synthetic */ zja h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eja(zja zjaVar, Context context, lja ljaVar, stb stbVar) {
        super(context, ljaVar, null, 1, true, stbVar);
        this.h0 = zjaVar;
    }

    @Override // ow3
    public final void c() {
        this.h0.O0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            aw3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new dja(editText, (byte) 0));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(k63.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override // ow3
    public final void g() {
        super.g();
        s44 emojiView = getEmojiView();
        zja zjaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(zjaVar.x2.d);
        }
        FrameLayout frameLayout = zjaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        cja cjaVar = zjaVar.i1;
        if (cjaVar != null) {
            cjaVar.bringToFront();
        }
        cja cjaVar2 = zjaVar.l1;
        if (cjaVar2 != null) {
            cjaVar2.bringToFront();
        }
    }

    @Override // ow3
    public final void t(int i, int i2) {
        zja zjaVar = this.h0;
        cja cjaVar = zjaVar.i1;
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
        zjaVar.m2 = cjaVar.getTop() + zjaVar.l2;
        cjaVar.invalidate();
    }
}
