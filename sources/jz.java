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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class jz extends FrameLayout implements c6c {
    public final mg9 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final /* synthetic */ mz w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public jz(mz mzVar, Context context) {
        super(context);
        this.w = mzVar;
        this.b = new Paint();
        this.e = -1;
        this.a = new mg9((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        mz mzVar = this.w;
        float translationY = mzVar.d.getTranslationY();
        float c1 = cm.c1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new f0(this, (byte) 10));
        this.c.playTogether(ObjectAnimator.ofFloat(mzVar.d, (Property<m32, Float>) View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / c1) * 250.0f));
        this.c.setInterpolator(i83.f);
        this.c.addListener(new g0(this, (byte) 15));
        v18.e().k(v18.l1, 512);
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
        mz mzVar = this.w;
        if (mzVar.Q) {
            return false;
        }
        d42 d42Var = (d42) mzVar;
        if (!d42Var.K1.v(motionEvent)) {
            if (d42Var.K1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (!mzVar.n(motionEvent.getX(), motionEvent.getY())) {
                    this.e = motionEvent.getPointerId(0);
                    this.d = true;
                    b();
                    return true;
                }
                if (d42Var.K1.z()) {
                    d42Var.dismiss();
                    return true;
                }
            } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                this.d = false;
                this.e = -1;
                if (!mzVar.Q && this.c == null && mzVar.y == null && mzVar.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        mz mzVar = this.w;
        if (mzVar.d == null || Build.VERSION.SDK_INT >= 26) {
            return;
        }
        lz lzVar = mzVar.W;
        if (lzVar.g != 0 || lzVar.e <= 0) {
            return;
        }
        Paint paint = this.b;
        paint.setColor(-16777216);
        canvas.drawRect(0.0f, getMeasuredHeight() - mzVar.W.e, getMeasuredWidth(), getMeasuredHeight(), paint);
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
                    mz mzVar = this.w;
                    if (mzVar.r(true)) {
                        post(new dz(mzVar, b));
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
            pj4.g(e, true);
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
        setTag(R.id.bulletin_delegate_tag, new iz(this, (byte) 0));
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
        mz mzVar = this.w;
        mzVar.s();
        VelocityTracker velocityTracker = mzVar.p0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            mzVar.p0 = null;
        }
        mzVar.q0 = -1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        mz mzVar = this.w;
        m32 m32Var = mzVar.d;
        if (m32Var != null) {
            float left = m32Var.getLeft() + mzVar.w;
            float right = mzVar.d.getRight() - mzVar.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                mzVar.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                mzVar.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
            }
        }
    }

    @Override // android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        o1 o1Var;
        boolean z2;
        boolean z3;
        int i5;
        int i6;
        int i7;
        int M;
        int measuredWidth;
        mz mzVar = this.w;
        Rect rect = mzVar.m0;
        boolean z4 = true;
        mzVar.T--;
        m32 m32Var = mzVar.d;
        boolean z5 = false;
        if (m32Var != null) {
            int measuredHeight = (i4 - i2) - m32Var.getMeasuredHeight();
            lz lzVar = mzVar.W;
            int i8 = lzVar.b;
            int i9 = i3 - i;
            int measuredWidth2 = ((((i9 - i8) - lzVar.d) - mzVar.d.getMeasuredWidth()) / 2) + i8;
            if (mzVar.g(rect) && rect.width() < i9) {
                measuredWidth2 = dff.b(rect.centerX() - (mzVar.d.getMeasuredWidth() / 2), 0, Math.max(0, i9 - mzVar.d.getMeasuredWidth()));
            }
            m32 m32Var2 = mzVar.d;
            m32Var2.layout(measuredWidth2, measuredHeight, m32Var2.getMeasuredWidth() + measuredWidth2, mzVar.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8 || childAt == mzVar.d) {
                z2 = z4;
                z3 = z5;
            } else {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((d42) mzVar).s1;
                fpd fpdVar = chatAttachAlertPhotoLayout.A0;
                ld ldVar = chatAttachAlertPhotoLayout.y0;
                a82 a82Var = chatAttachAlertPhotoLayout.N;
                TextView textView = chatAttachAlertPhotoLayout.E0;
                int i11 = i3 - i;
                int i12 = i4 - i2;
                boolean z6 = i11 < i12 ? z4 : z5;
                lz lzVar2 = chatAttachAlertPhotoLayout.d.W;
                int i13 = lzVar2.e;
                int i14 = !z6 ? i3 - lzVar2.d : i3;
                if (childAt == ldVar) {
                    if (z6) {
                        if (a82Var.getVisibility() == 0) {
                            ldVar.layout(0, ny6.y(222.0f, i4, i13), i11, ny6.y(96.0f, i4, i13));
                        } else {
                            ldVar.layout(0, ny6.y(126.0f, i4, i13), i11, i4 - i13);
                        }
                    } else if (a82Var.getVisibility() == 0) {
                        ldVar.layout(ny6.y(222.0f, i14, i13), 0, i14 - cm.M(96.0f), i12 - i13);
                    } else {
                        ldVar.layout(ny6.y(126.0f, i14, i13), 0, i14, i12 - i13);
                    }
                } else if (childAt == fpdVar) {
                    if (z6) {
                        if (a82Var.getVisibility() == 0) {
                            fpdVar.layout(0, ny6.y(310.0f, i4, i13), i11, ny6.y(260.0f, i4, i13));
                        } else {
                            fpdVar.layout(0, ny6.y(176.0f, i4, i13), i11, ny6.y(126.0f, i4, i13));
                        }
                    } else if (a82Var.getVisibility() == 0) {
                        fpdVar.layout(ny6.y(310.0f, i14, i13), 0, i14 - cm.M(260.0f), i12 - i13);
                    } else {
                        fpdVar.layout(ny6.y(176.0f, i14, i13), 0, i14 - cm.M(126.0f), i12 - i13);
                    }
                } else if (childAt == textView) {
                    if (z6) {
                        M = (i11 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - cm.M(167.0f);
                        textView.setRotation(0.0f);
                        if (a82Var.getVisibility() == 0) {
                            M2 -= cm.M(96.0f);
                        }
                        measuredWidth = M2 - i13;
                    } else {
                        M = i14 - cm.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i12 / 2);
                        textView.setRotation(-90.0f);
                        if (a82Var.getVisibility() == 0) {
                            M -= cm.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == a82Var) {
                    if (z6) {
                        int y = ny6.y(88.0f, i12, i13);
                        z3 = false;
                        childAt.layout(0, y, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + y);
                    } else {
                        z3 = false;
                        int M3 = (i + i11) - cm.M(88.0f);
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
                    int i18 = i15 & v18.w1;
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
        if (mzVar.T != 0 || (o1Var = mzVar.R) == null) {
            return;
        }
        cm.r(o1Var);
        o1Var.run();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        jz jzVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        mz mzVar = jzVar.w;
        Rect rect = mzVar.m0;
        int i4 = mzVar.j0;
        boolean z = (i4 == 0 || (i4 == size && mzVar.k0 == size2)) ? false : true;
        mzVar.j0 = size;
        mzVar.k0 = size2;
        if (z) {
            d42 d42Var = (d42) mzVar;
            d42Var.E3 = 0;
            d42Var.F3 = 0;
            r32 r32Var = d42Var.K1;
            if (r32Var != null) {
                r32Var.S();
            }
            r32 r32Var2 = d42Var.L1;
            if (r32Var2 != null && r32Var2 != d42Var.K1) {
                r32Var2.S();
            }
            d42Var.I();
        }
        jzVar.setMeasuredDimension(size, size2);
        lz lzVar = mzVar.W;
        int i5 = (size - lzVar.b) - lzVar.d;
        boolean z2 = i5 < size2;
        if (mzVar.d != null) {
            if (mzVar.m()) {
                i3 = (int) Math.min(cm.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(cm.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (mzVar.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            mzVar.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (mzVar.w << 1), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        }
        int childCount = jzVar.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = jzVar.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != mzVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((d42) mzVar).s1;
                q82 q82Var = chatAttachAlertPhotoLayout.P;
                a82 a82Var = chatAttachAlertPhotoLayout.N;
                zs zsVar = chatAttachAlertPhotoLayout.O;
                boolean z3 = size < size2;
                l82 l82Var = chatAttachAlertPhotoLayout.h0;
                if (childAt == l82Var) {
                    if (chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0) {
                        l82Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                    jzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                } else {
                    ld ldVar = chatAttachAlertPhotoLayout.y0;
                    if (childAt != ldVar) {
                        fpd fpdVar = chatAttachAlertPhotoLayout.A0;
                        if (childAt != fpdVar) {
                            if (childAt == a82Var) {
                                chatAttachAlertPhotoLayout.Y0 = true;
                                if (z3) {
                                    a82Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(80.0f), TLObject.FLAG_30));
                                    if (zsVar.o) {
                                        a82Var.setPadding(cm.M(8.0f), 0, cm.M(8.0f), 0);
                                        zsVar.i1(0);
                                        q82Var.f();
                                    }
                                } else {
                                    a82Var.measure(View.MeasureSpec.makeMeasureSpec(cm.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                    if (!zsVar.o) {
                                        a82Var.setPadding(0, cm.M(8.0f), 0, cm.M(8.0f));
                                        zsVar.i1(1);
                                        q82Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.Y0 = false;
                            }
                            jzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                        } else if (z3) {
                            fpdVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30));
                        } else {
                            fpdVar.measure(View.MeasureSpec.makeMeasureSpec(cm.M(50.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        }
                    } else if (z3) {
                        ldVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(cm.M(126.0f), TLObject.FLAG_30));
                    } else {
                        ldVar.measure(View.MeasureSpec.makeMeasureSpec(cm.M(126.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                }
            }
            i6++;
            jzVar = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        mz mzVar = this.w;
        return !mzVar.Q && ((d42) mzVar).O3 && f2 < 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        r32 r32Var;
        int currentItemTop;
        int max;
        mz mzVar = this.w;
        if (!mzVar.Q && i2 != 0) {
            d42 d42Var = (d42) mzVar;
            int i3 = 0;
            if (i2 < 0) {
                if (d42Var.O3) {
                    i3 = i2;
                } else if (d42Var.x0(view) && (currentItemTop = (r32Var = d42Var.K1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, d42Var.n0(r32Var) - currentItemTop))) {
                    d42Var.t0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (mzVar.Q || !mzVar.M) {
            return;
        }
        b();
        if (mzVar.d.getTranslationY() <= 0.0f || i2 <= 0) {
            return;
        }
        iArr[1] = i2;
        ((d42) mzVar).c0();
        if (!this.n) {
            this.n = true;
            this.r = mzVar.d.getTranslationY();
        }
        m32 m32Var = mzVar.d;
        m32Var.setTranslationY(Math.max(0.0f, m32Var.getTranslationY() - i2));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        mz mzVar = this.w;
        if (mzVar.Q) {
            return;
        }
        if (i4 < 0 && mzVar.d.getTranslationY() == 0.0f) {
            int i6 = -i4;
            d42 d42Var = (d42) mzVar;
            if (d42Var.O3 || d42Var.x0(view)) {
                if (!d42Var.O3) {
                    d42Var.t0();
                }
                i5 = i6;
            } else {
                i5 = 0;
            }
            i4 += Math.max(0, Math.min(i6, i5));
        }
        if (!mzVar.M || this.f) {
            return;
        }
        b();
        if (i4 != 0) {
            ((d42) mzVar).c0();
            if (!this.n) {
                this.n = true;
                this.r = mzVar.d.getTranslationY();
            }
            m32 m32Var = mzVar.d;
            m32Var.setTranslationY(Math.max(0.0f, m32Var.getTranslationY() - i4));
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a.b = i;
        mz mzVar = this.w;
        d42 d42Var = (d42) mzVar;
        d42Var.O3 = false;
        this.f = !mzVar.Q && d42Var.x0(view2);
        this.h = false;
        this.n = false;
        if (mzVar.Q || !mzVar.M) {
            return;
        }
        this.h = this.c != null;
        b();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        mz mzVar = this.w;
        if (mzVar.Q) {
            return false;
        }
        if (!mzVar.M) {
            d42 d42Var = (d42) mzVar;
            if (!d42Var.O3 && !d42Var.x0(view2)) {
                return false;
            }
        }
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.a.b = 0;
        boolean z = this.f;
        mz mzVar = this.w;
        float f = 0.0f;
        if (z) {
            this.f = false;
            if (!this.h || mzVar.Q || !mzVar.M || mzVar.d.getTranslationY() <= 0.0f) {
                return;
            }
            a();
            return;
        }
        if (mzVar.Q || !mzVar.M) {
            return;
        }
        if (!this.n) {
            if (mzVar.y == null && this.c == null && mzVar.d.getTranslationY() > 0.0f) {
                a();
                return;
            }
            return;
        }
        float translationY = mzVar.d.getTranslationY() - this.r;
        float c1 = cm.c1(false, 0.8f);
        VelocityTracker velocityTracker = mzVar.p0;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
            int i = mzVar.q0;
            VelocityTracker velocityTracker2 = mzVar.p0;
            f = i >= 0 ? velocityTracker2.getYVelocity(i) : velocityTracker2.getYVelocity();
        }
        boolean z2 = !mzVar.r0 && f >= ((float) cm.M(700.0f)) && translationY >= ((float) cm.M(24.0f));
        if (f <= (-cm.M(400.0f)) || (translationY < c1 && !z2)) {
            a();
            return;
        }
        boolean z3 = mzVar.N;
        mzVar.N = false;
        mzVar.dismiss();
        mzVar.N = z3;
        if (mzVar.Q) {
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

    @Override // c6c
    public final void updateColors() {
        d42 d42Var = (d42) this.w;
        try {
            d42Var.N();
            d42Var.o1();
            int u0 = j6c.u0(j6c.d5, d42Var.a);
            t7 t7Var = d42Var.z2;
            if (t7Var == null || u0 == d42Var.Y3) {
                return;
            }
            d42Var.Y3 = u0;
            t7Var.setIconColor(u0);
        } catch (Exception e) {
            pj4.g(e, true);
        }
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
    }
}
