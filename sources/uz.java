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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class uz extends FrameLayout implements rle {
    public final ua9 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final /* synthetic */ xz w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uz(xz xzVar, Context context) {
        super(context);
        this.w = xzVar;
        this.b = new Paint();
        this.e = -1;
        this.a = new ua9((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        xz xzVar = this.w;
        float translationY = xzVar.d.getTranslationY();
        float d1 = nm.d1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new f0(this, (byte) 11));
        this.c.playTogether(ObjectAnimator.ofFloat(xzVar.d, (Property<g22, Float>) View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / d1) * 250.0f));
        this.c.setInterpolator(i63.f);
        this.c.addListener(new g0(this, (byte) 16));
        ex7.e().k(ex7.l1, 512);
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
        xz xzVar = this.w;
        if (xzVar.Q) {
            return false;
        }
        w22 w22Var = (w22) xzVar;
        if (!w22Var.K1.v(motionEvent)) {
            if (w22Var.K1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (!xzVar.n(motionEvent.getX(), motionEvent.getY())) {
                    this.e = motionEvent.getPointerId(0);
                    this.d = true;
                    b();
                    return true;
                }
                if (w22Var.K1.z()) {
                    w22Var.dismiss();
                    return true;
                }
            } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                this.d = false;
                this.e = -1;
                if (!xzVar.Q && this.c == null && xzVar.y == null && xzVar.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        xz xzVar = this.w;
        if (xzVar.d == null || Build.VERSION.SDK_INT >= 26) {
            return;
        }
        wz wzVar = xzVar.W;
        if (wzVar.g != 0 || wzVar.e <= 0) {
            return;
        }
        Paint paint = this.b;
        paint.setColor(-16777216);
        canvas.drawRect(0.0f, getMeasuredHeight() - xzVar.W.e, getMeasuredWidth(), getMeasuredHeight(), paint);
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
                    xz xzVar = this.w;
                    if (xzVar.r(true)) {
                        post(new nz(xzVar, b));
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
            ug4.g(e, true);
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
        setTag(R.id.bulletin_delegate_tag, new tz(this, (byte) 0));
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
        xz xzVar = this.w;
        xzVar.s();
        VelocityTracker velocityTracker = xzVar.p0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            xzVar.p0 = null;
        }
        xzVar.q0 = -1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        xz xzVar = this.w;
        g22 g22Var = xzVar.d;
        if (g22Var != null) {
            float left = g22Var.getLeft() + xzVar.w;
            float right = xzVar.d.getRight() - xzVar.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                xzVar.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                xzVar.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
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
        xz xzVar = this.w;
        Rect rect = xzVar.m0;
        boolean z4 = true;
        xzVar.T--;
        g22 g22Var = xzVar.d;
        boolean z5 = false;
        if (g22Var != null) {
            int measuredHeight = (i4 - i2) - g22Var.getMeasuredHeight();
            wz wzVar = xzVar.W;
            int i8 = wzVar.b;
            int i9 = i3 - i;
            int measuredWidth2 = ((((i9 - i8) - wzVar.d) - xzVar.d.getMeasuredWidth()) / 2) + i8;
            if (xzVar.g(rect) && rect.width() < i9) {
                measuredWidth2 = mvh.b(rect.centerX() - (xzVar.d.getMeasuredWidth() / 2), 0, Math.max(0, i9 - xzVar.d.getMeasuredWidth()));
            }
            g22 g22Var2 = xzVar.d;
            g22Var2.layout(measuredWidth2, measuredHeight, g22Var2.getMeasuredWidth() + measuredWidth2, xzVar.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8 || childAt == xzVar.d) {
                z2 = z4;
                z3 = z5;
            } else {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((w22) xzVar).s1;
                e5g e5gVar = chatAttachAlertPhotoLayout.A0;
                ie ieVar = chatAttachAlertPhotoLayout.y0;
                r62 r62Var = chatAttachAlertPhotoLayout.N;
                TextView textView = chatAttachAlertPhotoLayout.E0;
                int i11 = i3 - i;
                int i12 = i4 - i2;
                boolean z6 = i11 < i12 ? z4 : z5;
                wz wzVar2 = chatAttachAlertPhotoLayout.d.W;
                int i13 = wzVar2.e;
                int i14 = !z6 ? i3 - wzVar2.d : i3;
                if (childAt == ieVar) {
                    if (z6) {
                        if (r62Var.getVisibility() == 0) {
                            ieVar.layout(0, zt6.A(222.0f, i4, i13), i11, zt6.A(96.0f, i4, i13));
                        } else {
                            ieVar.layout(0, zt6.A(126.0f, i4, i13), i11, i4 - i13);
                        }
                    } else if (r62Var.getVisibility() == 0) {
                        ieVar.layout(zt6.A(222.0f, i14, i13), 0, i14 - nm.M(96.0f), i12 - i13);
                    } else {
                        ieVar.layout(zt6.A(126.0f, i14, i13), 0, i14, i12 - i13);
                    }
                } else if (childAt == e5gVar) {
                    if (z6) {
                        if (r62Var.getVisibility() == 0) {
                            e5gVar.layout(0, zt6.A(310.0f, i4, i13), i11, zt6.A(260.0f, i4, i13));
                        } else {
                            e5gVar.layout(0, zt6.A(176.0f, i4, i13), i11, zt6.A(126.0f, i4, i13));
                        }
                    } else if (r62Var.getVisibility() == 0) {
                        e5gVar.layout(zt6.A(310.0f, i14, i13), 0, i14 - nm.M(260.0f), i12 - i13);
                    } else {
                        e5gVar.layout(zt6.A(176.0f, i14, i13), 0, i14 - nm.M(126.0f), i12 - i13);
                    }
                } else if (childAt == textView) {
                    if (z6) {
                        M = (i11 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - nm.M(167.0f);
                        textView.setRotation(0.0f);
                        if (r62Var.getVisibility() == 0) {
                            M2 -= nm.M(96.0f);
                        }
                        measuredWidth = M2 - i13;
                    } else {
                        M = i14 - nm.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i12 / 2);
                        textView.setRotation(-90.0f);
                        if (r62Var.getVisibility() == 0) {
                            M -= nm.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == r62Var) {
                    if (z6) {
                        int A = zt6.A(88.0f, i12, i13);
                        z3 = false;
                        childAt.layout(0, A, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + A);
                    } else {
                        z3 = false;
                        int M3 = (i + i11) - nm.M(88.0f);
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
                    int i18 = i15 & ex7.w1;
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
        if (xzVar.T != 0 || (o1Var = xzVar.R) == null) {
            return;
        }
        nm.r(o1Var);
        o1Var.run();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        uz uzVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        xz xzVar = uzVar.w;
        Rect rect = xzVar.m0;
        int i4 = xzVar.j0;
        boolean z = (i4 == 0 || (i4 == size && xzVar.k0 == size2)) ? false : true;
        xzVar.j0 = size;
        xzVar.k0 = size2;
        if (z) {
            w22 w22Var = (w22) xzVar;
            w22Var.E3 = 0;
            w22Var.F3 = 0;
            k22 k22Var = w22Var.K1;
            if (k22Var != null) {
                k22Var.S();
            }
            k22 k22Var2 = w22Var.L1;
            if (k22Var2 != null && k22Var2 != w22Var.K1) {
                k22Var2.S();
            }
            w22Var.J();
        }
        uzVar.setMeasuredDimension(size, size2);
        wz wzVar = xzVar.W;
        int i5 = (size - wzVar.b) - wzVar.d;
        boolean z2 = i5 < size2;
        if (xzVar.d != null) {
            if (xzVar.m()) {
                i3 = (int) Math.min(nm.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(nm.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (xzVar.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            xzVar.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (xzVar.w << 1), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        }
        int childCount = uzVar.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = uzVar.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != xzVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((w22) xzVar).s1;
                h72 h72Var = chatAttachAlertPhotoLayout.P;
                r62 r62Var = chatAttachAlertPhotoLayout.N;
                lt ltVar = chatAttachAlertPhotoLayout.O;
                boolean z3 = size < size2;
                c72 c72Var = chatAttachAlertPhotoLayout.h0;
                if (childAt == c72Var) {
                    if (chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0) {
                        c72Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                    uzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                } else {
                    ie ieVar = chatAttachAlertPhotoLayout.y0;
                    if (childAt != ieVar) {
                        e5g e5gVar = chatAttachAlertPhotoLayout.A0;
                        if (childAt != e5gVar) {
                            if (childAt == r62Var) {
                                chatAttachAlertPhotoLayout.Y0 = true;
                                if (z3) {
                                    r62Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(80.0f), TLObject.FLAG_30));
                                    if (ltVar.o) {
                                        r62Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                                        ltVar.i1(0);
                                        h72Var.f();
                                    }
                                } else {
                                    r62Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                    if (!ltVar.o) {
                                        r62Var.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
                                        ltVar.i1(1);
                                        h72Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.Y0 = false;
                            }
                            uzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                        } else if (z3) {
                            e5gVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
                        } else {
                            e5gVar.measure(View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        }
                    } else if (z3) {
                        ieVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(126.0f), TLObject.FLAG_30));
                    } else {
                        ieVar.measure(View.MeasureSpec.makeMeasureSpec(nm.M(126.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                }
            }
            i6++;
            uzVar = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        xz xzVar = this.w;
        return !xzVar.Q && ((w22) xzVar).O3 && f2 < 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        k22 k22Var;
        int currentItemTop;
        int max;
        xz xzVar = this.w;
        if (!xzVar.Q && i2 != 0) {
            w22 w22Var = (w22) xzVar;
            int i3 = 0;
            if (i2 < 0) {
                if (w22Var.O3) {
                    i3 = i2;
                } else if (w22Var.y0(view) && (currentItemTop = (k22Var = w22Var.K1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, w22Var.o0(k22Var) - currentItemTop))) {
                    w22Var.u0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (xzVar.Q || !xzVar.M) {
            return;
        }
        b();
        if (xzVar.d.getTranslationY() <= 0.0f || i2 <= 0) {
            return;
        }
        iArr[1] = i2;
        ((w22) xzVar).d0();
        if (!this.n) {
            this.n = true;
            this.r = xzVar.d.getTranslationY();
        }
        g22 g22Var = xzVar.d;
        g22Var.setTranslationY(Math.max(0.0f, g22Var.getTranslationY() - i2));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        xz xzVar = this.w;
        if (xzVar.Q) {
            return;
        }
        if (i4 < 0 && xzVar.d.getTranslationY() == 0.0f) {
            int i6 = -i4;
            w22 w22Var = (w22) xzVar;
            if (w22Var.O3 || w22Var.y0(view)) {
                if (!w22Var.O3) {
                    w22Var.u0();
                }
                i5 = i6;
            } else {
                i5 = 0;
            }
            i4 += Math.max(0, Math.min(i6, i5));
        }
        if (!xzVar.M || this.f) {
            return;
        }
        b();
        if (i4 != 0) {
            ((w22) xzVar).d0();
            if (!this.n) {
                this.n = true;
                this.r = xzVar.d.getTranslationY();
            }
            g22 g22Var = xzVar.d;
            g22Var.setTranslationY(Math.max(0.0f, g22Var.getTranslationY() - i4));
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a.b = i;
        xz xzVar = this.w;
        w22 w22Var = (w22) xzVar;
        w22Var.O3 = false;
        this.f = !xzVar.Q && w22Var.y0(view2);
        this.h = false;
        this.n = false;
        if (xzVar.Q || !xzVar.M) {
            return;
        }
        this.h = this.c != null;
        b();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        xz xzVar = this.w;
        if (xzVar.Q) {
            return false;
        }
        if (!xzVar.M) {
            w22 w22Var = (w22) xzVar;
            if (!w22Var.O3 && !w22Var.y0(view2)) {
                return false;
            }
        }
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.a.b = 0;
        boolean z = this.f;
        xz xzVar = this.w;
        float f = 0.0f;
        if (z) {
            this.f = false;
            if (!this.h || xzVar.Q || !xzVar.M || xzVar.d.getTranslationY() <= 0.0f) {
                return;
            }
            a();
            return;
        }
        if (xzVar.Q || !xzVar.M) {
            return;
        }
        if (!this.n) {
            if (xzVar.y == null && this.c == null && xzVar.d.getTranslationY() > 0.0f) {
                a();
                return;
            }
            return;
        }
        float translationY = xzVar.d.getTranslationY() - this.r;
        float d1 = nm.d1(false, 0.8f);
        VelocityTracker velocityTracker = xzVar.p0;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
            int i = xzVar.q0;
            VelocityTracker velocityTracker2 = xzVar.p0;
            f = i >= 0 ? velocityTracker2.getYVelocity(i) : velocityTracker2.getYVelocity();
        }
        boolean z2 = !xzVar.r0 && f >= ((float) nm.M(700.0f)) && translationY >= ((float) nm.M(24.0f));
        if (f <= (-nm.M(400.0f)) || (translationY < d1 && !z2)) {
            a();
            return;
        }
        boolean z3 = xzVar.N;
        xzVar.N = false;
        xzVar.dismiss();
        xzVar.N = z3;
        if (xzVar.Q) {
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

    @Override // rle
    public final void updateColors() {
        w22 w22Var = (w22) this.w;
        try {
            w22Var.N();
            w22Var.o1();
            int u0 = yle.u0(yle.d5, w22Var.a);
            r7 r7Var = w22Var.z2;
            if (r7Var == null || u0 == w22Var.Y3) {
                return;
            }
            w22Var.Y3 = u0;
            r7Var.setIconColor(u0);
        } catch (Exception e) {
            ug4.g(e, true);
        }
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
    }
}
