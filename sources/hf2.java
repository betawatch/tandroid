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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class hf2 implements ov7 {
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
    public hp1 Z;
    public int a;
    public long a0;
    public int b;
    public es1 b0;
    public int c;
    public boolean c0;
    public float d;
    public final u03 d0;
    public final Paint e;
    public final int[] e0;
    public final TextPaint f;
    public final int f0;
    public final int g0;
    public final TextPaint h;
    public final int h0;
    public final long i0;
    public final long j0;
    public final ayb k0;
    public final yha l0;
    public qm m0;
    public final Paint n;
    public os4 n0;
    public int o0;
    public int p0;
    public float q0;
    Path r;
    public StaticLayout s;
    public StaticLayout w;
    public StaticLayout x;
    public int y;

    public hf2(int i, View view, long j, int i2, int i3, long j2, ayb aybVar) {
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
        u03 u03Var = new u03(null, null, true);
        this.d0 = u03Var;
        this.e0 = new int[3];
        this.q0 = 1.0f;
        this.U = view;
        this.f0 = i;
        this.j0 = j;
        this.g0 = i2;
        this.h0 = i3;
        this.i0 = j2;
        this.Y = mj7.s1(i).v2(j);
        this.k0 = aybVar;
        this.l0 = new yha(aybVar);
        this.G = new ImageReceiver(view);
        paint.setStrokeWidth(bm.O(2.8f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        u03Var.y = 3;
        u03Var.G = (byte) 1;
        u03Var.e = textPaint;
        textPaint.setTextSize(bm.M(13.0f));
        textPaint.setTypeface(bm.o());
        textPaint2.setTextSize(bm.M(14.0f));
        paint2.setColor(-16777216);
        paint2.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.CLEAR));
    }

    public static TLRPC.Dialog c(long j, int i, int i2, boolean z, int[] iArr) {
        ArrayList W0;
        TLRPC.Dialog c;
        TLRPC.Dialog c2;
        mj7 s1 = mj7.s1(k5.a(glc.t0).a);
        SparseArray sparseArray = s1.w;
        iArr[0] = 0;
        iArr[1] = i;
        iArr[2] = i2;
        if (i2 != 0) {
            ri7 ri7Var = (ri7) s1.L0.get(i2);
            if (ri7Var == null) {
                return null;
            }
            W0 = ri7Var.k;
        } else {
            W0 = s1.W0(i);
        }
        for (int i3 = 0; i3 < W0.size(); i3++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i3);
            TLRPC.Chat M0 = s1.M0(Long.valueOf(-dialog.id));
            if (M0 != null && dialog.id != j && dialog.unread_count > 0 && si3.x(dialog) && !M0.megagroup && !s1.G2(dialog.id, false) && s1.E1(M0.restriction_reason) == null) {
                return dialog;
            }
        }
        if (!z) {
            return null;
        }
        if (i2 != 0) {
            for (int i4 = 0; i4 < s1.I0.size(); i4++) {
                int i5 = ((ri7) s1.I0.get(i4)).a;
                if (i2 != i5 && (c2 = c(j, i, i5, false, iArr)) != null) {
                    iArr[0] = 1;
                    return c2;
                }
            }
        }
        for (int i6 = 0; i6 < sparseArray.size(); i6++) {
            int keyAt = sparseArray.keyAt(i6);
            if (i != keyAt && (c = c(j, keyAt, 0, false, iArr)) != null) {
                iArr[0] = 1;
                return c;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:116:0x01ec  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0312  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x03a4  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x048e  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:155:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0148  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0496  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x050b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(Canvas canvas, es1 es1Var, float f, float f2) {
        float f3;
        float f4;
        TextPaint textPaint;
        Paint paint;
        int alpha;
        int i;
        int i2;
        float f5;
        yha yhaVar;
        float f6;
        float f7;
        float f8;
        float f9;
        float f10;
        float f11;
        int i3;
        float f12;
        u03 u03Var;
        RectF rectF;
        float f13;
        float f14;
        int i4;
        float f15;
        int i5;
        Paint paint2;
        qm qmVar;
        ImageReceiver imageReceiver;
        float f16;
        float f17;
        RectF rectF2;
        float z;
        int u0;
        TLRPC.TL_forumTopic tL_forumTopic;
        int u02;
        Canvas canvas2 = canvas;
        ayb aybVar = this.k0;
        u03 u03Var2 = this.d0;
        RectF rectF3 = u03Var2.f;
        if (this.b0 != es1Var) {
            this.b0 = es1Var;
            qm qmVar2 = this.m0;
            if (qmVar2 != null) {
                qmVar2.b(es1Var);
            }
        }
        u03Var2.F = es1Var;
        float M = bm.M(110.0f) * f;
        if (M < bm.M(8.0f)) {
            return;
        }
        float f18 = f < 0.2f ? 5.0f * f * f2 : f2;
        yha yhaVar2 = this.l0;
        yhaVar2.c(this.c, es1Var.getMeasuredHeight(), 0.0f, es1Var.getMeasuredHeight() - M);
        try {
            if (this.n0 != null && (tL_forumTopic = this.I) != null && tL_forumTopic.id == 1 && (u02 = eyb.u0(eyb.ld, aybVar)) != this.o0) {
                this.o0 = u02;
                this.n0.a(u02);
            }
            if (this.m0 == null || (u0 = eyb.u0(eyb.Tc, aybVar)) == this.p0) {
                f3 = 0.2f;
                f4 = 8.0f;
            } else {
                this.p0 = u0;
                f3 = 0.2f;
                try {
                    f4 = 8.0f;
                } catch (Exception e) {
                    e = e;
                    f4 = 8.0f;
                    cg4.g(e, true);
                    int u03 = eyb.u0(eyb.g1(aybVar) ? eyb.Ca : eyb.Tc, aybVar);
                    textPaint = this.f;
                    textPaint.setColor(u03);
                    paint = this.e;
                    paint.setColor(u03);
                    this.h.setColor(eyb.u0(eyb.Ge, aybVar));
                    int alpha2 = textPaint.getAlpha();
                    alpha = paint.getAlpha();
                    this.q0 = f18;
                    i = (int) (alpha2 * f18);
                    textPaint.setAlpha(i);
                    if (f >= 1.0f) {
                    }
                    i2 = alpha;
                    f5 = M;
                    yhaVar = yhaVar2;
                    boolean z2 = this.N;
                    if (f == 1.0f) {
                    }
                    f6 = this.c / 2.0f;
                    f7 = this.M * (-bm.M(4.0f));
                    if (this.S) {
                    }
                    float f19 = f8 / 2.0f;
                    float max = Math.max(0.0f, Math.min(this.d, (f19 - (bm.M(16.0f) * f)) - bm.M(4.0f)));
                    float max2 = (1.0f - this.L) * ((Math.max(0.0f, Math.min(this.d * f, f19 - (bm.M(f4) * f))) * 2.0f) - bm.N(16.0f));
                    float M2 = bm.M(56.0f);
                    f9 = this.L;
                    float f20 = max2 + (M2 * f9);
                    if (f9 >= 1.0f) {
                    }
                    float f21 = -f8;
                    f10 = f8;
                    float M3 = (this.L * (bm.M(56.0f) + f21)) + ((1.0f - this.L) * (-bm.M(f4)));
                    RectF rectF4 = bm.P;
                    yha yhaVar3 = yhaVar;
                    rectF4.set(f6 - max, f21, f6 + max, M3);
                    if (this.L > 0.0f) {
                    }
                    f11 = 1.0f;
                    if (this.X) {
                    }
                    float z3 = jo4.z(1.0f, f, bm.M(f4), f12 + bm.M(24.0f)) - (bm.M(36.0f) * this.L);
                    canvas2.save();
                    rectF4.inset(bm.M(1.0f), bm.M(1.0f));
                    canvas2.clipRect(rectF4);
                    f14 = this.L;
                    if (f14 > 0.0f) {
                    }
                    canvas2.save();
                    float M4 = (bm.M(24.0f) * f) / bm.O(24.0f);
                    canvas2.scale(M4, M4, f6, z3 - bm.M(20.0f));
                    canvas2.translate(f6 - bm.N(12.0f), z3 - bm.M(12.0f));
                    float f22 = f12;
                    i4 = i;
                    f15 = f7;
                    i5 = i2;
                    canvas2.drawLine(bm.O(12.5f), bm.O(4.0f), bm.O(12.5f), bm.O(22.0f), paint);
                    canvas.drawLine(bm.O(3.5f), bm.O(12.0f), bm.O(12.5f), bm.O(3.5f), paint);
                    canvas2 = canvas;
                    canvas2.drawLine(bm.O(21.5f), bm.O(12.0f), bm.O(12.5f), bm.O(3.5f), paint);
                    canvas2.restore();
                    if (this.S) {
                    }
                    canvas2.restore();
                    if (this.s != null) {
                        textPaint.setAlpha(i4);
                        float M5 = (((1.0f - this.L) * bm.M(20.0f)) - (bm.M(36.0f) * this.L)) + f15;
                        RectF rectF5 = bm.P;
                        float f23 = (r4 - this.y) / 2.0f;
                        rectF5.set(f23, M5, this.c - f23, this.s.getHeight() + M5);
                        rectF5.inset(-bm.M(f4), -bm.M(4.0f));
                        canvas2.drawRoundRect(rectF5, bm.M(15.0f), bm.M(15.0f), yhaVar.b(f18, 1));
                        canvas2.save();
                        canvas2.translate((this.c - this.y) / 2.0f, M5);
                        this.s.draw(canvas2);
                        canvas2.restore();
                    }
                    if (!this.S) {
                        float f24 = zu2.f((-f10) + bm.M(4.0f), this.L, (1.0f - this.L) * (((-bm.M(f4)) - (bm.N(f4) * f)) - f13), f15);
                        qmVar = this.m0;
                        if (qmVar != null) {
                        }
                        ImageReceiver imageReceiver2 = this.G;
                        imageReceiver = imageReceiver2;
                        imageReceiver.setAlpha(f18);
                        float f25 = f13 / 2.0f;
                        imageReceiver.q0((int) f25);
                        float f26 = f13;
                        imageReceiver.i0(f6 - f25, f24, f26, f26);
                        if (this.Y) {
                            ((i96) ((lp2) imageReceiver.t()).b).i = f;
                        }
                        if (this.L > 0.0f) {
                        }
                        imageReceiver.h(canvas2, null);
                        imageReceiver.setAlpha(1.0f);
                    }
                    textPaint.setAlpha(i3);
                    paint2.setAlpha(i5);
                }
                try {
                    this.m0.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
                } catch (Exception e2) {
                    e = e2;
                    cg4.g(e, true);
                    int u032 = eyb.u0(eyb.g1(aybVar) ? eyb.Ca : eyb.Tc, aybVar);
                    textPaint = this.f;
                    textPaint.setColor(u032);
                    paint = this.e;
                    paint.setColor(u032);
                    this.h.setColor(eyb.u0(eyb.Ge, aybVar));
                    int alpha22 = textPaint.getAlpha();
                    alpha = paint.getAlpha();
                    this.q0 = f18;
                    i = (int) (alpha22 * f18);
                    textPaint.setAlpha(i);
                    if (f >= 1.0f) {
                    }
                    i2 = alpha;
                    f5 = M;
                    yhaVar = yhaVar2;
                    boolean z22 = this.N;
                    if (f == 1.0f) {
                    }
                    f6 = this.c / 2.0f;
                    f7 = this.M * (-bm.M(4.0f));
                    if (this.S) {
                    }
                    float f192 = f8 / 2.0f;
                    float max3 = Math.max(0.0f, Math.min(this.d, (f192 - (bm.M(16.0f) * f)) - bm.M(4.0f)));
                    float max22 = (1.0f - this.L) * ((Math.max(0.0f, Math.min(this.d * f, f192 - (bm.M(f4) * f))) * 2.0f) - bm.N(16.0f));
                    float M22 = bm.M(56.0f);
                    f9 = this.L;
                    float f202 = max22 + (M22 * f9);
                    if (f9 >= 1.0f) {
                    }
                    float f212 = -f8;
                    f10 = f8;
                    float M32 = (this.L * (bm.M(56.0f) + f212)) + ((1.0f - this.L) * (-bm.M(f4)));
                    RectF rectF42 = bm.P;
                    yha yhaVar32 = yhaVar;
                    rectF42.set(f6 - max3, f212, f6 + max3, M32);
                    if (this.L > 0.0f) {
                    }
                    f11 = 1.0f;
                    if (this.X) {
                    }
                    float z32 = jo4.z(1.0f, f, bm.M(f4), f12 + bm.M(24.0f)) - (bm.M(36.0f) * this.L);
                    canvas2.save();
                    rectF42.inset(bm.M(1.0f), bm.M(1.0f));
                    canvas2.clipRect(rectF42);
                    f14 = this.L;
                    if (f14 > 0.0f) {
                    }
                    canvas2.save();
                    float M42 = (bm.M(24.0f) * f) / bm.O(24.0f);
                    canvas2.scale(M42, M42, f6, z32 - bm.M(20.0f));
                    canvas2.translate(f6 - bm.N(12.0f), z32 - bm.M(12.0f));
                    float f222 = f12;
                    i4 = i;
                    f15 = f7;
                    i5 = i2;
                    canvas2.drawLine(bm.O(12.5f), bm.O(4.0f), bm.O(12.5f), bm.O(22.0f), paint);
                    canvas.drawLine(bm.O(3.5f), bm.O(12.0f), bm.O(12.5f), bm.O(3.5f), paint);
                    canvas2 = canvas;
                    canvas2.drawLine(bm.O(21.5f), bm.O(12.0f), bm.O(12.5f), bm.O(3.5f), paint);
                    canvas2.restore();
                    if (this.S) {
                    }
                    canvas2.restore();
                    if (this.s != null) {
                    }
                    if (!this.S) {
                    }
                    textPaint.setAlpha(i3);
                    paint2.setAlpha(i5);
                }
            }
        } catch (Exception e3) {
            e = e3;
            f3 = 0.2f;
        }
        int u0322 = eyb.u0(eyb.g1(aybVar) ? eyb.Ca : eyb.Tc, aybVar);
        textPaint = this.f;
        textPaint.setColor(u0322);
        paint = this.e;
        paint.setColor(u0322);
        this.h.setColor(eyb.u0(eyb.Ge, aybVar));
        int alpha222 = textPaint.getAlpha();
        alpha = paint.getAlpha();
        this.q0 = f18;
        i = (int) (alpha222 * f18);
        textPaint.setAlpha(i);
        if ((f >= 1.0f || this.R >= 1.0f) && (f >= 1.0f || this.R != 1.0f)) {
            i2 = alpha;
            f5 = M;
            yhaVar = yhaVar2;
        } else {
            yhaVar = yhaVar2;
            long currentTimeMillis = System.currentTimeMillis();
            i2 = alpha;
            f5 = M;
            if (currentTimeMillis - this.Q > 100) {
                try {
                    es1Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                this.Q = currentTimeMillis;
            }
            this.R = f;
        }
        boolean z222 = this.N;
        if (f == 1.0f) {
            if (!z222) {
                this.N = true;
                this.O = true;
                d(true, es1Var);
                this.V = System.currentTimeMillis();
            }
        } else if (z222) {
            this.N = false;
            d(false, es1Var);
        }
        f6 = this.c / 2.0f;
        f7 = this.M * (-bm.M(4.0f));
        f8 = this.S ? f5 - f7 : f5;
        float f1922 = f8 / 2.0f;
        float max32 = Math.max(0.0f, Math.min(this.d, (f1922 - (bm.M(16.0f) * f)) - bm.M(4.0f)));
        float max222 = (1.0f - this.L) * ((Math.max(0.0f, Math.min(this.d * f, f1922 - (bm.M(f4) * f))) * 2.0f) - bm.N(16.0f));
        float M222 = bm.M(56.0f);
        f9 = this.L;
        float f2022 = max222 + (M222 * f9);
        if (f9 >= 1.0f || this.S) {
            float f2122 = -f8;
            f10 = f8;
            float M322 = (this.L * (bm.M(56.0f) + f2122)) + ((1.0f - this.L) * (-bm.M(f4)));
            RectF rectF422 = bm.P;
            yha yhaVar322 = yhaVar;
            rectF422.set(f6 - max32, f2122, f6 + max32, M322);
            if (this.L > 0.0f || this.S) {
                f11 = 1.0f;
            } else {
                float M6 = bm.M(16.0f) * this.L;
                rectF422.inset(M6, M6);
                f11 = 1.0f - this.L;
            }
            if (this.X) {
                this.r.reset();
                float width = rectF422.width() * f3;
                float width2 = rectF422.width() * 0.1f;
                float width3 = rectF422.width() * 0.03f;
                f12 = f2122;
                float f27 = width2 / 2.0f;
                float height = rectF422.height() - width2;
                i3 = alpha222;
                rectF = rectF3;
                this.r.moveTo(rectF422.right, rectF422.top + width + width2);
                float f28 = -width;
                this.r.rQuadTo(0.0f, f28, f28, f28);
                float f29 = width * 2.0f;
                float f30 = f27 * 2.0f;
                u03Var = u03Var2;
                this.r.rLineTo((((-(rectF422.width() - f29)) / 2.0f) + f30) - width3, 0.0f);
                float f31 = -f27;
                float f32 = f31 / 2.0f;
                float f33 = f31 * 2.0f;
                f13 = f2022;
                float f34 = (-width2) / 2.0f;
                this.r.rQuadTo(f32, 0.0f, f33, f34);
                this.r.rQuadTo(f32, f34, f33, f34);
                this.r.rLineTo(((-(rectF422.width() - f29)) / 2.0f) + f30 + width3, 0.0f);
                this.r.rQuadTo(f28, 0.0f, f28, width);
                this.r.rLineTo(0.0f, (height + width2) - f29);
                this.r.rQuadTo(0.0f, width, width, width);
                this.r.rLineTo(rectF422.width() - f29, 0.0f);
                this.r.rQuadTo(width, 0.0f, width, f28);
                this.r.rLineTo(0.0f, -(height - f29));
                this.r.close();
                yhaVar = yhaVar322;
                canvas2.drawPath(this.r, yhaVar.b(this.q0, 1));
            } else {
                i3 = alpha222;
                f12 = f2122;
                u03Var = u03Var2;
                rectF = rectF3;
                f13 = f2022;
                yhaVar = yhaVar322;
                float f35 = this.d;
                canvas2.drawRoundRect(rectF422, f35, f35, yhaVar.b(this.q0 * f11, 1));
            }
            float z322 = jo4.z(1.0f, f, bm.M(f4), f12 + bm.M(24.0f)) - (bm.M(36.0f) * this.L);
            canvas2.save();
            rectF422.inset(bm.M(1.0f), bm.M(1.0f));
            canvas2.clipRect(rectF422);
            f14 = this.L;
            if (f14 > 0.0f) {
                paint.setAlpha((int) ((1.0f - f14) * 255.0f));
            }
            canvas2.save();
            float M422 = (bm.M(24.0f) * f) / bm.O(24.0f);
            canvas2.scale(M422, M422, f6, z322 - bm.M(20.0f));
            canvas2.translate(f6 - bm.N(12.0f), z322 - bm.M(12.0f));
            float f2222 = f12;
            i4 = i;
            f15 = f7;
            i5 = i2;
            canvas2.drawLine(bm.O(12.5f), bm.O(4.0f), bm.O(12.5f), bm.O(22.0f), paint);
            canvas.drawLine(bm.O(3.5f), bm.O(12.0f), bm.O(12.5f), bm.O(3.5f), paint);
            canvas2 = canvas;
            canvas2.drawLine(bm.O(21.5f), bm.O(12.0f), bm.O(12.5f), bm.O(3.5f), paint);
            canvas2.restore();
            if (this.S) {
                float f36 = zu2.f(f2222 - bm.M(2.0f), this.L, (1.0f - this.L) * (((-bm.M(f4)) - (bm.N(f4) * f)) - f13), f15);
                paint.setAlpha(i5);
                canvas2.save();
                canvas2.scale(f, f, f6, bm.M(28.0f) + f36);
                float M7 = f36 + bm.M(28.0f);
                if (this.O) {
                    float f37 = this.P;
                    if (f37 < 1.0f) {
                        f37 += 0.07272727f;
                        this.P = f37;
                        if (f37 > 1.0f) {
                            this.P = 1.0f;
                            f37 = 1.0f;
                        }
                    }
                    float f38 = f37 > 0.5f ? 1.0f : f37 / 0.5f;
                    float f39 = f37 < 0.5f ? 0.0f : (f37 - 0.5f) / 0.5f;
                    canvas2.save();
                    canvas2.clipRect(rectF422);
                    canvas2.translate(f6 - bm.M(24.0f), M7 - bm.M(24.0f));
                    float M8 = bm.M(16.0f);
                    float M9 = bm.M(26.0f);
                    float M10 = bm.M(22.0f);
                    float M11 = bm.M(32.0f);
                    float M12 = bm.M(32.0f);
                    float M13 = bm.M(20.0f);
                    float f40 = 1.0f - f38;
                    canvas.drawLine(M8, M9, (M10 * f38) + (M8 * f40), (f38 * M11) + (f40 * M9), paint);
                    if (f39 > 0.0f) {
                        float f41 = 1.0f - f39;
                        float f42 = (M12 * f39) + (M10 * f41);
                        float f43 = (M13 * f39) + (f41 * M11);
                        canvas2 = canvas;
                        canvas2.drawLine(M10, M11, f42, f43, paint);
                    } else {
                        canvas2 = canvas;
                    }
                    paint2 = paint;
                    canvas2.restore();
                } else {
                    paint2 = paint;
                }
                canvas2.restore();
            } else {
                paint2 = paint;
            }
            canvas2.restore();
        } else {
            i3 = alpha222;
            f10 = f8;
            i4 = i;
            u03Var = u03Var2;
            rectF = rectF3;
            f13 = f2022;
            i5 = i2;
            f15 = f7;
            paint2 = paint;
        }
        if (this.s != null && this.L > 0.0f) {
            textPaint.setAlpha(i4);
            float M52 = (((1.0f - this.L) * bm.M(20.0f)) - (bm.M(36.0f) * this.L)) + f15;
            RectF rectF52 = bm.P;
            float f232 = (r4 - this.y) / 2.0f;
            rectF52.set(f232, M52, this.c - f232, this.s.getHeight() + M52);
            rectF52.inset(-bm.M(f4), -bm.M(4.0f));
            canvas2.drawRoundRect(rectF52, bm.M(15.0f), bm.M(15.0f), yhaVar.b(f18, 1));
            canvas2.save();
            canvas2.translate((this.c - this.y) / 2.0f, M52);
            this.s.draw(canvas2);
            canvas2.restore();
        }
        if (!this.S && f13 > 0.0f) {
            float f242 = zu2.f((-f10) + bm.M(4.0f), this.L, (1.0f - this.L) * (((-bm.M(f4)) - (bm.N(f4) * f)) - f13), f15);
            qmVar = this.m0;
            if (qmVar != null || (imageReceiver2 = qmVar.k) == null) {
                ImageReceiver imageReceiver22 = this.G;
            }
            imageReceiver = imageReceiver22;
            imageReceiver.setAlpha(f18);
            float f252 = f13 / 2.0f;
            imageReceiver.q0((int) f252);
            float f262 = f13;
            imageReceiver.i0(f6 - f252, f242, f262, f262);
            if (this.Y && imageReceiver.t() != null && (imageReceiver.t() instanceof lp2) && (((lp2) imageReceiver.t()).b instanceof i96)) {
                ((i96) ((lp2) imageReceiver.t()).b).i = f;
            }
            if (this.L > 0.0f || !this.c0) {
                imageReceiver.h(canvas2, null);
            } else {
                float f44 = imageReceiver.L0;
                float f45 = imageReceiver.M0;
                canvas2.saveLayerAlpha(f44, f45, imageReceiver.N0 + f44, imageReceiver.O0 + f45, sv7.d4, 31);
                imageReceiver.h(canvas2, null);
                float f46 = this.L;
                u03 u03Var3 = u03Var;
                u03Var3.e(u03Var3.r);
                canvas2.scale(f46, f46, (u03Var3.r / 2.0f) + u03Var3.z + bm.M(12.0f) + f6, (f242 - bm.M(6.0f)) + bm.M(14.0f));
                canvas2.translate(bm.M(12.0f) + f6, f242 - bm.M(6.0f));
                float f47 = u03Var3.k;
                if (f47 != 1.0f) {
                    int i6 = u03Var3.c;
                    f16 = 6.0f;
                    if (i6 == 0 || i6 == 1) {
                        f17 = 14.0f;
                        rectF2 = rectF;
                        u03Var3.e(u03Var3.r);
                        float M14 = (u03Var3.w - bm.M(23.0f)) / 2.0f;
                        float f48 = u03Var3.A;
                        rectF2.set(f48, M14, u03Var3.r + f48 + bm.M(11.0f), bm.M(23.0f) + M14);
                    } else {
                        float f49 = f47 * 2.0f;
                        if (f49 > 1.0f) {
                            f49 = 1.0f;
                        }
                        float M15 = (u03Var3.w - bm.M(23.0f)) / 2.0f;
                        int i7 = u03Var3.r;
                        int i8 = u03Var3.q;
                        if (i7 == i8) {
                            z = i7;
                            f17 = 14.0f;
                        } else {
                            f17 = 14.0f;
                            z = jo4.z(1.0f, f49, i8, i7 * f49);
                        }
                        u03Var3.e(z);
                        float f50 = u03Var3.A;
                        rectF2 = rectF;
                        rectF2.set(f50, M15, z + f50 + bm.M(11.0f), bm.M(23.0f) + M15);
                    }
                } else {
                    f16 = 6.0f;
                    f17 = 14.0f;
                    rectF2 = rectF;
                    u03Var3.e(u03Var3.r);
                    float M16 = (u03Var3.w - bm.M(23.0f)) / 2.0f;
                    float f51 = u03Var3.A;
                    rectF2.set(f51, M16, u03Var3.r + f51 + bm.M(11.0f), bm.M(23.0f) + M16);
                }
                rectF2.inset(-bm.M(2.0f), -bm.M(2.0f));
                canvas2.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.n);
                canvas2.restore();
                canvas2.save();
                float f52 = this.L;
                u03Var3.e(u03Var3.r);
                canvas2.scale(f52, f52, (u03Var3.r / 2.0f) + u03Var3.z + bm.M(12.0f) + f6, (f242 - bm.M(f16)) + bm.M(f17));
                canvas2.translate(f6 + bm.M(12.0f), f242 - bm.M(f16));
                u03Var3.d = yhaVar.b(f18, 1);
                u03Var3.a(canvas2);
                canvas2.restore();
            }
            imageReceiver.setAlpha(1.0f);
        }
        textPaint.setAlpha(i3);
        paint2.setAlpha(i5);
    }

    public final void b(Canvas canvas, int i, int i2) {
        int i3 = eyb.Gl;
        ayb aybVar = this.k0;
        int u0 = eyb.u0(i3, aybVar);
        TextPaint textPaint = this.h;
        textPaint.setColor(u0);
        Paint c = aybVar != null ? aybVar.c("paintChatComposeBackground") : null;
        if (c == null) {
            c = eyb.U0("paintChatComposeBackground");
        }
        int alpha = c.getAlpha();
        int alpha2 = textPaint.getAlpha();
        c.setAlpha((int) (alpha * this.T));
        if (this.w != null) {
            float f = this.L;
            if (f < 1.0f) {
                textPaint.setAlpha((int) ((1.0f - f) * alpha2 * this.T));
                float height = ((((i2 - i) - this.w.getHeight()) / 2.0f) + i) - (bm.M(10.0f) * this.L);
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
                float M = ((1.0f - this.L) * bm.M(10.0f)) + (((i2 - i) - this.x.getHeight()) / 2.0f) + i;
                canvas.save();
                canvas.translate((this.c - this.F) / 2.0f, M);
                this.x.draw(canvas);
                canvas.restore();
            }
        }
        textPaint.setAlpha(alpha2);
        c.setAlpha(alpha);
    }

    public final void d(boolean z, final es1 es1Var) {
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
            ofFloat.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: gf2
                public final /* synthetic */ hf2 b;

                {
                    this.b = this;
                }

                @Override // android.animation.ValueAnimator.AnimatorUpdateListener
                public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                    byte b5 = b4;
                    es1 es1Var2 = es1Var;
                    hf2 hf2Var = this.b;
                    switch (b5) {
                        case 0:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            hf2Var.U.invalidate();
                            break;
                        case 1:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            break;
                        case 2:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            break;
                        case 3:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            es1Var2.invalidate();
                            break;
                        default:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            hf2Var.U.invalidate();
                            es1Var2.invalidate();
                            break;
                    }
                }
            });
            ofFloat.setInterpolator(f73.f);
            ofFloat.setDuration(220L);
            AnimatorSet animatorSet2 = new AnimatorSet();
            this.K = animatorSet2;
            animatorSet2.playTogether(ofFloat);
            this.K.start();
            return;
        }
        ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f, 1.0f);
        ofFloat2.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: gf2
            public final /* synthetic */ hf2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b5 = b2;
                es1 es1Var2 = es1Var;
                hf2 hf2Var = this.b;
                switch (b5) {
                    case 0:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        hf2Var.U.invalidate();
                        break;
                    case 1:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        break;
                    case 2:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        break;
                    case 3:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        break;
                    default:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        hf2Var.U.invalidate();
                        es1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat2.setInterpolator(f73.h);
        ofFloat2.setDuration(250L);
        this.M = 0.0f;
        ValueAnimator ofFloat3 = ValueAnimator.ofFloat(0.0f, 1.0f);
        ofFloat3.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: gf2
            public final /* synthetic */ hf2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b5 = b;
                es1 es1Var2 = es1Var;
                hf2 hf2Var = this.b;
                switch (b5) {
                    case 0:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        hf2Var.U.invalidate();
                        break;
                    case 1:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        break;
                    case 2:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        break;
                    case 3:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        break;
                    default:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        hf2Var.U.invalidate();
                        es1Var2.invalidate();
                        break;
                }
            }
        });
        f73 f73Var = f73.j;
        ofFloat3.setInterpolator(f73Var);
        ofFloat3.setDuration(180L);
        ValueAnimator ofFloat4 = ValueAnimator.ofFloat(1.0f, -0.5f);
        ofFloat4.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: gf2
            public final /* synthetic */ hf2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b5 = b3;
                es1 es1Var2 = es1Var;
                hf2 hf2Var = this.b;
                switch (b5) {
                    case 0:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        hf2Var.U.invalidate();
                        break;
                    case 1:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        break;
                    case 2:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        break;
                    case 3:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        break;
                    default:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        hf2Var.U.invalidate();
                        es1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat4.setInterpolator(f73Var);
        ofFloat4.setDuration(120L);
        ValueAnimator ofFloat5 = ValueAnimator.ofFloat(-0.5f, 0.0f);
        final byte b5 = 3;
        ofFloat5.addUpdateListener(new ValueAnimator.AnimatorUpdateListener(this) { // from class: gf2
            public final /* synthetic */ hf2 b;

            {
                this.b = this;
            }

            @Override // android.animation.ValueAnimator.AnimatorUpdateListener
            public final void onAnimationUpdate(ValueAnimator valueAnimator) {
                byte b52 = b5;
                es1 es1Var2 = es1Var;
                hf2 hf2Var = this.b;
                switch (b52) {
                    case 0:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        hf2Var.U.invalidate();
                        break;
                    case 1:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        break;
                    case 2:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        break;
                    case 3:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        es1Var2.invalidate();
                        break;
                    default:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        hf2Var.U.invalidate();
                        es1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat5.setInterpolator(f73Var);
        ofFloat5.setDuration(100L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.K = animatorSet3;
        animatorSet3.addListener(new v5((Object) this, (Object) es1Var, (byte) 17));
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playSequentially(ofFloat3, ofFloat4, ofFloat5);
        this.K.playTogether(ofFloat2, animatorSet4);
        this.K.start();
    }

    @Override // ov7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.Dialog dialog;
        if (this.a0 == 0 || (dialog = (TLRPC.Dialog) mj7.s1(this.f0).T.f(this.a0)) == null) {
            return;
        }
        int i3 = dialog.unread_count;
        this.d0.c(i3, true);
        this.c0 = i3 > 0;
        es1 es1Var = this.b0;
        if (es1Var != null) {
            es1Var.invalidate();
        }
    }

    public final void e() {
        this.W = false;
        this.I = null;
        long j = this.j0;
        int i = this.g0;
        int i2 = this.h0;
        int[] iArr = this.e0;
        TLRPC.Dialog c = c(j, i, i2, true, iArr);
        if (c == null) {
            this.H = null;
            this.X = false;
            this.S = true;
            return;
        }
        this.a0 = c.id;
        this.X = iArr[0] == 1;
        this.a = iArr[1];
        this.b = iArr[2];
        this.S = false;
        int i3 = this.f0;
        TLRPC.Chat M0 = mj7.s1(i3).M0(Long.valueOf(-c.id));
        this.H = M0;
        if (M0 == null) {
            this.H = mj7.s1(i3).M0(Long.valueOf(c.id));
        }
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.p(this.H);
        this.G.d0(tt5.a(1, this.H), "50_50", ad0Var, null, glc.h(0).f(), 0);
        mj7.s1(i3).r0(c.id, 0, null);
        int i4 = c.unread_count;
        this.d0.c(i4, false);
        this.c0 = i4 > 0;
    }

    public final void f(TLRPC.Chat chat) {
        if (chat == null) {
            e();
            return;
        }
        this.a0 = -chat.id;
        int[] iArr = this.e0;
        this.X = iArr[0] == 1;
        this.a = iArr[1];
        this.b = iArr[2];
        this.S = false;
        this.H = chat;
        ad0 ad0Var = new ad0((ayb) null);
        ad0Var.p(this.H);
        this.G.d0(tt5.a(1, this.H), "50_50", ad0Var, null, glc.h(0).f(), 0);
        int i = this.f0;
        mj7.s1(i).r0(-chat.id, 0, null);
        TLRPC.Dialog S0 = mj7.s1(i).S0(-chat.id);
        int i2 = S0 == null ? 0 : S0.unread_count;
        this.d0.c(i2, false);
        this.c0 = i2 > 0;
        this.W = true;
        this.I = null;
    }

    public final void g() {
        TLRPC.TL_forumTopic tL_forumTopic;
        qm qmVar;
        es1 es1Var;
        es1 es1Var2;
        qm qmVar2;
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
        ArrayList l = mj7.s1(i).j4.l(j);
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
        ayb aybVar = this.k0;
        if (i3 == 1) {
            es1 es1Var3 = this.b0;
            if (es1Var3 != null && (qmVar2 = this.m0) != null) {
                qmVar2.o(es1Var3);
            }
            this.m0 = null;
            Context context = this.U.getContext();
            int i4 = eyb.ld;
            os4 c = ps4.c(context, 1.0f, eyb.u0(i4, aybVar), true);
            this.n0 = c != null ? c : null;
            this.o0 = eyb.u0(i4, aybVar);
            imageReceiver.g0(c);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            qm qmVar3 = this.m0;
            if (qmVar3 == null || qmVar3.h() != tL_forumTopic.icon_emoji_id) {
                qm qmVar4 = this.m0;
                if (qmVar4 != null && (es1Var = this.b0) != null) {
                    qmVar4.o(es1Var);
                }
                qm qmVar5 = new qm(22, i, tL_forumTopic.icon_emoji_id);
                this.m0 = qmVar5;
                int u0 = eyb.u0(eyb.Tc, aybVar);
                this.p0 = u0;
                qmVar5.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            qm qmVar6 = this.m0;
            if (qmVar6 != null && (es1Var2 = this.b0) != null) {
                qmVar6.b(es1Var2);
            }
            imageReceiver.g0(null);
        } else {
            es1 es1Var4 = this.b0;
            if (es1Var4 != null && (qmVar = this.m0) != null) {
                qmVar.o(es1Var4);
            }
            this.m0 = null;
            imageReceiver.g0(ps4.e(tL_forumTopic));
        }
        int i5 = tL_forumTopic.unread_count;
        this.d0.c(i5, false);
        this.c0 = i5 > 0;
    }
}
