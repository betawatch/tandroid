// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class uma extends jx3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final /* synthetic */ qna h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uma(qna qnaVar, Context context, bna bnaVar, rxb rxbVar) {
        super(context, bnaVar, null, 1, true, rxbVar);
        this.h0 = qnaVar;
    }

    @Override // jx3
    public final void c() {
        this.h0.O0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            vw3 editText = this.h0.j1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new aaa(editText, (byte) 7));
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

    @Override // jx3
    public final void g() {
        super.g();
        m54 emojiView = getEmojiView();
        qna qnaVar = this.h0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(qnaVar.x2.d);
        }
        FrameLayout frameLayout = qnaVar.T1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        tma tmaVar = qnaVar.i1;
        if (tmaVar != null) {
            tmaVar.bringToFront();
        }
        tma tmaVar2 = qnaVar.l1;
        if (tmaVar2 != null) {
            tmaVar2.bringToFront();
        }
    }

    @Override // jx3
    public final void t(int i, int i2) {
        qna qnaVar = this.h0;
        tma tmaVar = qnaVar.i1;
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
        qnaVar.m2 = tmaVar.getTop() + qnaVar.l2;
        tmaVar.invalidate();
    }
}
