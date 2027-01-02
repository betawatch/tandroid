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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class pz extends FrameLayout implements xue {
    public final a29 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final /* synthetic */ sz w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pz(sz szVar, Context context) {
        super(context);
        this.w = szVar;
        this.b = new Paint();
        this.e = -1;
        this.a = new a29((byte) 4);
        setWillNotDraw(false);
    }

    public final void a() {
        sz szVar = this.w;
        float translationY = szVar.d.getTranslationY();
        float d1 = pm.d1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new f0(this, (byte) 11));
        this.c.playTogether(ObjectAnimator.ofFloat(szVar.d, (Property<p02, Float>) View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / d1) * 250.0f));
        this.c.setInterpolator(q33.f);
        this.c.addListener(new g0(this, (byte) 16));
        jq7.e().k(jq7.l1, 512);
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
        sz szVar = this.w;
        if (szVar.Q) {
            return false;
        }
        f12 f12Var = (f12) szVar;
        if (!f12Var.K1.v(motionEvent)) {
            if (f12Var.K1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (!szVar.n(motionEvent.getX(), motionEvent.getY())) {
                    this.e = motionEvent.getPointerId(0);
                    this.d = true;
                    b();
                    return true;
                }
                if (f12Var.K1.z()) {
                    f12Var.dismiss();
                    return true;
                }
            } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                this.d = false;
                this.e = -1;
                if (!szVar.Q && this.c == null && szVar.y == null && szVar.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        sz szVar = this.w;
        if (szVar.d == null || Build.VERSION.SDK_INT >= 26) {
            return;
        }
        rz rzVar = szVar.W;
        if (rzVar.g != 0 || rzVar.e <= 0) {
            return;
        }
        Paint paint = this.b;
        paint.setColor(-16777216);
        canvas.drawRect(0.0f, getMeasuredHeight() - szVar.W.e, getMeasuredWidth(), getMeasuredHeight(), paint);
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
                    sz szVar = this.w;
                    if (szVar.r(true)) {
                        post(new iz(szVar, b));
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
            xc4.g(e, true);
            return true;
        }
    }

    @Override // android.view.ViewGroup
    public int getNestedScrollAxes() {
        return this.a.d();
    }

    @Override // android.view.View
    public final boolean hasOverlappingRendering() {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        setTag(R.id.bulletin_delegate_tag, new oz(this, (byte) 0));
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
        sz szVar = this.w;
        szVar.s();
        VelocityTracker velocityTracker = szVar.p0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            szVar.p0 = null;
        }
        szVar.q0 = -1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        sz szVar = this.w;
        p02 p02Var = szVar.d;
        if (p02Var != null) {
            float left = p02Var.getLeft() + szVar.w;
            float right = szVar.d.getRight() - szVar.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                szVar.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                szVar.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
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
        sz szVar = this.w;
        Rect rect = szVar.m0;
        boolean z4 = true;
        szVar.T--;
        p02 p02Var = szVar.d;
        boolean z5 = false;
        if (p02Var != null) {
            int measuredHeight = (i4 - i2) - p02Var.getMeasuredHeight();
            rz rzVar = szVar.W;
            int i8 = rzVar.b;
            int i9 = i3 - i;
            int measuredWidth2 = ((((i9 - i8) - rzVar.d) - szVar.d.getMeasuredWidth()) / 2) + i8;
            if (szVar.g(rect) && rect.width() < i9) {
                measuredWidth2 = s3i.b(rect.centerX() - (szVar.d.getMeasuredWidth() / 2), 0, Math.max(0, i9 - szVar.d.getMeasuredWidth()));
            }
            p02 p02Var2 = szVar.d;
            p02Var2.layout(measuredWidth2, measuredHeight, p02Var2.getMeasuredWidth() + measuredWidth2, szVar.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8 || childAt == szVar.d) {
                z2 = z4;
                z3 = z5;
            } else {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((f12) szVar).s1;
                qcg qcgVar = chatAttachAlertPhotoLayout.A0;
                ke keVar = chatAttachAlertPhotoLayout.y0;
                a52 a52Var = chatAttachAlertPhotoLayout.N;
                TextView textView = chatAttachAlertPhotoLayout.E0;
                int i11 = i3 - i;
                int i12 = i4 - i2;
                boolean z6 = i11 < i12 ? z4 : z5;
                rz rzVar2 = chatAttachAlertPhotoLayout.d.W;
                int i13 = rzVar2.e;
                int i14 = !z6 ? i3 - rzVar2.d : i3;
                if (childAt == keVar) {
                    if (z6) {
                        if (a52Var.getVisibility() == 0) {
                            keVar.layout(0, tm6.B(222.0f, i4, i13), i11, tm6.B(96.0f, i4, i13));
                        } else {
                            keVar.layout(0, tm6.B(126.0f, i4, i13), i11, i4 - i13);
                        }
                    } else if (a52Var.getVisibility() == 0) {
                        keVar.layout(tm6.B(222.0f, i14, i13), 0, i14 - pm.M(96.0f), i12 - i13);
                    } else {
                        keVar.layout(tm6.B(126.0f, i14, i13), 0, i14, i12 - i13);
                    }
                } else if (childAt == qcgVar) {
                    if (z6) {
                        if (a52Var.getVisibility() == 0) {
                            qcgVar.layout(0, tm6.B(310.0f, i4, i13), i11, tm6.B(260.0f, i4, i13));
                        } else {
                            qcgVar.layout(0, tm6.B(176.0f, i4, i13), i11, tm6.B(126.0f, i4, i13));
                        }
                    } else if (a52Var.getVisibility() == 0) {
                        qcgVar.layout(tm6.B(310.0f, i14, i13), 0, i14 - pm.M(260.0f), i12 - i13);
                    } else {
                        qcgVar.layout(tm6.B(176.0f, i14, i13), 0, i14 - pm.M(126.0f), i12 - i13);
                    }
                } else if (childAt == textView) {
                    if (z6) {
                        M = (i11 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - pm.M(167.0f);
                        textView.setRotation(0.0f);
                        if (a52Var.getVisibility() == 0) {
                            M2 -= pm.M(96.0f);
                        }
                        measuredWidth = M2 - i13;
                    } else {
                        M = i14 - pm.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i12 / 2);
                        textView.setRotation(-90.0f);
                        if (a52Var.getVisibility() == 0) {
                            M -= pm.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == a52Var) {
                    if (z6) {
                        int B = tm6.B(88.0f, i12, i13);
                        z3 = false;
                        childAt.layout(0, B, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + B);
                    } else {
                        z3 = false;
                        int M3 = (i + i11) - pm.M(88.0f);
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
                    int i18 = i15 & jq7.w1;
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
        if (szVar.T != 0 || (o1Var = szVar.R) == null) {
            return;
        }
        pm.r(o1Var);
        o1Var.run();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        pz pzVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        sz szVar = pzVar.w;
        Rect rect = szVar.m0;
        int i4 = szVar.j0;
        boolean z = (i4 == 0 || (i4 == size && szVar.k0 == size2)) ? false : true;
        szVar.j0 = size;
        szVar.k0 = size2;
        if (z) {
            f12 f12Var = (f12) szVar;
            f12Var.E3 = 0;
            f12Var.F3 = 0;
            t02 t02Var = f12Var.K1;
            if (t02Var != null) {
                t02Var.S();
            }
            t02 t02Var2 = f12Var.L1;
            if (t02Var2 != null && t02Var2 != f12Var.K1) {
                t02Var2.S();
            }
            f12Var.I();
        }
        pzVar.setMeasuredDimension(size, size2);
        rz rzVar = szVar.W;
        int i5 = (size - rzVar.b) - rzVar.d;
        boolean z2 = i5 < size2;
        if (szVar.d != null) {
            if (szVar.m()) {
                i3 = (int) Math.min(pm.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(pm.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (szVar.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            szVar.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (szVar.w << 1), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        }
        int childCount = pzVar.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = pzVar.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != szVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((f12) szVar).s1;
                p52 p52Var = chatAttachAlertPhotoLayout.P;
                a52 a52Var = chatAttachAlertPhotoLayout.N;
                nt ntVar = chatAttachAlertPhotoLayout.O;
                boolean z3 = size < size2;
                k52 k52Var = chatAttachAlertPhotoLayout.h0;
                if (childAt == k52Var) {
                    if (chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0) {
                        k52Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                    pzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                } else {
                    ke keVar = chatAttachAlertPhotoLayout.y0;
                    if (childAt != keVar) {
                        qcg qcgVar = chatAttachAlertPhotoLayout.A0;
                        if (childAt != qcgVar) {
                            if (childAt == a52Var) {
                                chatAttachAlertPhotoLayout.Y0 = true;
                                if (z3) {
                                    a52Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(80.0f), TLObject.FLAG_30));
                                    if (ntVar.o) {
                                        a52Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                                        ntVar.i1(0);
                                        p52Var.f();
                                    }
                                } else {
                                    a52Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                    if (!ntVar.o) {
                                        a52Var.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
                                        ntVar.i1(1);
                                        p52Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.Y0 = false;
                            }
                            pzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                        } else if (z3) {
                            qcgVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
                        } else {
                            qcgVar.measure(View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        }
                    } else if (z3) {
                        keVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(126.0f), TLObject.FLAG_30));
                    } else {
                        keVar.measure(View.MeasureSpec.makeMeasureSpec(pm.M(126.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                }
            }
            i6++;
            pzVar = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        sz szVar = this.w;
        return !szVar.Q && ((f12) szVar).O3 && f2 < 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        t02 t02Var;
        int currentItemTop;
        int max;
        sz szVar = this.w;
        if (!szVar.Q && i2 != 0) {
            f12 f12Var = (f12) szVar;
            int i3 = 0;
            if (i2 < 0) {
                if (f12Var.O3) {
                    i3 = i2;
                } else if (f12Var.y0(view) && (currentItemTop = (t02Var = f12Var.K1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, f12Var.o0(t02Var) - currentItemTop))) {
                    f12Var.u0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (szVar.Q || !szVar.M) {
            return;
        }
        b();
        if (szVar.d.getTranslationY() <= 0.0f || i2 <= 0) {
            return;
        }
        iArr[1] = i2;
        ((f12) szVar).c0();
        if (!this.n) {
            this.n = true;
            this.r = szVar.d.getTranslationY();
        }
        p02 p02Var = szVar.d;
        p02Var.setTranslationY(Math.max(0.0f, p02Var.getTranslationY() - i2));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        sz szVar = this.w;
        if (szVar.Q) {
            return;
        }
        if (i4 < 0 && szVar.d.getTranslationY() == 0.0f) {
            int i6 = -i4;
            f12 f12Var = (f12) szVar;
            if (f12Var.O3 || f12Var.y0(view)) {
                if (!f12Var.O3) {
                    f12Var.u0();
                }
                i5 = i6;
            } else {
                i5 = 0;
            }
            i4 += Math.max(0, Math.min(i6, i5));
        }
        if (!szVar.M || this.f) {
            return;
        }
        b();
        if (i4 != 0) {
            ((f12) szVar).c0();
            if (!this.n) {
                this.n = true;
                this.r = szVar.d.getTranslationY();
            }
            p02 p02Var = szVar.d;
            p02Var.setTranslationY(Math.max(0.0f, p02Var.getTranslationY() - i4));
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a.b = i;
        sz szVar = this.w;
        f12 f12Var = (f12) szVar;
        f12Var.O3 = false;
        this.f = !szVar.Q && f12Var.y0(view2);
        this.h = false;
        this.n = false;
        if (szVar.Q || !szVar.M) {
            return;
        }
        this.h = this.c != null;
        b();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        sz szVar = this.w;
        if (szVar.Q) {
            return false;
        }
        if (!szVar.M) {
            f12 f12Var = (f12) szVar;
            if (!f12Var.O3 && !f12Var.y0(view2)) {
                return false;
            }
        }
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.a.b = 0;
        boolean z = this.f;
        sz szVar = this.w;
        float f = 0.0f;
        if (z) {
            this.f = false;
            if (!this.h || szVar.Q || !szVar.M || szVar.d.getTranslationY() <= 0.0f) {
                return;
            }
            a();
            return;
        }
        if (szVar.Q || !szVar.M) {
            return;
        }
        if (!this.n) {
            if (szVar.y == null && this.c == null && szVar.d.getTranslationY() > 0.0f) {
                a();
                return;
            }
            return;
        }
        float translationY = szVar.d.getTranslationY() - this.r;
        float d1 = pm.d1(false, 0.8f);
        VelocityTracker velocityTracker = szVar.p0;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
            int i = szVar.q0;
            VelocityTracker velocityTracker2 = szVar.p0;
            f = i >= 0 ? velocityTracker2.getYVelocity(i) : velocityTracker2.getYVelocity();
        }
        boolean z2 = !szVar.r0 && f >= ((float) pm.M(700.0f)) && translationY >= ((float) pm.M(24.0f));
        if (f <= (-pm.M(400.0f)) || (translationY < d1 && !z2)) {
            a();
            return;
        }
        boolean z3 = szVar.N;
        szVar.N = false;
        szVar.dismiss();
        szVar.N = z3;
        if (szVar.Q) {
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

    @Override // xue
    public final void updateColors() {
        f12 f12Var = (f12) this.w;
        try {
            f12Var.N();
            f12Var.o1();
            int u0 = eve.u0(eve.d5, f12Var.a);
            t7 t7Var = f12Var.z2;
            if (t7Var == null || u0 == f12Var.Y3) {
                return;
            }
            f12Var.Y3 = u0;
            t7Var.setIconColor(u0);
        } catch (Exception e) {
            xc4.g(e, true);
        }
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
    }
}
