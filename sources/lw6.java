// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.text.TextPaint;
import android.view.MotionEvent;
import android.view.View;
import java.util.HashSet;
import org.telegram.tgnet.TLObject;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class lw6 extends jo implements t66 {
    public static final float[] W = {12.0f, 12.0f, 10.0f};
    public static final int[] a0 = {16, 8, 4};
    public int[] H;
    public int[] I;
    public int[] J;
    public int K;
    public final k46 L;
    public boolean M;
    public final Paint N;
    public final a8b O;
    public final a8b P;
    public float Q;
    public float R;
    public View S;
    public final HashSet T;
    public final bp0 U;
    public final kn2 V;
    public final bqd s;
    public int w;
    public float[] x;
    public float[] y;

    public lw6(Context context, bqd bqdVar) {
        super(context);
        this.L = new k46(this, (byte) 23);
        this.N = new Paint(1);
        new b8b(1.0f);
        new b8b(1.0f);
        a8b a8bVar = new a8b(this, new n41((byte) 1));
        this.O = a8bVar;
        a8b a8bVar2 = new a8b(this, new n41((byte) 2));
        this.P = a8bVar2;
        a8bVar.m = wr1.k(1.0f, 1500.0f, 0.75f);
        b8b b8bVar = new b8b(1.0f);
        b8bVar.b(250.0f);
        b8bVar.a(0.25f);
        b8b b8bVar2 = new b8b(1.0f);
        b8bVar2.b(250.0f);
        b8bVar2.a(0.25f);
        b8b b8bVar3 = new b8b(1.0f);
        b8bVar3.b(1500.0f);
        b8bVar3.a(0.75f);
        a8bVar2.m = b8bVar3;
        this.T = new HashSet();
        this.U = new bp0(0, new as6(this, (byte) 3), c93.h, 380L, false);
        this.V = new kn2(new al3((Object) this, (byte) 18));
        this.s = bqdVar;
    }

    public static void n(View view, float f, float f2) {
        float f3;
        float f4;
        float width = view.getWidth();
        float height = view.getHeight();
        if (width <= 0.0f || height <= 0.0f) {
            return;
        }
        float f5 = width * 0.5f;
        float f6 = height * 0.5f;
        float f7 = f - f5;
        float f8 = f2 - f6;
        float f9 = f7 / f5;
        float f10 = f8 / f6;
        float sqrt = (float) Math.sqrt((f10 * f10) + (f9 * f9));
        if (sqrt > 1.0E-4f) {
            float f11 = ((1.5f * sqrt) / (0.5f + sqrt)) / sqrt;
            f3 = (f7 * f11) + f5;
            f4 = (f8 * f11) + f6;
        } else {
            f3 = f5;
            f4 = f6;
        }
        float V1 = an.V1(f5, f3, 1.0f);
        float V12 = an.V1(f6, f4, 3.0f);
        view.setPivotX(V1);
        view.setPivotY(V12);
    }

    public static float p(View view) {
        return (view.getWidth() * 0.5f) + view.getX();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setSkipDrawSelector(boolean z) {
        this.M = z;
        if (z) {
            this.N.setColor(fqd.q1(0.09f, fqd.u0(fqd.Jl, this.s)));
        }
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt.getVisibility() == 0 && (childAt instanceof hb5)) {
                ((hb5) childAt).setSkipDrawSelector(z);
            }
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        Canvas canvas2;
        int width;
        if (this.M) {
            float f = this.Q + this.R;
            float f2 = 0.0f;
            if (getChildCount() != 0) {
                View view = null;
                View view2 = null;
                for (int i = 0; i < getChildCount(); i++) {
                    View childAt = getChildAt(i);
                    if (childAt != null && childAt.getVisibility() == 0) {
                        float width2 = (childAt.getWidth() * 0.5f) + childAt.getX();
                        if (width2 <= f && (view == null || width2 > p(view))) {
                            view = childAt;
                        }
                        if (width2 >= f && (view2 == null || width2 < p(view2))) {
                            view2 = childAt;
                        }
                    }
                }
                if (view == null) {
                    if (view2 != null) {
                        width = view2.getWidth();
                    }
                } else if (view2 == null) {
                    width = view.getWidth();
                } else {
                    float p = p(view);
                    float p2 = p(view2);
                    width = (view == view2 || p == p2) ? view.getWidth() : an.Y1((f - p) / (p2 - p), view.getWidth(), view2.getWidth());
                }
                f2 = width;
            }
            float height = (getHeight() - getPaddingTop()) - getPaddingBottom();
            float f3 = f2 / 2.0f;
            float f4 = height / 2.0f;
            canvas2 = canvas;
            canvas2.drawRoundRect(f - f3, (getHeight() - height) / 2.0f, f + f3, (getHeight() + height) / 2.0f, f4, f4, this.N);
        } else {
            canvas2 = canvas;
        }
        super.dispatchDraw(canvas2);
    }

    @Override // android.view.ViewGroup, android.view.View
    public final boolean dispatchTouchEvent(MotionEvent motionEvent) {
        this.V.a(this, motionEvent);
        return super.dispatchTouchEvent(motionEvent);
    }

    @Override // t66
    public final void e(r66 r66Var) {
        if (getBackground() instanceof eo0) {
            r66Var.a(((eo0) getBackground()).m());
        }
    }

    @Override // jo
    public final void f() {
        o();
    }

    @Override // jo
    public final void g(View view, float f) {
        float V1 = an.V1(0.7f, 1.0f, f);
        view.setAlpha(f);
        view.setScaleX(V1);
        view.setScaleY(V1);
    }

    public final void l() {
        int i = (Math.abs(getScaleX() - 1.0f) >= 1.0E-4f || Math.abs(getScaleY() - 1.0f) >= 1.0E-4f) ? 2 : 0;
        if (getLayerType() != i) {
            setLayerType(i, null);
            invalidate();
        }
    }

    public final void m(boolean z, boolean z2, float f) {
        View view;
        float f2 = Float.MAX_VALUE;
        int i = 0;
        if (getChildCount() != 0) {
            float f3 = -3.4028235E38f;
            float f4 = Float.MAX_VALUE;
            boolean z3 = false;
            for (int i2 = 0; i2 < getChildCount(); i2++) {
                View childAt = getChildAt(i2);
                if (childAt != null && childAt.getVisibility() == 0) {
                    float width = (childAt.getWidth() * 0.5f) + childAt.getX();
                    if (width < f4) {
                        f4 = width;
                    }
                    if (width > f3) {
                        f3 = width;
                    }
                    z3 = true;
                }
            }
            if (z3) {
                if (f < f4) {
                    f = f4;
                } else if (f > f3) {
                    f = f3;
                }
            }
        }
        View view2 = null;
        if (getChildCount() == 0) {
            view = null;
        } else {
            view = null;
            for (int i3 = 0; i3 < getChildCount(); i3++) {
                View childAt2 = getChildAt(i3);
                if (childAt2 != null && childAt2.getVisibility() == 0) {
                    float abs = Math.abs(((childAt2.getWidth() * 0.5f) + childAt2.getX()) - f);
                    if (abs < f2) {
                        view = childAt2;
                        f2 = abs;
                    }
                }
            }
        }
        a8b a8bVar = this.P;
        if (z) {
            int childCount = getChildCount();
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt3 = getChildAt(i);
                if (childAt3.getVisibility() == 0 && (childAt3 instanceof hb5) && ((hb5) childAt3).h.f) {
                    view2 = childAt3;
                    break;
                }
                i++;
            }
            if (view2 != null) {
                float width2 = (view2.getWidth() / 2.0f) + view2.getX();
                this.Q = width2;
                this.R = width2 - f;
                this.O.c(0.0f);
                if (view2 != view && view != null) {
                    view.performClick();
                }
            }
            a8bVar.d();
        }
        if (!z2) {
            this.Q = f;
            invalidate();
        }
        if (view != null) {
            this.S = view;
            r(view, true);
            if (z2) {
                float width3 = view.getWidth();
                float x = (width3 / 2.0f) + view.getX();
                if (0.0f == width3 && 0.0f == x) {
                    return;
                }
                a8bVar.c(x);
            }
        }
    }

    public final void o() {
        int entriesCount = getEntriesCount();
        for (int i = 0; i < entriesCount; i++) {
            wj6 g = this.c.g(i);
            ((hb5) ((io) g.a).a).setVisualWidth(g.b().width());
        }
    }

    @Override // jo, android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        o();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // jo, android.widget.LinearLayout, android.view.View
    public final void onMeasure(int i, int i2) {
        int[] iArr;
        float[] fArr;
        int i3;
        float f;
        int i4;
        float f2;
        int size = View.MeasureSpec.getSize(i);
        int size2 = View.MeasureSpec.getSize(i2);
        int paddingTop = (size2 - getPaddingTop()) - getPaddingBottom();
        int i5 = this.w;
        if (i5 > 0 && size > i5) {
            size = i5;
        }
        int paddingLeft = (size - getPaddingLeft()) - getPaddingRight();
        int min = Math.min(an.M(320.0f), paddingLeft);
        int i6 = 0;
        float f3 = -1.0f;
        while (true) {
            iArr = a0;
            fArr = W;
            if (i6 >= 3) {
                i3 = 0;
                f = 0.0f;
                i4 = 1;
                i6 = 2;
                break;
            }
            if (fArr[i6] != f3) {
                int childCount = getChildCount();
                float[] fArr2 = this.x;
                if (fArr2 == null || fArr2.length < childCount) {
                    this.x = new float[childCount];
                    this.y = new float[childCount];
                    this.H = new int[childCount];
                    this.J = new int[childCount];
                    this.I = new int[childCount];
                }
                int i7 = 0;
                for (int i8 = 0; i8 < childCount; i8++) {
                    View childAt = getChildAt(i8);
                    if (d(childAt)) {
                        if (childAt instanceof kw6) {
                            hb5 hb5Var = (hb5) ((kw6) childAt);
                            TextPaint textPaint = hb5Var.d0;
                            if (textPaint == null) {
                                textPaint = new TextPaint(hb5Var.J);
                                hb5Var.d0 = textPaint;
                            }
                            textPaint.setTextSize(an.M(r9));
                            f2 = g09.e(hb5Var.a, hb5Var.d0);
                        } else {
                            f2 = 0.0f;
                        }
                        this.x[i8] = f2;
                        i7++;
                    } else {
                        this.x[i8] = -1.0f;
                    }
                }
                i3 = 0;
                f = 0.0f;
                i4 = 1;
                this.K = i7;
                f3 = fArr[i6];
            } else {
                i3 = 0;
                f = 0.0f;
                i4 = 1;
            }
            int M = an.M(iArr[i6]);
            int childCount2 = getChildCount();
            float f4 = f;
            for (int i9 = i3; i9 < childCount2; i9++) {
                if (d(getChildAt(i9))) {
                    f4 += this.x[i9] + (M << 1);
                }
            }
            if (f4 <= paddingLeft || i6 == 2) {
                break;
            } else {
                i6++;
            }
        }
        float f5 = fArr[i6];
        int childCount3 = getChildCount();
        for (int i10 = i3; i10 < childCount3; i10++) {
            View childAt2 = getChildAt(i10);
            if (childAt2 instanceof kw6) {
                ((hb5) ((kw6) childAt2)).setTextSizeDp(f5);
            }
        }
        int M2 = an.M(iArr[i6]);
        int i11 = i4;
        int i12 = M2 << i11;
        int max = (paddingLeft / Math.max(i11, this.K)) - i12;
        int childCount4 = getChildCount();
        int i13 = i3;
        int i14 = i13;
        float f6 = f;
        while (i13 < childCount4) {
            if (d(getChildAt(i13))) {
                float[] fArr3 = this.y;
                float f7 = this.x[i13] + i12;
                fArr3[i13] = f7;
                int[] iArr2 = this.H;
                int i15 = f7 > ((float) (max + i12)) ? i3 : i11;
                iArr2[i13] = i15;
                f6 += f7;
                i14 += i15;
            } else {
                float[] fArr4 = this.x;
                this.y[i13] = f;
                fArr4[i13] = f;
                this.H[i13] = i3;
            }
            i13++;
        }
        if (i14 == 0) {
            int childCount5 = getChildCount();
            for (int i16 = i3; i16 < childCount5; i16++) {
                this.H[i16] = d(getChildAt(i16)) ? 1 : 0;
            }
            i14 = this.K;
        }
        float f8 = paddingLeft;
        if (f6 > f8) {
            float f9 = f8 / f6;
            int childCount6 = getChildCount();
            for (int i17 = i3; i17 < childCount6; i17++) {
                float[] fArr5 = this.y;
                fArr5[i17] = fArr5[i17] * f9;
            }
        } else {
            float f10 = min;
            if (f6 < f10) {
                float f11 = (f10 - f6) / i14;
                int childCount7 = getChildCount();
                for (int i18 = i3; i18 < childCount7; i18++) {
                    float[] fArr6 = this.y;
                    fArr6[i18] = (this.H[i18] * f11) + fArr6[i18];
                }
            }
        }
        int childCount8 = getChildCount();
        int i19 = i3;
        int i20 = i19;
        while (i19 < childCount8) {
            if (d(getChildAt(i19))) {
                this.I[i19] = Math.round(this.y[i19]);
                this.J[i19] = i20;
                i20 += this.I[i19];
            }
            i19++;
        }
        setMeasuredDimension(getPaddingRight() + getPaddingLeft() + i20, size2);
        int childCount9 = getChildCount();
        for (int i21 = i3; i21 < childCount9; i21++) {
            getChildAt(i21).measure(View.MeasureSpec.makeMeasureSpec(this.I[i21], TLObject.FLAG_30), View.MeasureSpec.makeMeasureSpec(paddingTop, TLObject.FLAG_30));
        }
        a();
    }

    public final /* synthetic */ void q() {
        setSkipDrawSelector(false);
    }

    public final void r(View view, boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (childAt instanceof hb5) {
                ((hb5) childAt).f(childAt == view, z);
            }
        }
    }

    public void setMaxWidth(int i) {
        if (this.w != i) {
            this.w = i;
            requestLayout();
        }
    }

    @Override // android.view.View
    public void setScaleX(float f) {
        super.setScaleX(f);
        l();
    }

    @Override // android.view.View
    public void setScaleY(float f) {
        super.setScaleY(f);
        l();
    }
}
