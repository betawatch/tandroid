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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class f22 extends zua {
    public int a0;
    public boolean b0;
    public float c0;
    public final Paint d0;
    public final /* synthetic */ v22 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f22(v22 v22Var, Context context) {
        super(context, null);
        this.e0 = v22Var;
        this.d0 = new Paint();
    }

    @Override // zua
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
        v22 v22Var;
        wie wieVar;
        float f;
        wie wieVar2;
        int max;
        int measuredHeight;
        int i;
        RectF rectF;
        int i2;
        int i3;
        v22 v22Var2 = this.e0;
        int i4 = v22Var2.w;
        in0 in0Var = v22Var2.M1;
        wie wieVar3 = v22Var2.a;
        if (v22Var2.K1 != null) {
            yz yzVar = v22Var2.i3;
            if (yzVar.x) {
                float M = nm.M(1.0f) + yzVar.u;
                v22Var2.e(yzVar.h, -yzVar.c, yzVar.i, M, canvas);
                if (yzVar.v > 0.0f) {
                    int M2 = nm.M(24.0f);
                    float f2 = M2;
                    v22Var2.e(yzVar.h, M, r2 + M2, yzVar.u + f2, canvas);
                    v22Var2.e(r2 - M2, M, yzVar.i, yzVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                v22Var2.e(yzVar.h, -yzVar.c, yzVar.i, nm.M(45.0f) + yzVar.e, canvas);
                canvas2 = canvas;
            }
            v22Var = v22Var2;
            float f3 = 1.0f - v22Var.j4;
            lz lzVar = v22Var.e4;
            yz yzVar2 = v22Var.i3;
            int measuredWidth = getMeasuredWidth();
            int u0 = aje.u0(aje.rj, wieVar3);
            RectF rectF2 = v22Var.t4 ? v22Var.r4 : null;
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
                wieVar = wieVar3;
                rectF = rectF3;
            } else {
                float v = g59.v(45.0f, yzVar2.e, i5);
                float f4 = round - i5;
                float f5 = measuredWidth;
                i = i5;
                RectF rectF4 = rectF2;
                wieVar = wieVar3;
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
            v22Var = v22Var2;
            wieVar = wieVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (in0Var != null && v22Var.K.w > 0) {
            zx3 j0 = v22Var.j0();
            t54 emojiView = (j0 == null || !j0.e) ? null : j0.getEmojiView();
            if (emojiView != null && ((!emojiView.isLaidOut() || emojiView.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - v22Var.d0)) < getMeasuredHeight())) {
                canvas2.save();
                in0Var.setBounds(i4, measuredHeight, getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(in0Var.m());
                in0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i6 = v22Var.W.e;
        if (in0Var == null || i6 <= 0 || nm.T0(i6) <= f) {
            return;
        }
        int i7 = 0;
        while (i7 < 2) {
            zx3 zx3Var = i7 == 0 ? v22Var.Q1 : v22Var.b2;
            t54 emojiView2 = zx3Var != null ? zx3Var.getEmojiView() : null;
            if (emojiView2 == null || emojiView2.getVisibility() != 0 || (max = Math.max(getMeasuredHeight() - i6, (int) emojiView2.getY())) >= getMeasuredHeight()) {
                wieVar2 = wieVar;
            } else {
                wieVar2 = wieVar;
                int q1 = aje.q1(nm.T0(i6), aje.u0(aje.tf, wieVar2));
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
            wieVar = wieVar2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        v22 v22Var = this.e0;
        int i = v22Var.w;
        mta mtaVar = v22Var.k2;
        yz yzVar = v22Var.i3;
        in0 in0Var = v22Var.M1;
        if (view instanceof j22) {
            if (view.getAlpha() <= 0.0f) {
                return false;
            }
            if (!yzVar.m) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            v22Var.e4.a(canvas, yzVar);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != v22Var.j2 && view != mtaVar) {
            if (!(view instanceof t54) || in0Var == null) {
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
        if (alpha >= 1.0f || view == mtaVar) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(view.getX(), (yzVar.u - v22Var.s) + nm.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
        boolean drawChild3 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        v22 v22Var = this.e0;
        if (!v22Var.K1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && v22Var.i3.b[0] != 0) {
                if (v22Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (v22Var.K1.z()) {
                        v22Var.dismiss();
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
    @Override // zua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        v12 v12Var;
        x12 x12Var;
        View[] g0;
        int i11 = this.a0;
        int i12 = i3 - i;
        v22 v22Var = this.e0;
        if (i11 != i12) {
            this.a0 = i12;
            ry1 ry1Var = v22Var.p1;
            if (ry1Var != null && !ry1Var.x0) {
                ry1Var.dismiss();
            }
        }
        int childCount = getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            v22Var.n3.set(i, i2, i3, i4);
            setSystemGestureExclusionRects(v22Var.m3);
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                wz wzVar = v22Var.W;
                int i14 = wzVar.c;
                int i15 = wzVar.e;
                if (childAt instanceof j22) {
                    j22 j22Var = (j22) childAt;
                    if (j22Var.r) {
                        i14 = 0;
                    }
                    if (j22Var.n) {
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
                int i17 = i16 & yv7.w1;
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
                        if (childAt != v22Var.j2 || childAt == v22Var.k2 || childAt == v22Var.h1 || childAt == v22Var.n2) {
                            i10 = 0;
                        }
                        v12Var = v22Var.Q1;
                        if ((v12Var != null || !v12Var.n(childAt)) && ((x12Var = v22Var.b2) == null || !x12Var.n(childAt))) {
                            for (j22 j22Var2 : v22Var.I1) {
                                if (j22Var2 == null || j22Var2.getOwnEmojiPanelView() != childAt) {
                                }
                            }
                            if (childAt == v22Var.J4 && v22Var.k1) {
                                i10 = v22Var.W.c + v22Var.N0();
                            }
                            g0 = v22Var.g0();
                            if (g0 != null) {
                                int length = g0.length;
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= length) {
                                        break;
                                    }
                                    if (g0[i19] == childAt) {
                                        s12 s12Var = v22Var.E2;
                                        r22 r22Var = v22Var.r3;
                                        i10 -= childAt == s12Var ? r22Var.b : r22Var.a;
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                            childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                        }
                        i10 = getMeasuredHeight() - childAt.getMeasuredHeight();
                        g0 = v22Var.g0();
                        if (g0 != null) {
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = ((((i4 - i15) - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != v22Var.j2) {
                    }
                    i10 = 0;
                    v12Var = v22Var.Q1;
                    if (v12Var != null) {
                    }
                    while (r11 < r10) {
                    }
                    if (childAt == v22Var.J4) {
                        i10 = v22Var.W.c + v22Var.N0();
                    }
                    g0 = v22Var.g0();
                    if (g0 != null) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = ((i12 - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = v22Var.w;
                }
                i7 = i5 - i6;
                if (i17 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != v22Var.j2) {
                }
                i10 = 0;
                v12Var = v22Var.Q1;
                if (v12Var != null) {
                }
                while (r11 < r10) {
                }
                if (childAt == v22Var.J4) {
                }
                g0 = v22Var.g0();
                if (g0 != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
        K();
        v22Var.q1(v22Var.K1, 0);
        v22Var.q1(v22Var.L1, 0);
        if (v22Var.y3) {
            v22Var.h1(v22Var.x0());
        }
        if (v22Var.k1) {
            v22Var.l1();
        }
        v22Var.n1(v22Var.d0);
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
        v22 v22Var = f22Var2.e0;
        j22[] j22VarArr = v22Var.I1;
        boolean z2 = v22Var.o1;
        r22 r22Var = v22Var.r3;
        int i6 = v22Var.w;
        int size = f22Var2.getLayoutParams().height > 0 ? f22Var2.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i7 = 1;
        boolean z3 = false;
        if (!z2) {
            f22Var2.b0 = true;
            f22Var2.setPadding(i6, 0, i6, 0);
            f22Var2.b0 = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (i6 << 1);
        f22Var2.b0 = true;
        int min = (int) (size2 / Math.min(4.5f, v22Var.H2.b()));
        if (v22Var.f3 != min) {
            v22Var.f3 = min;
            nm.h3(new ep1(f22Var2, (byte) 23));
        }
        f22Var2.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        f22Var2.setMeasuredDimension(size3, size4);
        x12 x12Var = v22Var.b2;
        v12 v12Var = v22Var.Q1;
        int i8 = size3 - (i6 << 1);
        Object[] objArr = !v22Var.k() && v22Var.K.w == 0 && Math.abs(v22Var.d0 - ((float) v22Var.r0())) < 1.0f;
        if (objArr != false && !v12Var.Q && !v12Var.e && !v12Var.R) {
            f22Var2.b0 = true;
            v12Var.k();
            f22Var2.b0 = false;
        }
        if (objArr != false && !x12Var.Q && !x12Var.e && !x12Var.R) {
            f22Var2.b0 = true;
            x12Var.k();
            f22Var2.b0 = false;
        }
        f22Var2.b0 = true;
        for (j22 j22Var : j22VarArr) {
            if (j22Var != null) {
                j22Var.n();
            }
        }
        f22Var2.b0 = false;
        if (!v22Var.v3 && (f22Var = v22Var.d) != null) {
            v22Var.v3 = true;
            f22Var.post(v22Var.w3);
        }
        int max2 = Math.max(v22Var.W.e, r22Var.c) + (v22Var.J ? v22Var.K1.getOwnEmojiSearchPadding() : 0);
        f22Var2.b0 = true;
        int i9 = 0;
        while (i9 < 2) {
            j22 j22Var2 = i9 == 0 ? v22Var.K1 : v22Var.L1;
            if (j22Var2 == null) {
                z = z3;
            } else {
                int imeMode = j22Var2.getImeMode();
                if (imeMode != i7) {
                    if (imeMode == 2) {
                        i5 = r22Var.d;
                        if (j22Var2.n) {
                            z = false;
                            j22Var2.f = v22Var.W.e;
                            j22Var2.h = 0;
                        } else {
                            j22Var2.f = nm.M(62.0f) + (i5 > 0 ? 0 : max2);
                            if (i5 > 0) {
                                z = false;
                                max = 0;
                            } else {
                                z = false;
                                max = Math.max(0, r22Var.c - v22Var.W.e);
                            }
                            j22Var2.h = max;
                        }
                        j22Var2.M(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (j22Var2.n) {
                    }
                    j22Var2.M(i8, size4 - i5);
                } else {
                    if (v22Var.x0()) {
                        i5 = v22Var.e0;
                        if (i5 < 0) {
                            i5 = v22Var.W.g;
                        }
                        if (j22Var2.n) {
                        }
                        j22Var2.M(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (j22Var2.n) {
                    }
                    j22Var2.M(i8, size4 - i5);
                }
            }
            i9++;
            z3 = z;
            i7 = 1;
        }
        boolean z4 = z3;
        f22Var2.b0 = z4;
        int childCount = f22Var2.getChildCount();
        int i10 = z4 ? 1 : 0;
        while (i10 < childCount) {
            View childAt = f22Var2.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == v22Var.h1 || childAt == v22Var.n2) {
                    i3 = i8;
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    wz wzVar = v22Var.W;
                    int i11 = wzVar.c;
                    int i12 = wzVar.e;
                    if (childAt instanceof j22) {
                        j22 j22Var3 = (j22) childAt;
                        if (j22Var3.r) {
                            i11 = 0;
                        }
                        if (j22Var3.n) {
                            i12 = 0;
                        }
                        int imeMode2 = j22Var3.getImeMode();
                        if (imeMode2 != 1) {
                            if (imeMode2 == 2) {
                                i4 = r22Var.d;
                                if (i4 > 0) {
                                    i12 = i4;
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        } else {
                            if (v22Var.x0()) {
                                i4 = v22Var.e0;
                                if (i4 < 0) {
                                    i4 = v22Var.W.g;
                                }
                                if (i4 > 0) {
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        }
                    }
                    if ((v12Var == null || !v12Var.n(childAt)) && (x12Var == null || !x12Var.n(childAt))) {
                        int length = j22VarArr.length;
                        int i13 = 0;
                        while (i13 < length) {
                            j22 j22Var4 = j22VarArr[i13];
                            int i14 = length;
                            if (j22Var4 == null || j22Var4.getOwnEmojiPanelView() != childAt) {
                                i13++;
                                length = i14;
                            }
                        }
                        int i15 = i11 + i12;
                        i3 = i8;
                        measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i15);
                    }
                    if (v12Var.n(childAt) || x12Var.n(childAt)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (z2) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                    } else if (!nm.E && !v22Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (v22Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(200.0f), getPaddingTop() + (size4 - v22Var.W.c)), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - v22Var.W.c), TLObject.FLAG_30));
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
        v22 v22Var = this.e0;
        in0 in0Var = v22Var.M1;
        if (in0Var != null) {
            wz wzVar = v22Var.W;
            in0Var.u(nm.M(29.0f), nm.M(29.0f), wzVar.i, wzVar.h, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        v22 v22Var = this.e0;
        if (v22Var.K1.v(motionEvent)) {
            return true;
        }
        return !v22Var.Q && super.onTouchEvent(motionEvent);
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
        v22 v22Var = this.e0;
        s12 s12Var = v22Var.E2;
        yz yzVar = v22Var.i3;
        byte b = v22Var.H;
        if (b == 0) {
            this.c0 = f;
        }
        if (b == 1) {
            yzVar.t = Math.max(0.0f, -f);
        } else if (v22Var.X3 == null) {
            yzVar.t = 0.0f;
        }
        if (v22Var.H == 1) {
            j22 j22Var = v22Var.K1;
            if (f < 0.0f) {
                j22Var.setTranslationY(f);
                s12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                j22Var.setTranslationY(0.0f);
                s12Var.setTranslationY(((f / this.c0) * s12Var.getMeasuredHeight()) + (-f));
            }
            v22Var.d.invalidate();
        }
        super.setTranslationY(f + v22Var.H1);
        if (v22Var.H != 1) {
            v22Var.K1.u();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
