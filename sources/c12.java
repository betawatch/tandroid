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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class c12 extends cqa {
    public int a0;
    public boolean b0;
    public float c0;
    public final Paint d0;
    public final /* synthetic */ s12 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c12(s12 s12Var, Context context) {
        super(context, null);
        this.e0 = s12Var;
        this.d0 = new Paint();
    }

    @Override // cqa
    public final int J() {
        sz szVar = this.e0.W;
        int max = Math.max(0, szVar.g - szVar.e);
        int i = max >= pm.M(20.0f) ? max : 0;
        this.f = i;
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        s12 s12Var;
        wue wueVar;
        float f;
        wue wueVar2;
        int max;
        int measuredHeight;
        int i;
        RectF rectF;
        int i2;
        int i3;
        s12 s12Var2 = this.e0;
        int i4 = s12Var2.w;
        cn0 cn0Var = s12Var2.M1;
        wue wueVar3 = s12Var2.a;
        if (s12Var2.K1 != null) {
            uz uzVar = s12Var2.i3;
            if (uzVar.x) {
                float M = pm.M(1.0f) + uzVar.u;
                s12Var2.e(uzVar.h, -uzVar.c, uzVar.i, M, canvas);
                if (uzVar.v > 0.0f) {
                    int M2 = pm.M(24.0f);
                    float f2 = M2;
                    s12Var2.e(uzVar.h, M, r2 + M2, uzVar.u + f2, canvas);
                    s12Var2.e(r2 - M2, M, uzVar.i, uzVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                s12Var2.e(uzVar.h, -uzVar.c, uzVar.i, pm.M(45.0f) + uzVar.e, canvas);
                canvas2 = canvas;
            }
            s12Var = s12Var2;
            float f3 = 1.0f - s12Var.j4;
            hz hzVar = s12Var.e4;
            uz uzVar2 = s12Var.i3;
            int measuredWidth = getMeasuredWidth();
            int u0 = ave.u0(ave.rj, wueVar3);
            RectF rectF2 = s12Var.t4 ? s12Var.r4 : null;
            RectF rectF3 = hzVar.e;
            int i5 = hzVar.b;
            f = 0.0f;
            Paint paint = hzVar.d;
            int round = Math.round(uzVar2.u);
            if (rectF2 == null) {
                hzVar.b(canvas2, uzVar2, measuredWidth, round);
                i2 = u0;
                i3 = round;
                i = i5;
                wueVar = wueVar3;
                rectF = rectF3;
            } else {
                float v = dd8.v(45.0f, uzVar2.e, i5);
                float f4 = round - i5;
                float f5 = measuredWidth;
                i = i5;
                RectF rectF4 = rectF2;
                wueVar = wueVar3;
                rectF = rectF3;
                i2 = u0;
                i3 = round;
                hzVar.c(canvas2, uzVar2, measuredWidth, i3, 0.0f, f4, f5, rectF2.top);
                canvas2 = canvas;
                hzVar.c(canvas2, uzVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, v);
                hzVar.c(canvas2, uzVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                hzVar.c(canvas2, uzVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * uzVar2.v);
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
            s12Var = s12Var2;
            wueVar = wueVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (cn0Var != null && s12Var.K.w > 0) {
            jw3 i0 = s12Var.i0();
            w34 emojiView = (i0 == null || !i0.e) ? null : i0.getEmojiView();
            if (emojiView != null && ((!emojiView.isLaidOut() || emojiView.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - s12Var.d0)) < getMeasuredHeight())) {
                canvas2.save();
                cn0Var.setBounds(i4, measuredHeight, getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(cn0Var.m());
                cn0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i6 = s12Var.W.e;
        if (cn0Var == null || i6 <= 0 || pm.T0(i6) <= f) {
            return;
        }
        int i7 = 0;
        while (i7 < 2) {
            jw3 jw3Var = i7 == 0 ? s12Var.Q1 : s12Var.b2;
            w34 emojiView2 = jw3Var != null ? jw3Var.getEmojiView() : null;
            if (emojiView2 == null || emojiView2.getVisibility() != 0 || (max = Math.max(getMeasuredHeight() - i6, (int) emojiView2.getY())) >= getMeasuredHeight()) {
                wueVar2 = wueVar;
            } else {
                wueVar2 = wueVar;
                int q1 = ave.q1(pm.T0(i6), ave.u0(ave.tf, wueVar2));
                Paint paint2 = this.d0;
                paint2.setColor(q1);
                canvas2.save();
                cn0Var.setBounds(i4, (int) emojiView2.getY(), getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(cn0Var.m());
                canvas.drawRect(i4, max, getMeasuredWidth() - i4, getMeasuredHeight(), paint2);
                canvas.restore();
            }
            i7++;
            canvas2 = canvas;
            wueVar = wueVar2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        s12 s12Var = this.e0;
        int i = s12Var.w;
        poa poaVar = s12Var.k2;
        uz uzVar = s12Var.i3;
        cn0 cn0Var = s12Var.M1;
        if (view instanceof g12) {
            if (view.getAlpha() <= 0.0f) {
                return false;
            }
            if (!uzVar.m) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            s12Var.e4.a(canvas, uzVar);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != s12Var.j2 && view != poaVar) {
            if (!(view instanceof w34) || cn0Var == null) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            cn0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
            canvas.clipPath(cn0Var.m());
            cn0Var.draw(canvas);
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        }
        float alpha = view.getAlpha();
        if (alpha <= 0.0f) {
            return false;
        }
        if (alpha >= 1.0f || view == poaVar) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(view.getX(), (uzVar.u - s12Var.s) + pm.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
        boolean drawChild3 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        s12 s12Var = this.e0;
        if (!s12Var.K1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && s12Var.i3.b[0] != 0) {
                if (s12Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (s12Var.K1.z()) {
                        s12Var.dismiss();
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
    @Override // cqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        s02 s02Var;
        u02 u02Var;
        View[] f0;
        int i11 = this.a0;
        int i12 = i3 - i;
        s12 s12Var = this.e0;
        if (i11 != i12) {
            this.a0 = i12;
            rx1 rx1Var = s12Var.p1;
            if (rx1Var != null && !rx1Var.x0) {
                rx1Var.dismiss();
            }
        }
        int childCount = getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            s12Var.n3.set(i, i2, i3, i4);
            setSystemGestureExclusionRects(s12Var.m3);
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                sz szVar = s12Var.W;
                int i14 = szVar.c;
                int i15 = szVar.e;
                if (childAt instanceof g12) {
                    g12 g12Var = (g12) childAt;
                    if (g12Var.r) {
                        i14 = 0;
                    }
                    if (g12Var.n) {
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
                int i17 = i16 & ws7.w1;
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
                        if (childAt != s12Var.j2 || childAt == s12Var.k2 || childAt == s12Var.h1 || childAt == s12Var.n2) {
                            i10 = 0;
                        }
                        s02Var = s12Var.Q1;
                        if ((s02Var != null || !s02Var.n(childAt)) && ((u02Var = s12Var.b2) == null || !u02Var.n(childAt))) {
                            for (g12 g12Var2 : s12Var.I1) {
                                if (g12Var2 == null || g12Var2.getOwnEmojiPanelView() != childAt) {
                                }
                            }
                            if (childAt == s12Var.J4 && s12Var.k1) {
                                i10 = s12Var.W.c + s12Var.N0();
                            }
                            f0 = s12Var.f0();
                            if (f0 != null) {
                                int length = f0.length;
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= length) {
                                        break;
                                    }
                                    if (f0[i19] == childAt) {
                                        p02 p02Var = s12Var.E2;
                                        o12 o12Var = s12Var.r3;
                                        i10 -= childAt == p02Var ? o12Var.b : o12Var.a;
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                            childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                        }
                        i10 = getMeasuredHeight() - childAt.getMeasuredHeight();
                        f0 = s12Var.f0();
                        if (f0 != null) {
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = ((((i4 - i15) - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != s12Var.j2) {
                    }
                    i10 = 0;
                    s02Var = s12Var.Q1;
                    if (s02Var != null) {
                    }
                    while (r11 < r10) {
                    }
                    if (childAt == s12Var.J4) {
                        i10 = s12Var.W.c + s12Var.N0();
                    }
                    f0 = s12Var.f0();
                    if (f0 != null) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = ((i12 - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = s12Var.w;
                }
                i7 = i5 - i6;
                if (i17 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != s12Var.j2) {
                }
                i10 = 0;
                s02Var = s12Var.Q1;
                if (s02Var != null) {
                }
                while (r11 < r10) {
                }
                if (childAt == s12Var.J4) {
                }
                f0 = s12Var.f0();
                if (f0 != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
        K();
        s12Var.q1(s12Var.K1, 0);
        s12Var.q1(s12Var.L1, 0);
        if (s12Var.y3) {
            s12Var.h1(s12Var.w0());
        }
        if (s12Var.k1) {
            s12Var.l1();
        }
        s12Var.n1(s12Var.d0);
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
        c12 c12Var;
        c12 c12Var2 = this;
        s12 s12Var = c12Var2.e0;
        g12[] g12VarArr = s12Var.I1;
        boolean z2 = s12Var.o1;
        o12 o12Var = s12Var.r3;
        int i6 = s12Var.w;
        int size = c12Var2.getLayoutParams().height > 0 ? c12Var2.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i7 = 1;
        boolean z3 = false;
        if (!z2) {
            c12Var2.b0 = true;
            c12Var2.setPadding(i6, 0, i6, 0);
            c12Var2.b0 = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (i6 << 1);
        c12Var2.b0 = true;
        int min = (int) (size2 / Math.min(4.5f, s12Var.H2.b()));
        if (s12Var.f3 != min) {
            s12Var.f3 = min;
            pm.h3(new ro1(c12Var2, (byte) 23));
        }
        c12Var2.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        c12Var2.setMeasuredDimension(size3, size4);
        u02 u02Var = s12Var.b2;
        s02 s02Var = s12Var.Q1;
        int i8 = size3 - (i6 << 1);
        Object[] objArr = !s12Var.k() && s12Var.K.w == 0 && Math.abs(s12Var.d0 - ((float) s12Var.q0())) < 1.0f;
        if (objArr != false && !s02Var.Q && !s02Var.e && !s02Var.R) {
            c12Var2.b0 = true;
            s02Var.k();
            c12Var2.b0 = false;
        }
        if (objArr != false && !u02Var.Q && !u02Var.e && !u02Var.R) {
            c12Var2.b0 = true;
            u02Var.k();
            c12Var2.b0 = false;
        }
        c12Var2.b0 = true;
        for (g12 g12Var : g12VarArr) {
            if (g12Var != null) {
                g12Var.n();
            }
        }
        c12Var2.b0 = false;
        if (!s12Var.v3 && (c12Var = s12Var.d) != null) {
            s12Var.v3 = true;
            c12Var.post(s12Var.w3);
        }
        int max2 = Math.max(s12Var.W.e, o12Var.c) + (s12Var.J ? s12Var.K1.getOwnEmojiSearchPadding() : 0);
        c12Var2.b0 = true;
        int i9 = 0;
        while (i9 < 2) {
            g12 g12Var2 = i9 == 0 ? s12Var.K1 : s12Var.L1;
            if (g12Var2 == null) {
                z = z3;
            } else {
                int imeMode = g12Var2.getImeMode();
                if (imeMode != i7) {
                    if (imeMode == 2) {
                        i5 = o12Var.d;
                        if (g12Var2.n) {
                            z = false;
                            g12Var2.f = s12Var.W.e;
                            g12Var2.h = 0;
                        } else {
                            g12Var2.f = pm.M(62.0f) + (i5 > 0 ? 0 : max2);
                            if (i5 > 0) {
                                z = false;
                                max = 0;
                            } else {
                                z = false;
                                max = Math.max(0, o12Var.c - s12Var.W.e);
                            }
                            g12Var2.h = max;
                        }
                        g12Var2.L(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (g12Var2.n) {
                    }
                    g12Var2.L(i8, size4 - i5);
                } else {
                    if (s12Var.w0()) {
                        i5 = s12Var.e0;
                        if (i5 < 0) {
                            i5 = s12Var.W.g;
                        }
                        if (g12Var2.n) {
                        }
                        g12Var2.L(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (g12Var2.n) {
                    }
                    g12Var2.L(i8, size4 - i5);
                }
            }
            i9++;
            z3 = z;
            i7 = 1;
        }
        boolean z4 = z3;
        c12Var2.b0 = z4;
        int childCount = c12Var2.getChildCount();
        int i10 = z4 ? 1 : 0;
        while (i10 < childCount) {
            View childAt = c12Var2.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == s12Var.h1 || childAt == s12Var.n2) {
                    i3 = i8;
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    sz szVar = s12Var.W;
                    int i11 = szVar.c;
                    int i12 = szVar.e;
                    if (childAt instanceof g12) {
                        g12 g12Var3 = (g12) childAt;
                        if (g12Var3.r) {
                            i11 = 0;
                        }
                        if (g12Var3.n) {
                            i12 = 0;
                        }
                        int imeMode2 = g12Var3.getImeMode();
                        if (imeMode2 != 1) {
                            if (imeMode2 == 2) {
                                i4 = o12Var.d;
                                if (i4 > 0) {
                                    i12 = i4;
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        } else {
                            if (s12Var.w0()) {
                                i4 = s12Var.e0;
                                if (i4 < 0) {
                                    i4 = s12Var.W.g;
                                }
                                if (i4 > 0) {
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        }
                    }
                    if ((s02Var == null || !s02Var.n(childAt)) && (u02Var == null || !u02Var.n(childAt))) {
                        int length = g12VarArr.length;
                        int i13 = 0;
                        while (i13 < length) {
                            g12 g12Var4 = g12VarArr[i13];
                            int i14 = length;
                            if (g12Var4 == null || g12Var4.getOwnEmojiPanelView() != childAt) {
                                i13++;
                                length = i14;
                            }
                        }
                        int i15 = i11 + i12;
                        i3 = i8;
                        measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i15);
                    }
                    if (s02Var.n(childAt) || u02Var.n(childAt)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (z2) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                    } else if (!pm.E && !s12Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (s12Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(200.0f), getPaddingTop() + (size4 - s12Var.W.c)), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - s12Var.W.c), TLObject.FLAG_30));
                    }
                }
                i10++;
                c12Var2 = this;
                i8 = i3;
            }
            i3 = i8;
            i10++;
            c12Var2 = this;
            i8 = i3;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        s12 s12Var = this.e0;
        cn0 cn0Var = s12Var.M1;
        if (cn0Var != null) {
            sz szVar = s12Var.W;
            cn0Var.u(pm.M(29.0f), pm.M(29.0f), szVar.i, szVar.h, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        s12 s12Var = this.e0;
        if (s12Var.K1.v(motionEvent)) {
            return true;
        }
        return !s12Var.Q && super.onTouchEvent(motionEvent);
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
        s12 s12Var = this.e0;
        p02 p02Var = s12Var.E2;
        uz uzVar = s12Var.i3;
        byte b = s12Var.H;
        if (b == 0) {
            this.c0 = f;
        }
        if (b == 1) {
            uzVar.t = Math.max(0.0f, -f);
        } else if (s12Var.X3 == null) {
            uzVar.t = 0.0f;
        }
        if (s12Var.H == 1) {
            g12 g12Var = s12Var.K1;
            if (f < 0.0f) {
                g12Var.setTranslationY(f);
                p02Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                g12Var.setTranslationY(0.0f);
                p02Var.setTranslationY(((f / this.c0) * p02Var.getMeasuredHeight()) + (-f));
            }
            s12Var.d.invalidate();
        }
        super.setTranslationY(f + s12Var.H1);
        if (s12Var.H != 1) {
            s12Var.K1.u();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
