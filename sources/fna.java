// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class fna extends nwa {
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
    public final /* synthetic */ una h0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fna(una unaVar, Context context) {
        super(context, null);
        this.h0 = unaVar;
        this.U = false;
        this.V = new RectF();
        this.I = new ena(this, this);
        bm.B(eyb.u0(eyb.b5, unaVar.H0));
        this.g0 = new gn(this, 0L, 350L, f73.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        una unaVar = this.h0;
        canvas.clipRect(0.0f, paddingTop + unaVar.k2, getMeasuredWidth(), getMeasuredHeight() + unaVar.k2 + bm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        rm0 rm0Var = this.h0.L2;
        if (!(view instanceof p54) || rm0Var == null) {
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

    @Override // nwa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb kbVar = this.I;
        kbVar.b = this;
        kbVar.c();
    }

    @Override // nwa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        una unaVar = this.h0;
        Drawable drawable = unaVar.I1;
        FrameLayout frameLayout = unaVar.s1;
        canvas.translate(0.0f, unaVar.k2);
        int M = bm.M(6.0f) + (unaVar.g2 - unaVar.r0) + this.a0;
        int M2 = ((unaVar.g2 - unaVar.r0) - bm.M(13.0f)) + this.a0;
        unaVar.O1 = M2;
        int M3 = bm.M(60.0f) + getMeasuredHeight();
        int i = unaVar.r0;
        int i2 = M3 + i;
        if (unaVar.V) {
            f = 0.0f;
        } else {
            int i3 = unaVar.x2.b;
            M += i3;
            f = this.g0.d(this.W && M2 + i < i3);
            M2 = bm.X1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = unaVar.r0 + M2 + unaVar.k2;
        if (unaVar.n1 != f2) {
            unaVar.n1 = f2;
            unaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > unaVar.x2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + unaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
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
            eyb.q0.setColor(eyb.u0(eyb.rj, unaVar.H0));
            eyb.q0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, bm.M(2.0f), bm.M(2.0f), eyb.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = bm.B(eyb.u0(eyb.b5, unaVar.H0)) > 0.721f && 0.0f > ((float) unaVar.x2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.b0 = this.a0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.W;
        una unaVar = this.h0;
        if (z) {
            if (motionEvent.getAction() == 0 && unaVar.g2 != 0 && motionEvent.getY() < unaVar.g2 - bm.M(30.0f)) {
                unaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.a0 - bm.M(30.0f)) {
            unaVar.dismiss();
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
    @Override // nwa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        una unaVar = this.h0;
        yma ymaVar = unaVar.j1;
        int max = (unaVar.d || J > bm.M(20.0f) || bm.E) ? 0 : Math.max(unaVar.x2.d, ymaVar.getEmojiPadding());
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
                int i13 = i12 & sv7.w1;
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
                        if (ymaVar != null && ymaVar.n(childAt)) {
                            if (bm.R1()) {
                                measuredHeight = getMeasuredHeight() + J;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == unaVar.o1) {
                            i10 += unaVar.x2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.a0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (ymaVar != null) {
                        if (bm.R1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == unaVar.o1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = unaVar.s0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (ymaVar != null) {
                }
                if (childAt == unaVar.o1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
        unaVar.O0();
        unaVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        fna fnaVar = this;
        una unaVar = fnaVar.h0;
        uma umaVar = unaVar.x1;
        FrameLayout frameLayout = unaVar.T1;
        uma umaVar2 = unaVar.w1;
        eg9 eg9Var = unaVar.v1;
        int size = fnaVar.getLayoutParams().height > 0 ? fnaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        unaVar.y1.G = fnaVar.getLayoutParams().height <= 0;
        unaVar.A1.G = fnaVar.getLayoutParams().height <= 0;
        if (!unaVar.V) {
            fnaVar.U = true;
            int i5 = unaVar.s0;
            fnaVar.setPadding(i5, unaVar.x2.b, i5, 0);
            fnaVar.U = false;
        }
        int paddingTop = size - fnaVar.getPaddingTop();
        int x = qs9.x(103.0f, Math.max(2, (int) Math.ceil(Math.max(unaVar.D1.b(), unaVar.B1.b() - 1) / 4.0f)), bm.M(48.0f) + bm.M(103.0f)) + unaVar.r0;
        if (eg9Var.getVisibility() != 8) {
            int x2 = qs9.x(103.0f, Math.max(2, (int) Math.ceil((unaVar.C1.b() - 1) / 4.0f)), bm.M(48.0f) + bm.M(103.0f)) + unaVar.r0;
            if (x2 > x) {
                x = bm.X1(eg9Var.getAlpha(), x, x2);
            }
        }
        int i6 = x < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = bm.M((frameLayout != null ? 48 : 0) + 100) + unaVar.x2.d;
        if (umaVar2.getPaddingTop() != i6 || umaVar2.getPaddingBottom() != M) {
            fnaVar.U = true;
            umaVar2.setPadding(0, i6, 0, M);
            eg9Var.setPadding(0, i6, 0, M);
            fnaVar.U = false;
        }
        if (unaVar.d && fnaVar.getLayoutParams().height <= 0 && umaVar.getPaddingTop() != i6) {
            fnaVar.U = true;
            umaVar.setPadding(0, 0, 0, bm.M((frameLayout == null ? 0 : 48) + 60) + unaVar.x2.d);
            fnaVar.U = false;
        }
        boolean z = x >= size;
        fnaVar.W = z;
        fnaVar.a0 = z ? 0 : size - x;
        fnaVar.U = true;
        unaVar.y0(false);
        fnaVar.U = false;
        fnaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = unaVar.s0;
        FrameLayout frameLayout2 = unaVar.p1;
        yma ymaVar = unaVar.j1;
        int i8 = size2 - (i7 << 1);
        int J = fnaVar.J();
        unaVar.E2 = J;
        if (!ymaVar.N && J <= bm.M(20.0f) && !ymaVar.e && !ymaVar.O) {
            fnaVar.U = true;
            ymaVar.k();
            fnaVar.U = false;
        }
        fnaVar.U = true;
        if (unaVar.E2 <= bm.M(20.0f)) {
            if (!bm.E) {
                size3 -= unaVar.d ? 0 : ymaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = ymaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!ymaVar.o()) {
                ymaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        fnaVar.U = false;
        int childCount = fnaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = fnaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!ymaVar.n(childAt)) {
                    fnaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!bm.E && !bm.R1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (bm.R1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(bm.M(200.0f), fnaVar.getPaddingTop() + (i11 - unaVar.x2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(fnaVar.getPaddingTop() + (i11 - unaVar.x2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            fnaVar = this;
        }
        unaVar.O0();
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
