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

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final class c02 extends View {
    public l79 E;
    public final float[] F;
    public boolean G;
    public long H;
    public final Paint I;
    public long J;
    public final /* synthetic */ ChatActivityEnterView K;
    public float a;
    public boolean b;
    public boolean c;
    public final l79 d;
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
    public c02(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.K = chatActivityEnterView;
        this.h = -1L;
        this.F = new float[3];
        this.H = -1L;
        this.I = new Paint(1);
        l79 l79Var = new l79(R.raw.chat_audio_record_delete_2, pl.M(28.0f), pl.M(28.0f), false, null);
        this.d = l79Var;
        l79Var.p0 = true;
        f();
    }

    public static float a(long j) {
        return (((float) Math.cos(((j % 1300) / 1300.0f) * 3.141592653589793d * 2.0d)) * 0.5f) + 0.5f;
    }

    public final void b() {
        this.c = true;
        this.J = SystemClock.uptimeMillis();
        l79 l79Var = this.d;
        l79Var.P(true, 0.0f);
        if (this.b) {
            l79Var.start();
        }
    }

    public final void c() {
        ChatActivityEnterView chatActivityEnterView = this.K;
        chatActivityEnterView.l4.setColor(chatActivityEnterView.I0(wtb.ag));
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
        return zzb.z(i, 2.0f, 3.0f, 12.0f * i * i);
    }

    public final void f() {
        int i = wtb.ag;
        int i2 = ChatActivityEnterView.Y7;
        ChatActivityEnterView chatActivityEnterView = this.K;
        int I0 = chatActivityEnterView.I0(i);
        int I02 = chatActivityEnterView.I0(wtb.Je);
        int I03 = chatActivityEnterView.I0(wtb.Vf);
        chatActivityEnterView.l4.setColor(I0);
        l79 l79Var = this.d;
        l79Var.a0 = true;
        l79Var.M(I03, "Cup Red");
        l79Var.M(I03, "Box Red");
        l79Var.M(I03, "Cup Grey");
        l79Var.M(I03, "Box Grey");
        l79Var.M(I03, "Box_Grey 2");
        l79Var.M(I03, "Line 1");
        l79Var.M(I03, "Line 2");
        l79Var.M(I03, "Line 3");
        l79Var.M(I02, "Line 1 Dup");
        l79Var.M(I02, "Line 2 Dup");
        l79Var.M(I02, "Line 3 Dup");
        l79Var.j();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        l79Var.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final l79 g() {
        if (this.E == null) {
            l79 l79Var = new l79(R.raw.chat_audio_record_delete_outline, pl.M(28.0f), pl.M(28.0f), false, null);
            this.E = l79Var;
            l79Var.F(true);
            this.E.p0 = false;
            int i = wtb.Vf;
            int i2 = ChatActivityEnterView.Y7;
            int I0 = this.K.I0(i);
            l79 l79Var2 = this.E;
            l79Var2.a0 = true;
            l79Var2.M(I0, "Cup Grey");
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
        l79 l79Var = this.d;
        if (z) {
            l79Var.start();
        }
        l79Var.N(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = false;
        l79 l79Var = this.d;
        l79Var.stop();
        l79Var.N(null);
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
            int i = ChatActivityEnterView.Y7;
            float interpolation = k63.i.getInterpolation(Utilities.i(f3 / 0.6f, 1.0f, 0.0f));
            float T2 = 1.0f - ChatActivityEnterView.T2(0.05f, 0.55f, f3);
            float[] fArr = this.F;
            fArr[0] = T2;
            fArr[1] = pl.T1(1.0f, 0.55f, interpolation);
            fArr[2] = interpolation * 20.0f;
            float measuredWidth = getMeasuredWidth() / 2.0f;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            l79 g = g();
            float f4 = this.x;
            g.P(true, (f4 > 0.0f ? (Math.min(1.0f, f4) * 14.0f) + 30.0f : this.w * 8.0f) / 52.0f);
            g.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            canvas.save();
            float f5 = fArr[1];
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            canvas.rotate(fArr[2], measuredWidth, measuredHeight);
            canvas.rotate(e(), measuredWidth, pl.M(12.0f) + measuredHeight);
            float min2 = Math.min(1.0f, 1.8f * min);
            float T22 = 1.0f - ChatActivityEnterView.T2(0.25f, 0.85f, min);
            float interpolation2 = k63.g.getInterpolation(min);
            if (T22 > 0.0f) {
                c = 0;
                paint.setColor(mo2.f(min2, chatActivityEnterView.I0(wtb.ag), chatActivityEnterView.I0(wtb.Vf)));
                paint.setAlpha((int) (T22 * 255.0f * fArr[0]));
                canvas.drawCircle(measuredWidth, (pl.M(2.0f) * interpolation2) + measuredHeight, pl.T1(this.s, pl.M(1.5f), interpolation2), paint);
            } else {
                c = 0;
            }
            float T23 = ChatActivityEnterView.T2(0.05f, 0.6f, min) * fArr[c];
            if (T23 > 0.0f && g.q()) {
                float i2 = Utilities.i(min, 1.0f, 0.0f) - 1.0f;
                float T1 = pl.T1(0.45f, 1.0f, a10.x(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
                canvas.save();
                canvas.scale(T1, T1, measuredWidth, measuredHeight + pl.M(2.0f));
                g.setAlpha((int) (T23 * 255.0f));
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
            l79 g2 = g();
            g2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            g2.setAlpha(es7.d4);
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
        l79 l79Var = this.d;
        if (z2) {
            l79Var.setAlpha((int) (f2 * 255.0f));
            l79Var.draw(canvas);
            if (f2 < f) {
                invalidate();
            }
        }
        if (!this.c || f2 < f || !l79Var.q()) {
            boolean z3 = this.c;
            float f6 = z3 ? 1.0f : this.a;
            float f7 = (z3 && l79Var.q()) ? 1.0f - f2 : 1.0f;
            if (f7 <= 0.0f) {
                if (this.f) {
                    return;
                }
                invalidate();
                return;
            }
            canvas.save();
            float T12 = pl.T1(0.4f, 1.0f, f7);
            canvas.scale(T12, T12, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            float measuredWidth2 = getMeasuredWidth() / 2.0f;
            float measuredHeight2 = getMeasuredHeight() / 2.0f;
            float T13 = pl.T1(0.85f, 1.0f, f6) * pl.M(5.0f);
            if (this.c) {
                paint.setColor(mo2.f(Math.min(1.0f, f2 * 2.5f), chatActivityEnterView.I0(wtb.ag), chatActivityEnterView.I0(wtb.Vf)));
            }
            int color = paint.getColor();
            Paint paint2 = this.I;
            paint2.setColor(color);
            paint2.setAlpha((int) (40.8f * f6 * f7));
            canvas.drawCircle(measuredWidth2, measuredHeight2, pl.T1(1.35f, 1.75f, f6) * T13, paint2);
            paint.setAlpha((int) (pl.T1(0.6f, 1.0f, f6) * 255.0f * f7));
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
