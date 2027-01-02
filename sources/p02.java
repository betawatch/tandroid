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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class p02 extends gla {
    public int a0;
    public boolean b0;
    public float c0;
    public final Paint d0;
    public final /* synthetic */ f12 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p02(f12 f12Var, Context context) {
        super(context, null);
        this.e0 = f12Var;
        this.d0 = new Paint();
    }

    @Override // gla
    public final int J() {
        rz rzVar = this.e0.W;
        int max = Math.max(0, rzVar.g - rzVar.e);
        int i = max >= pm.M(20.0f) ? max : 0;
        this.f = i;
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        f12 f12Var;
        ave aveVar;
        float f;
        ave aveVar2;
        int max;
        int measuredHeight;
        int i;
        RectF rectF;
        int i2;
        int i3;
        f12 f12Var2 = this.e0;
        int i4 = f12Var2.w;
        zm0 zm0Var = f12Var2.M1;
        ave aveVar3 = f12Var2.a;
        if (f12Var2.K1 != null) {
            tz tzVar = f12Var2.i3;
            if (tzVar.x) {
                float M = pm.M(1.0f) + tzVar.u;
                f12Var2.e(tzVar.h, -tzVar.c, tzVar.i, M, canvas);
                if (tzVar.v > 0.0f) {
                    int M2 = pm.M(24.0f);
                    float f2 = M2;
                    f12Var2.e(tzVar.h, M, r2 + M2, tzVar.u + f2, canvas);
                    f12Var2.e(r2 - M2, M, tzVar.i, tzVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                f12Var2.e(tzVar.h, -tzVar.c, tzVar.i, pm.M(45.0f) + tzVar.e, canvas);
                canvas2 = canvas;
            }
            f12Var = f12Var2;
            float f3 = 1.0f - f12Var.j4;
            gz gzVar = f12Var.e4;
            tz tzVar2 = f12Var.i3;
            int measuredWidth = getMeasuredWidth();
            int u0 = eve.u0(eve.rj, aveVar3);
            RectF rectF2 = f12Var.t4 ? f12Var.r4 : null;
            RectF rectF3 = gzVar.e;
            int i5 = gzVar.b;
            f = 0.0f;
            Paint paint = gzVar.d;
            int round = Math.round(tzVar2.u);
            if (rectF2 == null) {
                gzVar.b(canvas2, tzVar2, measuredWidth, round);
                i2 = u0;
                i3 = round;
                i = i5;
                aveVar = aveVar3;
                rectF = rectF3;
            } else {
                float u = s98.u(45.0f, tzVar2.e, i5);
                float f4 = round - i5;
                float f5 = measuredWidth;
                i = i5;
                RectF rectF4 = rectF2;
                aveVar = aveVar3;
                rectF = rectF3;
                i2 = u0;
                i3 = round;
                gzVar.c(canvas2, tzVar2, measuredWidth, i3, 0.0f, f4, f5, rectF2.top);
                canvas2 = canvas;
                gzVar.c(canvas2, tzVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, u);
                gzVar.c(canvas2, tzVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                gzVar.c(canvas2, tzVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * tzVar2.v);
            if (alpha > 0) {
                float M3 = pm.M(20.0f) + (i3 - i);
                int M4 = pm.M(36.0f);
                rectF.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, pm.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            f12Var = f12Var2;
            aveVar = aveVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (zm0Var != null && f12Var.K.w > 0) {
            zu3 j0 = f12Var.j0();
            d24 emojiView = (j0 == null || !j0.e) ? null : j0.getEmojiView();
            if (emojiView != null && ((!emojiView.isLaidOut() || emojiView.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - f12Var.d0)) < getMeasuredHeight())) {
                canvas2.save();
                zm0Var.setBounds(i4, measuredHeight, getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(zm0Var.m());
                zm0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i6 = f12Var.W.e;
        if (zm0Var == null || i6 <= 0 || pm.T0(i6) <= f) {
            return;
        }
        int i7 = 0;
        while (i7 < 2) {
            zu3 zu3Var = i7 == 0 ? f12Var.Q1 : f12Var.b2;
            d24 emojiView2 = zu3Var != null ? zu3Var.getEmojiView() : null;
            if (emojiView2 == null || emojiView2.getVisibility() != 0 || (max = Math.max(getMeasuredHeight() - i6, (int) emojiView2.getY())) >= getMeasuredHeight()) {
                aveVar2 = aveVar;
            } else {
                aveVar2 = aveVar;
                int q1 = eve.q1(pm.T0(i6), eve.u0(eve.tf, aveVar2));
                Paint paint2 = this.d0;
                paint2.setColor(q1);
                canvas2.save();
                zm0Var.setBounds(i4, (int) emojiView2.getY(), getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(zm0Var.m());
                canvas.drawRect(i4, max, getMeasuredWidth() - i4, getMeasuredHeight(), paint2);
                canvas.restore();
            }
            i7++;
            canvas2 = canvas;
            aveVar = aveVar2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        f12 f12Var = this.e0;
        int i = f12Var.w;
        sja sjaVar = f12Var.k2;
        tz tzVar = f12Var.i3;
        zm0 zm0Var = f12Var.M1;
        if (view instanceof t02) {
            if (view.getAlpha() <= 0.0f) {
                return false;
            }
            if (!tzVar.m) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            f12Var.e4.a(canvas, tzVar);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != f12Var.j2 && view != sjaVar) {
            if (!(view instanceof d24) || zm0Var == null) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            zm0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
            canvas.clipPath(zm0Var.m());
            zm0Var.draw(canvas);
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        }
        float alpha = view.getAlpha();
        if (alpha <= 0.0f) {
            return false;
        }
        if (alpha >= 1.0f || view == sjaVar) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(view.getX(), (tzVar.u - f12Var.s) + pm.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
        boolean drawChild3 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f12 f12Var = this.e0;
        if (!f12Var.K1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && f12Var.i3.b[0] != 0) {
                if (f12Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (f12Var.K1.z()) {
                        f12Var.dismiss();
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
    @Override // gla, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        f02 f02Var;
        h02 h02Var;
        View[] g0;
        int i11 = this.a0;
        int i12 = i3 - i;
        f12 f12Var = this.e0;
        if (i11 != i12) {
            this.a0 = i12;
            fx1 fx1Var = f12Var.p1;
            if (fx1Var != null && !fx1Var.x0) {
                fx1Var.dismiss();
            }
        }
        int childCount = getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            f12Var.n3.set(i, i2, i3, i4);
            setSystemGestureExclusionRects(f12Var.m3);
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                rz rzVar = f12Var.W;
                int i14 = rzVar.c;
                int i15 = rzVar.e;
                if (childAt instanceof t02) {
                    t02 t02Var = (t02) childAt;
                    if (t02Var.r) {
                        i14 = 0;
                    }
                    if (t02Var.n) {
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
                int i17 = i16 & jq7.w1;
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
                        if (childAt != f12Var.j2 || childAt == f12Var.k2 || childAt == f12Var.h1 || childAt == f12Var.n2) {
                            i10 = 0;
                        }
                        f02Var = f12Var.Q1;
                        if ((f02Var != null || !f02Var.n(childAt)) && ((h02Var = f12Var.b2) == null || !h02Var.n(childAt))) {
                            for (t02 t02Var2 : f12Var.I1) {
                                if (t02Var2 == null || t02Var2.getOwnEmojiPanelView() != childAt) {
                                }
                            }
                            if (childAt == f12Var.J4 && f12Var.k1) {
                                i10 = f12Var.W.c + f12Var.N0();
                            }
                            g0 = f12Var.g0();
                            if (g0 != null) {
                                int length = g0.length;
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= length) {
                                        break;
                                    }
                                    if (g0[i19] == childAt) {
                                        c02 c02Var = f12Var.E2;
                                        b12 b12Var = f12Var.r3;
                                        i10 -= childAt == c02Var ? b12Var.b : b12Var.a;
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                            childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                        }
                        i10 = getMeasuredHeight() - childAt.getMeasuredHeight();
                        g0 = f12Var.g0();
                        if (g0 != null) {
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = ((((i4 - i15) - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != f12Var.j2) {
                    }
                    i10 = 0;
                    f02Var = f12Var.Q1;
                    if (f02Var != null) {
                    }
                    while (r11 < r10) {
                    }
                    if (childAt == f12Var.J4) {
                        i10 = f12Var.W.c + f12Var.N0();
                    }
                    g0 = f12Var.g0();
                    if (g0 != null) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = ((i12 - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = f12Var.w;
                }
                i7 = i5 - i6;
                if (i17 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != f12Var.j2) {
                }
                i10 = 0;
                f02Var = f12Var.Q1;
                if (f02Var != null) {
                }
                while (r11 < r10) {
                }
                if (childAt == f12Var.J4) {
                }
                g0 = f12Var.g0();
                if (g0 != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
        K();
        f12Var.q1(f12Var.K1, 0);
        f12Var.q1(f12Var.L1, 0);
        if (f12Var.y3) {
            f12Var.h1(f12Var.x0());
        }
        if (f12Var.k1) {
            f12Var.l1();
        }
        f12Var.n1(f12Var.d0);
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
        p02 p02Var;
        p02 p02Var2 = this;
        f12 f12Var = p02Var2.e0;
        t02[] t02VarArr = f12Var.I1;
        boolean z2 = f12Var.o1;
        b12 b12Var = f12Var.r3;
        int i6 = f12Var.w;
        int size = p02Var2.getLayoutParams().height > 0 ? p02Var2.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i7 = 1;
        boolean z3 = false;
        if (!z2) {
            p02Var2.b0 = true;
            p02Var2.setPadding(i6, 0, i6, 0);
            p02Var2.b0 = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (i6 << 1);
        p02Var2.b0 = true;
        int min = (int) (size2 / Math.min(4.5f, f12Var.H2.b()));
        if (f12Var.f3 != min) {
            f12Var.f3 = min;
            pm.h3(new ko1(p02Var2, (byte) 23));
        }
        p02Var2.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        p02Var2.setMeasuredDimension(size3, size4);
        h02 h02Var = f12Var.b2;
        f02 f02Var = f12Var.Q1;
        int i8 = size3 - (i6 << 1);
        Object[] objArr = !f12Var.k() && f12Var.K.w == 0 && Math.abs(f12Var.d0 - ((float) f12Var.r0())) < 1.0f;
        if (objArr != false && !f02Var.Q && !f02Var.e && !f02Var.R) {
            p02Var2.b0 = true;
            f02Var.k();
            p02Var2.b0 = false;
        }
        if (objArr != false && !h02Var.Q && !h02Var.e && !h02Var.R) {
            p02Var2.b0 = true;
            h02Var.k();
            p02Var2.b0 = false;
        }
        p02Var2.b0 = true;
        for (t02 t02Var : t02VarArr) {
            if (t02Var != null) {
                t02Var.n();
            }
        }
        p02Var2.b0 = false;
        if (!f12Var.v3 && (p02Var = f12Var.d) != null) {
            f12Var.v3 = true;
            p02Var.post(f12Var.w3);
        }
        int max2 = Math.max(f12Var.W.e, b12Var.c) + (f12Var.J ? f12Var.K1.getOwnEmojiSearchPadding() : 0);
        p02Var2.b0 = true;
        int i9 = 0;
        while (i9 < 2) {
            t02 t02Var2 = i9 == 0 ? f12Var.K1 : f12Var.L1;
            if (t02Var2 == null) {
                z = z3;
            } else {
                int imeMode = t02Var2.getImeMode();
                if (imeMode != i7) {
                    if (imeMode == 2) {
                        i5 = b12Var.d;
                        if (t02Var2.n) {
                            z = false;
                            t02Var2.f = f12Var.W.e;
                            t02Var2.h = 0;
                        } else {
                            t02Var2.f = pm.M(62.0f) + (i5 > 0 ? 0 : max2);
                            if (i5 > 0) {
                                z = false;
                                max = 0;
                            } else {
                                z = false;
                                max = Math.max(0, b12Var.c - f12Var.W.e);
                            }
                            t02Var2.h = max;
                        }
                        t02Var2.M(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (t02Var2.n) {
                    }
                    t02Var2.M(i8, size4 - i5);
                } else {
                    if (f12Var.x0()) {
                        i5 = f12Var.e0;
                        if (i5 < 0) {
                            i5 = f12Var.W.g;
                        }
                        if (t02Var2.n) {
                        }
                        t02Var2.M(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (t02Var2.n) {
                    }
                    t02Var2.M(i8, size4 - i5);
                }
            }
            i9++;
            z3 = z;
            i7 = 1;
        }
        boolean z4 = z3;
        p02Var2.b0 = z4;
        int childCount = p02Var2.getChildCount();
        int i10 = z4 ? 1 : 0;
        while (i10 < childCount) {
            View childAt = p02Var2.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == f12Var.h1 || childAt == f12Var.n2) {
                    i3 = i8;
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    rz rzVar = f12Var.W;
                    int i11 = rzVar.c;
                    int i12 = rzVar.e;
                    if (childAt instanceof t02) {
                        t02 t02Var3 = (t02) childAt;
                        if (t02Var3.r) {
                            i11 = 0;
                        }
                        if (t02Var3.n) {
                            i12 = 0;
                        }
                        int imeMode2 = t02Var3.getImeMode();
                        if (imeMode2 != 1) {
                            if (imeMode2 == 2) {
                                i4 = b12Var.d;
                                if (i4 > 0) {
                                    i12 = i4;
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        } else {
                            if (f12Var.x0()) {
                                i4 = f12Var.e0;
                                if (i4 < 0) {
                                    i4 = f12Var.W.g;
                                }
                                if (i4 > 0) {
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        }
                    }
                    if ((f02Var == null || !f02Var.n(childAt)) && (h02Var == null || !h02Var.n(childAt))) {
                        int length = t02VarArr.length;
                        int i13 = 0;
                        while (i13 < length) {
                            t02 t02Var4 = t02VarArr[i13];
                            int i14 = length;
                            if (t02Var4 == null || t02Var4.getOwnEmojiPanelView() != childAt) {
                                i13++;
                                length = i14;
                            }
                        }
                        int i15 = i11 + i12;
                        i3 = i8;
                        measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i15);
                    }
                    if (f02Var.n(childAt) || h02Var.n(childAt)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (z2) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                    } else if (!pm.E && !f12Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (f12Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(200.0f), getPaddingTop() + (size4 - f12Var.W.c)), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - f12Var.W.c), TLObject.FLAG_30));
                    }
                }
                i10++;
                p02Var2 = this;
                i8 = i3;
            }
            i3 = i8;
            i10++;
            p02Var2 = this;
            i8 = i3;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        f12 f12Var = this.e0;
        zm0 zm0Var = f12Var.M1;
        if (zm0Var != null) {
            rz rzVar = f12Var.W;
            zm0Var.u(pm.M(29.0f), pm.M(29.0f), rzVar.i, rzVar.h, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        f12 f12Var = this.e0;
        if (f12Var.K1.v(motionEvent)) {
            return true;
        }
        return !f12Var.Q && super.onTouchEvent(motionEvent);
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
        f12 f12Var = this.e0;
        c02 c02Var = f12Var.E2;
        tz tzVar = f12Var.i3;
        byte b = f12Var.H;
        if (b == 0) {
            this.c0 = f;
        }
        if (b == 1) {
            tzVar.t = Math.max(0.0f, -f);
        } else if (f12Var.X3 == null) {
            tzVar.t = 0.0f;
        }
        if (f12Var.H == 1) {
            t02 t02Var = f12Var.K1;
            if (f < 0.0f) {
                t02Var.setTranslationY(f);
                c02Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                t02Var.setTranslationY(0.0f);
                c02Var.setTranslationY(((f / this.c0) * c02Var.getMeasuredHeight()) + (-f));
            }
            f12Var.d.invalidate();
        }
        super.setTranslationY(f + f12Var.H1);
        if (f12Var.H != 1) {
            f12Var.K1.u();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
