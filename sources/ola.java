// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.CornerPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Point;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public class ola extends View {
    public final wo H;
    private final Path I;
    private final Path J;
    private final Path K;
    private final Path L;
    private final Path M;
    public final un N;
    public final un O;
    public float P;
    public long Q;
    public float R;
    public int S;
    public int T;
    public final TextPaint U;
    public int V;
    public final byte a;
    public float b;
    public float c;
    public float d;
    public boolean e;
    public final un f;
    public xjf h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final wo y;

    /* JADX WARN: Multi-variable type inference failed */
    public ola(Context context, int i) {
        super(context);
        this.b = 0.0f;
        this.c = 1.0f;
        q33 q33Var = q33.h;
        this.f = new un(this, 0L, 320L, q33Var);
        Paint paint = new Paint(1);
        this.n = paint;
        Paint paint2 = new Paint(1);
        this.r = paint2;
        Paint paint3 = new Paint(1);
        this.s = paint3;
        Paint paint4 = new Paint(1);
        this.w = paint4;
        Paint paint5 = new Paint(1);
        this.x = paint5;
        wo woVar = new wo(false, true, true);
        this.y = woVar;
        this.I = new Path();
        this.J = new Path();
        this.K = new Path();
        this.L = new Path();
        this.M = new Path();
        this.N = new un(this, 0L, 350L, q33Var);
        this.O = new un(this, 0L, 350L, q33Var);
        this.U = new TextPaint(1);
        this.a = i;
        woVar.x(pm.o());
        woVar.n(0.3f, 40L, q33Var);
        woVar.setCallback(this);
        woVar.u(-1);
        Point point = pm.q;
        woVar.N = point.x;
        if (i == 0) {
            woVar.w(pm.M(15.0f));
            this.H = null;
            paint2.setColor(-1);
            paint3.setColor(-1);
            paint4.setColor(-1);
            paint5.setColor(-1);
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeCap(Paint.Cap.ROUND);
        } else {
            woVar.w(pm.M(14.0f));
            woVar.b = 5;
            wo woVar2 = new wo(false, true, true);
            this.H = woVar2;
            woVar2.N = point.x;
            woVar2.w(pm.M(14.0f));
            woVar2.x(pm.o());
            woVar2.n(0.3f, 40L, q33Var);
            woVar2.setCallback(this);
            woVar2.u(-1);
            if (i == 1) {
                woVar2.t(md6.M0(2131750609, null), true, true);
            } else if (i == 2) {
                woVar2.t(md6.M0(2131750610, null), true, true);
            } else if (i == 3) {
                woVar2.t(md6.M0(2131742201, null), true, true);
            }
        }
        woVar.t("", true, true);
        paint.setColor(-1);
        paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.XOR));
    }

    public final void a(float f) {
        this.e = true;
        float f2 = this.b;
        this.d = (f - f2) / (this.c - f2);
        d(f);
    }

    public final void b() {
        this.b = 0.0f;
        this.c = 0.9f;
    }

    public final void c(float f) {
        float f2 = this.b;
        float f3 = (f - f2) / (this.c - f2);
        this.d = f3;
        this.f.f(true, f3);
        d(f);
    }

    public final void d(float f) {
        String str = Math.round(100.0f * f) + "%";
        wo woVar = this.y;
        if (!TextUtils.equals(woVar.i, str)) {
            woVar.a();
            woVar.n(0.3f, this.e ? 320L : 40L, q33.h);
            woVar.t(str, true, true);
        }
        if (this.a == 1) {
            this.n.setColor(dl4.f(f));
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = pm.P;
        rectF.set(0.0f, 0.0f, this.S, this.T);
        this.I.rewind();
        Path path = this.I;
        float f = this.R;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.I);
        float f2 = this.e ? this.f.f(false, this.d) : this.d;
        canvas.saveLayerAlpha(0.0f, 0.0f, this.S, this.T, jq7.d4, 31);
        byte b = this.a;
        wo woVar = this.y;
        if (b == 0) {
            woVar.setBounds(pm.M(42.0f), -pm.M(1.0f), this.S, this.T - pm.M(1.0f));
            woVar.draw(canvas);
            canvas.drawPath(this.J, this.r);
            canvas.drawPath(this.K, this.s);
            float f3 = this.c;
            float f4 = this.b;
            float f5 = f3 - f4;
            double d = f5 != 0.0f ? (f5 * this.d) + f4 : 0.0f;
            float e = this.N.e(d > 0.25d);
            canvas.save();
            canvas.translate((1.0f - e) * (-pm.O(0.33f)), 0.0f);
            Paint paint = this.w;
            paint.setAlpha((int) (e * 255.0f));
            canvas.drawPath(this.L, paint);
            canvas.restore();
            float e2 = this.O.e(d > 0.5d);
            canvas.save();
            canvas.translate((1.0f - e2) * (-pm.O(0.66f)), 0.0f);
            Paint paint2 = this.x;
            paint2.setAlpha((int) (e2 * 255.0f));
            canvas.drawPath(this.M, paint2);
            canvas.restore();
        } else {
            int M = pm.M(12.33f);
            int i = -pm.M(1.0f);
            int c = (this.S - ((int) woVar.c())) - pm.M(6.0f);
            int M2 = this.T - pm.M(1.0f);
            wo woVar2 = this.H;
            woVar2.setBounds(M, i, c, M2);
            woVar2.draw(canvas);
            woVar.setBounds(this.S - pm.M(111.0f), -pm.M(1.0f), this.S - pm.M(11.0f), this.T - pm.M(1.0f));
            woVar.draw(canvas);
        }
        canvas.save();
        canvas.drawRect(0.0f, 0.0f, this.S * f2, this.T, this.n);
        canvas.restore();
        canvas.restore();
        canvas.restore();
    }

    @Override // android.view.View
    public boolean dispatchTouchEvent(MotionEvent motionEvent) {
        float i;
        boolean z = false;
        if (this.S <= 0) {
            return false;
        }
        float x = motionEvent.getX();
        if (motionEvent.getAction() == 0) {
            this.Q = System.currentTimeMillis();
            this.e = false;
        } else if (motionEvent.getAction() == 2 || motionEvent.getAction() == 1) {
            float f = this.c;
            float f2 = this.b;
            float A = f - f2 != 0.0f ? vd4.A(f, f2, this.d, f2) : 0.0f;
            if (motionEvent.getAction() != 1 || System.currentTimeMillis() - this.Q >= ViewConfiguration.getTapTimeout()) {
                i = Utilities.i(((x - this.P) / this.S) + this.d, 1.0f, 0.0f);
                this.d = i;
                this.e = false;
                z = true;
            } else {
                this.f.f(true, this.d);
                i = x / this.S;
                this.d = i;
                this.e = true;
            }
            float f3 = this.c;
            float f4 = this.b;
            float A2 = f3 - f4 != 0.0f ? vd4.A(f3, f4, i, f4) : 0.0f;
            if (z) {
                if ((A2 <= f4 && A > A2) || (A2 >= f3 && A < A2)) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                } else if (Math.floor(A * 5.0f) != Math.floor(5.0f * A2)) {
                    pm.c4(this);
                }
            }
            d(A2);
            xjf xjfVar = this.h;
            if (xjfVar != null) {
                xjfVar.a(Float.valueOf(A2));
            }
        }
        this.P = x;
        return true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        this.R = pm.M(12.0f);
        float M2 = pm.M(16.0f);
        TextPaint textPaint = this.U;
        textPaint.setTextSize(M2);
        this.y.w(pm.M(15.0f));
        int i3 = this.V;
        byte b = this.a;
        if (i3 > 0) {
            this.S = i3;
            M = pm.M(48.0f);
            this.T = M;
        } else if (b == 0) {
            this.S = (int) Math.min(textPaint.measureText(md6.M0(2131744103, null)) + pm.M(88.0f), View.MeasureSpec.getSize(i));
            M = pm.M(48.0f);
            this.T = M;
        } else {
            this.S = pm.M(190.0f);
            M = pm.M(44.0f);
            this.T = M;
        }
        setMeasuredDimension(this.S, M);
        if (b == 0) {
            float M3 = pm.M(25.0f);
            float f = this.T / 2.0f;
            this.r.setPathEffect(new CornerPathEffect(pm.O(1.33f)));
            this.J.rewind();
            this.J.moveTo(M3 - pm.O(8.66f), f - pm.O(2.9f));
            this.J.lineTo(M3 - pm.O(3.0f), f - pm.O(2.9f));
            this.J.lineTo(M3 - pm.O(3.0f), pm.O(2.9f) + f);
            this.J.lineTo(M3 - pm.O(8.66f), pm.O(2.9f) + f);
            this.J.close();
            this.s.setPathEffect(new CornerPathEffect(pm.O(2.66f)));
            this.K.rewind();
            this.K.moveTo(M3 - pm.O(7.5f), f);
            this.K.lineTo(M3, f - pm.O(7.33f));
            this.K.lineTo(M3, pm.O(7.33f) + f);
            this.K.close();
            this.L.rewind();
            RectF rectF = pm.P;
            rectF.set((M3 - pm.O(0.33f)) - pm.M(4.33f), f - pm.M(4.33f), (M3 - pm.O(0.33f)) + pm.M(4.33f), pm.M(4.33f) + f);
            this.L.arcTo(rectF, -60.0f, 120.0f);
            this.L.close();
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = this.x;
            paint.setStyle(style);
            paint.setStrokeWidth(pm.M(2.0f));
            this.M.rewind();
            rectF.set((M3 - pm.O(0.33f)) - pm.M(8.0f), f - pm.M(8.0f), (M3 - pm.O(0.33f)) + pm.M(8.0f), f + pm.M(8.0f));
            this.M.arcTo(rectF, -70.0f, 140.0f);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.y || drawable == this.H || super.verifyDrawable(drawable);
    }
}
