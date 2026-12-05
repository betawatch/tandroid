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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class uy extends FrameLayout implements evb {
    public final e79 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final /* synthetic */ xy w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public uy(xy xyVar, Context context) {
        super(context);
        this.w = xyVar;
        this.b = new Paint();
        this.e = -1;
        this.a = new e79((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        xy xyVar = this.w;
        float translationY = xyVar.d.getTranslationY();
        float b1 = pl.b1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new g0(this, (byte) 9));
        this.c.playTogether(ObjectAnimator.ofFloat(xyVar.d, (Property<f22, Float>) View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / b1) * 250.0f));
        this.c.setInterpolator(j63.f);
        this.c.addListener(new h0(this, (byte) 15));
        rt7.e().k(rt7.l1, 512);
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
        xy xyVar = this.w;
        if (xyVar.N) {
            return false;
        }
        w22 w22Var = (w22) xyVar;
        if (!w22Var.H1.u(motionEvent)) {
            if (w22Var.H1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (!xyVar.n(motionEvent.getX(), motionEvent.getY())) {
                    this.e = motionEvent.getPointerId(0);
                    this.d = true;
                    b();
                    return true;
                }
                if (w22Var.H1.y()) {
                    w22Var.dismiss();
                    return true;
                }
            } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                this.d = false;
                this.e = -1;
                if (!xyVar.N && this.c == null && xyVar.y == null && xyVar.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        xy xyVar = this.w;
        if (xyVar.d == null || Build.VERSION.SDK_INT >= 26) {
            return;
        }
        wy wyVar = xyVar.T;
        if (wyVar.g != 0 || wyVar.e <= 0) {
            return;
        }
        Paint paint = this.b;
        paint.setColor(-16777216);
        canvas.drawRect(0.0f, getMeasuredHeight() - xyVar.T.e, getMeasuredWidth(), getMeasuredHeight(), paint);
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
                    xy xyVar = this.w;
                    if (xyVar.r(true)) {
                        post(new oy(xyVar, (byte) 4));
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
            ef4.g(e, true);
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
        setTag(R.id.bulletin_delegate_tag, new ty(this, (byte) 0));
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
        xy xyVar = this.w;
        xyVar.s();
        VelocityTracker velocityTracker = xyVar.m0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            xyVar.m0 = null;
        }
        xyVar.n0 = -1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        xy xyVar = this.w;
        f22 f22Var = xyVar.d;
        if (f22Var != null) {
            float left = f22Var.getLeft() + xyVar.w;
            float right = xyVar.d.getRight() - xyVar.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                xyVar.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                xyVar.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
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
        xy xyVar = this.w;
        Rect rect = xyVar.j0;
        boolean z4 = true;
        xyVar.Q--;
        f22 f22Var = xyVar.d;
        boolean z5 = false;
        if (f22Var != null) {
            int measuredHeight = (i4 - i2) - f22Var.getMeasuredHeight();
            wy wyVar = xyVar.T;
            int i8 = wyVar.b;
            int i9 = i3 - i;
            int measuredWidth2 = ((((i9 - i8) - wyVar.d) - xyVar.d.getMeasuredWidth()) / 2) + i8;
            if (xyVar.g(rect) && rect.width() < i9) {
                measuredWidth2 = p1f.b(rect.centerX() - (xyVar.d.getMeasuredWidth() / 2), 0, Math.max(0, i9 - xyVar.d.getMeasuredWidth()));
            }
            f22 f22Var2 = xyVar.d;
            f22Var2.layout(measuredWidth2, measuredHeight, f22Var2.getMeasuredWidth() + measuredWidth2, xyVar.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8 || childAt == xyVar.d) {
                z2 = z4;
                z3 = z5;
            } else {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((w22) xyVar).p1;
                xbd xbdVar = chatAttachAlertPhotoLayout.x0;
                hd hdVar = chatAttachAlertPhotoLayout.v0;
                s62 s62Var = chatAttachAlertPhotoLayout.K;
                TextView textView = chatAttachAlertPhotoLayout.B0;
                int i11 = i3 - i;
                int i12 = i4 - i2;
                boolean z6 = i11 < i12 ? z4 : z5;
                wy wyVar2 = chatAttachAlertPhotoLayout.d.T;
                int i13 = wyVar2.e;
                int i14 = !z6 ? i3 - wyVar2.d : i3;
                if (childAt == hdVar) {
                    if (z6) {
                        if (s62Var.getVisibility() == 0) {
                            hdVar.layout(0, wx6.y(222.0f, i4, i13), i11, wx6.y(96.0f, i4, i13));
                        } else {
                            hdVar.layout(0, wx6.y(126.0f, i4, i13), i11, i4 - i13);
                        }
                    } else if (s62Var.getVisibility() == 0) {
                        hdVar.layout(wx6.y(222.0f, i14, i13), 0, i14 - pl.M(96.0f), i12 - i13);
                    } else {
                        hdVar.layout(wx6.y(126.0f, i14, i13), 0, i14, i12 - i13);
                    }
                } else if (childAt == xbdVar) {
                    if (z6) {
                        if (s62Var.getVisibility() == 0) {
                            xbdVar.layout(0, wx6.y(310.0f, i4, i13), i11, wx6.y(260.0f, i4, i13));
                        } else {
                            xbdVar.layout(0, wx6.y(176.0f, i4, i13), i11, wx6.y(126.0f, i4, i13));
                        }
                    } else if (s62Var.getVisibility() == 0) {
                        xbdVar.layout(wx6.y(310.0f, i14, i13), 0, i14 - pl.M(260.0f), i12 - i13);
                    } else {
                        xbdVar.layout(wx6.y(176.0f, i14, i13), 0, i14 - pl.M(126.0f), i12 - i13);
                    }
                } else if (childAt == textView) {
                    if (z6) {
                        M = (i11 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - pl.M(167.0f);
                        textView.setRotation(0.0f);
                        if (s62Var.getVisibility() == 0) {
                            M2 -= pl.M(96.0f);
                        }
                        measuredWidth = M2 - i13;
                    } else {
                        M = i14 - pl.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i12 / 2);
                        textView.setRotation(-90.0f);
                        if (s62Var.getVisibility() == 0) {
                            M -= pl.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == s62Var) {
                    if (z6) {
                        int y = wx6.y(88.0f, i12, i13);
                        z3 = false;
                        childAt.layout(0, y, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + y);
                    } else {
                        z3 = false;
                        int M3 = (i + i11) - pl.M(88.0f);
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
                    int i18 = i15 & rt7.w1;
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
        if (xyVar.Q != 0 || (p1Var = xyVar.O) == null) {
            return;
        }
        pl.r(p1Var);
        p1Var.run();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        uy uyVar = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        xy xyVar = uyVar.w;
        Rect rect = xyVar.j0;
        int i4 = xyVar.g0;
        boolean z = (i4 == 0 || (i4 == size && xyVar.h0 == size2)) ? false : true;
        xyVar.g0 = size;
        xyVar.h0 = size2;
        if (z) {
            w22 w22Var = (w22) xyVar;
            w22Var.B3 = 0;
            w22Var.C3 = 0;
            k22 k22Var = w22Var.H1;
            if (k22Var != null) {
                k22Var.S();
            }
            k22 k22Var2 = w22Var.I1;
            if (k22Var2 != null && k22Var2 != w22Var.H1) {
                k22Var2.S();
            }
            w22Var.K();
        }
        uyVar.setMeasuredDimension(size, size2);
        wy wyVar = xyVar.T;
        int i5 = (size - wyVar.b) - wyVar.d;
        boolean z2 = i5 < size2;
        if (xyVar.d != null) {
            if (xyVar.m()) {
                i3 = (int) Math.min(pl.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(pl.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (xyVar.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            xyVar.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (xyVar.w << 1), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        }
        int childCount = uyVar.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = uyVar.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != xyVar.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((w22) xyVar).p1;
                h72 h72Var = chatAttachAlertPhotoLayout.M;
                s62 s62Var = chatAttachAlertPhotoLayout.K;
                ms msVar = chatAttachAlertPhotoLayout.L;
                boolean z3 = size < size2;
                c72 c72Var = chatAttachAlertPhotoLayout.e0;
                if (childAt == c72Var) {
                    if (chatAttachAlertPhotoLayout.n0 && !chatAttachAlertPhotoLayout.p0) {
                        c72Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                    uyVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                } else {
                    hd hdVar = chatAttachAlertPhotoLayout.v0;
                    if (childAt != hdVar) {
                        xbd xbdVar = chatAttachAlertPhotoLayout.x0;
                        if (childAt != xbdVar) {
                            if (childAt == s62Var) {
                                chatAttachAlertPhotoLayout.V0 = true;
                                if (z3) {
                                    s62Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(80.0f), TLObject.FLAG_30));
                                    if (msVar.o) {
                                        s62Var.setPadding(pl.M(8.0f), 0, pl.M(8.0f), 0);
                                        msVar.i1(0);
                                        h72Var.f();
                                    }
                                } else {
                                    s62Var.measure(View.MeasureSpec.makeMeasureSpec(pl.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                    if (!msVar.o) {
                                        s62Var.setPadding(0, pl.M(8.0f), 0, pl.M(8.0f));
                                        msVar.i1(1);
                                        h72Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.V0 = false;
                            }
                            uyVar.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                        } else if (z3) {
                            xbdVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), TLObject.FLAG_30));
                        } else {
                            xbdVar.measure(View.MeasureSpec.makeMeasureSpec(pl.M(50.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        }
                    } else if (z3) {
                        hdVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pl.M(126.0f), TLObject.FLAG_30));
                    } else {
                        hdVar.measure(View.MeasureSpec.makeMeasureSpec(pl.M(126.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                }
            }
            i6++;
            uyVar = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        xy xyVar = this.w;
        return !xyVar.N && ((w22) xyVar).L3 && f2 < 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        k22 k22Var;
        int currentItemTop;
        int max;
        xy xyVar = this.w;
        if (!xyVar.N && i2 != 0) {
            w22 w22Var = (w22) xyVar;
            int i3 = 0;
            if (i2 < 0) {
                if (w22Var.L3) {
                    i3 = i2;
                } else if (w22Var.y0(view) && (currentItemTop = (k22Var = w22Var.H1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, w22Var.o0(k22Var) - currentItemTop))) {
                    w22Var.u0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (xyVar.N || !xyVar.J) {
            return;
        }
        b();
        if (xyVar.d.getTranslationY() <= 0.0f || i2 <= 0) {
            return;
        }
        iArr[1] = i2;
        ((w22) xyVar).d0();
        if (!this.n) {
            this.n = true;
            this.r = xyVar.d.getTranslationY();
        }
        f22 f22Var = xyVar.d;
        f22Var.setTranslationY(Math.max(0.0f, f22Var.getTranslationY() - i2));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        xy xyVar = this.w;
        if (xyVar.N) {
            return;
        }
        if (i4 < 0 && xyVar.d.getTranslationY() == 0.0f) {
            int i6 = -i4;
            w22 w22Var = (w22) xyVar;
            if (w22Var.L3 || w22Var.y0(view)) {
                if (!w22Var.L3) {
                    w22Var.u0();
                }
                i5 = i6;
            } else {
                i5 = 0;
            }
            i4 += Math.max(0, Math.min(i6, i5));
        }
        if (!xyVar.J || this.f) {
            return;
        }
        b();
        if (i4 != 0) {
            ((w22) xyVar).d0();
            if (!this.n) {
                this.n = true;
                this.r = xyVar.d.getTranslationY();
            }
            f22 f22Var = xyVar.d;
            f22Var.setTranslationY(Math.max(0.0f, f22Var.getTranslationY() - i4));
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a.b = i;
        xy xyVar = this.w;
        w22 w22Var = (w22) xyVar;
        w22Var.L3 = false;
        this.f = !xyVar.N && w22Var.y0(view2);
        this.h = false;
        this.n = false;
        if (xyVar.N || !xyVar.J) {
            return;
        }
        this.h = this.c != null;
        b();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        xy xyVar = this.w;
        if (xyVar.N) {
            return false;
        }
        if (!xyVar.J) {
            w22 w22Var = (w22) xyVar;
            if (!w22Var.L3 && !w22Var.y0(view2)) {
                return false;
            }
        }
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.a.b = 0;
        boolean z = this.f;
        xy xyVar = this.w;
        float f = 0.0f;
        if (z) {
            this.f = false;
            if (!this.h || xyVar.N || !xyVar.J || xyVar.d.getTranslationY() <= 0.0f) {
                return;
            }
            a();
            return;
        }
        if (xyVar.N || !xyVar.J) {
            return;
        }
        if (!this.n) {
            if (xyVar.y == null && this.c == null && xyVar.d.getTranslationY() > 0.0f) {
                a();
                return;
            }
            return;
        }
        float translationY = xyVar.d.getTranslationY() - this.r;
        float b1 = pl.b1(false, 0.8f);
        VelocityTracker velocityTracker = xyVar.m0;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
            int i = xyVar.n0;
            VelocityTracker velocityTracker2 = xyVar.m0;
            f = i >= 0 ? velocityTracker2.getYVelocity(i) : velocityTracker2.getYVelocity();
        }
        boolean z2 = !xyVar.o0 && f >= ((float) pl.M(700.0f)) && translationY >= ((float) pl.M(24.0f));
        if (f <= (-pl.M(400.0f)) || (translationY < b1 && !z2)) {
            a();
            return;
        }
        boolean z3 = xyVar.K;
        xyVar.K = false;
        xyVar.dismiss();
        xyVar.K = z3;
        if (xyVar.N) {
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

    @Override // evb
    public final void updateColors() {
        w22 w22Var = (w22) this.w;
        try {
            w22Var.O();
            w22Var.o1();
            int v0 = lvb.v0(lvb.j5, w22Var.a);
            s7 s7Var = w22Var.w2;
            if (s7Var == null || v0 == w22Var.V3) {
                return;
            }
            w22Var.V3 = v0;
            s7Var.setIconColor(v0);
        } catch (Exception e) {
            ef4.g(e, true);
        }
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
    }
}
