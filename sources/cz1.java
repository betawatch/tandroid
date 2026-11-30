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

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cz1 extends View {
    public p59 E;
    public final float[] F;
    public boolean G;
    public long H;
    public final Paint I;
    public long J;
    public final /* synthetic */ ChatActivityEnterView K;
    public float a;
    public boolean b;
    public boolean c;
    public final p59 d;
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
    public cz1(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.K = chatActivityEnterView;
        this.h = -1L;
        this.F = new float[3];
        this.H = -1L;
        this.I = new Paint(1);
        p59 p59Var = new p59(R.raw.chat_audio_record_delete_2, hl.M(28.0f), hl.M(28.0f), false, null);
        this.d = p59Var;
        p59Var.p0 = true;
        f();
    }

    public static float a(long j) {
        return (((float) Math.cos(((j % 1300) / 1300.0f) * 3.141592653589793d * 2.0d)) * 0.5f) + 0.5f;
    }

    public final void b() {
        this.c = true;
        this.J = SystemClock.uptimeMillis();
        p59 p59Var = this.d;
        p59Var.O(true, 0.0f);
        if (this.b) {
            p59Var.start();
        }
    }

    public final void c() {
        ChatActivityEnterView chatActivityEnterView = this.K;
        chatActivityEnterView.l4.setColor(chatActivityEnterView.J0(xrb.ag));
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
        return irb.B(i, 2.0f, 3.0f, 12.0f * i * i);
    }

    public final void f() {
        int i = xrb.ag;
        int i2 = ChatActivityEnterView.X7;
        ChatActivityEnterView chatActivityEnterView = this.K;
        int J0 = chatActivityEnterView.J0(i);
        int J02 = chatActivityEnterView.J0(xrb.Je);
        int J03 = chatActivityEnterView.J0(xrb.Vf);
        chatActivityEnterView.l4.setColor(J0);
        p59 p59Var = this.d;
        p59Var.a0 = true;
        p59Var.L(J03, "Cup Red");
        p59Var.L(J03, "Box Red");
        p59Var.L(J03, "Cup Grey");
        p59Var.L(J03, "Box Grey");
        p59Var.L(J03, "Box_Grey 2");
        p59Var.L(J03, "Line 1");
        p59Var.L(J03, "Line 2");
        p59Var.L(J03, "Line 3");
        p59Var.L(J02, "Line 1 Dup");
        p59Var.L(J02, "Line 2 Dup");
        p59Var.L(J02, "Line 3 Dup");
        p59Var.j();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        p59Var.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final p59 g() {
        if (this.E == null) {
            p59 p59Var = new p59(R.raw.chat_audio_record_delete_outline, hl.M(28.0f), hl.M(28.0f), false, null);
            this.E = p59Var;
            p59Var.E(true);
            this.E.p0 = false;
            int i = xrb.Vf;
            int i2 = ChatActivityEnterView.X7;
            int J0 = this.K.J0(i);
            p59 p59Var2 = this.E;
            p59Var2.a0 = true;
            p59Var2.L(J0, "Cup Grey");
            this.E.L(J0, "Box_Grey 2");
            this.E.L(J0, "Box Grey");
            this.E.j();
            this.E.M(this);
            this.E.O(true, 0.0f);
        }
        return this.E;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b = true;
        boolean z = this.c;
        p59 p59Var = this.d;
        if (z) {
            p59Var.start();
        }
        p59Var.M(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = false;
        p59 p59Var = this.d;
        p59Var.stop();
        p59Var.M(null);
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
            int i = ChatActivityEnterView.X7;
            float interpolation = v43.i.getInterpolation(Utilities.i(f3 / 0.6f, 1.0f, 0.0f));
            float V2 = 1.0f - ChatActivityEnterView.V2(0.05f, 0.55f, f3);
            float[] fArr = this.F;
            fArr[0] = V2;
            fArr[1] = hl.S1(1.0f, 0.55f, interpolation);
            fArr[2] = interpolation * 20.0f;
            float measuredWidth = getMeasuredWidth() / 2.0f;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            p59 g = g();
            float f4 = this.x;
            g.O(true, (f4 > 0.0f ? (Math.min(1.0f, f4) * 14.0f) + 30.0f : this.w * 8.0f) / 52.0f);
            g.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            canvas.save();
            float f5 = fArr[1];
            canvas.scale(f5, f5, measuredWidth, measuredHeight);
            canvas.rotate(fArr[2], measuredWidth, measuredHeight);
            canvas.rotate(e(), measuredWidth, hl.M(12.0f) + measuredHeight);
            float min2 = Math.min(1.0f, 1.8f * min);
            float V22 = 1.0f - ChatActivityEnterView.V2(0.25f, 0.85f, min);
            float interpolation2 = v43.g.getInterpolation(min);
            if (V22 > 0.0f) {
                c = 0;
                paint.setColor(fn2.f(min2, chatActivityEnterView.J0(xrb.ag), chatActivityEnterView.J0(xrb.Vf)));
                paint.setAlpha((int) (V22 * 255.0f * fArr[0]));
                canvas.drawCircle(measuredWidth, (hl.M(2.0f) * interpolation2) + measuredHeight, hl.S1(this.s, hl.M(1.5f), interpolation2), paint);
            } else {
                c = 0;
            }
            float V23 = ChatActivityEnterView.V2(0.05f, 0.6f, min) * fArr[c];
            if (V23 > 0.0f && g.p()) {
                float i2 = Utilities.i(min, 1.0f, 0.0f) - 1.0f;
                float S1 = hl.S1(0.45f, 1.0f, b00.x(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
                canvas.save();
                canvas.scale(S1, S1, measuredWidth, measuredHeight + hl.M(2.0f));
                g.setAlpha((int) (V23 * 255.0f));
                g.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            if (min < 1.0f || !g.p()) {
                invalidate();
                return;
            }
            return;
        }
        if (this.G) {
            p59 g2 = g();
            g2.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            g2.setAlpha(lq7.d4);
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
        p59 p59Var = this.d;
        if (z2) {
            p59Var.setAlpha((int) (f2 * 255.0f));
            p59Var.draw(canvas);
            if (f2 < f) {
                invalidate();
            }
        }
        if (!this.c || f2 < f || !p59Var.p()) {
            boolean z3 = this.c;
            float f6 = z3 ? 1.0f : this.a;
            float f7 = (z3 && p59Var.p()) ? 1.0f - f2 : 1.0f;
            if (f7 <= 0.0f) {
                if (this.f) {
                    return;
                }
                invalidate();
                return;
            }
            canvas.save();
            float S12 = hl.S1(0.4f, 1.0f, f7);
            canvas.scale(S12, S12, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            float measuredWidth2 = getMeasuredWidth() / 2.0f;
            float measuredHeight2 = getMeasuredHeight() / 2.0f;
            float S13 = hl.S1(0.85f, 1.0f, f6) * hl.M(5.0f);
            if (this.c) {
                paint.setColor(fn2.f(Math.min(1.0f, f2 * 2.5f), chatActivityEnterView.J0(xrb.ag), chatActivityEnterView.J0(xrb.Vf)));
            }
            int color = paint.getColor();
            Paint paint2 = this.I;
            paint2.setColor(color);
            paint2.setAlpha((int) (40.8f * f6 * f7));
            canvas.drawCircle(measuredWidth2, measuredHeight2, hl.S1(1.35f, 1.75f, f6) * S13, paint2);
            paint.setAlpha((int) (hl.S1(0.6f, 1.0f, f6) * 255.0f * f7));
            canvas.drawCircle(measuredWidth2, measuredHeight2, S13, paint);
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
