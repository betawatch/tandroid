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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class k22 extends bva {
    public int T;
    public boolean U;
    public float V;
    public final Paint W;
    public final /* synthetic */ b32 a0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k22(b32 b32Var, Context context) {
        super(context, null);
        this.a0 = b32Var;
        this.W = new Paint();
    }

    @Override // bva
    public final int J() {
        fz fzVar = this.a0.T;
        int max = Math.max(0, fzVar.g - fzVar.e);
        int i = max >= am.M(20.0f) ? max : 0;
        this.f = i;
        return i;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        b32 b32Var;
        ewb ewbVar;
        float f;
        ewb ewbVar2;
        int max;
        int measuredHeight;
        int i;
        RectF rectF;
        int i2;
        int i3;
        b32 b32Var2 = this.a0;
        int i4 = b32Var2.w;
        rm0 rm0Var = b32Var2.J1;
        ewb ewbVar3 = b32Var2.a;
        if (b32Var2.H1 != null) {
            hz hzVar = b32Var2.f3;
            if (hzVar.x) {
                float M = am.M(1.0f) + hzVar.u;
                b32Var2.e(hzVar.h, -hzVar.c, hzVar.i, M, canvas);
                if (hzVar.v > 0.0f) {
                    int M2 = am.M(24.0f);
                    float f2 = M2;
                    b32Var2.e(hzVar.h, M, r2 + M2, hzVar.u + f2, canvas);
                    b32Var2.e(r2 - M2, M, hzVar.i, hzVar.u + f2, canvas);
                }
                canvas2 = canvas;
            } else {
                b32Var2.e(hzVar.h, -hzVar.c, hzVar.i, am.M(45.0f) + hzVar.e, canvas);
                canvas2 = canvas;
            }
            b32Var = b32Var2;
            float f3 = 1.0f - b32Var.g4;
            vy vyVar = b32Var.b4;
            hz hzVar2 = b32Var.f3;
            int measuredWidth = getMeasuredWidth();
            int w0 = jwb.w0(jwb.xj, ewbVar3);
            RectF rectF2 = b32Var.q4 ? b32Var.o4 : null;
            RectF rectF3 = vyVar.e;
            int i5 = vyVar.b;
            f = 0.0f;
            Paint paint = vyVar.d;
            int round = Math.round(hzVar2.u);
            if (rectF2 == null) {
                vyVar.b(canvas2, hzVar2, measuredWidth, round);
                i2 = w0;
                i3 = round;
                i = i5;
                ewbVar = ewbVar3;
                rectF = rectF3;
            } else {
                float w = gp9.w(45.0f, hzVar2.e, i5);
                float f4 = round - i5;
                float f5 = measuredWidth;
                i = i5;
                RectF rectF4 = rectF2;
                ewbVar = ewbVar3;
                rectF = rectF3;
                i2 = w0;
                i3 = round;
                vyVar.c(canvas2, hzVar2, measuredWidth, i3, 0.0f, f4, f5, rectF2.top);
                canvas2 = canvas;
                vyVar.c(canvas2, hzVar2, measuredWidth, i3, 0.0f, rectF4.bottom, f5, w);
                vyVar.c(canvas2, hzVar2, measuredWidth, i3, 0.0f, rectF4.top, rectF4.left, rectF4.bottom);
                vyVar.c(canvas2, hzVar2, measuredWidth, i3, rectF4.right, rectF4.top, f5, rectF4.bottom);
            }
            int alpha = (int) (Color.alpha(i2) * f3 * hzVar2.v);
            if (alpha > 0) {
                float M3 = am.M(20.0f) + (i3 - i);
                int M4 = am.M(36.0f);
                rectF.set((measuredWidth - M4) / 2.0f, M3, (measuredWidth + M4) / 2.0f, am.M(4.0f) + M3);
                paint.setColor(i2);
                paint.setAlpha(alpha);
                canvas2.drawRoundRect(rectF, am.M(2.0f), am.M(2.0f), paint);
            }
        } else {
            canvas2 = canvas;
            b32Var = b32Var2;
            ewbVar = ewbVar3;
            f = 0.0f;
        }
        super.dispatchDraw(canvas);
        if (rm0Var != null && b32Var.H.w > 0) {
            vw3 j0 = b32Var.j0();
            y44 emojiView = (j0 == null || !j0.e) ? null : j0.getEmojiView();
            if (emojiView != null && ((!emojiView.isLaidOut() || emojiView.getHeight() <= 0) && (measuredHeight = (int) (getMeasuredHeight() - b32Var.a0)) < getMeasuredHeight())) {
                canvas2.save();
                rm0Var.setBounds(i4, measuredHeight, getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(rm0Var.m());
                rm0Var.draw(canvas2);
                canvas2.restore();
            }
        }
        int i6 = b32Var.T.e;
        if (rm0Var == null || i6 <= 0 || am.S0(i6) <= f) {
            return;
        }
        int i7 = 0;
        while (i7 < 2) {
            vw3 vw3Var = i7 == 0 ? b32Var.N1 : b32Var.Y1;
            y44 emojiView2 = vw3Var != null ? vw3Var.getEmojiView() : null;
            if (emojiView2 == null || emojiView2.getVisibility() != 0 || (max = Math.max(getMeasuredHeight() - i6, (int) emojiView2.getY())) >= getMeasuredHeight()) {
                ewbVar2 = ewbVar;
            } else {
                ewbVar2 = ewbVar;
                int r1 = jwb.r1(am.S0(i6), jwb.w0(jwb.zf, ewbVar2));
                Paint paint2 = this.W;
                paint2.setColor(r1);
                canvas2.save();
                rm0Var.setBounds(i4, (int) emojiView2.getY(), getMeasuredWidth() - i4, getMeasuredHeight());
                canvas2.clipPath(rm0Var.m());
                canvas.drawRect(i4, max, getMeasuredWidth() - i4, getMeasuredHeight(), paint2);
                canvas.restore();
            }
            i7++;
            canvas2 = canvas;
            ewbVar = ewbVar2;
        }
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        b32 b32Var = this.a0;
        int i = b32Var.w;
        qta qtaVar = b32Var.h2;
        hz hzVar = b32Var.f3;
        rm0 rm0Var = b32Var.J1;
        if (view instanceof p22) {
            if (view.getAlpha() <= 0.0f) {
                return false;
            }
            if (!hzVar.m) {
                return super.drawChild(canvas, view, j);
            }
            canvas.save();
            b32Var.b4.a(canvas, hzVar);
            boolean drawChild = super.drawChild(canvas, view, j);
            canvas.restore();
            return drawChild;
        }
        if (view != b32Var.g2 && view != qtaVar) {
            if (!(view instanceof y44) || rm0Var == null) {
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
        if (alpha >= 1.0f || view == qtaVar) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        canvas.clipRect(view.getX(), (hzVar.u - b32Var.s) + am.M(20.0f), view.getX() + view.getWidth(), view.getY() + view.getHeight());
        boolean drawChild3 = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild3;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        b32 b32Var = this.a0;
        if (!b32Var.H1.v(motionEvent)) {
            if (motionEvent.getAction() == 0 && b32Var.f3.b[0] != 0) {
                if (b32Var.n(getX() + motionEvent.getX(), getY() + motionEvent.getY())) {
                    if (b32Var.H1.z()) {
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
    @Override // bva, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        int i11 = this.T;
        int i12 = i3 - i;
        b32 b32Var = this.a0;
        if (i11 != i12) {
            this.T = i12;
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
                fz fzVar = b32Var.T;
                int i14 = fzVar.c;
                int i15 = fzVar.e;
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
                int i17 = i16 & ru7.w1;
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
                            i8 = ah4.f(i4, i15, i2, measuredHeight);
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
        b32 b32Var = k22Var2.a0;
        p22[] p22VarArr = b32Var.F1;
        boolean z2 = b32Var.l1;
        x22 x22Var = b32Var.o3;
        int i6 = b32Var.w;
        int size = k22Var2.getLayoutParams().height > 0 ? k22Var2.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i7 = 1;
        boolean z3 = false;
        if (!z2) {
            k22Var2.U = true;
            k22Var2.setPadding(i6, 0, i6, 0);
            k22Var2.U = false;
        }
        int size2 = View.MeasureSpec.getSize(i) - (i6 << 1);
        k22Var2.U = true;
        int min = (int) (size2 / Math.min(4.5f, b32Var.E2.b()));
        if (b32Var.c3 != min) {
            b32Var.c3 = min;
            am.f3(new jp1(k22Var2, (byte) 21));
        }
        k22Var2.U = false;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size3 = View.MeasureSpec.getSize(i);
        int size4 = View.MeasureSpec.getSize(makeMeasureSpec);
        k22Var2.setMeasuredDimension(size3, size4);
        b22 b22Var = b32Var.Y1;
        y12 y12Var = b32Var.N1;
        int i8 = size3 - (i6 << 1);
        Object[] objArr = !b32Var.k() && b32Var.H.w == 0 && Math.abs(b32Var.a0 - ((float) b32Var.r0())) < 1.0f;
        if (objArr != false && !y12Var.N && !y12Var.e && !y12Var.O) {
            k22Var2.U = true;
            y12Var.k();
            k22Var2.U = false;
        }
        if (objArr != false && !b22Var.N && !b22Var.e && !b22Var.O) {
            k22Var2.U = true;
            b22Var.k();
            k22Var2.U = false;
        }
        k22Var2.U = true;
        for (p22 p22Var : p22VarArr) {
            if (p22Var != null) {
                p22Var.n();
            }
        }
        k22Var2.U = false;
        if (!b32Var.s3 && (k22Var = b32Var.d) != null) {
            b32Var.s3 = true;
            k22Var.post(b32Var.t3);
        }
        int max2 = Math.max(b32Var.T.e, x22Var.c) + (b32Var.G ? b32Var.H1.getOwnEmojiSearchPadding() : 0);
        k22Var2.U = true;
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
                            p22Var2.f = am.M(62.0f) + (i5 > 0 ? 0 : max2);
                            if (i5 > 0) {
                                z = false;
                                max = 0;
                            } else {
                                z = false;
                                max = Math.max(0, x22Var.c - b32Var.T.e);
                            }
                            p22Var2.h = max;
                        }
                        p22Var2.N(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (p22Var2.n) {
                    }
                    p22Var2.N(i8, size4 - i5);
                } else {
                    if (b32Var.x0()) {
                        i5 = b32Var.b0;
                        if (i5 < 0) {
                            i5 = b32Var.T.g;
                        }
                        if (p22Var2.n) {
                        }
                        p22Var2.N(i8, size4 - i5);
                    }
                    i5 = 0;
                    if (p22Var2.n) {
                    }
                    p22Var2.N(i8, size4 - i5);
                }
            }
            i9++;
            z3 = z;
            i7 = 1;
        }
        boolean z4 = z3;
        k22Var2.U = z4;
        int childCount = k22Var2.getChildCount();
        int i10 = z4 ? 1 : 0;
        while (i10 < childCount) {
            View childAt = k22Var2.getChildAt(i10);
            if (childAt != null && childAt.getVisibility() != 8) {
                if (childAt == b32Var.e1 || childAt == b32Var.k2) {
                    i3 = i8;
                    measureChildWithMargins(childAt, i, 0, makeMeasureSpec, 0);
                } else {
                    fz fzVar = b32Var.T;
                    int i11 = fzVar.c;
                    int i12 = fzVar.e;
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
                    } else if (!am.E && !b32Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                    } else if (b32Var.m()) {
                        childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(am.M(200.0f), getPaddingTop() + (size4 - b32Var.T.c)), TLObject.FLAG_30));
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
        b32 b32Var = this.a0;
        rm0 rm0Var = b32Var.J1;
        if (rm0Var != null) {
            fz fzVar = b32Var.T;
            rm0Var.u(am.M(29.0f), am.M(29.0f), fzVar.i, fzVar.h, true);
        }
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        b32 b32Var = this.a0;
        if (b32Var.H1.v(motionEvent)) {
            return true;
        }
        return !b32Var.N && super.onTouchEvent(motionEvent);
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
        b32 b32Var = this.a0;
        v12 v12Var = b32Var.B2;
        hz hzVar = b32Var.f3;
        byte b = b32Var.E;
        if (b == 0) {
            this.V = f;
        }
        if (b == 1) {
            hzVar.t = Math.max(0.0f, -f);
        } else if (b32Var.U3 == null) {
            hzVar.t = 0.0f;
        }
        if (b32Var.E == 1) {
            p22 p22Var = b32Var.H1;
            if (f < 0.0f) {
                p22Var.setTranslationY(f);
                v12Var.setTranslationY(0.0f);
                f = 0.0f;
            } else {
                p22Var.setTranslationY(0.0f);
                v12Var.setTranslationY(((f / this.V) * v12Var.getMeasuredHeight()) + (-f));
            }
            b32Var.d.invalidate();
        }
        super.setTranslationY(f + b32Var.E1);
        if (b32Var.E != 1) {
            b32Var.H1.u();
        }
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
    }
}
