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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class k22 extends mwa {
    public int U;
    public boolean V;
    public float W;
    public final Paint a0;
    public final /* synthetic */ b32 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k22(b32 b32Var, Context context) {
        super(context, null);
        this.b0 = b32Var;
        this.a0 = new Paint();
    }

    @Override // mwa
    public final int J() {
        gz gzVar = this.b0.T;
        int max = Math.max(0, gzVar.g - gzVar.e);
        int i = max >= bm.M(20.0f) ? max : 0;
        this.f = i;
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        b32 b32Var;
        yxb yxbVar;
        float f;
        yxb yxbVar2;
        int max;
        int measuredHeight;
        int i;
        RectF rectF;
        int i2;
        int i3;
        b32 b32Var2 = this.b0;
        int i4 = b32Var2.w;
        rm0 rm0Var = b32Var2.J1;
        yxb yxbVar3 = b32Var2.a;
        if (b32Var2.H1 != null) {
            iz izVar = b32Var2.f3;
            if (izVar.x) {
                float M = bm.M(1.0f) + izVar.u;
                b32Var2.e(izVar.h, -izVar.c, izVar.i, M, canvas);
                if (izVar.v > 0.0f) {
                    int M2 = bm.M(24.0f);
                    float f2 = M2;
                    b32Var2.e(izVar.h, M, r2 + M2, izVar.u + f2, canvas);
                    b32Var2.e(r2 - M2, M, izVar.i, izVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                b32Var2.e(izVar.h, -izVar.c, izVar.i, bm.M(45.0f) + izVar.e, canvas);
                canvas2 = canvas;
            }
            b32Var = b32Var2;
            float f3 = 1.0f - b32Var.g4;
            wy wyVar = b32Var.b4;
            iz izVar2 = b32Var.f3;
            int measuredWidth = getMeasuredWidth();
            int u0 = cyb.u0(cyb.rj, yxbVar3);
            RectF rectF2 = b32Var.q4 ? b32Var.o4 : null;
            RectF rectF3 = wyVar.e;
            int i5 = wyVar.b;
            f = 0.0f;
            Paint paint = wyVar.d;
            int round = Math.round(izVar2.u);
            if (rectF2 == null) {
                wyVar.b(canvas2, izVar2, measuredWidth, round);
                i2 = u0;
                i3 = round;
                i = i5;
                yxbVar = yxbVar3;
                rectF = rectF3;
            } else {
                float v = ps9.v(45.0f, izVar2.e, i5);
                float f4 = round - i5;
                float f5 = measuredWidth;
                i = i5;
                RectF rectF4 = rectF2;
                yxbVar = yxbVar3;
                rectF = rectF3;
                i2 = u0;
                i3 = round;
                wyVar.c(canvas2, izVar2, measuredWidth, i3, 0.0f, f4, f5, rectF2.top);
                canvas2 = canvas;
                wyVar.c(canvas2, izVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, v);
                wyVar.c(canvas2, izVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                wyVar.c(canvas2, izVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * izVar2.v);
            if (alpha > 0) {
                float M3 = bm.M(20.0f) + (i3 - i);
                int M4 = bm.M(36.0f);
                rectF.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, bm.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            b32Var = b32Var2;
            yxbVar = yxbVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (rm0Var != null && b32Var.H.w > 0) {
            lx3 j0 = b32Var.j0();
            o54 emojiView = (j0 == null || !j0.e) ? null : j0.getEmojiView();
            if (emojiView != null && ((!emojiView.isLaidOut() || emojiView.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - b32Var.a0)) < getMeasuredHeight())) {
                canvas2.save();
                rm0Var.setBounds(i4, measuredHeight, getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(rm0Var.m());
                rm0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i6 = b32Var.T.e;
        if (rm0Var == null || i6 <= 0 || bm.S0(i6) <= f) {
            return;
        }
        int i7 = 0;
        while (i7 < 2) {
            lx3 lx3Var = i7 == 0 ? b32Var.N1 : b32Var.Y1;
            o54 emojiView2 = lx3Var != null ? lx3Var.getEmojiView() : null;
            if (emojiView2 == null || emojiView2.getVisibility() != 0 || (max = Math.max(getMeasuredHeight() - i6, (int) emojiView2.getY())) >= getMeasuredHeight()) {
                yxbVar2 = yxbVar;
            } else {
                yxbVar2 = yxbVar;
                int p1 = cyb.p1(bm.S0(i6), cyb.u0(cyb.tf, yxbVar2));
                Paint paint2 = this.a0;
                paint2.setColor(p1);
                canvas2.save();
                rm0Var.setBounds(i4, (int) emojiView2.getY(), getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(rm0Var.m());
                canvas.drawRect(i4, max, getMeasuredWidth() - i4, getMeasuredHeight(), paint2);
                canvas.restore();
            }
            i7++;
            canvas2 = canvas;
            yxbVar = yxbVar2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        b32 b32Var = this.b0;
        int i = b32Var.w;
        bva bvaVar = b32Var.h2;
        iz izVar = b32Var.f3;
        rm0 rm0Var = b32Var.J1;
        if (view instanceof p22) {
            if (view.getAlpha() <= 0.0f) {
                return false;
            }
            if (!izVar.m) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            b32Var.b4.a(canvas, izVar);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != b32Var.g2 && view != bvaVar) {
            if (!(view instanceof o54) || rm0Var == null) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            rm0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
            canvas.clipPath(rm0Var.m());
            rm0Var.draw(canvas);
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        }
        float alpha = view.getAlpha();
        if (alpha <= 0.0f) {
            return false;
        }
        if (alpha >= 1.0f || view == bvaVar) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(view.getX(), (izVar.u - b32Var.s) + bm.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
        boolean drawChild3 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        b32 b32Var = this.b0;
        if (!b32Var.H1.w(motionEvent)) {
            if (motionEvent.getAction() == 0 && b32Var.f3.b[0] != 0) {
                if (b32Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (b32Var.H1.A()) {
                        b32Var.dismiss();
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
    @Override // mwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        y12 y12Var;
        b22 b22Var;
        View[] g0;
        int i11 = this.U;
        int i12 = i3 - i;
        b32 b32Var = this.b0;
        if (i11 != i12) {
            this.U = i12;
            wy1 wy1Var = b32Var.m1;
            if (wy1Var != null && !wy1Var.u0) {
                wy1Var.dismiss();
            }
        }
        int childCount = getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            b32Var.k3.set(i, i2, i3, i4);
            setSystemGestureExclusionRects(b32Var.j3);
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                gz gzVar = b32Var.T;
                int i14 = gzVar.c;
                int i15 = gzVar.e;
                if (childAt instanceof p22) {
                    p22 p22Var = (p22) childAt;
                    if (p22Var.r) {
                        i14 = 0;
                    }
                    if (p22Var.n) {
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
                int i17 = i16 & rv7.w1;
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
                        if (childAt != b32Var.g2 || childAt == b32Var.h2 || childAt == b32Var.e1 || childAt == b32Var.k2) {
                            i10 = 0;
                        }
                        y12Var = b32Var.N1;
                        if ((y12Var != null || !y12Var.n(childAt)) && ((b22Var = b32Var.Y1) == null || !b22Var.n(childAt))) {
                            for (p22 p22Var2 : b32Var.F1) {
                                if (p22Var2 == null || p22Var2.getOwnEmojiPanelView() != childAt) {
                                }
                            }
                            if (childAt == b32Var.G4 && b32Var.h1) {
                                i10 = b32Var.T.c + b32Var.N0();
                            }
                            g0 = b32Var.g0();
                            if (g0 != null) {
                                int length = g0.length;
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= length) {
                                        break;
                                    }
                                    if (g0[i19] == childAt) {
                                        v12 v12Var = b32Var.B2;
                                        x22 x22Var = b32Var.o3;
                                        i10 -= childAt == v12Var ? x22Var.b : x22Var.a;
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                            childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                        }
                        i10 = getMeasuredHeight() - childAt.getMeasuredHeight();
                        g0 = b32Var.g0();
                        if (g0 != null) {
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = ((((i4 - i15) - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != b32Var.g2) {
                    }
                    i10 = 0;
                    y12Var = b32Var.N1;
                    if (y12Var != null) {
                    }
                    while (r11 < r10) {
                    }
                    if (childAt == b32Var.G4) {
                        i10 = b32Var.T.c + b32Var.N0();
                    }
                    g0 = b32Var.g0();
                    if (g0 != null) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = ((i12 - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = b32Var.w;
                }
                i7 = i5 - i6;
                if (i17 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != b32Var.g2) {
                }
                i10 = 0;
                y12Var = b32Var.N1;
                if (y12Var != null) {
                }
                while (r11 < r10) {
                }
                if (childAt == b32Var.G4) {
                }
                g0 = b32Var.g0();
                if (g0 != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
        K();
        b32Var.q1(b32Var.H1, 0);
        b32Var.q1(b32Var.I1, 0);
        if (b32Var.v3) {
            b32Var.h1(b32Var.x0());
        }
        if (b32Var.h1) {
            b32Var.l1();
        }
        b32Var.n1(b32Var.a0);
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
        k22 k22Var;
        k22 k22Var2 = this;
        b32 b32Var = k22Var2.b0;
        p22[] p22VarArr = b32Var.F1;
        boolean z2 = b32Var.l1;
        x22 x22Var = b32Var.o3;
        int i6 = b32Var.w;
        int size = k22Var2.getLayoutParams().height > 0 ? k22Var2.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i7 = 1;
        boolean z3 = false;
        if (!z2) {
            k22Var2.V = true;
            k22Var2.setPadding(i6, 0, i6, 0);
            k22Var2.V = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (i6 << 1);
        k22Var2.V = true;
        int min = (int) (size2 / Math.min(4.5f, b32Var.E2.b()));
        if (b32Var.c3 != min) {
            b32Var.c3 = min;
            bm.f3(new hp1(k22Var2, (byte) 21));
        }
        k22Var2.V = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        k22Var2.setMeasuredDimension(size3, size4);
        b22 b22Var = b32Var.Y1;
        y12 y12Var = b32Var.N1;
        int i8 = size3 - (i6 << 1);
        Object[] objArr = !b32Var.k() && b32Var.H.w == 0 && Math.abs(b32Var.a0 - ((float) b32Var.r0())) < 1.0f;
        if (objArr != false && !y12Var.N && !y12Var.e && !y12Var.O) {
            k22Var2.V = true;
            y12Var.k();
            k22Var2.V = false;
        }
        if (objArr != false && !b22Var.N && !b22Var.e && !b22Var.O) {
            k22Var2.V = true;
            b22Var.k();
            k22Var2.V = false;
        }
        k22Var2.V = true;
        for (p22 p22Var : p22VarArr) {
            if (p22Var != null) {
                p22Var.n();
            }
        }
        k22Var2.V = false;
        if (!b32Var.s3 && (k22Var = b32Var.d) != null) {
            b32Var.s3 = true;
            k22Var.post(b32Var.t3);
        }
        int max2 = Math.max(b32Var.T.e, x22Var.c) + (b32Var.G ? b32Var.H1.getOwnEmojiSearchPadding() : 0);
        k22Var2.V = true;
        int i9 = 0;
        while (i9 < 2) {
            p22 p22Var2 = i9 == 0 ? b32Var.H1 : b32Var.I1;
            if (p22Var2 == null) {
                z = z3;
            } else {
                int imeMode = p22Var2.getImeMode();
                if (imeMode != i7) {
                    if (imeMode == 2) {
                        i5 = x22Var.d;
                        if (p22Var2.n) {
                            z = false;
                            p22Var2.f = b32Var.T.e;
                            p22Var2.h = 0;
                        } else {
                            p22Var2.f = bm.M(62.0f) + (i5 > 0 ? 0 : max2);
                            if (i5 > 0) {
                                z = false;
                                max = 0;
                            } else {
                                z = false;
                                max = Math.max(0, x22Var.c - b32Var.T.e);
                            }
                            p22Var2.h = max;
                        }
                        p22Var2.O(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (p22Var2.n) {
                    }
                    p22Var2.O(i8, size4 - i5);
                } else {
                    if (b32Var.x0()) {
                        i5 = b32Var.b0;
                        if (i5 < 0) {
                            i5 = b32Var.T.g;
                        }
                        if (p22Var2.n) {
                        }
                        p22Var2.O(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (p22Var2.n) {
                    }
                    p22Var2.O(i8, size4 - i5);
                }
            }
            i9++;
            z3 = z;
            i7 = 1;
        }
        boolean z4 = z3;
        k22Var2.V = z4;
        int childCount = k22Var2.getChildCount();
        int i10 = z4 ? 1 : 0;
        while (i10 < childCount) {
            View childAt = k22Var2.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == b32Var.e1 || childAt == b32Var.k2) {
                    i3 = i8;
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    gz gzVar = b32Var.T;
                    int i11 = gzVar.c;
                    int i12 = gzVar.e;
                    if (childAt instanceof p22) {
                        p22 p22Var3 = (p22) childAt;
                        if (p22Var3.r) {
                            i11 = 0;
                        }
                        if (p22Var3.n) {
                            i12 = 0;
                        }
                        int imeMode2 = p22Var3.getImeMode();
                        if (imeMode2 != 1) {
                            if (imeMode2 == 2) {
                                i4 = x22Var.d;
                                if (i4 > 0) {
                                    i12 = i4;
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        } else {
                            if (b32Var.x0()) {
                                i4 = b32Var.b0;
                                if (i4 < 0) {
                                    i4 = b32Var.T.g;
                                }
                                if (i4 > 0) {
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        }
                    }
                    if ((y12Var == null || !y12Var.n(childAt)) && (b22Var == null || !b22Var.n(childAt))) {
                        int length = p22VarArr.length;
                        int i13 = 0;
                        while (i13 < length) {
                            p22 p22Var4 = p22VarArr[i13];
                            int i14 = length;
                            if (p22Var4 == null || p22Var4.getOwnEmojiPanelView() != childAt) {
                                i13++;
                                length = i14;
                            }
                        }
                        int i15 = i11 + i12;
                        i3 = i8;
                        measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i15);
                    }
                    if (y12Var.n(childAt) || b22Var.n(childAt)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (z2) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                    } else if (!bm.E && !b32Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (b32Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(200.0f), getPaddingTop() + (size4 - b32Var.T.c)), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - b32Var.T.c), TLObject.FLAG_30));
                    }
                }
                i10++;
                k22Var2 = this;
                i8 = i3;
            }
            i3 = i8;
            i10++;
            k22Var2 = this;
            i8 = i3;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        b32 b32Var = this.b0;
        rm0 rm0Var = b32Var.J1;
        if (rm0Var != null) {
            gz gzVar = b32Var.T;
            rm0Var.u(bm.M(29.0f), bm.M(29.0f), gzVar.i, gzVar.h, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b32 b32Var = this.b0;
        if (b32Var.H1.w(motionEvent)) {
            return true;
        }
        return !b32Var.N && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.V) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        b32 b32Var = this.b0;
        v12 v12Var = b32Var.B2;
        iz izVar = b32Var.f3;
        byte b = b32Var.E;
        if (b == 0) {
            this.W = f;
        }
        if (b == 1) {
            izVar.t = Math.max(0.0f, -f);
        } else if (b32Var.U3 == null) {
            izVar.t = 0.0f;
        }
        if (b32Var.E == 1) {
            p22 p22Var = b32Var.H1;
            if (f < 0.0f) {
                p22Var.setTranslationY(f);
                v12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                p22Var.setTranslationY(0.0f);
                v12Var.setTranslationY(((f / this.W) * v12Var.getMeasuredHeight()) + (-f));
            }
            b32Var.d.invalidate();
        }
        super.setTranslationY(f + b32Var.E1);
        if (b32Var.E != 1) {
            b32Var.H1.v();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
