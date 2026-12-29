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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class g22 extends uwa {
    public int a0;
    public boolean b0;
    public float c0;
    public final Paint d0;
    public final /* synthetic */ w22 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g22(w22 w22Var, Context context) {
        super(context, null);
        this.e0 = w22Var;
        this.d0 = new Paint();
    }

    @Override // uwa
    public final int J() {
        wz wzVar = this.e0.W;
        int max = Math.max(0, wzVar.g - wzVar.e);
        int i = max >= nm.M(20.0f) ? max : 0;
        this.f = i;
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        w22 w22Var;
        ule uleVar;
        float f;
        ule uleVar2;
        int max;
        int measuredHeight;
        int i;
        RectF rectF;
        int i2;
        int i3;
        w22 w22Var2 = this.e0;
        int i4 = w22Var2.w;
        in0 in0Var = w22Var2.M1;
        ule uleVar3 = w22Var2.a;
        if (w22Var2.K1 != null) {
            yz yzVar = w22Var2.i3;
            if (yzVar.x) {
                float M = nm.M(1.0f) + yzVar.u;
                w22Var2.e(yzVar.h, -yzVar.c, yzVar.i, M, canvas);
                if (yzVar.v > 0.0f) {
                    int M2 = nm.M(24.0f);
                    float f2 = M2;
                    w22Var2.e(yzVar.h, M, r2 + M2, yzVar.u + f2, canvas);
                    w22Var2.e(r2 - M2, M, yzVar.i, yzVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                w22Var2.e(yzVar.h, -yzVar.c, yzVar.i, nm.M(45.0f) + yzVar.e, canvas);
                canvas2 = canvas;
            }
            w22Var = w22Var2;
            float f3 = 1.0f - w22Var.j4;
            lz lzVar = w22Var.e4;
            yz yzVar2 = w22Var.i3;
            int measuredWidth = getMeasuredWidth();
            int u0 = yle.u0(yle.rj, uleVar3);
            RectF rectF2 = w22Var.t4 ? w22Var.r4 : null;
            RectF rectF3 = lzVar.e;
            int i5 = lzVar.b;
            f = 0.0f;
            Paint paint = lzVar.d;
            int round = Math.round(yzVar2.u);
            if (rectF2 == null) {
                lzVar.b(canvas2, yzVar2, measuredWidth, round);
                i2 = u0;
                i3 = round;
                i = i5;
                uleVar = uleVar3;
                rectF = rectF3;
            } else {
                float v = y69.v(45.0f, yzVar2.e, i5);
                float f4 = round - i5;
                float f5 = measuredWidth;
                i = i5;
                RectF rectF4 = rectF2;
                uleVar = uleVar3;
                rectF = rectF3;
                i2 = u0;
                i3 = round;
                lzVar.c(canvas2, yzVar2, measuredWidth, i3, 0.0f, f4, f5, rectF2.top);
                canvas2 = canvas;
                lzVar.c(canvas2, yzVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, v);
                lzVar.c(canvas2, yzVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                lzVar.c(canvas2, yzVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * yzVar2.v);
            if (alpha > 0) {
                float M3 = nm.M(20.0f) + (i3 - i);
                int M4 = nm.M(36.0f);
                rectF.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, nm.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            w22Var = w22Var2;
            uleVar = uleVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (in0Var != null && w22Var.K.w > 0) {
            ay3 j0 = w22Var.j0();
            u54 emojiView = (j0 == null || !j0.e) ? null : j0.getEmojiView();
            if (emojiView != null && ((!emojiView.isLaidOut() || emojiView.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - w22Var.d0)) < getMeasuredHeight())) {
                canvas2.save();
                in0Var.setBounds(i4, measuredHeight, getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(in0Var.m());
                in0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i6 = w22Var.W.e;
        if (in0Var == null || i6 <= 0 || nm.T0(i6) <= f) {
            return;
        }
        int i7 = 0;
        while (i7 < 2) {
            ay3 ay3Var = i7 == 0 ? w22Var.Q1 : w22Var.b2;
            u54 emojiView2 = ay3Var != null ? ay3Var.getEmojiView() : null;
            if (emojiView2 == null || emojiView2.getVisibility() != 0 || (max = Math.max(getMeasuredHeight() - i6, (int) emojiView2.getY())) >= getMeasuredHeight()) {
                uleVar2 = uleVar;
            } else {
                uleVar2 = uleVar;
                int q1 = yle.q1(nm.T0(i6), yle.u0(yle.tf, uleVar2));
                Paint paint2 = this.d0;
                paint2.setColor(q1);
                canvas2.save();
                in0Var.setBounds(i4, (int) emojiView2.getY(), getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(in0Var.m());
                canvas.drawRect(i4, max, getMeasuredWidth() - i4, getMeasuredHeight(), paint2);
                canvas.restore();
            }
            i7++;
            canvas2 = canvas;
            uleVar = uleVar2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        w22 w22Var = this.e0;
        int i = w22Var.w;
        gva gvaVar = w22Var.k2;
        yz yzVar = w22Var.i3;
        in0 in0Var = w22Var.M1;
        if (view instanceof k22) {
            if (view.getAlpha() <= 0.0f) {
                return false;
            }
            if (!yzVar.m) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            w22Var.e4.a(canvas, yzVar);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != w22Var.j2 && view != gvaVar) {
            if (!(view instanceof u54) || in0Var == null) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            in0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
            canvas.clipPath(in0Var.m());
            in0Var.draw(canvas);
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        }
        float alpha = view.getAlpha();
        if (alpha <= 0.0f) {
            return false;
        }
        if (alpha >= 1.0f || view == gvaVar) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(view.getX(), (yzVar.u - w22Var.s) + nm.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
        boolean drawChild3 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        w22 w22Var = this.e0;
        if (!w22Var.K1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && w22Var.i3.b[0] != 0) {
                if (w22Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (w22Var.K1.z()) {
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
    @Override // uwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        w12 w12Var;
        y12 y12Var;
        View[] g0;
        int i11 = this.a0;
        int i12 = i3 - i;
        w22 w22Var = this.e0;
        if (i11 != i12) {
            this.a0 = i12;
            sy1 sy1Var = w22Var.p1;
            if (sy1Var != null && !sy1Var.x0) {
                sy1Var.dismiss();
            }
        }
        int childCount = getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            w22Var.n3.set(i, i2, i3, i4);
            setSystemGestureExclusionRects(w22Var.m3);
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                wz wzVar = w22Var.W;
                int i14 = wzVar.c;
                int i15 = wzVar.e;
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
                int i17 = i16 & ex7.w1;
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
                        if (childAt != w22Var.j2 || childAt == w22Var.k2 || childAt == w22Var.h1 || childAt == w22Var.n2) {
                            i10 = 0;
                        }
                        w12Var = w22Var.Q1;
                        if ((w12Var != null || !w12Var.n(childAt)) && ((y12Var = w22Var.b2) == null || !y12Var.n(childAt))) {
                            for (k22 k22Var2 : w22Var.I1) {
                                if (k22Var2 == null || k22Var2.getOwnEmojiPanelView() != childAt) {
                                }
                            }
                            if (childAt == w22Var.J4 && w22Var.k1) {
                                i10 = w22Var.W.c + w22Var.N0();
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
                                        t12 t12Var = w22Var.E2;
                                        s22 s22Var = w22Var.r3;
                                        i10 -= childAt == t12Var ? s22Var.b : s22Var.a;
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
                    if (childAt != w22Var.j2) {
                    }
                    i10 = 0;
                    w12Var = w22Var.Q1;
                    if (w12Var != null) {
                    }
                    while (r11 < r10) {
                    }
                    if (childAt == w22Var.J4) {
                        i10 = w22Var.W.c + w22Var.N0();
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
                if (childAt != w22Var.j2) {
                }
                i10 = 0;
                w12Var = w22Var.Q1;
                if (w12Var != null) {
                }
                while (r11 < r10) {
                }
                if (childAt == w22Var.J4) {
                }
                g0 = w22Var.g0();
                if (g0 != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
        K();
        w22Var.q1(w22Var.K1, 0);
        w22Var.q1(w22Var.L1, 0);
        if (w22Var.y3) {
            w22Var.h1(w22Var.x0());
        }
        if (w22Var.k1) {
            w22Var.l1();
        }
        w22Var.n1(w22Var.d0);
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
        w22 w22Var = g22Var2.e0;
        k22[] k22VarArr = w22Var.I1;
        boolean z2 = w22Var.o1;
        s22 s22Var = w22Var.r3;
        int i6 = w22Var.w;
        int size = g22Var2.getLayoutParams().height > 0 ? g22Var2.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i7 = 1;
        boolean z3 = false;
        if (!z2) {
            g22Var2.b0 = true;
            g22Var2.setPadding(i6, 0, i6, 0);
            g22Var2.b0 = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (i6 << 1);
        g22Var2.b0 = true;
        int min = (int) (size2 / Math.min(4.5f, w22Var.H2.b()));
        if (w22Var.f3 != min) {
            w22Var.f3 = min;
            nm.h3(new jp1(g22Var2, (byte) 23));
        }
        g22Var2.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        g22Var2.setMeasuredDimension(size3, size4);
        y12 y12Var = w22Var.b2;
        w12 w12Var = w22Var.Q1;
        int i8 = size3 - (i6 << 1);
        Object[] objArr = !w22Var.k() && w22Var.K.w == 0 && Math.abs(w22Var.d0 - ((float) w22Var.r0())) < 1.0f;
        if (objArr != false && !w12Var.Q && !w12Var.e && !w12Var.R) {
            g22Var2.b0 = true;
            w12Var.k();
            g22Var2.b0 = false;
        }
        if (objArr != false && !y12Var.Q && !y12Var.e && !y12Var.R) {
            g22Var2.b0 = true;
            y12Var.k();
            g22Var2.b0 = false;
        }
        g22Var2.b0 = true;
        for (k22 k22Var : k22VarArr) {
            if (k22Var != null) {
                k22Var.n();
            }
        }
        g22Var2.b0 = false;
        if (!w22Var.v3 && (g22Var = w22Var.d) != null) {
            w22Var.v3 = true;
            g22Var.post(w22Var.w3);
        }
        int max2 = Math.max(w22Var.W.e, s22Var.c) + (w22Var.J ? w22Var.K1.getOwnEmojiSearchPadding() : 0);
        g22Var2.b0 = true;
        int i9 = 0;
        while (i9 < 2) {
            k22 k22Var2 = i9 == 0 ? w22Var.K1 : w22Var.L1;
            if (k22Var2 == null) {
                z = z3;
            } else {
                int imeMode = k22Var2.getImeMode();
                if (imeMode != i7) {
                    if (imeMode == 2) {
                        i5 = s22Var.d;
                        if (k22Var2.n) {
                            z = false;
                            k22Var2.f = w22Var.W.e;
                            k22Var2.h = 0;
                        } else {
                            k22Var2.f = nm.M(62.0f) + (i5 > 0 ? 0 : max2);
                            if (i5 > 0) {
                                z = false;
                                max = 0;
                            } else {
                                z = false;
                                max = Math.max(0, s22Var.c - w22Var.W.e);
                            }
                            k22Var2.h = max;
                        }
                        k22Var2.M(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (k22Var2.n) {
                    }
                    k22Var2.M(i8, size4 - i5);
                } else {
                    if (w22Var.x0()) {
                        i5 = w22Var.e0;
                        if (i5 < 0) {
                            i5 = w22Var.W.g;
                        }
                        if (k22Var2.n) {
                        }
                        k22Var2.M(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (k22Var2.n) {
                    }
                    k22Var2.M(i8, size4 - i5);
                }
            }
            i9++;
            z3 = z;
            i7 = 1;
        }
        boolean z4 = z3;
        g22Var2.b0 = z4;
        int childCount = g22Var2.getChildCount();
        int i10 = z4 ? 1 : 0;
        while (i10 < childCount) {
            View childAt = g22Var2.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == w22Var.h1 || childAt == w22Var.n2) {
                    i3 = i8;
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    wz wzVar = w22Var.W;
                    int i11 = wzVar.c;
                    int i12 = wzVar.e;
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
                                i4 = w22Var.e0;
                                if (i4 < 0) {
                                    i4 = w22Var.W.g;
                                }
                                if (i4 > 0) {
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        }
                    }
                    if ((w12Var == null || !w12Var.n(childAt)) && (y12Var == null || !y12Var.n(childAt))) {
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
                    if (w12Var.n(childAt) || y12Var.n(childAt)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (z2) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                    } else if (!nm.E && !w22Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (w22Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(200.0f), getPaddingTop() + (size4 - w22Var.W.c)), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - w22Var.W.c), TLObject.FLAG_30));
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
        w22 w22Var = this.e0;
        in0 in0Var = w22Var.M1;
        if (in0Var != null) {
            wz wzVar = w22Var.W;
            in0Var.u(nm.M(29.0f), nm.M(29.0f), wzVar.i, wzVar.h, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        w22 w22Var = this.e0;
        if (w22Var.K1.v(motionEvent)) {
            return true;
        }
        return !w22Var.Q && super.onTouchEvent(motionEvent);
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
        w22 w22Var = this.e0;
        t12 t12Var = w22Var.E2;
        yz yzVar = w22Var.i3;
        byte b = w22Var.H;
        if (b == 0) {
            this.c0 = f;
        }
        if (b == 1) {
            yzVar.t = Math.max(0.0f, -f);
        } else if (w22Var.X3 == null) {
            yzVar.t = 0.0f;
        }
        if (w22Var.H == 1) {
            k22 k22Var = w22Var.K1;
            if (f < 0.0f) {
                k22Var.setTranslationY(f);
                t12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                k22Var.setTranslationY(0.0f);
                t12Var.setTranslationY(((f / this.c0) * t12Var.getMeasuredHeight()) + (-f));
            }
            w22Var.d.invalidate();
        }
        super.setTranslationY(f + w22Var.H1);
        if (w22Var.H != 1) {
            w22Var.K1.u();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
