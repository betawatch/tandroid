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

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class o22 extends hva {
    public int T;
    public boolean U;
    public float V;
    public final Paint W;
    public final /* synthetic */ f32 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o22(f32 f32Var, Context context) {
        super(context, null);
        this.a0 = f32Var;
        this.W = new Paint();
    }

    @Override // hva
    public final int J() {
        hz hzVar = this.a0.T;
        int max = Math.max(0, hzVar.g - hzVar.e);
        int i = max >= bm.M(20.0f) ? max : 0;
        this.f = i;
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        f32 f32Var;
        iwb iwbVar;
        float f;
        iwb iwbVar2;
        int max;
        int measuredHeight;
        int i;
        RectF rectF;
        int i2;
        int i3;
        f32 f32Var2 = this.a0;
        int i4 = f32Var2.w;
        qm0 qm0Var = f32Var2.J1;
        iwb iwbVar3 = f32Var2.a;
        if (f32Var2.H1 != null) {
            jz jzVar = f32Var2.f3;
            if (jzVar.x) {
                float M = bm.M(1.0f) + jzVar.u;
                f32Var2.e(jzVar.h, -jzVar.c, jzVar.i, M, canvas);
                if (jzVar.v > 0.0f) {
                    int M2 = bm.M(24.0f);
                    float f2 = M2;
                    f32Var2.e(jzVar.h, M, r2 + M2, jzVar.u + f2, canvas);
                    f32Var2.e(r2 - M2, M, jzVar.i, jzVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                f32Var2.e(jzVar.h, -jzVar.c, jzVar.i, bm.M(45.0f) + jzVar.e, canvas);
                canvas2 = canvas;
            }
            f32Var = f32Var2;
            float f3 = 1.0f - f32Var.g4;
            wy wyVar = f32Var.b4;
            jz jzVar2 = f32Var.f3;
            int measuredWidth = getMeasuredWidth();
            int w0 = nwb.w0(nwb.xj, iwbVar3);
            RectF rectF2 = f32Var.q4 ? f32Var.o4 : null;
            RectF rectF3 = wyVar.e;
            int i5 = wyVar.b;
            f = 0.0f;
            Paint paint = wyVar.d;
            int round = Math.round(jzVar2.u);
            if (rectF2 == null) {
                wyVar.b(canvas2, jzVar2, measuredWidth, round);
                i2 = w0;
                i3 = round;
                i = i5;
                iwbVar = iwbVar3;
                rectF = rectF3;
            } else {
                float w = op9.w(45.0f, jzVar2.e, i5);
                float f4 = round - i5;
                float f5 = measuredWidth;
                i = i5;
                RectF rectF4 = rectF2;
                iwbVar = iwbVar3;
                rectF = rectF3;
                i2 = w0;
                i3 = round;
                wyVar.c(canvas2, jzVar2, measuredWidth, i3, 0.0f, f4, f5, rectF2.top);
                canvas2 = canvas;
                wyVar.c(canvas2, jzVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, w);
                wyVar.c(canvas2, jzVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                wyVar.c(canvas2, jzVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * jzVar2.v);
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
            f32Var = f32Var2;
            iwbVar = iwbVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (qm0Var != null && f32Var.H.w > 0) {
            xw3 j0 = f32Var.j0();
            a54 emojiView = (j0 == null || !j0.e) ? null : j0.getEmojiView();
            if (emojiView != null && ((!emojiView.isLaidOut() || emojiView.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - f32Var.a0)) < getMeasuredHeight())) {
                canvas2.save();
                qm0Var.setBounds(i4, measuredHeight, getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(qm0Var.m());
                qm0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i6 = f32Var.T.e;
        if (qm0Var == null || i6 <= 0 || bm.S0(i6) <= f) {
            return;
        }
        int i7 = 0;
        while (i7 < 2) {
            xw3 xw3Var = i7 == 0 ? f32Var.N1 : f32Var.Y1;
            a54 emojiView2 = xw3Var != null ? xw3Var.getEmojiView() : null;
            if (emojiView2 == null || emojiView2.getVisibility() != 0 || (max = Math.max(getMeasuredHeight() - i6, (int) emojiView2.getY())) >= getMeasuredHeight()) {
                iwbVar2 = iwbVar;
            } else {
                iwbVar2 = iwbVar;
                int r1 = nwb.r1(bm.S0(i6), nwb.w0(nwb.zf, iwbVar2));
                Paint paint2 = this.W;
                paint2.setColor(r1);
                canvas2.save();
                qm0Var.setBounds(i4, (int) emojiView2.getY(), getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(qm0Var.m());
                canvas.drawRect(i4, max, getMeasuredWidth() - i4, getMeasuredHeight(), paint2);
                canvas.restore();
            }
            i7++;
            canvas2 = canvas;
            iwbVar = iwbVar2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        f32 f32Var = this.a0;
        int i = f32Var.w;
        xta xtaVar = f32Var.h2;
        jz jzVar = f32Var.f3;
        qm0 qm0Var = f32Var.J1;
        if (view instanceof t22) {
            if (view.getAlpha() <= 0.0f) {
                return false;
            }
            if (!jzVar.m) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            f32Var.b4.a(canvas, jzVar);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != f32Var.g2 && view != xtaVar) {
            if (!(view instanceof a54) || qm0Var == null) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            qm0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
            canvas.clipPath(qm0Var.m());
            qm0Var.draw(canvas);
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        }
        float alpha = view.getAlpha();
        if (alpha <= 0.0f) {
            return false;
        }
        if (alpha >= 1.0f || view == xtaVar) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(view.getX(), (jzVar.u - f32Var.s) + bm.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
        boolean drawChild3 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        f32 f32Var = this.a0;
        if (!f32Var.H1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && f32Var.f3.b[0] != 0) {
                if (f32Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (f32Var.H1.z()) {
                        f32Var.dismiss();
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
    @Override // hva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        c22 c22Var;
        f22 f22Var;
        View[] g0;
        int i11 = this.T;
        int i12 = i3 - i;
        f32 f32Var = this.a0;
        if (i11 != i12) {
            this.T = i12;
            az1 az1Var = f32Var.m1;
            if (az1Var != null && !az1Var.u0) {
                az1Var.dismiss();
            }
        }
        int childCount = getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            f32Var.k3.set(i, i2, i3, i4);
            setSystemGestureExclusionRects(f32Var.j3);
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                hz hzVar = f32Var.T;
                int i14 = hzVar.c;
                int i15 = hzVar.e;
                if (childAt instanceof t22) {
                    t22 t22Var = (t22) childAt;
                    if (t22Var.r) {
                        i14 = 0;
                    }
                    if (t22Var.n) {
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
                int i17 = i16 & dv7.w1;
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
                            i8 = bh4.f(i4, i15, i2, measuredHeight);
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != f32Var.g2 || childAt == f32Var.h2 || childAt == f32Var.e1 || childAt == f32Var.k2) {
                            i10 = 0;
                        }
                        c22Var = f32Var.N1;
                        if ((c22Var != null || !c22Var.n(childAt)) && ((f22Var = f32Var.Y1) == null || !f22Var.n(childAt))) {
                            for (t22 t22Var2 : f32Var.F1) {
                                if (t22Var2 == null || t22Var2.getOwnEmojiPanelView() != childAt) {
                                }
                            }
                            if (childAt == f32Var.G4 && f32Var.h1) {
                                i10 = f32Var.T.c + f32Var.N0();
                            }
                            g0 = f32Var.g0();
                            if (g0 != null) {
                                int length = g0.length;
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= length) {
                                        break;
                                    }
                                    if (g0[i19] == childAt) {
                                        z12 z12Var = f32Var.B2;
                                        b32 b32Var = f32Var.o3;
                                        i10 -= childAt == z12Var ? b32Var.b : b32Var.a;
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                            childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                        }
                        i10 = getMeasuredHeight() - childAt.getMeasuredHeight();
                        g0 = f32Var.g0();
                        if (g0 != null) {
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = ((((i4 - i15) - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != f32Var.g2) {
                    }
                    i10 = 0;
                    c22Var = f32Var.N1;
                    if (c22Var != null) {
                    }
                    while (r11 < r10) {
                    }
                    if (childAt == f32Var.G4) {
                        i10 = f32Var.T.c + f32Var.N0();
                    }
                    g0 = f32Var.g0();
                    if (g0 != null) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = ((i12 - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = f32Var.w;
                }
                i7 = i5 - i6;
                if (i17 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != f32Var.g2) {
                }
                i10 = 0;
                c22Var = f32Var.N1;
                if (c22Var != null) {
                }
                while (r11 < r10) {
                }
                if (childAt == f32Var.G4) {
                }
                g0 = f32Var.g0();
                if (g0 != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
        K();
        f32Var.q1(f32Var.H1, 0);
        f32Var.q1(f32Var.I1, 0);
        if (f32Var.v3) {
            f32Var.h1(f32Var.x0());
        }
        if (f32Var.h1) {
            f32Var.l1();
        }
        f32Var.n1(f32Var.a0);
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
        o22 o22Var;
        o22 o22Var2 = this;
        f32 f32Var = o22Var2.a0;
        t22[] t22VarArr = f32Var.F1;
        boolean z2 = f32Var.l1;
        b32 b32Var = f32Var.o3;
        int i6 = f32Var.w;
        int size = o22Var2.getLayoutParams().height > 0 ? o22Var2.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i7 = 1;
        boolean z3 = false;
        if (!z2) {
            o22Var2.U = true;
            o22Var2.setPadding(i6, 0, i6, 0);
            o22Var2.U = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (i6 << 1);
        o22Var2.U = true;
        int min = (int) (size2 / Math.min(4.5f, f32Var.E2.b()));
        if (f32Var.c3 != min) {
            f32Var.c3 = min;
            bm.f3(new wj1(o22Var2, (byte) 23));
        }
        o22Var2.U = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        o22Var2.setMeasuredDimension(size3, size4);
        f22 f22Var = f32Var.Y1;
        c22 c22Var = f32Var.N1;
        int i8 = size3 - (i6 << 1);
        Object[] objArr = !f32Var.k() && f32Var.H.w == 0 && Math.abs(f32Var.a0 - ((float) f32Var.r0())) < 1.0f;
        if (objArr != false && !c22Var.N && !c22Var.e && !c22Var.O) {
            o22Var2.U = true;
            c22Var.k();
            o22Var2.U = false;
        }
        if (objArr != false && !f22Var.N && !f22Var.e && !f22Var.O) {
            o22Var2.U = true;
            f22Var.k();
            o22Var2.U = false;
        }
        o22Var2.U = true;
        for (t22 t22Var : t22VarArr) {
            if (t22Var != null) {
                t22Var.n();
            }
        }
        o22Var2.U = false;
        if (!f32Var.s3 && (o22Var = f32Var.d) != null) {
            f32Var.s3 = true;
            o22Var.post(f32Var.t3);
        }
        int max2 = Math.max(f32Var.T.e, b32Var.c) + (f32Var.G ? f32Var.H1.getOwnEmojiSearchPadding() : 0);
        o22Var2.U = true;
        int i9 = 0;
        while (i9 < 2) {
            t22 t22Var2 = i9 == 0 ? f32Var.H1 : f32Var.I1;
            if (t22Var2 == null) {
                z = z3;
            } else {
                int imeMode = t22Var2.getImeMode();
                if (imeMode != i7) {
                    if (imeMode == 2) {
                        i5 = b32Var.d;
                        if (t22Var2.n) {
                            z = false;
                            t22Var2.f = f32Var.T.e;
                            t22Var2.h = 0;
                        } else {
                            t22Var2.f = bm.M(62.0f) + (i5 > 0 ? 0 : max2);
                            if (i5 > 0) {
                                z = false;
                                max = 0;
                            } else {
                                z = false;
                                max = Math.max(0, b32Var.c - f32Var.T.e);
                            }
                            t22Var2.h = max;
                        }
                        t22Var2.N(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (t22Var2.n) {
                    }
                    t22Var2.N(i8, size4 - i5);
                } else {
                    if (f32Var.x0()) {
                        i5 = f32Var.b0;
                        if (i5 < 0) {
                            i5 = f32Var.T.g;
                        }
                        if (t22Var2.n) {
                        }
                        t22Var2.N(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (t22Var2.n) {
                    }
                    t22Var2.N(i8, size4 - i5);
                }
            }
            i9++;
            z3 = z;
            i7 = 1;
        }
        boolean z4 = z3;
        o22Var2.U = z4;
        int childCount = o22Var2.getChildCount();
        int i10 = z4 ? 1 : 0;
        while (i10 < childCount) {
            View childAt = o22Var2.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == f32Var.e1 || childAt == f32Var.k2) {
                    i3 = i8;
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    hz hzVar = f32Var.T;
                    int i11 = hzVar.c;
                    int i12 = hzVar.e;
                    if (childAt instanceof t22) {
                        t22 t22Var3 = (t22) childAt;
                        if (t22Var3.r) {
                            i11 = 0;
                        }
                        if (t22Var3.n) {
                            i12 = 0;
                        }
                        int imeMode2 = t22Var3.getImeMode();
                        if (imeMode2 != 1) {
                            if (imeMode2 == 2) {
                                i4 = b32Var.d;
                                if (i4 > 0) {
                                    i12 = i4;
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        } else {
                            if (f32Var.x0()) {
                                i4 = f32Var.b0;
                                if (i4 < 0) {
                                    i4 = f32Var.T.g;
                                }
                                if (i4 > 0) {
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        }
                    }
                    if ((c22Var == null || !c22Var.n(childAt)) && (f22Var == null || !f22Var.n(childAt))) {
                        int length = t22VarArr.length;
                        int i13 = 0;
                        while (i13 < length) {
                            t22 t22Var4 = t22VarArr[i13];
                            int i14 = length;
                            if (t22Var4 == null || t22Var4.getOwnEmojiPanelView() != childAt) {
                                i13++;
                                length = i14;
                            }
                        }
                        int i15 = i11 + i12;
                        i3 = i8;
                        measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i15);
                    }
                    if (c22Var.n(childAt) || f22Var.n(childAt)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (z2) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                    } else if (!bm.E && !f32Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (f32Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(200.0f), getPaddingTop() + (size4 - f32Var.T.c)), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - f32Var.T.c), TLObject.FLAG_30));
                    }
                }
                i10++;
                o22Var2 = this;
                i8 = i3;
            }
            i3 = i8;
            i10++;
            o22Var2 = this;
            i8 = i3;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        f32 f32Var = this.a0;
        qm0 qm0Var = f32Var.J1;
        if (qm0Var != null) {
            hz hzVar = f32Var.T;
            qm0Var.u(bm.M(29.0f), bm.M(29.0f), hzVar.i, hzVar.h, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        f32 f32Var = this.a0;
        if (f32Var.H1.v(motionEvent)) {
            return true;
        }
        return !f32Var.N && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        f32 f32Var = this.a0;
        z12 z12Var = f32Var.B2;
        jz jzVar = f32Var.f3;
        byte b = f32Var.E;
        if (b == 0) {
            this.V = f;
        }
        if (b == 1) {
            jzVar.t = Math.max(0.0f, -f);
        } else if (f32Var.U3 == null) {
            jzVar.t = 0.0f;
        }
        if (f32Var.E == 1) {
            t22 t22Var = f32Var.H1;
            if (f < 0.0f) {
                t22Var.setTranslationY(f);
                z12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                t22Var.setTranslationY(0.0f);
                z12Var.setTranslationY(((f / this.V) * z12Var.getMeasuredHeight()) + (-f));
            }
            f32Var.d.invalidate();
        }
        super.setTranslationY(f + f32Var.E1);
        if (f32Var.E != 1) {
            f32Var.H1.u();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
