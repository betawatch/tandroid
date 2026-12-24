// default package

import android.animation.AnimatorSet;
import android.animation.ObjectAnimator;
import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.Configuration;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Build;
import android.util.Property;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.HashSet;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class ez extends FrameLayout implements h0c {
    public final mb9 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final /* synthetic */ hz w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ez(hz hzVar, Context context) {
        super(context);
        this.w = hzVar;
        this.b = new Paint();
        this.e = -1;
        this.a = new mb9((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        hz hzVar = this.w;
        float translationY = hzVar.d.getTranslationY();
        float d1 = bm.d1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new g0(this, (byte) 10));
        this.c.playTogether(ObjectAnimator.ofFloat(hzVar.d, (Property<d22, Float>) View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / d1) * 250.0f));
        this.c.setInterpolator(a73.f);
        this.c.addListener(new h0(this, (byte) 15));
        xw7.e().k(xw7.l1, 512);
        this.c.start();
    }

    public final void b() {
        AnimatorSet animatorSet = this.c;
        if (animatorSet != null) {
            animatorSet.cancel();
            this.c = null;
        }
    }

    public final boolean c(MotionEvent motionEvent) {
        hz hzVar = this.w;
        if (hzVar.N) {
            return false;
        }
        u22 u22Var = (u22) hzVar;
        if (!u22Var.H1.v(motionEvent)) {
            if (u22Var.H1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (!hzVar.n(motionEvent.getX(), motionEvent.getY())) {
                    this.e = motionEvent.getPointerId(0);
                    this.d = true;
                    b();
                    return true;
                }
                if (u22Var.H1.A()) {
                    u22Var.dismiss();
                    return true;
                }
            } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                this.d = false;
                this.e = -1;
                if (!hzVar.N && this.c == null && hzVar.y == null && hzVar.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        hz hzVar = this.w;
        if (hzVar.d == null || Build.VERSION.SDK_INT >= 26) {
            return;
        }
        gz gzVar = hzVar.T;
        if (gzVar.g != 0 || gzVar.e <= 0) {
            return;
        }
        Paint paint = this.b;
        paint.setColor(-16777216);
        canvas.drawRect(0.0f, getMeasuredHeight() - hzVar.T.e, getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (super.dispatchKeyEventPreIme(keyEvent)) {
            return true;
        }
        byte b = 4;
        if (keyEvent.getKeyCode() == 4) {
            if (keyEvent.getAction() == 0) {
                if (keyEvent.getRepeatCount() == 0) {
                    this.s = true;
                    return false;
                }
            } else if (keyEvent.getAction() == 1) {
                if (this.s && !keyEvent.isCanceled()) {
                    hz hzVar = this.w;
                    if (hzVar.r(true)) {
                        post(new yy(hzVar, b));
                    }
                }
                this.s = false;
            }
        }
        return false;
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        try {
            return super.drawChild(canvas, view, j);
        } catch (Exception e) {
            zf4.g(e, true);
            return true;
        }
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.a.b();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new dz(this, (byte) 0));
    }

    @Override // android.view.View
    public final void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        requestApplyInsets();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setTag(R.id.bulletin_delegate_tag, null);
        hz hzVar = this.w;
        hzVar.s();
        VelocityTracker velocityTracker = hzVar.m0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            hzVar.m0 = null;
        }
        hzVar.n0 = -1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        hz hzVar = this.w;
        d22 d22Var = hzVar.d;
        if (d22Var != null) {
            float left = d22Var.getLeft() + hzVar.w;
            float right = hzVar.d.getRight() - hzVar.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                hzVar.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                hzVar.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        p1 p1Var;
        boolean z2;
        boolean z3;
        int i5;
        int i6;
        int i7;
        int M;
        int measuredWidth;
        hz hzVar = this.w;
        Rect rect = hzVar.j0;
        boolean z4 = true;
        hzVar.Q--;
        d22 d22Var = hzVar.d;
        boolean z5 = false;
        if (d22Var != null) {
            int measuredHeight = (i4 - i2) - d22Var.getMeasuredHeight();
            gz gzVar = hzVar.T;
            int i8 = gzVar.b;
            int i9 = i3 - i;
            int measuredWidth2 = ((((i9 - i8) - gzVar.d) - hzVar.d.getMeasuredWidth()) / 2) + i8;
            if (hzVar.g(rect) && rect.width() < i9) {
                measuredWidth2 = t7f.b(rect.centerX() - (hzVar.d.getMeasuredWidth() / 2), 0, Math.max(0, i9 - hzVar.d.getMeasuredWidth()));
            }
            d22 d22Var2 = hzVar.d;
            d22Var2.layout(measuredWidth2, measuredHeight, d22Var2.getMeasuredWidth() + measuredWidth2, hzVar.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8 || childAt == hzVar.d) {
                z2 = z4;
                z3 = z5;
            } else {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((u22) hzVar).p1;
                eid eidVar = chatAttachAlertPhotoLayout.x0;
                kd kdVar = chatAttachAlertPhotoLayout.v0;
                s62 s62Var = chatAttachAlertPhotoLayout.K;
                TextView textView = chatAttachAlertPhotoLayout.B0;
                int i11 = i3 - i;
                int i12 = i4 - i2;
                boolean z6 = i11 < i12 ? z4 : z5;
                gz gzVar2 = chatAttachAlertPhotoLayout.d.T;
                int i13 = gzVar2.e;
                int i14 = !z6 ? i3 - gzVar2.d : i3;
                if (childAt == kdVar) {
                    if (z6) {
                        if (s62Var.getVisibility() == 0) {
                            kdVar.layout(0, j47.x(222.0f, i4, i13), i11, j47.x(96.0f, i4, i13));
                        } else {
                            kdVar.layout(0, j47.x(126.0f, i4, i13), i11, i4 - i13);
                        }
                    } else if (s62Var.getVisibility() == 0) {
                        kdVar.layout(j47.x(222.0f, i14, i13), 0, i14 - bm.M(96.0f), i12 - i13);
                    } else {
                        kdVar.layout(j47.x(126.0f, i14, i13), 0, i14, i12 - i13);
                    }
                } else if (childAt == eidVar) {
                    if (z6) {
                        if (s62Var.getVisibility() == 0) {
                            eidVar.layout(0, j47.x(310.0f, i4, i13), i11, j47.x(260.0f, i4, i13));
                        } else {
                            eidVar.layout(0, j47.x(176.0f, i4, i13), i11, j47.x(126.0f, i4, i13));
                        }
                    } else if (s62Var.getVisibility() == 0) {
                        eidVar.layout(j47.x(310.0f, i14, i13), 0, i14 - bm.M(260.0f), i12 - i13);
                    } else {
                        eidVar.layout(j47.x(176.0f, i14, i13), 0, i14 - bm.M(126.0f), i12 - i13);
                    }
                } else if (childAt == textView) {
                    if (z6) {
                        M = (i11 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - bm.M(167.0f);
                        textView.setRotation(0.0f);
                        if (s62Var.getVisibility() == 0) {
                            M2 -= bm.M(96.0f);
                        }
                        measuredWidth = M2 - i13;
                    } else {
                        M = i14 - bm.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i12 / 2);
                        textView.setRotation(-90.0f);
                        if (s62Var.getVisibility() == 0) {
                            M -= bm.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == s62Var) {
                    if (z6) {
                        int x = j47.x(88.0f, i12, i13);
                        z3 = false;
                        childAt.layout(0, x, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + x);
                    } else {
                        z3 = false;
                        int M3 = (i + i11) - bm.M(88.0f);
                        childAt.layout(M3, 0, childAt.getMeasuredWidth() + M3, childAt.getMeasuredHeight());
                    }
                    z2 = true;
                } else {
                    z3 = false;
                    FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                    int measuredWidth3 = childAt.getMeasuredWidth();
                    int measuredHeight2 = childAt.getMeasuredHeight();
                    int i15 = layoutParams.gravity;
                    if (i15 == -1) {
                        i15 = 51;
                    }
                    int i16 = i15 & 7;
                    z2 = true;
                    int i17 = i16 != 1 ? i16 != 5 ? layoutParams.leftMargin : (i3 - measuredWidth3) - layoutParams.rightMargin : (((i11 - measuredWidth3) / 2) + layoutParams.leftMargin) - layoutParams.rightMargin;
                    int i18 = i15 & xw7.w1;
                    if (i18 == 16) {
                        i5 = ((i12 - measuredHeight2) / 2) + layoutParams.topMargin;
                        i6 = layoutParams.bottomMargin;
                    } else if (i18 != 80) {
                        i7 = layoutParams.topMargin;
                        childAt.layout(i17, i7, measuredWidth3 + i17, measuredHeight2 + i7);
                    } else {
                        i5 = i12 - measuredHeight2;
                        i6 = layoutParams.bottomMargin;
                    }
                    i7 = i5 - i6;
                    childAt.layout(i17, i7, measuredWidth3 + i17, measuredHeight2 + i7);
                }
                z3 = false;
                z2 = true;
            }
            i10++;
            z4 = z2;
            z5 = z3;
        }
        if (hzVar.Q != 0 || (p1Var = hzVar.O) == null) {
            return;
        }
        bm.r(p1Var);
        p1Var.run();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        ez ezVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        hz hzVar = ezVar.w;
        Rect rect = hzVar.j0;
        int i4 = hzVar.g0;
        boolean z = (i4 == 0 || (i4 == size && hzVar.h0 == size2)) ? false : true;
        hzVar.g0 = size;
        hzVar.h0 = size2;
        if (z) {
            u22 u22Var = (u22) hzVar;
            u22Var.B3 = 0;
            u22Var.C3 = 0;
            i22 i22Var = u22Var.H1;
            if (i22Var != null) {
                i22Var.S();
            }
            i22 i22Var2 = u22Var.I1;
            if (i22Var2 != null && i22Var2 != u22Var.H1) {
                i22Var2.S();
            }
            u22Var.J();
        }
        ezVar.setMeasuredDimension(size, size2);
        gz gzVar = hzVar.T;
        int i5 = (size - gzVar.b) - gzVar.d;
        boolean z2 = i5 < size2;
        if (hzVar.d != null) {
            if (hzVar.m()) {
                i3 = (int) Math.min(bm.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(bm.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (hzVar.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            hzVar.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (hzVar.w << 1), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        }
        int childCount = ezVar.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = ezVar.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != hzVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((u22) hzVar).p1;
                i72 i72Var = chatAttachAlertPhotoLayout.M;
                s62 s62Var = chatAttachAlertPhotoLayout.K;
                ys ysVar = chatAttachAlertPhotoLayout.L;
                boolean z3 = size < size2;
                d72 d72Var = chatAttachAlertPhotoLayout.e0;
                if (childAt == d72Var) {
                    if (chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0) {
                        d72Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                    ezVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                } else {
                    kd kdVar = chatAttachAlertPhotoLayout.v0;
                    if (childAt != kdVar) {
                        eid eidVar = chatAttachAlertPhotoLayout.x0;
                        if (childAt != eidVar) {
                            if (childAt == s62Var) {
                                chatAttachAlertPhotoLayout.V0 = true;
                                if (z3) {
                                    s62Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), TLObject.FLAG_30));
                                    if (ysVar.o) {
                                        s62Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                                        ysVar.i1(0);
                                        i72Var.f();
                                    }
                                } else {
                                    s62Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                    if (!ysVar.o) {
                                        s62Var.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
                                        ysVar.i1(1);
                                        i72Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.V0 = false;
                            }
                            ezVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                        } else if (z3) {
                            eidVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
                        } else {
                            eidVar.measure(View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        }
                    } else if (z3) {
                        kdVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(126.0f), TLObject.FLAG_30));
                    } else {
                        kdVar.measure(View.MeasureSpec.makeMeasureSpec(bm.M(126.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                }
            }
            i6++;
            ezVar = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        hz hzVar = this.w;
        return !hzVar.N && ((u22) hzVar).L3 && f2 < 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        i22 i22Var;
        int currentItemTop;
        int max;
        hz hzVar = this.w;
        if (!hzVar.N && i2 != 0) {
            u22 u22Var = (u22) hzVar;
            int i3 = 0;
            if (i2 < 0) {
                if (u22Var.L3) {
                    i3 = i2;
                } else if (u22Var.y0(view) && (currentItemTop = (i22Var = u22Var.H1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, u22Var.n0(i22Var) - currentItemTop))) {
                    u22Var.u0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (hzVar.N || !hzVar.J) {
            return;
        }
        b();
        if (hzVar.d.getTranslationY() <= 0.0f || i2 <= 0) {
            return;
        }
        iArr[1] = i2;
        ((u22) hzVar).c0();
        if (!this.n) {
            this.n = true;
            this.r = hzVar.d.getTranslationY();
        }
        d22 d22Var = hzVar.d;
        d22Var.setTranslationY(Math.max(0.0f, d22Var.getTranslationY() - i2));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        hz hzVar = this.w;
        if (hzVar.N) {
            return;
        }
        if (i4 < 0 && hzVar.d.getTranslationY() == 0.0f) {
            int i6 = -i4;
            u22 u22Var = (u22) hzVar;
            if (u22Var.L3 || u22Var.y0(view)) {
                if (!u22Var.L3) {
                    u22Var.u0();
                }
                i5 = i6;
            } else {
                i5 = 0;
            }
            i4 += Math.max(0, Math.min(i6, i5));
        }
        if (!hzVar.J || this.f) {
            return;
        }
        b();
        if (i4 != 0) {
            ((u22) hzVar).c0();
            if (!this.n) {
                this.n = true;
                this.r = hzVar.d.getTranslationY();
            }
            d22 d22Var = hzVar.d;
            d22Var.setTranslationY(Math.max(0.0f, d22Var.getTranslationY() - i4));
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a.b = i;
        hz hzVar = this.w;
        u22 u22Var = (u22) hzVar;
        u22Var.L3 = false;
        this.f = !hzVar.N && u22Var.y0(view2);
        this.h = false;
        this.n = false;
        if (hzVar.N || !hzVar.J) {
            return;
        }
        this.h = this.c != null;
        b();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        hz hzVar = this.w;
        if (hzVar.N) {
            return false;
        }
        if (!hzVar.J) {
            u22 u22Var = (u22) hzVar;
            if (!u22Var.L3 && !u22Var.y0(view2)) {
                return false;
            }
        }
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.a.b = 0;
        boolean z = this.f;
        hz hzVar = this.w;
        float f = 0.0f;
        if (z) {
            this.f = false;
            if (!this.h || hzVar.N || !hzVar.J || hzVar.d.getTranslationY() <= 0.0f) {
                return;
            }
            a();
            return;
        }
        if (hzVar.N || !hzVar.J) {
            return;
        }
        if (!this.n) {
            if (hzVar.y == null && this.c == null && hzVar.d.getTranslationY() > 0.0f) {
                a();
                return;
            }
            return;
        }
        float translationY = hzVar.d.getTranslationY() - this.r;
        float d1 = bm.d1(false, 0.8f);
        VelocityTracker velocityTracker = hzVar.m0;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
            int i = hzVar.n0;
            VelocityTracker velocityTracker2 = hzVar.m0;
            f = i >= 0 ? velocityTracker2.getYVelocity(i) : velocityTracker2.getYVelocity();
        }
        boolean z2 = !hzVar.o0 && f >= ((float) bm.M(700.0f)) && translationY >= ((float) bm.M(24.0f));
        if (f <= (-bm.M(400.0f)) || (translationY < d1 && !z2)) {
            a();
            return;
        }
        boolean z3 = hzVar.K;
        hzVar.K = false;
        hzVar.dismiss();
        hzVar.K = z3;
        if (hzVar.N) {
            return;
        }
        a();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return c(motionEvent);
    }

    @Override // android.view.View
    public final void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (z) {
            return;
        }
        this.s = false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void requestDisallowInterceptTouchEvent(boolean z) {
        if (this.d) {
            c(null);
        }
        super.requestDisallowInterceptTouchEvent(z);
    }

    @Override // h0c
    public final void updateColors() {
        u22 u22Var = (u22) this.w;
        try {
            u22Var.N();
            u22Var.o1();
            int u0 = p0c.u0(p0c.d5, u22Var.a);
            t7 t7Var = u22Var.w2;
            if (t7Var == null || u0 == u22Var.V3) {
                return;
            }
            u22Var.V3 = u0;
            t7Var.setIconColor(u0);
        } catch (Exception e) {
            zf4.g(e, true);
        }
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
    }
}
