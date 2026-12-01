// default package

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.PorterDuffXfermode;
import android.graphics.RectF;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.util.SparseArray;
import android.view.View;
import java.util.ArrayList;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final class de2 implements kr7 {
    public int E;
    public int F;
    public final ImageReceiver G;
    public TLRPC.Chat H;
    public TLRPC.TL_forumTopic I;
    public long J;
    public AnimatorSet K;
    public float L;
    public float M;
    public boolean N;
    public boolean O;
    public float P;
    public long Q;
    public float R;
    public boolean S;
    public float T;
    public final View U;
    public long V;
    public boolean W;
    public boolean X;
    public final boolean Y;
    public no1 Z;
    public int a;
    public long a0;
    public int b;
    public jr1 b0;
    public int c;
    public boolean c0;
    public float d;
    public final hz2 d0;
    public final Paint e;
    public final int[] e0;
    public final TextPaint f;
    public final int f0;
    public final int g0;
    public final TextPaint h;
    public final int h0;
    public final long i0;
    public final long j0;
    public final atb k0;
    public vl l0;
    public pq4 m0;
    public final Paint n;
    public int n0;
    public int o0;
    Path r;
    public StaticLayout s;
    public StaticLayout w;
    public StaticLayout x;
    public int y;

    public de2(int i, View view, long j, int i2, int i3, long j2, atb atbVar) {
        Paint paint = new Paint(1);
        this.e = paint;
        TextPaint textPaint = new TextPaint(1);
        this.f = textPaint;
        TextPaint textPaint2 = new TextPaint(1);
        this.h = textPaint2;
        Paint paint2 = new Paint(1);
        this.n = paint2;
        this.r = new Path();
        this.J = 0L;
        this.c0 = true;
        hz2 hz2Var = new hz2(null, true, null);
        this.d0 = hz2Var;
        this.e0 = new int[3];
        this.U = view;
        this.f0 = i;
        this.j0 = j;
        this.g0 = i2;
        this.h0 = i3;
        this.i0 = j2;
        this.Y = fg7.s1(i).v2(j);
        this.k0 = atbVar;
        this.G = new ImageReceiver(view);
        paint.setStrokeWidth(gl.O(2.8f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        hz2Var.z = 3;
        hz2Var.H = (byte) 1;
        hz2Var.g = true;
        hz2Var.d = d("paintChatActionBackground");
        hz2Var.e = textPaint;
        textPaint.setTextSize(gl.M(13.0f));
        textPaint.setTypeface(gl.o());
        textPaint2.setTextSize(gl.M(14.0f));
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public static TLRPC.Dialog c(long j, int i, int i2, boolean z, int[] iArr) {
        ArrayList W0;
        TLRPC.Dialog c;
        TLRPC.Dialog c2;
        fg7 s1 = fg7.s1(k5.a(dgc.t0).a);
        SparseArray sparseArray = s1.w;
        if (iArr != null) {
            iArr[0] = 0;
            iArr[1] = i;
            iArr[2] = i2;
        }
        if (i2 != 0) {
            lf7 lf7Var = (lf7) s1.J0.get(i2);
            if (lf7Var == null) {
                return null;
            }
            W0 = lf7Var.k;
        } else {
            W0 = s1.W0(i);
        }
        for (int i3 = 0; i3 < W0.size(); i3++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i3);
            TLRPC.Chat M0 = s1.M0(Long.valueOf(-dialog.id));
            if (M0 != null && dialog.id != j && dialog.unread_count > 0 && bh3.x(dialog) && !M0.megagroup && !s1.G2(dialog.id, false) && s1.E1(M0.restriction_reason) == null) {
                return dialog;
            }
        }
        if (!z) {
            return null;
        }
        if (i2 != 0) {
            for (int i4 = 0; i4 < s1.G0.size(); i4++) {
                int i5 = ((lf7) s1.G0.get(i4)).a;
                if (i2 != i5 && (c2 = c(j, i, i5, false, iArr)) != null) {
                    if (iArr != null) {
                        iArr[0] = 1;
                    }
                    return c2;
                }
            }
        }
        for (int i6 = 0; i6 < sparseArray.size(); i6++) {
            int keyAt = sparseArray.keyAt(i6);
            if (i != keyAt && (c = c(j, keyAt, 0, false, iArr)) != null) {
                if (iArr != null) {
                    iArr[0] = 1;
                }
                return c;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:124:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x037a  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x040c  */
    /* JADX WARN: Removed duplicated region for block: B:158:0x04f6  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x016a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x0149  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0138  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0167  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0563  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x056e  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0568  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, jr1 jr1Var, float f, float f2) {
        float f3;
        TextPaint textPaint;
        Paint paint;
        int alpha;
        int alpha2;
        int i;
        int i2;
        TextPaint textPaint2;
        RectF rectF;
        int i3;
        float f4;
        float f5;
        float f6;
        float f7;
        float f8;
        float f9;
        int i4;
        hz2 hz2Var;
        float f10;
        float f11;
        float f12;
        int i5;
        int i6;
        float f13;
        float f14;
        TextPaint textPaint3;
        Paint paint2;
        vl vlVar;
        ImageReceiver imageReceiver;
        float f15;
        float f16;
        RectF rectF2;
        float A;
        int v0;
        TLRPC.TL_forumTopic tL_forumTopic;
        int v02;
        Canvas canvas2 = canvas;
        atb atbVar = this.k0;
        if (this.b0 != jr1Var) {
            this.b0 = jr1Var;
            vl vlVar2 = this.l0;
            if (vlVar2 != null) {
                vlVar2.b(jr1Var);
            }
        }
        hz2 hz2Var2 = this.d0;
        hz2Var2.G = jr1Var;
        RectF rectF3 = hz2Var2.f;
        float M = gl.M(110.0f) * f;
        if (M < gl.M(8.0f)) {
            return;
        }
        float f17 = f < 0.2f ? 5.0f * f * f2 : f2;
        etb.q(0.0f, jr1Var.getMeasuredHeight() - M, this.c, jr1Var.getMeasuredHeight());
        try {
            if (this.m0 != null && (tL_forumTopic = this.I) != null && tL_forumTopic.id == 1 && (v02 = etb.v0(etb.rd, atbVar)) != this.n0) {
                this.n0 = v02;
                this.m0.a(v02);
            }
            if (this.l0 == null || (v0 = etb.v0(etb.Zc, atbVar)) == this.o0) {
                f3 = 0.2f;
            } else {
                this.o0 = v0;
                f3 = 0.2f;
                try {
                    this.l0.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                } catch (Exception e) {
                    e = e;
                    zd4.g(e, true);
                    int v03 = etb.v0(!etb.g1(atbVar) ? etb.Ia : etb.Zc, atbVar);
                    textPaint = this.f;
                    textPaint.setColor(v03);
                    paint = this.e;
                    paint.setColor(v03);
                    this.h.setColor(etb.v0(etb.Me, atbVar));
                    alpha = d("paintChatActionBackground").getAlpha();
                    alpha2 = etb.h2.getAlpha();
                    int alpha3 = textPaint.getAlpha();
                    int alpha4 = paint.getAlpha();
                    etb.h2.setAlpha((int) (alpha2 * f17));
                    int i7 = (int) (alpha * f17);
                    d("paintChatActionBackground").setAlpha(i7);
                    i = (int) (alpha3 * f17);
                    textPaint.setAlpha(i);
                    if (f >= 1.0f) {
                    }
                    i2 = i;
                    textPaint2 = textPaint;
                    rectF = rectF3;
                    i3 = alpha2;
                    boolean z = this.N;
                    if (f != 1.0f) {
                    }
                    f4 = this.c / 2.0f;
                    f5 = this.M * (-gl.M(4.0f));
                    if (!this.S) {
                    }
                    float f18 = f6 / 2.0f;
                    float max = Math.max(0.0f, Math.min(this.d, (f18 - (gl.M(16.0f) * f)) - gl.M(4.0f)));
                    float max2 = (1.0f - this.L) * ((Math.max(0.0f, Math.min(this.d * f, f18 - (gl.M(8.0f) * f))) * 2.0f) - gl.N(16.0f));
                    float M2 = gl.M(56.0f);
                    f7 = this.L;
                    float f19 = max2 + (M2 * f7);
                    if (f7 >= 1.0f) {
                    }
                    float f20 = -f6;
                    float f21 = f6;
                    float M3 = (this.L * (gl.M(56.0f) + f20)) + ((1.0f - this.L) * (-gl.M(8.0f)));
                    RectF rectF4 = gl.P;
                    TextPaint textPaint4 = textPaint2;
                    rectF4.set(f4 - max, f20, f4 + max, M3);
                    if (this.L > 0.0f) {
                    }
                    f8 = 1.0f;
                    if (this.X) {
                    }
                    float A2 = nf4.A(1.0f, f, gl.M(8.0f), f9 + gl.M(24.0f)) - (gl.M(36.0f) * this.L);
                    canvas2.save();
                    rectF4.inset(gl.M(1.0f), gl.M(1.0f));
                    canvas2.clipRect(rectF4);
                    f12 = this.L;
                    if (f12 > 0.0f) {
                    }
                    canvas2.save();
                    float M4 = (gl.M(24.0f) * f) / gl.O(24.0f);
                    canvas2.scale(M4, M4, f4, A2 - gl.M(20.0f));
                    canvas2.translate(f4 - gl.N(12.0f), A2 - gl.M(12.0f));
                    i5 = alpha;
                    i6 = i2;
                    float f22 = f9;
                    f13 = f21;
                    f14 = f5;
                    textPaint3 = textPaint4;
                    canvas2.drawLine(gl.O(12.5f), gl.O(4.0f), gl.O(12.5f), gl.O(22.0f), paint);
                    canvas.drawLine(gl.O(3.5f), gl.O(12.0f), gl.O(12.5f), gl.O(3.5f), paint);
                    canvas2 = canvas;
                    canvas2.drawLine(gl.O(21.5f), gl.O(12.0f), gl.O(12.5f), gl.O(3.5f), paint);
                    canvas2.restore();
                    if (this.S) {
                    }
                    canvas2.restore();
                    if (this.s != null) {
                        d("paintChatActionBackground").setAlpha(i4);
                        textPaint3.setAlpha(i6);
                        float M5 = (((1.0f - this.L) * gl.M(20.0f)) - (gl.M(36.0f) * this.L)) + f14;
                        RectF rectF5 = gl.P;
                        float f23 = (r4 - this.y) / 2.0f;
                        rectF5.set(f23, M5, this.c - f23, this.s.getHeight() + M5);
                        rectF5.inset(-gl.M(8.0f), -gl.M(4.0f));
                        canvas2.drawRoundRect(rectF5, gl.M(15.0f), gl.M(15.0f), d("paintChatActionBackground"));
                        if (atbVar == null ? atbVar.h() : etb.b1()) {
                        }
                        canvas2.save();
                        canvas2.translate((this.c - this.y) / 2.0f, M5);
                        this.s.draw(canvas2);
                        canvas2.restore();
                    }
                    if (!this.S) {
                        float i8 = et2.i((-f13) + gl.M(4.0f), this.L, (1.0f - this.L) * (((-gl.M(8.0f)) - (gl.N(8.0f) * f)) - f10), f14);
                        vlVar = this.l0;
                        if (vlVar != null) {
                        }
                        ImageReceiver imageReceiver2 = this.G;
                        imageReceiver = imageReceiver2;
                        imageReceiver.setAlpha(f11);
                        float f24 = f10 / 2.0f;
                        imageReceiver.q0((int) f24);
                        float f25 = f10;
                        imageReceiver.i0(f4 - f24, i8, f25, f25);
                        if (this.Y) {
                            ((u56) ((co2) imageReceiver.t()).b).i = f;
                        }
                        if (this.L > 0.0f) {
                        }
                        imageReceiver.h(canvas2, null);
                        imageReceiver.setAlpha(1.0f);
                    }
                    d("paintChatActionBackground").setAlpha(i5);
                    etb.h2.setAlpha(i3);
                    textPaint3.setAlpha(alpha3);
                    paint2.setAlpha(alpha4);
                }
            }
        } catch (Exception e2) {
            e = e2;
            f3 = 0.2f;
        }
        int v032 = etb.v0(!etb.g1(atbVar) ? etb.Ia : etb.Zc, atbVar);
        textPaint = this.f;
        textPaint.setColor(v032);
        paint = this.e;
        paint.setColor(v032);
        this.h.setColor(etb.v0(etb.Me, atbVar));
        alpha = d("paintChatActionBackground").getAlpha();
        alpha2 = etb.h2.getAlpha();
        int alpha32 = textPaint.getAlpha();
        int alpha42 = paint.getAlpha();
        etb.h2.setAlpha((int) (alpha2 * f17));
        int i72 = (int) (alpha * f17);
        d("paintChatActionBackground").setAlpha(i72);
        i = (int) (alpha32 * f17);
        textPaint.setAlpha(i);
        if ((f >= 1.0f || this.R >= 1.0f) && (f >= 1.0f || this.R != 1.0f)) {
            i2 = i;
            textPaint2 = textPaint;
            rectF = rectF3;
            i3 = alpha2;
        } else {
            i2 = i;
            textPaint2 = textPaint;
            long currentTimeMillis = System.currentTimeMillis();
            rectF = rectF3;
            i3 = alpha2;
            if (currentTimeMillis - this.Q > 100) {
                try {
                    jr1Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                this.Q = currentTimeMillis;
            }
            this.R = f;
        }
        boolean z2 = this.N;
        if (f != 1.0f) {
            if (!z2) {
                this.N = true;
                this.O = true;
                e(true, jr1Var);
                this.V = System.currentTimeMillis();
            }
        } else if (z2) {
            this.N = false;
            e(false, jr1Var);
        }
        f4 = this.c / 2.0f;
        f5 = this.M * (-gl.M(4.0f));
        f6 = !this.S ? M - f5 : M;
        float f182 = f6 / 2.0f;
        float max3 = Math.max(0.0f, Math.min(this.d, (f182 - (gl.M(16.0f) * f)) - gl.M(4.0f)));
        float max22 = (1.0f - this.L) * ((Math.max(0.0f, Math.min(this.d * f, f182 - (gl.M(8.0f) * f))) * 2.0f) - gl.N(16.0f));
        float M22 = gl.M(56.0f);
        f7 = this.L;
        float f192 = max22 + (M22 * f7);
        if (f7 >= 1.0f || this.S) {
            float f202 = -f6;
            float f212 = f6;
            float M32 = (this.L * (gl.M(56.0f) + f202)) + ((1.0f - this.L) * (-gl.M(8.0f)));
            RectF rectF42 = gl.P;
            TextPaint textPaint42 = textPaint2;
            rectF42.set(f4 - max3, f202, f4 + max3, M32);
            if (this.L > 0.0f || this.S) {
                f8 = 1.0f;
            } else {
                float M6 = gl.M(16.0f) * this.L;
                rectF42.inset(M6, M6);
                f8 = 1.0f - this.L;
            }
            if (this.X) {
                f9 = f202;
                i4 = i72;
                hz2Var = hz2Var2;
                f10 = f192;
                f11 = f17;
                int alpha5 = d("paintChatActionBackground").getAlpha();
                d("paintChatActionBackground").setAlpha((int) (alpha5 * f8));
                float f26 = this.d;
                canvas2.drawRoundRect(rectF42, f26, f26, d("paintChatActionBackground"));
                d("paintChatActionBackground").setAlpha(alpha5);
                if (atbVar != null ? atbVar.h() : etb.b1()) {
                    int alpha6 = etb.h2.getAlpha();
                    etb.h2.setAlpha((int) (alpha6 * f8));
                    float f27 = this.d;
                    canvas2.drawRoundRect(rectF42, f27, f27, etb.h2);
                    etb.h2.setAlpha(alpha6);
                }
            } else {
                this.r.reset();
                float width = rectF42.width() * f3;
                float width2 = rectF42.width() * 0.1f;
                float width3 = rectF42.width() * 0.03f;
                f9 = f202;
                float f28 = width2 / 2.0f;
                float height = rectF42.height() - width2;
                hz2Var = hz2Var2;
                f10 = f192;
                this.r.moveTo(rectF42.right, rectF42.top + width + width2);
                float f29 = -width;
                this.r.rQuadTo(0.0f, f29, f29, f29);
                float f30 = width * 2.0f;
                float f31 = f28 * 2.0f;
                f11 = f17;
                this.r.rLineTo((((-(rectF42.width() - f30)) / 2.0f) + f31) - width3, 0.0f);
                float f32 = -f28;
                float f33 = f32 / 2.0f;
                float f34 = f32 * 2.0f;
                i4 = i72;
                float f35 = (-width2) / 2.0f;
                this.r.rQuadTo(f33, 0.0f, f34, f35);
                this.r.rQuadTo(f33, f35, f34, f35);
                this.r.rLineTo(((-(rectF42.width() - f30)) / 2.0f) + f31 + width3, 0.0f);
                this.r.rQuadTo(f29, 0.0f, f29, width);
                this.r.rLineTo(0.0f, (height + width2) - f30);
                this.r.rQuadTo(0.0f, width, width, width);
                this.r.rLineTo(rectF42.width() - f30, 0.0f);
                this.r.rQuadTo(width, 0.0f, width, f29);
                this.r.rLineTo(0.0f, -(height - f30));
                this.r.close();
                canvas2.drawPath(this.r, d("paintChatActionBackground"));
                if (atbVar != null ? atbVar.h() : etb.b1()) {
                    canvas2.drawPath(this.r, etb.h2);
                }
            }
            float A22 = nf4.A(1.0f, f, gl.M(8.0f), f9 + gl.M(24.0f)) - (gl.M(36.0f) * this.L);
            canvas2.save();
            rectF42.inset(gl.M(1.0f), gl.M(1.0f));
            canvas2.clipRect(rectF42);
            f12 = this.L;
            if (f12 > 0.0f) {
                paint.setAlpha((int) ((1.0f - f12) * 255.0f));
            }
            canvas2.save();
            float M42 = (gl.M(24.0f) * f) / gl.O(24.0f);
            canvas2.scale(M42, M42, f4, A22 - gl.M(20.0f));
            canvas2.translate(f4 - gl.N(12.0f), A22 - gl.M(12.0f));
            i5 = alpha;
            i6 = i2;
            float f222 = f9;
            f13 = f212;
            f14 = f5;
            textPaint3 = textPaint42;
            canvas2.drawLine(gl.O(12.5f), gl.O(4.0f), gl.O(12.5f), gl.O(22.0f), paint);
            canvas.drawLine(gl.O(3.5f), gl.O(12.0f), gl.O(12.5f), gl.O(3.5f), paint);
            canvas2 = canvas;
            canvas2.drawLine(gl.O(21.5f), gl.O(12.0f), gl.O(12.5f), gl.O(3.5f), paint);
            canvas2.restore();
            if (this.S) {
                paint2 = paint;
            } else {
                float i9 = et2.i(f222 - gl.M(2.0f), this.L, (1.0f - this.L) * (((-gl.M(8.0f)) - (gl.N(8.0f) * f)) - f10), f14);
                paint.setAlpha(alpha42);
                canvas2.save();
                canvas2.scale(f, f, f4, gl.M(28.0f) + i9);
                float M7 = i9 + gl.M(28.0f);
                if (this.O) {
                    float f36 = this.P;
                    if (f36 < 1.0f) {
                        f36 += 0.07272727f;
                        this.P = f36;
                        if (f36 > 1.0f) {
                            this.P = 1.0f;
                            f36 = 1.0f;
                        }
                    }
                    float f37 = f36 > 0.5f ? 1.0f : f36 / 0.5f;
                    float f38 = f36 < 0.5f ? 0.0f : (f36 - 0.5f) / 0.5f;
                    canvas2.save();
                    canvas2.clipRect(rectF42);
                    canvas2.translate(f4 - gl.M(24.0f), M7 - gl.M(24.0f));
                    float M8 = gl.M(16.0f);
                    float M9 = gl.M(26.0f);
                    float M10 = gl.M(22.0f);
                    float M11 = gl.M(32.0f);
                    float M12 = gl.M(32.0f);
                    float M13 = gl.M(20.0f);
                    float f39 = 1.0f - f37;
                    canvas.drawLine(M8, M9, (M10 * f37) + (M8 * f39), (f37 * M11) + (f39 * M9), paint);
                    if (f38 > 0.0f) {
                        float f40 = 1.0f - f38;
                        float f41 = (M12 * f38) + (M10 * f40);
                        float f42 = (M13 * f38) + (f40 * M11);
                        canvas2 = canvas;
                        canvas2.drawLine(M10, M11, f41, f42, paint);
                    } else {
                        canvas2 = canvas;
                    }
                    paint2 = paint;
                    canvas2.restore();
                } else {
                    paint2 = paint;
                }
                canvas2.restore();
            }
            canvas2.restore();
        } else {
            i5 = alpha;
            i4 = i72;
            hz2Var = hz2Var2;
            f10 = f192;
            f11 = f17;
            textPaint3 = textPaint2;
            i6 = i2;
            f14 = f5;
            f13 = f6;
            paint2 = paint;
        }
        if (this.s != null && this.L > 0.0f) {
            d("paintChatActionBackground").setAlpha(i4);
            textPaint3.setAlpha(i6);
            float M52 = (((1.0f - this.L) * gl.M(20.0f)) - (gl.M(36.0f) * this.L)) + f14;
            RectF rectF52 = gl.P;
            float f232 = (r4 - this.y) / 2.0f;
            rectF52.set(f232, M52, this.c - f232, this.s.getHeight() + M52);
            rectF52.inset(-gl.M(8.0f), -gl.M(4.0f));
            canvas2.drawRoundRect(rectF52, gl.M(15.0f), gl.M(15.0f), d("paintChatActionBackground"));
            if (atbVar == null ? atbVar.h() : etb.b1()) {
                canvas2.drawRoundRect(rectF52, gl.M(15.0f), gl.M(15.0f), etb.h2);
            }
            canvas2.save();
            canvas2.translate((this.c - this.y) / 2.0f, M52);
            this.s.draw(canvas2);
            canvas2.restore();
        }
        if (!this.S && f10 > 0.0f) {
            float i82 = et2.i((-f13) + gl.M(4.0f), this.L, (1.0f - this.L) * (((-gl.M(8.0f)) - (gl.N(8.0f) * f)) - f10), f14);
            vlVar = this.l0;
            if (vlVar != null || (imageReceiver2 = vlVar.k) == null) {
                ImageReceiver imageReceiver22 = this.G;
            }
            imageReceiver = imageReceiver22;
            imageReceiver.setAlpha(f11);
            float f242 = f10 / 2.0f;
            imageReceiver.q0((int) f242);
            float f252 = f10;
            imageReceiver.i0(f4 - f242, i82, f252, f252);
            if (this.Y && imageReceiver.t() != null && (imageReceiver.t() instanceof co2) && (((co2) imageReceiver.t()).b instanceof u56)) {
                ((u56) ((co2) imageReceiver.t()).b).i = f;
            }
            if (this.L > 0.0f || !this.c0) {
                imageReceiver.h(canvas2, null);
            } else {
                float f43 = imageReceiver.L0;
                float f44 = imageReceiver.M0;
                canvas2.saveLayerAlpha(f43, f44, imageReceiver.N0 + f43, imageReceiver.O0 + f44, or7.d4, 31);
                imageReceiver.h(canvas2, null);
                float f45 = this.L;
                hz2 hz2Var3 = hz2Var;
                hz2Var3.e(hz2Var3.s);
                canvas2.scale(f45, f45, (hz2Var3.s / 2.0f) + hz2Var3.A + gl.M(12.0f) + f4, (i82 - gl.M(6.0f)) + gl.M(14.0f));
                canvas2.translate(gl.M(12.0f) + f4, i82 - gl.M(6.0f));
                float f46 = hz2Var3.l;
                if (f46 != 1.0f) {
                    int i10 = hz2Var3.c;
                    f15 = 6.0f;
                    if (i10 == 0 || i10 == 1) {
                        f16 = 14.0f;
                        rectF2 = rectF;
                        hz2Var3.e(hz2Var3.s);
                        float M14 = (hz2Var3.x - gl.M(23.0f)) / 2.0f;
                        float f47 = hz2Var3.B;
                        rectF2.set(f47, M14, hz2Var3.s + f47 + gl.M(11.0f), gl.M(23.0f) + M14);
                    } else {
                        float f48 = f46 * 2.0f;
                        if (f48 > 1.0f) {
                            f48 = 1.0f;
                        }
                        float M15 = (hz2Var3.x - gl.M(23.0f)) / 2.0f;
                        int i11 = hz2Var3.s;
                        int i12 = hz2Var3.r;
                        if (i11 == i12) {
                            A = i11;
                            f16 = 14.0f;
                        } else {
                            f16 = 14.0f;
                            A = nf4.A(1.0f, f48, i12, i11 * f48);
                        }
                        hz2Var3.e(A);
                        float f49 = hz2Var3.B;
                        rectF2 = rectF;
                        rectF2.set(f49, M15, A + f49 + gl.M(11.0f), gl.M(23.0f) + M15);
                    }
                } else {
                    f15 = 6.0f;
                    f16 = 14.0f;
                    rectF2 = rectF;
                    hz2Var3.e(hz2Var3.s);
                    float M16 = (hz2Var3.x - gl.M(23.0f)) / 2.0f;
                    float f50 = hz2Var3.B;
                    rectF2.set(f50, M16, hz2Var3.s + f50 + gl.M(11.0f), gl.M(23.0f) + M16);
                }
                rectF2.inset(-gl.M(2.0f), -gl.M(2.0f));
                canvas2.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.n);
                canvas2.restore();
                canvas2.save();
                float f51 = this.L;
                hz2Var3.e(hz2Var3.s);
                canvas2.scale(f51, f51, (hz2Var3.s / 2.0f) + hz2Var3.A + gl.M(12.0f) + f4, (i82 - gl.M(f15)) + gl.M(f16));
                canvas2.translate(f4 + gl.M(12.0f), i82 - gl.M(f15));
                hz2Var3.a(canvas2);
                canvas2.restore();
            }
            imageReceiver.setAlpha(1.0f);
        }
        d("paintChatActionBackground").setAlpha(i5);
        etb.h2.setAlpha(i3);
        textPaint3.setAlpha(alpha32);
        paint2.setAlpha(alpha42);
    }

    public final void b(Canvas canvas, int i, int i2) {
        int v0 = etb.v0(etb.Ol, this.k0);
        TextPaint textPaint = this.h;
        textPaint.setColor(v0);
        Paint d = d("paintChatComposeBackground");
        int alpha = d.getAlpha();
        int alpha2 = textPaint.getAlpha();
        d.setAlpha((int) (alpha * this.T));
        if (this.w != null) {
            float f = this.L;
            if (f < 1.0f) {
                textPaint.setAlpha((int) ((1.0f - f) * alpha2 * this.T));
                float height = ((((i2 - i) - this.w.getHeight()) / 2.0f) + i) - (gl.M(10.0f) * this.L);
                canvas.save();
                canvas.translate((this.c - this.E) / 2.0f, height);
                this.w.draw(canvas);
                canvas.restore();
            }
        }
        if (this.x != null) {
            float f2 = this.L;
            if (f2 > 0.0f) {
                textPaint.setAlpha((int) (alpha2 * f2 * this.T));
                float M = ((1.0f - this.L) * gl.M(10.0f)) + (((i2 - i) - this.x.getHeight()) / 2.0f) + i;
                canvas.save();
                canvas.translate((this.c - this.F) / 2.0f, M);
                this.x.draw(canvas);
                canvas.restore();
            }
        }
        textPaint.setAlpha(alpha2);
        d.setAlpha(alpha);
    }

    public final Paint d(String str) {
        atb atbVar = this.k0;
        Paint e = atbVar != null ? atbVar.e(str) : null;
        return e != null ? e : etb.T0(str);
    }

    @Override // kr7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.Dialog dialog;
        if (this.a0 == 0 || (dialog = (TLRPC.Dialog) fg7.s1(this.f0).R.f(this.a0)) == null) {
            return;
        }
        int i3 = dialog.unread_count;
        this.d0.c(i3, true);
        this.c0 = i3 > 0;
        jr1 jr1Var = this.b0;
        if (jr1Var != null) {
            jr1Var.invalidate();
        }
    }

    public final void e(boolean z, final jr1 jr1Var) {
        AnimatorSet animatorSet = this.K;
        if (animatorSet != null) {
            animatorSet.removeAllListeners();
            this.K.cancel();
        }
        float f = this.L;
        final byte b = 1;
        final byte b2 = 0;
        final byte b3 = 2;
        if (!z) {
            ValueAnimator ofFloat = ValueAnimator.ofFloat(f, 0.0f);
            final byte b4 = 4;
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ce2
                public final /* synthetic */ de2 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b5 = b4;
                    jr1 jr1Var2 = jr1Var;
                    de2 de2Var = this.b;
                    switch (b5) {
                        case 0:
                            de2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            de2Var.U.invalidate();
                            break;
                        case 1:
                            de2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            break;
                        case 2:
                            de2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            break;
                        case 3:
                            de2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            jr1Var2.invalidate();
                            break;
                        default:
                            de2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            de2Var.U.invalidate();
                            jr1Var2.invalidate();
                            break;
                    }
                }
            });
            ofFloat.setInterpolator(q53.f);
            ofFloat.setDuration(220L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.K = animatorSet2;
            animatorSet2.playTogether(ofFloat);
            this.K.start();
            return;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f, 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ce2
            public final /* synthetic */ de2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b5 = b2;
                jr1 jr1Var2 = jr1Var;
                de2 de2Var = this.b;
                switch (b5) {
                    case 0:
                        de2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        de2Var.U.invalidate();
                        break;
                    case 1:
                        de2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    case 2:
                        de2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    case 3:
                        de2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    default:
                        de2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        de2Var.U.invalidate();
                        jr1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat2.setInterpolator(q53.h);
        ofFloat2.setDuration(250L);
        this.M = 0.0f;
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ce2
            public final /* synthetic */ de2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b5 = b;
                jr1 jr1Var2 = jr1Var;
                de2 de2Var = this.b;
                switch (b5) {
                    case 0:
                        de2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        de2Var.U.invalidate();
                        break;
                    case 1:
                        de2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    case 2:
                        de2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    case 3:
                        de2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    default:
                        de2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        de2Var.U.invalidate();
                        jr1Var2.invalidate();
                        break;
                }
            }
        });
        q53 q53Var = q53.j;
        ofFloat3.setInterpolator(q53Var);
        ofFloat3.setDuration(180L);
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(1.0f, -0.5f);
        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ce2
            public final /* synthetic */ de2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b5 = b3;
                jr1 jr1Var2 = jr1Var;
                de2 de2Var = this.b;
                switch (b5) {
                    case 0:
                        de2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        de2Var.U.invalidate();
                        break;
                    case 1:
                        de2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    case 2:
                        de2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    case 3:
                        de2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    default:
                        de2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        de2Var.U.invalidate();
                        jr1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat4.setInterpolator(q53Var);
        ofFloat4.setDuration(120L);
        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(-0.5f, 0.0f);
        final byte b5 = 3;
        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: ce2
            public final /* synthetic */ de2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b52 = b5;
                jr1 jr1Var2 = jr1Var;
                de2 de2Var = this.b;
                switch (b52) {
                    case 0:
                        de2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        de2Var.U.invalidate();
                        break;
                    case 1:
                        de2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    case 2:
                        de2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    case 3:
                        de2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        jr1Var2.invalidate();
                        break;
                    default:
                        de2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        de2Var.U.invalidate();
                        jr1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat5.setInterpolator(q53Var);
        ofFloat5.setDuration(100L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.K = animatorSet3;
        animatorSet3.addListener(new v5(this, jr1Var, (byte) 15));
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playSequentially(ofFloat3, ofFloat4, ofFloat5);
        this.K.playTogether(ofFloat2, animatorSet4);
        this.K.start();
    }

    public final void f() {
        this.W = false;
        this.I = null;
        TLRPC.Dialog c = c(this.j0, this.g0, this.h0, true, this.e0);
        if (c == null) {
            this.H = null;
            this.X = false;
            this.S = true;
            return;
        }
        this.a0 = c.id;
        int[] iArr = this.e0;
        this.X = iArr[0] == 1;
        this.a = iArr[1];
        this.b = iArr[2];
        this.S = false;
        int i = this.f0;
        TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-c.id));
        this.H = M0;
        if (M0 == null) {
            this.H = fg7.s1(i).M0(Long.valueOf(c.id));
        }
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.p(this.H);
        this.G.d0(iq5.a(1, this.H), "50_50", bc0Var, null, dgc.h(0).f(), 0);
        fg7.s1(i).r0(c.id, 0, null);
        int i2 = c.unread_count;
        this.d0.c(i2, false);
        this.c0 = i2 > 0;
    }

    public final void g(TLRPC.Chat chat) {
        if (chat == null) {
            f();
            return;
        }
        this.a0 = -chat.id;
        int[] iArr = this.e0;
        this.X = iArr[0] == 1;
        this.a = iArr[1];
        this.b = iArr[2];
        this.S = false;
        this.H = chat;
        bc0 bc0Var = new bc0((atb) null);
        bc0Var.p(this.H);
        this.G.d0(iq5.a(1, this.H), "50_50", bc0Var, null, dgc.h(0).f(), 0);
        int i = this.f0;
        fg7.s1(i).r0(-chat.id, 0, null);
        TLRPC.Dialog S0 = fg7.s1(i).S0(-chat.id);
        int i2 = S0 == null ? 0 : S0.unread_count;
        this.d0.c(i2, false);
        this.c0 = i2 > 0;
        this.W = true;
        this.I = null;
    }

    public final void h() {
        TLRPC.TL_forumTopic tL_forumTopic;
        vl vlVar;
        jr1 jr1Var;
        jr1 jr1Var2;
        vl vlVar2;
        TLRPC.Message message;
        TLRPC.Message message2;
        this.W = false;
        this.X = false;
        this.H = null;
        this.a0 = 0L;
        ImageReceiver imageReceiver = this.G;
        imageReceiver.f();
        long j = -this.j0;
        int i = this.f0;
        ArrayList l = fg7.s1(i).h4.l(j);
        if (l == null || l.size() <= 1) {
            tL_forumTopic = null;
        } else {
            tL_forumTopic = null;
            for (int i2 = 0; i2 < l.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) l.get(i2);
                if (tL_forumTopic2.id != this.i0 && !tL_forumTopic2.hidden && tL_forumTopic2.unread_count > 0 && (tL_forumTopic == null || ((message = tL_forumTopic2.topMessage) != null && (message2 = tL_forumTopic.topMessage) != null && message.date > message2.date))) {
                    tL_forumTopic = tL_forumTopic2;
                }
            }
        }
        if (tL_forumTopic == null) {
            this.I = null;
            this.S = true;
            return;
        }
        this.S = false;
        this.I = tL_forumTopic;
        int i3 = tL_forumTopic.id;
        atb atbVar = this.k0;
        if (i3 == 1) {
            jr1 jr1Var3 = this.b0;
            if (jr1Var3 != null && (vlVar2 = this.l0) != null) {
                vlVar2.o(jr1Var3);
            }
            this.l0 = null;
            Context context = this.U.getContext();
            int i4 = etb.rd;
            pq4 d = qq4.d(context, 1.0f, etb.v0(i4, atbVar), true);
            this.m0 = d != null ? d : null;
            this.n0 = etb.v0(i4, atbVar);
            imageReceiver.g0(d);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            vl vlVar3 = this.l0;
            if (vlVar3 == null || vlVar3.h() != tL_forumTopic.icon_emoji_id) {
                vl vlVar4 = this.l0;
                if (vlVar4 != null && (jr1Var = this.b0) != null) {
                    vlVar4.o(jr1Var);
                }
                vl vlVar5 = new vl(22, i, tL_forumTopic.icon_emoji_id);
                this.l0 = vlVar5;
                int v0 = etb.v0(etb.Zc, atbVar);
                this.o0 = v0;
                vlVar5.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            vl vlVar6 = this.l0;
            if (vlVar6 != null && (jr1Var2 = this.b0) != null) {
                vlVar6.b(jr1Var2);
            }
            imageReceiver.g0(null);
        } else {
            jr1 jr1Var4 = this.b0;
            if (jr1Var4 != null && (vlVar = this.l0) != null) {
                vlVar.o(jr1Var4);
            }
            this.l0 = null;
            imageReceiver.g0(qq4.f(tL_forumTopic));
        }
        int i5 = tL_forumTopic.unread_count;
        this.d0.c(i5, false);
        this.c0 = i5 > 0;
    }
}
