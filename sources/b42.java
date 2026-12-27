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

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class b42 extends c5b {
    public int a0;
    public boolean b0;
    public float c0;
    public final Paint d0;
    public final /* synthetic */ s42 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b42(s42 s42Var, Context context) {
        super(context, null);
        this.e0 = s42Var;
        this.d0 = new Paint();
    }

    @Override // c5b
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
        s42 s42Var;
        bqd bqdVar;
        float f;
        bqd bqdVar2;
        int max;
        int measuredHeight;
        int i;
        RectF rectF;
        int i2;
        int i3;
        s42 s42Var2 = this.e0;
        int i4 = s42Var2.w;
        eo0 eo0Var = s42Var2.M1;
        bqd bqdVar3 = s42Var2.a;
        if (s42Var2.K1 != null) {
            n00 n00Var = s42Var2.i3;
            if (n00Var.x) {
                float M = an.M(1.0f) + n00Var.u;
                s42Var2.e(n00Var.h, -n00Var.c, n00Var.i, M, canvas);
                if (n00Var.v > 0.0f) {
                    int M2 = an.M(24.0f);
                    float f2 = M2;
                    s42Var2.e(n00Var.h, M, r2 + M2, n00Var.u + f2, canvas);
                    s42Var2.e(r2 - M2, M, n00Var.i, n00Var.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                s42Var2.e(n00Var.h, -n00Var.c, n00Var.i, an.M(45.0f) + n00Var.e, canvas);
                canvas2 = canvas;
            }
            s42Var = s42Var2;
            float f3 = 1.0f - s42Var.j4;
            a00 a00Var = s42Var.e4;
            n00 n00Var2 = s42Var.i3;
            int measuredWidth = getMeasuredWidth();
            int u0 = fqd.u0(fqd.rj, bqdVar3);
            RectF rectF2 = s42Var.t4 ? s42Var.r4 : null;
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
                bqdVar = bqdVar3;
                rectF = rectF3;
            } else {
                float v = dd9.v(45.0f, n00Var2.e, i5);
                float f4 = round - i5;
                float f5 = measuredWidth;
                i = i5;
                RectF rectF4 = rectF2;
                bqdVar = bqdVar3;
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
            s42Var = s42Var2;
            bqdVar = bqdVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (eo0Var != null && s42Var.K.w > 0) {
            a14 j0 = s42Var.j0();
            i94 emojiView = (j0 == null || !j0.e) ? null : j0.getEmojiView();
            if (emojiView != null && ((!emojiView.isLaidOut() || emojiView.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - s42Var.d0)) < getMeasuredHeight())) {
                canvas2.save();
                eo0Var.setBounds(i4, measuredHeight, getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(eo0Var.m());
                eo0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i6 = s42Var.W.e;
        if (eo0Var == null || i6 <= 0 || an.T0(i6) <= f) {
            return;
        }
        int i7 = 0;
        while (i7 < 2) {
            a14 a14Var = i7 == 0 ? s42Var.Q1 : s42Var.b2;
            i94 emojiView2 = a14Var != null ? a14Var.getEmojiView() : null;
            if (emojiView2 == null || emojiView2.getVisibility() != 0 || (max = Math.max(getMeasuredHeight() - i6, (int) emojiView2.getY())) >= getMeasuredHeight()) {
                bqdVar2 = bqdVar;
            } else {
                bqdVar2 = bqdVar;
                int q1 = fqd.q1(an.T0(i6), fqd.u0(fqd.tf, bqdVar2));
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
            bqdVar = bqdVar2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        s42 s42Var = this.e0;
        int i = s42Var.w;
        o3b o3bVar = s42Var.k2;
        n00 n00Var = s42Var.i3;
        eo0 eo0Var = s42Var.M1;
        if (view instanceof g42) {
            if (view.getAlpha() <= 0.0f) {
                return false;
            }
            if (!n00Var.m) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            s42Var.e4.a(canvas, n00Var);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != s42Var.j2 && view != o3bVar) {
            if (!(view instanceof i94) || eo0Var == null) {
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
        if (alpha >= 1.0f || view == o3bVar) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(view.getX(), (n00Var.u - s42Var.s) + an.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
        boolean drawChild3 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s42 s42Var = this.e0;
        if (!s42Var.K1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && s42Var.i3.b[0] != 0) {
                if (s42Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (s42Var.K1.z()) {
                        s42Var.dismiss();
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
    @Override // c5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        p32 p32Var;
        s32 s32Var;
        View[] g0;
        int i11 = this.a0;
        int i12 = i3 - i;
        s42 s42Var = this.e0;
        if (i11 != i12) {
            this.a0 = i12;
            l02 l02Var = s42Var.p1;
            if (l02Var != null && !l02Var.x0) {
                l02Var.dismiss();
            }
        }
        int childCount = getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            s42Var.n3.set(i, i2, i3, i4);
            setSystemGestureExclusionRects(s42Var.m3);
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                l00 l00Var = s42Var.W;
                int i14 = l00Var.c;
                int i15 = l00Var.e;
                if (childAt instanceof g42) {
                    g42 g42Var = (g42) childAt;
                    if (g42Var.r) {
                        i14 = 0;
                    }
                    if (g42Var.n) {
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
                int i17 = i16 & q28.w1;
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
                        if (childAt != s42Var.j2 || childAt == s42Var.k2 || childAt == s42Var.h1 || childAt == s42Var.n2) {
                            i10 = 0;
                        }
                        p32Var = s42Var.Q1;
                        if ((p32Var != null || !p32Var.n(childAt)) && ((s32Var = s42Var.b2) == null || !s32Var.n(childAt))) {
                            for (g42 g42Var2 : s42Var.I1) {
                                if (g42Var2 == null || g42Var2.getOwnEmojiPanelView() != childAt) {
                                }
                            }
                            if (childAt == s42Var.J4 && s42Var.k1) {
                                i10 = s42Var.W.c + s42Var.N0();
                            }
                            g0 = s42Var.g0();
                            if (g0 != null) {
                                int length = g0.length;
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= length) {
                                        break;
                                    }
                                    if (g0[i19] == childAt) {
                                        m32 m32Var = s42Var.E2;
                                        o42 o42Var = s42Var.r3;
                                        i10 -= childAt == m32Var ? o42Var.b : o42Var.a;
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                            childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                        }
                        i10 = getMeasuredHeight() - childAt.getMeasuredHeight();
                        g0 = s42Var.g0();
                        if (g0 != null) {
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = ((((i4 - i15) - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != s42Var.j2) {
                    }
                    i10 = 0;
                    p32Var = s42Var.Q1;
                    if (p32Var != null) {
                    }
                    while (r11 < r10) {
                    }
                    if (childAt == s42Var.J4) {
                        i10 = s42Var.W.c + s42Var.N0();
                    }
                    g0 = s42Var.g0();
                    if (g0 != null) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = ((i12 - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = s42Var.w;
                }
                i7 = i5 - i6;
                if (i17 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != s42Var.j2) {
                }
                i10 = 0;
                p32Var = s42Var.Q1;
                if (p32Var != null) {
                }
                while (r11 < r10) {
                }
                if (childAt == s42Var.J4) {
                }
                g0 = s42Var.g0();
                if (g0 != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
        K();
        s42Var.q1(s42Var.K1, 0);
        s42Var.q1(s42Var.L1, 0);
        if (s42Var.y3) {
            s42Var.h1(s42Var.x0());
        }
        if (s42Var.k1) {
            s42Var.l1();
        }
        s42Var.n1(s42Var.d0);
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
        b42 b42Var;
        b42 b42Var2 = this;
        s42 s42Var = b42Var2.e0;
        g42[] g42VarArr = s42Var.I1;
        boolean z2 = s42Var.o1;
        o42 o42Var = s42Var.r3;
        int i6 = s42Var.w;
        int size = b42Var2.getLayoutParams().height > 0 ? b42Var2.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i7 = 1;
        boolean z3 = false;
        if (!z2) {
            b42Var2.b0 = true;
            b42Var2.setPadding(i6, 0, i6, 0);
            b42Var2.b0 = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (i6 << 1);
        b42Var2.b0 = true;
        int min = (int) (size2 / Math.min(4.5f, s42Var.H2.b()));
        if (s42Var.f3 != min) {
            s42Var.f3 = min;
            an.h3(new sq1(b42Var2, (byte) 23));
        }
        b42Var2.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        b42Var2.setMeasuredDimension(size3, size4);
        s32 s32Var = s42Var.b2;
        p32 p32Var = s42Var.Q1;
        int i8 = size3 - (i6 << 1);
        Object[] objArr = !s42Var.k() && s42Var.K.w == 0 && Math.abs(s42Var.d0 - ((float) s42Var.r0())) < 1.0f;
        if (objArr != false && !p32Var.Q && !p32Var.e && !p32Var.R) {
            b42Var2.b0 = true;
            p32Var.k();
            b42Var2.b0 = false;
        }
        if (objArr != false && !s32Var.Q && !s32Var.e && !s32Var.R) {
            b42Var2.b0 = true;
            s32Var.k();
            b42Var2.b0 = false;
        }
        b42Var2.b0 = true;
        for (g42 g42Var : g42VarArr) {
            if (g42Var != null) {
                g42Var.n();
            }
        }
        b42Var2.b0 = false;
        if (!s42Var.v3 && (b42Var = s42Var.d) != null) {
            s42Var.v3 = true;
            b42Var.post(s42Var.w3);
        }
        int max2 = Math.max(s42Var.W.e, o42Var.c) + (s42Var.J ? s42Var.K1.getOwnEmojiSearchPadding() : 0);
        b42Var2.b0 = true;
        int i9 = 0;
        while (i9 < 2) {
            g42 g42Var2 = i9 == 0 ? s42Var.K1 : s42Var.L1;
            if (g42Var2 == null) {
                z = z3;
            } else {
                int imeMode = g42Var2.getImeMode();
                if (imeMode != i7) {
                    if (imeMode == 2) {
                        i5 = o42Var.d;
                        if (g42Var2.n) {
                            z = false;
                            g42Var2.f = s42Var.W.e;
                            g42Var2.h = 0;
                        } else {
                            g42Var2.f = an.M(62.0f) + (i5 > 0 ? 0 : max2);
                            if (i5 > 0) {
                                z = false;
                                max = 0;
                            } else {
                                z = false;
                                max = Math.max(0, o42Var.c - s42Var.W.e);
                            }
                            g42Var2.h = max;
                        }
                        g42Var2.L(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (g42Var2.n) {
                    }
                    g42Var2.L(i8, size4 - i5);
                } else {
                    if (s42Var.x0()) {
                        i5 = s42Var.e0;
                        if (i5 < 0) {
                            i5 = s42Var.W.g;
                        }
                        if (g42Var2.n) {
                        }
                        g42Var2.L(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (g42Var2.n) {
                    }
                    g42Var2.L(i8, size4 - i5);
                }
            }
            i9++;
            z3 = z;
            i7 = 1;
        }
        boolean z4 = z3;
        b42Var2.b0 = z4;
        int childCount = b42Var2.getChildCount();
        int i10 = z4 ? 1 : 0;
        while (i10 < childCount) {
            View childAt = b42Var2.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == s42Var.h1 || childAt == s42Var.n2) {
                    i3 = i8;
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    l00 l00Var = s42Var.W;
                    int i11 = l00Var.c;
                    int i12 = l00Var.e;
                    if (childAt instanceof g42) {
                        g42 g42Var3 = (g42) childAt;
                        if (g42Var3.r) {
                            i11 = 0;
                        }
                        if (g42Var3.n) {
                            i12 = 0;
                        }
                        int imeMode2 = g42Var3.getImeMode();
                        if (imeMode2 != 1) {
                            if (imeMode2 == 2) {
                                i4 = o42Var.d;
                                if (i4 > 0) {
                                    i12 = i4;
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        } else {
                            if (s42Var.x0()) {
                                i4 = s42Var.e0;
                                if (i4 < 0) {
                                    i4 = s42Var.W.g;
                                }
                                if (i4 > 0) {
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        }
                    }
                    if ((p32Var == null || !p32Var.n(childAt)) && (s32Var == null || !s32Var.n(childAt))) {
                        int length = g42VarArr.length;
                        int i13 = 0;
                        while (i13 < length) {
                            g42 g42Var4 = g42VarArr[i13];
                            int i14 = length;
                            if (g42Var4 == null || g42Var4.getOwnEmojiPanelView() != childAt) {
                                i13++;
                                length = i14;
                            }
                        }
                        int i15 = i11 + i12;
                        i3 = i8;
                        measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i15);
                    }
                    if (p32Var.n(childAt) || s32Var.n(childAt)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (z2) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                    } else if (!an.E && !s42Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (s42Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(an.M(200.0f), getPaddingTop() + (size4 - s42Var.W.c)), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - s42Var.W.c), TLObject.FLAG_30));
                    }
                }
                i10++;
                b42Var2 = this;
                i8 = i3;
            }
            i3 = i8;
            i10++;
            b42Var2 = this;
            i8 = i3;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        s42 s42Var = this.e0;
        eo0 eo0Var = s42Var.M1;
        if (eo0Var != null) {
            l00 l00Var = s42Var.W;
            eo0Var.u(an.M(29.0f), an.M(29.0f), l00Var.i, l00Var.h, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s42 s42Var = this.e0;
        if (s42Var.K1.v(motionEvent)) {
            return true;
        }
        return !s42Var.Q && super.onTouchEvent(motionEvent);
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
        s42 s42Var = this.e0;
        m32 m32Var = s42Var.E2;
        n00 n00Var = s42Var.i3;
        byte b = s42Var.H;
        if (b == 0) {
            this.c0 = f;
        }
        if (b == 1) {
            n00Var.t = Math.max(0.0f, -f);
        } else if (s42Var.X3 == null) {
            n00Var.t = 0.0f;
        }
        if (s42Var.H == 1) {
            g42 g42Var = s42Var.K1;
            if (f < 0.0f) {
                g42Var.setTranslationY(f);
                m32Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                g42Var.setTranslationY(0.0f);
                m32Var.setTranslationY(((f / this.c0) * m32Var.getMeasuredHeight()) + (-f));
            }
            s42Var.d.invalidate();
        }
        super.setTranslationY(f + s42Var.H1);
        if (s42Var.H != 1) {
            s42Var.K1.u();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
