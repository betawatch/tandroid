// default package

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import android.view.animation.DecelerateInterpolator;
import java.io.File;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class ua8 extends on9 implements ax3 {
    public static final Paint L;
    public static final Paint M;
    public static final TextPaint N;
    public static final TextPaint O;
    public static final TextPaint P;
    public static final TextPaint Q;
    public static final TextPaint R;
    public static final TextPaint S;
    public static final DecelerateInterpolator T;
    public String H;
    public String I;
    public String J;
    public String K;
    public long a;
    public float b;
    public float c;
    public long d;
    public float e;
    public float f;
    public boolean h;
    public View n;
    public vh7 r;
    public int s;
    public boolean w;
    public boolean x;
    public Drawable y;

    static {
        Paint paint = new Paint();
        L = paint;
        Paint paint2 = new Paint(1);
        M = paint2;
        TextPaint textPaint = new TextPaint(1);
        N = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        O = textPaint2;
        TextPaint textPaint3 = new TextPaint(1);
        P = textPaint3;
        TextPaint textPaint4 = new TextPaint(1);
        Q = textPaint4;
        TextPaint textPaint5 = new TextPaint(1);
        R = textPaint5;
        TextPaint textPaint6 = new TextPaint(1);
        S = textPaint6;
        T = new DecelerateInterpolator();
        paint2.setStrokeCap(Paint.Cap.ROUND);
        paint.setColor(-14209998);
        textPaint.setColor(-1);
        textPaint2.setColor(-1);
        textPaint3.setColor(-10327179);
        textPaint4.setColor(-10327179);
        textPaint5.setColor(-1);
        textPaint6.setColor(-1);
        textPaint.setTypeface(an.o());
        textPaint2.setTypeface(an.o());
        textPaint4.setTypeface(an.o());
        textPaint5.setTypeface(an.o());
        textPaint6.setTypeface(an.o());
    }

    @Override // ax3
    public final void F(boolean z) {
        a();
    }

    @Override // ax3
    public final void S(String str) {
        b(true, 1.0f);
        a();
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x004a  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a() {
        String t;
        vh7 vh7Var = this.r;
        if (vh7Var != null) {
            TLRPC.Message message = vh7Var.k;
            if (message.media != null) {
                if (TextUtils.isEmpty(message.attachPath) || !new File(this.r.k.attachPath).exists()) {
                    hk4.I(mfe.w0);
                    if (!hk4.P(this.r.k, false, true).exists()) {
                        t = hk4.t(null, this.r.I0());
                        this.x = false;
                        if (t != null) {
                            this.h = false;
                            this.w = false;
                            this.x = true;
                            cx3.q(this.r.K1).v(this);
                        } else {
                            cx3.q(this.r.K1).a(t, null, this);
                            boolean V = hk4.I(this.r.K1).V(t);
                            this.w = V;
                            if (V) {
                                this.h = true;
                                Float s = nz5.z().s(t);
                                if (s == null) {
                                    s = Float.valueOf(0.0f);
                                }
                                b(false, s.floatValue());
                            } else {
                                this.h = false;
                            }
                        }
                        this.n.invalidate();
                    }
                }
                t = null;
                this.x = false;
                if (t != null) {
                }
                this.n.invalidate();
            }
        }
        this.w = false;
        this.x = true;
        this.h = false;
        b(false, 0.0f);
        cx3.q(this.r.K1).v(this);
        this.n.invalidate();
    }

    public final void b(boolean z, float f) {
        if (z) {
            this.c = this.e;
        } else {
            this.e = f;
            this.c = f;
        }
        this.K = String.format("%d%%", Integer.valueOf((int) (100.0f * f)));
        if (f != 1.0f) {
            this.f = 1.0f;
        }
        this.b = f;
        this.d = 0L;
        this.a = System.currentTimeMillis();
        this.n.invalidate();
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        String upperCase;
        int M2;
        TextPaint textPaint;
        Rect bounds = getBounds();
        int width = bounds.width();
        int height = bounds.height();
        canvas.save();
        canvas.translate(bounds.left, bounds.top);
        canvas.drawRect(0.0f, 0.0f, width, height, L);
        int E = g19.E(240.0f, height, 2);
        int E2 = g19.E(48.0f, width, 2);
        Drawable drawable = this.y;
        drawable.setBounds(E2, E, an.M(48.0f) + E2, an.M(48.0f) + E);
        drawable.draw(canvas);
        canvas.drawText(this.H, (width - ((int) Math.ceil(r5.measureText(r4)))) / 2, an.M(31.0f) + E, N);
        canvas.drawText(this.I, (width - ((int) Math.ceil(r5.measureText(r4)))) / 2, an.M(96.0f) + E, O);
        canvas.drawText(this.J, (width - ((int) Math.ceil(r5.measureText(r4)))) / 2, an.M(125.0f) + E, P);
        if (this.x) {
            upperCase = qo6.M0(2131747371, null);
            textPaint = S;
            M2 = 0;
        } else {
            upperCase = this.w ? qo6.M0(2131752532, null).toUpperCase() : qo6.M0(2131743707, null);
            M2 = an.M(28.0f);
            textPaint = Q;
        }
        canvas.drawText(upperCase, (width - ((int) Math.ceil(textPaint.measureText(upperCase)))) / 2, de9.v(235.0f, E, M2), textPaint);
        if (this.h) {
            if (this.K != null) {
                canvas.drawText(this.K, (width - ((int) Math.ceil(r5.measureText(r4)))) / 2, an.M(210.0f) + E, R);
            }
            int E3 = g19.E(240.0f, width, 2);
            int M3 = an.M(232.0f) + E;
            Paint paint = M;
            paint.setColor(-10327179);
            paint.setAlpha((int) (this.f * 255.0f));
            float f = M3;
            canvas.drawRect(((int) (an.M(240.0f) * this.e)) + E3, f, an.M(240.0f) + E3, an.M(2.0f) + M3, paint);
            paint.setColor(-1);
            paint.setAlpha((int) (this.f * 255.0f));
            float f2 = E3;
            canvas.drawRect(f2, f, (an.M(240.0f) * this.e) + f2, an.M(2.0f) + M3, paint);
            long currentTimeMillis = System.currentTimeMillis();
            long j = currentTimeMillis - this.a;
            this.a = currentTimeMillis;
            float f3 = this.e;
            if (f3 != 1.0f) {
                float f4 = this.b;
                if (f3 != f4) {
                    float f5 = this.c;
                    float f6 = f4 - f5;
                    if (f6 > 0.0f) {
                        long j2 = this.d + j;
                        this.d = j2;
                        if (j2 >= 300) {
                            this.e = f4;
                            this.c = f4;
                            this.d = 0L;
                        } else {
                            this.e = (T.getInterpolation(j2 / 300.0f) * f6) + f5;
                        }
                    }
                    this.n.invalidate();
                }
            }
            float f7 = this.e;
            if (f7 >= 1.0f && f7 == 1.0f) {
                float f8 = this.f;
                if (f8 != 0.0f) {
                    float f9 = f8 - (j / 200.0f);
                    this.f = f9;
                    if (f9 <= 0.0f) {
                        this.f = 0.0f;
                    }
                    this.n.invalidate();
                }
            }
        }
        canvas.restore();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicHeight() {
        return this.n.getMeasuredHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getIntrinsicWidth() {
        return this.n.getMeasuredWidth();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumHeight() {
        return this.n.getMeasuredHeight();
    }

    @Override // android.graphics.drawable.Drawable
    public final int getMinimumWidth() {
        return this.n.getMeasuredWidth();
    }

    @Override // ax3
    public final int getObserverTag() {
        return this.s;
    }

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // ax3
    public final void i(long j, long j2) {
        if (!this.h) {
            a();
        }
        b(true, Math.min(1.0f, j / j2));
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
        Drawable drawable = this.y;
        if (drawable != null) {
            drawable.setAlpha(i);
        }
        L.setAlpha(i);
        N.setAlpha(i);
        O.setAlpha(i);
        P.setAlpha(i);
        Q.setAlpha(i);
        R.setAlpha(i);
        S.setAlpha(i);
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // ax3
    public final void n(long j, long j2) {
    }
}
