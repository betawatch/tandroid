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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class ge2 implements kp7 {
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
    public zo1 Z;
    public int a;
    public long a0;
    public int b;
    public wr1 b0;
    public int c;
    public boolean c0;
    public float d;
    public final jz2 d0;
    public final Paint e;
    public final int[] e0;
    public final TextPaint f;
    public final int f0;
    public final int g0;
    public final TextPaint h;
    public final int h0;
    public final long i0;
    public final long j0;
    public final wqb k0;
    public wm l0;
    public tp4 m0;
    public final Paint n;
    public int n0;
    public int o0;
    Path r;
    public StaticLayout s;
    public StaticLayout w;
    public StaticLayout x;
    public int y;

    public ge2(int i, View view, long j, int i2, int i3, long j2, wqb wqbVar) {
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
        jz2 jz2Var = new jz2(null, true, null);
        this.d0 = jz2Var;
        this.e0 = new int[3];
        this.U = view;
        this.f0 = i;
        this.j0 = j;
        this.g0 = i2;
        this.h0 = i3;
        this.i0 = j2;
        this.Y = ye7.t1(i).w2(j);
        this.k0 = wqbVar;
        this.G = new ImageReceiver(view);
        paint.setStrokeWidth(hm.N(2.8f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        jz2Var.z = 3;
        jz2Var.H = (byte) 1;
        jz2Var.g = true;
        jz2Var.d = d("paintChatActionBackground");
        jz2Var.e = textPaint;
        textPaint.setTextSize(hm.L(13.0f));
        textPaint.setTypeface(hm.o());
        textPaint2.setTextSize(hm.L(14.0f));
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public static TLRPC.Dialog c(long j, int i, int i2, boolean z, int[] iArr) {
        ArrayList X0;
        TLRPC.Dialog c;
        TLRPC.Dialog c2;
        ye7 t1 = ye7.t1(k5.a(aec.t0).a);
        SparseArray sparseArray = t1.w;
        if (iArr != null) {
            iArr[0] = 0;
            iArr[1] = i;
            iArr[2] = i2;
        }
        if (i2 != 0) {
            ee7 ee7Var = (ee7) t1.J0.get(i2);
            if (ee7Var == null) {
                return null;
            }
            X0 = ee7Var.k;
        } else {
            X0 = t1.X0(i);
        }
        for (int i3 = 0; i3 < X0.size(); i3++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) X0.get(i3);
            TLRPC.Chat N0 = t1.N0(Long.valueOf(-dialog.id));
            if (N0 != null && dialog.id != j && dialog.unread_count > 0 && fh3.x(dialog) && !N0.megagroup && !t1.H2(dialog.id, false) && t1.F1(N0.restriction_reason) == null) {
                return dialog;
            }
        }
        if (!z) {
            return null;
        }
        if (i2 != 0) {
            for (int i4 = 0; i4 < t1.G0.size(); i4++) {
                int i5 = ((ee7) t1.G0.get(i4)).a;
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
    public final void a(Canvas canvas, wr1 wr1Var, float f, float f2) {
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
        jz2 jz2Var;
        float f10;
        float f11;
        float f12;
        int i5;
        int i6;
        float f13;
        float f14;
        TextPaint textPaint3;
        Paint paint2;
        wm wmVar;
        ImageReceiver imageReceiver;
        float f15;
        float f16;
        RectF rectF2;
        float A;
        int v0;
        TLRPC.TL_forumTopic tL_forumTopic;
        int v02;
        Canvas canvas2 = canvas;
        wqb wqbVar = this.k0;
        if (this.b0 != wr1Var) {
            this.b0 = wr1Var;
            wm wmVar2 = this.l0;
            if (wmVar2 != null) {
                wmVar2.b(wr1Var);
            }
        }
        jz2 jz2Var2 = this.d0;
        jz2Var2.G = wr1Var;
        RectF rectF3 = jz2Var2.f;
        float L = hm.L(110.0f) * f;
        if (L < hm.L(8.0f)) {
            return;
        }
        float f17 = f < 0.2f ? 5.0f * f * f2 : f2;
        brb.q(0.0f, wr1Var.getMeasuredHeight() - L, this.c, wr1Var.getMeasuredHeight());
        try {
            if (this.m0 != null && (tL_forumTopic = this.I) != null && tL_forumTopic.id == 1 && (v02 = brb.v0(brb.rd, wqbVar)) != this.n0) {
                this.n0 = v02;
                this.m0.a(v02);
            }
            if (this.l0 == null || (v0 = brb.v0(brb.Zc, wqbVar)) == this.o0) {
                f3 = 0.2f;
            } else {
                this.o0 = v0;
                f3 = 0.2f;
                try {
                    this.l0.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                } catch (Exception e) {
                    e = e;
                    fd4.g(e, true);
                    int v03 = brb.v0(!brb.g1(wqbVar) ? brb.Ia : brb.Zc, wqbVar);
                    textPaint = this.f;
                    textPaint.setColor(v03);
                    paint = this.e;
                    paint.setColor(v03);
                    this.h.setColor(brb.v0(brb.Me, wqbVar));
                    alpha = d("paintChatActionBackground").getAlpha();
                    alpha2 = brb.h2.getAlpha();
                    int alpha3 = textPaint.getAlpha();
                    int alpha4 = paint.getAlpha();
                    brb.h2.setAlpha((int) (alpha2 * f17));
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
                    f5 = this.M * (-hm.L(4.0f));
                    if (!this.S) {
                    }
                    float f18 = f6 / 2.0f;
                    float max = Math.max(0.0f, Math.min(this.d, (f18 - (hm.L(16.0f) * f)) - hm.L(4.0f)));
                    float max2 = (1.0f - this.L) * ((Math.max(0.0f, Math.min(this.d * f, f18 - (hm.L(8.0f) * f))) * 2.0f) - hm.M(16.0f));
                    float L2 = hm.L(56.0f);
                    f7 = this.L;
                    float f19 = max2 + (L2 * f7);
                    if (f7 >= 1.0f) {
                    }
                    float f20 = -f6;
                    float f21 = f6;
                    float L3 = (this.L * (hm.L(56.0f) + f20)) + ((1.0f - this.L) * (-hm.L(8.0f)));
                    RectF rectF4 = hm.P;
                    TextPaint textPaint4 = textPaint2;
                    rectF4.set(f4 - max, f20, f4 + max, L3);
                    if (this.L > 0.0f) {
                    }
                    f8 = 1.0f;
                    if (this.X) {
                    }
                    float A2 = te4.A(1.0f, f, hm.L(8.0f), f9 + hm.L(24.0f)) - (hm.L(36.0f) * this.L);
                    canvas2.save();
                    rectF4.inset(hm.L(1.0f), hm.L(1.0f));
                    canvas2.clipRect(rectF4);
                    f12 = this.L;
                    if (f12 > 0.0f) {
                    }
                    canvas2.save();
                    float L4 = (hm.L(24.0f) * f) / hm.N(24.0f);
                    canvas2.scale(L4, L4, f4, A2 - hm.L(20.0f));
                    canvas2.translate(f4 - hm.M(12.0f), A2 - hm.L(12.0f));
                    i5 = alpha;
                    i6 = i2;
                    float f22 = f9;
                    f13 = f21;
                    f14 = f5;
                    textPaint3 = textPaint4;
                    canvas2.drawLine(hm.N(12.5f), hm.N(4.0f), hm.N(12.5f), hm.N(22.0f), paint);
                    canvas.drawLine(hm.N(3.5f), hm.N(12.0f), hm.N(12.5f), hm.N(3.5f), paint);
                    canvas2 = canvas;
                    canvas2.drawLine(hm.N(21.5f), hm.N(12.0f), hm.N(12.5f), hm.N(3.5f), paint);
                    canvas2.restore();
                    if (this.S) {
                    }
                    canvas2.restore();
                    if (this.s != null) {
                        d("paintChatActionBackground").setAlpha(i4);
                        textPaint3.setAlpha(i6);
                        float L5 = (((1.0f - this.L) * hm.L(20.0f)) - (hm.L(36.0f) * this.L)) + f14;
                        RectF rectF5 = hm.P;
                        float f23 = (r4 - this.y) / 2.0f;
                        rectF5.set(f23, L5, this.c - f23, this.s.getHeight() + L5);
                        rectF5.inset(-hm.L(8.0f), -hm.L(4.0f));
                        canvas2.drawRoundRect(rectF5, hm.L(15.0f), hm.L(15.0f), d("paintChatActionBackground"));
                        if (wqbVar == null ? wqbVar.g() : brb.b1()) {
                        }
                        canvas2.save();
                        canvas2.translate((this.c - this.y) / 2.0f, L5);
                        this.s.draw(canvas2);
                        canvas2.restore();
                    }
                    if (!this.S) {
                        float i8 = ht2.i((-f13) + hm.L(4.0f), this.L, (1.0f - this.L) * (((-hm.L(8.0f)) - (hm.M(8.0f) * f)) - f10), f14);
                        wmVar = this.l0;
                        if (wmVar != null) {
                        }
                        ImageReceiver imageReceiver2 = this.G;
                        imageReceiver = imageReceiver2;
                        imageReceiver.setAlpha(f11);
                        float f24 = f10 / 2.0f;
                        imageReceiver.q0((int) f24);
                        float f25 = f10;
                        imageReceiver.i0(f4 - f24, i8, f25, f25);
                        if (this.Y) {
                            ((p46) ((go2) imageReceiver.t()).b).i = f;
                        }
                        if (this.L > 0.0f) {
                        }
                        imageReceiver.h(canvas2, null);
                        imageReceiver.setAlpha(1.0f);
                    }
                    d("paintChatActionBackground").setAlpha(i5);
                    brb.h2.setAlpha(i3);
                    textPaint3.setAlpha(alpha3);
                    paint2.setAlpha(alpha4);
                }
            }
        } catch (Exception e2) {
            e = e2;
            f3 = 0.2f;
        }
        int v032 = brb.v0(!brb.g1(wqbVar) ? brb.Ia : brb.Zc, wqbVar);
        textPaint = this.f;
        textPaint.setColor(v032);
        paint = this.e;
        paint.setColor(v032);
        this.h.setColor(brb.v0(brb.Me, wqbVar));
        alpha = d("paintChatActionBackground").getAlpha();
        alpha2 = brb.h2.getAlpha();
        int alpha32 = textPaint.getAlpha();
        int alpha42 = paint.getAlpha();
        brb.h2.setAlpha((int) (alpha2 * f17));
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
                    wr1Var.performHapticFeedback(3, 2);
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
                e(true, wr1Var);
                this.V = System.currentTimeMillis();
            }
        } else if (z2) {
            this.N = false;
            e(false, wr1Var);
        }
        f4 = this.c / 2.0f;
        f5 = this.M * (-hm.L(4.0f));
        f6 = !this.S ? L - f5 : L;
        float f182 = f6 / 2.0f;
        float max3 = Math.max(0.0f, Math.min(this.d, (f182 - (hm.L(16.0f) * f)) - hm.L(4.0f)));
        float max22 = (1.0f - this.L) * ((Math.max(0.0f, Math.min(this.d * f, f182 - (hm.L(8.0f) * f))) * 2.0f) - hm.M(16.0f));
        float L22 = hm.L(56.0f);
        f7 = this.L;
        float f192 = max22 + (L22 * f7);
        if (f7 >= 1.0f || this.S) {
            float f202 = -f6;
            float f212 = f6;
            float L32 = (this.L * (hm.L(56.0f) + f202)) + ((1.0f - this.L) * (-hm.L(8.0f)));
            RectF rectF42 = hm.P;
            TextPaint textPaint42 = textPaint2;
            rectF42.set(f4 - max3, f202, f4 + max3, L32);
            if (this.L > 0.0f || this.S) {
                f8 = 1.0f;
            } else {
                float L6 = hm.L(16.0f) * this.L;
                rectF42.inset(L6, L6);
                f8 = 1.0f - this.L;
            }
            if (this.X) {
                f9 = f202;
                i4 = i72;
                jz2Var = jz2Var2;
                f10 = f192;
                f11 = f17;
                int alpha5 = d("paintChatActionBackground").getAlpha();
                d("paintChatActionBackground").setAlpha((int) (alpha5 * f8));
                float f26 = this.d;
                canvas2.drawRoundRect(rectF42, f26, f26, d("paintChatActionBackground"));
                d("paintChatActionBackground").setAlpha(alpha5);
                if (wqbVar != null ? wqbVar.g() : brb.b1()) {
                    int alpha6 = brb.h2.getAlpha();
                    brb.h2.setAlpha((int) (alpha6 * f8));
                    float f27 = this.d;
                    canvas2.drawRoundRect(rectF42, f27, f27, brb.h2);
                    brb.h2.setAlpha(alpha6);
                }
            } else {
                this.r.reset();
                float width = rectF42.width() * f3;
                float width2 = rectF42.width() * 0.1f;
                float width3 = rectF42.width() * 0.03f;
                f9 = f202;
                float f28 = width2 / 2.0f;
                float height = rectF42.height() - width2;
                jz2Var = jz2Var2;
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
                if (wqbVar != null ? wqbVar.g() : brb.b1()) {
                    canvas2.drawPath(this.r, brb.h2);
                }
            }
            float A22 = te4.A(1.0f, f, hm.L(8.0f), f9 + hm.L(24.0f)) - (hm.L(36.0f) * this.L);
            canvas2.save();
            rectF42.inset(hm.L(1.0f), hm.L(1.0f));
            canvas2.clipRect(rectF42);
            f12 = this.L;
            if (f12 > 0.0f) {
                paint.setAlpha((int) ((1.0f - f12) * 255.0f));
            }
            canvas2.save();
            float L42 = (hm.L(24.0f) * f) / hm.N(24.0f);
            canvas2.scale(L42, L42, f4, A22 - hm.L(20.0f));
            canvas2.translate(f4 - hm.M(12.0f), A22 - hm.L(12.0f));
            i5 = alpha;
            i6 = i2;
            float f222 = f9;
            f13 = f212;
            f14 = f5;
            textPaint3 = textPaint42;
            canvas2.drawLine(hm.N(12.5f), hm.N(4.0f), hm.N(12.5f), hm.N(22.0f), paint);
            canvas.drawLine(hm.N(3.5f), hm.N(12.0f), hm.N(12.5f), hm.N(3.5f), paint);
            canvas2 = canvas;
            canvas2.drawLine(hm.N(21.5f), hm.N(12.0f), hm.N(12.5f), hm.N(3.5f), paint);
            canvas2.restore();
            if (this.S) {
                paint2 = paint;
            } else {
                float i9 = ht2.i(f222 - hm.L(2.0f), this.L, (1.0f - this.L) * (((-hm.L(8.0f)) - (hm.M(8.0f) * f)) - f10), f14);
                paint.setAlpha(alpha42);
                canvas2.save();
                canvas2.scale(f, f, f4, hm.L(28.0f) + i9);
                float L7 = i9 + hm.L(28.0f);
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
                    canvas2.translate(f4 - hm.L(24.0f), L7 - hm.L(24.0f));
                    float L8 = hm.L(16.0f);
                    float L9 = hm.L(26.0f);
                    float L10 = hm.L(22.0f);
                    float L11 = hm.L(32.0f);
                    float L12 = hm.L(32.0f);
                    float L13 = hm.L(20.0f);
                    float f39 = 1.0f - f37;
                    canvas.drawLine(L8, L9, (L10 * f37) + (L8 * f39), (f37 * L11) + (f39 * L9), paint);
                    if (f38 > 0.0f) {
                        float f40 = 1.0f - f38;
                        float f41 = (L12 * f38) + (L10 * f40);
                        float f42 = (L13 * f38) + (f40 * L11);
                        canvas2 = canvas;
                        canvas2.drawLine(L10, L11, f41, f42, paint);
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
            jz2Var = jz2Var2;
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
            float L52 = (((1.0f - this.L) * hm.L(20.0f)) - (hm.L(36.0f) * this.L)) + f14;
            RectF rectF52 = hm.P;
            float f232 = (r4 - this.y) / 2.0f;
            rectF52.set(f232, L52, this.c - f232, this.s.getHeight() + L52);
            rectF52.inset(-hm.L(8.0f), -hm.L(4.0f));
            canvas2.drawRoundRect(rectF52, hm.L(15.0f), hm.L(15.0f), d("paintChatActionBackground"));
            if (wqbVar == null ? wqbVar.g() : brb.b1()) {
                canvas2.drawRoundRect(rectF52, hm.L(15.0f), hm.L(15.0f), brb.h2);
            }
            canvas2.save();
            canvas2.translate((this.c - this.y) / 2.0f, L52);
            this.s.draw(canvas2);
            canvas2.restore();
        }
        if (!this.S && f10 > 0.0f) {
            float i82 = ht2.i((-f13) + hm.L(4.0f), this.L, (1.0f - this.L) * (((-hm.L(8.0f)) - (hm.M(8.0f) * f)) - f10), f14);
            wmVar = this.l0;
            if (wmVar != null || (imageReceiver2 = wmVar.k) == null) {
                ImageReceiver imageReceiver22 = this.G;
            }
            imageReceiver = imageReceiver22;
            imageReceiver.setAlpha(f11);
            float f242 = f10 / 2.0f;
            imageReceiver.q0((int) f242);
            float f252 = f10;
            imageReceiver.i0(f4 - f242, i82, f252, f252);
            if (this.Y && imageReceiver.t() != null && (imageReceiver.t() instanceof go2) && (((go2) imageReceiver.t()).b instanceof p46)) {
                ((p46) ((go2) imageReceiver.t()).b).i = f;
            }
            if (this.L > 0.0f || !this.c0) {
                imageReceiver.h(canvas2, null);
            } else {
                float f43 = imageReceiver.L0;
                float f44 = imageReceiver.M0;
                canvas2.saveLayerAlpha(f43, f44, imageReceiver.N0 + f43, imageReceiver.O0 + f44, op7.d4, 31);
                imageReceiver.h(canvas2, null);
                float f45 = this.L;
                jz2 jz2Var3 = jz2Var;
                jz2Var3.e(jz2Var3.s);
                canvas2.scale(f45, f45, (jz2Var3.s / 2.0f) + jz2Var3.A + hm.L(12.0f) + f4, (i82 - hm.L(6.0f)) + hm.L(14.0f));
                canvas2.translate(hm.L(12.0f) + f4, i82 - hm.L(6.0f));
                float f46 = jz2Var3.l;
                if (f46 != 1.0f) {
                    int i10 = jz2Var3.c;
                    f15 = 6.0f;
                    if (i10 == 0 || i10 == 1) {
                        f16 = 14.0f;
                        rectF2 = rectF;
                        jz2Var3.e(jz2Var3.s);
                        float L14 = (jz2Var3.x - hm.L(23.0f)) / 2.0f;
                        float f47 = jz2Var3.B;
                        rectF2.set(f47, L14, jz2Var3.s + f47 + hm.L(11.0f), hm.L(23.0f) + L14);
                    } else {
                        float f48 = f46 * 2.0f;
                        if (f48 > 1.0f) {
                            f48 = 1.0f;
                        }
                        float L15 = (jz2Var3.x - hm.L(23.0f)) / 2.0f;
                        int i11 = jz2Var3.s;
                        int i12 = jz2Var3.r;
                        if (i11 == i12) {
                            A = i11;
                            f16 = 14.0f;
                        } else {
                            f16 = 14.0f;
                            A = te4.A(1.0f, f48, i12, i11 * f48);
                        }
                        jz2Var3.e(A);
                        float f49 = jz2Var3.B;
                        rectF2 = rectF;
                        rectF2.set(f49, L15, A + f49 + hm.L(11.0f), hm.L(23.0f) + L15);
                    }
                } else {
                    f15 = 6.0f;
                    f16 = 14.0f;
                    rectF2 = rectF;
                    jz2Var3.e(jz2Var3.s);
                    float L16 = (jz2Var3.x - hm.L(23.0f)) / 2.0f;
                    float f50 = jz2Var3.B;
                    rectF2.set(f50, L16, jz2Var3.s + f50 + hm.L(11.0f), hm.L(23.0f) + L16);
                }
                rectF2.inset(-hm.L(2.0f), -hm.L(2.0f));
                canvas2.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.n);
                canvas2.restore();
                canvas2.save();
                float f51 = this.L;
                jz2Var3.e(jz2Var3.s);
                canvas2.scale(f51, f51, (jz2Var3.s / 2.0f) + jz2Var3.A + hm.L(12.0f) + f4, (i82 - hm.L(f15)) + hm.L(f16));
                canvas2.translate(f4 + hm.L(12.0f), i82 - hm.L(f15));
                jz2Var3.a(canvas2);
                canvas2.restore();
            }
            imageReceiver.setAlpha(1.0f);
        }
        d("paintChatActionBackground").setAlpha(i5);
        brb.h2.setAlpha(i3);
        textPaint3.setAlpha(alpha32);
        paint2.setAlpha(alpha42);
    }

    public final void b(Canvas canvas, int i, int i2) {
        int v0 = brb.v0(brb.Ol, this.k0);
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
                float height = ((((i2 - i) - this.w.getHeight()) / 2.0f) + i) - (hm.L(10.0f) * this.L);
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
                float L = ((1.0f - this.L) * hm.L(10.0f)) + (((i2 - i) - this.x.getHeight()) / 2.0f) + i;
                canvas.save();
                canvas.translate((this.c - this.F) / 2.0f, L);
                this.x.draw(canvas);
                canvas.restore();
            }
        }
        textPaint.setAlpha(alpha2);
        d.setAlpha(alpha);
    }

    public final Paint d(String str) {
        wqb wqbVar = this.k0;
        Paint d = wqbVar != null ? wqbVar.d(str) : null;
        return d != null ? d : brb.T0(str);
    }

    @Override // kp7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.Dialog dialog;
        if (this.a0 == 0 || (dialog = (TLRPC.Dialog) ye7.t1(this.f0).R.f(this.a0)) == null) {
            return;
        }
        int i3 = dialog.unread_count;
        this.d0.c(i3, true);
        this.c0 = i3 > 0;
        wr1 wr1Var = this.b0;
        if (wr1Var != null) {
            wr1Var.invalidate();
        }
    }

    public final void e(boolean z, final wr1 wr1Var) {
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: fe2
                public final /* synthetic */ ge2 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b5 = b4;
                    wr1 wr1Var2 = wr1Var;
                    ge2 ge2Var = this.b;
                    switch (b5) {
                        case 0:
                            ge2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            wr1Var2.invalidate();
                            ge2Var.U.invalidate();
                            break;
                        case 1:
                            ge2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            wr1Var2.invalidate();
                            break;
                        case 2:
                            ge2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            wr1Var2.invalidate();
                            break;
                        case 3:
                            ge2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            wr1Var2.invalidate();
                            break;
                        default:
                            ge2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            ge2Var.U.invalidate();
                            wr1Var2.invalidate();
                            break;
                    }
                }
            });
            ofFloat.setInterpolator(r53.f);
            ofFloat.setDuration(220L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.K = animatorSet2;
            animatorSet2.playTogether(ofFloat);
            this.K.start();
            return;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f, 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: fe2
            public final /* synthetic */ ge2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b5 = b2;
                wr1 wr1Var2 = wr1Var;
                ge2 ge2Var = this.b;
                switch (b5) {
                    case 0:
                        ge2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        ge2Var.U.invalidate();
                        break;
                    case 1:
                        ge2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    case 2:
                        ge2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    case 3:
                        ge2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    default:
                        ge2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ge2Var.U.invalidate();
                        wr1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat2.setInterpolator(r53.h);
        ofFloat2.setDuration(250L);
        this.M = 0.0f;
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: fe2
            public final /* synthetic */ ge2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b5 = b;
                wr1 wr1Var2 = wr1Var;
                ge2 ge2Var = this.b;
                switch (b5) {
                    case 0:
                        ge2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        ge2Var.U.invalidate();
                        break;
                    case 1:
                        ge2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    case 2:
                        ge2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    case 3:
                        ge2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    default:
                        ge2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ge2Var.U.invalidate();
                        wr1Var2.invalidate();
                        break;
                }
            }
        });
        r53 r53Var = r53.j;
        ofFloat3.setInterpolator(r53Var);
        ofFloat3.setDuration(180L);
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(1.0f, -0.5f);
        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: fe2
            public final /* synthetic */ ge2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b5 = b3;
                wr1 wr1Var2 = wr1Var;
                ge2 ge2Var = this.b;
                switch (b5) {
                    case 0:
                        ge2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        ge2Var.U.invalidate();
                        break;
                    case 1:
                        ge2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    case 2:
                        ge2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    case 3:
                        ge2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    default:
                        ge2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ge2Var.U.invalidate();
                        wr1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat4.setInterpolator(r53Var);
        ofFloat4.setDuration(120L);
        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(-0.5f, 0.0f);
        final byte b5 = 3;
        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: fe2
            public final /* synthetic */ ge2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b52 = b5;
                wr1 wr1Var2 = wr1Var;
                ge2 ge2Var = this.b;
                switch (b52) {
                    case 0:
                        ge2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        ge2Var.U.invalidate();
                        break;
                    case 1:
                        ge2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    case 2:
                        ge2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    case 3:
                        ge2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    default:
                        ge2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        ge2Var.U.invalidate();
                        wr1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat5.setInterpolator(r53Var);
        ofFloat5.setDuration(100L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.K = animatorSet3;
        animatorSet3.addListener(new v5(this, wr1Var, (byte) 15));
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
        TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-c.id));
        this.H = N0;
        if (N0 == null) {
            this.H = ye7.t1(i).N0(Long.valueOf(c.id));
        }
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.p(this.H);
        this.G.d0(ep5.a(1, this.H), "50_50", rc0Var, null, aec.h(0).f(), 0);
        ye7.t1(i).r0(c.id, 0, null);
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
        rc0 rc0Var = new rc0((wqb) null);
        rc0Var.p(this.H);
        this.G.d0(ep5.a(1, this.H), "50_50", rc0Var, null, aec.h(0).f(), 0);
        int i = this.f0;
        ye7.t1(i).r0(-chat.id, 0, null);
        TLRPC.Dialog T0 = ye7.t1(i).T0(-chat.id);
        int i2 = T0 == null ? 0 : T0.unread_count;
        this.d0.c(i2, false);
        this.c0 = i2 > 0;
        this.W = true;
        this.I = null;
    }

    public final void h() {
        TLRPC.TL_forumTopic tL_forumTopic;
        wm wmVar;
        wr1 wr1Var;
        wr1 wr1Var2;
        wm wmVar2;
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
        ArrayList l = ye7.t1(i).h4.l(j);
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
        wqb wqbVar = this.k0;
        if (i3 == 1) {
            wr1 wr1Var3 = this.b0;
            if (wr1Var3 != null && (wmVar2 = this.l0) != null) {
                wmVar2.o(wr1Var3);
            }
            this.l0 = null;
            Context context = this.U.getContext();
            int i4 = brb.rd;
            tp4 d = up4.d(context, 1.0f, brb.v0(i4, wqbVar), true);
            this.m0 = d != null ? d : null;
            this.n0 = brb.v0(i4, wqbVar);
            imageReceiver.g0(d);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            wm wmVar3 = this.l0;
            if (wmVar3 == null || wmVar3.h() != tL_forumTopic.icon_emoji_id) {
                wm wmVar4 = this.l0;
                if (wmVar4 != null && (wr1Var = this.b0) != null) {
                    wmVar4.o(wr1Var);
                }
                wm wmVar5 = new wm(22, i, tL_forumTopic.icon_emoji_id);
                this.l0 = wmVar5;
                int v0 = brb.v0(brb.Zc, wqbVar);
                this.o0 = v0;
                wmVar5.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            wm wmVar6 = this.l0;
            if (wmVar6 != null && (wr1Var2 = this.b0) != null) {
                wmVar6.b(wr1Var2);
            }
            imageReceiver.g0(null);
        } else {
            wr1 wr1Var4 = this.b0;
            if (wr1Var4 != null && (wmVar = this.l0) != null) {
                wmVar.o(wr1Var4);
            }
            this.l0 = null;
            imageReceiver.g0(up4.f(tL_forumTopic));
        }
        int i5 = tL_forumTopic.unread_count;
        this.d0.c(i5, false);
        this.c0 = i5 > 0;
    }
}
