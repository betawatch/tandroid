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

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final class hf2 implements tw7 {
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
    public ep1 Z;
    public int a;
    public long a0;
    public int b;
    public yr1 b0;
    public int c;
    public boolean c0;
    public float d;
    public final r03 d0;
    public final Paint e;
    public final int[] e0;
    public final TextPaint f;
    public final int f0;
    public final int g0;
    public final TextPaint h;
    public final int h0;
    public final long i0;
    public final long j0;
    public final k0c k0;
    public final wja l0;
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

    public hf2(int i, View view, long j, int i2, int i3, long j2, k0c k0cVar) {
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
        r03 r03Var = new r03(null, null, true);
        this.d0 = r03Var;
        this.e0 = new int[3];
        this.q0 = 1.0f;
        this.U = view;
        this.f0 = i;
        this.j0 = j;
        this.g0 = i2;
        this.h0 = i3;
        this.i0 = j2;
        this.Y = pk7.u1(i).w2(j);
        this.k0 = k0cVar;
        this.l0 = new wja(k0cVar);
        this.G = new ImageReceiver(view);
        paint.setStrokeWidth(bm.O(2.8f));
        paint.setStrokeCap(Paint.Cap.ROUND);
        r03Var.y = 3;
        r03Var.G = (byte) 1;
        r03Var.e = textPaint;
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
        pk7 u1 = pk7.u1(k5.a(znc.t0).a);
        SparseArray sparseArray = u1.w;
        iArr[0] = 0;
        iArr[1] = i;
        iArr[2] = i2;
        if (i2 != 0) {
            vj7 vj7Var = (vj7) u1.L0.get(i2);
            if (vj7Var == null) {
                return null;
            }
            W0 = vj7Var.k;
        } else {
            W0 = u1.W0(i);
        }
        for (int i3 = 0; i3 < W0.size(); i3++) {
            TLRPC.Dialog dialog = (TLRPC.Dialog) W0.get(i3);
            TLRPC.Chat M0 = u1.M0(Long.valueOf(-dialog.id));
            if (M0 != null && dialog.id != j && dialog.unread_count > 0 && qi3.x(dialog) && !M0.megagroup && !u1.H2(dialog.id, false) && u1.G1(M0.restriction_reason) == null) {
                return dialog;
            }
        }
        if (!z) {
            return null;
        }
        if (i2 != 0) {
            for (int i4 = 0; i4 < u1.I0.size(); i4++) {
                int i5 = ((vj7) u1.I0.get(i4)).a;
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

    public final void a(Canvas canvas, yr1 yr1Var, float f, float f2) {
        float f3;
        float f4;
        TextPaint textPaint;
        int i;
        float f5;
        float f6;
        r03 r03Var;
        RectF rectF;
        float f7;
        int i2;
        int i3;
        float f8;
        Paint paint;
        int i4;
        float f9;
        float f10;
        TextPaint textPaint2;
        ImageReceiver imageReceiver;
        float f11;
        float f12;
        RectF rectF2;
        float z;
        int u0;
        TLRPC.TL_forumTopic tL_forumTopic;
        int u02;
        Canvas canvas2 = canvas;
        k0c k0cVar = this.k0;
        r03 r03Var2 = this.d0;
        RectF rectF3 = r03Var2.f;
        if (this.b0 != yr1Var) {
            this.b0 = yr1Var;
            qm qmVar = this.m0;
            if (qmVar != null) {
                qmVar.b(yr1Var);
            }
        }
        r03Var2.F = yr1Var;
        float M = bm.M(110.0f) * f;
        if (M < bm.M(8.0f)) {
            return;
        }
        float f13 = f < 0.2f ? 5.0f * f * f2 : f2;
        try {
            if (this.n0 != null && (tL_forumTopic = this.I) != null && tL_forumTopic.id == 1 && (u02 = p0c.u0(p0c.ld, k0cVar)) != this.o0) {
                this.o0 = u02;
                this.n0.a(u02);
            }
            if (this.m0 != null && (u0 = p0c.u0(p0c.Tc, k0cVar)) != this.p0) {
                this.p0 = u0;
                this.m0.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
        } catch (Exception e) {
            zf4.g(e, true);
        }
        int u03 = p0c.u0(p0c.g1(k0cVar) ? p0c.Ca : p0c.Tc, k0cVar);
        TextPaint textPaint3 = this.f;
        textPaint3.setColor(u03);
        Paint paint2 = this.e;
        paint2.setColor(u03);
        this.h.setColor(p0c.u0(p0c.Ge, k0cVar));
        int alpha = textPaint3.getAlpha();
        int alpha2 = paint2.getAlpha();
        this.q0 = f13;
        int i5 = (int) (alpha * f13);
        textPaint3.setAlpha(i5);
        if ((f < 1.0f || this.R >= 1.0f) && (f >= 1.0f || this.R != 1.0f)) {
            f3 = 1.0f;
            f4 = f13;
            textPaint = textPaint3;
        } else {
            f3 = 1.0f;
            f4 = f13;
            long currentTimeMillis = System.currentTimeMillis();
            textPaint = textPaint3;
            if (currentTimeMillis - this.Q > 100) {
                try {
                    yr1Var.performHapticFeedback(3, 2);
                } catch (Exception unused) {
                }
                this.Q = currentTimeMillis;
            }
            this.R = f;
        }
        boolean z2 = this.N;
        if (f == 1.0f) {
            if (!z2) {
                this.N = true;
                this.O = true;
                e(true, yr1Var);
                this.V = System.currentTimeMillis();
            }
        } else if (z2) {
            this.N = false;
            e(false, yr1Var);
        }
        float f14 = this.c / 2.0f;
        float f15 = this.M * (-bm.M(4.0f));
        if (this.S) {
            M -= f15;
        }
        float f16 = M;
        float f17 = f16 / 2.0f;
        float max = Math.max(0.0f, Math.min(this.d, (f17 - (bm.M(16.0f) * f)) - bm.M(4.0f)));
        float max2 = (f3 - this.L) * ((Math.max(0.0f, Math.min(this.d * f, f17 - (bm.M(8.0f) * f))) * 2.0f) - bm.N(16.0f));
        float M2 = bm.M(56.0f);
        float f18 = this.L;
        float f19 = (M2 * f18) + max2;
        wja wjaVar = this.l0;
        if (f18 < f3 || this.S) {
            float f20 = -f16;
            float M3 = (this.L * (bm.M(56.0f) + f20)) + ((f3 - this.L) * (-bm.M(8.0f)));
            RectF rectF4 = bm.P;
            i = alpha;
            rectF4.set(f14 - max, f20, f14 + max, M3);
            if (this.L <= 0.0f || this.S) {
                f5 = f3;
            } else {
                float M4 = bm.M(16.0f) * this.L;
                rectF4.inset(M4, M4);
                f5 = f3 - this.L;
            }
            if (this.X) {
                this.r.reset();
                float width = rectF4.width() * 0.2f;
                float width2 = rectF4.width() * 0.1f;
                float width3 = rectF4.width() * 0.03f;
                float f21 = width2 / 2.0f;
                float height = rectF4.height() - width2;
                f6 = f20;
                rectF = rectF3;
                r03Var = r03Var2;
                this.r.moveTo(rectF4.right, rectF4.top + width + width2);
                float f22 = -width;
                this.r.rQuadTo(0.0f, f22, f22, f22);
                float f23 = width * 2.0f;
                float f24 = f21 * 2.0f;
                f7 = f19;
                this.r.rLineTo((((-(rectF4.width() - f23)) / 2.0f) + f24) - width3, 0.0f);
                float f25 = -f21;
                float f26 = f25 / 2.0f;
                float f27 = f25 * 2.0f;
                i2 = alpha2;
                float f28 = (-width2) / 2.0f;
                this.r.rQuadTo(f26, 0.0f, f27, f28);
                this.r.rQuadTo(f26, f28, f27, f28);
                this.r.rLineTo(((-(rectF4.width() - f23)) / 2.0f) + f24 + width3, 0.0f);
                this.r.rQuadTo(f22, 0.0f, f22, width);
                this.r.rLineTo(0.0f, (height + width2) - f23);
                this.r.rQuadTo(0.0f, width, width, width);
                this.r.rLineTo(rectF4.width() - f23, 0.0f);
                this.r.rQuadTo(width, 0.0f, width, f22);
                this.r.rLineTo(0.0f, -(height - f23));
                this.r.close();
                canvas2.drawPath(this.r, wjaVar.b(this.q0, 1));
            } else {
                f6 = f20;
                r03Var = r03Var2;
                rectF = rectF3;
                f7 = f19;
                i2 = alpha2;
                float f29 = this.d;
                canvas2.drawRoundRect(rectF4, f29, f29, wjaVar.b(this.q0 * f5, 1));
            }
            float f30 = f3;
            float z3 = ho4.z(f30, f, bm.M(8.0f), f6 + bm.M(24.0f)) - (bm.M(36.0f) * this.L);
            canvas2.save();
            rectF4.inset(bm.M(f30), bm.M(f30));
            canvas2.clipRect(rectF4);
            float f31 = this.L;
            if (f31 > 0.0f) {
                paint2.setAlpha((int) ((f30 - f31) * 255.0f));
            }
            canvas2.save();
            float M5 = (bm.M(24.0f) * f) / bm.O(24.0f);
            canvas2.scale(M5, M5, f14, z3 - bm.M(20.0f));
            canvas2.translate(f14 - bm.N(12.0f), z3 - bm.M(12.0f));
            i3 = i5;
            f8 = f16;
            canvas2.drawLine(bm.O(12.5f), bm.O(4.0f), bm.O(12.5f), bm.O(22.0f), paint2);
            canvas.drawLine(bm.O(3.5f), bm.O(12.0f), bm.O(12.5f), bm.O(3.5f), paint2);
            canvas2 = canvas;
            canvas2.drawLine(bm.O(21.5f), bm.O(12.0f), bm.O(12.5f), bm.O(3.5f), paint2);
            canvas2.restore();
            if (this.S) {
                float f32 = xu2.f(f6 - bm.M(2.0f), this.L, (1.0f - this.L) * (((-bm.M(8.0f)) - (bm.N(8.0f) * f)) - f7), f15);
                i4 = i2;
                paint2.setAlpha(i4);
                canvas2.save();
                canvas2.scale(f, f, f14, bm.M(28.0f) + f32);
                float M6 = f32 + bm.M(28.0f);
                if (this.O) {
                    float f33 = this.P;
                    if (f33 < 1.0f) {
                        f33 += 0.07272727f;
                        this.P = f33;
                        if (f33 > 1.0f) {
                            this.P = 1.0f;
                            f33 = 1.0f;
                        }
                    }
                    float f34 = f33 > 0.5f ? 1.0f : f33 / 0.5f;
                    float f35 = f33 < 0.5f ? 0.0f : (f33 - 0.5f) / 0.5f;
                    canvas2.save();
                    canvas2.clipRect(rectF4);
                    canvas2.translate(f14 - bm.M(24.0f), M6 - bm.M(24.0f));
                    float M7 = bm.M(16.0f);
                    float M8 = bm.M(26.0f);
                    float M9 = bm.M(22.0f);
                    float M10 = bm.M(32.0f);
                    float M11 = bm.M(32.0f);
                    float M12 = bm.M(20.0f);
                    float f36 = 1.0f - f34;
                    canvas2.drawLine(M7, M8, (M9 * f34) + (M7 * f36), (f34 * M10) + (f36 * M8), paint2);
                    if (f35 > 0.0f) {
                        float f37 = 1.0f - f35;
                        float f38 = (M11 * f35) + (M9 * f37);
                        float f39 = (M12 * f35) + (f37 * M10);
                        canvas2 = canvas;
                        canvas2.drawLine(M9, M10, f38, f39, paint2);
                    } else {
                        canvas2 = canvas;
                    }
                    paint = paint2;
                    canvas2.restore();
                } else {
                    paint = paint2;
                }
                canvas2.restore();
            } else {
                paint = paint2;
                i4 = i2;
            }
            canvas2.restore();
        } else {
            i = alpha;
            paint = paint2;
            r03Var = r03Var2;
            rectF = rectF3;
            f7 = f19;
            i4 = alpha2;
            f8 = f16;
            i3 = i5;
        }
        if (this.s == null || this.L <= 0.0f) {
            f9 = f4;
            f10 = f14;
            textPaint2 = textPaint;
        } else {
            textPaint2 = textPaint;
            textPaint2.setAlpha(i3);
            float M13 = (((1.0f - this.L) * bm.M(20.0f)) - (bm.M(36.0f) * this.L)) + f15;
            RectF rectF5 = bm.P;
            float f40 = (r5 - this.y) / 2.0f;
            rectF5.set(f40, M13, this.c - f40, this.s.getHeight() + M13);
            rectF5.inset(-bm.M(8.0f), -bm.M(4.0f));
            f9 = f4;
            f10 = f14;
            canvas2.drawRoundRect(rectF5, bm.M(15.0f), bm.M(15.0f), wjaVar.b(f9, 1));
            canvas2.save();
            canvas2.translate((this.c - this.y) / 2.0f, M13);
            this.s.draw(canvas2);
            canvas2.restore();
        }
        if (!this.S && f7 > 0.0f) {
            float f41 = xu2.f((-f8) + bm.M(4.0f), this.L, (1.0f - this.L) * (((-bm.M(8.0f)) - (bm.N(8.0f) * f)) - f7), f15);
            qm qmVar2 = this.m0;
            if (qmVar2 == null || (imageReceiver = qmVar2.k) == null) {
                imageReceiver = this.G;
            }
            ImageReceiver imageReceiver2 = imageReceiver;
            imageReceiver2.setAlpha(f9);
            float f42 = f7 / 2.0f;
            imageReceiver2.o0((int) f42);
            float f43 = f7;
            imageReceiver2.g0(f10 - f42, f41, f43, f43);
            if (this.Y && imageReceiver2.s() != null && (imageReceiver2.s() instanceof jp2) && (((jp2) imageReceiver2.s()).b instanceof w96)) {
                ((w96) ((jp2) imageReceiver2.s()).b).i = f;
            }
            if (this.L <= 0.0f || !this.c0) {
                imageReceiver2.g(canvas2);
            } else {
                float f44 = imageReceiver2.L0;
                float f45 = imageReceiver2.M0;
                canvas2.saveLayerAlpha(f44, f45, imageReceiver2.N0 + f44, imageReceiver2.O0 + f45, xw7.d4, 31);
                imageReceiver2.g(canvas2);
                float f46 = this.L;
                r03 r03Var3 = r03Var;
                r03Var3.e(r03Var3.r);
                canvas2.scale(f46, f46, (r03Var3.r / 2.0f) + r03Var3.z + f10 + bm.M(12.0f), (f41 - bm.M(6.0f)) + bm.M(14.0f));
                canvas2.translate(f10 + bm.M(12.0f), f41 - bm.M(6.0f));
                float f47 = r03Var3.k;
                if (f47 != 1.0f) {
                    int i6 = r03Var3.c;
                    f11 = 6.0f;
                    if (i6 == 0 || i6 == 1) {
                        f12 = 14.0f;
                        rectF2 = rectF;
                        r03Var3.e(r03Var3.r);
                        float M14 = (r03Var3.w - bm.M(23.0f)) / 2.0f;
                        float f48 = r03Var3.A;
                        rectF2.set(f48, M14, r03Var3.r + f48 + bm.M(11.0f), bm.M(23.0f) + M14);
                    } else {
                        float f49 = f47 * 2.0f;
                        if (f49 > 1.0f) {
                            f49 = 1.0f;
                        }
                        float M15 = (r03Var3.w - bm.M(23.0f)) / 2.0f;
                        int i7 = r03Var3.r;
                        int i8 = r03Var3.q;
                        if (i7 == i8) {
                            z = i7;
                            f12 = 14.0f;
                        } else {
                            f12 = 14.0f;
                            z = ho4.z(1.0f, f49, i8, i7 * f49);
                        }
                        r03Var3.e(z);
                        float f50 = r03Var3.A;
                        rectF2 = rectF;
                        rectF2.set(f50, M15, z + f50 + bm.M(11.0f), bm.M(23.0f) + M15);
                    }
                } else {
                    f11 = 6.0f;
                    f12 = 14.0f;
                    rectF2 = rectF;
                    r03Var3.e(r03Var3.r);
                    float M16 = (r03Var3.w - bm.M(23.0f)) / 2.0f;
                    float f51 = r03Var3.A;
                    rectF2.set(f51, M16, r03Var3.r + f51 + bm.M(11.0f), bm.M(23.0f) + M16);
                }
                rectF2.inset(-bm.M(2.0f), -bm.M(2.0f));
                canvas2.drawRoundRect(rectF2, rectF2.height() / 2.0f, rectF2.height() / 2.0f, this.n);
                canvas2.restore();
                canvas2.save();
                float f52 = this.L;
                r03Var3.e(r03Var3.r);
                canvas2.scale(f52, f52, (r03Var3.r / 2.0f) + r03Var3.z + f10 + bm.M(12.0f), (f41 - bm.M(f11)) + bm.M(f12));
                canvas2.translate(f10 + bm.M(12.0f), f41 - bm.M(f11));
                r03Var3.d = wjaVar.b(f9, 1);
                r03Var3.a(canvas2);
                canvas2.restore();
            }
            imageReceiver2.setAlpha(1.0f);
        }
        textPaint2.setAlpha(i);
        paint.setAlpha(i4);
    }

    public final void b(Canvas canvas, int i, int i2) {
        int i3 = p0c.Gl;
        k0c k0cVar = this.k0;
        int u0 = p0c.u0(i3, k0cVar);
        TextPaint textPaint = this.h;
        textPaint.setColor(u0);
        Paint c = k0cVar != null ? k0cVar.c("paintChatComposeBackground") : null;
        if (c == null) {
            c = p0c.V0("paintChatComposeBackground");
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

    public final boolean d() {
        return this.T > 0.0f && !this.S;
    }

    @Override // tw7
    public final void didReceivedNotification(int i, int i2, Object... objArr) {
        TLRPC.Dialog dialog;
        if (this.a0 == 0 || (dialog = (TLRPC.Dialog) pk7.u1(this.f0).T.f(this.a0)) == null) {
            return;
        }
        int i3 = dialog.unread_count;
        this.d0.c(i3, true);
        this.c0 = i3 > 0;
        yr1 yr1Var = this.b0;
        if (yr1Var != null) {
            yr1Var.invalidate();
        }
    }

    public final void e(boolean z, final yr1 yr1Var) {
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
                    yr1 yr1Var2 = yr1Var;
                    hf2 hf2Var = this.b;
                    switch (b5) {
                        case 0:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            hf2Var.U.invalidate();
                            break;
                        case 1:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            break;
                        case 2:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            break;
                        case 3:
                            hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            yr1Var2.invalidate();
                            break;
                        default:
                            hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                            hf2Var.U.invalidate();
                            yr1Var2.invalidate();
                            break;
                    }
                }
            });
            ofFloat.setInterpolator(a73.f);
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
                yr1 yr1Var2 = yr1Var;
                hf2 hf2Var = this.b;
                switch (b5) {
                    case 0:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        hf2Var.U.invalidate();
                        break;
                    case 1:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        break;
                    case 2:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        break;
                    case 3:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        break;
                    default:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        hf2Var.U.invalidate();
                        yr1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat2.setInterpolator(a73.h);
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
                yr1 yr1Var2 = yr1Var;
                hf2 hf2Var = this.b;
                switch (b5) {
                    case 0:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        hf2Var.U.invalidate();
                        break;
                    case 1:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        break;
                    case 2:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        break;
                    case 3:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        break;
                    default:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        hf2Var.U.invalidate();
                        yr1Var2.invalidate();
                        break;
                }
            }
        });
        a73 a73Var = a73.j;
        ofFloat3.setInterpolator(a73Var);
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
                yr1 yr1Var2 = yr1Var;
                hf2 hf2Var = this.b;
                switch (b5) {
                    case 0:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        hf2Var.U.invalidate();
                        break;
                    case 1:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        break;
                    case 2:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        break;
                    case 3:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        break;
                    default:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        hf2Var.U.invalidate();
                        yr1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat4.setInterpolator(a73Var);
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
                yr1 yr1Var2 = yr1Var;
                hf2 hf2Var = this.b;
                switch (b52) {
                    case 0:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        hf2Var.U.invalidate();
                        break;
                    case 1:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        break;
                    case 2:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        break;
                    case 3:
                        hf2Var.M = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        yr1Var2.invalidate();
                        break;
                    default:
                        hf2Var.L = ((Float) valueAnimator.getAnimatedValue()).floatValue();
                        hf2Var.U.invalidate();
                        yr1Var2.invalidate();
                        break;
                }
            }
        });
        ofFloat5.setInterpolator(a73Var);
        ofFloat5.setDuration(100L);
        AnimatorSet animatorSet3 = new AnimatorSet();
        this.K = animatorSet3;
        animatorSet3.addListener(new v5((Object) this, (Object) yr1Var, (byte) 17));
        AnimatorSet animatorSet4 = new AnimatorSet();
        animatorSet4.playSequentially(ofFloat3, ofFloat4, ofFloat5);
        this.K.playTogether(ofFloat2, animatorSet4);
        this.K.start();
    }

    public final void f() {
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
        TLRPC.Chat M0 = pk7.u1(i3).M0(Long.valueOf(-c.id));
        this.H = M0;
        if (M0 == null) {
            this.H = pk7.u1(i3).M0(Long.valueOf(c.id));
        }
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.p(this.H);
        this.G.b0(gu5.a(1, this.H), "50_50", ad0Var, null, znc.h(0).f(), 0);
        pk7.u1(i3).r0(c.id, 0, null);
        int i4 = c.unread_count;
        this.d0.c(i4, false);
        this.c0 = i4 > 0;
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
        ad0 ad0Var = new ad0((k0c) null);
        ad0Var.p(this.H);
        this.G.b0(gu5.a(1, this.H), "50_50", ad0Var, null, znc.h(0).f(), 0);
        int i = this.f0;
        pk7.u1(i).r0(-chat.id, 0, null);
        TLRPC.Dialog S0 = pk7.u1(i).S0(-chat.id);
        int i2 = S0 == null ? 0 : S0.unread_count;
        this.d0.c(i2, false);
        this.c0 = i2 > 0;
        this.W = true;
        this.I = null;
    }

    public final void h() {
        TLRPC.TL_forumTopic tL_forumTopic;
        qm qmVar;
        yr1 yr1Var;
        yr1 yr1Var2;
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
        ArrayList m = pk7.u1(i).j4.m(j);
        if (m == null || m.size() <= 1) {
            tL_forumTopic = null;
        } else {
            tL_forumTopic = null;
            for (int i2 = 0; i2 < m.size(); i2++) {
                TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) m.get(i2);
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
        k0c k0cVar = this.k0;
        if (i3 == 1) {
            yr1 yr1Var3 = this.b0;
            if (yr1Var3 != null && (qmVar2 = this.m0) != null) {
                qmVar2.o(yr1Var3);
            }
            this.m0 = null;
            Context context = this.U.getContext();
            int i4 = p0c.ld;
            os4 c = ps4.c(context, 1.0f, p0c.u0(i4, k0cVar), true);
            this.n0 = c != null ? c : null;
            this.o0 = p0c.u0(i4, k0cVar);
            imageReceiver.e0(c);
        } else if (tL_forumTopic.icon_emoji_id != 0) {
            qm qmVar3 = this.m0;
            if (qmVar3 == null || qmVar3.h() != tL_forumTopic.icon_emoji_id) {
                qm qmVar4 = this.m0;
                if (qmVar4 != null && (yr1Var = this.b0) != null) {
                    qmVar4.o(yr1Var);
                }
                qm qmVar5 = new qm(22, i, tL_forumTopic.icon_emoji_id);
                this.m0 = qmVar5;
                int u0 = p0c.u0(p0c.Tc, k0cVar);
                this.p0 = u0;
                qmVar5.setColorFilter(new PorterDuffColorFilter(u0, PorterDuff.Mode.SRC_IN));
            }
            qm qmVar6 = this.m0;
            if (qmVar6 != null && (yr1Var2 = this.b0) != null) {
                qmVar6.b(yr1Var2);
            }
            imageReceiver.e0(null);
        } else {
            yr1 yr1Var4 = this.b0;
            if (yr1Var4 != null && (qmVar = this.m0) != null) {
                qmVar.o(yr1Var4);
            }
            this.m0 = null;
            imageReceiver.e0(ps4.e(tL_forumTopic));
        }
        int i5 = tL_forumTopic.unread_count;
        this.d0.c(i5, false);
        this.c0 = i5 > 0;
    }
}
