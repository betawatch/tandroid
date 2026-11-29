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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class pga extends rpa {
    public boolean m0;
    public final RectF n0;
    public boolean o0;
    public int p0;
    public int q0;
    public int r0;
    public int s0;
    public int t0;
    public int u0;
    public final mn v0;
    public final /* synthetic */ dha w0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public pga(dha dhaVar, Context context) {
        super(context, null);
        this.w0 = dhaVar;
        this.m0 = false;
        this.n0 = new RectF();
        this.I = new oga(this, this);
        hm.B(brb.v0(brb.h5, dhaVar.J0));
        this.v0 = new mn(this, 0L, 350L, r53.h);
    }

    @Override // rpa
    public final void J(Canvas canvas, ArrayList arrayList) {
        dha dhaVar = this.w0;
        ega egaVar = dhaVar.B1;
        u99 u99Var = dhaVar.z1;
        ega egaVar2 = dhaVar.A1;
        if (egaVar2.getVisibility() == 0 && egaVar2.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(egaVar2.getX(), egaVar2.getY());
            egaVar2.draw(canvas);
            canvas.restore();
        }
        if (u99Var.getVisibility() == 0 && u99Var.getAlpha() >= 0.0f) {
            canvas.save();
            canvas.translate(u99Var.getX(), u99Var.getY());
            u99Var.draw(canvas);
            canvas.restore();
        }
        if (egaVar.getVisibility() != 0 || egaVar.getAlpha() < 0.0f) {
            return;
        }
        canvas.save();
        canvas.translate(egaVar.getX(), egaVar.getY());
        egaVar.draw(canvas);
        canvas.restore();
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        canvas.save();
        float paddingTop = getPaddingTop();
        dha dhaVar = this.w0;
        canvas.clipRect(0.0f, paddingTop + dhaVar.o2, getMeasuredWidth(), getMeasuredHeight() + dhaVar.o2 + hm.L(50.0f));
        super.dispatchDraw(canvas);
        canvas.restore();
    }

    @Override // android.view.ViewGroup
    public final boolean drawChild(Canvas canvas, View view, long j) {
        jm0 jm0Var = this.w0.P2;
        if (!(view instanceof t34) || jm0Var == null) {
            return super.drawChild(canvas, view, j);
        }
        canvas.save();
        jm0Var.setBounds(0, view.getTop(), getMeasuredWidth(), getMeasuredHeight());
        canvas.clipPath(jm0Var.m());
        jm0Var.draw(canvas);
        boolean drawChild = super.drawChild(canvas, view, j);
        canvas.restore();
        return drawChild;
    }

    @Override // rpa
    public final wqb getResourceProvider() {
        return this.w0.J0;
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        hb hbVar = this.I;
        hbVar.b = this;
        hbVar.c();
    }

    @Override // rpa, android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.I.d();
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        float f;
        canvas.save();
        dha dhaVar = this.w0;
        Drawable drawable = dhaVar.M1;
        FrameLayout frameLayout = dhaVar.w1;
        canvas.translate(0.0f, dhaVar.o2);
        int L = hm.L(6.0f) + (dhaVar.k2 - dhaVar.t0) + this.p0;
        int L2 = ((dhaVar.k2 - dhaVar.t0) - hm.L(13.0f)) + this.p0;
        dhaVar.S1 = L2;
        int L3 = hm.L(60.0f) + getMeasuredHeight();
        int i = dhaVar.t0;
        int i2 = L3 + i;
        if (dhaVar.W) {
            f = 0.0f;
        } else {
            int i3 = dhaVar.B2.b;
            L += i3;
            f = this.v0.d(this.o0 && L2 + i < i3);
            L2 = hm.U1(f, L2 + i3, -i);
        }
        drawable.setBounds(0, L2, getMeasuredWidth(), i2);
        drawable.draw(canvas);
        float f2 = dhaVar.t0 + L2 + dhaVar.o2;
        if (dhaVar.r1 != f2) {
            dhaVar.r1 = f2;
            dhaVar.l1.invalidate();
        }
        if (frameLayout != null) {
            if (L2 > dhaVar.B2.b || frameLayout.getChildCount() <= 0) {
                frameLayout.setTranslationY(Math.max(0, ((L2 + dhaVar.t0) - frameLayout.getTop()) - frameLayout.getMeasuredHeight()));
            } else {
                frameLayout.setTranslationY(0.0f);
                v31 v31Var = v31.x;
                if (v31Var != null) {
                    z21 z21Var = v31Var.e;
                    if (z21Var != null) {
                        z21Var.setTop(true);
                    }
                    v31Var.b();
                }
            }
        }
        if (f < 1.0f) {
            int L4 = hm.L(36.0f);
            float measuredWidth = (getMeasuredWidth() - L4) / 2;
            float f3 = L;
            float measuredWidth2 = (getMeasuredWidth() + L4) / 2;
            float L5 = hm.L(4.0f) + L;
            RectF rectF = this.n0;
            rectF.set(measuredWidth, f3, measuredWidth2, L5);
            brb.s0.setColor(brb.v0(brb.zj, dhaVar.J0));
            brb.s0.setAlpha((int) ((1.0f - f) * r2.getAlpha()));
            canvas.drawRoundRect(rectF, hm.L(2.0f), hm.L(2.0f), brb.s0);
        }
        int systemUiVisibility = getSystemUiVisibility();
        boolean z = hm.B(brb.v0(brb.h5, dhaVar.J0)) > 0.721f && 0.0f > ((float) dhaVar.B2.b) * 0.5f;
        if (z != ((systemUiVisibility & TLObject.FLAG_13) > 0)) {
            setSystemUiVisibility(z ? systemUiVisibility | TLObject.FLAG_13 : systemUiVisibility & (-8193));
        }
        canvas.restore();
        this.q0 = this.p0;
    }

    @Override // android.view.ViewGroup
    public final boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        boolean z = this.o0;
        dha dhaVar = this.w0;
        if (z) {
            if (motionEvent.getAction() == 0 && dhaVar.k2 != 0 && motionEvent.getY() < dhaVar.k2 - hm.L(30.0f)) {
                dhaVar.dismiss();
                return true;
            }
        } else if (motionEvent.getAction() == 0 && motionEvent.getY() < this.p0 - hm.L(30.0f)) {
            dhaVar.dismiss();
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
    @Override // rpa, android.widget.FrameLayout, android.view.ViewGroup, android.view.View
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
        int Q = Q();
        dha dhaVar = this.w0;
        iga igaVar = dhaVar.n1;
        int max = (dhaVar.d || Q > hm.L(20.0f) || hm.E) ? 0 : Math.max(dhaVar.B2.d, igaVar.getEmojiPadding());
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
                int i13 = i12 & op7.w1;
                int i14 = i12 & 7;
                if (i14 == 1) {
                    i5 = (((i3 - i) - measuredWidth) / 2) + layoutParams.leftMargin;
                    i6 = layoutParams.rightMargin;
                } else if (i14 != 5) {
                    i7 = getPaddingLeft() + layoutParams.leftMargin;
                    if (i13 == 16) {
                        if (i13 == 48) {
                            i10 = this.p0 + getPaddingTop() + layoutParams.topMargin;
                        } else if (i13 != 80) {
                            i10 = layoutParams.topMargin;
                        } else {
                            i8 = te4.f(i4, max, i2, measuredHeight3);
                            i9 = layoutParams.bottomMargin;
                        }
                        if (igaVar != null && igaVar.l(childAt)) {
                            if (hm.O1()) {
                                measuredHeight = getMeasuredHeight() + Q;
                                measuredHeight2 = childAt.getMeasuredHeight();
                            } else {
                                measuredHeight = getMeasuredHeight();
                                measuredHeight2 = childAt.getMeasuredHeight();
                            }
                            i10 = measuredHeight - measuredHeight2;
                        }
                        if (childAt == dhaVar.s1) {
                            i10 += dhaVar.B2.d;
                        }
                        childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                    } else {
                        i8 = ((((i4 - max) - (this.p0 + i2)) - measuredHeight3) / 2) + layoutParams.topMargin;
                        i9 = layoutParams.bottomMargin;
                    }
                    i10 = i8 - i9;
                    if (igaVar != null) {
                        if (hm.O1()) {
                        }
                        i10 = measuredHeight - measuredHeight2;
                    }
                    if (childAt == dhaVar.s1) {
                    }
                    childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
                } else {
                    i5 = (((i3 - i) - measuredWidth) - layoutParams.rightMargin) - getPaddingRight();
                    i6 = dhaVar.u0;
                }
                i7 = i5 - i6;
                if (i13 == 16) {
                }
                i10 = i8 - i9;
                if (igaVar != null) {
                }
                if (childAt == dhaVar.s1) {
                }
                childAt.layout(i7, i10, measuredWidth + i7, measuredHeight3 + i10);
            }
        }
        R();
        dhaVar.U0();
        dhaVar.V0();
    }

    @Override // android.widget.FrameLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int i3;
        pga pgaVar = this;
        dha dhaVar = pgaVar.w0;
        ega egaVar = dhaVar.B1;
        FrameLayout frameLayout = dhaVar.X1;
        ega egaVar2 = dhaVar.A1;
        u99 u99Var = dhaVar.z1;
        int size = pgaVar.getLayoutParams().height > 0 ? pgaVar.getLayoutParams().height : View.MeasureSpec.getSize(i2);
        int i4 = 0;
        dhaVar.C1.G = pgaVar.getLayoutParams().height <= 0;
        dhaVar.E1.G = pgaVar.getLayoutParams().height <= 0;
        if (!dhaVar.W) {
            pgaVar.m0 = true;
            int i5 = dhaVar.u0;
            pgaVar.setPadding(i5, dhaVar.B2.b, i5, 0);
            pgaVar.m0 = false;
        }
        int paddingTop = size - pgaVar.getPaddingTop();
        int y = mk9.y(103.0f, Math.max(2, (int) Math.ceil(Math.max(dhaVar.H1.b(), dhaVar.F1.b() - 1) / 4.0f)), hm.L(48.0f) + hm.L(103.0f)) + dhaVar.t0;
        if (u99Var.getVisibility() != 8) {
            int y2 = mk9.y(103.0f, Math.max(2, (int) Math.ceil((dhaVar.G1.b() - 1) / 4.0f)), hm.L(48.0f) + hm.L(103.0f)) + dhaVar.t0;
            if (y2 > y) {
                y = hm.U1(u99Var.getAlpha(), y, y2);
            }
        }
        int i6 = y < paddingTop ? 0 : paddingTop - ((paddingTop / 5) * 3);
        int L = hm.L((frameLayout != null ? 48 : 0) + 100) + dhaVar.B2.d;
        if (egaVar2.getPaddingTop() != i6 || egaVar2.getPaddingBottom() != L) {
            pgaVar.m0 = true;
            egaVar2.setPadding(0, i6, 0, L);
            u99Var.setPadding(0, i6, 0, L);
            pgaVar.m0 = false;
        }
        if (dhaVar.d && pgaVar.getLayoutParams().height <= 0 && egaVar.getPaddingTop() != i6) {
            pgaVar.m0 = true;
            egaVar.setPadding(0, 0, 0, hm.L((frameLayout == null ? 0 : 48) + 60) + dhaVar.B2.d);
            pgaVar.m0 = false;
        }
        boolean z = y >= size;
        pgaVar.o0 = z;
        pgaVar.p0 = z ? 0 : size - y;
        pgaVar.m0 = true;
        dhaVar.E0(false);
        pgaVar.m0 = false;
        pgaVar.setMeasuredDimension(View.MeasureSpec.getSize(i), size);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size, TLObject.FLAG_30);
        int size2 = View.MeasureSpec.getSize(i);
        int size3 = View.MeasureSpec.getSize(makeMeasureSpec);
        int i7 = dhaVar.u0;
        FrameLayout frameLayout2 = dhaVar.t1;
        iga igaVar = dhaVar.n1;
        int i8 = size2 - (i7 << 1);
        int Q = pgaVar.Q();
        dhaVar.I2 = Q;
        if (!igaVar.O && Q <= hm.L(20.0f) && !igaVar.e && !igaVar.P) {
            pgaVar.m0 = true;
            igaVar.j();
            pgaVar.m0 = false;
        }
        pgaVar.m0 = true;
        if (dhaVar.I2 <= hm.L(20.0f)) {
            if (!hm.E) {
                size3 -= dhaVar.d ? 0 : igaVar.getEmojiPadding();
                makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(size3, TLObject.FLAG_30);
            }
            int i9 = igaVar.e ? 8 : 0;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(i9);
            }
            i3 = 8;
        } else {
            if (!igaVar.m()) {
                igaVar.j();
            }
            i3 = 8;
            if (frameLayout2 != null) {
                frameLayout2.setVisibility(8);
            }
        }
        int i10 = makeMeasureSpec;
        int i11 = size3;
        pgaVar.m0 = false;
        int childCount = pgaVar.getChildCount();
        while (i4 < childCount) {
            View childAt = pgaVar.getChildAt(i4);
            if (childAt != null && childAt.getVisibility() != i3) {
                if (!igaVar.l(childAt)) {
                    pgaVar.measureChildWithMargins(childAt, i, 0, i10, 0);
                } else if (!hm.E && !hm.O1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(childAt.getLayoutParams().height, TLObject.FLAG_30));
                } else if (hm.O1()) {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(Math.min(hm.L(200.0f), pgaVar.getPaddingTop() + (i11 - dhaVar.B2.b)), TLObject.FLAG_30));
                } else {
                    childAt.measure(View.MeasureSpec.makeMeasureSpec(i8, TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(pgaVar.getPaddingTop() + (i11 - dhaVar.B2.b), TLObject.FLAG_30));
                }
            }
            i4++;
            pgaVar = this;
        }
        dhaVar.U0();
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        return !this.w0.J && super.onTouchEvent(motionEvent);
    }

    @Override // android.view.View, android.view.ViewParent
    public final void requestLayout() {
        if (this.m0) {
            return;
        }
        super.requestLayout();
    }
}
