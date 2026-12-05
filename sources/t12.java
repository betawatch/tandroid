// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.text.TextUtils;
import android.view.ActionMode;
import android.view.Menu;
import android.view.MotionEvent;
import org.telegram.ui.ActionBar.e;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class t12 extends pw3 {
    public boolean d0;
    public int e0;
    public int f0;
    public ValueAnimator g0;
    public final /* synthetic */ w22 h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t12(w22 w22Var, Context context, f22 f22Var, hvb hvbVar) {
        super(context, f22Var, null, 1, true, hvbVar);
        this.h0 = w22Var;
    }

    @Override // pw3
    public final void c() {
        this.h0.M1.invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        if (this.d0) {
            bw3 editText = this.h0.N1.getEditText();
            editText.setOffsetY(editText.getOffsetY() - ((this.f0 - editText.getScrollY()) + (this.e0 - editText.getMeasuredHeight())));
            ValueAnimator ofFloat = ValueAnimator.ofFloat(editText.getOffsetY(), 0.0f);
            ofFloat.addUpdateListener(new tk(this, editText, (byte) 8));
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
    public final void f() {
        super/*xy*/.dismiss();
    }

    @Override // pw3
    public final void g() {
        super.g();
        s44 emojiView = getEmojiView();
        if (emojiView != null) {
            emojiView.x0 = false;
            emojiView.x2 = false;
            emojiView.setShouldDrawBackground(false);
            emojiView.setBottomInset(this.h0.T.e);
        }
    }

    @Override // pw3
    public final void j(ActionMode actionMode, Menu menu) {
        e eVar = this.h0.k1;
        if (eVar instanceof bw1) {
            bw1.E6(menu, ((bw1) eVar).h, true, true, true, true);
        }
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        w22 w22Var = this.h0;
        t12 t12Var = w22Var.N1;
        if (!w22Var.A2) {
            if (motionEvent.getX() <= t12Var.getEditText().getLeft() || motionEvent.getX() >= t12Var.getEditText().getRight() || motionEvent.getY() <= t12Var.getEditText().getTop() || motionEvent.getY() >= t12Var.getEditText().getBottom()) {
                w22Var.A0(t12Var.getEditText(), false);
            } else {
                w22Var.A0(t12Var.getEditText(), true);
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.h0.l1();
    }

    @Override // pw3
    public final void r() {
        this.h0.i1();
    }

    @Override // pw3
    public final void t(int i, int i2) {
        w22 w22Var = this.h0;
        q12 q12Var = w22Var.M1;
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
        if (!w22Var.h1) {
            if (i2 > 2 && !TextUtils.isEmpty(getEditText().getText().toString().trim())) {
                z = true;
            }
            w22Var.Z0(z);
        }
        w22Var.a3 = q12Var.getTop() + w22Var.o3.a + w22Var.Z2;
        q12Var.invalidate();
        w22Var.l1();
    }

    @Override // pw3
    public final void x() {
        this.h0.q3 = true;
    }
}
