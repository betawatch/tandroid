// default package

import android.app.Activity;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.ActionBar.a;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes2.dex */
public final class tb8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ bc8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public tb8(bc8 bc8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = bc8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        bc8 bc8Var = this.d;
        Paint paint = bc8Var.q1;
        int i = bc8Var.r1 - bc8Var.r0;
        int M = gl.M(30.0f) + getMeasuredHeight() + bc8Var.r0;
        float M2 = gl.M(12.0f);
        int i2 = bc8Var.r0;
        float min = ((float) (i + i2)) < M2 ? 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2) : 1.0f;
        int i3 = gl.m;
        int i4 = i + i3;
        bc8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        bc8Var.q0.draw(canvas);
        if (min != 1.0f) {
            paint.setColor(etb.v0(etb.h5, bc8Var.H0));
            float f = bc8Var.s0;
            float f2 = bc8Var.r0 + i4;
            float measuredWidth = getMeasuredWidth() - bc8Var.s0;
            float M3 = gl.M(24.0f) + bc8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(f, f2, measuredWidth, M3);
            float f3 = M2 * min;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        int v0 = etb.v0(etb.h5, bc8Var.H0);
        paint.setColor(Color.argb((int) (bc8Var.k1.getAlpha() * 255.0f), (int) (Color.red(v0) * 0.8f), (int) (Color.green(v0) * 0.8f), (int) (Color.blue(v0) * 0.8f)));
        canvas.drawRect(bc8Var.s0, 0.0f, getMeasuredWidth() - bc8Var.s0, gl.m, paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            bc8 bc8Var = this.d;
            if (bc8Var.r1 != 0 && motionEvent.getY() < bc8Var.r1 && bc8Var.k1.getAlpha() == 0.0f) {
                bc8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        bc8 bc8Var = this.d;
        bc8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        bc8Var.p1 = false;
        bc8Var.z0(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        bc8 bc8Var = this.d;
        ub8 ub8Var = bc8Var.i1;
        int i3 = bc8Var.s0;
        setPadding(i3, gl.m, i3, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) bc8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = gl.M(80.0f);
        li4 li4Var = bc8Var.h1;
        int i4 = ((bc8) li4Var.b).u1;
        for (int i5 = 0; i5 < i4; i5++) {
            ViewGroup H = li4Var.H(this.c, i5);
            H.measure(i, 0);
            M += H.getMeasuredHeight();
        }
        int i6 = M < paddingTop ? paddingTop - M : paddingTop / 5;
        if (ub8Var.getPaddingTop() != i6) {
            ub8Var.getPaddingTop();
            ub8Var.setPadding(0, i6, 0, 0);
        }
        this.b = false;
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.d.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.b) {
            return;
        }
        super.requestLayout();
    }
}
