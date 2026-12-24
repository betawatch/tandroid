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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final class j42 extends i6b {
    public int a0;
    public boolean b0;
    public float c0;
    public final Paint d0;
    public final /* synthetic */ a52 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j42(a52 a52Var, Context context) {
        super(context, null);
        this.e0 = a52Var;
        this.d0 = new Paint();
    }

    @Override // i6b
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
        a52 a52Var;
        h8c h8cVar;
        float f;
        h8c h8cVar2;
        int max;
        int measuredHeight;
        int i;
        RectF rectF;
        int i2;
        int i3;
        a52 a52Var2 = this.e0;
        int i4 = a52Var2.w;
        io0 io0Var = a52Var2.M1;
        h8c h8cVar3 = a52Var2.a;
        if (a52Var2.K1 != null) {
            p00 p00Var = a52Var2.i3;
            if (p00Var.x) {
                float M = cn.M(1.0f) + p00Var.u;
                a52Var2.e(p00Var.h, -p00Var.c, p00Var.i, M, canvas);
                if (p00Var.v > 0.0f) {
                    int M2 = cn.M(24.0f);
                    float f2 = M2;
                    a52Var2.e(p00Var.h, M, r2 + M2, p00Var.u + f2, canvas);
                    a52Var2.e(r2 - M2, M, p00Var.i, p00Var.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                a52Var2.e(p00Var.h, -p00Var.c, p00Var.i, cn.M(45.0f) + p00Var.e, canvas);
                canvas2 = canvas;
            }
            a52Var = a52Var2;
            float f3 = 1.0f - a52Var.j4;
            c00 c00Var = a52Var.e4;
            p00 p00Var2 = a52Var.i3;
            int measuredWidth = getMeasuredWidth();
            int u0 = l8c.u0(l8c.rj, h8cVar3);
            RectF rectF2 = a52Var.t4 ? a52Var.r4 : null;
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
                h8cVar = h8cVar3;
                rectF = rectF3;
            } else {
                float w = dg9.w(45.0f, p00Var2.e, i5);
                float f4 = round - i5;
                float f5 = measuredWidth;
                i = i5;
                RectF rectF4 = rectF2;
                h8cVar = h8cVar3;
                rectF = rectF3;
                i2 = u0;
                i3 = round;
                c00Var.c(canvas2, p00Var2, measuredWidth, i3, 0.0f, f4, f5, rectF2.top);
                canvas2 = canvas;
                c00Var.c(canvas2, p00Var2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, w);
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
            a52Var = a52Var2;
            h8cVar = h8cVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (io0Var != null && a52Var.K.w > 0) {
            g14 i0 = a52Var.i0();
            p94 emojiView = (i0 == null || !i0.e) ? null : i0.getEmojiView();
            if (emojiView != null && ((!emojiView.isLaidOut() || emojiView.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - a52Var.d0)) < getMeasuredHeight())) {
                canvas2.save();
                io0Var.setBounds(i4, measuredHeight, getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(io0Var.m());
                io0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i6 = a52Var.W.e;
        if (io0Var == null || i6 <= 0 || cn.T0(i6) <= f) {
            return;
        }
        int i7 = 0;
        while (i7 < 2) {
            g14 g14Var = i7 == 0 ? a52Var.Q1 : a52Var.b2;
            p94 emojiView2 = g14Var != null ? g14Var.getEmojiView() : null;
            if (emojiView2 == null || emojiView2.getVisibility() != 0 || (max = Math.max(getMeasuredHeight() - i6, (int) emojiView2.getY())) >= getMeasuredHeight()) {
                h8cVar2 = h8cVar;
            } else {
                h8cVar2 = h8cVar;
                int q1 = l8c.q1(cn.T0(i6), l8c.u0(l8c.tf, h8cVar2));
                Paint paint2 = this.d0;
                paint2.setColor(q1);
                canvas2.save();
                io0Var.setBounds(i4, (int) emojiView2.getY(), getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(io0Var.m());
                canvas.drawRect(i4, max, getMeasuredWidth() - i4, getMeasuredHeight(), paint2);
                canvas.restore();
            }
            i7++;
            canvas2 = canvas;
            h8cVar = h8cVar2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        a52 a52Var = this.e0;
        int i = a52Var.w;
        v4b v4bVar = a52Var.k2;
        p00 p00Var = a52Var.i3;
        io0 io0Var = a52Var.M1;
        if (view instanceof o42) {
            if (view.getAlpha() <= 0.0f) {
                return false;
            }
            if (!p00Var.m) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            a52Var.e4.a(canvas, p00Var);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != a52Var.j2 && view != v4bVar) {
            if (!(view instanceof p94) || io0Var == null) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            io0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
            canvas.clipPath(io0Var.m());
            io0Var.draw(canvas);
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        }
        float alpha = view.getAlpha();
        if (alpha <= 0.0f) {
            return false;
        }
        if (alpha >= 1.0f || view == v4bVar) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(view.getX(), (p00Var.u - a52Var.s) + cn.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
        boolean drawChild3 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        a52 a52Var = this.e0;
        if (!a52Var.K1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && a52Var.i3.b[0] != 0) {
                if (a52Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (a52Var.K1.A()) {
                        a52Var.dismiss();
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
    @Override // i6b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        x32 x32Var;
        a42 a42Var;
        View[] f0;
        int i11 = this.a0;
        int i12 = i3 - i;
        a52 a52Var = this.e0;
        if (i11 != i12) {
            this.a0 = i12;
            t02 t02Var = a52Var.p1;
            if (t02Var != null && !t02Var.x0) {
                t02Var.dismiss();
            }
        }
        int childCount = getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            a52Var.n3.set(i, i2, i3, i4);
            setSystemGestureExclusionRects(a52Var.m3);
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                n00 n00Var = a52Var.W;
                int i14 = n00Var.c;
                int i15 = n00Var.e;
                if (childAt instanceof o42) {
                    o42 o42Var = (o42) childAt;
                    if (o42Var.r) {
                        i14 = 0;
                    }
                    if (o42Var.n) {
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
                int i17 = i16 & j38.w1;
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
                        if (childAt != a52Var.j2 || childAt == a52Var.k2 || childAt == a52Var.h1 || childAt == a52Var.n2) {
                            i10 = 0;
                        }
                        x32Var = a52Var.Q1;
                        if ((x32Var != null || !x32Var.n(childAt)) && ((a42Var = a52Var.b2) == null || !a42Var.n(childAt))) {
                            for (o42 o42Var2 : a52Var.I1) {
                                if (o42Var2 == null || o42Var2.getOwnEmojiPanelView() != childAt) {
                                }
                            }
                            if (childAt == a52Var.J4 && a52Var.k1) {
                                i10 = a52Var.W.c + a52Var.N0();
                            }
                            f0 = a52Var.f0();
                            if (f0 != null) {
                                int length = f0.length;
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= length) {
                                        break;
                                    }
                                    if (f0[i19] == childAt) {
                                        u32 u32Var = a52Var.E2;
                                        w42 w42Var = a52Var.r3;
                                        i10 -= childAt == u32Var ? w42Var.b : w42Var.a;
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                            childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                        }
                        i10 = getMeasuredHeight() - childAt.getMeasuredHeight();
                        f0 = a52Var.f0();
                        if (f0 != null) {
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = ((((i4 - i15) - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != a52Var.j2) {
                    }
                    i10 = 0;
                    x32Var = a52Var.Q1;
                    if (x32Var != null) {
                    }
                    while (r11 < r10) {
                    }
                    if (childAt == a52Var.J4) {
                        i10 = a52Var.W.c + a52Var.N0();
                    }
                    f0 = a52Var.f0();
                    if (f0 != null) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = ((i12 - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = a52Var.w;
                }
                i7 = i5 - i6;
                if (i17 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != a52Var.j2) {
                }
                i10 = 0;
                x32Var = a52Var.Q1;
                if (x32Var != null) {
                }
                while (r11 < r10) {
                }
                if (childAt == a52Var.J4) {
                }
                f0 = a52Var.f0();
                if (f0 != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
        K();
        a52Var.q1(a52Var.K1, 0);
        a52Var.q1(a52Var.L1, 0);
        if (a52Var.y3) {
            a52Var.h1(a52Var.x0());
        }
        if (a52Var.k1) {
            a52Var.l1();
        }
        a52Var.n1(a52Var.d0);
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
        j42 j42Var;
        j42 j42Var2 = this;
        a52 a52Var = j42Var2.e0;
        o42[] o42VarArr = a52Var.I1;
        boolean z2 = a52Var.o1;
        w42 w42Var = a52Var.r3;
        int i6 = a52Var.w;
        int size = j42Var2.getLayoutParams().height > 0 ? j42Var2.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i7 = 1;
        boolean z3 = false;
        if (!z2) {
            j42Var2.b0 = true;
            j42Var2.setPadding(i6, 0, i6, 0);
            j42Var2.b0 = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (i6 << 1);
        j42Var2.b0 = true;
        int min = (int) (size2 / Math.min(4.5f, a52Var.H2.b()));
        if (a52Var.f3 != min) {
            a52Var.f3 = min;
            cn.g3(new zq1(j42Var2, (byte) 22));
        }
        j42Var2.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        j42Var2.setMeasuredDimension(size3, size4);
        a42 a42Var = a52Var.b2;
        x32 x32Var = a52Var.Q1;
        int i8 = size3 - (i6 << 1);
        Object[] objArr = !a52Var.k() && a52Var.K.w == 0 && Math.abs(a52Var.d0 - ((float) a52Var.q0())) < 1.0f;
        if (objArr != false && !x32Var.Q && !x32Var.e && !x32Var.R) {
            j42Var2.b0 = true;
            x32Var.k();
            j42Var2.b0 = false;
        }
        if (objArr != false && !a42Var.Q && !a42Var.e && !a42Var.R) {
            j42Var2.b0 = true;
            a42Var.k();
            j42Var2.b0 = false;
        }
        j42Var2.b0 = true;
        for (o42 o42Var : o42VarArr) {
            if (o42Var != null) {
                o42Var.n();
            }
        }
        j42Var2.b0 = false;
        if (!a52Var.v3 && (j42Var = a52Var.d) != null) {
            a52Var.v3 = true;
            j42Var.post(a52Var.w3);
        }
        int max2 = Math.max(a52Var.W.e, w42Var.c) + (a52Var.J ? a52Var.K1.getOwnEmojiSearchPadding() : 0);
        j42Var2.b0 = true;
        int i9 = 0;
        while (i9 < 2) {
            o42 o42Var2 = i9 == 0 ? a52Var.K1 : a52Var.L1;
            if (o42Var2 == null) {
                z = z3;
            } else {
                int imeMode = o42Var2.getImeMode();
                if (imeMode != i7) {
                    if (imeMode == 2) {
                        i5 = w42Var.d;
                        if (o42Var2.n) {
                            z = false;
                            o42Var2.f = a52Var.W.e;
                            o42Var2.h = 0;
                        } else {
                            o42Var2.f = cn.M(62.0f) + (i5 > 0 ? 0 : max2);
                            if (i5 > 0) {
                                z = false;
                                max = 0;
                            } else {
                                z = false;
                                max = Math.max(0, w42Var.c - a52Var.W.e);
                            }
                            o42Var2.h = max;
                        }
                        o42Var2.M(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (o42Var2.n) {
                    }
                    o42Var2.M(i8, size4 - i5);
                } else {
                    if (a52Var.x0()) {
                        i5 = a52Var.e0;
                        if (i5 < 0) {
                            i5 = a52Var.W.g;
                        }
                        if (o42Var2.n) {
                        }
                        o42Var2.M(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (o42Var2.n) {
                    }
                    o42Var2.M(i8, size4 - i5);
                }
            }
            i9++;
            z3 = z;
            i7 = 1;
        }
        boolean z4 = z3;
        j42Var2.b0 = z4;
        int childCount = j42Var2.getChildCount();
        int i10 = z4 ? 1 : 0;
        while (i10 < childCount) {
            View childAt = j42Var2.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == a52Var.h1 || childAt == a52Var.n2) {
                    i3 = i8;
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    n00 n00Var = a52Var.W;
                    int i11 = n00Var.c;
                    int i12 = n00Var.e;
                    if (childAt instanceof o42) {
                        o42 o42Var3 = (o42) childAt;
                        if (o42Var3.r) {
                            i11 = 0;
                        }
                        if (o42Var3.n) {
                            i12 = 0;
                        }
                        int imeMode2 = o42Var3.getImeMode();
                        if (imeMode2 != 1) {
                            if (imeMode2 == 2) {
                                i4 = w42Var.d;
                                if (i4 > 0) {
                                    i12 = i4;
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        } else {
                            if (a52Var.x0()) {
                                i4 = a52Var.e0;
                                if (i4 < 0) {
                                    i4 = a52Var.W.g;
                                }
                                if (i4 > 0) {
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        }
                    }
                    if ((x32Var == null || !x32Var.n(childAt)) && (a42Var == null || !a42Var.n(childAt))) {
                        int length = o42VarArr.length;
                        int i13 = 0;
                        while (i13 < length) {
                            o42 o42Var4 = o42VarArr[i13];
                            int i14 = length;
                            if (o42Var4 == null || o42Var4.getOwnEmojiPanelView() != childAt) {
                                i13++;
                                length = i14;
                            }
                        }
                        int i15 = i11 + i12;
                        i3 = i8;
                        measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i15);
                    }
                    if (x32Var.n(childAt) || a42Var.n(childAt)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (z2) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                    } else if (!cn.E && !a52Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (a52Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cn.M(200.0f), getPaddingTop() + (size4 - a52Var.W.c)), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - a52Var.W.c), TLObject.FLAG_30));
                    }
                }
                i10++;
                j42Var2 = this;
                i8 = i3;
            }
            i3 = i8;
            i10++;
            j42Var2 = this;
            i8 = i3;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        a52 a52Var = this.e0;
        io0 io0Var = a52Var.M1;
        if (io0Var != null) {
            n00 n00Var = a52Var.W;
            io0Var.u(cn.M(29.0f), cn.M(29.0f), n00Var.i, n00Var.h, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        a52 a52Var = this.e0;
        if (a52Var.K1.v(motionEvent)) {
            return true;
        }
        return !a52Var.Q && super.onTouchEvent(motionEvent);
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
        a52 a52Var = this.e0;
        u32 u32Var = a52Var.E2;
        p00 p00Var = a52Var.i3;
        byte b = a52Var.H;
        if (b == 0) {
            this.c0 = f;
        }
        if (b == 1) {
            p00Var.t = Math.max(0.0f, -f);
        } else if (a52Var.X3 == null) {
            p00Var.t = 0.0f;
        }
        if (a52Var.H == 1) {
            o42 o42Var = a52Var.K1;
            if (f < 0.0f) {
                o42Var.setTranslationY(f);
                u32Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                o42Var.setTranslationY(0.0f);
                u32Var.setTranslationY(((f / this.c0) * u32Var.getMeasuredHeight()) + (-f));
            }
            a52Var.d.invalidate();
        }
        super.setTranslationY(f + a52Var.H1);
        if (a52Var.H != 1) {
            a52Var.K1.u();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
