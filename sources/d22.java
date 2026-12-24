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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class d22 extends oya {
    public int U;
    public boolean V;
    public float W;
    public final Paint a0;
    public final /* synthetic */ u22 b0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d22(u22 u22Var, Context context) {
        super(context, null);
        this.b0 = u22Var;
        this.a0 = new Paint();
    }

    @Override // oya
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
        u22 u22Var;
        k0c k0cVar;
        float f;
        k0c k0cVar2;
        int max;
        int measuredHeight;
        int i;
        RectF rectF;
        int i2;
        int i3;
        u22 u22Var2 = this.b0;
        int i4 = u22Var2.w;
        qm0 qm0Var = u22Var2.J1;
        k0c k0cVar3 = u22Var2.a;
        if (u22Var2.H1 != null) {
            iz izVar = u22Var2.f3;
            if (izVar.x) {
                float M = bm.M(1.0f) + izVar.u;
                u22Var2.e(izVar.h, -izVar.c, izVar.i, M, canvas);
                if (izVar.v > 0.0f) {
                    int M2 = bm.M(24.0f);
                    float f2 = M2;
                    u22Var2.e(izVar.h, M, r2 + M2, izVar.u + f2, canvas);
                    u22Var2.e(r2 - M2, M, izVar.i, izVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                u22Var2.e(izVar.h, -izVar.c, izVar.i, bm.M(45.0f) + izVar.e, canvas);
                canvas2 = canvas;
            }
            u22Var = u22Var2;
            float f3 = 1.0f - u22Var.g4;
            wy wyVar = u22Var.b4;
            iz izVar2 = u22Var.f3;
            int measuredWidth = getMeasuredWidth();
            int u0 = p0c.u0(p0c.rj, k0cVar3);
            RectF rectF2 = u22Var.q4 ? u22Var.o4 : null;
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
                k0cVar = k0cVar3;
                rectF = rectF3;
            } else {
                float w = nu9.w(45.0f, izVar2.e, i5);
                float f4 = round - i5;
                float f5 = measuredWidth;
                i = i5;
                RectF rectF4 = rectF2;
                k0cVar = k0cVar3;
                rectF = rectF3;
                i2 = u0;
                i3 = round;
                wyVar.c(canvas2, izVar2, measuredWidth, i3, 0.0f, f4, f5, rectF2.top);
                canvas2 = canvas;
                wyVar.c(canvas2, izVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, w);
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
            u22Var = u22Var2;
            k0cVar = k0cVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (qm0Var != null && u22Var.H.w > 0) {
            nx3 i0 = u22Var.i0();
            n54 emojiView = (i0 == null || !i0.e) ? null : i0.getEmojiView();
            if (emojiView != null && ((!emojiView.isLaidOut() || emojiView.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - u22Var.a0)) < getMeasuredHeight())) {
                canvas2.save();
                qm0Var.setBounds(i4, measuredHeight, getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(qm0Var.m());
                qm0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i6 = u22Var.T.e;
        if (qm0Var == null || i6 <= 0 || bm.T0(i6) <= f) {
            return;
        }
        int i7 = 0;
        while (i7 < 2) {
            nx3 nx3Var = i7 == 0 ? u22Var.N1 : u22Var.Y1;
            n54 emojiView2 = nx3Var != null ? nx3Var.getEmojiView() : null;
            if (emojiView2 == null || emojiView2.getVisibility() != 0 || (max = Math.max(getMeasuredHeight() - i6, (int) emojiView2.getY())) >= getMeasuredHeight()) {
                k0cVar2 = k0cVar;
            } else {
                k0cVar2 = k0cVar;
                int p1 = p0c.p1(bm.T0(i6), p0c.u0(p0c.tf, k0cVar2));
                Paint paint2 = this.a0;
                paint2.setColor(p1);
                canvas2.save();
                qm0Var.setBounds(i4, (int) emojiView2.getY(), getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(qm0Var.m());
                canvas.drawRect(i4, max, getMeasuredWidth() - i4, getMeasuredHeight(), paint2);
                canvas.restore();
            }
            i7++;
            canvas2 = canvas;
            k0cVar = k0cVar2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        u22 u22Var = this.b0;
        int i = u22Var.w;
        dxa dxaVar = u22Var.h2;
        iz izVar = u22Var.f3;
        qm0 qm0Var = u22Var.J1;
        if (view instanceof i22) {
            if (view.getAlpha() <= 0.0f) {
                return false;
            }
            if (!izVar.m) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            u22Var.b4.a(canvas, izVar);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != u22Var.g2 && view != dxaVar) {
            if (!(view instanceof n54) || qm0Var == null) {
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
        if (alpha >= 1.0f || view == dxaVar) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(view.getX(), (izVar.u - u22Var.s) + bm.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
        boolean drawChild3 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        u22 u22Var = this.b0;
        if (!u22Var.H1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && u22Var.f3.b[0] != 0) {
                if (u22Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (u22Var.H1.A()) {
                        u22Var.dismiss();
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
    @Override // oya, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        r12 r12Var;
        u12 u12Var;
        View[] f0;
        int i11 = this.U;
        int i12 = i3 - i;
        u22 u22Var = this.b0;
        if (i11 != i12) {
            this.U = i12;
            py1 py1Var = u22Var.m1;
            if (py1Var != null && !py1Var.u0) {
                py1Var.dismiss();
            }
        }
        int childCount = getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            u22Var.k3.set(i, i2, i3, i4);
            setSystemGestureExclusionRects(u22Var.j3);
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                gz gzVar = u22Var.T;
                int i14 = gzVar.c;
                int i15 = gzVar.e;
                if (childAt instanceof i22) {
                    i22 i22Var = (i22) childAt;
                    if (i22Var.r) {
                        i14 = 0;
                    }
                    if (i22Var.n) {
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
                int i17 = i16 & xw7.w1;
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
                        if (childAt != u22Var.g2 || childAt == u22Var.h2 || childAt == u22Var.e1 || childAt == u22Var.k2) {
                            i10 = 0;
                        }
                        r12Var = u22Var.N1;
                        if ((r12Var != null || !r12Var.n(childAt)) && ((u12Var = u22Var.Y1) == null || !u12Var.n(childAt))) {
                            for (i22 i22Var2 : u22Var.F1) {
                                if (i22Var2 == null || i22Var2.getOwnEmojiPanelView() != childAt) {
                                }
                            }
                            if (childAt == u22Var.G4 && u22Var.h1) {
                                i10 = u22Var.T.c + u22Var.N0();
                            }
                            f0 = u22Var.f0();
                            if (f0 != null) {
                                int length = f0.length;
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= length) {
                                        break;
                                    }
                                    if (f0[i19] == childAt) {
                                        o12 o12Var = u22Var.B2;
                                        q22 q22Var = u22Var.o3;
                                        i10 -= childAt == o12Var ? q22Var.b : q22Var.a;
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                            childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                        }
                        i10 = getMeasuredHeight() - childAt.getMeasuredHeight();
                        f0 = u22Var.f0();
                        if (f0 != null) {
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = ((((i4 - i15) - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != u22Var.g2) {
                    }
                    i10 = 0;
                    r12Var = u22Var.N1;
                    if (r12Var != null) {
                    }
                    while (r11 < r10) {
                    }
                    if (childAt == u22Var.G4) {
                        i10 = u22Var.T.c + u22Var.N0();
                    }
                    f0 = u22Var.f0();
                    if (f0 != null) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = ((i12 - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = u22Var.w;
                }
                i7 = i5 - i6;
                if (i17 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != u22Var.g2) {
                }
                i10 = 0;
                r12Var = u22Var.N1;
                if (r12Var != null) {
                }
                while (r11 < r10) {
                }
                if (childAt == u22Var.G4) {
                }
                f0 = u22Var.f0();
                if (f0 != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
        K();
        u22Var.q1(u22Var.H1, 0);
        u22Var.q1(u22Var.I1, 0);
        if (u22Var.v3) {
            u22Var.h1(u22Var.x0());
        }
        if (u22Var.h1) {
            u22Var.l1();
        }
        u22Var.n1(u22Var.a0);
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
        d22 d22Var;
        d22 d22Var2 = this;
        u22 u22Var = d22Var2.b0;
        i22[] i22VarArr = u22Var.F1;
        boolean z2 = u22Var.l1;
        q22 q22Var = u22Var.o3;
        int i6 = u22Var.w;
        int size = d22Var2.getLayoutParams().height > 0 ? d22Var2.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i7 = 1;
        boolean z3 = false;
        if (!z2) {
            d22Var2.V = true;
            d22Var2.setPadding(i6, 0, i6, 0);
            d22Var2.V = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (i6 << 1);
        d22Var2.V = true;
        int min = (int) (size2 / Math.min(4.5f, u22Var.E2.b()));
        if (u22Var.c3 != min) {
            u22Var.c3 = min;
            bm.g3(new ep1(d22Var2, (byte) 21));
        }
        d22Var2.V = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        d22Var2.setMeasuredDimension(size3, size4);
        u12 u12Var = u22Var.Y1;
        r12 r12Var = u22Var.N1;
        int i8 = size3 - (i6 << 1);
        Object[] objArr = !u22Var.k() && u22Var.H.w == 0 && Math.abs(u22Var.a0 - ((float) u22Var.r0())) < 1.0f;
        if (objArr != false && !r12Var.N && !r12Var.e && !r12Var.O) {
            d22Var2.V = true;
            r12Var.k();
            d22Var2.V = false;
        }
        if (objArr != false && !u12Var.N && !u12Var.e && !u12Var.O) {
            d22Var2.V = true;
            u12Var.k();
            d22Var2.V = false;
        }
        d22Var2.V = true;
        for (i22 i22Var : i22VarArr) {
            if (i22Var != null) {
                i22Var.n();
            }
        }
        d22Var2.V = false;
        if (!u22Var.s3 && (d22Var = u22Var.d) != null) {
            u22Var.s3 = true;
            d22Var.post(u22Var.t3);
        }
        int max2 = Math.max(u22Var.T.e, q22Var.c) + (u22Var.G ? u22Var.H1.getOwnEmojiSearchPadding() : 0);
        d22Var2.V = true;
        int i9 = 0;
        while (i9 < 2) {
            i22 i22Var2 = i9 == 0 ? u22Var.H1 : u22Var.I1;
            if (i22Var2 == null) {
                z = z3;
            } else {
                int imeMode = i22Var2.getImeMode();
                if (imeMode != i7) {
                    if (imeMode == 2) {
                        i5 = q22Var.d;
                        if (i22Var2.n) {
                            z = false;
                            i22Var2.f = u22Var.T.e;
                            i22Var2.h = 0;
                        } else {
                            i22Var2.f = bm.M(62.0f) + (i5 > 0 ? 0 : max2);
                            if (i5 > 0) {
                                z = false;
                                max = 0;
                            } else {
                                z = false;
                                max = Math.max(0, q22Var.c - u22Var.T.e);
                            }
                            i22Var2.h = max;
                        }
                        i22Var2.N(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (i22Var2.n) {
                    }
                    i22Var2.N(i8, size4 - i5);
                } else {
                    if (u22Var.x0()) {
                        i5 = u22Var.b0;
                        if (i5 < 0) {
                            i5 = u22Var.T.g;
                        }
                        if (i22Var2.n) {
                        }
                        i22Var2.N(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (i22Var2.n) {
                    }
                    i22Var2.N(i8, size4 - i5);
                }
            }
            i9++;
            z3 = z;
            i7 = 1;
        }
        boolean z4 = z3;
        d22Var2.V = z4;
        int childCount = d22Var2.getChildCount();
        int i10 = z4 ? 1 : 0;
        while (i10 < childCount) {
            View childAt = d22Var2.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == u22Var.e1 || childAt == u22Var.k2) {
                    i3 = i8;
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    gz gzVar = u22Var.T;
                    int i11 = gzVar.c;
                    int i12 = gzVar.e;
                    if (childAt instanceof i22) {
                        i22 i22Var3 = (i22) childAt;
                        if (i22Var3.r) {
                            i11 = 0;
                        }
                        if (i22Var3.n) {
                            i12 = 0;
                        }
                        int imeMode2 = i22Var3.getImeMode();
                        if (imeMode2 != 1) {
                            if (imeMode2 == 2) {
                                i4 = q22Var.d;
                                if (i4 > 0) {
                                    i12 = i4;
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        } else {
                            if (u22Var.x0()) {
                                i4 = u22Var.b0;
                                if (i4 < 0) {
                                    i4 = u22Var.T.g;
                                }
                                if (i4 > 0) {
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        }
                    }
                    if ((r12Var == null || !r12Var.n(childAt)) && (u12Var == null || !u12Var.n(childAt))) {
                        int length = i22VarArr.length;
                        int i13 = 0;
                        while (i13 < length) {
                            i22 i22Var4 = i22VarArr[i13];
                            int i14 = length;
                            if (i22Var4 == null || i22Var4.getOwnEmojiPanelView() != childAt) {
                                i13++;
                                length = i14;
                            }
                        }
                        int i15 = i11 + i12;
                        i3 = i8;
                        measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i15);
                    }
                    if (r12Var.n(childAt) || u12Var.n(childAt)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (z2) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                    } else if (!bm.E && !u22Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (u22Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(200.0f), getPaddingTop() + (size4 - u22Var.T.c)), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - u22Var.T.c), TLObject.FLAG_30));
                    }
                }
                i10++;
                d22Var2 = this;
                i8 = i3;
            }
            i3 = i8;
            i10++;
            d22Var2 = this;
            i8 = i3;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        u22 u22Var = this.b0;
        qm0 qm0Var = u22Var.J1;
        if (qm0Var != null) {
            gz gzVar = u22Var.T;
            qm0Var.u(bm.M(29.0f), bm.M(29.0f), gzVar.i, gzVar.h, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        u22 u22Var = this.b0;
        if (u22Var.H1.v(motionEvent)) {
            return true;
        }
        return !u22Var.N && super.onTouchEvent(motionEvent);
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
        u22 u22Var = this.b0;
        o12 o12Var = u22Var.B2;
        iz izVar = u22Var.f3;
        byte b = u22Var.E;
        if (b == 0) {
            this.W = f;
        }
        if (b == 1) {
            izVar.t = Math.max(0.0f, -f);
        } else if (u22Var.U3 == null) {
            izVar.t = 0.0f;
        }
        if (u22Var.E == 1) {
            i22 i22Var = u22Var.H1;
            if (f < 0.0f) {
                i22Var.setTranslationY(f);
                o12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                i22Var.setTranslationY(0.0f);
                o12Var.setTranslationY(((f / this.W) * o12Var.getMeasuredHeight()) + (-f));
            }
            u22Var.d.invalidate();
        }
        super.setTranslationY(f + u22Var.E1);
        if (u22Var.E != 1) {
            u22Var.H1.u();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
