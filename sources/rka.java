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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class rka extends bua {
    public final /* synthetic */ fla A0;
    public boolean q0;
    public final RectF r0;
    public boolean s0;
    public int t0;
    public int u0;
    public int v0;
    public int w0;
    public int x0;
    public int y0;
    public final um z0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rka(fla flaVar, Context context) {
        super(context, null);
        this.A0 = flaVar;
        this.q0 = false;
        this.r0 = new RectF();
        this.I = new qka(this, this);
        pl.B(lvb.v0(lvb.h5, flaVar.H0));
        this.z0 = new um(this, 0L, 350L, j63.h);
    }

    @Override // bua
    public final void K(Canvas canvas, ArrayList arrayList) {
        fla flaVar = this.A0;
        gka gkaVar = flaVar.x1;
        td9 td9Var = flaVar.v1;
        gka gkaVar2 = flaVar.w1;
        if (gkaVar2.getVisibility() == 0 && gkaVar2.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(gkaVar2.getX(), gkaVar2.getY());
            gkaVar2.draw(canvas);
            canvas.restore();
        }
        if (td9Var.getVisibility() == 0 && td9Var.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(td9Var.getX(), td9Var.getY());
            td9Var.draw(canvas);
            canvas.restore();
        }
        if (gkaVar.getVisibility() != 0 || gkaVar.getAlpha() < 0.0f) {
            return;
        }
        canvas.save();
        canvas.translate(gkaVar.getX(), gkaVar.getY());
        gkaVar.draw(canvas);
        canvas.restore();
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        fla flaVar = this.A0;
        canvas.clipRect(0.0f, paddingTop + flaVar.k2, getMeasuredWidth(), getMeasuredHeight() + flaVar.k2 + pl.M(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        hm0 hm0Var = this.A0.L2;
        if (!(view instanceof s44) || hm0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        hm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(hm0Var.m());
        hm0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // bua
    public final hvb getResourceProvider() {
        return this.A0.H0;
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hb hbVar = this.I;
        hbVar.b = this;
        hbVar.c();
    }

    @Override // bua, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        fla flaVar = this.A0;
        Drawable drawable = flaVar.I1;
        FrameLayout frameLayout = flaVar.s1;
        canvas.translate(0.0f, flaVar.k2);
        int M = pl.M(6.0f) + (flaVar.g2 - flaVar.r0) + this.t0;
        int M2 = ((flaVar.g2 - flaVar.r0) - pl.M(13.0f)) + this.t0;
        flaVar.O1 = M2;
        int M3 = pl.M(60.0f) + getMeasuredHeight();
        int i = flaVar.r0;
        int i2 = M3 + i;
        if (flaVar.V) {
            f = 0.0f;
        } else {
            int i3 = flaVar.x2.b;
            M += i3;
            f = this.z0.d(this.s0 && M2 + i < i3);
            M2 = pl.W1(f, M2 + i3, -i);
        }
        drawable.setBounds(0, M2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = flaVar.r0 + M2 + flaVar.k2;
        if (flaVar.n1 != f2) {
            flaVar.n1 = f2;
            flaVar.h1.invalidate();
        }
        if (frameLayout != null) {
            if (M2 > flaVar.x2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((M2 + flaVar.r0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                u31 u31Var = u31.x;
                if (u31Var != null) {
                    y21 y21Var = u31Var.e;
                    if (y21Var != null) {
                        y21Var.setTop(true);
                    }
                    u31Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int M4 = pl.M(36.0f);
            float measuredWidth = (getMeasuredWidth() - M4) / 2;
            float f3 = M;
            float measuredWidth2 = (getMeasuredWidth() + M4) / 2;
            float M5 = pl.M(4.0f) + M;
            RectF rectF = this.r0;
            rectF.set(measuredWidth, f3, measuredWidth2, M5);
            lvb.s0.setColor(lvb.v0(lvb.zj, flaVar.H0));
            lvb.s0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, pl.M(2.0f), pl.M(2.0f), lvb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = pl.B(lvb.v0(lvb.h5, flaVar.H0)) > 0.721f && 0.0f > ((float) flaVar.x2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.u0 = this.t0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.s0;
        fla flaVar = this.A0;
        if (z) {
            if (motionEvent.getAction() == 0 && flaVar.g2 != 0 && motionEvent.getY() < flaVar.g2 - pl.M(30.0f)) {
                flaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.t0 - pl.M(30.0f)) {
            flaVar.dismiss();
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
    @Override // bua, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        fla flaVar = this.A0;
        kka kkaVar = flaVar.j1;
        int max = (flaVar.d || R > pl.M(20.0f) || pl.E) ? 0 : Math.max(flaVar.x2.d, kkaVar.getEmojiPadding());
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
                int i13 = i12 & rt7.w1;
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
                            i8 = tg4.f(i4, max, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        if (kkaVar != null && kkaVar.n(childAt)) {
                            if (pl.Q1()) {
                                measuredHeight = getMeasuredHeight() + R;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == flaVar.o1) {
                            i10 += flaVar.x2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.t0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (kkaVar != null) {
                        if (pl.Q1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == flaVar.o1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = flaVar.s0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (kkaVar != null) {
                }
                if (childAt == flaVar.o1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        S();
        flaVar.O0();
        flaVar.P0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        rka rkaVar = this;
        fla flaVar = rkaVar.A0;
        gka gkaVar = flaVar.x1;
        FrameLayout frameLayout = flaVar.T1;
        gka gkaVar2 = flaVar.w1;
        td9 td9Var = flaVar.v1;
        int size = rkaVar.getLayoutParams().height > 0 ? rkaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        flaVar.y1.G = rkaVar.getLayoutParams().height <= 0;
        flaVar.A1.G = rkaVar.getLayoutParams().height <= 0;
        if (!flaVar.V) {
            rkaVar.q0 = true;
            int i5 = flaVar.s0;
            rkaVar.setPadding(i5, flaVar.x2.b, i5, 0);
            rkaVar.q0 = false;
        }
        int paddingTop = size - rkaVar.getPaddingTop();
        int y = io9.y(103.0f, Math.max(2, (int) Math.ceil(Math.max(flaVar.D1.b(), flaVar.B1.b() - 1) / 4.0f)), pl.M(48.0f) + pl.M(103.0f)) + flaVar.r0;
        if (td9Var.getVisibility() != 8) {
            int y2 = io9.y(103.0f, Math.max(2, (int) Math.ceil((flaVar.C1.b() - 1) / 4.0f)), pl.M(48.0f) + pl.M(103.0f)) + flaVar.r0;
            if (y2 > y) {
                y = pl.W1(td9Var.getAlpha(), y, y2);
            }
        }
        int i6 = y < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int M = pl.M((frameLayout != null ? 48 : 0) + 100) + flaVar.x2.d;
        if (gkaVar2.getPaddingTop() != i6 || gkaVar2.getPaddingBottom() != M) {
            rkaVar.q0 = true;
            gkaVar2.setPadding(0, i6, 0, M);
            td9Var.setPadding(0, i6, 0, M);
            rkaVar.q0 = false;
        }
        if (flaVar.d && rkaVar.getLayoutParams().height <= 0 && gkaVar.getPaddingTop() != i6) {
            rkaVar.q0 = true;
            gkaVar.setPadding(0, 0, 0, pl.M((frameLayout == null ? 0 : 48) + 60) + flaVar.x2.d);
            rkaVar.q0 = false;
        }
        boolean z = y >= size;
        rkaVar.s0 = z;
        rkaVar.t0 = z ? 0 : size - y;
        rkaVar.q0 = true;
        flaVar.y0(false);
        rkaVar.q0 = false;
        rkaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = flaVar.s0;
        FrameLayout frameLayout2 = flaVar.p1;
        kka kkaVar = flaVar.j1;
        int i8 = size2 - (i7 << 1);
        int R = rkaVar.R();
        flaVar.E2 = R;
        if (!kkaVar.N && R <= pl.M(20.0f) && !kkaVar.e && !kkaVar.O) {
            rkaVar.q0 = true;
            kkaVar.k();
            rkaVar.q0 = false;
        }
        rkaVar.q0 = true;
        if (flaVar.E2 <= pl.M(20.0f)) {
            if (!pl.E) {
                size3 -= flaVar.d ? 0 : kkaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = kkaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!kkaVar.o()) {
                kkaVar.k();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        rkaVar.q0 = false;
        int childCount = rkaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = rkaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!kkaVar.n(childAt)) {
                    rkaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!pl.E && !pl.Q1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (pl.Q1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(pl.M(200.0f), rkaVar.getPaddingTop() + (i11 - flaVar.x2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(rkaVar.getPaddingTop() + (i11 - flaVar.x2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            rkaVar = this;
        }
        flaVar.O0();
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
