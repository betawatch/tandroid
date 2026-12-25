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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final class d22 extends View {
    public vi9 H;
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
    public final vi9 d;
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
    public d22(ChatActivityEnterView chatActivityEnterView, Context context) {
        super(context);
        this.O = chatActivityEnterView;
        this.h = -1L;
        this.I = new float[3];
        this.L = -1L;
        this.M = new Paint(1);
        vi9 vi9Var = new vi9(R.raw.chat_audio_record_delete_2, cn.M(28.0f), cn.M(28.0f), false, null);
        this.d = vi9Var;
        vi9Var.q0 = true;
        h();
    }

    public static float a(long j) {
        return (((float) Math.cos(((j % 1300) / 1300.0f) * 3.141592653589793d * 2.0d)) * 0.5f) + 0.5f;
    }

    public final void b() {
        this.c = true;
        this.N = SystemClock.uptimeMillis();
        vi9 vi9Var = this.d;
        vi9Var.P(true, 0.0f);
        if (this.b) {
            vi9Var.start();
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
        this.K.addUpdateListener(new av1(this, (byte) 1));
        this.K.start();
    }

    public final void d() {
        ChatActivityEnterView chatActivityEnterView = this.O;
        chatActivityEnterView.o4.setColor(chatActivityEnterView.M0(d7c.Uf));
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
        this.s = cn.V1(0.85f, 1.0f, f) * cn.M(5.0f);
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
        return bxb.B(i, 2.0f, 3.0f, 12.0f * i * i);
    }

    public final void h() {
        int i = d7c.Uf;
        float f = ChatActivityEnterView.s9;
        ChatActivityEnterView chatActivityEnterView = this.O;
        int M0 = chatActivityEnterView.M0(i);
        int M02 = chatActivityEnterView.M0(d7c.De);
        int M03 = chatActivityEnterView.M0(d7c.Pf);
        chatActivityEnterView.o4.setColor(M0);
        vi9 vi9Var = this.d;
        vi9Var.d0 = true;
        vi9Var.M(M03, "Cup Red");
        vi9Var.M(M03, "Box Red");
        vi9Var.M(M03, "Cup Grey");
        vi9Var.M(M03, "Box Grey");
        vi9Var.M(M03, "Box_Grey 2");
        vi9Var.M(M03, "Line 1");
        vi9Var.M(M03, "Line 2");
        vi9Var.M(M03, "Line 3");
        vi9Var.M(M02, "Line 1 Dup");
        vi9Var.M(M02, "Line 2 Dup");
        vi9Var.M(M02, "Line 3 Dup");
        vi9Var.j();
        ColorMatrix colorMatrix = new ColorMatrix();
        colorMatrix.setSaturation(0.0f);
        vi9Var.setColorFilter(new ColorMatrixColorFilter(colorMatrix));
    }

    public final vi9 i() {
        if (this.H == null) {
            vi9 vi9Var = new vi9(R.raw.chat_audio_record_delete_outline, cn.M(28.0f), cn.M(28.0f), false, null);
            this.H = vi9Var;
            vi9Var.F(true);
            this.H.q0 = false;
            int i = d7c.Pf;
            float f = ChatActivityEnterView.s9;
            int M0 = this.O.M0(i);
            vi9 vi9Var2 = this.H;
            vi9Var2.d0 = true;
            vi9Var2.M(M0, "Cup Grey");
            this.H.M(M0, "Box_Grey 2");
            this.H.M(M0, "Box Grey");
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
        vi9 vi9Var = this.d;
        if (z) {
            vi9Var.start();
        }
        vi9Var.N(this);
    }

    @Override // android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.b = false;
        vi9 vi9Var = this.d;
        vi9Var.stop();
        vi9Var.N(null);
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
            float f4 = ChatActivityEnterView.s9;
            float interpolation = k93.i.getInterpolation(Utilities.i(f3 / 0.6f, 1.0f, 0.0f));
            float z3 = 1.0f - ChatActivityEnterView.z3(0.05f, 0.55f, f3);
            float[] fArr = this.I;
            fArr[0] = z3;
            fArr[1] = cn.V1(1.0f, 0.55f, interpolation);
            fArr[2] = interpolation * 20.0f;
            float measuredWidth = getMeasuredWidth() / 2.0f;
            float measuredHeight = getMeasuredHeight() / 2.0f;
            vi9 i = i();
            float f5 = this.x;
            i.P(true, (f5 > 0.0f ? (Math.min(1.0f, f5) * 14.0f) + 30.0f : this.w * 8.0f) / 52.0f);
            i.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            canvas.save();
            float f6 = fArr[1];
            canvas.scale(f6, f6, measuredWidth, measuredHeight);
            canvas.rotate(fArr[2], measuredWidth, measuredHeight);
            canvas.rotate(g(), measuredWidth, cn.M(12.0f) + measuredHeight);
            float min2 = Math.min(1.0f, 1.8f * min);
            float z32 = 1.0f - ChatActivityEnterView.z3(0.25f, 0.85f, min);
            float interpolation2 = k93.g.getInterpolation(min);
            if (z32 > 0.0f) {
                c = 0;
                paint.setColor(mr2.f(min2, chatActivityEnterView.M0(d7c.Uf), chatActivityEnterView.M0(d7c.Pf)));
                paint.setAlpha((int) (z32 * 255.0f * fArr[0]));
                canvas.drawCircle(measuredWidth, (cn.M(2.0f) * interpolation2) + measuredHeight, cn.V1(this.s, cn.M(1.5f), interpolation2), paint);
            } else {
                c = 0;
            }
            float z33 = ChatActivityEnterView.z3(0.05f, 0.6f, min) * fArr[c];
            if (z33 > 0.0f && i.q()) {
                float i2 = Utilities.i(min, 1.0f, 0.0f) - 1.0f;
                float V1 = cn.V1(0.45f, 1.0f, y50.y(i2, 1.1f, i2, (2.1f * i2 * i2 * i2) + 1.0f));
                canvas.save();
                canvas.scale(V1, V1, measuredWidth, measuredHeight + cn.M(2.0f));
                i.setAlpha((int) (z33 * 255.0f));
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
            vi9 i3 = i();
            i3.setBounds(0, 0, getMeasuredWidth(), getMeasuredHeight());
            i3.setAlpha(v28.d4);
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
        vi9 vi9Var = this.d;
        if (z2) {
            vi9Var.setAlpha((int) (f2 * 255.0f));
            vi9Var.draw(canvas);
            if (f2 < f) {
                invalidate();
            }
        }
        if (!this.c || f2 < f || !vi9Var.q()) {
            boolean z4 = this.c;
            float f7 = z4 ? 1.0f : this.a;
            float f8 = (z4 && vi9Var.q()) ? 1.0f - f2 : 1.0f;
            if (f8 <= 0.0f) {
                if (this.f) {
                    return;
                }
                invalidate();
                return;
            }
            canvas.save();
            float V12 = cn.V1(0.4f, 1.0f, f8);
            canvas.scale(V12, V12, getMeasuredWidth() / 2.0f, getMeasuredHeight() / 2.0f);
            float measuredWidth2 = getMeasuredWidth() / 2.0f;
            float measuredHeight2 = getMeasuredHeight() / 2.0f;
            float V13 = cn.V1(0.85f, 1.0f, f7) * cn.M(5.0f);
            if (this.c) {
                paint.setColor(mr2.f(Math.min(1.0f, f2 * 2.5f), chatActivityEnterView.M0(d7c.Uf), chatActivityEnterView.M0(d7c.Pf)));
            }
            int color = paint.getColor();
            Paint paint2 = this.M;
            paint2.setColor(color);
            paint2.setAlpha((int) (40.8f * f7 * f8));
            canvas.drawCircle(measuredWidth2, measuredHeight2, cn.V1(1.35f, 1.75f, f7) * V13, paint2);
            paint.setAlpha((int) (cn.V1(0.6f, 1.0f, f7) * 255.0f * f8));
            canvas.drawCircle(measuredWidth2, measuredHeight2, V13, paint);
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
