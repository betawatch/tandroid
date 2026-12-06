// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public final class g02 extends View {
    public d99 E;
    public final float[] F;
    public boolean G;
    public long H;
    public final Paint I;
    public long J;
    public final /* synthetic */ ChatActivityEnterView K;
    public float a;
    public boolean b;
    public boolean c;
    public final d99 d;
    public boolean e;
    public boolean f;
    public long h;
    public boolean n;
    public long r;
    public float s;
    public float w;
    public float x;
    public float y;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g02(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.K = chatActivityEnterView;
        this.h = -1L;
        this.F = new float[3];
        this.H = -1L;
        this.I = new Paint(1);
        d99 d99Var = new d99(R.raw.chat_audio_record_delete_2, ul.M(28.0f), ul.M(28.0f), false, null);
        this.d = d99Var;
        d99Var.p0 = true;
        f();
    }

    public static float a(long j) {
        return (((float) Math.cos(((j % 1300) / 1300.0f) * 3.141592653589793d * 2.0d)) * 0.5f) + 0.5f;
    }

    public final void b() {
        this.c = true;
        this.J = SystemClock.uptimeMillis();
        d99 d99Var = this.d;
        d99Var.P(true, 0.0f);
        if (this.b) {
            d99Var.start();
        }
    }

    public final void c() {
        ChatActivityEnterView chatActivityEnterView = this.K;
        chatActivityEnterView.l4.setColor(chatActivityEnterView.I0(svb.ag));
        this.a = 1.0f;
        System.currentTimeMillis();
        this.H = -1L;
        this.h = -1L;
        this.c = false;
        this.d.stop();
        this.n = false;
        this.y = 0.0f;
        this.x = 0.0f;
        this.w = 0.0f;
        invalidate();
    }

    public final void d(boolean z) {
        if (this.G == z) {
            return;
        }
        this.G = z;
        if (z) {
            g();
        }
        invalidate();
    }

    public final float e() {
        float i = (1.0f - Utilities.i(this.x / 0.8f, 1.0f, 0.0f)) * this.w;
        return pvb.B(i, 2.0f, 3.0f, 12.0f * i * i);
    }

    public final void f() {
        int i = svb.ag;
        int i2 = ChatActivityEnterView.W7;
        ChatActivityEnterView chatActivityEnterView = this.K;
        int I0 = chatActivityEnterView.I0(i);
        int I02 = chatActivityEnterView.I0(svb.Je);
        int I03 = chatActivityEnterView.I0(svb.Vf);
        chatActivityEnterView.l4.setColor(I0);
        d99 d99Var = this.d;
        d99Var.a0 = true;
        d99Var.M(I03, "Cup Red");
        d99Var.M(I03, "Box Red");
        d99Var.M(I03, "Cup Grey");
        d99Var.M(I03, "Box Grey");
        d99Var.M(I03, "Box_Grey 2");
        d99Var.M(I03, "Line 1");
        d99Var.M(I03, "Line 2");
        d99Var.M(I03, "Line 3");
        d99Var.M(I02, "Line 1 Dup");
        d99Var.M(I02, "Line 2 Dup");
        d99Var.M(I02, "Line 3 Dup");
        d99Var.j();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        d99Var.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final d99 g() {
        if (this.E == null) {
            d99 d99Var = new d99(R.raw.chat_audio_record_delete_outline, ul.M(28.0f), ul.M(28.0f), false, null);
            this.E = d99Var;
            d99Var.F(true);
            this.E.p0 = false;
            int i = svb.Vf;
            int i2 = ChatActivityEnterView.W7;
            int I0 = this.K.I0(i);
            d99 d99Var2 = this.E;
            d99Var2.a0 = true;
            d99Var2.M(I0, "Cup Grey");
            this.E.M(I0, "Box_Grey 2");
            this.E.M(I0, "Box Grey");
            this.E.j();
            this.E.N(this);
            this.E.P(true, 0.0f);
        }
        return this.E;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b = true;
        boolean z = this.c;
        d99 d99Var = this.d;
        if (z) {
            d99Var.start();
        }
        d99Var.N(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = false;
        d99 d99Var = this.d;
        d99Var.stop();
        d99Var.N(null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:33:0x0198, code lost:
    
        if (r9 < 0) goto L33;
     */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onDraw(Canvas canvas) {
        float f;
        float f2;
        long j;
        char c;
        ChatActivityEnterView chatActivityEnterView = this.K;
        Paint paint = chatActivityEnterView.l4;
        if (this.n) {
            float min = Math.min(1.0f, (SystemClock.uptimeMillis() - this.r) / 240.0f);
            float f3 = this.y;
            int i = ChatActivityEnterView.W7;
            float interpolation = n63.i.getInterpolation(Utilities.i(f3 / 0.6f, 1.0f, 0.0f));
            float S2 = 1.0f - ChatActivityEnterView.S2(0.05f, 0.55f, f3);
            float[] fArr = this.F;
            fArr[0] = S2;
            fArr[1] = ul.T1(1.0f, 0.55f, interpolation);
            fArr[2] = interpolation * 20.0f;
            float measuredWidth = getMeasuredWidth() / 2.0f;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            d99 g = g();
            float f4 = this.x;
            g.P(true, (f4 > 0.0f ? (Math.min(1.0f, f4) * 14.0f) + 30.0f : this.w * 8.0f) / 52.0f);
            g.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            canvas.save();
            float f5 = fArr[1];
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            canvas.rotate(fArr[2], measuredWidth, measuredHeight);
            canvas.rotate(e(), measuredWidth, ul.M(12.0f) + measuredHeight);
            float min2 = Math.min(1.0f, 1.8f * min);
            float S22 = 1.0f - ChatActivityEnterView.S2(0.25f, 0.85f, min);
            float interpolation2 = n63.g.getInterpolation(min);
            if (S22 > 0.0f) {
                c = 0;
                paint.setColor(qo2.f(min2, chatActivityEnterView.I0(svb.ag), chatActivityEnterView.I0(svb.Vf)));
                paint.setAlpha((int) (S22 * 255.0f * fArr[0]));
                canvas.drawCircle(measuredWidth, (ul.M(2.0f) * interpolation2) + measuredHeight, ul.T1(this.s, ul.M(1.5f), interpolation2), paint);
            } else {
                c = 0;
            }
            float S23 = ChatActivityEnterView.S2(0.05f, 0.6f, min) * fArr[c];
            if (S23 > 0.0f && g.q()) {
                float i2 = Utilities.i(min, 1.0f, 0.0f) - 1.0f;
                float T1 = ul.T1(0.45f, 1.0f, f10.x(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
                canvas.save();
                canvas.scale(T1, T1, measuredWidth, measuredHeight + ul.M(2.0f));
                g.setAlpha((int) (S23 * 255.0f));
                g.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            if (min < 1.0f || !g.q()) {
                invalidate();
                return;
            }
            return;
        }
        if (this.G) {
            d99 g2 = g();
            g2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            g2.setAlpha(yt7.d4);
            g2.draw(canvas);
            return;
        }
        if (!this.f) {
            long uptimeMillis = SystemClock.uptimeMillis();
            boolean z = this.e;
            if (!z) {
                j = this.H;
            }
            this.H = uptimeMillis;
            j = uptimeMillis;
            this.a = (z || this.c) ? 1.0f : a(uptimeMillis - j);
        }
        if (this.c) {
            f = 1.0f;
            f2 = Math.min(1.0f, (SystemClock.uptimeMillis() - this.J) / 160.0f);
        } else {
            f = 1.0f;
            f2 = 0.0f;
        }
        boolean z2 = this.c;
        d99 d99Var = this.d;
        if (z2) {
            d99Var.setAlpha((int) (f2 * 255.0f));
            d99Var.draw(canvas);
            if (f2 < f) {
                invalidate();
            }
        }
        if (!this.c || f2 < f || !d99Var.q()) {
            boolean z3 = this.c;
            float f6 = z3 ? 1.0f : this.a;
            float f7 = (z3 && d99Var.q()) ? 1.0f - f2 : 1.0f;
            if (f7 <= 0.0f) {
                if (this.f) {
                    return;
                }
                invalidate();
                return;
            }
            canvas.save();
            float T12 = ul.T1(0.4f, 1.0f, f7);
            canvas.scale(T12, T12, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            float measuredWidth2 = getMeasuredWidth() / 2.0f;
            float measuredHeight2 = getMeasuredHeight() / 2.0f;
            float T13 = ul.T1(0.85f, 1.0f, f6) * ul.M(5.0f);
            if (this.c) {
                paint.setColor(qo2.f(Math.min(1.0f, f2 * 2.5f), chatActivityEnterView.I0(svb.ag), chatActivityEnterView.I0(svb.Vf)));
            }
            int color = paint.getColor();
            Paint paint2 = this.I;
            paint2.setColor(color);
            paint2.setAlpha((int) (40.8f * f6 * f7));
            canvas.drawCircle(measuredWidth2, measuredHeight2, ul.T1(1.35f, 1.75f, f6) * T13, paint2);
            paint.setAlpha((int) (ul.T1(0.6f, 1.0f, f6) * 255.0f * f7));
            canvas.drawCircle(measuredWidth2, measuredHeight2, T13, paint);
            canvas.restore();
        }
        if (this.f) {
            return;
        }
        invalidate();
    }

    @Override // android.view.View
    public final void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        this.d.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
    }
}
