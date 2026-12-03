// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.os.Build;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes2.dex */
public final class g22 extends psa {
    public int q0;
    public boolean r0;
    public float s0;
    public final Paint t0;
    public final /* synthetic */ x22 u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g22(x22 x22Var, Context context) {
        super(context, null);
        this.u0 = x22Var;
        this.t0 = new Paint();
    }

    @Override // psa
    public final int R() {
        wy wyVar = this.u0.T;
        int max = Math.max(0, wyVar.g - wyVar.e);
        int i = max >= pl.M(20.0f) ? max : 0;
        this.f = i;
        return i;
    }

    @Override // psa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        x22 x22Var;
        stb stbVar;
        float f;
        stb stbVar2;
        int max;
        int measuredHeight;
        int i;
        RectF rectF;
        int i2;
        int i3;
        x22 x22Var2 = this.u0;
        int i4 = x22Var2.w;
        hm0 hm0Var = x22Var2.J1;
        stb stbVar3 = x22Var2.a;
        if (x22Var2.H1 != null) {
            yy yyVar = x22Var2.f3;
            if (yyVar.x) {
                float M = pl.M(1.0f) + yyVar.u;
                x22Var2.e(yyVar.h, -yyVar.c, yyVar.i, M, canvas);
                if (yyVar.v > 0.0f) {
                    int M2 = pl.M(24.0f);
                    float f2 = M2;
                    x22Var2.e(yyVar.h, M, r2 + M2, yyVar.u + f2, canvas);
                    x22Var2.e(r2 - M2, M, yyVar.i, yyVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                x22Var2.e(yyVar.h, -yyVar.c, yyVar.i, pl.M(45.0f) + yyVar.e, canvas);
                canvas2 = canvas;
            }
            x22Var = x22Var2;
            float f3 = 1.0f - x22Var.g4;
            my myVar = x22Var.b4;
            yy yyVar2 = x22Var.f3;
            int measuredWidth = getMeasuredWidth();
            int v0 = wtb.v0(wtb.zj, stbVar3);
            RectF rectF2 = x22Var.q4 ? x22Var.o4 : null;
            RectF rectF3 = myVar.e;
            int i5 = myVar.b;
            f = 0.0f;
            Paint paint = myVar.d;
            int round = Math.round(yyVar2.u);
            if (rectF2 == null) {
                myVar.b(canvas2, yyVar2, measuredWidth, round);
                i2 = v0;
                i3 = round;
                i = i5;
                stbVar = stbVar3;
                rectF = rectF3;
            } else {
                float v = ep9.v(45.0f, yyVar2.e, i5);
                float f4 = round - i5;
                float f5 = measuredWidth;
                i = i5;
                RectF rectF4 = rectF2;
                stbVar = stbVar3;
                rectF = rectF3;
                i2 = v0;
                i3 = round;
                myVar.c(canvas2, yyVar2, measuredWidth, i3, 0.0f, f4, f5, rectF2.top);
                canvas2 = canvas;
                myVar.c(canvas2, yyVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, v);
                myVar.c(canvas2, yyVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                myVar.c(canvas2, yyVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * yyVar2.v);
            if (alpha > 0) {
                float M3 = pl.M(20.0f) + (i3 - i);
                int M4 = pl.M(36.0f);
                rectF.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, pl.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            x22Var = x22Var2;
            stbVar = stbVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (hm0Var != null && x22Var.H.w > 0) {
            ow3 j0 = x22Var.j0();
            s44 emojiView = (j0 == null || !j0.e) ? null : j0.getEmojiView();
            if (emojiView != null && ((!emojiView.isLaidOut() || emojiView.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - x22Var.a0)) < getMeasuredHeight())) {
                canvas2.save();
                hm0Var.setBounds(i4, measuredHeight, getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(hm0Var.m());
                hm0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i6 = x22Var.T.e;
        if (hm0Var == null || i6 <= 0 || pl.R0(i6) <= f) {
            return;
        }
        int i7 = 0;
        while (i7 < 2) {
            ow3 ow3Var = i7 == 0 ? x22Var.N1 : x22Var.Y1;
            s44 emojiView2 = ow3Var != null ? ow3Var.getEmojiView() : null;
            if (emojiView2 == null || emojiView2.getVisibility() != 0 || (max = Math.max(getMeasuredHeight() - i6, (int) emojiView2.getY())) >= getMeasuredHeight()) {
                stbVar2 = stbVar;
            } else {
                stbVar2 = stbVar;
                int p1 = wtb.p1(pl.R0(i6), wtb.v0(wtb.zf, stbVar2));
                Paint paint2 = this.t0;
                paint2.setColor(p1);
                canvas2.save();
                hm0Var.setBounds(i4, (int) emojiView2.getY(), getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(hm0Var.m());
                canvas.drawRect(i4, max, getMeasuredWidth() - i4, getMeasuredHeight(), paint2);
                canvas.restore();
            }
            i7++;
            canvas2 = canvas;
            stbVar = stbVar2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        x22 x22Var = this.u0;
        int i = x22Var.w;
        bra braVar = x22Var.h2;
        yy yyVar = x22Var.f3;
        hm0 hm0Var = x22Var.J1;
        if (view instanceof l22) {
            if (view.getAlpha() <= 0.0f) {
                return false;
            }
            if (!yyVar.m) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            x22Var.b4.a(canvas, yyVar);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != x22Var.g2 && view != braVar) {
            if (!(view instanceof s44) || hm0Var == null) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            hm0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
            canvas.clipPath(hm0Var.m());
            hm0Var.draw(canvas);
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        }
        float alpha = view.getAlpha();
        if (alpha <= 0.0f) {
            return false;
        }
        if (alpha >= 1.0f || view == braVar) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(view.getX(), (yyVar.u - x22Var.s) + pl.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
        boolean drawChild3 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        x22 x22Var = this.u0;
        if (!x22Var.H1.u(motionEvent)) {
            if (motionEvent.getAction() == 0 && x22Var.f3.b[0] != 0) {
                if (x22Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (x22Var.H1.y()) {
                        x22Var.dismiss();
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
    @Override // psa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        u12 u12Var;
        x12 x12Var;
        View[] g0;
        int i11 = this.q0;
        int i12 = i3 - i;
        x22 x22Var = this.u0;
        if (i11 != i12) {
            this.q0 = i12;
            ry1 ry1Var = x22Var.m1;
            if (ry1Var != null && !ry1Var.u0) {
                ry1Var.dismiss();
            }
        }
        int childCount = getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            x22Var.k3.set(i, i2, i3, i4);
            setSystemGestureExclusionRects(x22Var.j3);
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                wy wyVar = x22Var.T;
                int i14 = wyVar.c;
                int i15 = wyVar.e;
                if (childAt instanceof l22) {
                    l22 l22Var = (l22) childAt;
                    if (l22Var.r) {
                        i14 = 0;
                    }
                    if (l22Var.n) {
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
                int i17 = i16 & es7.w1;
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
                            i8 = en4.f(i4, i15, i2, measuredHeight);
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != x22Var.g2 || childAt == x22Var.h2 || childAt == x22Var.e1 || childAt == x22Var.k2) {
                            i10 = 0;
                        }
                        u12Var = x22Var.N1;
                        if ((u12Var != null || !u12Var.n(childAt)) && ((x12Var = x22Var.Y1) == null || !x12Var.n(childAt))) {
                            for (l22 l22Var2 : x22Var.F1) {
                                if (l22Var2 == null || l22Var2.getOwnEmojiPanelView() != childAt) {
                                }
                            }
                            if (childAt == x22Var.G4 && x22Var.h1) {
                                i10 = x22Var.T.c + x22Var.N0();
                            }
                            g0 = x22Var.g0();
                            if (g0 != null) {
                                int length = g0.length;
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= length) {
                                        break;
                                    }
                                    if (g0[i19] == childAt) {
                                        r12 r12Var = x22Var.B2;
                                        t22 t22Var = x22Var.o3;
                                        i10 -= childAt == r12Var ? t22Var.b : t22Var.a;
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                            childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                        }
                        i10 = getMeasuredHeight() - childAt.getMeasuredHeight();
                        g0 = x22Var.g0();
                        if (g0 != null) {
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = ((((i4 - i15) - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != x22Var.g2) {
                    }
                    i10 = 0;
                    u12Var = x22Var.N1;
                    if (u12Var != null) {
                    }
                    while (r11 < r10) {
                    }
                    if (childAt == x22Var.G4) {
                        i10 = x22Var.T.c + x22Var.N0();
                    }
                    g0 = x22Var.g0();
                    if (g0 != null) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = ((i12 - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = x22Var.w;
                }
                i7 = i5 - i6;
                if (i17 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != x22Var.g2) {
                }
                i10 = 0;
                u12Var = x22Var.N1;
                if (u12Var != null) {
                }
                while (r11 < r10) {
                }
                if (childAt == x22Var.G4) {
                }
                g0 = x22Var.g0();
                if (g0 != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
        S();
        x22Var.q1(x22Var.H1, 0);
        x22Var.q1(x22Var.I1, 0);
        if (x22Var.v3) {
            x22Var.h1(x22Var.x0());
        }
        if (x22Var.h1) {
            x22Var.l1();
        }
        x22Var.n1(x22Var.a0);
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
        g22 g22Var;
        g22 g22Var2 = this;
        x22 x22Var = g22Var2.u0;
        l22[] l22VarArr = x22Var.F1;
        boolean z2 = x22Var.l1;
        t22 t22Var = x22Var.o3;
        int i6 = x22Var.w;
        int size = g22Var2.getLayoutParams().height > 0 ? g22Var2.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i7 = 1;
        boolean z3 = false;
        if (!z2) {
            g22Var2.r0 = true;
            g22Var2.setPadding(i6, 0, i6, 0);
            g22Var2.r0 = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (i6 << 1);
        g22Var2.r0 = true;
        int min = (int) (size2 / Math.min(4.5f, x22Var.E2.b()));
        if (x22Var.c3 != min) {
            x22Var.c3 = min;
            pl.e3(new cp1(g22Var2, (byte) 21));
        }
        g22Var2.r0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        g22Var2.setMeasuredDimension(size3, size4);
        x12 x12Var = x22Var.Y1;
        u12 u12Var = x22Var.N1;
        int i8 = size3 - (i6 << 1);
        Object[] objArr = !x22Var.k() && x22Var.H.w == 0 && Math.abs(x22Var.a0 - ((float) x22Var.r0())) < 1.0f;
        if (objArr != false && !u12Var.N && !u12Var.e && !u12Var.O) {
            g22Var2.r0 = true;
            u12Var.k();
            g22Var2.r0 = false;
        }
        if (objArr != false && !x12Var.N && !x12Var.e && !x12Var.O) {
            g22Var2.r0 = true;
            x12Var.k();
            g22Var2.r0 = false;
        }
        g22Var2.r0 = true;
        for (l22 l22Var : l22VarArr) {
            if (l22Var != null) {
                l22Var.n();
            }
        }
        g22Var2.r0 = false;
        if (!x22Var.s3 && (g22Var = x22Var.d) != null) {
            x22Var.s3 = true;
            g22Var.post(x22Var.t3);
        }
        int max2 = Math.max(x22Var.T.e, t22Var.c) + (x22Var.G ? x22Var.H1.getOwnEmojiSearchPadding() : 0);
        g22Var2.r0 = true;
        int i9 = 0;
        while (i9 < 2) {
            l22 l22Var2 = i9 == 0 ? x22Var.H1 : x22Var.I1;
            if (l22Var2 == null) {
                z = z3;
            } else {
                int imeMode = l22Var2.getImeMode();
                if (imeMode != i7) {
                    if (imeMode == 2) {
                        i5 = t22Var.d;
                        if (l22Var2.n) {
                            z = false;
                            l22Var2.f = x22Var.T.e;
                            l22Var2.h = 0;
                        } else {
                            l22Var2.f = pl.M(62.0f) + (i5 > 0 ? 0 : max2);
                            if (i5 > 0) {
                                z = false;
                                max = 0;
                            } else {
                                z = false;
                                max = Math.max(0, t22Var.c - x22Var.T.e);
                            }
                            l22Var2.h = max;
                        }
                        l22Var2.N(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (l22Var2.n) {
                    }
                    l22Var2.N(i8, size4 - i5);
                } else {
                    if (x22Var.x0()) {
                        i5 = x22Var.b0;
                        if (i5 < 0) {
                            i5 = x22Var.T.g;
                        }
                        if (l22Var2.n) {
                        }
                        l22Var2.N(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (l22Var2.n) {
                    }
                    l22Var2.N(i8, size4 - i5);
                }
            }
            i9++;
            z3 = z;
            i7 = 1;
        }
        boolean z4 = z3;
        g22Var2.r0 = z4;
        int childCount = g22Var2.getChildCount();
        int i10 = z4 ? 1 : 0;
        while (i10 < childCount) {
            View childAt = g22Var2.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == x22Var.e1 || childAt == x22Var.k2) {
                    i3 = i8;
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    wy wyVar = x22Var.T;
                    int i11 = wyVar.c;
                    int i12 = wyVar.e;
                    if (childAt instanceof l22) {
                        l22 l22Var3 = (l22) childAt;
                        if (l22Var3.r) {
                            i11 = 0;
                        }
                        if (l22Var3.n) {
                            i12 = 0;
                        }
                        int imeMode2 = l22Var3.getImeMode();
                        if (imeMode2 != 1) {
                            if (imeMode2 == 2) {
                                i4 = t22Var.d;
                                if (i4 > 0) {
                                    i12 = i4;
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        } else {
                            if (x22Var.x0()) {
                                i4 = x22Var.b0;
                                if (i4 < 0) {
                                    i4 = x22Var.T.g;
                                }
                                if (i4 > 0) {
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        }
                    }
                    if ((u12Var == null || !u12Var.n(childAt)) && (x12Var == null || !x12Var.n(childAt))) {
                        int length = l22VarArr.length;
                        int i13 = 0;
                        while (i13 < length) {
                            l22 l22Var4 = l22VarArr[i13];
                            int i14 = length;
                            if (l22Var4 == null || l22Var4.getOwnEmojiPanelView() != childAt) {
                                i13++;
                                length = i14;
                            }
                        }
                        int i15 = i11 + i12;
                        i3 = i8;
                        measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i15);
                    }
                    if (u12Var.n(childAt) || x12Var.n(childAt)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (z2) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                    } else if (!pl.E && !x22Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (x22Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(200.0f), getPaddingTop() + (size4 - x22Var.T.c)), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - x22Var.T.c), TLObject.FLAG_30));
                    }
                }
                i10++;
                g22Var2 = this;
                i8 = i3;
            }
            i3 = i8;
            i10++;
            g22Var2 = this;
            i8 = i3;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        x22 x22Var = this.u0;
        hm0 hm0Var = x22Var.J1;
        if (hm0Var != null) {
            wy wyVar = x22Var.T;
            hm0Var.u(pl.M(29.0f), pl.M(29.0f), wyVar.i, wyVar.h, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        x22 x22Var = this.u0;
        if (x22Var.H1.u(motionEvent)) {
            return true;
        }
        return !x22Var.N && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.r0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        x22 x22Var = this.u0;
        r12 r12Var = x22Var.B2;
        yy yyVar = x22Var.f3;
        byte b = x22Var.E;
        if (b == 0) {
            this.s0 = f;
        }
        if (b == 1) {
            yyVar.t = Math.max(0.0f, -f);
        } else if (x22Var.U3 == null) {
            yyVar.t = 0.0f;
        }
        if (x22Var.E == 1) {
            l22 l22Var = x22Var.H1;
            if (f < 0.0f) {
                l22Var.setTranslationY(f);
                r12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                l22Var.setTranslationY(0.0f);
                r12Var.setTranslationY(((f / this.s0) * r12Var.getMeasuredHeight()) + (-f));
            }
            x22Var.d.invalidate();
        }
        super.setTranslationY(f + x22Var.E1);
        if (x22Var.E != 1) {
            x22Var.H1.t();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // psa
    public final void I(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
