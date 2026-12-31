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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class qz extends FrameLayout implements tue {
    public final n59 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final /* synthetic */ tz w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qz(tz tzVar, Context context) {
        super(context);
        this.w = tzVar;
        this.b = new Paint();
        this.e = -1;
        this.a = new n59((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        tz tzVar = this.w;
        float translationY = tzVar.d.getTranslationY();
        float d1 = pm.d1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new f0(this, (byte) 11));
        this.c.playTogether(ObjectAnimator.ofFloat(tzVar.d, (Property<c12, Float>) View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / d1) * 250.0f));
        this.c.setInterpolator(t43.f);
        this.c.addListener(new g0(this, (byte) 16));
        ws7.e().k(ws7.l1, 512);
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
        tz tzVar = this.w;
        if (tzVar.Q) {
            return false;
        }
        s12 s12Var = (s12) tzVar;
        if (!s12Var.K1.v(motionEvent)) {
            if (s12Var.K1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (!tzVar.n(motionEvent.getX(), motionEvent.getY())) {
                    this.e = motionEvent.getPointerId(0);
                    this.d = true;
                    b();
                    return true;
                }
                if (s12Var.K1.z()) {
                    s12Var.dismiss();
                    return true;
                }
            } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                this.d = false;
                this.e = -1;
                if (!tzVar.Q && this.c == null && tzVar.y == null && tzVar.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        tz tzVar = this.w;
        if (tzVar.d == null || Build.VERSION.SDK_INT >= 26) {
            return;
        }
        sz szVar = tzVar.W;
        if (szVar.g != 0 || szVar.e <= 0) {
            return;
        }
        Paint paint = this.b;
        paint.setColor(-16777216);
        canvas.drawRect(0.0f, getMeasuredHeight() - tzVar.W.e, getMeasuredWidth(), getMeasuredHeight(), paint);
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
                    tz tzVar = this.w;
                    if (tzVar.r(true)) {
                        post(new jz(tzVar, b));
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
            qe4.g(e, true);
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
        setTag(R.id.bulletin_delegate_tag, new pz(this, (byte) 0));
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
        tz tzVar = this.w;
        tzVar.s();
        VelocityTracker velocityTracker = tzVar.p0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            tzVar.p0 = null;
        }
        tzVar.q0 = -1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        tz tzVar = this.w;
        c12 c12Var = tzVar.d;
        if (c12Var != null) {
            float left = c12Var.getLeft() + tzVar.w;
            float right = tzVar.d.getRight() - tzVar.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                tzVar.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                tzVar.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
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
        tz tzVar = this.w;
        Rect rect = tzVar.m0;
        boolean z4 = true;
        tzVar.T--;
        c12 c12Var = tzVar.d;
        boolean z5 = false;
        if (c12Var != null) {
            int measuredHeight = (i4 - i2) - c12Var.getMeasuredHeight();
            sz szVar = tzVar.W;
            int i8 = szVar.b;
            int i9 = i3 - i;
            int measuredWidth2 = ((((i9 - i8) - szVar.d) - tzVar.d.getMeasuredWidth()) / 2) + i8;
            if (tzVar.g(rect) && rect.width() < i9) {
                measuredWidth2 = o3i.b(rect.centerX() - (tzVar.d.getMeasuredWidth() / 2), 0, Math.max(0, i9 - tzVar.d.getMeasuredWidth()));
            }
            c12 c12Var2 = tzVar.d;
            c12Var2.layout(measuredWidth2, measuredHeight, c12Var2.getMeasuredWidth() + measuredWidth2, tzVar.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8 || childAt == tzVar.d) {
                z2 = z4;
                z3 = z5;
            } else {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((s12) tzVar).s1;
                ucg ucgVar = chatAttachAlertPhotoLayout.A0;
                ke keVar = chatAttachAlertPhotoLayout.y0;
                n52 n52Var = chatAttachAlertPhotoLayout.N;
                TextView textView = chatAttachAlertPhotoLayout.E0;
                int i11 = i3 - i;
                int i12 = i4 - i2;
                boolean z6 = i11 < i12 ? z4 : z5;
                sz szVar2 = chatAttachAlertPhotoLayout.d.W;
                int i13 = szVar2.e;
                int i14 = !z6 ? i3 - szVar2.d : i3;
                if (childAt == keVar) {
                    if (z6) {
                        if (n52Var.getVisibility() == 0) {
                            keVar.layout(0, zo6.A(222.0f, i4, i13), i11, zo6.A(96.0f, i4, i13));
                        } else {
                            keVar.layout(0, zo6.A(126.0f, i4, i13), i11, i4 - i13);
                        }
                    } else if (n52Var.getVisibility() == 0) {
                        keVar.layout(zo6.A(222.0f, i14, i13), 0, i14 - pm.M(96.0f), i12 - i13);
                    } else {
                        keVar.layout(zo6.A(126.0f, i14, i13), 0, i14, i12 - i13);
                    }
                } else if (childAt == ucgVar) {
                    if (z6) {
                        if (n52Var.getVisibility() == 0) {
                            ucgVar.layout(0, zo6.A(310.0f, i4, i13), i11, zo6.A(260.0f, i4, i13));
                        } else {
                            ucgVar.layout(0, zo6.A(176.0f, i4, i13), i11, zo6.A(126.0f, i4, i13));
                        }
                    } else if (n52Var.getVisibility() == 0) {
                        ucgVar.layout(zo6.A(310.0f, i14, i13), 0, i14 - pm.M(260.0f), i12 - i13);
                    } else {
                        ucgVar.layout(zo6.A(176.0f, i14, i13), 0, i14 - pm.M(126.0f), i12 - i13);
                    }
                } else if (childAt == textView) {
                    if (z6) {
                        M = (i11 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - pm.M(167.0f);
                        textView.setRotation(0.0f);
                        if (n52Var.getVisibility() == 0) {
                            M2 -= pm.M(96.0f);
                        }
                        measuredWidth = M2 - i13;
                    } else {
                        M = i14 - pm.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i12 / 2);
                        textView.setRotation(-90.0f);
                        if (n52Var.getVisibility() == 0) {
                            M -= pm.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == n52Var) {
                    if (z6) {
                        int A = zo6.A(88.0f, i12, i13);
                        z3 = false;
                        childAt.layout(0, A, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + A);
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
                    int i18 = i15 & ws7.w1;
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
        if (tzVar.T != 0 || (o1Var = tzVar.R) == null) {
            return;
        }
        pm.r(o1Var);
        o1Var.run();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        qz qzVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        tz tzVar = qzVar.w;
        Rect rect = tzVar.m0;
        int i4 = tzVar.j0;
        boolean z = (i4 == 0 || (i4 == size && tzVar.k0 == size2)) ? false : true;
        tzVar.j0 = size;
        tzVar.k0 = size2;
        if (z) {
            s12 s12Var = (s12) tzVar;
            s12Var.E3 = 0;
            s12Var.F3 = 0;
            g12 g12Var = s12Var.K1;
            if (g12Var != null) {
                g12Var.S();
            }
            g12 g12Var2 = s12Var.L1;
            if (g12Var2 != null && g12Var2 != s12Var.K1) {
                g12Var2.S();
            }
            s12Var.I();
        }
        qzVar.setMeasuredDimension(size, size2);
        sz szVar = tzVar.W;
        int i5 = (size - szVar.b) - szVar.d;
        boolean z2 = i5 < size2;
        if (tzVar.d != null) {
            if (tzVar.m()) {
                i3 = (int) Math.min(pm.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(pm.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (tzVar.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            tzVar.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (tzVar.w << 1), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        }
        int childCount = qzVar.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = qzVar.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != tzVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((s12) tzVar).s1;
                c62 c62Var = chatAttachAlertPhotoLayout.P;
                n52 n52Var = chatAttachAlertPhotoLayout.N;
                nt ntVar = chatAttachAlertPhotoLayout.O;
                boolean z3 = size < size2;
                x52 x52Var = chatAttachAlertPhotoLayout.h0;
                if (childAt == x52Var) {
                    if (chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0) {
                        x52Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                    qzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                } else {
                    ke keVar = chatAttachAlertPhotoLayout.y0;
                    if (childAt != keVar) {
                        ucg ucgVar = chatAttachAlertPhotoLayout.A0;
                        if (childAt != ucgVar) {
                            if (childAt == n52Var) {
                                chatAttachAlertPhotoLayout.Y0 = true;
                                if (z3) {
                                    n52Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(80.0f), TLObject.FLAG_30));
                                    if (ntVar.o) {
                                        n52Var.setPadding(pm.M(8.0f), 0, pm.M(8.0f), 0);
                                        ntVar.i1(0);
                                        c62Var.f();
                                    }
                                } else {
                                    n52Var.measure(View.MeasureSpec.makeMeasureSpec(pm.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                    if (!ntVar.o) {
                                        n52Var.setPadding(0, pm.M(8.0f), 0, pm.M(8.0f));
                                        ntVar.i1(1);
                                        c62Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.Y0 = false;
                            }
                            qzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                        } else if (z3) {
                            ucgVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30));
                        } else {
                            ucgVar.measure(View.MeasureSpec.makeMeasureSpec(pm.M(50.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        }
                    } else if (z3) {
                        keVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pm.M(126.0f), TLObject.FLAG_30));
                    } else {
                        keVar.measure(View.MeasureSpec.makeMeasureSpec(pm.M(126.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                }
            }
            i6++;
            qzVar = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        tz tzVar = this.w;
        return !tzVar.Q && ((s12) tzVar).O3 && f2 < 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        g12 g12Var;
        int currentItemTop;
        int max;
        tz tzVar = this.w;
        if (!tzVar.Q && i2 != 0) {
            s12 s12Var = (s12) tzVar;
            int i3 = 0;
            if (i2 < 0) {
                if (s12Var.O3) {
                    i3 = i2;
                } else if (s12Var.x0(view) && (currentItemTop = (g12Var = s12Var.K1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, s12Var.n0(g12Var) - currentItemTop))) {
                    s12Var.t0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (tzVar.Q || !tzVar.M) {
            return;
        }
        b();
        if (tzVar.d.getTranslationY() <= 0.0f || i2 <= 0) {
            return;
        }
        iArr[1] = i2;
        ((s12) tzVar).c0();
        if (!this.n) {
            this.n = true;
            this.r = tzVar.d.getTranslationY();
        }
        c12 c12Var = tzVar.d;
        c12Var.setTranslationY(Math.max(0.0f, c12Var.getTranslationY() - i2));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        tz tzVar = this.w;
        if (tzVar.Q) {
            return;
        }
        if (i4 < 0 && tzVar.d.getTranslationY() == 0.0f) {
            int i6 = -i4;
            s12 s12Var = (s12) tzVar;
            if (s12Var.O3 || s12Var.x0(view)) {
                if (!s12Var.O3) {
                    s12Var.t0();
                }
                i5 = i6;
            } else {
                i5 = 0;
            }
            i4 += Math.max(0, Math.min(i6, i5));
        }
        if (!tzVar.M || this.f) {
            return;
        }
        b();
        if (i4 != 0) {
            ((s12) tzVar).c0();
            if (!this.n) {
                this.n = true;
                this.r = tzVar.d.getTranslationY();
            }
            c12 c12Var = tzVar.d;
            c12Var.setTranslationY(Math.max(0.0f, c12Var.getTranslationY() - i4));
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a.b = i;
        tz tzVar = this.w;
        s12 s12Var = (s12) tzVar;
        s12Var.O3 = false;
        this.f = !tzVar.Q && s12Var.x0(view2);
        this.h = false;
        this.n = false;
        if (tzVar.Q || !tzVar.M) {
            return;
        }
        this.h = this.c != null;
        b();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        tz tzVar = this.w;
        if (tzVar.Q) {
            return false;
        }
        if (!tzVar.M) {
            s12 s12Var = (s12) tzVar;
            if (!s12Var.O3 && !s12Var.x0(view2)) {
                return false;
            }
        }
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.a.b = 0;
        boolean z = this.f;
        tz tzVar = this.w;
        float f = 0.0f;
        if (z) {
            this.f = false;
            if (!this.h || tzVar.Q || !tzVar.M || tzVar.d.getTranslationY() <= 0.0f) {
                return;
            }
            a();
            return;
        }
        if (tzVar.Q || !tzVar.M) {
            return;
        }
        if (!this.n) {
            if (tzVar.y == null && this.c == null && tzVar.d.getTranslationY() > 0.0f) {
                a();
                return;
            }
            return;
        }
        float translationY = tzVar.d.getTranslationY() - this.r;
        float d1 = pm.d1(false, 0.8f);
        VelocityTracker velocityTracker = tzVar.p0;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
            int i = tzVar.q0;
            VelocityTracker velocityTracker2 = tzVar.p0;
            f = i >= 0 ? velocityTracker2.getYVelocity(i) : velocityTracker2.getYVelocity();
        }
        boolean z2 = !tzVar.r0 && f >= ((float) pm.M(700.0f)) && translationY >= ((float) pm.M(24.0f));
        if (f <= (-pm.M(400.0f)) || (translationY < d1 && !z2)) {
            a();
            return;
        }
        boolean z3 = tzVar.N;
        tzVar.N = false;
        tzVar.dismiss();
        tzVar.N = z3;
        if (tzVar.Q) {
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

    @Override // tue
    public final void updateColors() {
        s12 s12Var = (s12) this.w;
        try {
            s12Var.M();
            s12Var.o1();
            int u0 = ave.u0(ave.d5, s12Var.a);
            t7 t7Var = s12Var.z2;
            if (t7Var == null || u0 == s12Var.Y3) {
                return;
            }
            s12Var.Y3 = u0;
            t7Var.setIconColor(u0);
        } catch (Exception e) {
            qe4.g(e, true);
        }
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
    }
}
