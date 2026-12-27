// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.widget.FrameLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class gva extends a14 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final /* synthetic */ bwa k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gva(bwa bwaVar, Context context, nva nvaVar, bqd bqdVar) {
        super(context, nvaVar, null, 1, true, bqdVar);
        this.k0 = bwaVar;
    }

    @Override // a14
    public final void c() {
        this.k0.P0();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            n04 editText = this.k0.m1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new gfa(editText, (byte) 10));
            ValueAnimator valueAnimator = this.j0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.j0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(c93.f);
            ofFloat.start();
            this.g0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override // a14
    public final void g() {
        super.g();
        i94 emojiView = getEmojiView();
        bwa bwaVar = this.k0;
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(bwaVar.A2.d);
        }
        FrameLayout frameLayout = bwaVar.W1;
        if (frameLayout != null) {
            frameLayout.bringToFront();
        }
        fva fvaVar = bwaVar.l1;
        if (fvaVar != null) {
            fvaVar.bringToFront();
        }
        fva fvaVar2 = bwaVar.o1;
        if (fvaVar2 != null) {
            fvaVar2.bringToFront();
        }
    }

    @Override // a14
    public final void t(int i, int i2) {
        bwa bwaVar = this.k0;
        fva fvaVar = bwaVar.l1;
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
        bwaVar.p2 = fvaVar.getTop() + bwaVar.o2;
        fvaVar.invalidate();
    }
}
