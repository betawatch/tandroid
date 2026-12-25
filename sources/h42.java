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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class h42 extends j5b {
    public int a0;
    public boolean b0;
    public float c0;
    public final Paint d0;
    public final /* synthetic */ y42 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h42(y42 y42Var, Context context) {
        super(context, null);
        this.e0 = y42Var;
        this.d0 = new Paint();
    }

    @Override // j5b
    public final int J() {
        n00 n00Var = this.e0.W;
        int max = Math.max(0, n00Var.g - n00Var.e);
        int i = max >= cn.M(20.0f) ? max : 0;
        this.f = i;
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        y42 y42Var;
        z6c z6cVar;
        float f;
        z6c z6cVar2;
        int max;
        int measuredHeight;
        int i;
        RectF rectF;
        int i2;
        int i3;
        y42 y42Var2 = this.e0;
        int i4 = y42Var2.w;
        ho0 ho0Var = y42Var2.M1;
        z6c z6cVar3 = y42Var2.a;
        if (y42Var2.K1 != null) {
            p00 p00Var = y42Var2.i3;
            if (p00Var.x) {
                float M = cn.M(1.0f) + p00Var.u;
                y42Var2.e(p00Var.h, -p00Var.c, p00Var.i, M, canvas);
                if (p00Var.v > 0.0f) {
                    int M2 = cn.M(24.0f);
                    float f2 = M2;
                    y42Var2.e(p00Var.h, M, r2 + M2, p00Var.u + f2, canvas);
                    y42Var2.e(r2 - M2, M, p00Var.i, p00Var.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                y42Var2.e(p00Var.h, -p00Var.c, p00Var.i, cn.M(45.0f) + p00Var.e, canvas);
                canvas2 = canvas;
            }
            y42Var = y42Var2;
            float f3 = 1.0f - y42Var.j4;
            c00 c00Var = y42Var.e4;
            p00 p00Var2 = y42Var.i3;
            int measuredWidth = getMeasuredWidth();
            int u0 = d7c.u0(d7c.rj, z6cVar3);
            RectF rectF2 = y42Var.t4 ? y42Var.r4 : null;
            RectF rectF3 = c00Var.e;
            int i5 = c00Var.b;
            f = 0.0f;
            Paint paint = c00Var.d;
            int round = Math.round(p00Var2.u);
            if (rectF2 == null) {
                c00Var.b(canvas2, p00Var2, measuredWidth, round);
                i2 = u0;
                i3 = round;
                i = i5;
                z6cVar = z6cVar3;
                rectF = rectF3;
            } else {
                float v = hd9.v(45.0f, p00Var2.e, i5);
                float f4 = round - i5;
                float f5 = measuredWidth;
                i = i5;
                RectF rectF4 = rectF2;
                z6cVar = z6cVar3;
                rectF = rectF3;
                i2 = u0;
                i3 = round;
                c00Var.c(canvas2, p00Var2, measuredWidth, i3, 0.0f, f4, f5, rectF2.top);
                canvas2 = canvas;
                c00Var.c(canvas2, p00Var2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, v);
                c00Var.c(canvas2, p00Var2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                c00Var.c(canvas2, p00Var2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * p00Var2.v);
            if (alpha > 0) {
                float M3 = cn.M(20.0f) + (i3 - i);
                int M4 = cn.M(36.0f);
                rectF.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, cn.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF, cn.M(2.0f), cn.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            y42Var = y42Var2;
            z6cVar = z6cVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (ho0Var != null && y42Var.K.w > 0) {
            e14 i0 = y42Var.i0();
            n94 emojiView = (i0 == null || !i0.e) ? null : i0.getEmojiView();
            if (emojiView != null && ((!emojiView.isLaidOut() || emojiView.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - y42Var.d0)) < getMeasuredHeight())) {
                canvas2.save();
                ho0Var.setBounds(i4, measuredHeight, getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(ho0Var.m());
                ho0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i6 = y42Var.W.e;
        if (ho0Var == null || i6 <= 0 || cn.T0(i6) <= f) {
            return;
        }
        int i7 = 0;
        while (i7 < 2) {
            e14 e14Var = i7 == 0 ? y42Var.Q1 : y42Var.b2;
            n94 emojiView2 = e14Var != null ? e14Var.getEmojiView() : null;
            if (emojiView2 == null || emojiView2.getVisibility() != 0 || (max = Math.max(getMeasuredHeight() - i6, (int) emojiView2.getY())) >= getMeasuredHeight()) {
                z6cVar2 = z6cVar;
            } else {
                z6cVar2 = z6cVar;
                int q1 = d7c.q1(cn.T0(i6), d7c.u0(d7c.tf, z6cVar2));
                Paint paint2 = this.d0;
                paint2.setColor(q1);
                canvas2.save();
                ho0Var.setBounds(i4, (int) emojiView2.getY(), getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(ho0Var.m());
                canvas.drawRect(i4, max, getMeasuredWidth() - i4, getMeasuredHeight(), paint2);
                canvas.restore();
            }
            i7++;
            canvas2 = canvas;
            z6cVar = z6cVar2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        y42 y42Var = this.e0;
        int i = y42Var.w;
        v3b v3bVar = y42Var.k2;
        p00 p00Var = y42Var.i3;
        ho0 ho0Var = y42Var.M1;
        if (view instanceof m42) {
            if (view.getAlpha() <= 0.0f) {
                return false;
            }
            if (!p00Var.m) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            y42Var.e4.a(canvas, p00Var);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != y42Var.j2 && view != v3bVar) {
            if (!(view instanceof n94) || ho0Var == null) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            ho0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
            canvas.clipPath(ho0Var.m());
            ho0Var.draw(canvas);
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        }
        float alpha = view.getAlpha();
        if (alpha <= 0.0f) {
            return false;
        }
        if (alpha >= 1.0f || view == v3bVar) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(view.getX(), (p00Var.u - y42Var.s) + cn.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
        boolean drawChild3 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        y42 y42Var = this.e0;
        if (!y42Var.K1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && y42Var.i3.b[0] != 0) {
                if (y42Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (y42Var.K1.A()) {
                        y42Var.dismiss();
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
    @Override // j5b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        v32 v32Var;
        y32 y32Var;
        View[] f0;
        int i11 = this.a0;
        int i12 = i3 - i;
        y42 y42Var = this.e0;
        if (i11 != i12) {
            this.a0 = i12;
            r02 r02Var = y42Var.p1;
            if (r02Var != null && !r02Var.x0) {
                r02Var.dismiss();
            }
        }
        int childCount = getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            y42Var.n3.set(i, i2, i3, i4);
            setSystemGestureExclusionRects(y42Var.m3);
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                n00 n00Var = y42Var.W;
                int i14 = n00Var.c;
                int i15 = n00Var.e;
                if (childAt instanceof m42) {
                    m42 m42Var = (m42) childAt;
                    if (m42Var.r) {
                        i14 = 0;
                    }
                    if (m42Var.n) {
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
                int i17 = i16 & v28.w1;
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
                        if (childAt != y42Var.j2 || childAt == y42Var.k2 || childAt == y42Var.h1 || childAt == y42Var.n2) {
                            i10 = 0;
                        }
                        v32Var = y42Var.Q1;
                        if ((v32Var != null || !v32Var.n(childAt)) && ((y32Var = y42Var.b2) == null || !y32Var.n(childAt))) {
                            for (m42 m42Var2 : y42Var.I1) {
                                if (m42Var2 == null || m42Var2.getOwnEmojiPanelView() != childAt) {
                                }
                            }
                            if (childAt == y42Var.J4 && y42Var.k1) {
                                i10 = y42Var.W.c + y42Var.N0();
                            }
                            f0 = y42Var.f0();
                            if (f0 != null) {
                                int length = f0.length;
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= length) {
                                        break;
                                    }
                                    if (f0[i19] == childAt) {
                                        s32 s32Var = y42Var.E2;
                                        u42 u42Var = y42Var.r3;
                                        i10 -= childAt == s32Var ? u42Var.b : u42Var.a;
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                            childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                        }
                        i10 = getMeasuredHeight() - childAt.getMeasuredHeight();
                        f0 = y42Var.f0();
                        if (f0 != null) {
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = ((((i4 - i15) - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != y42Var.j2) {
                    }
                    i10 = 0;
                    v32Var = y42Var.Q1;
                    if (v32Var != null) {
                    }
                    while (r11 < r10) {
                    }
                    if (childAt == y42Var.J4) {
                        i10 = y42Var.W.c + y42Var.N0();
                    }
                    f0 = y42Var.f0();
                    if (f0 != null) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = ((i12 - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = y42Var.w;
                }
                i7 = i5 - i6;
                if (i17 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != y42Var.j2) {
                }
                i10 = 0;
                v32Var = y42Var.Q1;
                if (v32Var != null) {
                }
                while (r11 < r10) {
                }
                if (childAt == y42Var.J4) {
                }
                f0 = y42Var.f0();
                if (f0 != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
        K();
        y42Var.q1(y42Var.K1, 0);
        y42Var.q1(y42Var.L1, 0);
        if (y42Var.y3) {
            y42Var.h1(y42Var.x0());
        }
        if (y42Var.k1) {
            y42Var.l1();
        }
        y42Var.n1(y42Var.d0);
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
        h42 h42Var;
        h42 h42Var2 = this;
        y42 y42Var = h42Var2.e0;
        m42[] m42VarArr = y42Var.I1;
        boolean z2 = y42Var.o1;
        u42 u42Var = y42Var.r3;
        int i6 = y42Var.w;
        int size = h42Var2.getLayoutParams().height > 0 ? h42Var2.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i7 = 1;
        boolean z3 = false;
        if (!z2) {
            h42Var2.b0 = true;
            h42Var2.setPadding(i6, 0, i6, 0);
            h42Var2.b0 = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (i6 << 1);
        h42Var2.b0 = true;
        int min = (int) (size2 / Math.min(4.5f, y42Var.H2.b()));
        if (y42Var.f3 != min) {
            y42Var.f3 = min;
            cn.g3(new xq1(h42Var2, (byte) 23));
        }
        h42Var2.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        h42Var2.setMeasuredDimension(size3, size4);
        y32 y32Var = y42Var.b2;
        v32 v32Var = y42Var.Q1;
        int i8 = size3 - (i6 << 1);
        Object[] objArr = !y42Var.k() && y42Var.K.w == 0 && Math.abs(y42Var.d0 - ((float) y42Var.q0())) < 1.0f;
        if (objArr != false && !v32Var.Q && !v32Var.e && !v32Var.R) {
            h42Var2.b0 = true;
            v32Var.k();
            h42Var2.b0 = false;
        }
        if (objArr != false && !y32Var.Q && !y32Var.e && !y32Var.R) {
            h42Var2.b0 = true;
            y32Var.k();
            h42Var2.b0 = false;
        }
        h42Var2.b0 = true;
        for (m42 m42Var : m42VarArr) {
            if (m42Var != null) {
                m42Var.n();
            }
        }
        h42Var2.b0 = false;
        if (!y42Var.v3 && (h42Var = y42Var.d) != null) {
            y42Var.v3 = true;
            h42Var.post(y42Var.w3);
        }
        int max2 = Math.max(y42Var.W.e, u42Var.c) + (y42Var.J ? y42Var.K1.getOwnEmojiSearchPadding() : 0);
        h42Var2.b0 = true;
        int i9 = 0;
        while (i9 < 2) {
            m42 m42Var2 = i9 == 0 ? y42Var.K1 : y42Var.L1;
            if (m42Var2 == null) {
                z = z3;
            } else {
                int imeMode = m42Var2.getImeMode();
                if (imeMode != i7) {
                    if (imeMode == 2) {
                        i5 = u42Var.d;
                        if (m42Var2.n) {
                            z = false;
                            m42Var2.f = y42Var.W.e;
                            m42Var2.h = 0;
                        } else {
                            m42Var2.f = cn.M(62.0f) + (i5 > 0 ? 0 : max2);
                            if (i5 > 0) {
                                z = false;
                                max = 0;
                            } else {
                                z = false;
                                max = Math.max(0, u42Var.c - y42Var.W.e);
                            }
                            m42Var2.h = max;
                        }
                        m42Var2.M(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (m42Var2.n) {
                    }
                    m42Var2.M(i8, size4 - i5);
                } else {
                    if (y42Var.x0()) {
                        i5 = y42Var.e0;
                        if (i5 < 0) {
                            i5 = y42Var.W.g;
                        }
                        if (m42Var2.n) {
                        }
                        m42Var2.M(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (m42Var2.n) {
                    }
                    m42Var2.M(i8, size4 - i5);
                }
            }
            i9++;
            z3 = z;
            i7 = 1;
        }
        boolean z4 = z3;
        h42Var2.b0 = z4;
        int childCount = h42Var2.getChildCount();
        int i10 = z4 ? 1 : 0;
        while (i10 < childCount) {
            View childAt = h42Var2.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == y42Var.h1 || childAt == y42Var.n2) {
                    i3 = i8;
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    n00 n00Var = y42Var.W;
                    int i11 = n00Var.c;
                    int i12 = n00Var.e;
                    if (childAt instanceof m42) {
                        m42 m42Var3 = (m42) childAt;
                        if (m42Var3.r) {
                            i11 = 0;
                        }
                        if (m42Var3.n) {
                            i12 = 0;
                        }
                        int imeMode2 = m42Var3.getImeMode();
                        if (imeMode2 != 1) {
                            if (imeMode2 == 2) {
                                i4 = u42Var.d;
                                if (i4 > 0) {
                                    i12 = i4;
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        } else {
                            if (y42Var.x0()) {
                                i4 = y42Var.e0;
                                if (i4 < 0) {
                                    i4 = y42Var.W.g;
                                }
                                if (i4 > 0) {
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        }
                    }
                    if ((v32Var == null || !v32Var.n(childAt)) && (y32Var == null || !y32Var.n(childAt))) {
                        int length = m42VarArr.length;
                        int i13 = 0;
                        while (i13 < length) {
                            m42 m42Var4 = m42VarArr[i13];
                            int i14 = length;
                            if (m42Var4 == null || m42Var4.getOwnEmojiPanelView() != childAt) {
                                i13++;
                                length = i14;
                            }
                        }
                        int i15 = i11 + i12;
                        i3 = i8;
                        measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i15);
                    }
                    if (v32Var.n(childAt) || y32Var.n(childAt)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (z2) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                    } else if (!cn.E && !y42Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (y42Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(200.0f), getPaddingTop() + (size4 - y42Var.W.c)), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - y42Var.W.c), TLObject.FLAG_30));
                    }
                }
                i10++;
                h42Var2 = this;
                i8 = i3;
            }
            i3 = i8;
            i10++;
            h42Var2 = this;
            i8 = i3;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        y42 y42Var = this.e0;
        ho0 ho0Var = y42Var.M1;
        if (ho0Var != null) {
            n00 n00Var = y42Var.W;
            ho0Var.u(cn.M(29.0f), cn.M(29.0f), n00Var.i, n00Var.h, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        y42 y42Var = this.e0;
        if (y42Var.K1.v(motionEvent)) {
            return true;
        }
        return !y42Var.Q && super.onTouchEvent(motionEvent);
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
        y42 y42Var = this.e0;
        s32 s32Var = y42Var.E2;
        p00 p00Var = y42Var.i3;
        byte b = y42Var.H;
        if (b == 0) {
            this.c0 = f;
        }
        if (b == 1) {
            p00Var.t = Math.max(0.0f, -f);
        } else if (y42Var.X3 == null) {
            p00Var.t = 0.0f;
        }
        if (y42Var.H == 1) {
            m42 m42Var = y42Var.K1;
            if (f < 0.0f) {
                m42Var.setTranslationY(f);
                s32Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                m42Var.setTranslationY(0.0f);
                s32Var.setTranslationY(((f / this.c0) * s32Var.getMeasuredHeight()) + (-f));
            }
            y42Var.d.invalidate();
        }
        super.setTranslationY(f + y42Var.H1);
        if (y42Var.H != 1) {
            y42Var.K1.u();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
