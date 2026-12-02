// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class g12 extends tv3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final /* synthetic */ j22 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g12(j22 j22Var, Context context, s12 s12Var, atb atbVar) {
        super(context, s12Var, null, 1, true, atbVar);
        this.h0 = j22Var;
    }

    @Override // tv3
    public final void c() {
        this.h0.M1.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            fv3 editText = this.h0.N1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new kk(this, editText, (byte) 8));
            ValueAnimator valueAnimator = this.g0;
            if (valueAnimator != null) {
                valueAnimator.cancel();
            }
            this.g0 = ofFloat;
            ofFloat.setDuration(200L);
            ofFloat.setInterpolator(q53.f);
            ofFloat.start();
            this.d0 = false;
        }
        super.dispatchDraw(canvas);
    }

    @Override // tv3
    public final void f() {
        super/*jy*/.dismiss();
    }

    @Override // tv3
    public final void g() {
        super.g();
        w34 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.h0.T.e);
        }
    }

    @Override // tv3
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.h0.k1;
        if (eVar instanceof ov1) {
            ov1.E6(menu, ((ov1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        j22 j22Var = this.h0;
        g12 g12Var = j22Var.N1;
        if (!j22Var.A2) {
            if (motionEvent.getX() <= g12Var.getEditText().getLeft() || motionEvent.getX() >= g12Var.getEditText().getRight() || motionEvent.getY() <= g12Var.getEditText().getTop() || motionEvent.getY() >= g12Var.getEditText().getBottom()) {
                j22Var.A0(g12Var.getEditText(), false);
            } else {
                j22Var.A0(g12Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h0.l1();
    }

    @Override // tv3
    public final void r() {
        this.h0.i1();
    }

    @Override // tv3
    public final void t(int i, int i2) {
        j22 j22Var = this.h0;
        d12 d12Var = j22Var.M1;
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
        if (!j22Var.h1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            j22Var.Z0(z);
        }
        j22Var.a3 = d12Var.getTop() + j22Var.o3.a + j22Var.Z2;
        d12Var.invalidate();
        j22Var.l1();
    }

    @Override // tv3
    public final void x() {
        this.h0.q3 = true;
    }
}
