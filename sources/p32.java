// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class p32 extends a14 {
    public boolean g0;
    public int h0;
    public int i0;
    public ValueAnimator j0;
    public final /* synthetic */ s42 k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p32(s42 s42Var, Context context, b42 b42Var, bqd bqdVar) {
        super(context, b42Var, null, 1, true, bqdVar);
        this.k0 = s42Var;
    }

    @Override // a14
    public final void c() {
        this.k0.P1.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.g0) {
            n04 editText = this.k0.Q1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.i0 - editText.getScrollY()) + (this.h0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new em(this, editText, (byte) 8));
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
    public final void f() {
        super/*m00*/.dismiss();
    }

    @Override // a14
    public final void g() {
        super.g();
        i94 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.A0 = false;
            emojiView.z2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.k0.W.e);
        }
    }

    @Override // a14
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.k0.n1;
        if (eVar instanceof qx1) {
            qx1.M6(menu, ((qx1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s42 s42Var = this.k0;
        p32 p32Var = s42Var.Q1;
        if (!s42Var.D2) {
            if (motionEvent.getX() <= p32Var.getEditText().getLeft() || motionEvent.getX() >= p32Var.getEditText().getRight() || motionEvent.getY() <= p32Var.getEditText().getTop() || motionEvent.getY() >= p32Var.getEditText().getBottom()) {
                s42Var.A0(p32Var.getEditText(), false);
            } else {
                s42Var.A0(p32Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.k0.l1();
    }

    @Override // a14
    public final void r() {
        this.k0.i1();
    }

    @Override // a14
    public final void t(int i, int i2) {
        s42 s42Var = this.k0;
        m32 m32Var = s42Var.P1;
        boolean z = false;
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
        if (!s42Var.k1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            s42Var.Z0(z);
        }
        s42Var.d3 = m32Var.getTop() + s42Var.r3.a + s42Var.c3;
        m32Var.invalidate();
        s42Var.l1();
    }

    @Override // a14
    public final void x() {
        this.k0.t3 = true;
    }
}
