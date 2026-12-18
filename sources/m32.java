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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class m32 extends l4b {
    public int a0;
    public boolean b0;
    public float c0;
    public final Paint d0;
    public final /* synthetic */ d42 e0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m32(d42 d42Var, Context context) {
        super(context, null);
        this.e0 = d42Var;
        this.d0 = new Paint();
    }

    @Override // l4b
    public final int J() {
        lz lzVar = this.e0.W;
        int max = Math.max(0, lzVar.g - lzVar.e);
        int i = max >= cm.M(20.0f) ? max : 0;
        this.f = i;
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        d42 d42Var;
        f6c f6cVar;
        float f;
        f6c f6cVar2;
        int max;
        int measuredHeight;
        int i;
        RectF rectF;
        int i2;
        int i3;
        d42 d42Var2 = this.e0;
        int i4 = d42Var2.w;
        hn0 hn0Var = d42Var2.M1;
        f6c f6cVar3 = d42Var2.a;
        if (d42Var2.K1 != null) {
            nz nzVar = d42Var2.i3;
            if (nzVar.x) {
                float M = cm.M(1.0f) + nzVar.u;
                d42Var2.e(nzVar.h, -nzVar.c, nzVar.i, M, canvas);
                if (nzVar.v > 0.0f) {
                    int M2 = cm.M(24.0f);
                    float f2 = M2;
                    d42Var2.e(nzVar.h, M, r2 + M2, nzVar.u + f2, canvas);
                    d42Var2.e(r2 - M2, M, nzVar.i, nzVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                d42Var2.e(nzVar.h, -nzVar.c, nzVar.i, cm.M(45.0f) + nzVar.e, canvas);
                canvas2 = canvas;
            }
            d42Var = d42Var2;
            float f3 = 1.0f - d42Var.j4;
            bz bzVar = d42Var.e4;
            nz nzVar2 = d42Var.i3;
            int measuredWidth = getMeasuredWidth();
            int u0 = j6c.u0(j6c.rj, f6cVar3);
            RectF rectF2 = d42Var.t4 ? d42Var.r4 : null;
            RectF rectF3 = bzVar.e;
            int i5 = bzVar.b;
            f = 0.0f;
            Paint paint = bzVar.d;
            int round = Math.round(nzVar2.u);
            if (rectF2 == null) {
                bzVar.b(canvas2, nzVar2, measuredWidth, round);
                i2 = u0;
                i3 = round;
                i = i5;
                f6cVar = f6cVar3;
                rectF = rectF3;
            } else {
                float w = le9.w(45.0f, nzVar2.e, i5);
                float f4 = round - i5;
                float f5 = measuredWidth;
                i = i5;
                RectF rectF4 = rectF2;
                f6cVar = f6cVar3;
                rectF = rectF3;
                i2 = u0;
                i3 = round;
                bzVar.c(canvas2, nzVar2, measuredWidth, i3, 0.0f, f4, f5, rectF2.top);
                canvas2 = canvas;
                bzVar.c(canvas2, nzVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, w);
                bzVar.c(canvas2, nzVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                bzVar.c(canvas2, nzVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * nzVar2.v);
            if (alpha > 0) {
                float M3 = cm.M(20.0f) + (i3 - i);
                int M4 = cm.M(36.0f);
                rectF.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, cm.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            d42Var = d42Var2;
            f6cVar = f6cVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (hn0Var != null && d42Var.K.w > 0) {
            yz3 i0 = d42Var.i0();
            i84 emojiView = (i0 == null || !i0.e) ? null : i0.getEmojiView();
            if (emojiView != null && ((!emojiView.isLaidOut() || emojiView.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - d42Var.d0)) < getMeasuredHeight())) {
                canvas2.save();
                hn0Var.setBounds(i4, measuredHeight, getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(hn0Var.m());
                hn0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i6 = d42Var.W.e;
        if (hn0Var == null || i6 <= 0 || cm.S0(i6) <= f) {
            return;
        }
        int i7 = 0;
        while (i7 < 2) {
            yz3 yz3Var = i7 == 0 ? d42Var.Q1 : d42Var.b2;
            i84 emojiView2 = yz3Var != null ? yz3Var.getEmojiView() : null;
            if (emojiView2 == null || emojiView2.getVisibility() != 0 || (max = Math.max(getMeasuredHeight() - i6, (int) emojiView2.getY())) >= getMeasuredHeight()) {
                f6cVar2 = f6cVar;
            } else {
                f6cVar2 = f6cVar;
                int p1 = j6c.p1(cm.S0(i6), j6c.u0(j6c.tf, f6cVar2));
                Paint paint2 = this.d0;
                paint2.setColor(p1);
                canvas2.save();
                hn0Var.setBounds(i4, (int) emojiView2.getY(), getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(hn0Var.m());
                canvas.drawRect(i4, max, getMeasuredWidth() - i4, getMeasuredHeight(), paint2);
                canvas.restore();
            }
            i7++;
            canvas2 = canvas;
            f6cVar = f6cVar2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        d42 d42Var = this.e0;
        int i = d42Var.w;
        z2b z2bVar = d42Var.k2;
        nz nzVar = d42Var.i3;
        hn0 hn0Var = d42Var.M1;
        if (view instanceof r32) {
            if (view.getAlpha() <= 0.0f) {
                return false;
            }
            if (!nzVar.m) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            d42Var.e4.a(canvas, nzVar);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != d42Var.j2 && view != z2bVar) {
            if (!(view instanceof i84) || hn0Var == null) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            hn0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
            canvas.clipPath(hn0Var.m());
            hn0Var.draw(canvas);
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        }
        float alpha = view.getAlpha();
        if (alpha <= 0.0f) {
            return false;
        }
        if (alpha >= 1.0f || view == z2bVar) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(view.getX(), (nzVar.u - d42Var.s) + cm.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
        boolean drawChild3 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        d42 d42Var = this.e0;
        if (!d42Var.K1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && d42Var.i3.b[0] != 0) {
                if (d42Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (d42Var.K1.z()) {
                        d42Var.dismiss();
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
    @Override // l4b, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        a32 a32Var;
        d32 d32Var;
        View[] f0;
        int i11 = this.a0;
        int i12 = i3 - i;
        d42 d42Var = this.e0;
        if (i11 != i12) {
            this.a0 = i12;
            vz1 vz1Var = d42Var.p1;
            if (vz1Var != null && !vz1Var.x0) {
                vz1Var.dismiss();
            }
        }
        int childCount = getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            d42Var.n3.set(i, i2, i3, i4);
            setSystemGestureExclusionRects(d42Var.m3);
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                lz lzVar = d42Var.W;
                int i14 = lzVar.c;
                int i15 = lzVar.e;
                if (childAt instanceof r32) {
                    r32 r32Var = (r32) childAt;
                    if (r32Var.r) {
                        i14 = 0;
                    }
                    if (r32Var.n) {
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
                int i17 = i16 & v18.w1;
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
                        if (childAt != d42Var.j2 || childAt == d42Var.k2 || childAt == d42Var.h1 || childAt == d42Var.n2) {
                            i10 = 0;
                        }
                        a32Var = d42Var.Q1;
                        if ((a32Var != null || !a32Var.n(childAt)) && ((d32Var = d42Var.b2) == null || !d32Var.n(childAt))) {
                            for (r32 r32Var2 : d42Var.I1) {
                                if (r32Var2 == null || r32Var2.getOwnEmojiPanelView() != childAt) {
                                }
                            }
                            if (childAt == d42Var.J4 && d42Var.k1) {
                                i10 = d42Var.W.c + d42Var.N0();
                            }
                            f0 = d42Var.f0();
                            if (f0 != null) {
                                int length = f0.length;
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= length) {
                                        break;
                                    }
                                    if (f0[i19] == childAt) {
                                        x22 x22Var = d42Var.E2;
                                        z32 z32Var = d42Var.r3;
                                        i10 -= childAt == x22Var ? z32Var.b : z32Var.a;
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                            childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                        }
                        i10 = getMeasuredHeight() - childAt.getMeasuredHeight();
                        f0 = d42Var.f0();
                        if (f0 != null) {
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = ((((i4 - i15) - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != d42Var.j2) {
                    }
                    i10 = 0;
                    a32Var = d42Var.Q1;
                    if (a32Var != null) {
                    }
                    while (r11 < r10) {
                    }
                    if (childAt == d42Var.J4) {
                        i10 = d42Var.W.c + d42Var.N0();
                    }
                    f0 = d42Var.f0();
                    if (f0 != null) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = ((i12 - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = d42Var.w;
                }
                i7 = i5 - i6;
                if (i17 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != d42Var.j2) {
                }
                i10 = 0;
                a32Var = d42Var.Q1;
                if (a32Var != null) {
                }
                while (r11 < r10) {
                }
                if (childAt == d42Var.J4) {
                }
                f0 = d42Var.f0();
                if (f0 != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
        K();
        d42Var.q1(d42Var.K1, 0);
        d42Var.q1(d42Var.L1, 0);
        if (d42Var.y3) {
            d42Var.h1(d42Var.w0());
        }
        if (d42Var.k1) {
            d42Var.l1();
        }
        d42Var.n1(d42Var.d0);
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
        m32 m32Var;
        m32 m32Var2 = this;
        d42 d42Var = m32Var2.e0;
        r32[] r32VarArr = d42Var.I1;
        boolean z2 = d42Var.o1;
        z32 z32Var = d42Var.r3;
        int i6 = d42Var.w;
        int size = m32Var2.getLayoutParams().height > 0 ? m32Var2.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i7 = 1;
        boolean z3 = false;
        if (!z2) {
            m32Var2.b0 = true;
            m32Var2.setPadding(i6, 0, i6, 0);
            m32Var2.b0 = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (i6 << 1);
        m32Var2.b0 = true;
        int min = (int) (size2 / Math.min(4.5f, d42Var.H2.b()));
        if (d42Var.f3 != min) {
            d42Var.f3 = min;
            cm.f3(new fq1(m32Var2, (byte) 20));
        }
        m32Var2.b0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        m32Var2.setMeasuredDimension(size3, size4);
        d32 d32Var = d42Var.b2;
        a32 a32Var = d42Var.Q1;
        int i8 = size3 - (i6 << 1);
        Object[] objArr = !d42Var.k() && d42Var.K.w == 0 && Math.abs(d42Var.d0 - ((float) d42Var.q0())) < 1.0f;
        if (objArr != false && !a32Var.Q && !a32Var.e && !a32Var.R) {
            m32Var2.b0 = true;
            a32Var.k();
            m32Var2.b0 = false;
        }
        if (objArr != false && !d32Var.Q && !d32Var.e && !d32Var.R) {
            m32Var2.b0 = true;
            d32Var.k();
            m32Var2.b0 = false;
        }
        m32Var2.b0 = true;
        for (r32 r32Var : r32VarArr) {
            if (r32Var != null) {
                r32Var.n();
            }
        }
        m32Var2.b0 = false;
        if (!d42Var.v3 && (m32Var = d42Var.d) != null) {
            d42Var.v3 = true;
            m32Var.post(d42Var.w3);
        }
        int max2 = Math.max(d42Var.W.e, z32Var.c) + (d42Var.J ? d42Var.K1.getOwnEmojiSearchPadding() : 0);
        m32Var2.b0 = true;
        int i9 = 0;
        while (i9 < 2) {
            r32 r32Var2 = i9 == 0 ? d42Var.K1 : d42Var.L1;
            if (r32Var2 == null) {
                z = z3;
            } else {
                int imeMode = r32Var2.getImeMode();
                if (imeMode != i7) {
                    if (imeMode == 2) {
                        i5 = z32Var.d;
                        if (r32Var2.n) {
                            z = false;
                            r32Var2.f = d42Var.W.e;
                            r32Var2.h = 0;
                        } else {
                            r32Var2.f = cm.M(62.0f) + (i5 > 0 ? 0 : max2);
                            if (i5 > 0) {
                                z = false;
                                max = 0;
                            } else {
                                z = false;
                                max = Math.max(0, z32Var.c - d42Var.W.e);
                            }
                            r32Var2.h = max;
                        }
                        r32Var2.M(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (r32Var2.n) {
                    }
                    r32Var2.M(i8, size4 - i5);
                } else {
                    if (d42Var.w0()) {
                        i5 = d42Var.e0;
                        if (i5 < 0) {
                            i5 = d42Var.W.g;
                        }
                        if (r32Var2.n) {
                        }
                        r32Var2.M(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (r32Var2.n) {
                    }
                    r32Var2.M(i8, size4 - i5);
                }
            }
            i9++;
            z3 = z;
            i7 = 1;
        }
        boolean z4 = z3;
        m32Var2.b0 = z4;
        int childCount = m32Var2.getChildCount();
        int i10 = z4 ? 1 : 0;
        while (i10 < childCount) {
            View childAt = m32Var2.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == d42Var.h1 || childAt == d42Var.n2) {
                    i3 = i8;
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    lz lzVar = d42Var.W;
                    int i11 = lzVar.c;
                    int i12 = lzVar.e;
                    if (childAt instanceof r32) {
                        r32 r32Var3 = (r32) childAt;
                        if (r32Var3.r) {
                            i11 = 0;
                        }
                        if (r32Var3.n) {
                            i12 = 0;
                        }
                        int imeMode2 = r32Var3.getImeMode();
                        if (imeMode2 != 1) {
                            if (imeMode2 == 2) {
                                i4 = z32Var.d;
                                if (i4 > 0) {
                                    i12 = i4;
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        } else {
                            if (d42Var.w0()) {
                                i4 = d42Var.e0;
                                if (i4 < 0) {
                                    i4 = d42Var.W.g;
                                }
                                if (i4 > 0) {
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        }
                    }
                    if ((a32Var == null || !a32Var.n(childAt)) && (d32Var == null || !d32Var.n(childAt))) {
                        int length = r32VarArr.length;
                        int i13 = 0;
                        while (i13 < length) {
                            r32 r32Var4 = r32VarArr[i13];
                            int i14 = length;
                            if (r32Var4 == null || r32Var4.getOwnEmojiPanelView() != childAt) {
                                i13++;
                                length = i14;
                            }
                        }
                        int i15 = i11 + i12;
                        i3 = i8;
                        measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i15);
                    }
                    if (a32Var.n(childAt) || d32Var.n(childAt)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (z2) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                    } else if (!cm.E && !d42Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (d42Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(200.0f), getPaddingTop() + (size4 - d42Var.W.c)), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - d42Var.W.c), TLObject.FLAG_30));
                    }
                }
                i10++;
                m32Var2 = this;
                i8 = i3;
            }
            i3 = i8;
            i10++;
            m32Var2 = this;
            i8 = i3;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        d42 d42Var = this.e0;
        hn0 hn0Var = d42Var.M1;
        if (hn0Var != null) {
            lz lzVar = d42Var.W;
            hn0Var.u(cm.M(29.0f), cm.M(29.0f), lzVar.i, lzVar.h, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        d42 d42Var = this.e0;
        if (d42Var.K1.v(motionEvent)) {
            return true;
        }
        return !d42Var.Q && super.onTouchEvent(motionEvent);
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
        d42 d42Var = this.e0;
        x22 x22Var = d42Var.E2;
        nz nzVar = d42Var.i3;
        byte b = d42Var.H;
        if (b == 0) {
            this.c0 = f;
        }
        if (b == 1) {
            nzVar.t = Math.max(0.0f, -f);
        } else if (d42Var.X3 == null) {
            nzVar.t = 0.0f;
        }
        if (d42Var.H == 1) {
            r32 r32Var = d42Var.K1;
            if (f < 0.0f) {
                r32Var.setTranslationY(f);
                x22Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                r32Var.setTranslationY(0.0f);
                x22Var.setTranslationY(((f / this.c0) * x22Var.getMeasuredHeight()) + (-f));
            }
            d42Var.d.invalidate();
        }
        super.setTranslationY(f + d42Var.H1);
        if (d42Var.H != 1) {
            d42Var.K1.u();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
