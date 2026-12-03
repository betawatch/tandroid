// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final class kja extends osa {
    public final /* synthetic */ yja A0;
    public boolean q0;
    public final RectF r0;
    public boolean s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public int y0;
    public final tm z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kja(yja yjaVar, Context context) {
        super(context, null);
        this.A0 = yjaVar;
        this.q0 = false;
        this.r0 = new RectF();
        this.I = new jja(this, this);
        ol.B(wtb.v0(wtb.h5, yjaVar.H0));
        this.z0 = new tm(this, 0L, 350L, j63.h);
    }

    @Override // osa
    public final void K(Canvas canvas, ArrayList arrayList) {
        yja yjaVar = this.A0;
        yia yiaVar = yjaVar.x1;
        lc9 lc9Var = yjaVar.v1;
        yia yiaVar2 = yjaVar.w1;
        if (yiaVar2.getVisibility() == 0 && yiaVar2.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(yiaVar2.getX(), yiaVar2.getY());
            yiaVar2.draw(canvas);
            canvas.restore();
        }
        if (lc9Var.getVisibility() == 0 && lc9Var.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(lc9Var.getX(), lc9Var.getY());
            lc9Var.draw(canvas);
            canvas.restore();
        }
        if (yiaVar.getVisibility() != 0 || yiaVar.getAlpha() < 0.0f) {
            return;
        }
        canvas.save();
        canvas.translate(yiaVar.getX(), yiaVar.getY());
        yiaVar.draw(canvas);
        canvas.restore();
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        yja yjaVar = this.A0;
        canvas.clipRect(0.0f, paddingTop + yjaVar.k2, getMeasuredWidth(), getMeasuredHeight() + yjaVar.k2 + ol.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        gm0 gm0Var = this.A0.L2;
        if (!(view instanceof r44) || gm0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        gm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(gm0Var.m());
        gm0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // osa
    public final rtb getResourceProvider() {
        return this.A0.H0;
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hb hbVar = this.I;
        hbVar.b = this;
        hbVar.c();
    }

    @Override // osa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        yja yjaVar = this.A0;
        Drawable drawable = yjaVar.I1;
        FrameLayout frameLayout = yjaVar.s1;
        canvas.translate(0.0f, yjaVar.k2);
        int M = ol.M(6.0f) + (yjaVar.g2 - yjaVar.r0) + this.t0;
        int M2 = ((yjaVar.g2 - yjaVar.r0) - ol.M(13.0f)) + this.t0;
        yjaVar.O1 = M2;
        int M3 = ol.M(60.0f) + getMeasuredHeight();
        int i = yjaVar.r0;
        int i2 = M3 + i;
        if (yjaVar.V) {
            f = 0.0f;
        } else {
            int i3 = yjaVar.x2.b;
            M += i3;
            f = this.z0.d(this.s0 && M2 + i < i3);
            M2 = ol.V1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = yjaVar.r0 + M2 + yjaVar.k2;
        if (yjaVar.n1 != f2) {
            yjaVar.n1 = f2;
            yjaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > yjaVar.x2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + yjaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                t31 t31Var = t31.x;
                if (t31Var != null) {
                    x21 x21Var = t31Var.e;
                    if (x21Var != null) {
                        x21Var.setTop(true);
                    }
                    t31Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = ol.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = ol.M(4.0f) + M;
            RectF rectF = this.r0;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            wtb.s0.setColor(wtb.v0(wtb.zj, yjaVar.H0));
            wtb.s0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, ol.M(2.0f), ol.M(2.0f), wtb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = ol.B(wtb.v0(wtb.h5, yjaVar.H0)) > 0.721f && 0.0f > ((float) yjaVar.x2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.u0 = this.t0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.s0;
        yja yjaVar = this.A0;
        if (z) {
            if (motionEvent.getAction() == 0 && yjaVar.g2 != 0 && motionEvent.getY() < yjaVar.g2 - ol.M(30.0f)) {
                yjaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.t0 - ol.M(30.0f)) {
            yjaVar.dismiss();
            return true;
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a7  */
    @Override // osa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        int R = R();
        yja yjaVar = this.A0;
        dja djaVar = yjaVar.j1;
        int max = (yjaVar.d || R > ol.M(20.0f) || ol.E) ? 0 : Math.max(yjaVar.x2.d, djaVar.getEmojiPadding());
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
                int i13 = i12 & ds7.w1;
                int i14 = i12 & 7;
                if (i14 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i14 != 5) {
                    i7 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i13 == 16) {
                        if (i13 == 48) {
                            i10 = this.t0 + getPaddingTop() + layoutParams.topMargin;
                        } else if (i13 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = ig4.f(i4, max, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        if (djaVar != null && djaVar.n(childAt)) {
                            if (ol.P1()) {
                                measuredHeight = getMeasuredHeight() + R;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == yjaVar.o1) {
                            i10 += yjaVar.x2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.t0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (djaVar != null) {
                        if (ol.P1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == yjaVar.o1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = yjaVar.s0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (djaVar != null) {
                }
                if (childAt == yjaVar.o1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        S();
        yjaVar.O0();
        yjaVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        kja kjaVar = this;
        yja yjaVar = kjaVar.A0;
        yia yiaVar = yjaVar.x1;
        FrameLayout frameLayout = yjaVar.T1;
        yia yiaVar2 = yjaVar.w1;
        lc9 lc9Var = yjaVar.v1;
        int size = kjaVar.getLayoutParams().height > 0 ? kjaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        yjaVar.y1.G = kjaVar.getLayoutParams().height <= 0;
        yjaVar.A1.G = kjaVar.getLayoutParams().height <= 0;
        if (!yjaVar.V) {
            kjaVar.q0 = true;
            int i5 = yjaVar.s0;
            kjaVar.setPadding(i5, yjaVar.x2.b, i5, 0);
            kjaVar.q0 = false;
        }
        int paddingTop = size - kjaVar.getPaddingTop();
        int y = cn9.y(103.0f, Math.max(2, (int) Math.ceil(Math.max(yjaVar.D1.b(), yjaVar.B1.b() - 1) / 4.0f)), ol.M(48.0f) + ol.M(103.0f)) + yjaVar.r0;
        if (lc9Var.getVisibility() != 8) {
            int y2 = cn9.y(103.0f, Math.max(2, (int) Math.ceil((yjaVar.C1.b() - 1) / 4.0f)), ol.M(48.0f) + ol.M(103.0f)) + yjaVar.r0;
            if (y2 > y) {
                y = ol.V1(lc9Var.getAlpha(), y, y2);
            }
        }
        int i6 = y < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = ol.M((frameLayout != null ? 48 : 0) + 100) + yjaVar.x2.d;
        if (yiaVar2.getPaddingTop() != i6 || yiaVar2.getPaddingBottom() != M) {
            kjaVar.q0 = true;
            yiaVar2.setPadding(0, i6, 0, M);
            lc9Var.setPadding(0, i6, 0, M);
            kjaVar.q0 = false;
        }
        if (yjaVar.d && kjaVar.getLayoutParams().height <= 0 && yiaVar.getPaddingTop() != i6) {
            kjaVar.q0 = true;
            yiaVar.setPadding(0, 0, 0, ol.M((frameLayout == null ? 0 : 48) + 60) + yjaVar.x2.d);
            kjaVar.q0 = false;
        }
        boolean z = y >= size;
        kjaVar.s0 = z;
        kjaVar.t0 = z ? 0 : size - y;
        kjaVar.q0 = true;
        yjaVar.y0(false);
        kjaVar.q0 = false;
        kjaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = yjaVar.s0;
        FrameLayout frameLayout2 = yjaVar.p1;
        dja djaVar = yjaVar.j1;
        int i8 = size2 - (i7 << 1);
        int R = kjaVar.R();
        yjaVar.E2 = R;
        if (!djaVar.N && R <= ol.M(20.0f) && !djaVar.e && !djaVar.O) {
            kjaVar.q0 = true;
            djaVar.k();
            kjaVar.q0 = false;
        }
        kjaVar.q0 = true;
        if (yjaVar.E2 <= ol.M(20.0f)) {
            if (!ol.E) {
                size3 -= yjaVar.d ? 0 : djaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = djaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!djaVar.o()) {
                djaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        kjaVar.q0 = false;
        int childCount = kjaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = kjaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!djaVar.n(childAt)) {
                    kjaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!ol.E && !ol.P1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (ol.P1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(ol.M(200.0f), kjaVar.getPaddingTop() + (i11 - yjaVar.x2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(kjaVar.getPaddingTop() + (i11 - yjaVar.x2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            kjaVar = this;
        }
        yjaVar.O0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.A0.I && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.q0) {
            return;
        }
        super.requestLayout();
    }
}
