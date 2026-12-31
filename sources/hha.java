// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class hha extends jw3 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final /* synthetic */ bia k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hha(bia biaVar, Context context, oha ohaVar, wue wueVar) {
        super(context, ohaVar, null, 1, true, wueVar);
        this.k0 = biaVar;
    }

    @Override // jw3
    public final void c() {
        this.k0.P0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            xv3 editText = this.k0.m1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new f2a(editText, (byte) 10));
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(t43.f);
            ofFloat.start();
            this.g0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override // jw3
    public final void g() {
        super.g();
        w34 emojiView = getEmojiView();
        bia biaVar = this.k0;
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(biaVar.A2.d);
        }
        FrameLayout frameLayout = biaVar.W1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        gha ghaVar = biaVar.l1;
        if (ghaVar != null) {
            ghaVar.bringToFront();
        }
        gha ghaVar2 = biaVar.o1;
        if (ghaVar2 != null) {
            ghaVar2.bringToFront();
        }
    }

    @Override // jw3
    public final void t(int i, int i2) {
        bia biaVar = this.k0;
        gha ghaVar = biaVar.l1;
        if (TextUtils.isEmpty(getEditText().getText())) {
            getEditText().animate().cancel();
            getEditText().setOffsetY(0.0f);
            this.g0 = false;
        } else {
            this.g0 = true;
            this.h0 = getEditText().getMeasuredHeight();
            this.i0 = getEditText().getScrollY();
            invalidate();
        }
        biaVar.p2 = ghaVar.getTop() + biaVar.o2;
        ghaVar.invalidate();
    }
}
