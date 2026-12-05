// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class kka extends pw3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final /* synthetic */ fla h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kka(fla flaVar, Context context, rka rkaVar, hvb hvbVar) {
        super(context, rkaVar, null, 1, true, hvbVar);
        this.h0 = flaVar;
    }

    @Override // pw3
    public final void c() {
        this.h0.O0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            bw3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new saa(editText, (byte) 4));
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

    @Override // pw3
    public final void g() {
        super.g();
        s44 emojiView = getEmojiView();
        fla flaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(flaVar.x2.d);
        }
        FrameLayout frameLayout = flaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        jka jkaVar = flaVar.i1;
        if (jkaVar != null) {
            jkaVar.bringToFront();
        }
        jka jkaVar2 = flaVar.l1;
        if (jkaVar2 != null) {
            jkaVar2.bringToFront();
        }
    }

    @Override // pw3
    public final void t(int i, int i2) {
        fla flaVar = this.h0;
        jka jkaVar = flaVar.i1;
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
        flaVar.m2 = jkaVar.getTop() + flaVar.l2;
        jkaVar.invalidate();
    }
}
