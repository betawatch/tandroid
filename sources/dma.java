// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class dma extends zua {
    public boolean a0;
    public final RectF b0;
    public boolean c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public final sn j0;
    public final /* synthetic */ rma k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dma(rma rmaVar, Context context) {
        super(context, null);
        this.k0 = rmaVar;
        this.a0 = false;
        this.b0 = new RectF();
        this.L = new cma(this, this);
        nm.B(aje.u0(aje.b5, rmaVar.K0));
        this.j0 = new sn(this, 0L, 350L, h63.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        rma rmaVar = this.k0;
        canvas.clipRect(0.0f, paddingTop + rmaVar.n2, getMeasuredWidth(), getMeasuredHeight() + rmaVar.n2 + nm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        in0 in0Var = this.k0.O2;
        if (!(view instanceof t54) || in0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        in0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(in0Var.m());
        in0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // zua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        ib ibVar = this.L;
        ibVar.b = this;
        ibVar.c();
    }

    @Override // zua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        rma rmaVar = this.k0;
        Drawable drawable = rmaVar.L1;
        FrameLayout frameLayout = rmaVar.v1;
        canvas.translate(0.0f, rmaVar.n2);
        int M = nm.M(6.0f) + (rmaVar.j2 - rmaVar.u0) + this.d0;
        int M2 = ((rmaVar.j2 - rmaVar.u0) - nm.M(13.0f)) + this.d0;
        rmaVar.R1 = M2;
        int M3 = nm.M(60.0f) + getMeasuredHeight();
        int i = rmaVar.u0;
        int i2 = M3 + i;
        if (rmaVar.Y) {
            f = 0.0f;
        } else {
            int i3 = rmaVar.A2.b;
            M += i3;
            f = this.j0.e(this.c0 && M2 + i < i3);
            M2 = nm.Y1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = rmaVar.u0 + M2 + rmaVar.n2;
        if (rmaVar.q1 != f2) {
            rmaVar.q1 = f2;
            rmaVar.k1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > rmaVar.A2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + rmaVar.u0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                n41 n41Var = n41.x;
                if (n41Var != null) {
                    s31 s31Var = n41Var.e;
                    if (s31Var != null) {
                        s31Var.setTop(true);
                    }
                    n41Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = nm.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = nm.M(4.0f) + M;
            RectF rectF = this.b0;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            aje.q0.setColor(aje.u0(aje.rj, rmaVar.K0));
            aje.q0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, nm.M(2.0f), nm.M(2.0f), aje.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = nm.B(aje.u0(aje.b5, rmaVar.K0)) > 0.721f && 0.0f > ((float) rmaVar.A2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.e0 = this.d0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.c0;
        rma rmaVar = this.k0;
        if (z) {
            if (motionEvent.getAction() == 0 && rmaVar.j2 != 0 && motionEvent.getY() < rmaVar.j2 - nm.M(30.0f)) {
                rmaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d0 - nm.M(30.0f)) {
            rmaVar.dismiss();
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
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int J = J();
        rma rmaVar = this.k0;
        wla wlaVar = rmaVar.m1;
        int max = (rmaVar.d || J > nm.M(20.0f) || nm.E) ? 0 : Math.max(rmaVar.A2.d, wlaVar.getEmojiPadding());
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
                int i13 = i12 & yv7.w1;
                int i14 = i12 & 7;
                if (i14 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i14 != 5) {
                    i7 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i13 == 16) {
                        if (i13 == 48) {
                            i10 = this.d0 + getPaddingTop() + layoutParams.topMargin;
                        } else if (i13 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = ((i4 - max) - i2) - measuredHeight3;
                            i9 = layoutParams.bottomMargin;
                        }
                        if (wlaVar != null && wlaVar.n(childAt)) {
                            if (nm.S1()) {
                                measuredHeight = getMeasuredHeight() + J;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == rmaVar.r1) {
                            i10 += rmaVar.A2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.d0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (wlaVar != null) {
                        if (nm.S1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == rmaVar.r1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = rmaVar.v0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (wlaVar != null) {
                }
                if (childAt == rmaVar.r1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
        rmaVar.P0();
        rmaVar.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        dma dmaVar = this;
        rma rmaVar = dmaVar.k0;
        sla slaVar = rmaVar.A1;
        FrameLayout frameLayout = rmaVar.W1;
        sla slaVar2 = rmaVar.z1;
        kf9 kf9Var = rmaVar.y1;
        int size = dmaVar.getLayoutParams().height > 0 ? dmaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        rmaVar.B1.G = dmaVar.getLayoutParams().height <= 0;
        rmaVar.D1.G = dmaVar.getLayoutParams().height <= 0;
        if (!rmaVar.Y) {
            dmaVar.a0 = true;
            int i5 = rmaVar.v0;
            dmaVar.setPadding(i5, rmaVar.A2.b, i5, 0);
            dmaVar.a0 = false;
        }
        int paddingTop = size - dmaVar.getPaddingTop();
        int x = g59.x(103.0f, Math.max(2, (int) Math.ceil(Math.max(rmaVar.G1.b(), rmaVar.E1.b() - 1) / 4.0f)), nm.M(48.0f) + nm.M(103.0f)) + rmaVar.u0;
        if (kf9Var.getVisibility() != 8) {
            int x2 = g59.x(103.0f, Math.max(2, (int) Math.ceil((rmaVar.F1.b() - 1) / 4.0f)), nm.M(48.0f) + nm.M(103.0f)) + rmaVar.u0;
            if (x2 > x) {
                x = nm.Y1(kf9Var.getAlpha(), x, x2);
            }
        }
        int i6 = x < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = nm.M((frameLayout != null ? 48 : 0) + 100) + rmaVar.A2.d;
        if (slaVar2.getPaddingTop() != i6 || slaVar2.getPaddingBottom() != M) {
            dmaVar.a0 = true;
            slaVar2.setPadding(0, i6, 0, M);
            kf9Var.setPadding(0, i6, 0, M);
            dmaVar.a0 = false;
        }
        if (rmaVar.d && dmaVar.getLayoutParams().height <= 0 && slaVar.getPaddingTop() != i6) {
            dmaVar.a0 = true;
            slaVar.setPadding(0, 0, 0, nm.M((frameLayout == null ? 0 : 48) + 60) + rmaVar.A2.d);
            dmaVar.a0 = false;
        }
        boolean z = x >= size;
        dmaVar.c0 = z;
        dmaVar.d0 = z ? 0 : size - x;
        dmaVar.a0 = true;
        rmaVar.z0(false);
        dmaVar.a0 = false;
        dmaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = rmaVar.v0;
        FrameLayout frameLayout2 = rmaVar.s1;
        wla wlaVar = rmaVar.m1;
        int i8 = size2 - (i7 << 1);
        int J = dmaVar.J();
        rmaVar.H2 = J;
        if (!wlaVar.Q && J <= nm.M(20.0f) && !wlaVar.e && !wlaVar.R) {
            dmaVar.a0 = true;
            wlaVar.k();
            dmaVar.a0 = false;
        }
        dmaVar.a0 = true;
        if (rmaVar.H2 <= nm.M(20.0f)) {
            if (!nm.E) {
                size3 -= rmaVar.d ? 0 : wlaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = wlaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!wlaVar.o()) {
                wlaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        dmaVar.a0 = false;
        int childCount = dmaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = dmaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!wlaVar.n(childAt)) {
                    dmaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!nm.E && !nm.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (nm.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(nm.M(200.0f), dmaVar.getPaddingTop() + (i11 - rmaVar.A2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(dmaVar.getPaddingTop() + (i11 - rmaVar.A2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            dmaVar = this;
        }
        rmaVar.P0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.k0.L && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.a0) {
            return;
        }
        super.requestLayout();
    }
}
