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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class f22 extends bua {
    public int q0;
    public boolean r0;
    public float s0;
    public final Paint t0;
    public final /* synthetic */ w22 u0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f22(w22 w22Var, Context context) {
        super(context, null);
        this.u0 = w22Var;
        this.t0 = new Paint();
    }

    @Override // bua
    public final int R() {
        wy wyVar = this.u0.T;
        int max = Math.max(0, wyVar.g - wyVar.e);
        int i = max >= pl.M(20.0f) ? max : 0;
        this.f = i;
        return i;
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        w22 w22Var;
        hvb hvbVar;
        float f;
        hvb hvbVar2;
        int max;
        int measuredHeight;
        int i;
        RectF rectF;
        int i2;
        int i3;
        w22 w22Var2 = this.u0;
        int i4 = w22Var2.w;
        hm0 hm0Var = w22Var2.J1;
        hvb hvbVar3 = w22Var2.a;
        if (w22Var2.H1 != null) {
            yy yyVar = w22Var2.f3;
            if (yyVar.x) {
                float M = pl.M(1.0f) + yyVar.u;
                w22Var2.e(yyVar.h, -yyVar.c, yyVar.i, M, canvas);
                if (yyVar.v > 0.0f) {
                    int M2 = pl.M(24.0f);
                    float f2 = M2;
                    w22Var2.e(yyVar.h, M, r2 + M2, yyVar.u + f2, canvas);
                    w22Var2.e(r2 - M2, M, yyVar.i, yyVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                w22Var2.e(yyVar.h, -yyVar.c, yyVar.i, pl.M(45.0f) + yyVar.e, canvas);
                canvas2 = canvas;
            }
            w22Var = w22Var2;
            float f3 = 1.0f - w22Var.g4;
            my myVar = w22Var.b4;
            yy yyVar2 = w22Var.f3;
            int measuredWidth = getMeasuredWidth();
            int v0 = lvb.v0(lvb.zj, hvbVar3);
            RectF rectF2 = w22Var.q4 ? w22Var.o4 : null;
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
                hvbVar = hvbVar3;
                rectF = rectF3;
            } else {
                float v = io9.v(45.0f, yyVar2.e, i5);
                float f4 = round - i5;
                float f5 = measuredWidth;
                i = i5;
                RectF rectF4 = rectF2;
                hvbVar = hvbVar3;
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
            w22Var = w22Var2;
            hvbVar = hvbVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (hm0Var != null && w22Var.H.w > 0) {
            pw3 j0 = w22Var.j0();
            s44 emojiView = (j0 == null || !j0.e) ? null : j0.getEmojiView();
            if (emojiView != null && ((!emojiView.isLaidOut() || emojiView.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - w22Var.a0)) < getMeasuredHeight())) {
                canvas2.save();
                hm0Var.setBounds(i4, measuredHeight, getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(hm0Var.m());
                hm0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i6 = w22Var.T.e;
        if (hm0Var == null || i6 <= 0 || pl.R0(i6) <= f) {
            return;
        }
        int i7 = 0;
        while (i7 < 2) {
            pw3 pw3Var = i7 == 0 ? w22Var.N1 : w22Var.Y1;
            s44 emojiView2 = pw3Var != null ? pw3Var.getEmojiView() : null;
            if (emojiView2 == null || emojiView2.getVisibility() != 0 || (max = Math.max(getMeasuredHeight() - i6, (int) emojiView2.getY())) >= getMeasuredHeight()) {
                hvbVar2 = hvbVar;
            } else {
                hvbVar2 = hvbVar;
                int p1 = lvb.p1(pl.R0(i6), lvb.v0(lvb.zf, hvbVar2));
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
            hvbVar = hvbVar2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w22 w22Var = this.u0;
        int i = w22Var.w;
        nsa nsaVar = w22Var.h2;
        yy yyVar = w22Var.f3;
        hm0 hm0Var = w22Var.J1;
        if (view instanceof k22) {
            if (view.getAlpha() <= 0.0f) {
                return false;
            }
            if (!yyVar.m) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            w22Var.b4.a(canvas, yyVar);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != w22Var.g2 && view != nsaVar) {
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
        if (alpha >= 1.0f || view == nsaVar) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(view.getX(), (yyVar.u - w22Var.s) + pl.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
        boolean drawChild3 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        w22 w22Var = this.u0;
        if (!w22Var.H1.u(motionEvent)) {
            if (motionEvent.getAction() == 0 && w22Var.f3.b[0] != 0) {
                if (w22Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (w22Var.H1.y()) {
                        w22Var.dismiss();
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
    @Override // bua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        t12 t12Var;
        w12 w12Var;
        View[] g0;
        int i11 = this.q0;
        int i12 = i3 - i;
        w22 w22Var = this.u0;
        if (i11 != i12) {
            this.q0 = i12;
            qy1 qy1Var = w22Var.m1;
            if (qy1Var != null && !qy1Var.u0) {
                qy1Var.dismiss();
            }
        }
        int childCount = getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            w22Var.k3.set(i, i2, i3, i4);
            setSystemGestureExclusionRects(w22Var.j3);
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                wy wyVar = w22Var.T;
                int i14 = wyVar.c;
                int i15 = wyVar.e;
                if (childAt instanceof k22) {
                    k22 k22Var = (k22) childAt;
                    if (k22Var.r) {
                        i14 = 0;
                    }
                    if (k22Var.n) {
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
                int i17 = i16 & rt7.w1;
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
                            i8 = tg4.f(i4, i15, i2, measuredHeight);
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != w22Var.g2 || childAt == w22Var.h2 || childAt == w22Var.e1 || childAt == w22Var.k2) {
                            i10 = 0;
                        }
                        t12Var = w22Var.N1;
                        if ((t12Var != null || !t12Var.n(childAt)) && ((w12Var = w22Var.Y1) == null || !w12Var.n(childAt))) {
                            for (k22 k22Var2 : w22Var.F1) {
                                if (k22Var2 == null || k22Var2.getOwnEmojiPanelView() != childAt) {
                                }
                            }
                            if (childAt == w22Var.G4 && w22Var.h1) {
                                i10 = w22Var.T.c + w22Var.N0();
                            }
                            g0 = w22Var.g0();
                            if (g0 != null) {
                                int length = g0.length;
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= length) {
                                        break;
                                    }
                                    if (g0[i19] == childAt) {
                                        q12 q12Var = w22Var.B2;
                                        s22 s22Var = w22Var.o3;
                                        i10 -= childAt == q12Var ? s22Var.b : s22Var.a;
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                            childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                        }
                        i10 = getMeasuredHeight() - childAt.getMeasuredHeight();
                        g0 = w22Var.g0();
                        if (g0 != null) {
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = ((((i4 - i15) - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != w22Var.g2) {
                    }
                    i10 = 0;
                    t12Var = w22Var.N1;
                    if (t12Var != null) {
                    }
                    while (r11 < r10) {
                    }
                    if (childAt == w22Var.G4) {
                        i10 = w22Var.T.c + w22Var.N0();
                    }
                    g0 = w22Var.g0();
                    if (g0 != null) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = ((i12 - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = w22Var.w;
                }
                i7 = i5 - i6;
                if (i17 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != w22Var.g2) {
                }
                i10 = 0;
                t12Var = w22Var.N1;
                if (t12Var != null) {
                }
                while (r11 < r10) {
                }
                if (childAt == w22Var.G4) {
                }
                g0 = w22Var.g0();
                if (g0 != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
        S();
        w22Var.q1(w22Var.H1, 0);
        w22Var.q1(w22Var.I1, 0);
        if (w22Var.v3) {
            w22Var.h1(w22Var.x0());
        }
        if (w22Var.h1) {
            w22Var.l1();
        }
        w22Var.n1(w22Var.a0);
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
        f22 f22Var;
        f22 f22Var2 = this;
        w22 w22Var = f22Var2.u0;
        k22[] k22VarArr = w22Var.F1;
        boolean z2 = w22Var.l1;
        s22 s22Var = w22Var.o3;
        int i6 = w22Var.w;
        int size = f22Var2.getLayoutParams().height > 0 ? f22Var2.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i7 = 1;
        boolean z3 = false;
        if (!z2) {
            f22Var2.r0 = true;
            f22Var2.setPadding(i6, 0, i6, 0);
            f22Var2.r0 = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (i6 << 1);
        f22Var2.r0 = true;
        int min = (int) (size2 / Math.min(4.5f, w22Var.E2.b()));
        if (w22Var.c3 != min) {
            w22Var.c3 = min;
            pl.e3(new bp1(f22Var2, (byte) 21));
        }
        f22Var2.r0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        f22Var2.setMeasuredDimension(size3, size4);
        w12 w12Var = w22Var.Y1;
        t12 t12Var = w22Var.N1;
        int i8 = size3 - (i6 << 1);
        Object[] objArr = !w22Var.k() && w22Var.H.w == 0 && Math.abs(w22Var.a0 - ((float) w22Var.r0())) < 1.0f;
        if (objArr != false && !t12Var.N && !t12Var.e && !t12Var.O) {
            f22Var2.r0 = true;
            t12Var.k();
            f22Var2.r0 = false;
        }
        if (objArr != false && !w12Var.N && !w12Var.e && !w12Var.O) {
            f22Var2.r0 = true;
            w12Var.k();
            f22Var2.r0 = false;
        }
        f22Var2.r0 = true;
        for (k22 k22Var : k22VarArr) {
            if (k22Var != null) {
                k22Var.n();
            }
        }
        f22Var2.r0 = false;
        if (!w22Var.s3 && (f22Var = w22Var.d) != null) {
            w22Var.s3 = true;
            f22Var.post(w22Var.t3);
        }
        int max2 = Math.max(w22Var.T.e, s22Var.c) + (w22Var.G ? w22Var.H1.getOwnEmojiSearchPadding() : 0);
        f22Var2.r0 = true;
        int i9 = 0;
        while (i9 < 2) {
            k22 k22Var2 = i9 == 0 ? w22Var.H1 : w22Var.I1;
            if (k22Var2 == null) {
                z = z3;
            } else {
                int imeMode = k22Var2.getImeMode();
                if (imeMode != i7) {
                    if (imeMode == 2) {
                        i5 = s22Var.d;
                        if (k22Var2.n) {
                            z = false;
                            k22Var2.f = w22Var.T.e;
                            k22Var2.h = 0;
                        } else {
                            k22Var2.f = pl.M(62.0f) + (i5 > 0 ? 0 : max2);
                            if (i5 > 0) {
                                z = false;
                                max = 0;
                            } else {
                                z = false;
                                max = Math.max(0, s22Var.c - w22Var.T.e);
                            }
                            k22Var2.h = max;
                        }
                        k22Var2.N(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (k22Var2.n) {
                    }
                    k22Var2.N(i8, size4 - i5);
                } else {
                    if (w22Var.x0()) {
                        i5 = w22Var.b0;
                        if (i5 < 0) {
                            i5 = w22Var.T.g;
                        }
                        if (k22Var2.n) {
                        }
                        k22Var2.N(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (k22Var2.n) {
                    }
                    k22Var2.N(i8, size4 - i5);
                }
            }
            i9++;
            z3 = z;
            i7 = 1;
        }
        boolean z4 = z3;
        f22Var2.r0 = z4;
        int childCount = f22Var2.getChildCount();
        int i10 = z4 ? 1 : 0;
        while (i10 < childCount) {
            View childAt = f22Var2.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == w22Var.e1 || childAt == w22Var.k2) {
                    i3 = i8;
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    wy wyVar = w22Var.T;
                    int i11 = wyVar.c;
                    int i12 = wyVar.e;
                    if (childAt instanceof k22) {
                        k22 k22Var3 = (k22) childAt;
                        if (k22Var3.r) {
                            i11 = 0;
                        }
                        if (k22Var3.n) {
                            i12 = 0;
                        }
                        int imeMode2 = k22Var3.getImeMode();
                        if (imeMode2 != 1) {
                            if (imeMode2 == 2) {
                                i4 = s22Var.d;
                                if (i4 > 0) {
                                    i12 = i4;
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        } else {
                            if (w22Var.x0()) {
                                i4 = w22Var.b0;
                                if (i4 < 0) {
                                    i4 = w22Var.T.g;
                                }
                                if (i4 > 0) {
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        }
                    }
                    if ((t12Var == null || !t12Var.n(childAt)) && (w12Var == null || !w12Var.n(childAt))) {
                        int length = k22VarArr.length;
                        int i13 = 0;
                        while (i13 < length) {
                            k22 k22Var4 = k22VarArr[i13];
                            int i14 = length;
                            if (k22Var4 == null || k22Var4.getOwnEmojiPanelView() != childAt) {
                                i13++;
                                length = i14;
                            }
                        }
                        int i15 = i11 + i12;
                        i3 = i8;
                        measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i15);
                    }
                    if (t12Var.n(childAt) || w12Var.n(childAt)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (z2) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                    } else if (!pl.E && !w22Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (w22Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(200.0f), getPaddingTop() + (size4 - w22Var.T.c)), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - w22Var.T.c), TLObject.FLAG_30));
                    }
                }
                i10++;
                f22Var2 = this;
                i8 = i3;
            }
            i3 = i8;
            i10++;
            f22Var2 = this;
            i8 = i3;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        w22 w22Var = this.u0;
        hm0 hm0Var = w22Var.J1;
        if (hm0Var != null) {
            wy wyVar = w22Var.T;
            hm0Var.u(pl.M(29.0f), pl.M(29.0f), wyVar.i, wyVar.h, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        w22 w22Var = this.u0;
        if (w22Var.H1.u(motionEvent)) {
            return true;
        }
        return !w22Var.N && super.onTouchEvent(motionEvent);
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
        w22 w22Var = this.u0;
        q12 q12Var = w22Var.B2;
        yy yyVar = w22Var.f3;
        byte b = w22Var.E;
        if (b == 0) {
            this.s0 = f;
        }
        if (b == 1) {
            yyVar.t = Math.max(0.0f, -f);
        } else if (w22Var.U3 == null) {
            yyVar.t = 0.0f;
        }
        if (w22Var.E == 1) {
            k22 k22Var = w22Var.H1;
            if (f < 0.0f) {
                k22Var.setTranslationY(f);
                q12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                k22Var.setTranslationY(0.0f);
                q12Var.setTranslationY(((f / this.s0) * q12Var.getMeasuredHeight()) + (-f));
            }
            w22Var.d.invalidate();
        }
        super.setTranslationY(f + w22Var.E1);
        if (w22Var.E != 1) {
            w22Var.H1.t();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // bua
    public final void I(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
