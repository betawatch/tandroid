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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public class q6b extends View {
    public final jp H;
    private final Path I;
    private final Path J;
    private final Path K;
    private final Path L;
    private final Path M;
    public final io N;
    public final io O;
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
    public final io f;
    public kyc h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final jp y;

    /* JADX WARN: Multi-variable type inference failed */
    public q6b(Context context, int i) {
        super(context);
        this.b = 0.0f;
        this.c = 1.0f;
        m93 m93Var = m93.h;
        this.f = new io(this, 0L, 320L, m93Var);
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
        jp jpVar = new jp(false, true, true);
        this.y = jpVar;
        this.I = new Path();
        this.J = new Path();
        this.K = new Path();
        this.L = new Path();
        this.M = new Path();
        this.N = new io(this, 0L, 350L, m93Var);
        this.O = new io(this, 0L, 350L, m93Var);
        this.U = new TextPaint(1);
        this.a = i;
        jpVar.x(cn.o());
        jpVar.n(0.3f, 40L, m93Var);
        jpVar.setCallback(this);
        jpVar.u(-1);
        Point point = cn.q;
        jpVar.N = point.x;
        if (i == 0) {
            jpVar.w(cn.M(15.0f));
            this.H = null;
            paint2.setColor(-1);
            paint3.setColor(-1);
            paint4.setColor(-1);
            paint5.setColor(-1);
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeCap(Paint.Cap.ROUND);
        } else {
            jpVar.w(cn.M(14.0f));
            jpVar.b = 5;
            jp jpVar2 = new jp(false, true, true);
            this.H = jpVar2;
            jpVar2.N = point.x;
            jpVar2.w(cn.M(14.0f));
            jpVar2.x(cn.o());
            jpVar2.n(0.3f, 40L, m93Var);
            jpVar2.setCallback(this);
            jpVar2.u(-1);
            if (i == 1) {
                jpVar2.t(xo6.M0(2131750609, null), true, true);
            } else if (i == 2) {
                jpVar2.t(xo6.M0(2131750610, null), true, true);
            } else if (i == 3) {
                jpVar2.t(xo6.M0(2131742297, null), true, true);
            }
        }
        jpVar.t("", true, true);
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
        jp jpVar = this.y;
        if (!TextUtils.equals(jpVar.i, str)) {
            jpVar.a();
            jpVar.n(0.3f, this.e ? 320L : 40L, m93.h);
            jpVar.t(str, true, true);
        }
        if (this.a == 1) {
            this.n.setColor(nt4.f(f));
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = cn.P;
        rectF.set(0.0f, 0.0f, this.S, this.T);
        this.I.rewind();
        Path path = this.I;
        float f = this.R;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.I);
        float f2 = this.e ? this.f.f(false, this.d) : this.d;
        canvas.saveLayerAlpha(0.0f, 0.0f, this.S, this.T, j38.d4, 31);
        byte b = this.a;
        jp jpVar = this.y;
        if (b == 0) {
            jpVar.setBounds(cn.M(42.0f), -cn.M(1.0f), this.S, this.T - cn.M(1.0f));
            jpVar.draw(canvas);
            canvas.drawPath(this.J, this.r);
            canvas.drawPath(this.K, this.s);
            float f3 = this.c;
            float f4 = this.b;
            float f5 = f3 - f4;
            double d = f5 != 0.0f ? (f5 * this.d) + f4 : 0.0f;
            float e = this.N.e(d > 0.25d);
            canvas.save();
            canvas.translate((1.0f - e) * (-cn.O(0.33f)), 0.0f);
            Paint paint = this.w;
            paint.setAlpha((int) (e * 255.0f));
            canvas.drawPath(this.L, paint);
            canvas.restore();
            float e2 = this.O.e(d > 0.5d);
            canvas.save();
            canvas.translate((1.0f - e2) * (-cn.O(0.66f)), 0.0f);
            Paint paint2 = this.x;
            paint2.setAlpha((int) (e2 * 255.0f));
            canvas.drawPath(this.M, paint2);
            canvas.restore();
        } else {
            int M = cn.M(12.33f);
            int i = -cn.M(1.0f);
            int c = (this.S - ((int) jpVar.c())) - cn.M(6.0f);
            int M2 = this.T - cn.M(1.0f);
            jp jpVar2 = this.H;
            jpVar2.setBounds(M, i, c, M2);
            jpVar2.draw(canvas);
            jpVar.setBounds(this.S - cn.M(111.0f), -cn.M(1.0f), this.S - cn.M(11.0f), this.T - cn.M(1.0f));
            jpVar.draw(canvas);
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
            float z2 = f - f2 != 0.0f ? rl4.z(f, f2, this.d, f2) : 0.0f;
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
            float z3 = f3 - f4 != 0.0f ? rl4.z(f3, f4, i, f4) : 0.0f;
            if (z) {
                if ((z3 <= f4 && z2 > z3) || (z3 >= f3 && z2 < z3)) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                } else if (Math.floor(z2 * 5.0f) != Math.floor(5.0f * z3)) {
                    cn.b4(this);
                }
            }
            d(z3);
            kyc kycVar = this.h;
            if (kycVar != null) {
                kycVar.a(Float.valueOf(z3));
            }
        }
        this.P = x;
        return true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        this.R = cn.M(12.0f);
        float M2 = cn.M(16.0f);
        TextPaint textPaint = this.U;
        textPaint.setTextSize(M2);
        this.y.w(cn.M(15.0f));
        int i3 = this.V;
        byte b = this.a;
        if (i3 > 0) {
            this.S = i3;
            M = cn.M(48.0f);
            this.T = M;
        } else if (b == 0) {
            this.S = (int) Math.min(textPaint.measureText(xo6.M0(2131744170, null)) + cn.M(88.0f), View.MeasureSpec.getSize(i));
            M = cn.M(48.0f);
            this.T = M;
        } else {
            this.S = cn.M(190.0f);
            M = cn.M(44.0f);
            this.T = M;
        }
        setMeasuredDimension(this.S, M);
        if (b == 0) {
            float M3 = cn.M(25.0f);
            float f = this.T / 2.0f;
            this.r.setPathEffect(new CornerPathEffect(cn.O(1.33f)));
            this.J.rewind();
            this.J.moveTo(M3 - cn.O(8.66f), f - cn.O(2.9f));
            this.J.lineTo(M3 - cn.O(3.0f), f - cn.O(2.9f));
            this.J.lineTo(M3 - cn.O(3.0f), cn.O(2.9f) + f);
            this.J.lineTo(M3 - cn.O(8.66f), cn.O(2.9f) + f);
            this.J.close();
            this.s.setPathEffect(new CornerPathEffect(cn.O(2.66f)));
            this.K.rewind();
            this.K.moveTo(M3 - cn.O(7.5f), f);
            this.K.lineTo(M3, f - cn.O(7.33f));
            this.K.lineTo(M3, cn.O(7.33f) + f);
            this.K.close();
            this.L.rewind();
            RectF rectF = cn.P;
            rectF.set((M3 - cn.O(0.33f)) - cn.M(4.33f), f - cn.M(4.33f), (M3 - cn.O(0.33f)) + cn.M(4.33f), cn.M(4.33f) + f);
            this.L.arcTo(rectF, -60.0f, 120.0f);
            this.L.close();
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = this.x;
            paint.setStyle(style);
            paint.setStrokeWidth(cn.M(2.0f));
            this.M.rewind();
            rectF.set((M3 - cn.O(0.33f)) - cn.M(8.0f), f - cn.M(8.0f), (M3 - cn.O(0.33f)) + cn.M(8.0f), f + cn.M(8.0f));
            this.M.arcTo(rectF, -70.0f, 140.0f);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.y || drawable == this.H || super.verifyDrawable(drawable);
    }
}
