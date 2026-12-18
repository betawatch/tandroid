// default package

import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.ColorMatrix;
import android.graphics.ColorMatrixColorFilter;
import android.graphics.Paint;
import android.os.SystemClock;
import android.view.View;
import android.view.animation.LinearInterpolator;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.ui.Components.ChatActivityEnterView;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class i12 extends View {
    public bi9 H;
    public final float[] I;
    public boolean J;
    public ValueAnimator K;
    public long L;
    public final Paint M;
    public long N;
    public final /* synthetic */ ChatActivityEnterView O;
    public float a;
    public boolean b;
    public boolean c;
    public final bi9 d;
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
    public i12(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.O = chatActivityEnterView;
        this.h = -1L;
        this.I = new float[3];
        this.L = -1L;
        this.M = new Paint(1);
        bi9 bi9Var = new bi9(R.raw.chat_audio_record_delete_2, cm.M(28.0f), cm.M(28.0f), false, null);
        this.d = bi9Var;
        bi9Var.q0 = true;
        h();
    }

    public static float a(long j) {
        return (((float) Math.cos(((j % 1300) / 1300.0f) * 3.141592653589793d * 2.0d)) * 0.5f) + 0.5f;
    }

    public final void b() {
        this.c = true;
        this.N = SystemClock.uptimeMillis();
        bi9 bi9Var = this.d;
        bi9Var.P(true, 0.0f);
        if (this.b) {
            bi9Var.start();
        }
    }

    public final void c() {
        f();
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator ofFloat = ValueAnimator.ofFloat(0.0f, 900.0f);
        this.K = ofFloat;
        ofFloat.setDuration(900L);
        this.K.setInterpolator(new LinearInterpolator());
        this.K.addUpdateListener(new h12(this, (byte) 0));
        this.K.start();
    }

    public final void d() {
        ChatActivityEnterView chatActivityEnterView = this.O;
        chatActivityEnterView.o4.setColor(chatActivityEnterView.L0(j6c.Uf));
        this.a = 1.0f;
        System.currentTimeMillis();
        this.L = -1L;
        this.h = -1L;
        this.c = false;
        this.d.stop();
        this.n = false;
        this.y = 0.0f;
        this.x = 0.0f;
        this.w = 0.0f;
        ValueAnimator valueAnimator = this.K;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        invalidate();
    }

    public final void e(boolean z) {
        if (this.J == z) {
            return;
        }
        this.J = z;
        if (z) {
            i();
        }
        invalidate();
    }

    public final void f() {
        float f;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.c || this.e) {
            f = 1.0f;
        } else if (this.f) {
            f = this.a;
        } else {
            long j = this.L;
            if (j < 0) {
                j = uptimeMillis;
            }
            f = a(uptimeMillis - j);
        }
        this.s = cm.U1(0.85f, 1.0f, f) * cm.M(5.0f);
        this.n = true;
        if (this.J) {
            uptimeMillis -= 240;
        }
        this.r = uptimeMillis;
        this.y = 0.0f;
        this.x = 0.0f;
        this.w = 0.0f;
        this.c = false;
        this.d.stop();
        i().P(true, 0.0f);
        invalidate();
    }

    public final float g() {
        float i = (1.0f - Utilities.i(this.x / 0.8f, 1.0f, 0.0f)) * this.w;
        return cyb.B(i, 2.0f, 3.0f, 12.0f * i * i);
    }

    public final void h() {
        int i = j6c.Uf;
        float f = ChatActivityEnterView.j9;
        ChatActivityEnterView chatActivityEnterView = this.O;
        int L0 = chatActivityEnterView.L0(i);
        int L02 = chatActivityEnterView.L0(j6c.De);
        int L03 = chatActivityEnterView.L0(j6c.Pf);
        chatActivityEnterView.o4.setColor(L0);
        bi9 bi9Var = this.d;
        bi9Var.d0 = true;
        bi9Var.M(L03, "Cup Red");
        bi9Var.M(L03, "Box Red");
        bi9Var.M(L03, "Cup Grey");
        bi9Var.M(L03, "Box Grey");
        bi9Var.M(L03, "Box_Grey 2");
        bi9Var.M(L03, "Line 1");
        bi9Var.M(L03, "Line 2");
        bi9Var.M(L03, "Line 3");
        bi9Var.M(L02, "Line 1 Dup");
        bi9Var.M(L02, "Line 2 Dup");
        bi9Var.M(L02, "Line 3 Dup");
        bi9Var.j();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        bi9Var.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final bi9 i() {
        if (this.H == null) {
            bi9 bi9Var = new bi9(R.raw.chat_audio_record_delete_outline, cm.M(28.0f), cm.M(28.0f), false, null);
            this.H = bi9Var;
            bi9Var.F(true);
            this.H.q0 = false;
            int i = j6c.Pf;
            float f = ChatActivityEnterView.j9;
            int L0 = this.O.L0(i);
            bi9 bi9Var2 = this.H;
            bi9Var2.d0 = true;
            bi9Var2.M(L0, "Cup Grey");
            this.H.M(L0, "Box_Grey 2");
            this.H.M(L0, "Box Grey");
            this.H.j();
            this.H.N(this);
            this.H.P(true, 0.0f);
        }
        return this.H;
    }

    @Override // android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.b = true;
        boolean z = this.c;
        bi9 bi9Var = this.d;
        if (z) {
            bi9Var.start();
        }
        bi9Var.N(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = false;
        bi9 bi9Var = this.d;
        bi9Var.stop();
        bi9Var.N(null);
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
        ChatActivityEnterView chatActivityEnterView = this.O;
        Paint paint = chatActivityEnterView.o4;
        if (this.n) {
            float min = Math.min(1.0f, (SystemClock.uptimeMillis() - this.r) / 240.0f);
            float f3 = this.y;
            float f4 = ChatActivityEnterView.j9;
            float interpolation = i83.i.getInterpolation(Utilities.i(f3 / 0.6f, 1.0f, 0.0f));
            float s3 = 1.0f - ChatActivityEnterView.s3(0.05f, 0.55f, f3);
            float[] fArr = this.I;
            fArr[0] = s3;
            fArr[1] = cm.U1(1.0f, 0.55f, interpolation);
            fArr[2] = interpolation * 20.0f;
            float measuredWidth = getMeasuredWidth() / 2.0f;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            bi9 i = i();
            float f5 = this.x;
            i.P(true, (f5 > 0.0f ? (Math.min(1.0f, f5) * 14.0f) + 30.0f : this.w * 8.0f) / 52.0f);
            i.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            canvas.save();
            float f6 = fArr[1];
            canvas.scale(f6, f6, measuredWidth, measuredHeight);
            canvas.rotate(fArr[2], measuredWidth, measuredHeight);
            canvas.rotate(g(), measuredWidth, cm.M(12.0f) + measuredHeight);
            float min2 = Math.min(1.0f, 1.8f * min);
            float s32 = 1.0f - ChatActivityEnterView.s3(0.25f, 0.85f, min);
            float interpolation2 = i83.g.getInterpolation(min);
            if (s32 > 0.0f) {
                c = 0;
                paint.setColor(lq2.f(min2, chatActivityEnterView.L0(j6c.Uf), chatActivityEnterView.L0(j6c.Pf)));
                paint.setAlpha((int) (s32 * 255.0f * fArr[0]));
                canvas.drawCircle(measuredWidth, (cm.M(2.0f) * interpolation2) + measuredHeight, cm.U1(this.s, cm.M(1.5f), interpolation2), paint);
            } else {
                c = 0;
            }
            float s33 = ChatActivityEnterView.s3(0.05f, 0.6f, min) * fArr[c];
            if (s33 > 0.0f && i.q()) {
                float i2 = Utilities.i(min, 1.0f, 0.0f) - 1.0f;
                float U1 = cm.U1(0.45f, 1.0f, y40.y(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
                canvas.save();
                canvas.scale(U1, U1, measuredWidth, measuredHeight + cm.M(2.0f));
                i.setAlpha((int) (s33 * 255.0f));
                i.draw(canvas);
                canvas.restore();
            }
            canvas.restore();
            if (min < 1.0f || !i.q()) {
                invalidate();
                return;
            }
            return;
        }
        if (this.J) {
            bi9 i3 = i();
            i3.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            i3.setAlpha(v18.d4);
            i3.draw(canvas);
            return;
        }
        if (!this.f) {
            long uptimeMillis = SystemClock.uptimeMillis();
            boolean z = this.e;
            if (!z) {
                j = this.L;
            }
            this.L = uptimeMillis;
            j = uptimeMillis;
            this.a = (z || this.c) ? 1.0f : a(uptimeMillis - j);
        }
        if (this.c) {
            f = 1.0f;
            f2 = Math.min(1.0f, (SystemClock.uptimeMillis() - this.N) / 160.0f);
        } else {
            f = 1.0f;
            f2 = 0.0f;
        }
        boolean z2 = this.c;
        bi9 bi9Var = this.d;
        if (z2) {
            bi9Var.setAlpha((int) (f2 * 255.0f));
            bi9Var.draw(canvas);
            if (f2 < f) {
                invalidate();
            }
        }
        if (!this.c || f2 < f || !bi9Var.q()) {
            boolean z3 = this.c;
            float f7 = z3 ? 1.0f : this.a;
            float f8 = (z3 && bi9Var.q()) ? 1.0f - f2 : 1.0f;
            if (f8 <= 0.0f) {
                if (this.f) {
                    return;
                }
                invalidate();
                return;
            }
            canvas.save();
            float U12 = cm.U1(0.4f, 1.0f, f8);
            canvas.scale(U12, U12, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            float measuredWidth2 = getMeasuredWidth() / 2.0f;
            float measuredHeight2 = getMeasuredHeight() / 2.0f;
            float U13 = cm.U1(0.85f, 1.0f, f7) * cm.M(5.0f);
            if (this.c) {
                paint.setColor(lq2.f(Math.min(1.0f, f2 * 2.5f), chatActivityEnterView.L0(j6c.Uf), chatActivityEnterView.L0(j6c.Pf)));
            }
            int color = paint.getColor();
            Paint paint2 = this.M;
            paint2.setColor(color);
            paint2.setAlpha((int) (40.8f * f7 * f8));
            canvas.drawCircle(measuredWidth2, measuredHeight2, cm.U1(1.35f, 1.75f, f7) * U13, paint2);
            paint.setAlpha((int) (cm.U1(0.6f, 1.0f, f7) * 255.0f * f8));
            canvas.drawCircle(measuredWidth2, measuredHeight2, U13, paint);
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
