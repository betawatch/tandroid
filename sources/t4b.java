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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public class t4b extends View {
    public final jo H;
    private final Path I;
    private final Path J;
    private final Path K;
    private final Path L;
    private final Path M;
    public final hn N;
    public final hn O;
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
    public final hn f;
    public yvc h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final jo y;

    /* JADX WARN: Multi-variable type inference failed */
    public t4b(Context context, int i) {
        super(context);
        this.b = 0.0f;
        this.c = 1.0f;
        i83 i83Var = i83.h;
        this.f = new hn(this, 0L, 320L, i83Var);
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
        jo joVar = new jo(false, true, true);
        this.y = joVar;
        this.I = new Path();
        this.J = new Path();
        this.K = new Path();
        this.L = new Path();
        this.M = new Path();
        this.N = new hn(this, 0L, 350L, i83Var);
        this.O = new hn(this, 0L, 350L, i83Var);
        this.U = new TextPaint(1);
        this.a = i;
        joVar.x(cm.o());
        joVar.n(0.3f, 40L, i83Var);
        joVar.setCallback(this);
        joVar.u(-1);
        Point point = cm.q;
        joVar.N = point.x;
        if (i == 0) {
            joVar.w(cm.M(15.0f));
            this.H = null;
            paint2.setColor(-1);
            paint3.setColor(-1);
            paint4.setColor(-1);
            paint5.setColor(-1);
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeCap(Paint.Cap.ROUND);
        } else {
            joVar.w(cm.M(14.0f));
            joVar.b = 5;
            jo joVar2 = new jo(false, true, true);
            this.H = joVar2;
            joVar2.N = point.x;
            joVar2.w(cm.M(14.0f));
            joVar2.x(cm.o());
            joVar2.n(0.3f, 40L, i83Var);
            joVar2.setCallback(this);
            joVar2.u(-1);
            if (i == 1) {
                joVar2.t(on6.M0(2131750645, null), true, true);
            } else if (i == 2) {
                joVar2.t(on6.M0(2131750646, null), true, true);
            } else if (i == 3) {
                joVar2.t(on6.M0(2131742373, null), true, true);
            }
        }
        joVar.t("", true, true);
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
        this.f.e(true, f3);
        d(f);
    }

    public final void d(float f) {
        String str = Math.round(100.0f * f) + "%";
        jo joVar = this.y;
        if (!TextUtils.equals(joVar.i, str)) {
            joVar.a();
            joVar.n(0.3f, this.e ? 320L : 40L, i83.h);
            joVar.t(str, true, true);
        }
        if (this.a == 1) {
            this.n.setColor(hs4.f(f));
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = cm.P;
        rectF.set(0.0f, 0.0f, this.S, this.T);
        this.I.rewind();
        Path path = this.I;
        float f = this.R;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.I);
        float e = this.e ? this.f.e(false, this.d) : this.d;
        canvas.saveLayerAlpha(0.0f, 0.0f, this.S, this.T, v18.d4, 31);
        byte b = this.a;
        jo joVar = this.y;
        if (b == 0) {
            joVar.setBounds(cm.M(42.0f), -cm.M(1.0f), this.S, this.T - cm.M(1.0f));
            joVar.draw(canvas);
            canvas.drawPath(this.J, this.r);
            canvas.drawPath(this.K, this.s);
            float f2 = this.c;
            float f3 = this.b;
            float f4 = f2 - f3;
            double d = f4 != 0.0f ? (f4 * this.d) + f3 : 0.0f;
            float d2 = this.N.d(d > 0.25d);
            canvas.save();
            canvas.translate((1.0f - d2) * (-cm.O(0.33f)), 0.0f);
            Paint paint = this.w;
            paint.setAlpha((int) (d2 * 255.0f));
            canvas.drawPath(this.L, paint);
            canvas.restore();
            float d3 = this.O.d(d > 0.5d);
            canvas.save();
            canvas.translate((1.0f - d3) * (-cm.O(0.66f)), 0.0f);
            Paint paint2 = this.x;
            paint2.setAlpha((int) (d3 * 255.0f));
            canvas.drawPath(this.M, paint2);
            canvas.restore();
        } else {
            int M = cm.M(12.33f);
            int i = -cm.M(1.0f);
            int c = (this.S - ((int) joVar.c())) - cm.M(6.0f);
            int M2 = this.T - cm.M(1.0f);
            jo joVar2 = this.H;
            joVar2.setBounds(M, i, c, M2);
            joVar2.draw(canvas);
            joVar.setBounds(this.S - cm.M(111.0f), -cm.M(1.0f), this.S - cm.M(11.0f), this.T - cm.M(1.0f));
            joVar.draw(canvas);
        }
        canvas.save();
        canvas.drawRect(0.0f, 0.0f, this.S * e, this.T, this.n);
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
            float z2 = f - f2 != 0.0f ? nk4.z(f, f2, this.d, f2) : 0.0f;
            if (motionEvent.getAction() != 1 || System.currentTimeMillis() - this.Q >= ViewConfiguration.getTapTimeout()) {
                i = Utilities.i(((x - this.P) / this.S) + this.d, 1.0f, 0.0f);
                this.d = i;
                this.e = false;
                z = true;
            } else {
                this.f.e(true, this.d);
                i = x / this.S;
                this.d = i;
                this.e = true;
            }
            float f3 = this.c;
            float f4 = this.b;
            float z3 = f3 - f4 != 0.0f ? nk4.z(f3, f4, i, f4) : 0.0f;
            if (z) {
                if ((z3 <= f4 && z2 > z3) || (z3 >= f3 && z2 < z3)) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                } else if (Math.floor(z2 * 5.0f) != Math.floor(5.0f * z3)) {
                    cm.Z3(this);
                }
            }
            d(z3);
            yvc yvcVar = this.h;
            if (yvcVar != null) {
                yvcVar.a(Float.valueOf(z3));
            }
        }
        this.P = x;
        return true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        this.R = cm.M(12.0f);
        float M2 = cm.M(16.0f);
        TextPaint textPaint = this.U;
        textPaint.setTextSize(M2);
        this.y.w(cm.M(15.0f));
        int i3 = this.V;
        byte b = this.a;
        if (i3 > 0) {
            this.S = i3;
            M = cm.M(48.0f);
            this.T = M;
        } else if (b == 0) {
            this.S = (int) Math.min(textPaint.measureText(on6.M0(2131744244, null)) + cm.M(88.0f), View.MeasureSpec.getSize(i));
            M = cm.M(48.0f);
            this.T = M;
        } else {
            this.S = cm.M(190.0f);
            M = cm.M(44.0f);
            this.T = M;
        }
        setMeasuredDimension(this.S, M);
        if (b == 0) {
            float M3 = cm.M(25.0f);
            float f = this.T / 2.0f;
            this.r.setPathEffect(new CornerPathEffect(cm.O(1.33f)));
            this.J.rewind();
            this.J.moveTo(M3 - cm.O(8.66f), f - cm.O(2.9f));
            this.J.lineTo(M3 - cm.O(3.0f), f - cm.O(2.9f));
            this.J.lineTo(M3 - cm.O(3.0f), cm.O(2.9f) + f);
            this.J.lineTo(M3 - cm.O(8.66f), cm.O(2.9f) + f);
            this.J.close();
            this.s.setPathEffect(new CornerPathEffect(cm.O(2.66f)));
            this.K.rewind();
            this.K.moveTo(M3 - cm.O(7.5f), f);
            this.K.lineTo(M3, f - cm.O(7.33f));
            this.K.lineTo(M3, cm.O(7.33f) + f);
            this.K.close();
            this.L.rewind();
            RectF rectF = cm.P;
            rectF.set((M3 - cm.O(0.33f)) - cm.M(4.33f), f - cm.M(4.33f), (M3 - cm.O(0.33f)) + cm.M(4.33f), cm.M(4.33f) + f);
            this.L.arcTo(rectF, -60.0f, 120.0f);
            this.L.close();
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = this.x;
            paint.setStyle(style);
            paint.setStrokeWidth(cm.M(2.0f));
            this.M.rewind();
            rectF.set((M3 - cm.O(0.33f)) - cm.M(8.0f), f - cm.M(8.0f), (M3 - cm.O(0.33f)) + cm.M(8.0f), f + cm.M(8.0f));
            this.M.arcTo(rectF, -70.0f, 140.0f);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.y || drawable == this.H || super.verifyDrawable(drawable);
    }
}
