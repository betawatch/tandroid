// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class ljc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ njc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ljc(njc njcVar, Context context) {
        super(context);
        this.e = njcVar;
        this.c = false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        canvas.save();
        canvas.clipRect(0, getPaddingTop(), getMeasuredWidth(), getMeasuredHeight());
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        njc njcVar = this.e;
        Drawable drawable = njcVar.m1;
        RectF rectF = njcVar.s1;
        int M = pl.M(6.0f) + (njcVar.t1 - njcVar.r0);
        int M2 = (njcVar.t1 - njcVar.r0) - pl.M(13.0f);
        int M3 = pl.M(50.0f) + getMeasuredHeight();
        int i = njcVar.r0;
        int i2 = pl.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        int i5 = (M3 + i) - i2;
        float translationY = getTranslationY() + i + i3;
        int i6 = pl.m;
        if (translationY < (i6 << 1)) {
            int min = (int) Math.min(i6, ((r8 - i3) - njcVar.r0) - getTranslationY());
            i3 -= min;
            i5 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / pl.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + njcVar.r0 + i3;
        float f2 = pl.m;
        int min2 = translationY2 < f2 ? (int) Math.min(f2, ((r7 - i3) - njcVar.r0) - getTranslationY()) : 0;
        drawable.setBounds(0, i3, getMeasuredWidth(), i5);
        drawable.draw(canvas);
        if (!njcVar.I1) {
            if (f != 1.0f) {
                lvb.s0.setColor(njcVar.v1);
                rectF.set(njcVar.s0, njcVar.r0 + i3, getMeasuredWidth() - njcVar.s0, pl.M(24.0f) + njcVar.r0 + i3);
                canvas.drawRoundRect(rectF, pl.M(12.0f) * f, pl.M(12.0f) * f, lvb.s0);
            }
            int M4 = pl.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i4, (getMeasuredWidth() + M4) / 2, pl.M(4.0f) + i4);
            lvb.s0.setColor(lvb.w0(null, njcVar.y1, false));
            canvas.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), lvb.s0);
        }
        if (min2 > 0) {
            lvb.s0.setColor(njcVar.v1);
        }
        boolean z = min2 > pl.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = pl.B(lvb.v0(lvb.h5, njcVar.H0)) > 0.721f;
            boolean z3 = pl.B(lvb.v(lvb.v0(lvb.s8, njcVar.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            pl.p3(njcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            njc njcVar = this.e;
            if (y < njcVar.t1) {
                njcVar.dismiss();
                return true;
            }
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        this.e.G0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        int size = View.MeasureSpec.getSize(i2);
        this.c = true;
        njc njcVar = this.e;
        y2a y2aVar = njcVar.j1;
        int i3 = njcVar.s0;
        setPadding(i3, pl.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (njcVar.d) {
            M = pl.M(8.0f);
            njcVar.n0(false);
            int i4 = njcVar.t1;
            if (i4 != 0) {
                float f = i4;
                this.b = f;
                setTranslationY(f);
                ValueAnimator valueAnimator = this.a;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    this.a.cancel();
                }
                ValueAnimator ofFloat = ValueAnimator.ofFloat(this.b, 0.0f);
                this.a = ofFloat;
                ofFloat.addUpdateListener(new wwb(this, (byte) 13));
                this.a.setDuration(250L);
                this.a.setInterpolator(hb.w);
                this.a.addListener(new kcb(this, (byte) 19));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + pl.M(8.0f);
            njcVar.p0 = true;
        }
        if (y2aVar.getPaddingTop() != M) {
            this.c = true;
            y2aVar.setPadding(0, M, 0, 0);
            this.c = false;
        }
        super.onMeasure(i, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30));
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.e.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.c) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public void setTranslationY(float f) {
        super.setTranslationY(f);
        invalidate();
    }
}
