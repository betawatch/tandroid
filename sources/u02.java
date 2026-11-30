// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class u02 extends vu3 {
    public boolean W;
    public int a0;
    public int b0;
    public ValueAnimator c0;
    public final /* synthetic */ s12 d0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u02(s12 s12Var, Context context, f12 f12Var, trb trbVar) {
        super(context, f12Var, null, 1, true, trbVar);
        this.d0 = s12Var;
    }

    @Override // vu3
    public final void c(float f) {
        s12 s12Var = this.d0;
        s12Var.d4 = f;
        p02 p02Var = s12Var.A2;
        p02Var.setTranslationY(f);
        p02Var.invalidate();
        s12Var.O0();
        s12Var.I1(s12Var.v2, 0);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.W) {
            lu3 editText = this.d0.B2.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.b0 - editText.getScrollY()) + (this.a0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new lk(this, editText, (byte) 7));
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
    public final void e() {
        super/*nx0*/.dismiss();
    }

    @Override // vu3
    public final void f() {
        super.f();
        a34 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(hl.n);
        }
    }

    @Override // vu3
    public final void i(ActionMode actionMode, Menu menu) {
        e eVar = this.d0.Z1;
        if (eVar instanceof cv1) {
            cv1.D6(menu, ((cv1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s12 s12Var = this.d0;
        u02 u02Var = s12Var.B2;
        if (!s12Var.r3) {
            if (motionEvent.getX() <= u02Var.getEditText().getLeft() || motionEvent.getX() >= u02Var.getEditText().getRight() || motionEvent.getY() <= u02Var.getEditText().getTop() || motionEvent.getY() >= u02Var.getEditText().getBottom()) {
                s12Var.d1(u02Var.getEditText(), false);
            } else {
                s12Var.d1(u02Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.d0.F1();
    }

    @Override // vu3
    public final void q(int i, int i2) {
        s12 s12Var = this.d0;
        p02 p02Var = s12Var.A2;
        boolean z = false;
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
        if (!s12Var.W1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            s12Var.x1(z);
        }
        s12Var.T3 = p02Var.getTop() + s12Var.S3;
        p02Var.invalidate();
        s12Var.F1();
    }
}
