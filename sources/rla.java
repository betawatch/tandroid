// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class rla extends xw3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final /* synthetic */ nma h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rla(nma nmaVar, Context context, yla ylaVar, iwb iwbVar) {
        super(context, ylaVar, null, 1, true, iwbVar);
        this.h0 = nmaVar;
    }

    @Override // xw3
    public final void c() {
        this.h0.O0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            jw3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new y8a(editText, (byte) 8));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(t63.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override // xw3
    public final void g() {
        super.g();
        a54 emojiView = getEmojiView();
        nma nmaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(nmaVar.x2.d);
        }
        FrameLayout frameLayout = nmaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        qla qlaVar = nmaVar.i1;
        if (qlaVar != null) {
            qlaVar.bringToFront();
        }
        qla qlaVar2 = nmaVar.l1;
        if (qlaVar2 != null) {
            qlaVar2.bringToFront();
        }
    }

    @Override // xw3
    public final void t(int i, int i2) {
        nma nmaVar = this.h0;
        qla qlaVar = nmaVar.i1;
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
        nmaVar.m2 = qlaVar.getTop() + nmaVar.l2;
        qlaVar.invalidate();
    }
}
