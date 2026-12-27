// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class c42 extends b6b {
    public int a0;
    public boolean b0;
    public float c0;
    public final Paint d0;
    public final /* synthetic */ t42 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c42(t42 t42Var, Context context) {
        super(context, null);
        this.e0 = t42Var;
        this.d0 = new Paint();
    }

    @Override // b6b
    public final int J() {
        l00 l00Var = this.e0.W;
        int max = Math.max(0, l00Var.g - l00Var.e);
        int i = max >= an.M(20.0f) ? max : 0;
        this.f = i;
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        t42 t42Var;
        krd krdVar;
        float f;
        krd krdVar2;
        int max;
        int measuredHeight;
        int i;
        RectF rectF;
        int i2;
        int i3;
        t42 t42Var2 = this.e0;
        int i4 = t42Var2.w;
        eo0 eo0Var = t42Var2.M1;
        krd krdVar3 = t42Var2.a;
        if (t42Var2.K1 != null) {
            n00 n00Var = t42Var2.i3;
            if (n00Var.x) {
                float M = an.M(1.0f) + n00Var.u;
                t42Var2.e(n00Var.h, -n00Var.c, n00Var.i, M, canvas);
                if (n00Var.v > 0.0f) {
                    int M2 = an.M(24.0f);
                    float f2 = M2;
                    t42Var2.e(n00Var.h, M, r2 + M2, n00Var.u + f2, canvas);
                    t42Var2.e(r2 - M2, M, n00Var.i, n00Var.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                t42Var2.e(n00Var.h, -n00Var.c, n00Var.i, an.M(45.0f) + n00Var.e, canvas);
                canvas2 = canvas;
            }
            t42Var = t42Var2;
            float f3 = 1.0f - t42Var.j4;
            a00 a00Var = t42Var.e4;
            n00 n00Var2 = t42Var.i3;
            int measuredWidth = getMeasuredWidth();
            int u0 = ord.u0(ord.rj, krdVar3);
            RectF rectF2 = t42Var.t4 ? t42Var.r4 : null;
            RectF rectF3 = a00Var.e;
            int i5 = a00Var.b;
            f = 0.0f;
            Paint paint = a00Var.d;
            int round = Math.round(n00Var2.u);
            if (rectF2 == null) {
                a00Var.b(canvas2, n00Var2, measuredWidth, round);
                i2 = u0;
                i3 = round;
                i = i5;
                krdVar = krdVar3;
                rectF = rectF3;
            } else {
                float v = de9.v(45.0f, n00Var2.e, i5);
                float f4 = round - i5;
                float f5 = measuredWidth;
                i = i5;
                RectF rectF4 = rectF2;
                krdVar = krdVar3;
                rectF = rectF3;
                i2 = u0;
                i3 = round;
                a00Var.c(canvas2, n00Var2, measuredWidth, i3, 0.0f, f4, f5, rectF2.top);
                canvas2 = canvas;
                a00Var.c(canvas2, n00Var2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, v);
                a00Var.c(canvas2, n00Var2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                a00Var.c(canvas2, n00Var2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * n00Var2.v);
            if (alpha > 0) {
                float M3 = an.M(20.0f) + (i3 - i);
                int M4 = an.M(36.0f);
                rectF.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, an.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF, an.M(2.0f), an.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            t42Var = t42Var2;
            krdVar = krdVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (eo0Var != null && t42Var.K.w > 0) {
            b14 j0 = t42Var.j0();
            j94 emojiView = (j0 == null || !j0.e) ? null : j0.getEmojiView();
            if (emojiView != null && ((!emojiView.isLaidOut() || emojiView.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - t42Var.d0)) < getMeasuredHeight())) {
                canvas2.save();
                eo0Var.setBounds(i4, measuredHeight, getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(eo0Var.m());
                eo0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i6 = t42Var.W.e;
        if (eo0Var == null || i6 <= 0 || an.T0(i6) <= f) {
            return;
        }
        int i7 = 0;
        while (i7 < 2) {
            b14 b14Var = i7 == 0 ? t42Var.Q1 : t42Var.b2;
            j94 emojiView2 = b14Var != null ? b14Var.getEmojiView() : null;
            if (emojiView2 == null || emojiView2.getVisibility() != 0 || (max = Math.max(getMeasuredHeight() - i6, (int) emojiView2.getY())) >= getMeasuredHeight()) {
                krdVar2 = krdVar;
            } else {
                krdVar2 = krdVar;
                int q1 = ord.q1(an.T0(i6), ord.u0(ord.tf, krdVar2));
                Paint paint2 = this.d0;
                paint2.setColor(q1);
                canvas2.save();
                eo0Var.setBounds(i4, (int) emojiView2.getY(), getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(eo0Var.m());
                canvas.drawRect(i4, max, getMeasuredWidth() - i4, getMeasuredHeight(), paint2);
                canvas.restore();
            }
            i7++;
            canvas2 = canvas;
            krdVar = krdVar2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        t42 t42Var = this.e0;
        int i = t42Var.w;
        n4b n4bVar = t42Var.k2;
        n00 n00Var = t42Var.i3;
        eo0 eo0Var = t42Var.M1;
        if (view instanceof h42) {
            if (view.getAlpha() <= 0.0f) {
                return false;
            }
            if (!n00Var.m) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            t42Var.e4.a(canvas, n00Var);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != t42Var.j2 && view != n4bVar) {
            if (!(view instanceof j94) || eo0Var == null) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            eo0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
            canvas.clipPath(eo0Var.m());
            eo0Var.draw(canvas);
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        }
        float alpha = view.getAlpha();
        if (alpha <= 0.0f) {
            return false;
        }
        if (alpha >= 1.0f || view == n4bVar) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(view.getX(), (n00Var.u - t42Var.s) + an.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
        boolean drawChild3 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        t42 t42Var = this.e0;
        if (!t42Var.K1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && t42Var.i3.b[0] != 0) {
                if (t42Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (t42Var.K1.z()) {
                        t42Var.dismiss();
                    }
                }
            }
            return super.onInterceptTouchEvent(motionEvent);
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x00b4  */
    @Override // b6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        int i5;
        int i6;
        int i7;
        int i8;
        int i9;
        int i10;
        q32 q32Var;
        t32 t32Var;
        View[] g0;
        int i11 = this.a0;
        int i12 = i3 - i;
        t42 t42Var = this.e0;
        if (i11 != i12) {
            this.a0 = i12;
            m02 m02Var = t42Var.p1;
            if (m02Var != null && !m02Var.x0) {
                m02Var.dismiss();
            }
        }
        int childCount = getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            t42Var.n3.set(i, i2, i3, i4);
            setSystemGestureExclusionRects(t42Var.m3);
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                l00 l00Var = t42Var.W;
                int i14 = l00Var.c;
                int i15 = l00Var.e;
                if (childAt instanceof h42) {
                    h42 h42Var = (h42) childAt;
                    if (h42Var.r) {
                        i14 = 0;
                    }
                    if (h42Var.n) {
                        i15 = 0;
                    }
                }
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight = childAt.getMeasuredHeight();
                int i16 = layoutParams.gravity;
                if (i16 == -1) {
                    i16 = 51;
                }
                int i17 = i16 & e38.w1;
                int i18 = i16 & 7;
                if (i18 == 1) {
                    i5 = ((i12 - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i18 != 5) {
                    i7 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i17 == 16) {
                        if (i17 == 48) {
                            i10 = layoutParams.topMargin + i14;
                        } else if (i17 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = ((i4 - i15) - i2) - measuredHeight;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != t42Var.j2 || childAt == t42Var.k2 || childAt == t42Var.h1 || childAt == t42Var.n2) {
                            i10 = 0;
                        }
                        q32Var = t42Var.Q1;
                        if ((q32Var != null || !q32Var.n(childAt)) && ((t32Var = t42Var.b2) == null || !t32Var.n(childAt))) {
                            for (h42 h42Var2 : t42Var.I1) {
                                if (h42Var2 == null || h42Var2.getOwnEmojiPanelView() != childAt) {
                                }
                            }
                            if (childAt == t42Var.J4 && t42Var.k1) {
                                i10 = t42Var.W.c + t42Var.N0();
                            }
                            g0 = t42Var.g0();
                            if (g0 != null) {
                                int length = g0.length;
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= length) {
                                        break;
                                    }
                                    if (g0[i19] == childAt) {
                                        n32 n32Var = t42Var.E2;
                                        p42 p42Var = t42Var.r3;
                                        i10 -= childAt == n32Var ? p42Var.b : p42Var.a;
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                            childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                        }
                        i10 = getMeasuredHeight() - childAt.getMeasuredHeight();
                        g0 = t42Var.g0();
                        if (g0 != null) {
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = ((((i4 - i15) - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != t42Var.j2) {
                    }
                    i10 = 0;
                    q32Var = t42Var.Q1;
                    if (q32Var != null) {
                    }
                    while (r11 < r10) {
                    }
                    if (childAt == t42Var.J4) {
                        i10 = t42Var.W.c + t42Var.N0();
                    }
                    g0 = t42Var.g0();
                    if (g0 != null) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = ((i12 - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = t42Var.w;
                }
                i7 = i5 - i6;
                if (i17 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != t42Var.j2) {
                }
                i10 = 0;
                q32Var = t42Var.Q1;
                if (q32Var != null) {
                }
                while (r11 < r10) {
                }
                if (childAt == t42Var.J4) {
                }
                g0 = t42Var.g0();
                if (g0 != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
        K();
        t42Var.q1(t42Var.K1, 0);
        t42Var.q1(t42Var.L1, 0);
        if (t42Var.y3) {
            t42Var.h1(t42Var.x0());
        }
        if (t42Var.k1) {
            t42Var.l1();
        }
        t42Var.n1(t42Var.d0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01ac  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0143  */
    @Override // android.widget.FrameLayout, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onMeasure(int i, int i2) {
        int i3;
        int i4;
        int i5;
        boolean z;
        int max;
        c42 c42Var;
        c42 c42Var2 = this;
        t42 t42Var = c42Var2.e0;
        h42[] h42VarArr = t42Var.I1;
        boolean z2 = t42Var.o1;
        p42 p42Var = t42Var.r3;
        int i6 = t42Var.w;
        int size = c42Var2.getLayoutParams().height > 0 ? c42Var2.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i7 = 1;
        boolean z3 = false;
        if (!z2) {
            c42Var2.b0 = true;
            c42Var2.setPadding(i6, 0, i6, 0);
            c42Var2.b0 = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (i6 << 1);
        c42Var2.b0 = true;
        int min = (int) (size2 / Math.min(4.5f, t42Var.H2.b()));
        if (t42Var.f3 != min) {
            t42Var.f3 = min;
            an.h3(new tq1(c42Var2, (byte) 23));
        }
        c42Var2.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        c42Var2.setMeasuredDimension(size3, size4);
        t32 t32Var = t42Var.b2;
        q32 q32Var = t42Var.Q1;
        int i8 = size3 - (i6 << 1);
        Object[] objArr = !t42Var.k() && t42Var.K.w == 0 && Math.abs(t42Var.d0 - ((float) t42Var.r0())) < 1.0f;
        if (objArr != false && !q32Var.Q && !q32Var.e && !q32Var.R) {
            c42Var2.b0 = true;
            q32Var.k();
            c42Var2.b0 = false;
        }
        if (objArr != false && !t32Var.Q && !t32Var.e && !t32Var.R) {
            c42Var2.b0 = true;
            t32Var.k();
            c42Var2.b0 = false;
        }
        c42Var2.b0 = true;
        for (h42 h42Var : h42VarArr) {
            if (h42Var != null) {
                h42Var.n();
            }
        }
        c42Var2.b0 = false;
        if (!t42Var.v3 && (c42Var = t42Var.d) != null) {
            t42Var.v3 = true;
            c42Var.post(t42Var.w3);
        }
        int max2 = Math.max(t42Var.W.e, p42Var.c) + (t42Var.J ? t42Var.K1.getOwnEmojiSearchPadding() : 0);
        c42Var2.b0 = true;
        int i9 = 0;
        while (i9 < 2) {
            h42 h42Var2 = i9 == 0 ? t42Var.K1 : t42Var.L1;
            if (h42Var2 == null) {
                z = z3;
            } else {
                int imeMode = h42Var2.getImeMode();
                if (imeMode != i7) {
                    if (imeMode == 2) {
                        i5 = p42Var.d;
                        if (h42Var2.n) {
                            z = false;
                            h42Var2.f = t42Var.W.e;
                            h42Var2.h = 0;
                        } else {
                            h42Var2.f = an.M(62.0f) + (i5 > 0 ? 0 : max2);
                            if (i5 > 0) {
                                z = false;
                                max = 0;
                            } else {
                                z = false;
                                max = Math.max(0, p42Var.c - t42Var.W.e);
                            }
                            h42Var2.h = max;
                        }
                        h42Var2.L(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (h42Var2.n) {
                    }
                    h42Var2.L(i8, size4 - i5);
                } else {
                    if (t42Var.x0()) {
                        i5 = t42Var.e0;
                        if (i5 < 0) {
                            i5 = t42Var.W.g;
                        }
                        if (h42Var2.n) {
                        }
                        h42Var2.L(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (h42Var2.n) {
                    }
                    h42Var2.L(i8, size4 - i5);
                }
            }
            i9++;
            z3 = z;
            i7 = 1;
        }
        boolean z4 = z3;
        c42Var2.b0 = z4;
        int childCount = c42Var2.getChildCount();
        int i10 = z4 ? 1 : 0;
        while (i10 < childCount) {
            View childAt = c42Var2.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == t42Var.h1 || childAt == t42Var.n2) {
                    i3 = i8;
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    l00 l00Var = t42Var.W;
                    int i11 = l00Var.c;
                    int i12 = l00Var.e;
                    if (childAt instanceof h42) {
                        h42 h42Var3 = (h42) childAt;
                        if (h42Var3.r) {
                            i11 = 0;
                        }
                        if (h42Var3.n) {
                            i12 = 0;
                        }
                        int imeMode2 = h42Var3.getImeMode();
                        if (imeMode2 != 1) {
                            if (imeMode2 == 2) {
                                i4 = p42Var.d;
                                if (i4 > 0) {
                                    i12 = i4;
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        } else {
                            if (t42Var.x0()) {
                                i4 = t42Var.e0;
                                if (i4 < 0) {
                                    i4 = t42Var.W.g;
                                }
                                if (i4 > 0) {
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        }
                    }
                    if ((q32Var == null || !q32Var.n(childAt)) && (t32Var == null || !t32Var.n(childAt))) {
                        int length = h42VarArr.length;
                        int i13 = 0;
                        while (i13 < length) {
                            h42 h42Var4 = h42VarArr[i13];
                            int i14 = length;
                            if (h42Var4 == null || h42Var4.getOwnEmojiPanelView() != childAt) {
                                i13++;
                                length = i14;
                            }
                        }
                        int i15 = i11 + i12;
                        i3 = i8;
                        measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i15);
                    }
                    if (q32Var.n(childAt) || t32Var.n(childAt)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (z2) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                    } else if (!an.E && !t42Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (t42Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(an.M(200.0f), getPaddingTop() + (size4 - t42Var.W.c)), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - t42Var.W.c), TLObject.FLAG_30));
                    }
                }
                i10++;
                c42Var2 = this;
                i8 = i3;
            }
            i3 = i8;
            i10++;
            c42Var2 = this;
            i8 = i3;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        t42 t42Var = this.e0;
        eo0 eo0Var = t42Var.M1;
        if (eo0Var != null) {
            l00 l00Var = t42Var.W;
            eo0Var.u(an.M(29.0f), an.M(29.0f), l00Var.i, l00Var.h, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        t42 t42Var = this.e0;
        if (t42Var.K1.v(motionEvent)) {
            return true;
        }
        return !t42Var.Q && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.b0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        t42 t42Var = this.e0;
        n32 n32Var = t42Var.E2;
        n00 n00Var = t42Var.i3;
        byte b = t42Var.H;
        if (b == 0) {
            this.c0 = f;
        }
        if (b == 1) {
            n00Var.t = Math.max(0.0f, -f);
        } else if (t42Var.X3 == null) {
            n00Var.t = 0.0f;
        }
        if (t42Var.H == 1) {
            h42 h42Var = t42Var.K1;
            if (f < 0.0f) {
                h42Var.setTranslationY(f);
                n32Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                h42Var.setTranslationY(0.0f);
                n32Var.setTranslationY(((f / this.c0) * n32Var.getMeasuredHeight()) + (-f));
            }
            t42Var.d.invalidate();
        }
        super.setTranslationY(f + t42Var.H1);
        if (t42Var.H != 1) {
            t42Var.K1.u();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
