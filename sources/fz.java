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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class fz extends FrameLayout implements fwb {
    public final t89 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final /* synthetic */ iz w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fz(iz izVar, Context context) {
        super(context);
        this.w = izVar;
        this.b = new Paint();
        this.e = -1;
        this.a = new t89((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        iz izVar = this.w;
        float translationY = izVar.d.getTranslationY();
        float c1 = bm.c1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new g0(this, (byte) 10));
        this.c.playTogether(ObjectAnimator.ofFloat(izVar.d, (Property<o22, Float>) View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / c1) * 250.0f));
        this.c.setInterpolator(t63.f);
        this.c.addListener(new h0(this, (byte) 15));
        dv7.e().k(dv7.l1, 512);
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
        iz izVar = this.w;
        if (izVar.N) {
            return false;
        }
        f32 f32Var = (f32) izVar;
        if (!f32Var.H1.v(motionEvent)) {
            if (f32Var.H1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (!izVar.n(motionEvent.getX(), motionEvent.getY())) {
                    this.e = motionEvent.getPointerId(0);
                    this.d = true;
                    b();
                    return true;
                }
                if (f32Var.H1.z()) {
                    f32Var.dismiss();
                    return true;
                }
            } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                this.d = false;
                this.e = -1;
                if (!izVar.N && this.c == null && izVar.y == null && izVar.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        iz izVar = this.w;
        if (izVar.d == null || Build.VERSION.SDK_INT >= 26) {
            return;
        }
        hz hzVar = izVar.T;
        if (hzVar.g != 0 || hzVar.e <= 0) {
            return;
        }
        Paint paint = this.b;
        paint.setColor(-16777216);
        canvas.drawRect(0.0f, getMeasuredHeight() - izVar.T.e, getMeasuredWidth(), getMeasuredHeight(), paint);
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
                    iz izVar = this.w;
                    if (izVar.r(true)) {
                        post(new yy(izVar, (byte) 4));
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
            mf4.g(e, true);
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
        setTag(R.id.bulletin_delegate_tag, new ez(this, (byte) 0));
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
        iz izVar = this.w;
        izVar.s();
        VelocityTracker velocityTracker = izVar.m0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            izVar.m0 = null;
        }
        izVar.n0 = -1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        iz izVar = this.w;
        o22 o22Var = izVar.d;
        if (o22Var != null) {
            float left = o22Var.getLeft() + izVar.w;
            float right = izVar.d.getRight() - izVar.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                izVar.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                izVar.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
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
        iz izVar = this.w;
        Rect rect = izVar.j0;
        boolean z4 = true;
        izVar.Q--;
        o22 o22Var = izVar.d;
        boolean z5 = false;
        if (o22Var != null) {
            int measuredHeight = (i4 - i2) - o22Var.getMeasuredHeight();
            hz hzVar = izVar.T;
            int i8 = hzVar.b;
            int i9 = i3 - i;
            int measuredWidth2 = ((((i9 - i8) - hzVar.d) - izVar.d.getMeasuredWidth()) / 2) + i8;
            if (izVar.g(rect) && rect.width() < i9) {
                measuredWidth2 = r2f.b(rect.centerX() - (izVar.d.getMeasuredWidth() / 2), 0, Math.max(0, i9 - izVar.d.getMeasuredWidth()));
            }
            o22 o22Var2 = izVar.d;
            o22Var2.layout(measuredWidth2, measuredHeight, o22Var2.getMeasuredWidth() + measuredWidth2, izVar.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8 || childAt == izVar.d) {
                z2 = z4;
                z3 = z5;
            } else {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((f32) izVar).p1;
                wcd wcdVar = chatAttachAlertPhotoLayout.x0;
                kd kdVar = chatAttachAlertPhotoLayout.v0;
                b72 b72Var = chatAttachAlertPhotoLayout.K;
                TextView textView = chatAttachAlertPhotoLayout.B0;
                int i11 = i3 - i;
                int i12 = i4 - i2;
                boolean z6 = i11 < i12 ? z4 : z5;
                hz hzVar2 = chatAttachAlertPhotoLayout.d.T;
                int i13 = hzVar2.e;
                int i14 = !z6 ? i3 - hzVar2.d : i3;
                if (childAt == kdVar) {
                    if (z6) {
                        if (b72Var.getVisibility() == 0) {
                            kdVar.layout(0, j07.x(222.0f, i4, i13), i11, j07.x(96.0f, i4, i13));
                        } else {
                            kdVar.layout(0, j07.x(126.0f, i4, i13), i11, i4 - i13);
                        }
                    } else if (b72Var.getVisibility() == 0) {
                        kdVar.layout(j07.x(222.0f, i14, i13), 0, i14 - bm.M(96.0f), i12 - i13);
                    } else {
                        kdVar.layout(j07.x(126.0f, i14, i13), 0, i14, i12 - i13);
                    }
                } else if (childAt == wcdVar) {
                    if (z6) {
                        if (b72Var.getVisibility() == 0) {
                            wcdVar.layout(0, j07.x(310.0f, i4, i13), i11, j07.x(260.0f, i4, i13));
                        } else {
                            wcdVar.layout(0, j07.x(176.0f, i4, i13), i11, j07.x(126.0f, i4, i13));
                        }
                    } else if (b72Var.getVisibility() == 0) {
                        wcdVar.layout(j07.x(310.0f, i14, i13), 0, i14 - bm.M(260.0f), i12 - i13);
                    } else {
                        wcdVar.layout(j07.x(176.0f, i14, i13), 0, i14 - bm.M(126.0f), i12 - i13);
                    }
                } else if (childAt == textView) {
                    if (z6) {
                        M = (i11 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - bm.M(167.0f);
                        textView.setRotation(0.0f);
                        if (b72Var.getVisibility() == 0) {
                            M2 -= bm.M(96.0f);
                        }
                        measuredWidth = M2 - i13;
                    } else {
                        M = i14 - bm.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i12 / 2);
                        textView.setRotation(-90.0f);
                        if (b72Var.getVisibility() == 0) {
                            M -= bm.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == b72Var) {
                    if (z6) {
                        int x = j07.x(88.0f, i12, i13);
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
                    int i18 = i15 & dv7.w1;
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
        if (izVar.Q != 0 || (p1Var = izVar.O) == null) {
            return;
        }
        bm.r(p1Var);
        p1Var.run();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        fz fzVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        iz izVar = fzVar.w;
        Rect rect = izVar.j0;
        int i4 = izVar.g0;
        boolean z = (i4 == 0 || (i4 == size && izVar.h0 == size2)) ? false : true;
        izVar.g0 = size;
        izVar.h0 = size2;
        if (z) {
            f32 f32Var = (f32) izVar;
            f32Var.B3 = 0;
            f32Var.C3 = 0;
            t22 t22Var = f32Var.H1;
            if (t22Var != null) {
                t22Var.S();
            }
            t22 t22Var2 = f32Var.I1;
            if (t22Var2 != null && t22Var2 != f32Var.H1) {
                t22Var2.S();
            }
            f32Var.K();
        }
        fzVar.setMeasuredDimension(size, size2);
        hz hzVar = izVar.T;
        int i5 = (size - hzVar.b) - hzVar.d;
        boolean z2 = i5 < size2;
        if (izVar.d != null) {
            if (izVar.m()) {
                i3 = (int) Math.min(bm.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(bm.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (izVar.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            izVar.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (izVar.w << 1), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        }
        int childCount = fzVar.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = fzVar.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != izVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((f32) izVar).p1;
                q72 q72Var = chatAttachAlertPhotoLayout.M;
                b72 b72Var = chatAttachAlertPhotoLayout.K;
                xs xsVar = chatAttachAlertPhotoLayout.L;
                boolean z3 = size < size2;
                l72 l72Var = chatAttachAlertPhotoLayout.e0;
                if (childAt == l72Var) {
                    if (chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0) {
                        l72Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                    fzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                } else {
                    kd kdVar = chatAttachAlertPhotoLayout.v0;
                    if (childAt != kdVar) {
                        wcd wcdVar = chatAttachAlertPhotoLayout.x0;
                        if (childAt != wcdVar) {
                            if (childAt == b72Var) {
                                chatAttachAlertPhotoLayout.V0 = true;
                                if (z3) {
                                    b72Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), TLObject.FLAG_30));
                                    if (xsVar.o) {
                                        b72Var.setPadding(bm.M(8.0f), 0, bm.M(8.0f), 0);
                                        xsVar.i1(0);
                                        q72Var.f();
                                    }
                                } else {
                                    b72Var.measure(View.MeasureSpec.makeMeasureSpec(bm.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                    if (!xsVar.o) {
                                        b72Var.setPadding(0, bm.M(8.0f), 0, bm.M(8.0f));
                                        xsVar.i1(1);
                                        q72Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.V0 = false;
                            }
                            fzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                        } else if (z3) {
                            wcdVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30));
                        } else {
                            wcdVar.measure(View.MeasureSpec.makeMeasureSpec(bm.M(50.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        }
                    } else if (z3) {
                        kdVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(bm.M(126.0f), TLObject.FLAG_30));
                    } else {
                        kdVar.measure(View.MeasureSpec.makeMeasureSpec(bm.M(126.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                }
            }
            i6++;
            fzVar = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        iz izVar = this.w;
        return !izVar.N && ((f32) izVar).L3 && f2 < 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        t22 t22Var;
        int currentItemTop;
        int max;
        iz izVar = this.w;
        if (!izVar.N && i2 != 0) {
            f32 f32Var = (f32) izVar;
            int i3 = 0;
            if (i2 < 0) {
                if (f32Var.L3) {
                    i3 = i2;
                } else if (f32Var.y0(view) && (currentItemTop = (t22Var = f32Var.H1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, f32Var.o0(t22Var) - currentItemTop))) {
                    f32Var.u0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (izVar.N || !izVar.J) {
            return;
        }
        b();
        if (izVar.d.getTranslationY() <= 0.0f || i2 <= 0) {
            return;
        }
        iArr[1] = i2;
        ((f32) izVar).d0();
        if (!this.n) {
            this.n = true;
            this.r = izVar.d.getTranslationY();
        }
        o22 o22Var = izVar.d;
        o22Var.setTranslationY(Math.max(0.0f, o22Var.getTranslationY() - i2));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        iz izVar = this.w;
        if (izVar.N) {
            return;
        }
        if (i4 < 0 && izVar.d.getTranslationY() == 0.0f) {
            int i6 = -i4;
            f32 f32Var = (f32) izVar;
            if (f32Var.L3 || f32Var.y0(view)) {
                if (!f32Var.L3) {
                    f32Var.u0();
                }
                i5 = i6;
            } else {
                i5 = 0;
            }
            i4 += Math.max(0, Math.min(i6, i5));
        }
        if (!izVar.J || this.f) {
            return;
        }
        b();
        if (i4 != 0) {
            ((f32) izVar).d0();
            if (!this.n) {
                this.n = true;
                this.r = izVar.d.getTranslationY();
            }
            o22 o22Var = izVar.d;
            o22Var.setTranslationY(Math.max(0.0f, o22Var.getTranslationY() - i4));
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a.b = i;
        iz izVar = this.w;
        f32 f32Var = (f32) izVar;
        f32Var.L3 = false;
        this.f = !izVar.N && f32Var.y0(view2);
        this.h = false;
        this.n = false;
        if (izVar.N || !izVar.J) {
            return;
        }
        this.h = this.c != null;
        b();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        iz izVar = this.w;
        if (izVar.N) {
            return false;
        }
        if (!izVar.J) {
            f32 f32Var = (f32) izVar;
            if (!f32Var.L3 && !f32Var.y0(view2)) {
                return false;
            }
        }
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.a.b = 0;
        boolean z = this.f;
        iz izVar = this.w;
        float f = 0.0f;
        if (z) {
            this.f = false;
            if (!this.h || izVar.N || !izVar.J || izVar.d.getTranslationY() <= 0.0f) {
                return;
            }
            a();
            return;
        }
        if (izVar.N || !izVar.J) {
            return;
        }
        if (!this.n) {
            if (izVar.y == null && this.c == null && izVar.d.getTranslationY() > 0.0f) {
                a();
                return;
            }
            return;
        }
        float translationY = izVar.d.getTranslationY() - this.r;
        float c1 = bm.c1(false, 0.8f);
        VelocityTracker velocityTracker = izVar.m0;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
            int i = izVar.n0;
            VelocityTracker velocityTracker2 = izVar.m0;
            f = i >= 0 ? velocityTracker2.getYVelocity(i) : velocityTracker2.getYVelocity();
        }
        boolean z2 = !izVar.o0 && f >= ((float) bm.M(700.0f)) && translationY >= ((float) bm.M(24.0f));
        if (f <= (-bm.M(400.0f)) || (translationY < c1 && !z2)) {
            a();
            return;
        }
        boolean z3 = izVar.K;
        izVar.K = false;
        izVar.dismiss();
        izVar.K = z3;
        if (izVar.N) {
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

    @Override // fwb
    public final void updateColors() {
        f32 f32Var = (f32) this.w;
        try {
            f32Var.O();
            f32Var.o1();
            int w0 = nwb.w0(nwb.j5, f32Var.a);
            t7 t7Var = f32Var.w2;
            if (t7Var == null || w0 == f32Var.V3) {
                return;
            }
            f32Var.V3 = w0;
            t7Var.setIconColor(w0);
        } catch (Exception e) {
            mf4.g(e, true);
        }
    }

    @Override // fwb
    public final void addColorKeys(HashSet hashSet) {
    }
}
