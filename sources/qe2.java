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

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final class qe2 implements as7 {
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
    public ap1 Z;
    public int a;
    public long a0;
    public int b;
    public wr1 b0;
    public int c;
    public boolean c0;
    public float d;
    public final a03 d0;
    public final Paint e;
    public final int[] e0;
    public final TextPaint f;
    public final int f0;
    public final int g0;
    public final TextPaint h;
    public final int h0;
    public final long i0;
    public final long j0;
    public final stb k0;
    public dm l0;
    public jr4 m0;
    public final Paint n;
    public int n0;
    public int o0;
    Path r;
    public StaticLayout s;
    public StaticLayout w;
    public StaticLayout x;
    public int y;

    public qe2(int i, View view, long j, int i2, int i3, long j2, stb stbVar) {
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
        a03 a03Var = new a03(null, true, null);
        this.d0 = a03Var;
        this.e0 = new int[3];
        this.U = view;
        this.f0 = i;
        this.j0 = j;
        this.g0 = i2;
        this.h0 = i3;
        this.i0 = j2;
        this.Y = zg7.s1(i).u2(j);
        this.k0 = stbVar;
        this.G = new ImageReceiver(view);
        paint.setStrokeWidth(ol.O(2.8f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        a03Var.z = 3;
        a03Var.H = (byte) 1;
        a03Var.g = true;
        a03Var.d = d("paintChatActionBackground");
        a03Var.e = textPaint;
        textPaint.setTextSize(ol.M(13.0f));
        textPaint.setTypeface(ol.o());
        textPaint2.setTextSize(ol.M(14.0f));
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public static TLRPC.Dialog c(long j, int i, int i2, boolean z, int[] iArr) {
        ArrayList W0;
        TLRPC.Dialog c;
        TLRPC.Dialog c2;
        zg7 s1 = zg7.s1(k5.a(ygc.t0).a);
        SparseArray sparseArray = s1.w;
        if (iArr != null) {
            iArr[0] = 0;
            iArr[1] = i;
            iArr[2] = i2;
        }
        if (i2 != 0) {
            fg7 fg7Var = (fg7) s1.J0.get(i2);
            if (fg7Var == null) {
                return null;
            }
            W0 = fg7Var.k;
        } else {
            W0 = s1.W0(i);
        }
        for (int i3 = 0; i3 < W0.size(); i3++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i3);
            TLRPC.Chat M0 = s1.M0(Long.valueOf(-dialog.id));
            if (M0 != null && dialog.id != j && dialog.unread_count > 0 && uh3.x(dialog) && !M0.megagroup && !s1.F2(dialog.id, false) && s1.E1(M0.restriction_reason) == null) {
                return dialog;
            }
        }
        if (!z) {
            return null;
        }
        if (i2 != 0) {
            for (int i4 = 0; i4 < s1.G0.size(); i4++) {
                int i5 = ((fg7) s1.G0.get(i4)).a;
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
        a03 a03Var;
        float f10;
        float f11;
        float f12;
        int i5;
        int i6;
        float f13;
        float f14;
        TextPaint textPaint3;
        Paint paint2;
        dm dmVar;
        ImageReceiver imageReceiver;
        float f15;
        float f16;
        RectF rectF2;
        float A;
        int v0;
        TLRPC.TL_forumTopic tL_forumTopic;
        int v02;
        Canvas canvas2 = canvas;
        stb stbVar = this.k0;
        if (this.b0 != wr1Var) {
            this.b0 = wr1Var;
            dm dmVar2 = this.l0;
            if (dmVar2 != null) {
                dmVar2.b(wr1Var);
            }
        }
        a03 a03Var2 = this.d0;
        a03Var2.G = wr1Var;
        RectF rectF3 = a03Var2.f;
        float M = ol.M(110.0f) * f;
        if (M < ol.M(8.0f)) {
            return;
        }
        float f17 = f < 0.2f ? 5.0f * f * f2 : f2;
        xtb.q(0.0f, wr1Var.getMeasuredHeight() - M, this.c, wr1Var.getMeasuredHeight());
        try {
            if (this.m0 != null && (tL_forumTopic = this.I) != null && tL_forumTopic.id == 1 && (v02 = xtb.v0(xtb.rd, stbVar)) != this.n0) {
                this.n0 = v02;
                this.m0.a(v02);
            }
            if (this.l0 == null || (v0 = xtb.v0(xtb.Zc, stbVar)) == this.o0) {
                f3 = 0.2f;
            } else {
                this.o0 = v0;
                f3 = 0.2f;
                try {
                    this.l0.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
                } catch (Exception e) {
                    e = e;
                    ve4.g(e, true);
                    int v03 = xtb.v0(!xtb.g1(stbVar) ? xtb.Ia : xtb.Zc, stbVar);
                    textPaint = this.f;
                    textPaint.setColor(v03);
                    paint = this.e;
                    paint.setColor(v03);
                    this.h.setColor(xtb.v0(xtb.Me, stbVar));
                    alpha = d("paintChatActionBackground").getAlpha();
                    alpha2 = xtb.h2.getAlpha();
                    int alpha3 = textPaint.getAlpha();
                    int alpha4 = paint.getAlpha();
                    xtb.h2.setAlpha((int) (alpha2 * f17));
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
                    f5 = this.M * (-ol.M(4.0f));
                    if (!this.S) {
                    }
                    float f18 = f6 / 2.0f;
                    float max = Math.max(0.0f, Math.min(this.d, (f18 - (ol.M(16.0f) * f)) - ol.M(4.0f)));
                    float max2 = (1.0f - this.L) * ((Math.max(0.0f, Math.min(this.d * f, f18 - (ol.M(8.0f) * f))) * 2.0f) - ol.N(16.0f));
                    float M2 = ol.M(56.0f);
                    f7 = this.L;
                    float f19 = max2 + (M2 * f7);
                    if (f7 >= 1.0f) {
                    }
                    float f20 = -f6;
                    float f21 = f6;
                    float M3 = (this.L * (ol.M(56.0f) + f20)) + ((1.0f - this.L) * (-ol.M(8.0f)));
                    RectF rectF4 = ol.P;
                    TextPaint textPaint4 = textPaint2;
                    rectF4.set(f4 - max, f20, f4 + max, M3);
                    if (this.L > 0.0f) {
                    }
                    f8 = 1.0f;
                    if (this.X) {
                    }
                    float A2 = jg4.A(1.0f, f, ol.M(8.0f), f9 + ol.M(24.0f)) - (ol.M(36.0f) * this.L);
                    canvas2.save();
                    rectF4.inset(ol.M(1.0f), ol.M(1.0f));
                    canvas2.clipRect(rectF4);
                    f12 = this.L;
                    if (f12 > 0.0f) {
                    }
                    canvas2.save();
                    float M4 = (ol.M(24.0f) * f) / ol.O(24.0f);
                    canvas2.scale(M4, M4, f4, A2 - ol.M(20.0f));
                    canvas2.translate(f4 - ol.N(12.0f), A2 - ol.M(12.0f));
                    i5 = alpha;
                    i6 = i2;
                    float f22 = f9;
                    f13 = f21;
                    f14 = f5;
                    textPaint3 = textPaint4;
                    canvas2.drawLine(ol.O(12.5f), ol.O(4.0f), ol.O(12.5f), ol.O(22.0f), paint);
                    canvas.drawLine(ol.O(3.5f), ol.O(12.0f), ol.O(12.5f), ol.O(3.5f), paint);
                    canvas2 = canvas;
                    canvas2.drawLine(ol.O(21.5f), ol.O(12.0f), ol.O(12.5f), ol.O(3.5f), paint);
                    canvas2.restore();
                    if (this.S) {
                    }
                    canvas2.restore();
                    if (this.s != null) {
                        d("paintChatActionBackground").setAlpha(i4);
                        textPaint3.setAlpha(i6);
                        float M5 = (((1.0f - this.L) * ol.M(20.0f)) - (ol.M(36.0f) * this.L)) + f14;
                        RectF rectF5 = ol.P;
                        float f23 = (r4 - this.y) / 2.0f;
                        rectF5.set(f23, M5, this.c - f23, this.s.getHeight() + M5);
                        rectF5.inset(-ol.M(8.0f), -ol.M(4.0f));
                        canvas2.drawRoundRect(rectF5, ol.M(15.0f), ol.M(15.0f), d("paintChatActionBackground"));
                        if (stbVar == null ? stbVar.h() : xtb.b1()) {
                        }
                        canvas2.save();
                        canvas2.translate((this.c - this.y) / 2.0f, M5);
                        this.s.draw(canvas2);
                        canvas2.restore();
                    }
                    if (!this.S) {
                        float i8 = wt2.i((-f13) + ol.M(4.0f), this.L, (1.0f - this.L) * (((-ol.M(8.0f)) - (ol.N(8.0f) * f)) - f10), f14);
                        dmVar = this.l0;
                        if (dmVar != null) {
                        }
                        ImageReceiver imageReceiver2 = this.G;
                        imageReceiver = imageReceiver2;
                        imageReceiver.setAlpha(f11);
                        float f24 = f10 / 2.0f;
                        imageReceiver.q0((int) f24);
                        float f25 = f10;
                        imageReceiver.i0(f4 - f24, i8, f25, f25);
                        if (this.Y) {
                            ((p66) ((po2) imageReceiver.t()).b).i = f;
                        }
                        if (this.L > 0.0f) {
                        }
                        imageReceiver.h(canvas2, null);
                        imageReceiver.setAlpha(1.0f);
                    }
                    d("paintChatActionBackground").setAlpha(i5);
                    xtb.h2.setAlpha(i3);
                    textPaint3.setAlpha(alpha3);
                    paint2.setAlpha(alpha4);
                }
            }
        } catch (Exception e2) {
            e = e2;
            f3 = 0.2f;
        }
        int v032 = xtb.v0(!xtb.g1(stbVar) ? xtb.Ia : xtb.Zc, stbVar);
        textPaint = this.f;
        textPaint.setColor(v032);
        paint = this.e;
        paint.setColor(v032);
        this.h.setColor(xtb.v0(xtb.Me, stbVar));
        alpha = d("paintChatActionBackground").getAlpha();
        alpha2 = xtb.h2.getAlpha();
        int alpha32 = textPaint.getAlpha();
        int alpha42 = paint.getAlpha();
        xtb.h2.setAlpha((int) (alpha2 * f17));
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
        f5 = this.M * (-ol.M(4.0f));
        f6 = !this.S ? M - f5 : M;
        float f182 = f6 / 2.0f;
        float max3 = Math.max(0.0f, Math.min(this.d, (f182 - (ol.M(16.0f) * f)) - ol.M(4.0f)));
        float max22 = (1.0f - this.L) * ((Math.max(0.0f, Math.min(this.d * f, f182 - (ol.M(8.0f) * f))) * 2.0f) - ol.N(16.0f));
        float M22 = ol.M(56.0f);
        f7 = this.L;
        float f192 = max22 + (M22 * f7);
        if (f7 >= 1.0f || this.S) {
            float f202 = -f6;
            float f212 = f6;
            float M32 = (this.L * (ol.M(56.0f) + f202)) + ((1.0f - this.L) * (-ol.M(8.0f)));
            RectF rectF42 = ol.P;
            TextPaint textPaint42 = textPaint2;
            rectF42.set(f4 - max3, f202, f4 + max3, M32);
            if (this.L > 0.0f || this.S) {
                f8 = 1.0f;
            } else {
                float M6 = ol.M(16.0f) * this.L;
                rectF42.inset(M6, M6);
                f8 = 1.0f - this.L;
            }
            if (this.X) {
                f9 = f202;
                i4 = i72;
                a03Var = a03Var2;
                f10 = f192;
                f11 = f17;
                int alpha5 = d("paintChatActionBackground").getAlpha();
                d("paintChatActionBackground").setAlpha((int) (alpha5 * f8));
                float f26 = this.d;
                canvas2.drawRoundRect(rectF42, f26, f26, d("paintChatActionBackground"));
                d("paintChatActionBackground").setAlpha(alpha5);
                if (stbVar != null ? stbVar.h() : xtb.b1()) {
                    int alpha6 = xtb.h2.getAlpha();
                    xtb.h2.setAlpha((int) (alpha6 * f8));
                    float f27 = this.d;
                    canvas2.drawRoundRect(rectF42, f27, f27, xtb.h2);
                    xtb.h2.setAlpha(alpha6);
                }
            } else {
                this.r.reset();
                float width = rectF42.width() * f3;
                float width2 = rectF42.width() * 0.1f;
                float width3 = rectF42.width() * 0.03f;
                f9 = f202;
                float f28 = width2 / 2.0f;
                float height = rectF42.height() - width2;
                a03Var = a03Var2;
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
                if (stbVar != null ? stbVar.h() : xtb.b1()) {
                    canvas2.drawPath(this.r, xtb.h2);
                }
            }
            float A22 = jg4.A(1.0f, f, ol.M(8.0f), f9 + ol.M(24.0f)) - (ol.M(36.0f) * this.L);
            canvas2.save();
            rectF42.inset(ol.M(1.0f), ol.M(1.0f));
            canvas2.clipRect(rectF42);
            f12 = this.L;
            if (f12 > 0.0f) {
                paint.setAlpha((int) ((1.0f - f12) * 255.0f));
            }
            canvas2.save();
            float M42 = (ol.M(24.0f) * f) / ol.O(24.0f);
            canvas2.scale(M42, M42, f4, A22 - ol.M(20.0f));
            canvas2.translate(f4 - ol.N(12.0f), A22 - ol.M(12.0f));
            i5 = alpha;
            i6 = i2;
            float f222 = f9;
            f13 = f212;
            f14 = f5;
            textPaint3 = textPaint42;
            canvas2.drawLine(ol.O(12.5f), ol.O(4.0f), ol.O(12.5f), ol.O(22.0f), paint);
            canvas.drawLine(ol.O(3.5f), ol.O(12.0f), ol.O(12.5f), ol.O(3.5f), paint);
            canvas2 = canvas;
            canvas2.drawLine(ol.O(21.5f), ol.O(12.0f), ol.O(12.5f), ol.O(3.5f), paint);
            canvas2.restore();
            if (this.S) {
                paint2 = paint;
            } else {
                float i9 = wt2.i(f222 - ol.M(2.0f), this.L, (1.0f - this.L) * (((-ol.M(8.0f)) - (ol.N(8.0f) * f)) - f10), f14);
                paint.setAlpha(alpha42);
                canvas2.save();
                canvas2.scale(f, f, f4, ol.M(28.0f) + i9);
                float M7 = i9 + ol.M(28.0f);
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
                    canvas2.translate(f4 - ol.M(24.0f), M7 - ol.M(24.0f));
                    float M8 = ol.M(16.0f);
                    float M9 = ol.M(26.0f);
                    float M10 = ol.M(22.0f);
                    float M11 = ol.M(32.0f);
                    float M12 = ol.M(32.0f);
                    float M13 = ol.M(20.0f);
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
            a03Var = a03Var2;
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
            float M52 = (((1.0f - this.L) * ol.M(20.0f)) - (ol.M(36.0f) * this.L)) + f14;
            RectF rectF52 = ol.P;
            float f232 = (r4 - this.y) / 2.0f;
            rectF52.set(f232, M52, this.c - f232, this.s.getHeight() + M52);
            rectF52.inset(-ol.M(8.0f), -ol.M(4.0f));
            canvas2.drawRoundRect(rectF52, ol.M(15.0f), ol.M(15.0f), d("paintChatActionBackground"));
            if (stbVar == null ? stbVar.h() : xtb.b1()) {
                canvas2.drawRoundRect(rectF52, ol.M(15.0f), ol.M(15.0f), xtb.h2);
            }
            canvas2.save();
            canvas2.translate((this.c - this.y) / 2.0f, M52);
            this.s.draw(canvas2);
            canvas2.restore();
        }
        if (!this.S && f10 > 0.0f) {
            float i82 = wt2.i((-f13) + ol.M(4.0f), this.L, (1.0f - this.L) * (((-ol.M(8.0f)) - (ol.N(8.0f) * f)) - f10), f14);
            dmVar = this.l0;
            if (dmVar != null || (imageReceiver2 = dmVar.k) == null) {
                ImageReceiver imageReceiver22 = this.G;
            }
            imageReceiver = imageReceiver22;
            imageReceiver.setAlpha(f11);
            float f242 = f10 / 2.0f;
            imageReceiver.q0((int) f242);
            float f252 = f10;
            imageReceiver.i0(f4 - f242, i82, f252, f252);
            if (this.Y && imageReceiver.t() != null && (imageReceiver.t() instanceof po2) && (((po2) imageReceiver.t()).b instanceof p66)) {
                ((p66) ((po2) imageReceiver.t()).b).i = f;
            }
            if (this.L > 0.0f || !this.c0) {
                imageReceiver.h(canvas2, null);
            } else {
                float f43 = imageReceiver.L0;
                float f44 = imageReceiver.M0;
                canvas2.saveLayerAlpha(f43, f44, imageReceiver.N0 + f43, imageReceiver.O0 + f44, es7.d4, 31);
                imageReceiver.h(canvas2, null);
                float f45 = this.L;
                a03 a03Var3 = a03Var;
                a03Var3.e(a03Var3.s);
                canvas2.scale(f45, f45, (a03Var3.s / 2.0f) + a03Var3.A + ol.M(12.0f) + f4, (i82 - ol.M(6.0f)) + ol.M(14.0f));
                canvas2.translate(ol.M(12.0f) + f4, i82 - ol.M(6.0f));
                float f46 = a03Var3.l;
                if (f46 != 1.0f) {
                    int i10 = a03Var3.c;
                    f15 = 6.0f;
                    if (i10 == 0 || i10 == 1) {
                        f16 = 14.0f;
                        rectF2 = rectF;
                        a03Var3.e(a03Var3.s);
                        float M14 = (a03Var3.x - ol.M(23.0f)) / 2.0f;
                        float f47 = a03Var3.B;
                        rectF2.set(f47, M14, a03Var3.s + f47 + ol.M(11.0f), ol.M(23.0f) + M14);
                    } else {
                        float f48 = f46 * 2.0f;
                        if (f48 > 1.0f) {
                            f48 = 1.0f;
                        }
                        float M15 = (a03Var3.x - ol.M(23.0f)) / 2.0f;
                        int i11 = a03Var3.s;
                        int i12 = a03Var3.r;
                        if (i11 == i12) {
                            A = i11;
                            f16 = 14.0f;
                        } else {
                            f16 = 14.0f;
                            A = jg4.A(1.0f, f48, i12, i11 * f48);
                        }
                        a03Var3.e(A);
                        float f49 = a03Var3.B;
                        rectF2 = rectF;
                        rectF2.set(f49, M15, A + f49 + ol.M(11.0f), ol.M(23.0f) + M15);
                    }
                } else {
                    f15 = 6.0f;
                    f16 = 14.0f;
                    rectF2 = rectF;
                    a03Var3.e(a03Var3.s);
                    float M16 = (a03Var3.x - ol.M(23.0f)) / 2.0f;
                    float f50 = a03Var3.B;
                    rectF2.set(f50, M16, a03Var3.s + f50 + ol.M(11.0f), ol.M(23.0f) + M16);
                }
                rectF2.inset(-ol.M(2.0f), -ol.M(2.0f));
                canvas2.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.n);
                canvas2.restore();
                canvas2.save();
                float f51 = this.L;
                a03Var3.e(a03Var3.s);
                canvas2.scale(f51, f51, (a03Var3.s / 2.0f) + a03Var3.A + ol.M(12.0f) + f4, (i82 - ol.M(f15)) + ol.M(f16));
                canvas2.translate(f4 + ol.M(12.0f), i82 - ol.M(f15));
                a03Var3.a(canvas2);
                canvas2.restore();
            }
            imageReceiver.setAlpha(1.0f);
        }
        d("paintChatActionBackground").setAlpha(i5);
        xtb.h2.setAlpha(i3);
        textPaint3.setAlpha(alpha32);
        paint2.setAlpha(alpha42);
    }

    public final void b(Canvas canvas, int i, int i2) {
        int v0 = xtb.v0(xtb.Ol, this.k0);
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
                float height = ((((i2 - i) - this.w.getHeight()) / 2.0f) + i) - (ol.M(10.0f) * this.L);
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
                float M = ((1.0f - this.L) * ol.M(10.0f)) + (((i2 - i) - this.x.getHeight()) / 2.0f) + i;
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
        stb stbVar = this.k0;
        Paint e = stbVar != null ? stbVar.e(str) : null;
        return e != null ? e : xtb.T0(str);
    }

    @Override // as7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.Dialog dialog;
        if (this.a0 == 0 || (dialog = (TLRPC.Dialog) zg7.s1(this.f0).R.f(this.a0)) == null) {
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pe2
                public final /* synthetic */ qe2 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b5 = b4;
                    wr1 wr1Var2 = wr1Var;
                    qe2 qe2Var = this.b;
                    switch (b5) {
                        case 0:
                            qe2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            wr1Var2.invalidate();
                            qe2Var.U.invalidate();
                            break;
                        case 1:
                            qe2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            wr1Var2.invalidate();
                            break;
                        case 2:
                            qe2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            wr1Var2.invalidate();
                            break;
                        case 3:
                            qe2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            wr1Var2.invalidate();
                            break;
                        default:
                            qe2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            qe2Var.U.invalidate();
                            wr1Var2.invalidate();
                            break;
                    }
                }
            });
            ofFloat.setInterpolator(j63.f);
            ofFloat.setDuration(220L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.K = animatorSet2;
            animatorSet2.playTogether(ofFloat);
            this.K.start();
            return;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f, 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pe2
            public final /* synthetic */ qe2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b5 = b2;
                wr1 wr1Var2 = wr1Var;
                qe2 qe2Var = this.b;
                switch (b5) {
                    case 0:
                        qe2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        qe2Var.U.invalidate();
                        break;
                    case 1:
                        qe2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    case 2:
                        qe2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    case 3:
                        qe2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    default:
                        qe2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        qe2Var.U.invalidate();
                        wr1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat2.setInterpolator(j63.h);
        ofFloat2.setDuration(250L);
        this.M = 0.0f;
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pe2
            public final /* synthetic */ qe2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b5 = b;
                wr1 wr1Var2 = wr1Var;
                qe2 qe2Var = this.b;
                switch (b5) {
                    case 0:
                        qe2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        qe2Var.U.invalidate();
                        break;
                    case 1:
                        qe2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    case 2:
                        qe2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    case 3:
                        qe2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    default:
                        qe2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        qe2Var.U.invalidate();
                        wr1Var2.invalidate();
                        break;
                }
            }
        });
        j63 j63Var = j63.j;
        ofFloat3.setInterpolator(j63Var);
        ofFloat3.setDuration(180L);
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(1.0f, -0.5f);
        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pe2
            public final /* synthetic */ qe2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b5 = b3;
                wr1 wr1Var2 = wr1Var;
                qe2 qe2Var = this.b;
                switch (b5) {
                    case 0:
                        qe2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        qe2Var.U.invalidate();
                        break;
                    case 1:
                        qe2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    case 2:
                        qe2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    case 3:
                        qe2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    default:
                        qe2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        qe2Var.U.invalidate();
                        wr1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat4.setInterpolator(j63Var);
        ofFloat4.setDuration(120L);
        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(-0.5f, 0.0f);
        final byte b5 = 3;
        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: pe2
            public final /* synthetic */ qe2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b52 = b5;
                wr1 wr1Var2 = wr1Var;
                qe2 qe2Var = this.b;
                switch (b52) {
                    case 0:
                        qe2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        qe2Var.U.invalidate();
                        break;
                    case 1:
                        qe2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    case 2:
                        qe2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    case 3:
                        qe2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        wr1Var2.invalidate();
                        break;
                    default:
                        qe2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        qe2Var.U.invalidate();
                        wr1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat5.setInterpolator(j63Var);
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
        TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-c.id));
        this.H = M0;
        if (M0 == null) {
            this.H = zg7.s1(i).M0(Long.valueOf(c.id));
        }
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.p(this.H);
        this.G.d0(dr5.a(1, this.H), "50_50", oc0Var, null, ygc.h(0).f(), 0);
        zg7.s1(i).r0(c.id, 0, null);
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
        oc0 oc0Var = new oc0((stb) null);
        oc0Var.p(this.H);
        this.G.d0(dr5.a(1, this.H), "50_50", oc0Var, null, ygc.h(0).f(), 0);
        int i = this.f0;
        zg7.s1(i).r0(-chat.id, 0, null);
        TLRPC.Dialog S0 = zg7.s1(i).S0(-chat.id);
        int i2 = S0 == null ? 0 : S0.unread_count;
        this.d0.c(i2, false);
        this.c0 = i2 > 0;
        this.W = true;
        this.I = null;
    }

    public final void h() {
        TLRPC.TL_forumTopic tL_forumTopic;
        dm dmVar;
        wr1 wr1Var;
        wr1 wr1Var2;
        dm dmVar2;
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
        ArrayList l = zg7.s1(i).h4.l(j);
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
        stb stbVar = this.k0;
        if (i3 == 1) {
            wr1 wr1Var3 = this.b0;
            if (wr1Var3 != null && (dmVar2 = this.l0) != null) {
                dmVar2.o(wr1Var3);
            }
            this.l0 = null;
            Context context = this.U.getContext();
            int i4 = xtb.rd;
            jr4 d = kr4.d(context, 1.0f, xtb.v0(i4, stbVar), true);
            this.m0 = d != null ? d : null;
            this.n0 = xtb.v0(i4, stbVar);
            imageReceiver.g0(d);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            dm dmVar3 = this.l0;
            if (dmVar3 == null || dmVar3.h() != tL_forumTopic.icon_emoji_id) {
                dm dmVar4 = this.l0;
                if (dmVar4 != null && (wr1Var = this.b0) != null) {
                    dmVar4.o(wr1Var);
                }
                dm dmVar5 = new dm(22, i, tL_forumTopic.icon_emoji_id);
                this.l0 = dmVar5;
                int v0 = xtb.v0(xtb.Zc, stbVar);
                this.o0 = v0;
                dmVar5.setColorFilter(new PorterDuffColorFilter(v0, PorterDuff.Mode.SRC_IN));
            }
            dm dmVar6 = this.l0;
            if (dmVar6 != null && (wr1Var2 = this.b0) != null) {
                dmVar6.b(wr1Var2);
            }
            imageReceiver.g0(null);
        } else {
            wr1 wr1Var4 = this.b0;
            if (wr1Var4 != null && (dmVar = this.l0) != null) {
                dmVar.o(wr1Var4);
            }
            this.l0 = null;
            imageReceiver.g0(kr4.f(tL_forumTopic));
        }
        int i5 = tL_forumTopic.unread_count;
        this.d0.c(i5, false);
        this.c0 = i5 > 0;
    }
}
