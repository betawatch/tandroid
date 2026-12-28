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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class uz extends FrameLayout implements tie {
    public final b99 a;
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
        this.a = new b99((byte) 3);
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
        this.c.playTogether(ObjectAnimator.ofFloat(xzVar.d, (Property<f22, Float>) View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / d1) * 250.0f));
        this.c.setInterpolator(h63.f);
        this.c.addListener(new g0(this, (byte) 16));
        yv7.e().k(yv7.l1, 512);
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
        v22 v22Var = (v22) xzVar;
        if (!v22Var.K1.v(motionEvent)) {
            if (v22Var.K1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (!xzVar.n(motionEvent.getX(), motionEvent.getY())) {
                    this.e = motionEvent.getPointerId(0);
                    this.d = true;
                    b();
                    return true;
                }
                if (v22Var.K1.z()) {
                    v22Var.dismiss();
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
            tg4.g(e, true);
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
        f22 f22Var = xzVar.d;
        if (f22Var != null) {
            float left = f22Var.getLeft() + xzVar.w;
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
        f22 f22Var = xzVar.d;
        boolean z5 = false;
        if (f22Var != null) {
            int measuredHeight = (i4 - i2) - f22Var.getMeasuredHeight();
            wz wzVar = xzVar.W;
            int i8 = wzVar.b;
            int i9 = i3 - i;
            int measuredWidth2 = ((((i9 - i8) - wzVar.d) - xzVar.d.getMeasuredWidth()) / 2) + i8;
            if (xzVar.g(rect) && rect.width() < i9) {
                measuredWidth2 = trh.b(rect.centerX() - (xzVar.d.getMeasuredWidth() / 2), 0, Math.max(0, i9 - xzVar.d.getMeasuredWidth()));
            }
            f22 f22Var2 = xzVar.d;
            f22Var2.layout(measuredWidth2, measuredHeight, f22Var2.getMeasuredWidth() + measuredWidth2, xzVar.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8 || childAt == xzVar.d) {
                z2 = z4;
                z3 = z5;
            } else {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((v22) xzVar).s1;
                k1g k1gVar = chatAttachAlertPhotoLayout.A0;
                ie ieVar = chatAttachAlertPhotoLayout.y0;
                q62 q62Var = chatAttachAlertPhotoLayout.N;
                TextView textView = chatAttachAlertPhotoLayout.E0;
                int i11 = i3 - i;
                int i12 = i4 - i2;
                boolean z6 = i11 < i12 ? z4 : z5;
                wz wzVar2 = chatAttachAlertPhotoLayout.d.W;
                int i13 = wzVar2.e;
                int i14 = !z6 ? i3 - wzVar2.d : i3;
                if (childAt == ieVar) {
                    if (z6) {
                        if (q62Var.getVisibility() == 0) {
                            ieVar.layout(0, ss6.A(222.0f, i4, i13), i11, ss6.A(96.0f, i4, i13));
                        } else {
                            ieVar.layout(0, ss6.A(126.0f, i4, i13), i11, i4 - i13);
                        }
                    } else if (q62Var.getVisibility() == 0) {
                        ieVar.layout(ss6.A(222.0f, i14, i13), 0, i14 - nm.M(96.0f), i12 - i13);
                    } else {
                        ieVar.layout(ss6.A(126.0f, i14, i13), 0, i14, i12 - i13);
                    }
                } else if (childAt == k1gVar) {
                    if (z6) {
                        if (q62Var.getVisibility() == 0) {
                            k1gVar.layout(0, ss6.A(310.0f, i4, i13), i11, ss6.A(260.0f, i4, i13));
                        } else {
                            k1gVar.layout(0, ss6.A(176.0f, i4, i13), i11, ss6.A(126.0f, i4, i13));
                        }
                    } else if (q62Var.getVisibility() == 0) {
                        k1gVar.layout(ss6.A(310.0f, i14, i13), 0, i14 - nm.M(260.0f), i12 - i13);
                    } else {
                        k1gVar.layout(ss6.A(176.0f, i14, i13), 0, i14 - nm.M(126.0f), i12 - i13);
                    }
                } else if (childAt == textView) {
                    if (z6) {
                        M = (i11 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - nm.M(167.0f);
                        textView.setRotation(0.0f);
                        if (q62Var.getVisibility() == 0) {
                            M2 -= nm.M(96.0f);
                        }
                        measuredWidth = M2 - i13;
                    } else {
                        M = i14 - nm.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i12 / 2);
                        textView.setRotation(-90.0f);
                        if (q62Var.getVisibility() == 0) {
                            M -= nm.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == q62Var) {
                    if (z6) {
                        int A = ss6.A(88.0f, i12, i13);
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
                    int i18 = i15 & yv7.w1;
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
            v22 v22Var = (v22) xzVar;
            v22Var.E3 = 0;
            v22Var.F3 = 0;
            j22 j22Var = v22Var.K1;
            if (j22Var != null) {
                j22Var.S();
            }
            j22 j22Var2 = v22Var.L1;
            if (j22Var2 != null && j22Var2 != v22Var.K1) {
                j22Var2.S();
            }
            v22Var.J();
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
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((v22) xzVar).s1;
                g72 g72Var = chatAttachAlertPhotoLayout.P;
                q62 q62Var = chatAttachAlertPhotoLayout.N;
                lt ltVar = chatAttachAlertPhotoLayout.O;
                boolean z3 = size < size2;
                b72 b72Var = chatAttachAlertPhotoLayout.h0;
                if (childAt == b72Var) {
                    if (chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0) {
                        b72Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                    uzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                } else {
                    ie ieVar = chatAttachAlertPhotoLayout.y0;
                    if (childAt != ieVar) {
                        k1g k1gVar = chatAttachAlertPhotoLayout.A0;
                        if (childAt != k1gVar) {
                            if (childAt == q62Var) {
                                chatAttachAlertPhotoLayout.Y0 = true;
                                if (z3) {
                                    q62Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(80.0f), TLObject.FLAG_30));
                                    if (ltVar.o) {
                                        q62Var.setPadding(nm.M(8.0f), 0, nm.M(8.0f), 0);
                                        ltVar.i1(0);
                                        g72Var.f();
                                    }
                                } else {
                                    q62Var.measure(View.MeasureSpec.makeMeasureSpec(nm.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                    if (!ltVar.o) {
                                        q62Var.setPadding(0, nm.M(8.0f), 0, nm.M(8.0f));
                                        ltVar.i1(1);
                                        g72Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.Y0 = false;
                            }
                            uzVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                        } else if (z3) {
                            k1gVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30));
                        } else {
                            k1gVar.measure(View.MeasureSpec.makeMeasureSpec(nm.M(50.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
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
        return !xzVar.Q && ((v22) xzVar).O3 && f2 < 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        j22 j22Var;
        int currentItemTop;
        int max;
        xz xzVar = this.w;
        if (!xzVar.Q && i2 != 0) {
            v22 v22Var = (v22) xzVar;
            int i3 = 0;
            if (i2 < 0) {
                if (v22Var.O3) {
                    i3 = i2;
                } else if (v22Var.y0(view) && (currentItemTop = (j22Var = v22Var.K1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, v22Var.o0(j22Var) - currentItemTop))) {
                    v22Var.u0();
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
        ((v22) xzVar).d0();
        if (!this.n) {
            this.n = true;
            this.r = xzVar.d.getTranslationY();
        }
        f22 f22Var = xzVar.d;
        f22Var.setTranslationY(Math.max(0.0f, f22Var.getTranslationY() - i2));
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
            v22 v22Var = (v22) xzVar;
            if (v22Var.O3 || v22Var.y0(view)) {
                if (!v22Var.O3) {
                    v22Var.u0();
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
            ((v22) xzVar).d0();
            if (!this.n) {
                this.n = true;
                this.r = xzVar.d.getTranslationY();
            }
            f22 f22Var = xzVar.d;
            f22Var.setTranslationY(Math.max(0.0f, f22Var.getTranslationY() - i4));
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a.b = i;
        xz xzVar = this.w;
        v22 v22Var = (v22) xzVar;
        v22Var.O3 = false;
        this.f = !xzVar.Q && v22Var.y0(view2);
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
            v22 v22Var = (v22) xzVar;
            if (!v22Var.O3 && !v22Var.y0(view2)) {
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

    @Override // tie
    public final void updateColors() {
        v22 v22Var = (v22) this.w;
        try {
            v22Var.N();
            v22Var.o1();
            int u0 = aje.u0(aje.d5, v22Var.a);
            r7 r7Var = v22Var.z2;
            if (r7Var == null || u0 == v22Var.Y3) {
                return;
            }
            v22Var.Y3 = u0;
            r7Var.setIconColor(u0);
        } catch (Exception e) {
            tg4.g(e, true);
        }
    }

    @Override // tie
    public final void addColorKeys(HashSet hashSet) {
    }
}
