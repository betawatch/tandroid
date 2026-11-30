// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class cga extends su3 {
    public boolean W;
    public int a0;
    public int b0;
    public ValueAnimator c0;
    public final /* synthetic */ xga d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cga(xga xgaVar, Context context, jga jgaVar, kqb kqbVar) {
        super(context, jgaVar, null, 1, true, kqbVar);
        this.d0 = xgaVar;
    }

    @Override // su3
    public final void c(float f) {
        this.d0.U0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            hu3 editText = this.d0.n1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.b0 - editText.getScrollY()) + (this.a0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new k69(editText, (byte) 26));
            ValueAnimator valueAnimator = this.c0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.c0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(t43.f);
            ofFloat.start();
            this.W = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override // su3
    public final void f() {
        super.f();
        x24 emojiView = getEmojiView();
        xga xgaVar = this.d0;
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(xgaVar.B2.d);
        }
        FrameLayout frameLayout = xgaVar.X1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        bga bgaVar = xgaVar.m1;
        if (bgaVar != null) {
            bgaVar.bringToFront();
        }
        bga bgaVar2 = xgaVar.p1;
        if (bgaVar2 != null) {
            bgaVar2.bringToFront();
        }
    }

    @Override // su3
    public final void q(int i, int i2) {
        xga xgaVar = this.d0;
        bga bgaVar = xgaVar.m1;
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
        xgaVar.q2 = bgaVar.getTop() + xgaVar.p2;
        bgaVar.invalidate();
    }
}
