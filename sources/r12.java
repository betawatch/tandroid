// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class r12 extends nx3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final /* synthetic */ u22 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r12(u22 u22Var, Context context, d22 d22Var, k0c k0cVar) {
        super(context, d22Var, null, 1, true, k0cVar);
        this.h0 = u22Var;
    }

    @Override // nx3
    public final void c() {
        this.h0.M1.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            zw3 editText = this.h0.N1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new fl(this, editText, (byte) 8));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(a73.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override // nx3
    public final void f() {
        super/*hz*/.dismiss();
    }

    @Override // nx3
    public final void g() {
        super.g();
        n54 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.w2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.h0.T.e);
        }
    }

    @Override // nx3
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.h0.k1;
        if (eVar instanceof zv1) {
            zv1.D6(menu, ((zv1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        u22 u22Var = this.h0;
        r12 r12Var = u22Var.N1;
        if (!u22Var.A2) {
            if (motionEvent.getX() <= r12Var.getEditText().getLeft() || motionEvent.getX() >= r12Var.getEditText().getRight() || motionEvent.getY() <= r12Var.getEditText().getTop() || motionEvent.getY() >= r12Var.getEditText().getBottom()) {
                u22Var.A0(r12Var.getEditText(), false);
            } else {
                u22Var.A0(r12Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h0.l1();
    }

    @Override // nx3
    public final void r() {
        this.h0.i1();
    }

    @Override // nx3
    public final void t(int i, int i2) {
        u22 u22Var = this.h0;
        o12 o12Var = u22Var.M1;
        boolean z = false;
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
        if (!u22Var.h1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            u22Var.Z0(z);
        }
        u22Var.a3 = o12Var.getTop() + u22Var.o3.a + u22Var.Z2;
        o12Var.invalidate();
        u22Var.l1();
    }

    @Override // nx3
    public final void x() {
        this.h0.q3 = true;
    }
}
