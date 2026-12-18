// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class fva extends l4b {
    public boolean a0;
    public final RectF b0;
    public boolean c0;
    public int d0;
    public int e0;
    public int f0;
    public int g0;
    public int h0;
    public int i0;
    public final hn j0;
    public final /* synthetic */ tva k0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public fva(tva tvaVar, Context context) {
        super(context, null);
        this.k0 = tvaVar;
        this.a0 = false;
        this.b0 = new RectF();
        this.L = new eva(this, this);
        cm.B(j6c.u0(j6c.b5, tvaVar.K0));
        this.j0 = new hn(this, 0L, 350L, i83.h);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        tva tvaVar = this.k0;
        canvas.clipRect(0.0f, paddingTop + tvaVar.n2, getMeasuredWidth(), getMeasuredHeight() + tvaVar.n2 + cm.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hn0 hn0Var = this.k0.O2;
        if (!(view instanceof i84) || hn0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        hn0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(hn0Var.m());
        hn0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // l4b, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        kb kbVar = this.L;
        kbVar.b = this;
        kbVar.c();
    }

    @Override // l4b, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.L.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        tva tvaVar = this.k0;
        Drawable drawable = tvaVar.L1;
        FrameLayout frameLayout = tvaVar.v1;
        canvas.translate(0.0f, tvaVar.n2);
        int M = cm.M(6.0f) + (tvaVar.j2 - tvaVar.u0) + this.d0;
        int M2 = ((tvaVar.j2 - tvaVar.u0) - cm.M(13.0f)) + this.d0;
        tvaVar.R1 = M2;
        int M3 = cm.M(60.0f) + getMeasuredHeight();
        int i = tvaVar.u0;
        int i2 = M3 + i;
        if (tvaVar.Y) {
            f = 0.0f;
        } else {
            int i3 = tvaVar.A2.b;
            M += i3;
            f = this.j0.d(this.c0 && M2 + i < i3);
            M2 = cm.X1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = tvaVar.u0 + M2 + tvaVar.n2;
        if (tvaVar.q1 != f2) {
            tvaVar.q1 = f2;
            tvaVar.k1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > tvaVar.A2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + tvaVar.u0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                w41 w41Var = w41.x;
                if (w41Var != null) {
                    a41 a41Var = w41Var.e;
                    if (a41Var != null) {
                        a41Var.setTop(true);
                    }
                    w41Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = cm.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = cm.M(4.0f) + M;
            RectF rectF = this.b0;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            j6c.q0.setColor(j6c.u0(j6c.rj, tvaVar.K0));
            j6c.q0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, cm.M(2.0f), cm.M(2.0f), j6c.q0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = cm.B(j6c.u0(j6c.b5, tvaVar.K0)) > 0.721f && 0.0f > ((float) tvaVar.A2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.e0 = this.d0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.c0;
        tva tvaVar = this.k0;
        if (z) {
            if (motionEvent.getAction() == 0 && tvaVar.j2 != 0 && motionEvent.getY() < tvaVar.j2 - cm.M(30.0f)) {
                tvaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.d0 - cm.M(30.0f)) {
            tvaVar.dismiss();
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
        int measuredHeight;
        int measuredHeight2;
        int childCount = getChildCount();
        int J = J();
        tva tvaVar = this.k0;
        yua yuaVar = tvaVar.m1;
        int max = (tvaVar.d || J > cm.M(20.0f) || cm.E) ? 0 : Math.max(tvaVar.A2.d, yuaVar.getEmojiPadding());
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
                int i13 = i12 & v18.w1;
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
                        if (yuaVar != null && yuaVar.n(childAt)) {
                            if (cm.R1()) {
                                measuredHeight = getMeasuredHeight() + J;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == tvaVar.r1) {
                            i10 += tvaVar.A2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.d0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (yuaVar != null) {
                        if (cm.R1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == tvaVar.r1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = tvaVar.v0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (yuaVar != null) {
                }
                if (childAt == tvaVar.r1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        K();
        tvaVar.O0();
        tvaVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        fva fvaVar = this;
        tva tvaVar = fvaVar.k0;
        uua uuaVar = tvaVar.A1;
        FrameLayout frameLayout = tvaVar.W1;
        uua uuaVar2 = tvaVar.z1;
        bn9 bn9Var = tvaVar.y1;
        int size = fvaVar.getLayoutParams().height > 0 ? fvaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        tvaVar.B1.G = fvaVar.getLayoutParams().height <= 0;
        tvaVar.D1.G = fvaVar.getLayoutParams().height <= 0;
        if (!tvaVar.Y) {
            fvaVar.a0 = true;
            int i5 = tvaVar.v0;
            fvaVar.setPadding(i5, tvaVar.A2.b, i5, 0);
            fvaVar.a0 = false;
        }
        int paddingTop = size - fvaVar.getPaddingTop();
        int y = le9.y(103.0f, Math.max(2, (int) Math.ceil(Math.max(tvaVar.G1.b(), tvaVar.E1.b() - 1) / 4.0f)), cm.M(48.0f) + cm.M(103.0f)) + tvaVar.u0;
        if (bn9Var.getVisibility() != 8) {
            int y2 = le9.y(103.0f, Math.max(2, (int) Math.ceil((tvaVar.F1.b() - 1) / 4.0f)), cm.M(48.0f) + cm.M(103.0f)) + tvaVar.u0;
            if (y2 > y) {
                y = cm.X1(bn9Var.getAlpha(), y, y2);
            }
        }
        int i6 = y < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = cm.M((frameLayout != null ? 48 : 0) + 100) + tvaVar.A2.d;
        if (uuaVar2.getPaddingTop() != i6 || uuaVar2.getPaddingBottom() != M) {
            fvaVar.a0 = true;
            uuaVar2.setPadding(0, i6, 0, M);
            bn9Var.setPadding(0, i6, 0, M);
            fvaVar.a0 = false;
        }
        if (tvaVar.d && fvaVar.getLayoutParams().height <= 0 && uuaVar.getPaddingTop() != i6) {
            fvaVar.a0 = true;
            uuaVar.setPadding(0, 0, 0, cm.M((frameLayout == null ? 0 : 48) + 60) + tvaVar.A2.d);
            fvaVar.a0 = false;
        }
        boolean z = y >= size;
        fvaVar.c0 = z;
        fvaVar.d0 = z ? 0 : size - y;
        fvaVar.a0 = true;
        tvaVar.x0(false);
        fvaVar.a0 = false;
        fvaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = tvaVar.v0;
        FrameLayout frameLayout2 = tvaVar.s1;
        yua yuaVar = tvaVar.m1;
        int i8 = size2 - (i7 << 1);
        int J = fvaVar.J();
        tvaVar.H2 = J;
        if (!yuaVar.Q && J <= cm.M(20.0f) && !yuaVar.e && !yuaVar.R) {
            fvaVar.a0 = true;
            yuaVar.k();
            fvaVar.a0 = false;
        }
        fvaVar.a0 = true;
        if (tvaVar.H2 <= cm.M(20.0f)) {
            if (!cm.E) {
                size3 -= tvaVar.d ? 0 : yuaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = yuaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!yuaVar.o()) {
                yuaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        fvaVar.a0 = false;
        int childCount = fvaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = fvaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!yuaVar.n(childAt)) {
                    fvaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!cm.E && !cm.R1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (cm.R1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(cm.M(200.0f), fvaVar.getPaddingTop() + (i11 - tvaVar.A2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(fvaVar.getPaddingTop() + (i11 - tvaVar.A2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            fvaVar = this;
        }
        tvaVar.O0();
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
