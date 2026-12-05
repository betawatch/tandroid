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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rd8 extends FrameLayout {
    public final RectF a;
    public boolean b;
    public final /* synthetic */ Activity c;
    public final /* synthetic */ zd8 d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rd8(zd8 zd8Var, Activity activity, Activity activity2) {
        super(activity);
        this.d = zd8Var;
        this.c = activity2;
        this.a = new RectF();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        zd8 zd8Var = this.d;
        Paint paint = zd8Var.q1;
        int i = zd8Var.r1 - zd8Var.r0;
        int M = pl.M(30.0f) + getMeasuredHeight() + zd8Var.r0;
        float M2 = pl.M(12.0f);
        int i2 = zd8Var.r0;
        float min = ((float) (i + i2)) < M2 ? 1.0f - Math.min(1.0f, ((M2 - i) - i2) / M2) : 1.0f;
        int i3 = pl.m;
        int i4 = i + i3;
        zd8Var.q0.setBounds(0, i4, getMeasuredWidth(), M - i3);
        zd8Var.q0.draw(canvas);
        if (min != 1.0f) {
            paint.setColor(lvb.v0(lvb.h5, zd8Var.H0));
            float f = zd8Var.s0;
            float f2 = zd8Var.r0 + i4;
            float measuredWidth = getMeasuredWidth() - zd8Var.s0;
            float M3 = pl.M(24.0f) + zd8Var.r0 + i4;
            RectF rectF = this.a;
            rectF.set(f, f2, measuredWidth, M3);
            float f3 = M2 * min;
            canvas.drawRoundRect(rectF, f3, f3, paint);
        }
        int v0 = lvb.v0(lvb.h5, zd8Var.H0);
        paint.setColor(Color.argb((int) (zd8Var.k1.getAlpha() * 255.0f), (int) (Color.red(v0) * 0.8f), (int) (Color.green(v0) * 0.8f), (int) (Color.blue(v0) * 0.8f)));
        canvas.drawRect(zd8Var.s0, 0.0f, getMeasuredWidth() - zd8Var.s0, pl.m, paint);
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            zd8 zd8Var = this.d;
            if (zd8Var.r1 != 0 && motionEvent.getY() < zd8Var.r1 && zd8Var.k1.getAlpha() == 0.0f) {
                zd8Var.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        zd8 zd8Var = this.d;
        zd8Var.p1 = true;
        super.onLayout(z, i, i2, i3, i4);
        zd8Var.p1 = false;
        zd8Var.z0(false);
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i2);
        this.b = true;
        zd8 zd8Var = this.d;
        sd8 sd8Var = zd8Var.i1;
        int i3 = zd8Var.s0;
        setPadding(i3, pl.m, i3, 0);
        this.b = false;
        int paddingTop = size - getPaddingTop();
        View.MeasureSpec.getSize(i);
        ((FrameLayout.LayoutParams) zd8Var.l1.getLayoutParams()).topMargin = a.getCurrentActionBarHeight();
        this.b = true;
        int M = pl.M(80.0f);
        ap3 ap3Var = zd8Var.h1;
        int i4 = ((zd8) ap3Var.a).u1;
        for (int i5 = 0; i5 < i4; i5++) {
            ViewGroup y = ap3Var.y(this.c, i5);
            y.measure(i, 0);
            M += y.getMeasuredHeight();
        }
        int i6 = M < paddingTop ? paddingTop - M : paddingTop / 5;
        if (sd8Var.getPaddingTop() != i6) {
            sd8Var.getPaddingTop();
            sd8Var.setPadding(0, i6, 0, 0);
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
