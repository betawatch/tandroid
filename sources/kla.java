// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class kla extends vw3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final /* synthetic */ gma h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kla(gma gmaVar, Context context, rla rlaVar, ewb ewbVar) {
        super(context, rlaVar, null, 1, true, ewbVar);
        this.h0 = gmaVar;
    }

    @Override // vw3
    public final void c() {
        this.h0.O0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            hw3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new oaa(editText, (byte) 6));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(r63.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override // vw3
    public final void g() {
        super.g();
        y44 emojiView = getEmojiView();
        gma gmaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(gmaVar.x2.d);
        }
        FrameLayout frameLayout = gmaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        jla jlaVar = gmaVar.i1;
        if (jlaVar != null) {
            jlaVar.bringToFront();
        }
        jla jlaVar2 = gmaVar.l1;
        if (jlaVar2 != null) {
            jlaVar2.bringToFront();
        }
    }

    @Override // vw3
    public final void t(int i, int i2) {
        gma gmaVar = this.h0;
        jla jlaVar = gmaVar.i1;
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
        gmaVar.m2 = jlaVar.getTop() + gmaVar.l2;
        jlaVar.invalidate();
    }
}
