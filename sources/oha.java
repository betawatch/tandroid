// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class oha extends cqa {
    public boolean a0;
    public final RectF b0;
    public boolean c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public final un j0;
    public final /* synthetic */ bia k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oha(bia biaVar, Context context) {
        super(context, null);
        this.k0 = biaVar;
        this.a0 = false;
        this.b0 = new RectF();
        this.L = new nha(this, this);
        pm.B(ave.u0(ave.b5, biaVar.K0));
        this.j0 = new un(this, 0L, 350L, t43.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        bia biaVar = this.k0;
        canvas.clipRect(0.0f, paddingTop + biaVar.n2, getMeasuredWidth(), getMeasuredHeight() + biaVar.n2 + pm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        cn0 cn0Var = this.k0.O2;
        if (!(view instanceof w34) || cn0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        cn0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(cn0Var.m());
        cn0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb kbVar = this.L;
        kbVar.b = this;
        kbVar.c();
    }

    @Override // cqa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        bia biaVar = this.k0;
        Drawable drawable = biaVar.L1;
        FrameLayout frameLayout = biaVar.v1;
        canvas.translate(0.0f, biaVar.n2);
        int M = pm.M(6.0f) + (biaVar.j2 - biaVar.u0) + this.d0;
        int M2 = ((biaVar.j2 - biaVar.u0) - pm.M(13.0f)) + this.d0;
        biaVar.R1 = M2;
        int M3 = pm.M(60.0f) + getMeasuredHeight();
        int i = biaVar.u0;
        int i2 = M3 + i;
        if (biaVar.Y) {
            f = 0.0f;
        } else {
            int i3 = biaVar.A2.b;
            M += i3;
            f = this.j0.e(this.c0 && M2 + i < i3);
            M2 = pm.Y1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = biaVar.u0 + M2 + biaVar.n2;
        if (biaVar.q1 != f2) {
            biaVar.q1 = f2;
            biaVar.k1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > biaVar.A2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + biaVar.u0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                c41 c41Var = c41.x;
                if (c41Var != null) {
                    h31 h31Var = c41Var.e;
                    if (h31Var != null) {
                        h31Var.setTop(true);
                    }
                    c41Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = pm.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = pm.M(4.0f) + M;
            RectF rectF = this.b0;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            ave.q0.setColor(ave.u0(ave.rj, biaVar.K0));
            ave.q0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, pm.M(2.0f), pm.M(2.0f), ave.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = pm.B(ave.u0(ave.b5, biaVar.K0)) > 0.721f && 0.0f > ((float) biaVar.A2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.e0 = this.d0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.c0;
        bia biaVar = this.k0;
        if (z) {
            if (motionEvent.getAction() == 0 && biaVar.j2 != 0 && motionEvent.getY() < biaVar.j2 - pm.M(30.0f)) {
                biaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d0 - pm.M(30.0f)) {
            biaVar.dismiss();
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
    @Override // cqa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        bia biaVar = this.k0;
        hha hhaVar = biaVar.m1;
        int max = (biaVar.d || J > pm.M(20.0f) || pm.E) ? 0 : Math.max(biaVar.A2.d, hhaVar.getEmojiPadding());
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
                int i13 = i12 & ws7.w1;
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
                        if (hhaVar != null && hhaVar.n(childAt)) {
                            if (pm.S1()) {
                                measuredHeight = getMeasuredHeight() + J;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == biaVar.r1) {
                            i10 += biaVar.A2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.d0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (hhaVar != null) {
                        if (pm.S1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == biaVar.r1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = biaVar.v0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (hhaVar != null) {
                }
                if (childAt == biaVar.r1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
        biaVar.P0();
        biaVar.Q0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        oha ohaVar = this;
        bia biaVar = ohaVar.k0;
        dha dhaVar = biaVar.A1;
        FrameLayout frameLayout = biaVar.W1;
        dha dhaVar2 = biaVar.z1;
        rb9 rb9Var = biaVar.y1;
        int size = ohaVar.getLayoutParams().height > 0 ? ohaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        biaVar.B1.G = ohaVar.getLayoutParams().height <= 0;
        biaVar.D1.G = ohaVar.getLayoutParams().height <= 0;
        if (!biaVar.Y) {
            ohaVar.a0 = true;
            int i5 = biaVar.v0;
            ohaVar.setPadding(i5, biaVar.A2.b, i5, 0);
            ohaVar.a0 = false;
        }
        int paddingTop = size - ohaVar.getPaddingTop();
        int x = dd8.x(103.0f, Math.max(2, (int) Math.ceil(Math.max(biaVar.G1.b(), biaVar.E1.b() - 1) / 4.0f)), pm.M(48.0f) + pm.M(103.0f)) + biaVar.u0;
        if (rb9Var.getVisibility() != 8) {
            int x2 = dd8.x(103.0f, Math.max(2, (int) Math.ceil((biaVar.F1.b() - 1) / 4.0f)), pm.M(48.0f) + pm.M(103.0f)) + biaVar.u0;
            if (x2 > x) {
                x = pm.Y1(rb9Var.getAlpha(), x, x2);
            }
        }
        int i6 = x < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = pm.M((frameLayout != null ? 48 : 0) + 100) + biaVar.A2.d;
        if (dhaVar2.getPaddingTop() != i6 || dhaVar2.getPaddingBottom() != M) {
            ohaVar.a0 = true;
            dhaVar2.setPadding(0, i6, 0, M);
            rb9Var.setPadding(0, i6, 0, M);
            ohaVar.a0 = false;
        }
        if (biaVar.d && ohaVar.getLayoutParams().height <= 0 && dhaVar.getPaddingTop() != i6) {
            ohaVar.a0 = true;
            dhaVar.setPadding(0, 0, 0, pm.M((frameLayout == null ? 0 : 48) + 60) + biaVar.A2.d);
            ohaVar.a0 = false;
        }
        boolean z = x >= size;
        ohaVar.c0 = z;
        ohaVar.d0 = z ? 0 : size - x;
        ohaVar.a0 = true;
        biaVar.y0(false);
        ohaVar.a0 = false;
        ohaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = biaVar.v0;
        FrameLayout frameLayout2 = biaVar.s1;
        hha hhaVar = biaVar.m1;
        int i8 = size2 - (i7 << 1);
        int J = ohaVar.J();
        biaVar.H2 = J;
        if (!hhaVar.Q && J <= pm.M(20.0f) && !hhaVar.e && !hhaVar.R) {
            ohaVar.a0 = true;
            hhaVar.k();
            ohaVar.a0 = false;
        }
        ohaVar.a0 = true;
        if (biaVar.H2 <= pm.M(20.0f)) {
            if (!pm.E) {
                size3 -= biaVar.d ? 0 : hhaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = hhaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!hhaVar.o()) {
                hhaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        ohaVar.a0 = false;
        int childCount = ohaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = ohaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!hhaVar.n(childAt)) {
                    ohaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!pm.E && !pm.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (pm.S1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pm.M(200.0f), ohaVar.getPaddingTop() + (i11 - biaVar.A2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(ohaVar.getPaddingTop() + (i11 - biaVar.A2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            ohaVar = this;
        }
        biaVar.P0();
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
