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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class bt8 extends ViewGroup {
    public final Paint E;
    public bt8 F;
    public int G;
    public int H;
    public final Matrix I;
    public long J;
    public int K;
    public float L;
    public boolean M;
    public boolean N;
    public final ii2 a;
    public final TextView b;
    public final TextView c;
    public final TextView d;
    public final TextView e;
    public final byte f;
    public final byte h;
    public qs8 n;
    public final TextView r;
    public final int s;
    public final int w;
    public int x;
    public LinearGradient y;

    public bt8(Context context) {
        super(context);
        this.f = (byte) 12;
        this.h = (byte) 8;
        this.s = svb.d6;
        this.w = svb.a7;
        this.E = new Paint();
        this.I = new Matrix();
        ii2 ii2Var = new ii2(24, null, context);
        this.a = ii2Var;
        ii2Var.setDrawBackgroundAsArc(10);
        int i = svb.g7;
        ii2Var.b(i, i, svb.k7);
        addView(ii2Var);
        TextView textView = new TextView(context);
        this.b = textView;
        textView.setTextSize(1, 16.0f);
        qwb.X(textView, svb.G6, null);
        textView.setTypeface(ul.o());
        textView.setSingleLine();
        addView(textView, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 48, 0.0f, 8.0f, 0.0f, 0.0f));
        TextView textView2 = new TextView(context);
        this.r = textView2;
        textView2.setTextSize(1, 14.0f);
        textView2.setTextColor(-1);
        textView2.setPadding(ul.M(3.0f), 0, ul.M(3.0f), 0);
        textView2.setTypeface(ul.o());
        addView(textView2, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 80, 0.0f, 0.0f, 0.0f, 8.0f));
        TextView textView3 = new TextView(context);
        this.d = textView3;
        textView3.setTextSize(1, 14.0f);
        int i2 = svb.y6;
        qwb.X(textView3, i2, null);
        textView3.getPaint().setStrikeThruText(true);
        textView3.setSingleLine();
        addView(textView3, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 80, 0.0f, 0.0f, 0.0f, 8.0f));
        TextView textView4 = new TextView(context);
        this.e = textView4;
        textView4.setTextSize(1, 14.0f);
        qwb.X(textView4, i2, null);
        textView4.setSingleLine();
        addView(textView4, n0f.d(-2, -2.0f, (fg6.a0 ? 5 : 3) | 80, 0.0f, 0.0f, 0.0f, 8.0f));
        TextView textView5 = new TextView(context);
        this.c = textView5;
        textView5.setTextSize(1, 15.0f);
        qwb.X(textView5, i2, null);
        textView5.setSingleLine();
        addView(textView5, n0f.e(-2, -2, 8388613));
        setPadding(ul.M(4.0f), ul.M(8.0f), ul.M(4.0f), ul.M(8.0f));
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
    public final void a(qs8 qs8Var, boolean z) {
        boolean z2;
        String e;
        this.n = qs8Var;
        this.N = z;
        TLRPC.TL_premiumSubscriptionOption tL_premiumSubscriptionOption = qs8Var.a;
        int i = tL_premiumSubscriptionOption.months;
        TextView textView = this.b;
        if (i == 1) {
            textView.setText(fg6.M0(2131746601, null));
        } else if (i == 6) {
            textView.setText(fg6.M0(2131746600, null));
        } else if (i != 12) {
            textView.setText((i <= 12 || i % 12 != 0) ? fg6.G(i, "Months", new Object[0]) : fg6.G(i / 12, "PremiumTierAnnualYears", new Object[0]));
        } else {
            textView.setText(fg6.M0(2131746605, null));
        }
        if (!j21.b()) {
            if (gj0.h().j()) {
                qs8Var.a();
            }
            z2 = true;
            this.M = z2;
            TextView textView2 = this.c;
            TextView textView3 = this.r;
            TextView textView4 = this.d;
            TextView textView5 = this.e;
            if (z2) {
                if (qs8Var.c() <= 0) {
                    textView3.setVisibility(8);
                    textView4.setVisibility(8);
                    textView5.setVisibility(8);
                } else {
                    textView3.setText(fg6.a0(null, null, 2131749446, Integer.valueOf(qs8Var.c())));
                    textView3.setVisibility(0);
                    textView4.setVisibility(0);
                    textView5.setVisibility(0);
                }
                if (j21.b() || tL_premiumSubscriptionOption.store_product == null) {
                    e = gj0.h().e(qs8Var.e, qs8Var.b());
                } else if (qs8Var.f == null) {
                    e = "";
                } else {
                    gj0.h();
                    e = gj0.f(qs8Var.b(), 6, qs8Var.e, false);
                }
                textView4.setText(e);
                textView5.setText(fg6.a0(null, null, 2131746549, qs8Var.f()));
                textView2.setText(fg6.a0(null, null, 2131746550, qs8Var.e()));
                if (tL_premiumSubscriptionOption.current) {
                    textView5.setVisibility(0);
                    textView5.setText(fg6.M0(2131742324, null));
                }
            } else {
                textView3.setText(fg6.a0(null, null, 2131749446, 10));
                textView3.setVisibility(0);
                textView4.setVisibility(0);
                textView5.setVisibility(0);
                textView4.setText("USD00.00");
                textView5.setText(fg6.a0(null, null, 2131746549, 1000));
                textView2.setText(fg6.a0(null, null, 2131746550, 100));
            }
            requestLayout();
        }
        z2 = false;
        this.M = z2;
        TextView textView22 = this.c;
        TextView textView32 = this.r;
        TextView textView42 = this.d;
        TextView textView52 = this.e;
        if (z2) {
        }
        requestLayout();
    }

    public final void b(View view) {
        Rect rect = ul.Q;
        rect.right = view.getMeasuredWidth() + rect.left;
        rect.bottom = view.getMeasuredHeight() + rect.top;
        if (fg6.a0) {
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
        bt8 bt8Var = this.F;
        if (bt8Var != null) {
            bt8Var.d();
            return;
        }
        int x0 = svb.x0(null, this.s, false);
        int x02 = svb.x0(null, this.w, false);
        if (this.H == x02 && this.G == x0) {
            return;
        }
        this.G = x0;
        this.H = x02;
        int M = ul.M(200.0f);
        this.x = M;
        LinearGradient linearGradient = new LinearGradient(0.0f, 0.0f, M, 0.0f, new int[]{x02, x0, x0, x02}, new float[]{0.0f, 0.4f, 0.6f, 1.0f}, Shader.TileMode.CLAMP);
        this.y = linearGradient;
        this.E.setShader(linearGradient);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchDraw(Canvas canvas) {
        if (!this.M) {
            super.dispatchDraw(canvas);
            return;
        }
        bt8 bt8Var = this.F;
        Paint paint = bt8Var != null ? bt8Var.E : this.E;
        drawChild(canvas, this.a, getDrawingTime());
        d();
        e();
        RectF rectF = ul.P;
        TextView textView = this.c;
        rectF.set(textView.getLeft(), ul.M(4.0f) + textView.getTop(), textView.getRight(), textView.getBottom() - ul.M(4.0f));
        canvas.drawRoundRect(rectF, ul.M(8.0f), ul.M(8.0f), paint);
        TextView textView2 = this.d;
        rectF.set(textView2.getLeft(), ul.M(3.0f) + textView2.getTop(), textView2.getRight(), textView2.getBottom() - ul.M(3.0f));
        canvas.drawRoundRect(rectF, ul.M(8.0f), ul.M(8.0f), paint);
        TextView textView3 = this.b;
        rectF.set(textView3.getLeft(), ul.M(4.0f) + textView3.getTop(), textView3.getRight(), textView3.getBottom() - ul.M(4.0f));
        canvas.drawRoundRect(rectF, ul.M(8.0f), ul.M(8.0f), paint);
        invalidate();
    }

    public final void e() {
        bt8 bt8Var = this.F;
        if (bt8Var != null) {
            bt8Var.e();
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        long abs = Math.abs(this.J - elapsedRealtime);
        if (abs > 17) {
            abs = 16;
        }
        if (abs < 4) {
            abs = 0;
        }
        int measuredWidth = getMeasuredWidth();
        this.J = elapsedRealtime;
        int i = (int) (((abs * measuredWidth) / 400.0f) + this.K);
        this.K = i;
        if (i >= (measuredWidth << 2)) {
            i = (-this.x) << 1;
            this.K = i;
        }
        float f = i + this.L;
        Matrix matrix = this.I;
        matrix.setTranslate(f, 0.0f);
        LinearGradient linearGradient = this.y;
        if (linearGradient != null) {
            linearGradient.setLocalMatrix(matrix);
        }
    }

    public qs8 getTier() {
        return this.n;
    }

    @Override // android.view.View
    public final void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        if (this.N) {
            boolean z = fg6.a0;
            TextView textView = this.b;
            if (z) {
                canvas.drawLine(0.0f, getHeight() - 1, textView.getRight(), getHeight() - 1, svb.j0);
            } else {
                canvas.drawLine(textView.getLeft(), getHeight() - 1, getWidth(), getHeight() - 1, svb.j0);
            }
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onLayout(boolean z, int i, int i2, int i3, int i4) {
        Rect rect = ul.Q;
        byte b = this.h;
        int paddingLeft = getPaddingLeft() + ul.M(b);
        int measuredHeight = getMeasuredHeight();
        ii2 ii2Var = this.a;
        rect.set(paddingLeft, (int) ((measuredHeight - ii2Var.getMeasuredHeight()) / 2.0f), 0, 0);
        b(ii2Var);
        int measuredHeight2 = getMeasuredHeight();
        TextView textView = this.c;
        int measuredHeight3 = (int) ((measuredHeight2 - textView.getMeasuredHeight()) / 2.0f);
        int i5 = b + this.f;
        int measuredWidth = ii2Var.getMeasuredWidth() + ul.M(i5 + 24);
        TextView textView2 = this.d;
        int measuredWidth2 = measuredWidth + (textView2.getVisibility() == 0 ? textView2.getMeasuredWidth() : 0);
        TextView textView3 = this.e;
        int paddingLeft2 = getPaddingLeft() + textView3.getMeasuredWidth() + measuredWidth2;
        int measuredWidth3 = getMeasuredWidth() - textView.getMeasuredWidth();
        TextView textView4 = this.r;
        if (paddingLeft2 > measuredWidth3 && textView4.getVisibility() == 0) {
            measuredHeight3 = getPaddingTop() + ul.M(2.0f);
        }
        rect.set(((getMeasuredWidth() - textView.getMeasuredWidth()) - ul.M(16.0f)) - getPaddingRight(), measuredHeight3, 0, 0);
        b(textView);
        float f = i5;
        int paddingLeft3 = getPaddingLeft() + ii2Var.getMeasuredWidth() + ul.M(f);
        int visibility = textView3.getVisibility();
        TextView textView5 = this.b;
        rect.set(paddingLeft3, visibility == 8 ? (int) ((getMeasuredHeight() - textView5.getMeasuredHeight()) / 2.0f) : getPaddingTop(), 0, 0);
        b(textView5);
        if (textView4.getVisibility() == 0) {
            rect.set(textView5.getMeasuredWidth() + getPaddingLeft() + ii2Var.getMeasuredWidth() + ul.M(i5 + 6), ul.M(2.0f) + getPaddingTop(), 0, 0);
            b(textView4);
        }
        rect.set(getPaddingLeft() + ii2Var.getMeasuredWidth() + ul.M(f), (getMeasuredHeight() - textView2.getMeasuredHeight()) - getPaddingBottom(), 0, 0);
        b(textView2);
        rect.set(getPaddingLeft() + ii2Var.getMeasuredWidth() + ul.M(f) + (textView2.getVisibility() == 0 ? ul.M(6.0f) + textView2.getMeasuredWidth() : 0), (getMeasuredHeight() - textView3.getMeasuredHeight()) - getPaddingBottom(), 0, 0);
        b(textView3);
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int size = View.MeasureSpec.getSize(i);
        int M = ul.M(58.0f);
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(ul.M(28.0f), TLObject.FLAG_30);
        ii2 ii2Var = this.a;
        ii2Var.measure(makeMeasureSpec, makeMeasureSpec);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(size - ii2Var.getMeasuredWidth(), TLObject.FLAG_31);
        int makeMeasureSpec3 = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        TextView textView = this.c;
        textView.measure(makeMeasureSpec2, makeMeasureSpec3);
        this.b.measure(View.MeasureSpec.makeMeasureSpec((size - ii2Var.getMeasuredWidth()) - textView.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        TextView textView2 = this.r;
        if (textView2.getVisibility() == 0) {
            textView2.measure(View.MeasureSpec.makeMeasureSpec((size - ii2Var.getMeasuredWidth()) - textView.getMeasuredWidth(), TLObject.FLAG_31), View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31));
        } else {
            textView2.measure(TLObject.FLAG_30, TLObject.FLAG_30);
        }
        int makeMeasureSpec4 = View.MeasureSpec.makeMeasureSpec(size - ii2Var.getMeasuredWidth(), TLObject.FLAG_31);
        int makeMeasureSpec5 = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        TextView textView3 = this.d;
        textView3.measure(makeMeasureSpec4, makeMeasureSpec5);
        int f = er8.f(6.0f, (size - ii2Var.getMeasuredWidth()) - (textView3.getVisibility() == 0 ? textView3.getMeasuredWidth() : 0), TLObject.FLAG_31);
        int makeMeasureSpec6 = View.MeasureSpec.makeMeasureSpec(M, TLObject.FLAG_31);
        TextView textView4 = this.e;
        textView4.measure(f, makeMeasureSpec6);
        if (textView4.getVisibility() != 0) {
            M -= ul.M(8.0f);
        }
        setMeasuredDimension(size, M);
    }

    public void setCirclePaintProvider(ly4 ly4Var) {
        this.a.setCirclePaintProvider(ly4Var);
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        super.setEnabled(z);
        this.b.setAlpha(z ? 1.0f : 0.6f);
        this.c.setAlpha(z ? 1.0f : 0.6f);
        this.a.setAlpha(z ? 1.0f : 0.6f);
    }

    public void setGlobalGradientView(bt8 bt8Var) {
        this.F = bt8Var;
    }

    public void setParentXOffset(float f) {
        this.L = f;
    }

    public void setProgressDelegate(ki2 ki2Var) {
        this.a.setProgressDelegate(ki2Var);
    }
}
