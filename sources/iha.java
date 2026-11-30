// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class iha extends vu3 {
    public boolean W;
    public int a0;
    public int b0;
    public ValueAnimator c0;
    public final /* synthetic */ dia d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public iha(dia diaVar, Context context, pha phaVar, trb trbVar) {
        super(context, phaVar, null, 1, true, trbVar);
        this.d0 = diaVar;
    }

    @Override // vu3
    public final void c(float f) {
        this.d0.U0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            lu3 editText = this.d0.n1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.b0 - editText.getScrollY()) + (this.a0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new q79(editText, (byte) 26));
            ValueAnimator valueAnimator = this.c0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.c0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(v43.f);
            ofFloat.start();
            this.W = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override // vu3
    public final void f() {
        super.f();
        a34 emojiView = getEmojiView();
        dia diaVar = this.d0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(diaVar.B2.d);
        }
        FrameLayout frameLayout = diaVar.X1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        hha hhaVar = diaVar.m1;
        if (hhaVar != null) {
            hhaVar.bringToFront();
        }
        hha hhaVar2 = diaVar.p1;
        if (hhaVar2 != null) {
            hhaVar2.bringToFront();
        }
    }

    @Override // vu3
    public final void q(int i, int i2) {
        dia diaVar = this.d0;
        hha hhaVar = diaVar.m1;
        if (TextUtils.isEmpty(getEditText().getText())) {
            getEditText().animate().cancel();
            getEditText().setOffsetY(0.0f);
            this.W = false;
        } else {
            this.W = true;
            this.a0 = getEditText().getMeasuredHeight();
            this.b0 = getEditText().getScrollY();
            invalidate();
        }
        diaVar.q2 = hhaVar.getTop() + diaVar.p2;
        hhaVar.invalidate();
    }
}
