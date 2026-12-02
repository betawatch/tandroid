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

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class s12 extends wra {
    public int m0;
    public boolean n0;
    public float o0;
    public final Paint p0;
    public final /* synthetic */ j22 q0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s12(j22 j22Var, Context context) {
        super(context, null);
        this.q0 = j22Var;
        this.p0 = new Paint();
    }

    @Override // wra
    public final int Q() {
        iy iyVar = this.q0.T;
        int max = Math.max(0, iyVar.g - iyVar.e);
        int i = max >= gl.M(20.0f) ? max : 0;
        this.f = i;
        return i;
    }

    @Override // wra, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        j22 j22Var;
        atb atbVar;
        float f;
        atb atbVar2;
        int max;
        int measuredHeight;
        int i;
        RectF rectF;
        int i2;
        int i3;
        j22 j22Var2 = this.q0;
        int i4 = j22Var2.w;
        ul0 ul0Var = j22Var2.J1;
        atb atbVar3 = j22Var2.a;
        if (j22Var2.H1 != null) {
            ky kyVar = j22Var2.f3;
            if (kyVar.x) {
                float M = gl.M(1.0f) + kyVar.u;
                j22Var2.e(kyVar.h, -kyVar.c, kyVar.i, M, canvas);
                if (kyVar.v > 0.0f) {
                    int M2 = gl.M(24.0f);
                    float f2 = M2;
                    j22Var2.e(kyVar.h, M, r2 + M2, kyVar.u + f2, canvas);
                    j22Var2.e(r2 - M2, M, kyVar.i, kyVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                j22Var2.e(kyVar.h, -kyVar.c, kyVar.i, gl.M(45.0f) + kyVar.e, canvas);
                canvas2 = canvas;
            }
            j22Var = j22Var2;
            float f3 = 1.0f - j22Var.g4;
            xx xxVar = j22Var.b4;
            ky kyVar2 = j22Var.f3;
            int measuredWidth = getMeasuredWidth();
            int v0 = etb.v0(etb.zj, atbVar3);
            RectF rectF2 = j22Var.q4 ? j22Var.o4 : null;
            RectF rectF3 = xxVar.e;
            int i5 = xxVar.b;
            f = 0.0f;
            Paint paint = xxVar.d;
            int round = Math.round(kyVar2.u);
            if (rectF2 == null) {
                xxVar.b(canvas2, kyVar2, measuredWidth, round);
                i2 = v0;
                i3 = round;
                i = i5;
                atbVar = atbVar3;
                rectF = rectF3;
            } else {
                float v = nm9.v(45.0f, kyVar2.e, i5);
                float f4 = round - i5;
                float f5 = measuredWidth;
                i = i5;
                RectF rectF4 = rectF2;
                atbVar = atbVar3;
                rectF = rectF3;
                i2 = v0;
                i3 = round;
                xxVar.c(canvas2, kyVar2, measuredWidth, i3, 0.0f, f4, f5, rectF2.top);
                canvas2 = canvas;
                xxVar.c(canvas2, kyVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, v);
                xxVar.c(canvas2, kyVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                xxVar.c(canvas2, kyVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * kyVar2.v);
            if (alpha > 0) {
                float M3 = gl.M(20.0f) + (i3 - i);
                int M4 = gl.M(36.0f);
                rectF.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, gl.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF, gl.M(2.0f), gl.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            j22Var = j22Var2;
            atbVar = atbVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (ul0Var != null && j22Var.H.w > 0) {
            tv3 j0 = j22Var.j0();
            w34 emojiView = (j0 == null || !j0.e) ? null : j0.getEmojiView();
            if (emojiView != null && ((!emojiView.isLaidOut() || emojiView.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - j22Var.a0)) < getMeasuredHeight())) {
                canvas2.save();
                ul0Var.setBounds(i4, measuredHeight, getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(ul0Var.m());
                ul0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i6 = j22Var.T.e;
        if (ul0Var == null || i6 <= 0 || gl.R0(i6) <= f) {
            return;
        }
        int i7 = 0;
        while (i7 < 2) {
            tv3 tv3Var = i7 == 0 ? j22Var.N1 : j22Var.Y1;
            w34 emojiView2 = tv3Var != null ? tv3Var.getEmojiView() : null;
            if (emojiView2 == null || emojiView2.getVisibility() != 0 || (max = Math.max(getMeasuredHeight() - i6, (int) emojiView2.getY())) >= getMeasuredHeight()) {
                atbVar2 = atbVar;
            } else {
                atbVar2 = atbVar;
                int p1 = etb.p1(gl.R0(i6), etb.v0(etb.zf, atbVar2));
                Paint paint2 = this.p0;
                paint2.setColor(p1);
                canvas2.save();
                ul0Var.setBounds(i4, (int) emojiView2.getY(), getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(ul0Var.m());
                canvas.drawRect(i4, max, getMeasuredWidth() - i4, getMeasuredHeight(), paint2);
                canvas.restore();
            }
            i7++;
            canvas2 = canvas;
            atbVar = atbVar2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        j22 j22Var = this.q0;
        int i = j22Var.w;
        lqa lqaVar = j22Var.h2;
        ky kyVar = j22Var.f3;
        ul0 ul0Var = j22Var.J1;
        if (view instanceof x12) {
            if (view.getAlpha() <= 0.0f) {
                return false;
            }
            if (!kyVar.m) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            j22Var.b4.a(canvas, kyVar);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != j22Var.g2 && view != lqaVar) {
            if (!(view instanceof w34) || ul0Var == null) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            ul0Var.setBounds(i, (int) view.getY(), getMeasuredWidth() - i, getMeasuredHeight());
            canvas.clipPath(ul0Var.m());
            ul0Var.draw(canvas);
            boolean drawChild2 = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild2;
        }
        float alpha = view.getAlpha();
        if (alpha <= 0.0f) {
            return false;
        }
        if (alpha >= 1.0f || view == lqaVar) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(view.getX(), (kyVar.u - j22Var.s) + gl.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
        boolean drawChild3 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        j22 j22Var = this.q0;
        if (!j22Var.H1.u(motionEvent)) {
            if (motionEvent.getAction() == 0 && j22Var.f3.b[0] != 0) {
                if (j22Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (j22Var.H1.z()) {
                        j22Var.dismiss();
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
    @Override // wra, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        g12 g12Var;
        j12 j12Var;
        View[] g0;
        int i11 = this.m0;
        int i12 = i3 - i;
        j22 j22Var = this.q0;
        if (i11 != i12) {
            this.m0 = i12;
            dy1 dy1Var = j22Var.m1;
            if (dy1Var != null && !dy1Var.u0) {
                dy1Var.dismiss();
            }
        }
        int childCount = getChildCount();
        if (Build.VERSION.SDK_INT >= 29) {
            j22Var.k3.set(i, i2, i3, i4);
            setSystemGestureExclusionRects(j22Var.j3);
        }
        for (int i13 = 0; i13 < childCount; i13++) {
            View childAt = getChildAt(i13);
            if (childAt.getVisibility() != 8) {
                iy iyVar = j22Var.T;
                int i14 = iyVar.c;
                int i15 = iyVar.e;
                if (childAt instanceof x12) {
                    x12 x12Var = (x12) childAt;
                    if (x12Var.r) {
                        i14 = 0;
                    }
                    if (x12Var.n) {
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
                int i17 = i16 & or7.w1;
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
                            i8 = nf4.f(i4, i15, i2, measuredHeight);
                            i9 = layoutParams.bottomMargin;
                        }
                        if (childAt != j22Var.g2 || childAt == j22Var.h2 || childAt == j22Var.e1 || childAt == j22Var.k2) {
                            i10 = 0;
                        }
                        g12Var = j22Var.N1;
                        if ((g12Var != null || !g12Var.n(childAt)) && ((j12Var = j22Var.Y1) == null || !j12Var.n(childAt))) {
                            for (x12 x12Var2 : j22Var.F1) {
                                if (x12Var2 == null || x12Var2.getOwnEmojiPanelView() != childAt) {
                                }
                            }
                            if (childAt == j22Var.G4 && j22Var.h1) {
                                i10 = j22Var.T.c + j22Var.N0();
                            }
                            g0 = j22Var.g0();
                            if (g0 != null) {
                                int length = g0.length;
                                int i19 = 0;
                                while (true) {
                                    if (i19 >= length) {
                                        break;
                                    }
                                    if (g0[i19] == childAt) {
                                        d12 d12Var = j22Var.B2;
                                        f22 f22Var = j22Var.o3;
                                        i10 -= childAt == d12Var ? f22Var.b : f22Var.a;
                                    } else {
                                        i19++;
                                    }
                                }
                            }
                            childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                        }
                        i10 = getMeasuredHeight() - childAt.getMeasuredHeight();
                        g0 = j22Var.g0();
                        if (g0 != null) {
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                    } else {
                        i8 = ((((i4 - i15) - i2) - measuredHeight) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (childAt != j22Var.g2) {
                    }
                    i10 = 0;
                    g12Var = j22Var.N1;
                    if (g12Var != null) {
                    }
                    while (r11 < r10) {
                    }
                    if (childAt == j22Var.G4) {
                        i10 = j22Var.T.c + j22Var.N0();
                    }
                    g0 = j22Var.g0();
                    if (g0 != null) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
                } else {
                    i5 = ((i12 - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = j22Var.w;
                }
                i7 = i5 - i6;
                if (i17 == 16) {
                }
                i10 = i8 - i9;
                if (childAt != j22Var.g2) {
                }
                i10 = 0;
                g12Var = j22Var.N1;
                if (g12Var != null) {
                }
                while (r11 < r10) {
                }
                if (childAt == j22Var.G4) {
                }
                g0 = j22Var.g0();
                if (g0 != null) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight + i10);
            }
        }
        R();
        j22Var.q1(j22Var.H1, 0);
        j22Var.q1(j22Var.I1, 0);
        if (j22Var.v3) {
            j22Var.h1(j22Var.x0());
        }
        if (j22Var.h1) {
            j22Var.l1();
        }
        j22Var.n1(j22Var.a0);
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
        s12 s12Var;
        s12 s12Var2 = this;
        j22 j22Var = s12Var2.q0;
        x12[] x12VarArr = j22Var.F1;
        boolean z2 = j22Var.l1;
        f22 f22Var = j22Var.o3;
        int i6 = j22Var.w;
        int size = s12Var2.getLayoutParams().height > 0 ? s12Var2.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i7 = 1;
        boolean z3 = false;
        if (!z2) {
            s12Var2.n0 = true;
            s12Var2.setPadding(i6, 0, i6, 0);
            s12Var2.n0 = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (i6 << 1);
        s12Var2.n0 = true;
        int min = (int) (size2 / Math.min(4.5f, j22Var.E2.b()));
        if (j22Var.c3 != min) {
            j22Var.c3 = min;
            gl.d3(new no1(s12Var2, (byte) 21));
        }
        s12Var2.n0 = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        s12Var2.setMeasuredDimension(size3, size4);
        j12 j12Var = j22Var.Y1;
        g12 g12Var = j22Var.N1;
        int i8 = size3 - (i6 << 1);
        Object[] objArr = !j22Var.k() && j22Var.H.w == 0 && Math.abs(j22Var.a0 - ((float) j22Var.r0())) < 1.0f;
        if (objArr != false && !g12Var.N && !g12Var.e && !g12Var.O) {
            s12Var2.n0 = true;
            g12Var.k();
            s12Var2.n0 = false;
        }
        if (objArr != false && !j12Var.N && !j12Var.e && !j12Var.O) {
            s12Var2.n0 = true;
            j12Var.k();
            s12Var2.n0 = false;
        }
        s12Var2.n0 = true;
        for (x12 x12Var : x12VarArr) {
            if (x12Var != null) {
                x12Var.n();
            }
        }
        s12Var2.n0 = false;
        if (!j22Var.s3 && (s12Var = j22Var.d) != null) {
            j22Var.s3 = true;
            s12Var.post(j22Var.t3);
        }
        int max2 = Math.max(j22Var.T.e, f22Var.c) + (j22Var.G ? j22Var.H1.getOwnEmojiSearchPadding() : 0);
        s12Var2.n0 = true;
        int i9 = 0;
        while (i9 < 2) {
            x12 x12Var2 = i9 == 0 ? j22Var.H1 : j22Var.I1;
            if (x12Var2 == null) {
                z = z3;
            } else {
                int imeMode = x12Var2.getImeMode();
                if (imeMode != i7) {
                    if (imeMode == 2) {
                        i5 = f22Var.d;
                        if (x12Var2.n) {
                            z = false;
                            x12Var2.f = j22Var.T.e;
                            x12Var2.h = 0;
                        } else {
                            x12Var2.f = gl.M(62.0f) + (i5 > 0 ? 0 : max2);
                            if (i5 > 0) {
                                z = false;
                                max = 0;
                            } else {
                                z = false;
                                max = Math.max(0, f22Var.c - j22Var.T.e);
                            }
                            x12Var2.h = max;
                        }
                        x12Var2.N(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (x12Var2.n) {
                    }
                    x12Var2.N(i8, size4 - i5);
                } else {
                    if (j22Var.x0()) {
                        i5 = j22Var.b0;
                        if (i5 < 0) {
                            i5 = j22Var.T.g;
                        }
                        if (x12Var2.n) {
                        }
                        x12Var2.N(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (x12Var2.n) {
                    }
                    x12Var2.N(i8, size4 - i5);
                }
            }
            i9++;
            z3 = z;
            i7 = 1;
        }
        boolean z4 = z3;
        s12Var2.n0 = z4;
        int childCount = s12Var2.getChildCount();
        int i10 = z4 ? 1 : 0;
        while (i10 < childCount) {
            View childAt = s12Var2.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == j22Var.e1 || childAt == j22Var.k2) {
                    i3 = i8;
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    iy iyVar = j22Var.T;
                    int i11 = iyVar.c;
                    int i12 = iyVar.e;
                    if (childAt instanceof x12) {
                        x12 x12Var3 = (x12) childAt;
                        if (x12Var3.r) {
                            i11 = 0;
                        }
                        if (x12Var3.n) {
                            i12 = 0;
                        }
                        int imeMode2 = x12Var3.getImeMode();
                        if (imeMode2 != 1) {
                            if (imeMode2 == 2) {
                                i4 = f22Var.d;
                                if (i4 > 0) {
                                    i12 = i4;
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        } else {
                            if (j22Var.x0()) {
                                i4 = j22Var.b0;
                                if (i4 < 0) {
                                    i4 = j22Var.T.g;
                                }
                                if (i4 > 0) {
                                }
                            }
                            i4 = 0;
                            if (i4 > 0) {
                            }
                        }
                    }
                    if ((g12Var == null || !g12Var.n(childAt)) && (j12Var == null || !j12Var.n(childAt))) {
                        int length = x12VarArr.length;
                        int i13 = 0;
                        while (i13 < length) {
                            x12 x12Var4 = x12VarArr[i13];
                            int i14 = length;
                            if (x12Var4 == null || x12Var4.getOwnEmojiPanelView() != childAt) {
                                i13++;
                                length = i14;
                            }
                        }
                        int i15 = i11 + i12;
                        i3 = i8;
                        measureChildWithMargins(childAt, i, 0, makeMeasureSpec, i15);
                    }
                    if (g12Var.n(childAt) || j12Var.n(childAt)) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (z2) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + size4, TLObject.FLAG_30));
                    } else if (!gl.E && !j22Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (j22Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(gl.M(200.0f), getPaddingTop() + (size4 - j22Var.T.c)), TLObject.FLAG_30));
                    } else {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(getPaddingTop() + (size4 - j22Var.T.c), TLObject.FLAG_30));
                    }
                }
                i10++;
                s12Var2 = this;
                i8 = i3;
            }
            i3 = i8;
            i10++;
            s12Var2 = this;
            i8 = i3;
        }
    }

    @Override // android.view.View
    public final void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        j22 j22Var = this.q0;
        ul0 ul0Var = j22Var.J1;
        if (ul0Var != null) {
            iy iyVar = j22Var.T;
            ul0Var.u(gl.M(29.0f), gl.M(29.0f), iyVar.i, iyVar.h, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        j22 j22Var = this.q0;
        if (j22Var.H1.u(motionEvent)) {
            return true;
        }
        return !j22Var.N && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.n0) {
            return;
        }
        super.requestLayout();
    }

    @Override // android.view.View
    public final void setTranslationY(float f) {
        j22 j22Var = this.q0;
        d12 d12Var = j22Var.B2;
        ky kyVar = j22Var.f3;
        byte b = j22Var.E;
        if (b == 0) {
            this.o0 = f;
        }
        if (b == 1) {
            kyVar.t = Math.max(0.0f, -f);
        } else if (j22Var.U3 == null) {
            kyVar.t = 0.0f;
        }
        if (j22Var.E == 1) {
            x12 x12Var = j22Var.H1;
            if (f < 0.0f) {
                x12Var.setTranslationY(f);
                d12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                x12Var.setTranslationY(0.0f);
                d12Var.setTranslationY(((f / this.o0) * d12Var.getMeasuredHeight()) + (-f));
            }
            j22Var.d.invalidate();
        }
        super.setTranslationY(f + j22Var.E1);
        if (j22Var.E != 1) {
            j22Var.H1.t();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }

    @Override // wra
    public final void H(Canvas canvas, float f, Rect rect, Paint paint, boolean z) {
    }
}
