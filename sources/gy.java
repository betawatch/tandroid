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

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class gy extends FrameLayout implements xsb {
    public final e59 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final /* synthetic */ jy w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gy(jy jyVar, Context context) {
        super(context);
        this.w = jyVar;
        this.b = new Paint();
        this.e = -1;
        this.a = new e59((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        jy jyVar = this.w;
        float translationY = jyVar.d.getTranslationY();
        float a1 = gl.a1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new g0(this, (byte) 9));
        this.c.playTogether(ObjectAnimator.ofFloat(jyVar.d, (Property<s12, Float>) View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / a1) * 250.0f));
        this.c.setInterpolator(q53.f);
        this.c.addListener(new h0(this, (byte) 15));
        or7.e().k(or7.j1, 512);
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
        jy jyVar = this.w;
        if (jyVar.N) {
            return false;
        }
        j22 j22Var = (j22) jyVar;
        if (!j22Var.H1.u(motionEvent)) {
            if (j22Var.H1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (!jyVar.n(motionEvent.getX(), motionEvent.getY())) {
                    this.e = motionEvent.getPointerId(0);
                    this.d = true;
                    b();
                    return true;
                }
                if (j22Var.H1.z()) {
                    j22Var.dismiss();
                    return true;
                }
            } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                this.d = false;
                this.e = -1;
                if (!jyVar.N && this.c == null && jyVar.y == null && jyVar.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        jy jyVar = this.w;
        if (jyVar.d == null || Build.VERSION.SDK_INT >= 26) {
            return;
        }
        iy iyVar = jyVar.T;
        if (iyVar.g != 0 || iyVar.e <= 0) {
            return;
        }
        Paint paint = this.b;
        paint.setColor(-16777216);
        canvas.drawRect(0.0f, getMeasuredHeight() - jyVar.T.e, getMeasuredWidth(), getMeasuredHeight(), paint);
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
                    jy jyVar = this.w;
                    if (jyVar.r(true)) {
                        post(new zx(jyVar, (byte) 4));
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
            zd4.g(e, true);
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
        setTag(R.id.bulletin_delegate_tag, new fy(this, (byte) 0));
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
        jy jyVar = this.w;
        jyVar.s();
        VelocityTracker velocityTracker = jyVar.m0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            jyVar.m0 = null;
        }
        jyVar.n0 = -1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        jy jyVar = this.w;
        s12 s12Var = jyVar.d;
        if (s12Var != null) {
            float left = s12Var.getLeft() + jyVar.w;
            float right = jyVar.d.getRight() - jyVar.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                jyVar.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                jyVar.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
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
        jy jyVar = this.w;
        Rect rect = jyVar.j0;
        boolean z4 = true;
        jyVar.Q--;
        s12 s12Var = jyVar.d;
        boolean z5 = false;
        if (s12Var != null) {
            int measuredHeight = (i4 - i2) - s12Var.getMeasuredHeight();
            iy iyVar = jyVar.T;
            int i8 = iyVar.b;
            int i9 = i3 - i;
            int measuredWidth2 = ((((i9 - i8) - iyVar.d) - jyVar.d.getMeasuredWidth()) / 2) + i8;
            if (jyVar.g(rect) && rect.width() < i9) {
                measuredWidth2 = bze.b(rect.centerX() - (jyVar.d.getMeasuredWidth() / 2), 0, Math.max(0, i9 - jyVar.d.getMeasuredWidth()));
            }
            s12 s12Var2 = jyVar.d;
            s12Var2.layout(measuredWidth2, measuredHeight, s12Var2.getMeasuredWidth() + measuredWidth2, jyVar.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8 || childAt == jyVar.d) {
                z2 = z4;
                z3 = z5;
            } else {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((j22) jyVar).p1;
                k9d k9dVar = chatAttachAlertPhotoLayout.x0;
                yc ycVar = chatAttachAlertPhotoLayout.v0;
                f62 f62Var = chatAttachAlertPhotoLayout.K;
                TextView textView = chatAttachAlertPhotoLayout.B0;
                int i11 = i3 - i;
                int i12 = i4 - i2;
                boolean z6 = i11 < i12 ? z4 : z5;
                iy iyVar2 = chatAttachAlertPhotoLayout.d.T;
                int i13 = iyVar2.e;
                int i14 = !z6 ? i3 - iyVar2.d : i3;
                if (childAt == ycVar) {
                    if (z6) {
                        if (f62Var.getVisibility() == 0) {
                            ycVar.layout(0, rw6.y(222.0f, i4, i13), i11, rw6.y(96.0f, i4, i13));
                        } else {
                            ycVar.layout(0, rw6.y(126.0f, i4, i13), i11, i4 - i13);
                        }
                    } else if (f62Var.getVisibility() == 0) {
                        ycVar.layout(rw6.y(222.0f, i14, i13), 0, i14 - gl.M(96.0f), i12 - i13);
                    } else {
                        ycVar.layout(rw6.y(126.0f, i14, i13), 0, i14, i12 - i13);
                    }
                } else if (childAt == k9dVar) {
                    if (z6) {
                        if (f62Var.getVisibility() == 0) {
                            k9dVar.layout(0, rw6.y(310.0f, i4, i13), i11, rw6.y(260.0f, i4, i13));
                        } else {
                            k9dVar.layout(0, rw6.y(176.0f, i4, i13), i11, rw6.y(126.0f, i4, i13));
                        }
                    } else if (f62Var.getVisibility() == 0) {
                        k9dVar.layout(rw6.y(310.0f, i14, i13), 0, i14 - gl.M(260.0f), i12 - i13);
                    } else {
                        k9dVar.layout(rw6.y(176.0f, i14, i13), 0, i14 - gl.M(126.0f), i12 - i13);
                    }
                } else if (childAt == textView) {
                    if (z6) {
                        M = (i11 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - gl.M(167.0f);
                        textView.setRotation(0.0f);
                        if (f62Var.getVisibility() == 0) {
                            M2 -= gl.M(96.0f);
                        }
                        measuredWidth = M2 - i13;
                    } else {
                        M = i14 - gl.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i12 / 2);
                        textView.setRotation(-90.0f);
                        if (f62Var.getVisibility() == 0) {
                            M -= gl.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == f62Var) {
                    if (z6) {
                        int y = rw6.y(88.0f, i12, i13);
                        z3 = false;
                        childAt.layout(0, y, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + y);
                    } else {
                        z3 = false;
                        int M3 = (i + i11) - gl.M(88.0f);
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
                    int i18 = i15 & or7.w1;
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
        if (jyVar.Q != 0 || (p1Var = jyVar.O) == null) {
            return;
        }
        gl.r(p1Var);
        p1Var.run();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        gy gyVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        jy jyVar = gyVar.w;
        Rect rect = jyVar.j0;
        int i4 = jyVar.g0;
        boolean z = (i4 == 0 || (i4 == size && jyVar.h0 == size2)) ? false : true;
        jyVar.g0 = size;
        jyVar.h0 = size2;
        if (z) {
            j22 j22Var = (j22) jyVar;
            j22Var.B3 = 0;
            j22Var.C3 = 0;
            x12 x12Var = j22Var.H1;
            if (x12Var != null) {
                x12Var.S();
            }
            x12 x12Var2 = j22Var.I1;
            if (x12Var2 != null && x12Var2 != j22Var.H1) {
                x12Var2.S();
            }
            j22Var.K();
        }
        gyVar.setMeasuredDimension(size, size2);
        iy iyVar = jyVar.T;
        int i5 = (size - iyVar.b) - iyVar.d;
        boolean z2 = i5 < size2;
        if (jyVar.d != null) {
            if (jyVar.m()) {
                i3 = (int) Math.min(gl.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(gl.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (jyVar.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            jyVar.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (jyVar.w << 1), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        }
        int childCount = gyVar.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = gyVar.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != jyVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((j22) jyVar).p1;
                u62 u62Var = chatAttachAlertPhotoLayout.M;
                f62 f62Var = chatAttachAlertPhotoLayout.K;
                yr yrVar = chatAttachAlertPhotoLayout.L;
                boolean z3 = size < size2;
                p62 p62Var = chatAttachAlertPhotoLayout.e0;
                if (childAt == p62Var) {
                    if (chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0) {
                        p62Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                    gyVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                } else {
                    yc ycVar = chatAttachAlertPhotoLayout.v0;
                    if (childAt != ycVar) {
                        k9d k9dVar = chatAttachAlertPhotoLayout.x0;
                        if (childAt != k9dVar) {
                            if (childAt == f62Var) {
                                chatAttachAlertPhotoLayout.V0 = true;
                                if (z3) {
                                    f62Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(80.0f), TLObject.FLAG_30));
                                    if (yrVar.o) {
                                        f62Var.setPadding(gl.M(8.0f), 0, gl.M(8.0f), 0);
                                        yrVar.i1(0);
                                        u62Var.f();
                                    }
                                } else {
                                    f62Var.measure(View.MeasureSpec.makeMeasureSpec(gl.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                    if (!yrVar.o) {
                                        f62Var.setPadding(0, gl.M(8.0f), 0, gl.M(8.0f));
                                        yrVar.i1(1);
                                        u62Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.V0 = false;
                            }
                            gyVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                        } else if (z3) {
                            k9dVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30));
                        } else {
                            k9dVar.measure(View.MeasureSpec.makeMeasureSpec(gl.M(50.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        }
                    } else if (z3) {
                        ycVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(gl.M(126.0f), TLObject.FLAG_30));
                    } else {
                        ycVar.measure(View.MeasureSpec.makeMeasureSpec(gl.M(126.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                }
            }
            i6++;
            gyVar = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        jy jyVar = this.w;
        return !jyVar.N && ((j22) jyVar).L3 && f2 < 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        x12 x12Var;
        int currentItemTop;
        int max;
        jy jyVar = this.w;
        if (!jyVar.N && i2 != 0) {
            j22 j22Var = (j22) jyVar;
            int i3 = 0;
            if (i2 < 0) {
                if (j22Var.L3) {
                    i3 = i2;
                } else if (j22Var.y0(view) && (currentItemTop = (x12Var = j22Var.H1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, j22Var.o0(x12Var) - currentItemTop))) {
                    j22Var.u0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (jyVar.N || !jyVar.J) {
            return;
        }
        b();
        if (jyVar.d.getTranslationY() <= 0.0f || i2 <= 0) {
            return;
        }
        iArr[1] = i2;
        ((j22) jyVar).d0();
        if (!this.n) {
            this.n = true;
            this.r = jyVar.d.getTranslationY();
        }
        s12 s12Var = jyVar.d;
        s12Var.setTranslationY(Math.max(0.0f, s12Var.getTranslationY() - i2));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        jy jyVar = this.w;
        if (jyVar.N) {
            return;
        }
        if (i4 < 0 && jyVar.d.getTranslationY() == 0.0f) {
            int i6 = -i4;
            j22 j22Var = (j22) jyVar;
            if (j22Var.L3 || j22Var.y0(view)) {
                if (!j22Var.L3) {
                    j22Var.u0();
                }
                i5 = i6;
            } else {
                i5 = 0;
            }
            i4 += Math.max(0, Math.min(i6, i5));
        }
        if (!jyVar.J || this.f) {
            return;
        }
        b();
        if (i4 != 0) {
            ((j22) jyVar).d0();
            if (!this.n) {
                this.n = true;
                this.r = jyVar.d.getTranslationY();
            }
            s12 s12Var = jyVar.d;
            s12Var.setTranslationY(Math.max(0.0f, s12Var.getTranslationY() - i4));
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a.b = i;
        jy jyVar = this.w;
        j22 j22Var = (j22) jyVar;
        j22Var.L3 = false;
        this.f = !jyVar.N && j22Var.y0(view2);
        this.h = false;
        this.n = false;
        if (jyVar.N || !jyVar.J) {
            return;
        }
        this.h = this.c != null;
        b();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        jy jyVar = this.w;
        if (jyVar.N) {
            return false;
        }
        if (!jyVar.J) {
            j22 j22Var = (j22) jyVar;
            if (!j22Var.L3 && !j22Var.y0(view2)) {
                return false;
            }
        }
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.a.b = 0;
        boolean z = this.f;
        jy jyVar = this.w;
        float f = 0.0f;
        if (z) {
            this.f = false;
            if (!this.h || jyVar.N || !jyVar.J || jyVar.d.getTranslationY() <= 0.0f) {
                return;
            }
            a();
            return;
        }
        if (jyVar.N || !jyVar.J) {
            return;
        }
        if (!this.n) {
            if (jyVar.y == null && this.c == null && jyVar.d.getTranslationY() > 0.0f) {
                a();
                return;
            }
            return;
        }
        float translationY = jyVar.d.getTranslationY() - this.r;
        float a1 = gl.a1(false, 0.8f);
        VelocityTracker velocityTracker = jyVar.m0;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
            int i = jyVar.n0;
            VelocityTracker velocityTracker2 = jyVar.m0;
            f = i >= 0 ? velocityTracker2.getYVelocity(i) : velocityTracker2.getYVelocity();
        }
        boolean z2 = !jyVar.o0 && f >= ((float) gl.M(700.0f)) && translationY >= ((float) gl.M(24.0f));
        if (f <= (-gl.M(400.0f)) || (translationY < a1 && !z2)) {
            a();
            return;
        }
        boolean z3 = jyVar.K;
        jyVar.K = false;
        jyVar.dismiss();
        jyVar.K = z3;
        if (jyVar.N) {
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

    @Override // xsb
    public final void updateColors() {
        j22 j22Var = (j22) this.w;
        try {
            j22Var.O();
            j22Var.o1();
            int v0 = etb.v0(etb.j5, j22Var.a);
            r7 r7Var = j22Var.w2;
            if (r7Var == null || v0 == j22Var.V3) {
                return;
            }
            j22Var.V3 = v0;
            r7Var.setIconColor(v0);
        } catch (Exception e) {
            zd4.g(e, true);
        }
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
    }
}
