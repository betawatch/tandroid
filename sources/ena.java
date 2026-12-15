// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class ena extends mwa {
    public boolean U;
    public final RectF V;
    public boolean W;
    public int a0;
    public int b0;
    public int c0;
    public int d0;
    public int e0;
    public int f0;
    public final gn g0;
    public final /* synthetic */ tna h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ena(tna tnaVar, Context context) {
        super(context, null);
        this.h0 = tnaVar;
        this.U = false;
        this.V = new RectF();
        this.I = new dna(this, this);
        bm.B(cyb.u0(cyb.b5, tnaVar.H0));
        this.g0 = new gn(this, 0L, 350L, f73.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        tna tnaVar = this.h0;
        canvas.clipRect(0.0f, paddingTop + tnaVar.k2, getMeasuredWidth(), getMeasuredHeight() + tnaVar.k2 + bm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rm0 rm0Var = this.h0.L2;
        if (!(view instanceof o54) || rm0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        rm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(rm0Var.m());
        rm0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // mwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb kbVar = this.I;
        kbVar.b = this;
        kbVar.c();
    }

    @Override // mwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        tna tnaVar = this.h0;
        Drawable drawable = tnaVar.I1;
        FrameLayout frameLayout = tnaVar.s1;
        canvas.translate(0.0f, tnaVar.k2);
        int M = bm.M(6.0f) + (tnaVar.g2 - tnaVar.r0) + this.a0;
        int M2 = ((tnaVar.g2 - tnaVar.r0) - bm.M(13.0f)) + this.a0;
        tnaVar.O1 = M2;
        int M3 = bm.M(60.0f) + getMeasuredHeight();
        int i = tnaVar.r0;
        int i2 = M3 + i;
        if (tnaVar.V) {
            f = 0.0f;
        } else {
            int i3 = tnaVar.x2.b;
            M += i3;
            f = this.g0.d(this.W && M2 + i < i3);
            M2 = bm.X1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = tnaVar.r0 + M2 + tnaVar.k2;
        if (tnaVar.n1 != f2) {
            tnaVar.n1 = f2;
            tnaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > tnaVar.x2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + tnaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                e41 e41Var = e41.x;
                if (e41Var != null) {
                    i31 i31Var = e41Var.e;
                    if (i31Var != null) {
                        i31Var.setTop(true);
                    }
                    e41Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = bm.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = bm.M(4.0f) + M;
            RectF rectF = this.V;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            cyb.q0.setColor(cyb.u0(cyb.rj, tnaVar.H0));
            cyb.q0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), cyb.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = bm.B(cyb.u0(cyb.b5, tnaVar.H0)) > 0.721f && 0.0f > ((float) tnaVar.x2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.b0 = this.a0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.W;
        tna tnaVar = this.h0;
        if (z) {
            if (motionEvent.getAction() == 0 && tnaVar.g2 != 0 && motionEvent.getY() < tnaVar.g2 - bm.M(30.0f)) {
                tnaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.a0 - bm.M(30.0f)) {
            tnaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00be  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a1  */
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
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int J = J();
        tna tnaVar = this.h0;
        xma xmaVar = tnaVar.j1;
        int max = (tnaVar.d || J > bm.M(20.0f) || bm.E) ? 0 : Math.max(tnaVar.x2.d, xmaVar.getEmojiPadding());
        setBottomClip(max);
        for (int i11 = 0; i11 < childCount; i11++) {
            View childAt = getChildAt(i11);
            if (childAt.getVisibility() != 8) {
                FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) childAt.getLayoutParams();
                int measuredWidth = childAt.getMeasuredWidth();
                int measuredHeight3 = childAt.getMeasuredHeight();
                int i12 = layoutParams.gravity;
                if (i12 == -1) {
                    i12 = 51;
                }
                int i13 = i12 & rv7.w1;
                int i14 = i12 & 7;
                if (i14 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i14 != 5) {
                    i7 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i13 == 16) {
                        if (i13 == 48) {
                            i10 = this.a0 + getPaddingTop() + layoutParams.topMargin;
                        } else if (i13 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = ((i4 - max) - i2) - measuredHeight3;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (xmaVar != null && xmaVar.n(childAt)) {
                            if (bm.R1()) {
                                measuredHeight = getMeasuredHeight() + J;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == tnaVar.o1) {
                            i10 += tnaVar.x2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.a0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (xmaVar != null) {
                        if (bm.R1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == tnaVar.o1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = tnaVar.s0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (xmaVar != null) {
                }
                if (childAt == tnaVar.o1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
        tnaVar.O0();
        tnaVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        ena enaVar = this;
        tna tnaVar = enaVar.h0;
        tma tmaVar = tnaVar.x1;
        FrameLayout frameLayout = tnaVar.T1;
        tma tmaVar2 = tnaVar.w1;
        dg9 dg9Var = tnaVar.v1;
        int size = enaVar.getLayoutParams().height > 0 ? enaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        tnaVar.y1.G = enaVar.getLayoutParams().height <= 0;
        tnaVar.A1.G = enaVar.getLayoutParams().height <= 0;
        if (!tnaVar.V) {
            enaVar.U = true;
            int i5 = tnaVar.s0;
            enaVar.setPadding(i5, tnaVar.x2.b, i5, 0);
            enaVar.U = false;
        }
        int paddingTop = size - enaVar.getPaddingTop();
        int x = ps9.x(103.0f, Math.max(2, (int) Math.ceil(Math.max(tnaVar.D1.b(), tnaVar.B1.b() - 1) / 4.0f)), bm.M(48.0f) + bm.M(103.0f)) + tnaVar.r0;
        if (dg9Var.getVisibility() != 8) {
            int x2 = ps9.x(103.0f, Math.max(2, (int) Math.ceil((tnaVar.C1.b() - 1) / 4.0f)), bm.M(48.0f) + bm.M(103.0f)) + tnaVar.r0;
            if (x2 > x) {
                x = bm.X1(dg9Var.getAlpha(), x, x2);
            }
        }
        int i6 = x < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = bm.M((frameLayout != null ? 48 : 0) + 100) + tnaVar.x2.d;
        if (tmaVar2.getPaddingTop() != i6 || tmaVar2.getPaddingBottom() != M) {
            enaVar.U = true;
            tmaVar2.setPadding(0, i6, 0, M);
            dg9Var.setPadding(0, i6, 0, M);
            enaVar.U = false;
        }
        if (tnaVar.d && enaVar.getLayoutParams().height <= 0 && tmaVar.getPaddingTop() != i6) {
            enaVar.U = true;
            tmaVar.setPadding(0, 0, 0, bm.M((frameLayout == null ? 0 : 48) + 60) + tnaVar.x2.d);
            enaVar.U = false;
        }
        boolean z = x >= size;
        enaVar.W = z;
        enaVar.a0 = z ? 0 : size - x;
        enaVar.U = true;
        tnaVar.y0(false);
        enaVar.U = false;
        enaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = tnaVar.s0;
        FrameLayout frameLayout2 = tnaVar.p1;
        xma xmaVar = tnaVar.j1;
        int i8 = size2 - (i7 << 1);
        int J = enaVar.J();
        tnaVar.E2 = J;
        if (!xmaVar.N && J <= bm.M(20.0f) && !xmaVar.e && !xmaVar.O) {
            enaVar.U = true;
            xmaVar.k();
            enaVar.U = false;
        }
        enaVar.U = true;
        if (tnaVar.E2 <= bm.M(20.0f)) {
            if (!bm.E) {
                size3 -= tnaVar.d ? 0 : xmaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = xmaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!xmaVar.o()) {
                xmaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        enaVar.U = false;
        int childCount = enaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = enaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!xmaVar.n(childAt)) {
                    enaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!bm.E && !bm.R1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (bm.R1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(200.0f), enaVar.getPaddingTop() + (i11 - tnaVar.x2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(enaVar.getPaddingTop() + (i11 - tnaVar.x2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            enaVar = this;
        }
        tnaVar.O0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.h0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.U) {
            return;
        }
        super.requestLayout();
    }
}
