// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Shader;
import android.os.SystemClock;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public class e39 extends ViewGroup {
    public final Paint H;
    public e39 I;
    public int J;
    public int K;
    public final Matrix L;
    public long M;
    public int N;
    public float O;
    public boolean P;
    public boolean Q;
    public final wk2 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final byte f;
    public final byte h;
    public t29 n;
    public final TextView r;
    public final int s;
    public final int w;
    public int x;
    public LinearGradient y;

    public e39(Context context) {
        super(context);
        this.f = (byte) 12;
        this.h = (byte) 8;
        this.s = ord.X5;
        this.w = ord.U6;
        this.H = new Paint();
        this.L = new Matrix();
        wk2 wk2Var = new wk2(24, null, context);
        this.a = wk2Var;
        wk2Var.setDrawBackgroundAsArc(10);
        int i = ord.a7;
        wk2Var.b(i, i, ord.e7);
        addView(wk2Var);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        qsd.X(textView, ord.A6, null);
        textView.setTypeface(an.o());
        textView.setSingleLine();
        addView(textView, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 48, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(-1);
        textView2.setPadding(an.M(3.0f), 0, an.M(3.0f), 0);
        textView2.setTypeface(an.o());
        addView(textView2, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 80, 0.0f, 0.0f, 0.0f, 8.0f));
        TextView textView3 = new TextView(context);
        this.d = textView3;
        textView3.setTextSize(1, 14.0f);
        int i2 = ord.s6;
        qsd.X(textView3, i2, null);
        textView3.getPaint().setStrikeThruText(true);
        textView3.setSingleLine();
        addView(textView3, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 80, 0.0f, 0.0f, 0.0f, 8.0f));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setTextSize(1, 14.0f);
        qsd.X(textView4, i2, null);
        textView4.setSingleLine();
        addView(textView4, tzg.d(-2, -2.0f, (qo6.a0 ? 5 : 3) | 80, 0.0f, 0.0f, 0.0f, 8.0f));
        TextView textView5 = new TextView(context);
        this.c = textView5;
        textView5.setTextSize(1, 15.0f);
        qsd.X(textView5, i2, null);
        textView5.setSingleLine();
        addView(textView5, tzg.e(-2, -2, 8388613));
        setPadding(an.M(4.0f), an.M(8.0f), an.M(4.0f), an.M(8.0f));
        setClipToPadding(false);
        setWillNotDraw(false);
    }

    /* JADX WARN: Code restructure failed: missing block: B:16:0x0067, code lost:
    
        if (r14.g == null) goto L22;
     */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0081  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x010f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(t29 t29Var, boolean z) {
        boolean z2;
        String e;
        this.n = t29Var;
        this.Q = z;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = t29Var.a;
        int i = tL_premiumSubscriptionOption.months;
        TextView textView = this.b;
        if (i == 1) {
            textView.setText(qo6.M0(2131746490, null));
        } else if (i == 6) {
            textView.setText(qo6.M0(2131746489, null));
        } else if (i != 12) {
            textView.setText((i <= 12 || i % 12 != 0) ? qo6.G(i, "Months", new Object[0]) : qo6.G(i / 12, "PremiumTierAnnualYears", new Object[0]));
        } else {
            textView.setText(qo6.M0(2131746494, null));
        }
        if (!a41.b()) {
            if (vk0.h().j()) {
                t29Var.a();
            }
            z2 = true;
            this.P = z2;
            TextView textView2 = this.c;
            TextView textView3 = this.r;
            TextView textView4 = this.d;
            TextView textView5 = this.e;
            if (z2) {
                if (t29Var.c() <= 0) {
                    textView3.setVisibility(8);
                    textView4.setVisibility(8);
                    textView5.setVisibility(8);
                } else {
                    textView3.setText(qo6.a0(null, null, 2131749353, Integer.valueOf(t29Var.c())));
                    textView3.setVisibility(0);
                    textView4.setVisibility(0);
                    textView5.setVisibility(0);
                }
                if (a41.b() || tL_premiumSubscriptionOption.store_product == null) {
                    e = vk0.h().e(t29Var.e, t29Var.b());
                } else if (t29Var.f == null) {
                    e = "";
                } else {
                    vk0.h();
                    e = vk0.f(t29Var.b(), 6, t29Var.e, false);
                }
                textView4.setText(e);
                textView5.setText(qo6.a0(null, null, 2131746438, t29Var.f()));
                textView2.setText(qo6.a0(null, null, 2131746439, t29Var.e()));
                if (tL_premiumSubscriptionOption.current) {
                    textView5.setVisibility(0);
                    textView5.setText(qo6.M0(2131742170, null));
                }
            } else {
                textView3.setText(qo6.a0(null, null, 2131749353, 10));
                textView3.setVisibility(0);
                textView4.setVisibility(0);
                textView5.setVisibility(0);
                textView4.setText("USD00.00");
                textView5.setText(qo6.a0(null, null, 2131746438, 1000));
                textView2.setText(qo6.a0(null, null, 2131746439, 100));
            }
            requestLayout();
        }
        z2 = false;
        this.P = z2;
        TextView textView22 = this.c;
        TextView textView32 = this.r;
        TextView textView42 = this.d;
        TextView textView52 = this.e;
        if (z2) {
        }
        requestLayout();
    }

    public final void b(View view) {
        Rect rect = an.Q;
        rect.right = view.getMeasuredWidth() + rect.left;
        rect.bottom = view.getMeasuredHeight() + rect.top;
        if (qo6.a0) {
            int i = rect.right;
            rect.right = getWidth() - rect.left;
            rect.left = getWidth() - i;
        }
        view.layout(rect.left, rect.top, rect.right, rect.bottom);
    }

    public final void c(boolean z, boolean z2) {
        this.a.a(z, z2);
    }

    public final void d() {
        e39 e39Var = this.I;
        if (e39Var != null) {
            e39Var.d();
            return;
        }
        int v0 = ord.v0(null, this.s, false);
        int v02 = ord.v0(null, this.w, false);
        if (this.K == v02 && this.J == v0) {
            return;
        }
        this.J = v0;
        this.K = v02;
        int M = an.M(200.0f);
        this.x = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{v02, v0, v0, v02}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
        this.y = linearGradient;
        this.H.setShader(linearGradient);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!this.P) {
            super.dispatchDraw(canvas);
            return;
        }
        e39 e39Var = this.I;
        Paint paint = e39Var != null ? e39Var.H : this.H;
        drawChild(canvas, this.a, getDrawingTime());
        d();
        e();
        RectF rectF = an.P;
        TextView textView = this.c;
        rectF.set(textView.getLeft(), an.M(4.0f) + textView.getTop(), textView.getRight(), textView.getBottom() - an.M(4.0f));
        canvas.drawRoundRect(rectF, an.M(8.0f), an.M(8.0f), paint);
        TextView textView2 = this.d;
        rectF.set(textView2.getLeft(), an.M(3.0f) + textView2.getTop(), textView2.getRight(), textView2.getBottom() - an.M(3.0f));
        canvas.drawRoundRect(rectF, an.M(8.0f), an.M(8.0f), paint);
        TextView textView3 = this.b;
        rectF.set(textView3.getLeft(), an.M(4.0f) + textView3.getTop(), textView3.getRight(), textView3.getBottom() - an.M(4.0f));
        canvas.drawRoundRect(rectF, an.M(8.0f), an.M(8.0f), paint);
        invalidate();
    }

    public final void e() {
        e39 e39Var = this.I;
        if (e39Var != null) {
            e39Var.e();
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long abs = Math.abs(this.M - elapsedRealtime);
        if (abs > 17) {
            abs = 16;
        }
        if (abs < 4) {
            abs = 0;
        }
        int measuredWidth = getMeasuredWidth();
        this.M = elapsedRealtime;
        int i = (int) (((abs * measuredWidth) / 400.0f) + this.N);
        this.N = i;
        if (i >= (measuredWidth << 2)) {
            i = (-this.x) << 1;
            this.N = i;
        }
        float f = i + this.O;
        Matrix matrix = this.L;
        matrix.setTranslate(f, 0.0f);
        LinearGradient linearGradient = this.y;
        if (linearGradient != null) {
            linearGradient.setLocalMatrix(matrix);
        }
    }

    public t29 getTier() {
        return this.n;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.Q) {
            boolean z = qo6.a0;
            TextView textView = this.b;
            if (z) {
                canvas.drawLine(0.0f, getHeight() - 1, textView.getRight(), getHeight() - 1, ord.h0);
            } else {
                canvas.drawLine(textView.getLeft(), getHeight() - 1, getWidth(), getHeight() - 1, ord.h0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Rect rect = an.Q;
        byte b = this.h;
        int paddingLeft = getPaddingLeft() + an.M(b);
        int measuredHeight = getMeasuredHeight();
        wk2 wk2Var = this.a;
        rect.set(paddingLeft, (int) ((measuredHeight - wk2Var.getMeasuredHeight()) / 2.0f), 0, 0);
        b(wk2Var);
        int measuredHeight2 = getMeasuredHeight();
        TextView textView = this.c;
        int measuredHeight3 = (int) ((measuredHeight2 - textView.getMeasuredHeight()) / 2.0f);
        int i5 = b + this.f;
        int measuredWidth = wk2Var.getMeasuredWidth() + an.M(i5 + 24);
        TextView textView2 = this.d;
        int measuredWidth2 = measuredWidth + (textView2.getVisibility() == 0 ? textView2.getMeasuredWidth() : 0);
        TextView textView3 = this.e;
        int paddingLeft2 = getPaddingLeft() + textView3.getMeasuredWidth() + measuredWidth2;
        int measuredWidth3 = getMeasuredWidth() - textView.getMeasuredWidth();
        TextView textView4 = this.r;
        if (paddingLeft2 > measuredWidth3 && textView4.getVisibility() == 0) {
            measuredHeight3 = getPaddingTop() + an.M(2.0f);
        }
        rect.set(((getMeasuredWidth() - textView.getMeasuredWidth()) - an.M(16.0f)) - getPaddingRight(), measuredHeight3, 0, 0);
        b(textView);
        float f = i5;
        int paddingLeft3 = getPaddingLeft() + wk2Var.getMeasuredWidth() + an.M(f);
        int visibility = textView3.getVisibility();
        TextView textView5 = this.b;
        rect.set(paddingLeft3, visibility == 8 ? (int) ((getMeasuredHeight() - textView5.getMeasuredHeight()) / 2.0f) : getPaddingTop(), 0, 0);
        b(textView5);
        if (textView4.getVisibility() == 0) {
            rect.set(textView5.getMeasuredWidth() + getPaddingLeft() + wk2Var.getMeasuredWidth() + an.M(i5 + 6), an.M(2.0f) + getPaddingTop(), 0, 0);
            b(textView4);
        }
        rect.set(getPaddingLeft() + wk2Var.getMeasuredWidth() + an.M(f), (getMeasuredHeight() - textView2.getMeasuredHeight()) - getPaddingBottom(), 0, 0);
        b(textView2);
        rect.set(getPaddingLeft() + wk2Var.getMeasuredWidth() + an.M(f) + (textView2.getVisibility() == 0 ? an.M(6.0f) + textView2.getMeasuredWidth() : 0), (getMeasuredHeight() - textView3.getMeasuredHeight()) - getPaddingBottom(), 0, 0);
        b(textView3);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = an.M(58.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(an.M(28.0f), TLObject.FLAG_30);
        wk2 wk2Var = this.a;
        wk2Var.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size - wk2Var.getMeasuredWidth(), TLObject.FLAG_31);
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        TextView textView = this.c;
        textView.measure(makeMeasureSpec2, makeMeasureSpec3);
        this.b.measure(View.MeasureSpec.makeMeasureSpec((size - wk2Var.getMeasuredWidth()) - textView.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        TextView textView2 = this.r;
        if (textView2.getVisibility() == 0) {
            textView2.measure(View.MeasureSpec.makeMeasureSpec((size - wk2Var.getMeasuredWidth()) - textView.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        } else {
            textView2.measure(TLObject.FLAG_30, TLObject.FLAG_30);
        }
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size - wk2Var.getMeasuredWidth(), TLObject.FLAG_31);
        int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        TextView textView3 = this.d;
        textView3.measure(makeMeasureSpec4, makeMeasureSpec5);
        int g = g19.g(6.0f, (size - wk2Var.getMeasuredWidth()) - (textView3.getVisibility() == 0 ? textView3.getMeasuredWidth() : 0), TLObject.FLAG_31);
        int makeMeasureSpec6 = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        TextView textView4 = this.e;
        textView4.measure(g, makeMeasureSpec6);
        if (textView4.getVisibility() != 0) {
            M -= an.M(8.0f);
        }
        setMeasuredDimension(size, M);
    }

    public void setCirclePaintProvider(g45 g45Var) {
        this.a.setCirclePaintProvider(g45Var);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setAlpha(z ? 1.0f : 0.6f);
        this.c.setAlpha(z ? 1.0f : 0.6f);
        this.a.setAlpha(z ? 1.0f : 0.6f);
    }

    public void setGlobalGradientView(e39 e39Var) {
        this.I = e39Var;
    }

    public void setParentXOffset(float f) {
        this.O = f;
    }

    public void setProgressDelegate(xk2 xk2Var) {
        this.a.setProgressDelegate(xk2Var);
    }
}
