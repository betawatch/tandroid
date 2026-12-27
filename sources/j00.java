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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class j00 extends FrameLayout implements ypd {
    public final bh9 a;
    public final Paint b;
    public AnimatorSet c;
    public boolean d;
    public int e;
    public boolean f;
    public boolean h;
    public boolean n;
    public float r;
    public boolean s;
    public final /* synthetic */ m00 w;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j00(m00 m00Var, Context context) {
        super(context);
        this.w = m00Var;
        this.b = new Paint();
        this.e = -1;
        this.a = new bh9((byte) 3);
        setWillNotDraw(false);
    }

    public final void a() {
        m00 m00Var = this.w;
        float translationY = m00Var.d.getTranslationY();
        float d1 = an.d1(false, 0.8f);
        b();
        this.d = false;
        this.c = new AnimatorSet();
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat.addUpdateListener(new f0(this, (byte) 11));
        this.c.playTogether(ObjectAnimator.ofFloat(m00Var.d, (Property<b42, Float>) View.TRANSLATION_Y, 0.0f), ofFloat);
        this.c.setDuration((int) (Math.min(1.0f, Math.max(0.0f, translationY) / d1) * 250.0f));
        this.c.setInterpolator(c93.f);
        this.c.addListener(new g0(this, (byte) 17));
        q28.e().k(q28.l1, 512);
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
        m00 m00Var = this.w;
        if (m00Var.Q) {
            return false;
        }
        s42 s42Var = (s42) m00Var;
        if (!s42Var.K1.v(motionEvent)) {
            if (s42Var.K1.d() && motionEvent != null && ((motionEvent.getAction() == 0 || motionEvent.getAction() == 2) && !this.d && motionEvent.getPointerCount() == 1)) {
                if (!m00Var.n(motionEvent.getX(), motionEvent.getY())) {
                    this.e = motionEvent.getPointerId(0);
                    this.d = true;
                    b();
                    return true;
                }
                if (s42Var.K1.z()) {
                    s42Var.dismiss();
                    return true;
                }
            } else if (motionEvent == null || (motionEvent.getPointerId(0) == this.e && (motionEvent.getAction() == 3 || motionEvent.getAction() == 1 || motionEvent.getAction() == 6))) {
                this.d = false;
                this.e = -1;
                if (!m00Var.Q && this.c == null && m00Var.y == null && m00Var.d.getTranslationY() > 0.0f) {
                    a();
                }
            }
        }
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        m00 m00Var = this.w;
        if (m00Var.d == null || Build.VERSION.SDK_INT >= 26) {
            return;
        }
        l00 l00Var = m00Var.W;
        if (l00Var.g != 0 || l00Var.e <= 0) {
            return;
        }
        Paint paint = this.b;
        paint.setColor(-16777216);
        canvas.drawRect(0.0f, getMeasuredHeight() - m00Var.W.e, getMeasuredWidth(), getMeasuredHeight(), paint);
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
                    m00 m00Var = this.w;
                    if (m00Var.r(true)) {
                        post(new c00(m00Var, b));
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
            lk4.g(e, true);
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
        setTag(R.id.bulletin_delegate_tag, new i00(this, (byte) 0));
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
        m00 m00Var = this.w;
        m00Var.s();
        VelocityTracker velocityTracker = m00Var.p0;
        if (velocityTracker != null) {
            velocityTracker.recycle();
            m00Var.p0 = null;
        }
        m00Var.q0 = -1;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        Canvas canvas2;
        m00 m00Var = this.w;
        b42 b42Var = m00Var.d;
        if (b42Var != null) {
            float left = b42Var.getLeft() + m00Var.w;
            float right = m00Var.d.getRight() - m00Var.w;
            if (left > 0.0f) {
                canvas2 = canvas;
                m00Var.e(0.0f, 0.0f, left, getMeasuredHeight(), canvas2);
            } else {
                canvas2 = canvas;
            }
            if (right < getMeasuredWidth()) {
                m00Var.e(right, 0.0f, getMeasuredWidth(), getMeasuredHeight(), canvas2);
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
        m00 m00Var = this.w;
        Rect rect = m00Var.m0;
        boolean z4 = true;
        m00Var.T--;
        b42 b42Var = m00Var.d;
        boolean z5 = false;
        if (b42Var != null) {
            int measuredHeight = (i4 - i2) - b42Var.getMeasuredHeight();
            l00 l00Var = m00Var.W;
            int i8 = l00Var.b;
            int i9 = i3 - i;
            int measuredWidth2 = ((((i9 - i8) - l00Var.d) - m00Var.d.getMeasuredWidth()) / 2) + i8;
            if (m00Var.g(rect) && rect.width() < i9) {
                measuredWidth2 = lzg.b(rect.centerX() - (m00Var.d.getMeasuredWidth() / 2), 0, Math.max(0, i9 - m00Var.d.getMeasuredWidth()));
            }
            b42 b42Var2 = m00Var.d;
            b42Var2.layout(measuredWidth2, measuredHeight, b42Var2.getMeasuredWidth() + measuredWidth2, m00Var.d.getMeasuredHeight() + measuredHeight);
        }
        int childCount = getChildCount();
        int i10 = 0;
        while (i10 < childCount) {
            View childAt = getChildAt(i10);
            if (childAt.getVisibility() == 8 || childAt == m00Var.d) {
                z2 = z4;
                z3 = z5;
            } else {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((s42) m00Var).s1;
                l9f l9fVar = chatAttachAlertPhotoLayout.A0;
                me meVar = chatAttachAlertPhotoLayout.y0;
                p82 p82Var = chatAttachAlertPhotoLayout.N;
                TextView textView = chatAttachAlertPhotoLayout.E0;
                int i11 = i3 - i;
                int i12 = i4 - i2;
                boolean z6 = i11 < i12 ? z4 : z5;
                l00 l00Var2 = chatAttachAlertPhotoLayout.d.W;
                int i13 = l00Var2.e;
                int i14 = !z6 ? i3 - l00Var2.d : i3;
                if (childAt == meVar) {
                    if (z6) {
                        if (p82Var.getVisibility() == 0) {
                            meVar.layout(0, cz6.z(222.0f, i4, i13), i11, cz6.z(96.0f, i4, i13));
                        } else {
                            meVar.layout(0, cz6.z(126.0f, i4, i13), i11, i4 - i13);
                        }
                    } else if (p82Var.getVisibility() == 0) {
                        meVar.layout(cz6.z(222.0f, i14, i13), 0, i14 - an.M(96.0f), i12 - i13);
                    } else {
                        meVar.layout(cz6.z(126.0f, i14, i13), 0, i14, i12 - i13);
                    }
                } else if (childAt == l9fVar) {
                    if (z6) {
                        if (p82Var.getVisibility() == 0) {
                            l9fVar.layout(0, cz6.z(310.0f, i4, i13), i11, cz6.z(260.0f, i4, i13));
                        } else {
                            l9fVar.layout(0, cz6.z(176.0f, i4, i13), i11, cz6.z(126.0f, i4, i13));
                        }
                    } else if (p82Var.getVisibility() == 0) {
                        l9fVar.layout(cz6.z(310.0f, i14, i13), 0, i14 - an.M(260.0f), i12 - i13);
                    } else {
                        l9fVar.layout(cz6.z(176.0f, i14, i13), 0, i14 - an.M(126.0f), i12 - i13);
                    }
                } else if (childAt == textView) {
                    if (z6) {
                        M = (i11 - textView.getMeasuredWidth()) / 2;
                        int M2 = i4 - an.M(167.0f);
                        textView.setRotation(0.0f);
                        if (p82Var.getVisibility() == 0) {
                            M2 -= an.M(96.0f);
                        }
                        measuredWidth = M2 - i13;
                    } else {
                        M = i14 - an.M(167.0f);
                        measuredWidth = (textView.getMeasuredWidth() / 2) + (i12 / 2);
                        textView.setRotation(-90.0f);
                        if (p82Var.getVisibility() == 0) {
                            M -= an.M(96.0f);
                        }
                    }
                    textView.layout(M, measuredWidth, textView.getMeasuredWidth() + M, textView.getMeasuredHeight() + measuredWidth);
                } else if (childAt == p82Var) {
                    if (z6) {
                        int z7 = cz6.z(88.0f, i12, i13);
                        z3 = false;
                        childAt.layout(0, z7, childAt.getMeasuredWidth(), childAt.getMeasuredHeight() + z7);
                    } else {
                        z3 = false;
                        int M3 = (i + i11) - an.M(88.0f);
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
                    int i18 = i15 & q28.w1;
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
        if (m00Var.T != 0 || (o1Var = m00Var.R) == null) {
            return;
        }
        an.r(o1Var);
        o1Var.run();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        j00 j00Var = this;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        m00 m00Var = j00Var.w;
        Rect rect = m00Var.m0;
        int i4 = m00Var.j0;
        boolean z = (i4 == 0 || (i4 == size && m00Var.k0 == size2)) ? false : true;
        m00Var.j0 = size;
        m00Var.k0 = size2;
        if (z) {
            s42 s42Var = (s42) m00Var;
            s42Var.E3 = 0;
            s42Var.F3 = 0;
            g42 g42Var = s42Var.K1;
            if (g42Var != null) {
                g42Var.S();
            }
            g42 g42Var2 = s42Var.L1;
            if (g42Var2 != null && g42Var2 != s42Var.K1) {
                g42Var2.S();
            }
            s42Var.I();
        }
        j00Var.setMeasuredDimension(size, size2);
        l00 l00Var = m00Var.W;
        int i5 = (size - l00Var.b) - l00Var.d;
        boolean z2 = i5 < size2;
        if (m00Var.d != null) {
            if (m00Var.m()) {
                i3 = (int) Math.min(an.M(500.0f), Math.min(size, size2) * 0.8f);
            } else {
                if (!z2) {
                    i5 = (int) Math.max(i5 * 0.8f, Math.min(an.M(480.0f), i5));
                }
                i3 = i5;
            }
            if (m00Var.g(rect) && rect.width() < size) {
                i3 = Math.min(i3, rect.width());
            }
            m00Var.d.measure(View.MeasureSpec.makeMeasureSpec(i3 + (m00Var.w << 1), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_31));
        }
        int childCount = j00Var.getChildCount();
        int i6 = 0;
        while (i6 < childCount) {
            View childAt = j00Var.getChildAt(i6);
            if (childAt.getVisibility() != 8 && childAt != m00Var.d) {
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = ((s42) m00Var).s1;
                f92 f92Var = chatAttachAlertPhotoLayout.P;
                p82 p82Var = chatAttachAlertPhotoLayout.N;
                yt ytVar = chatAttachAlertPhotoLayout.O;
                boolean z3 = size < size2;
                a92 a92Var = chatAttachAlertPhotoLayout.h0;
                if (childAt == a92Var) {
                    if (chatAttachAlertPhotoLayout.q0 && !chatAttachAlertPhotoLayout.s0) {
                        a92Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                    j00Var.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                } else {
                    me meVar = chatAttachAlertPhotoLayout.y0;
                    if (childAt != meVar) {
                        l9f l9fVar = chatAttachAlertPhotoLayout.A0;
                        if (childAt != l9fVar) {
                            if (childAt == p82Var) {
                                chatAttachAlertPhotoLayout.Y0 = true;
                                if (z3) {
                                    p82Var.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(80.0f), TLObject.FLAG_30));
                                    if (ytVar.o) {
                                        p82Var.setPadding(an.M(8.0f), 0, an.M(8.0f), 0);
                                        ytVar.i1(0);
                                        f92Var.f();
                                    }
                                } else {
                                    p82Var.measure(View.MeasureSpec.makeMeasureSpec(an.M(80.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                                    if (!ytVar.o) {
                                        p82Var.setPadding(0, an.M(8.0f), 0, an.M(8.0f));
                                        ytVar.i1(1);
                                        f92Var.f();
                                    }
                                }
                                chatAttachAlertPhotoLayout.Y0 = false;
                            }
                            j00Var.measureChildWithMargins(childAt, View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), 0, View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30), 0);
                        } else if (z3) {
                            l9fVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30));
                        } else {
                            l9fVar.measure(View.MeasureSpec.makeMeasureSpec(an.M(50.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                        }
                    } else if (z3) {
                        meVar.measure(View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(an.M(126.0f), TLObject.FLAG_30));
                    } else {
                        meVar.measure(View.MeasureSpec.makeMeasureSpec(an.M(126.0f), TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(size2, TLObject.FLAG_30));
                    }
                }
            }
            i6++;
            j00Var = this;
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedFling(View view, float f, float f2, boolean z) {
        return false;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onNestedPreFling(View view, float f, float f2) {
        m00 m00Var = this.w;
        return !m00Var.Q && ((s42) m00Var).O3 && f2 < 0.0f;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedPreScroll(View view, int i, int i2, int[] iArr) {
        g42 g42Var;
        int currentItemTop;
        int max;
        m00 m00Var = this.w;
        if (!m00Var.Q && i2 != 0) {
            s42 s42Var = (s42) m00Var;
            int i3 = 0;
            if (i2 < 0) {
                if (s42Var.O3) {
                    i3 = i2;
                } else if (s42Var.y0(view) && (currentItemTop = (g42Var = s42Var.K1).getCurrentItemTop()) != Integer.MAX_VALUE && (-i2) > (max = Math.max(0, s42Var.o0(g42Var) - currentItemTop))) {
                    s42Var.u0();
                    i3 = i2 + max;
                }
            }
            if (i3 != 0) {
                iArr[1] = i3;
                return;
            }
        }
        if (m00Var.Q || !m00Var.M) {
            return;
        }
        b();
        if (m00Var.d.getTranslationY() <= 0.0f || i2 <= 0) {
            return;
        }
        iArr[1] = i2;
        ((s42) m00Var).c0();
        if (!this.n) {
            this.n = true;
            this.r = m00Var.d.getTranslationY();
        }
        b42 b42Var = m00Var.d;
        b42Var.setTranslationY(Math.max(0.0f, b42Var.getTranslationY() - i2));
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScroll(View view, int i, int i2, int i3, int i4) {
        int i5;
        m00 m00Var = this.w;
        if (m00Var.Q) {
            return;
        }
        if (i4 < 0 && m00Var.d.getTranslationY() == 0.0f) {
            int i6 = -i4;
            s42 s42Var = (s42) m00Var;
            if (s42Var.O3 || s42Var.y0(view)) {
                if (!s42Var.O3) {
                    s42Var.u0();
                }
                i5 = i6;
            } else {
                i5 = 0;
            }
            i4 += Math.max(0, Math.min(i6, i5));
        }
        if (!m00Var.M || this.f) {
            return;
        }
        b();
        if (i4 != 0) {
            ((s42) m00Var).c0();
            if (!this.n) {
                this.n = true;
                this.r = m00Var.d.getTranslationY();
            }
            b42 b42Var = m00Var.d;
            b42Var.setTranslationY(Math.max(0.0f, b42Var.getTranslationY() - i4));
            invalidate();
        }
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onNestedScrollAccepted(View view, View view2, int i) {
        this.a.b = i;
        m00 m00Var = this.w;
        s42 s42Var = (s42) m00Var;
        s42Var.O3 = false;
        this.f = !m00Var.Q && s42Var.y0(view2);
        this.h = false;
        this.n = false;
        if (m00Var.Q || !m00Var.M) {
            return;
        }
        this.h = this.c != null;
        b();
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final boolean onStartNestedScroll(View view, View view2, int i) {
        m00 m00Var = this.w;
        if (m00Var.Q) {
            return false;
        }
        if (!m00Var.M) {
            s42 s42Var = (s42) m00Var;
            if (!s42Var.O3 && !s42Var.y0(view2)) {
                return false;
            }
        }
        return i == 2;
    }

    @Override // android.view.ViewGroup, android.view.ViewParent
    public final void onStopNestedScroll(View view) {
        this.a.b = 0;
        boolean z = this.f;
        m00 m00Var = this.w;
        float f = 0.0f;
        if (z) {
            this.f = false;
            if (!this.h || m00Var.Q || !m00Var.M || m00Var.d.getTranslationY() <= 0.0f) {
                return;
            }
            a();
            return;
        }
        if (m00Var.Q || !m00Var.M) {
            return;
        }
        if (!this.n) {
            if (m00Var.y == null && this.c == null && m00Var.d.getTranslationY() > 0.0f) {
                a();
                return;
            }
            return;
        }
        float translationY = m00Var.d.getTranslationY() - this.r;
        float d1 = an.d1(false, 0.8f);
        VelocityTracker velocityTracker = m00Var.p0;
        if (velocityTracker != null) {
            velocityTracker.computeCurrentVelocity(1000);
            int i = m00Var.q0;
            VelocityTracker velocityTracker2 = m00Var.p0;
            f = i >= 0 ? velocityTracker2.getYVelocity(i) : velocityTracker2.getYVelocity();
        }
        boolean z2 = !m00Var.r0 && f >= ((float) an.M(700.0f)) && translationY >= ((float) an.M(24.0f));
        if (f <= (-an.M(400.0f)) || (translationY < d1 && !z2)) {
            a();
            return;
        }
        boolean z3 = m00Var.N;
        m00Var.N = false;
        m00Var.dismiss();
        m00Var.N = z3;
        if (m00Var.Q) {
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

    @Override // ypd
    public final void updateColors() {
        s42 s42Var = (s42) this.w;
        try {
            s42Var.M();
            s42Var.o1();
            int u0 = fqd.u0(fqd.d5, s42Var.a);
            t7 t7Var = s42Var.z2;
            if (t7Var == null || u0 == s42Var.Y3) {
                return;
            }
            s42Var.Y3 = u0;
            t7Var.setIconColor(u0);
        } catch (Exception e) {
            lk4.g(e, true);
        }
    }

    @Override // ypd
    public final void addColorKeys(HashSet hashSet) {
    }
}
