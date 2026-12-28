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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public class hva extends View {
    public final uo H;
    private final Path I;
    private final Path J;
    private final Path K;
    private final Path L;
    private final Path M;
    public final sn N;
    public final sn O;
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
    public final sn f;
    public d8f h;
    public final Paint n;
    public final Paint r;
    public final Paint s;
    public final Paint w;
    public final Paint x;
    public final uo y;

    /* JADX WARN: Multi-variable type inference failed */
    public hva(Context context, int i) {
        super(context);
        this.b = 0.0f;
        this.c = 1.0f;
        h63 h63Var = h63.h;
        this.f = new sn(this, 0L, 320L, h63Var);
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
        uo uoVar = new uo(false, true, true);
        this.y = uoVar;
        this.I = new Path();
        this.J = new Path();
        this.K = new Path();
        this.L = new Path();
        this.M = new Path();
        this.N = new sn(this, 0L, 350L, h63Var);
        this.O = new sn(this, 0L, 350L, h63Var);
        this.U = new TextPaint(1);
        this.a = i;
        uoVar.x(nm.o());
        uoVar.n(0.3f, 40L, h63Var);
        uoVar.setCallback(this);
        uoVar.u(-1);
        Point point = nm.q;
        uoVar.N = point.x;
        if (i == 0) {
            uoVar.w(nm.M(15.0f));
            this.H = null;
            paint2.setColor(-1);
            paint3.setColor(-1);
            paint4.setColor(-1);
            paint5.setColor(-1);
            paint5.setStyle(Paint.Style.STROKE);
            paint5.setStrokeCap(Paint.Cap.ROUND);
        } else {
            uoVar.w(nm.M(14.0f));
            uoVar.b = 5;
            uo uoVar2 = new uo(false, true, true);
            this.H = uoVar2;
            uoVar2.N = point.x;
            uoVar2.w(nm.M(14.0f));
            uoVar2.x(nm.o());
            uoVar2.n(0.3f, 40L, h63Var);
            uoVar2.setCallback(this);
            uoVar2.u(-1);
            if (i == 1) {
                uoVar2.t(ki6.M0(2131750609, null), true, true);
            } else if (i == 2) {
                uoVar2.t(ki6.M0(2131750610, null), true, true);
            } else if (i == 3) {
                uoVar2.t(ki6.M0(2131742300, null), true, true);
            }
        }
        uoVar.t("", true, true);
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
        uo uoVar = this.y;
        if (!TextUtils.equals(uoVar.i, str)) {
            uoVar.a();
            uoVar.n(0.3f, this.e ? 320L : 40L, h63.h);
            uoVar.t(str, true, true);
        }
        if (this.a == 1) {
            this.n.setColor(ip4.f(f));
        }
        invalidate();
    }

    @Override // android.view.View
    public final void dispatchDraw(Canvas canvas) {
        super.dispatchDraw(canvas);
        canvas.save();
        RectF rectF = nm.P;
        rectF.set(0.0f, 0.0f, this.S, this.T);
        this.I.rewind();
        Path path = this.I;
        float f = this.R;
        path.addRoundRect(rectF, f, f, Path.Direction.CW);
        canvas.clipPath(this.I);
        float f2 = this.e ? this.f.f(false, this.d) : this.d;
        canvas.saveLayerAlpha(0.0f, 0.0f, this.S, this.T, yv7.d4, 31);
        byte b = this.a;
        uo uoVar = this.y;
        if (b == 0) {
            uoVar.setBounds(nm.M(42.0f), -nm.M(1.0f), this.S, this.T - nm.M(1.0f));
            uoVar.draw(canvas);
            canvas.drawPath(this.J, this.r);
            canvas.drawPath(this.K, this.s);
            float f3 = this.c;
            float f4 = this.b;
            float f5 = f3 - f4;
            double d = f5 != 0.0f ? (f5 * this.d) + f4 : 0.0f;
            float e = this.N.e(d > 0.25d);
            canvas.save();
            canvas.translate((1.0f - e) * (-nm.O(0.33f)), 0.0f);
            Paint paint = this.w;
            paint.setAlpha((int) (e * 255.0f));
            canvas.drawPath(this.L, paint);
            canvas.restore();
            float e2 = this.O.e(d > 0.5d);
            canvas.save();
            canvas.translate((1.0f - e2) * (-nm.O(0.66f)), 0.0f);
            Paint paint2 = this.x;
            paint2.setAlpha((int) (e2 * 255.0f));
            canvas.drawPath(this.M, paint2);
            canvas.restore();
        } else {
            int M = nm.M(12.33f);
            int i = -nm.M(1.0f);
            int c = (this.S - ((int) uoVar.c())) - nm.M(6.0f);
            int M2 = this.T - nm.M(1.0f);
            uo uoVar2 = this.H;
            uoVar2.setBounds(M, i, c, M2);
            uoVar2.draw(canvas);
            uoVar.setBounds(this.S - nm.M(111.0f), -nm.M(1.0f), this.S - nm.M(11.0f), this.T - nm.M(1.0f));
            uoVar.draw(canvas);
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
            float z2 = f - f2 != 0.0f ? rh4.z(f, f2, this.d, f2) : 0.0f;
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
            float z3 = f3 - f4 != 0.0f ? rh4.z(f3, f4, i, f4) : 0.0f;
            if (z) {
                if ((z3 <= f4 && z2 > z3) || (z3 >= f3 && z2 < z3)) {
                    try {
                        performHapticFeedback(3, 1);
                    } catch (Exception unused) {
                    }
                } else if (Math.floor(z2 * 5.0f) != Math.floor(5.0f * z3)) {
                    nm.c4(this);
                }
            }
            d(z3);
            d8f d8fVar = this.h;
            if (d8fVar != null) {
                d8fVar.a(Float.valueOf(z3));
            }
        }
        this.P = x;
        return true;
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        int M;
        this.R = nm.M(12.0f);
        float M2 = nm.M(16.0f);
        TextPaint textPaint = this.U;
        textPaint.setTextSize(M2);
        this.y.w(nm.M(15.0f));
        int i3 = this.V;
        byte b = this.a;
        if (i3 > 0) {
            this.S = i3;
            M = nm.M(48.0f);
            this.T = M;
        } else if (b == 0) {
            this.S = (int) Math.min(textPaint.measureText(ki6.M0(2131744173, null)) + nm.M(88.0f), View.MeasureSpec.getSize(i));
            M = nm.M(48.0f);
            this.T = M;
        } else {
            this.S = nm.M(190.0f);
            M = nm.M(44.0f);
            this.T = M;
        }
        setMeasuredDimension(this.S, M);
        if (b == 0) {
            float M3 = nm.M(25.0f);
            float f = this.T / 2.0f;
            this.r.setPathEffect(new CornerPathEffect(nm.O(1.33f)));
            this.J.rewind();
            this.J.moveTo(M3 - nm.O(8.66f), f - nm.O(2.9f));
            this.J.lineTo(M3 - nm.O(3.0f), f - nm.O(2.9f));
            this.J.lineTo(M3 - nm.O(3.0f), nm.O(2.9f) + f);
            this.J.lineTo(M3 - nm.O(8.66f), nm.O(2.9f) + f);
            this.J.close();
            this.s.setPathEffect(new CornerPathEffect(nm.O(2.66f)));
            this.K.rewind();
            this.K.moveTo(M3 - nm.O(7.5f), f);
            this.K.lineTo(M3, f - nm.O(7.33f));
            this.K.lineTo(M3, nm.O(7.33f) + f);
            this.K.close();
            this.L.rewind();
            RectF rectF = nm.P;
            rectF.set((M3 - nm.O(0.33f)) - nm.M(4.33f), f - nm.M(4.33f), (M3 - nm.O(0.33f)) + nm.M(4.33f), nm.M(4.33f) + f);
            this.L.arcTo(rectF, -60.0f, 120.0f);
            this.L.close();
            Paint.Style style = Paint.Style.STROKE;
            Paint paint = this.x;
            paint.setStyle(style);
            paint.setStrokeWidth(nm.M(2.0f));
            this.M.rewind();
            rectF.set((M3 - nm.O(0.33f)) - nm.M(8.0f), f - nm.M(8.0f), (M3 - nm.O(0.33f)) + nm.M(8.0f), f + nm.M(8.0f));
            this.M.arcTo(rectF, -70.0f, 140.0f);
        }
    }

    @Override // android.view.View
    public final boolean verifyDrawable(Drawable drawable) {
        return drawable == this.y || drawable == this.H || super.verifyDrawable(drawable);
    }
}
