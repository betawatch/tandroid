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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class sjc extends FrameLayout {
    public ValueAnimator a;
    public float b;
    public boolean c;
    public Boolean d;
    public final /* synthetic */ ujc e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sjc(ujc ujcVar, Context context) {
        super(context);
        this.e = ujcVar;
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
        ujc ujcVar = this.e;
        Drawable drawable = ujcVar.m1;
        RectF rectF = ujcVar.s1;
        int M = ul.M(6.0f) + (ujcVar.t1 - ujcVar.r0);
        int M2 = (ujcVar.t1 - ujcVar.r0) - ul.M(13.0f);
        int M3 = ul.M(50.0f) + getMeasuredHeight();
        int i = ujcVar.r0;
        int i2 = ul.m;
        int i3 = M2 + i2;
        int i4 = M + i2;
        int i5 = (M3 + i) - i2;
        float translationY = getTranslationY() + i + i3;
        int i6 = ul.m;
        if (translationY < (i6 << 1)) {
            int min = (int) Math.min(i6, ((r8 - i3) - ujcVar.r0) - getTranslationY());
            i3 -= min;
            i5 += min;
            f = 1.0f - Math.min(1.0f, (min << 1) / ul.m);
        } else {
            f = 1.0f;
        }
        float translationY2 = getTranslationY() + ujcVar.r0 + i3;
        float f2 = ul.m;
        int min2 = translationY2 < f2 ? (int) Math.min(f2, ((r7 - i3) - ujcVar.r0) - getTranslationY()) : 0;
        drawable.setBounds(0, i3, getMeasuredWidth(), i5);
        drawable.draw(canvas);
        if (!ujcVar.I1) {
            if (f != 1.0f) {
                svb.s0.setColor(ujcVar.v1);
                rectF.set(ujcVar.s0, ujcVar.r0 + i3, getMeasuredWidth() - ujcVar.s0, ul.M(24.0f) + ujcVar.r0 + i3);
                canvas.drawRoundRect(rectF, ul.M(12.0f) * f, ul.M(12.0f) * f, svb.s0);
            }
            int M4 = ul.M(36.0f);
            rectF.set((getMeasuredWidth() - M4) / 2, i4, (getMeasuredWidth() + M4) / 2, ul.M(4.0f) + i4);
            svb.s0.setColor(svb.x0(null, ujcVar.y1, false));
            canvas.drawRoundRect(rectF, ul.M(2.0f), ul.M(2.0f), svb.s0);
        }
        if (min2 > 0) {
            svb.s0.setColor(ujcVar.v1);
        }
        boolean z = min2 > ul.m / 2;
        Boolean bool = this.d;
        if (bool == null || bool.booleanValue() != z) {
            boolean z2 = ul.B(svb.w0(svb.h5, ujcVar.H0)) > 0.721f;
            boolean z3 = ul.B(svb.v(svb.w0(svb.s8, ujcVar.H0), 855638016)) > 0.721f;
            this.d = Boolean.valueOf(z);
            if (!z) {
                z2 = z3;
            }
            ul.p3(ujcVar.getWindow(), z2);
        }
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            float y = motionEvent.getY();
            ujc ujcVar = this.e;
            if (y < ujcVar.t1) {
                ujcVar.dismiss();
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
        ujc ujcVar = this.e;
        j3a j3aVar = ujcVar.j1;
        int i3 = ujcVar.s0;
        setPadding(i3, ul.m, i3, 0);
        this.c = false;
        int paddingTop = size - getPaddingTop();
        if (ujcVar.d) {
            M = ul.M(8.0f);
            ujcVar.n0(false);
            int i4 = ujcVar.t1;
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
                ofFloat.addUpdateListener(new dxb(this, (byte) 13));
                this.a.setDuration(250L);
                this.a.setInterpolator(jb.w);
                this.a.addListener(new tcb(this, (byte) 19));
                this.a.start();
            } else if (this.a != null) {
                setTranslationY(this.b);
            }
        } else {
            M = (paddingTop - ((paddingTop / 5) * 3)) + ul.M(8.0f);
            ujcVar.p0 = true;
        }
        if (j3aVar.getPaddingTop() != M) {
            this.c = true;
            j3aVar.setPadding(0, M, 0, 0);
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
