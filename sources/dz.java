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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class dz extends FrameLayout implements bwb {
    public final k89 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final /* synthetic */ gz w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dz(gz gzVar, Context context) {
        super(context);
        this.w = gzVar;
        this.b = new Paint();
        this.e = -1;
        this.a = new k89((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        gz gzVar = this.w;
        float translationY = gzVar.d.getTranslationY();
        float c1 = am.c1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new g0(this, (byte) 10));
        this.c.playTogether(ObjectAnimator.ofFloat(gzVar.d, (Property<k22, Float>) View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / c1) * 250.0f));
        this.c.setInterpolator(r63.f);
        this.c.addListener(new h0(this, (byte) 15));
        ru7.e().k(ru7.l1, 512);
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
        gz gzVar = this.w;
        if (gzVar.N) {
            return false;
        }
        b32 b32Var = (b32) gzVar;
        if (!b32Var.H1.v(motionEvent)) {
            if (b32Var.H1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (!gzVar.n(motionEvent.getX(), motionEvent.getY())) {
                    this.e = motionEvent.getPointerId(0);
                    this.d = true;
                    b();
                    return true;
                }
                if (b32Var.H1.z()) {
                    b32Var.dismiss();
                    return true;
                }
            } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                this.d = false;
                this.e = -1;
                if (!gzVar.N && this.c == null && gzVar.y == null && gzVar.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        gz gzVar = this.w;
        if (gzVar.d == null || Build.VERSION.SDK_INT >= 26) {
            return;
        }
        fz fzVar = gzVar.T;
        if (fzVar.g != 0 || fzVar.e <= 0) {
            return;
        }
        Paint paint = this.b;
        paint.setColor(-16777216);
        canvas.drawRect(0.0f, getMeasuredHeight() - gzVar.T.e, getMeasuredWidth(), getMeasuredHeight(), paint);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchKeyEventPreIme(KeyEvent keyEvent) {
        if (super.dispatchKeyEventPreIme(keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 4) {
            if (keyEvent.getAction() == 0) {
                if (keyEvent.getRepeatCount() == 0) {
                    this.s = true;
                    return false;
                }
            } else if (keyEvent.getAction() == 1) {
                if (this.s && !keyEvent.isCanceled()) {
                    gz gzVar = this.w;
                    if (gzVar.s(true)) {
                        post(new xy(gzVar, (byte) 4));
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
            lf4.g(e, true);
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
        setTag(R.id.bulletin_delegate_tag, new cz(this, (byte) 0));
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
        gz gzVar = this.w;
        gzVar.t();
        VelocityTracker velocityTracker = gzVar.m0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            gzVar.m0 = null;
        }
        gzVar.n0 = -1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        gz gzVar = this.w;
        k22 k22Var = gzVar.d;
        if (k22Var != null) {
            float left = k22Var.getLeft() + gzVar.w;
            float right = gzVar.d.getRight() - gzVar.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                gzVar.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                gzVar.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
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
        gz gzVar = this.w;
        Rect rect = gzVar.j0;
        boolean z4 = true;
        gzVar.Q--;
        k22 k22Var = gzVar.d;
        boolean z5 = false;
        if (k22Var != null) {
            int measuredHeight = (i4 - i2) - k22Var.getMeasuredHeight();
            fz fzVar = gzVar.T;
            int i8 = fzVar.b;
            int i9 = i3 - i;
            int measuredWidth2 = ((((i9 - i8) - fzVar.d) - gzVar.d.getMeasuredWidth()) / 2) + i8;
            if (gzVar.g(rect) && rect.width() < i9) {
                measuredWidth2 = i2f.b(rect.centerX() - (gzVar.d.getMeasuredWidth() / 2), 0, Math.max(0, i9 - gzVar.d.getMeasuredWidth()));
            }
            k22 k22Var2 = gzVar.d;
            k22Var2.layout(measuredWidth2, measuredHeight, k22Var2.getMeasuredWidth() + measuredWidth2, gzVar.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8 || childAt == gzVar.d) {
                z2 = z4;
                z3 = z5;
            } else {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((b32) gzVar).p1;
                ocd ocdVar = chatAttachAlertPhotoLayout.x0;
                jd jdVar = chatAttachAlertPhotoLayout.v0;
                y62 y62Var = chatAttachAlertPhotoLayout.K;
                TextView textView = chatAttachAlertPhotoLayout.B0;
                int i11 = i3 - i;
                int i12 = i4 - i2;
                boolean z6 = i11 < i12 ? z4 : z5;
                fz fzVar2 = chatAttachAlertPhotoLayout.d.T;
                int i13 = fzVar2.e;
                int i14 = !z6 ? i3 - fzVar2.d : i3;
                if (childAt == jdVar) {
                    if (z6) {
                        if (y62Var.getVisibility() == 0) {
                            jdVar.layout(0, xz6.x(222.0f, i4, i13), i11, xz6.x(96.0f, i4, i13));
                        } else {
                            jdVar.layout(0, xz6.x(126.0f, i4, i13), i11, i4 - i13);
                        }
                    } else if (y62Var.getVisibility() == 0) {
                        jdVar.layout(xz6.x(222.0f, i14, i13), 0, i14 - am.M(96.0f), i12 - i13);
                    } else {
                        jdVar.layout(xz6.x(126.0f, i14, i13), 0, i14, i12 - i13);
                    }
                } else if (childAt == ocdVar) {
                    if (z6) {
                        if (y62Var.getVisibility() == 0) {
                            ocdVar.layout(0, xz6.x(310.0f, i4, i13), i11, xz6.x(260.0f, i4, i13));
                        } else {
                            ocdVar.layout(0, xz6.x(176.0f, i4, i13), i11, xz6.x(126.0f, i4, i13));
                        }
                    } else if (y62Var.getVisibility() == 0) {
                        ocdVar.layout(xz6.x(310.0f, i14, i13), 0, i14 - am.M(260.0f), i12 - i13);
                    } else {
                        ocdVar.layout(xz6.x(176.0f, i14, i13), 0, i14 - am.M(126.0f), i12 - i13);
                    }
                } else if (childAt == textView) {
                    if (z6) {
                        M = (i11 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - am.M(167.0f);
                        textView.setRotation(0.0f);
                        if (y62Var.getVisibility() == 0) {
                            M2 -= am.M(96.0f);
                        }
                        measuredWidth = M2 - i13;
                    } else {
                        M = i14 - am.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i12 / 2);
                        textView.setRotation(-90.0f);
                        if (y62Var.getVisibility() == 0) {
                            M -= am.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == y62Var) {
                    if (z6) {
                        int x = xz6.x(88.0f, i12, i13);
                        z3 = false;
                        childAt.layout(0, x, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + x);
                    } else {
                        z3 = false;
                        int M3 = (i + i11) - am.M(88.0f);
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
                    int i18 = i15 & ru7.w1;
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
        if (gzVar.Q != 0 || (p1Var = gzVar.O) == null) {
            return;
        }
        am.r(p1Var);
        p1Var.run();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        dz dzVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        gz gzVar = dzVar.w;
        Rect rect = gzVar.j0;
        int i4 = gzVar.g0;
        boolean z = (i4 == 0 || (i4 == size && gzVar.h0 == size2)) ? false : true;
        gzVar.g0 = size;
        gzVar.h0 = size2;
        if (z) {
            b32 b32Var = (b32) gzVar;
            b32Var.B3 = 0;
            b32Var.C3 = 0;
            p22 p22Var = b32Var.H1;
            if (p22Var != null) {
                p22Var.S();
            }
            p22 p22Var2 = b32Var.I1;
            if (p22Var2 != null && p22Var2 != b32Var.H1) {
                p22Var2.S();
            }
            b32Var.K();
        }
        dzVar.setMeasuredDimension(size, size2);
        fz fzVar = gzVar.T;
        int i5 = (size - fzVar.b) - fzVar.d;
        boolean z2 = i5 < size2;
        if (gzVar.d != null) {
            if (gzVar.m()) {
                i3 = (int) Math.min(am.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(am.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (gzVar.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            gzVar.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (gzVar.w << 1), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        }
        int childCount = dzVar.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = dzVar.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != gzVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((b32) gzVar).p1;
                n72 n72Var = chatAttachAlertPhotoLayout.M;
                y62 y62Var = chatAttachAlertPhotoLayout.K;
                xs xsVar = chatAttachAlertPhotoLayout.L;
                boolean z3 = size < size2;
                i72 i72Var = chatAttachAlertPhotoLayout.e0;
                if (childAt == i72Var) {
                    if (chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0) {
                        i72Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                    dzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                } else {
                    jd jdVar = chatAttachAlertPhotoLayout.v0;
                    if (childAt != jdVar) {
                        ocd ocdVar = chatAttachAlertPhotoLayout.x0;
                        if (childAt != ocdVar) {
                            if (childAt == y62Var) {
                                chatAttachAlertPhotoLayout.V0 = true;
                                if (z3) {
                                    y62Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(80.0f), TLObject.FLAG_30));
                                    if (xsVar.o) {
                                        y62Var.setPadding(am.M(8.0f), 0, am.M(8.0f), 0);
                                        xsVar.i1(0);
                                        n72Var.f();
                                    }
                                } else {
                                    y62Var.measure(View.MeasureSpec.makeMeasureSpec(am.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                    if (!xsVar.o) {
                                        y62Var.setPadding(0, am.M(8.0f), 0, am.M(8.0f));
                                        xsVar.i1(1);
                                        n72Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.V0 = false;
                            }
                            dzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                        } else if (z3) {
                            ocdVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(50.0f), TLObject.FLAG_30));
                        } else {
                            ocdVar.measure(View.MeasureSpec.makeMeasureSpec(am.M(50.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        }
                    } else if (z3) {
                        jdVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(am.M(126.0f), TLObject.FLAG_30));
                    } else {
                        jdVar.measure(View.MeasureSpec.makeMeasureSpec(am.M(126.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                }
            }
            i6++;
            dzVar = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        gz gzVar = this.w;
        return !gzVar.N && ((b32) gzVar).L3 && f2 < 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        p22 p22Var;
        int currentItemTop;
        int max;
        gz gzVar = this.w;
        if (!gzVar.N && i2 != 0) {
            b32 b32Var = (b32) gzVar;
            int i3 = 0;
            if (i2 < 0) {
                if (b32Var.L3) {
                    i3 = i2;
                } else if (b32Var.y0(view) && (currentItemTop = (p22Var = b32Var.H1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, b32Var.o0(p22Var) - currentItemTop))) {
                    b32Var.u0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (gzVar.N || !gzVar.J) {
            return;
        }
        b();
        if (gzVar.d.getTranslationY() <= 0.0f || i2 <= 0) {
            return;
        }
        iArr[1] = i2;
        ((b32) gzVar).d0();
        if (!this.n) {
            this.n = true;
            this.r = gzVar.d.getTranslationY();
        }
        k22 k22Var = gzVar.d;
        k22Var.setTranslationY(Math.max(0.0f, k22Var.getTranslationY() - i2));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        gz gzVar = this.w;
        if (gzVar.N) {
            return;
        }
        if (i4 < 0 && gzVar.d.getTranslationY() == 0.0f) {
            int i6 = -i4;
            b32 b32Var = (b32) gzVar;
            if (b32Var.L3 || b32Var.y0(view)) {
                if (!b32Var.L3) {
                    b32Var.u0();
                }
                i5 = i6;
            } else {
                i5 = 0;
            }
            i4 += Math.max(0, Math.min(i6, i5));
        }
        if (!gzVar.J || this.f) {
            return;
        }
        b();
        if (i4 != 0) {
            ((b32) gzVar).d0();
            if (!this.n) {
                this.n = true;
                this.r = gzVar.d.getTranslationY();
            }
            k22 k22Var = gzVar.d;
            k22Var.setTranslationY(Math.max(0.0f, k22Var.getTranslationY() - i4));
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a.b = i;
        gz gzVar = this.w;
        b32 b32Var = (b32) gzVar;
        b32Var.L3 = false;
        this.f = !gzVar.N && b32Var.y0(view2);
        this.h = false;
        this.n = false;
        if (gzVar.N || !gzVar.J) {
            return;
        }
        this.h = this.c != null;
        b();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        gz gzVar = this.w;
        if (gzVar.N) {
            return false;
        }
        if (!gzVar.J) {
            b32 b32Var = (b32) gzVar;
            if (!b32Var.L3 && !b32Var.y0(view2)) {
                return false;
            }
        }
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.a.b = 0;
        boolean z = this.f;
        gz gzVar = this.w;
        float f = 0.0f;
        if (z) {
            this.f = false;
            if (!this.h || gzVar.N || !gzVar.J || gzVar.d.getTranslationY() <= 0.0f) {
                return;
            }
            a();
            return;
        }
        if (gzVar.N || !gzVar.J) {
            return;
        }
        if (!this.n) {
            if (gzVar.y == null && this.c == null && gzVar.d.getTranslationY() > 0.0f) {
                a();
                return;
            }
            return;
        }
        float translationY = gzVar.d.getTranslationY() - this.r;
        float c1 = am.c1(false, 0.8f);
        VelocityTracker velocityTracker = gzVar.m0;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
            int i = gzVar.n0;
            VelocityTracker velocityTracker2 = gzVar.m0;
            f = i >= 0 ? velocityTracker2.getYVelocity(i) : velocityTracker2.getYVelocity();
        }
        boolean z2 = !gzVar.o0 && f >= ((float) am.M(700.0f)) && translationY >= ((float) am.M(24.0f));
        if (f <= (-am.M(400.0f)) || (translationY < c1 && !z2)) {
            a();
            return;
        }
        boolean z3 = gzVar.K;
        gzVar.K = false;
        gzVar.dismiss();
        gzVar.K = z3;
        if (gzVar.N) {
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

    @Override // bwb
    public final void updateColors() {
        b32 b32Var = (b32) this.w;
        try {
            b32Var.O();
            b32Var.o1();
            int w0 = jwb.w0(jwb.j5, b32Var.a);
            t7 t7Var = b32Var.w2;
            if (t7Var == null || w0 == b32Var.V3) {
                return;
            }
            b32Var.V3 = w0;
            t7Var.setIconColor(w0);
        } catch (Exception e) {
            lf4.g(e, true);
        }
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
