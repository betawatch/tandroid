// default package

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.Rect;
import android.graphics.RectF;
import android.text.TextPaint;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import org.telegram.messenger.ImageReceiver;
import org.telegram.messenger.a;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public abstract class tf9 {
    public int A;
    public final ImageReceiver B;
    public final qm C;
    public int D;
    public final r03 E;
    public final io F;
    public final io G;
    public boolean H;
    public int I;
    public int J;
    public int K;
    public int L;
    public int M;
    public int N;
    public int O;
    public final boolean P;
    public boolean Q;
    public boolean R;
    public rd0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final k0c W;
    public final b61 X;
    public final qbb Y;
    public final cd9 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public qm f0;
    public int g;
    public int h;
    public final int i;
    public final int j;
    public final boolean l;
    public boolean m;
    public final String n;
    public boolean o;
    public boolean p;
    public final TLRPC.Reaction q;
    public final vf9 r;
    public boolean t;
    public final String u;
    public int v;
    public int w;
    public int x;
    public int y;
    public int z;
    public boolean k = true;
    public final Rect s = new Rect();
    public final RectF a0 = new RectF();
    public final RectF b0 = new RectF();
    private final Path c0 = new Path();

    public tf9(tf9 tf9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, k0c k0cVar) {
        qbb qbbVar;
        cd9 cd9Var;
        ko koVar = new ko(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new b61(view);
        this.W = k0cVar;
        this.R = z;
        if (tf9Var != null) {
            this.E = tf9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new r03(null, view, false);
        }
        if (this.F == null) {
            io ioVar = new io(true, true, true);
            this.F = ioVar;
            ioVar.L = true;
            ioVar.n(0.4f, 320L, a73.h);
            ioVar.w(bm.M(13.0f));
            ioVar.setCallback(koVar);
            ioVar.x(bm.o());
            ioVar.N = bm.q.x;
        }
        if (this.G == null) {
            io ioVar2 = new io(false, false, false, true, false);
            this.G = ioVar2;
            ioVar2.w(bm.M(12.0f));
            ioVar2.setCallback(koVar);
            ioVar2.x(bm.o());
            ioVar2.N = bm.q.x;
            ioVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        vf9 d = vf9.d(reaction);
        this.r = d;
        int i2 = reactionCount.count;
        this.v = i2;
        this.o = reactionCount.chosen;
        this.i = i2;
        this.j = reactionCount.chosen_order;
        if (reaction instanceof TLRPC.TL_reactionPaid) {
            this.n = "stars";
        } else if (reaction instanceof TLRPC.TL_reactionEmoji) {
            this.n = ((TLRPC.TL_reactionEmoji) reaction).emoticon;
        } else {
            if (!(reaction instanceof TLRPC.TL_reactionCustomEmoji)) {
                nm4.j("unsupported");
                throw null;
            }
            this.n = Long.toString(((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
        }
        this.B.n0(view);
        this.P = reactionCount.chosen;
        r03 r03Var = this.E;
        r03Var.E = false;
        r03Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (nf6.e(8200)) {
                    if (tf9Var == null || (cd9Var = tf9Var.Z) == null) {
                        cd9Var = new cd9(R.raw.star_reaction_click, bm.M(40.0f), bm.M(40.0f));
                        this.Z = cd9Var;
                    } else {
                        this.Z = cd9Var;
                    }
                    this.B.e0(cd9Var);
                } else {
                    this.B.e0(a.b.getResources().getDrawable(R.drawable.star_reaction).mutate());
                }
                if (tf9Var == null || (qbbVar = tf9Var.Y) == null) {
                    qbbVar = new qbb(1, hqa.o() == 2 ? 18 : 8);
                }
                this.Y = qbbVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) uz6.e0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.b0(gu5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", os3.f(tL_availableReaction.static_icon, p0c.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new qm(i(), i, d.g);
            }
        }
        this.E.d(bm.M(26.0f), bm.M(100.0f));
        this.E.e = wf9.W;
        if (z) {
            this.u = pk7.u1(i).L1(reaction);
            this.t = !TextUtils.isEmpty(r1);
        }
        boolean z2 = this.t;
        io ioVar3 = this.F;
        if (z2) {
            ioVar3.t(sy3.m(this.u, ioVar3.a.getFontMetricsInt(), false, null, 0), !wi6.a0, true);
            boolean z3 = this instanceof i7a;
            r03 r03Var2 = this.E;
            if (z3) {
                r03Var2.c(this.v, false);
            } else {
                r03Var2.c(0, false);
            }
        } else {
            if (ioVar3 != null) {
                ioVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        r03 r03Var3 = this.E;
        r03Var3.G = (byte) 2;
        r03Var3.y = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
        rd0 rd0Var = this.S;
        if (rd0Var != null) {
            rd0Var.e();
        }
        qm qmVar = this.C;
        if (qmVar != null) {
            qmVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        rd0 rd0Var = this.S;
        if (rd0Var != null) {
            rd0Var.f();
        }
        qm qmVar = this.C;
        if (qmVar != null) {
            qmVar.o(this.V);
        }
        c();
    }

    public final void c() {
        ImageReceiver imageReceiver = this.e0;
        if (imageReceiver == null && this.f0 == null) {
            return;
        }
        if (imageReceiver != null) {
            imageReceiver.J();
            this.e0 = null;
        } else if (this.f0 != null) {
            View view = this.V;
            if (view != null && (view.getParent() instanceof View)) {
                view = (View) view.getParent();
            }
            this.f0.o(view);
            this.f0 = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x035e  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0365  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x04c9  */
    /* JADX WARN: Removed duplicated region for block: B:182:0x0527  */
    /* JADX WARN: Removed duplicated region for block: B:198:0x05de  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x0614  */
    /* JADX WARN: Removed duplicated region for block: B:209:0x0624  */
    /* JADX WARN: Removed duplicated region for block: B:212:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x0592  */
    /* JADX WARN: Removed duplicated region for block: B:227:0x05bb  */
    /* JADX WARN: Removed duplicated region for block: B:230:0x05c6  */
    /* JADX WARN: Removed duplicated region for block: B:232:0x05ce  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x05ab  */
    /* JADX WARN: Removed duplicated region for block: B:245:0x02a5  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x0296  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x02d6  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x02f9  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x0318  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0326  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0331  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, boolean z, boolean z2, float f5) {
        float f6;
        Rect rect;
        Paint paint;
        ImageReceiver imageReceiver;
        float f7;
        boolean z3;
        float f8;
        float f9;
        ImageReceiver imageReceiver2;
        float f10;
        float f11;
        rd0 rd0Var;
        float f12;
        float f13;
        int M;
        int M2;
        ImageReceiver imageReceiver3;
        boolean z4;
        Paint paint2;
        eb7 Q1;
        int u0;
        r03 r03Var = this.E;
        View view = this.V;
        boolean z5 = this.l;
        Rect rect2 = this.s;
        io ioVar = this.F;
        io ioVar2 = this.G;
        k0c k0cVar = this.W;
        qm qmVar = this.C;
        ImageReceiver imageReceiver4 = qmVar != null ? qmVar.k : this.B;
        if (this.o) {
            if (z5) {
                this.I = -1529086;
                this.J = -1;
                this.L = -1;
                this.K = -1529086;
            } else {
                this.I = p0c.u0(m() ? p0c.Dc : p0c.lk, k0cVar);
                this.J = p0c.u0(m() ? p0c.pk : p0c.ok, k0cVar);
                if (view instanceof im1) {
                    this.L = p0c.u0(p0c.rk, k0cVar);
                    this.K = p0c.u0(p0c.qk, k0cVar);
                } else {
                    this.L = p0c.u0(m() ? p0c.Dc : p0c.lk, k0cVar);
                    this.K = p0c.u0(m() ? p0c.lb : p0c.la, k0cVar);
                }
            }
        } else if (z5) {
            this.J = -1529086;
            this.I = 1088989954;
            this.L = -1;
            this.K = 0;
        } else {
            this.J = p0c.u0(m() ? p0c.mk : p0c.nk, k0cVar);
            int u02 = p0c.u0(m() ? p0c.Dc : p0c.lk, k0cVar);
            this.I = u02;
            this.I = fp2.p(u02, (int) (Color.alpha(u02) * 0.156f));
            this.L = p0c.u0(p0c.Tc, k0cVar);
            this.K = 0;
        }
        if (!z5) {
            Paint paint3 = wf9.T;
            if ((view instanceof yd2) && ((yd2) view).C2()) {
                if (this.o) {
                    this.I = p0c.u0(p0c.Je, k0cVar) | (-16777216);
                    u0 = p0c.u0(p0c.Bi, k0cVar);
                    this.J = u0;
                } else {
                    this.I = fp2.l(p0c.u0(p0c.bb, k0cVar), m() ? p0c.y0(k0cVar) : p0c.u0(p0c.oa, k0cVar));
                    u0 = k0cVar != null ? k0cVar.a() : p0c.I.o() ? p0c.u0(p0c.cb, k0cVar) : p0c.u0(p0c.Ba, k0cVar) | (-16777216);
                    this.J = u0;
                }
                this.L = u0;
                this.K = this.I;
            }
        }
        if (this.p) {
            this.I = 0;
            this.K = 0;
        }
        s(f3);
        TextPaint textPaint = wf9.W;
        textPaint.setColor(this.M);
        if (ioVar != null) {
            ioVar.u(this.M);
        }
        Paint paint4 = wf9.T;
        paint4.setColor(this.N);
        boolean z6 = this.R && h() && Color.alpha(this.O) == 0;
        if (f4 != 1.0f) {
            textPaint.setAlpha((int) (textPaint.getAlpha() * f4));
            paint4.setAlpha((int) (paint4.getAlpha() * f4));
        }
        if (imageReceiver4 != null) {
            imageReceiver4.setAlpha(f4);
        }
        if (f5 <= 0.0f || this.H == z2) {
            f6 = 0.0f;
            rect = rect2;
            paint = paint4;
            imageReceiver = imageReceiver4;
        } else {
            if (z2) {
                f6 = 0.0f;
                imageReceiver = imageReceiver4;
                paint = paint4;
                ioVar2.m(0.6f, 650L, 1.6f, a73.k);
                ioVar2.t(bm.p0(this.v, 0), false, true);
                rect = rect2;
                ioVar2.t(wi6.E(this.v, ','), true, true);
            } else {
                f6 = 0.0f;
                rect = rect2;
                paint = paint4;
                imageReceiver = imageReceiver4;
                ioVar2.m(0.6f, 320L, 1.6f, a73.h);
                ioVar2.t(bm.p0(this.v, 0), true, true);
            }
            this.H = z2;
        }
        float a = this.X.a(0.1f);
        int i = this.z;
        if (f5 > 0.0f && !this.R && ioVar2 != null && this.S == null) {
            i = (int) (ioVar2.c() + bm.M(qmVar != null ? 6.0f : 4.0f) + bm.M(20.0f) + bm.M(8.0f) + bm.M(8.0f));
            ioVar2.u(this.M);
        } else if (f3 != 1.0f) {
            f7 = 8.0f;
            if (this.b == 3) {
                i = (int) ho4.z(1.0f, f3, this.e, i * f3);
            }
            RectF rectF = bm.P;
            float f14 = i;
            rectF.set(f, f2, f + f14, this.A + f2);
            if (a == 1.0f) {
                canvas.save();
                canvas.scale(a, a, (f14 / 2.0f) + f, (this.A / 2.0f) + f2);
                z3 = true;
            } else {
                z3 = false;
            }
            float f15 = this.A / 2.0f;
            wja l = l();
            if (j() > f6 || l == null) {
                f8 = 2.0f;
            } else {
                f8 = 2.0f;
                if (!this.p) {
                    f9 = 20.0f;
                    g(canvas, rectF, f15, l.b(j() * f4, 1));
                    if (z && j() < 1.0f && (view instanceof yd2) && (Q1 = ((yd2) view).Q1(false)) != null && !this.R) {
                        canvas.drawRoundRect(rectF, f15, f15, Q1.c);
                    }
                    if (z6) {
                        rectF.right += bm.M(4.0f);
                        canvas.saveLayerAlpha(rectF, xw7.d4, 31);
                        rectF.right -= bm.M(4.0f);
                    }
                    if (this.Y != null) {
                        nf6.e(8200);
                    }
                    g(canvas, rectF, f15, paint);
                    if (this.R && h()) {
                        if (z6) {
                            paint2 = wf9.U;
                            paint2.setColor(this.O);
                            paint2.setAlpha((int) (paint2.getAlpha() * f4));
                        } else {
                            paint2 = wf9.V;
                        }
                        canvas.drawCircle(rectF.right - bm.M(8.4f), rectF.centerY(), bm.M(2.66f), paint2);
                    }
                    if (z6) {
                        canvas.restore();
                    }
                    imageReceiver2 = imageReceiver;
                    if (imageReceiver2 != null) {
                        int i2 = ((view instanceof yd2) && ((yd2) view).C2()) ? 2 : 0;
                        if (z5) {
                            M = bm.M(22 - i2);
                            M2 = (bm.M(i2) / 2) + bm.M(4.0f);
                        } else if (qmVar != null) {
                            M = bm.M(24 - i2);
                            M2 = (bm.M(i2) / 2) + bm.M(6.0f);
                            imageReceiver2.o0(bm.M(6.0f));
                        } else {
                            M = bm.M(20 - i2);
                            M2 = (bm.M(i2) / 2) + bm.M(f7);
                            imageReceiver2.o0(0);
                        }
                        int i3 = (int) ((this.A - M) / f8);
                        if (this.R) {
                            M2 -= bm.M(f8);
                        }
                        int i4 = ((int) f) + M2;
                        int i5 = ((int) f2) + i3;
                        Rect rect3 = rect;
                        rect3.set(i4, i5, i4 + M, M + i5);
                        qm qmVar2 = this.C;
                        if (qmVar2 == null || (imageReceiver3 = qmVar2.k) == null) {
                            imageReceiver3 = this.B;
                        }
                        if (imageReceiver3 != null && rect3 != null) {
                            imageReceiver3.h0(rect3);
                        }
                        qm qmVar3 = this.C;
                        if (qmVar3 != null && this.D != this.M) {
                            int i6 = this.M;
                            this.D = i6;
                            qmVar3.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
                        }
                        if (!this.k || (!this.l && this.i <= 1 && n() && this.P)) {
                            imageReceiver3.setAlpha(f6);
                            imageReceiver3.g(canvas);
                            this.m = false;
                        } else {
                            ImageReceiver k = k();
                            if (k != null) {
                                boolean z7 = k.x() == null || !k.x().q();
                                if (f4 != 1.0f) {
                                    k.setAlpha(f4);
                                    if (f4 <= f6) {
                                        k.J();
                                        o();
                                    }
                                } else if (k.x() != null && !k.x().j0) {
                                    float alpha = k.getAlpha() - 0.08f;
                                    if (alpha <= f6) {
                                        k.J();
                                        o();
                                    } else {
                                        k.setAlpha(alpha);
                                    }
                                    this.V.invalidate();
                                    z7 = true;
                                }
                                float f16 = imageReceiver3.L0 - (imageReceiver3.N0 / f8);
                                float f17 = imageReceiver3.M0 - (imageReceiver3.O0 / f8);
                                float floor = (int) Math.floor(f16);
                                float floor2 = (int) Math.floor(f17);
                                k.g0(floor, floor2, imageReceiver3.N0 * f8, imageReceiver3.O0 * f8);
                                canvas.save();
                                canvas.translate(f16 - floor, f17 - floor2);
                                k.g(canvas);
                                canvas.restore();
                                z4 = z7;
                            } else {
                                z4 = true;
                            }
                            if (z4) {
                                imageReceiver3.g(canvas);
                            }
                            this.m = true;
                        }
                    }
                    if (ioVar != null || ioVar.i() <= 0.0f) {
                        f10 = 0.0f;
                    } else {
                        canvas.save();
                        if (!this.t || h()) {
                            f13 = this.t ? 9 : 8;
                        } else {
                            f13 = 10.0f;
                        }
                        canvas.translate(bm.M(f13) + f + bm.M(f9) + bm.M(f8), f2);
                        ioVar.setBounds(0, 0, this.z, this.A);
                        ioVar.draw(canvas);
                        ioVar.C = (int) (f4 * 255.0f);
                        canvas.restore();
                        f10 = ioVar.c() + (ioVar.i() * bm.M(4.0f));
                    }
                    if (f5 <= 0.0f && !this.R && ioVar2 != null && this.S == null) {
                        float max = Math.max(0.0f, (bm.M(12.0f) - ioVar2.c()) / f8);
                        canvas.save();
                        if (!this.t || h()) {
                            f12 = this.t ? 9 : 8;
                        } else {
                            f12 = 10.0f;
                        }
                        canvas.translate(bm.M(f12) + f + bm.M(f9) + bm.M(qmVar == null ? f8 : 5.0f) + max, f2 - bm.M(1.0f));
                        ioVar2.setBounds(0, 0, this.z, this.A);
                        ioVar2.draw(canvas);
                        ioVar2.C = (int) (255.0f * f4);
                        canvas.restore();
                    } else if (r03Var != null && e()) {
                        canvas.save();
                        if (this.t || h()) {
                            f11 = this.t ? 9 : 8;
                        } else {
                            f11 = 10.0f;
                        }
                        canvas.translate(bm.M(f11) + f + bm.M(f9) + bm.M(qmVar == null ? f8 : 5.0f) + f10 + (!z5 ? -bm.M(1.0f) : 0), f2);
                        r03Var.a(canvas);
                        canvas.restore();
                    }
                    if (!this.R && this.S != null) {
                        canvas.save();
                        canvas.translate(f + bm.M(10.0f) + bm.M(f9) + bm.M(f8), f2);
                        rd0Var = this.S;
                        rd0Var.u = f4;
                        if (rd0Var.w && rd0Var.e != f3) {
                            rd0Var.e = f3;
                            if (f3 == 1.0f) {
                                rd0Var.k();
                                rd0Var.w = false;
                            }
                        }
                        this.S.g(canvas);
                        canvas.restore();
                    }
                    if (z3) {
                        canvas.restore();
                        return;
                    }
                    return;
                }
            }
            f9 = 20.0f;
            if (z) {
                canvas.drawRoundRect(rectF, f15, f15, Q1.c);
            }
            if (z6) {
            }
            if (this.Y != null) {
            }
            g(canvas, rectF, f15, paint);
            if (this.R) {
                if (z6) {
                }
                canvas.drawCircle(rectF.right - bm.M(8.4f), rectF.centerY(), bm.M(2.66f), paint2);
            }
            if (z6) {
            }
            imageReceiver2 = imageReceiver;
            if (imageReceiver2 != null) {
            }
            if (ioVar != null) {
            }
            f10 = 0.0f;
            if (f5 <= 0.0f) {
            }
            if (r03Var != null) {
                canvas.save();
                if (this.t) {
                }
                f11 = this.t ? 9 : 8;
                canvas.translate(bm.M(f11) + f + bm.M(f9) + bm.M(qmVar == null ? f8 : 5.0f) + f10 + (!z5 ? -bm.M(1.0f) : 0), f2);
                r03Var.a(canvas);
                canvas.restore();
            }
            if (!this.R) {
                canvas.save();
                canvas.translate(f + bm.M(10.0f) + bm.M(f9) + bm.M(f8), f2);
                rd0Var = this.S;
                rd0Var.u = f4;
                if (rd0Var.w) {
                    rd0Var.e = f3;
                    if (f3 == 1.0f) {
                    }
                }
                this.S.g(canvas);
                canvas.restore();
            }
            if (z3) {
            }
        }
        f7 = 8.0f;
        RectF rectF2 = bm.P;
        float f142 = i;
        rectF2.set(f, f2, f + f142, this.A + f2);
        if (a == 1.0f) {
        }
        float f152 = this.A / 2.0f;
        wja l2 = l();
        if (j() > f6) {
        }
        f8 = 2.0f;
        f9 = 20.0f;
        if (z) {
        }
        if (z6) {
        }
        if (this.Y != null) {
        }
        g(canvas, rectF2, f152, paint);
        if (this.R) {
        }
        if (z6) {
        }
        imageReceiver2 = imageReceiver;
        if (imageReceiver2 != null) {
        }
        if (ioVar != null) {
        }
        f10 = 0.0f;
        if (f5 <= 0.0f) {
        }
        if (r03Var != null) {
        }
        if (!this.R) {
        }
        if (z3) {
        }
    }

    public boolean e() {
        int i = this.v;
        return ((i == 0 || (this.R && !this.t && i == 1)) && this.E.k == 1.0f) ? false : true;
    }

    public final boolean f(Canvas canvas, float f, float f2) {
        qbb qbbVar = this.Y;
        if (qbbVar == null) {
            return false;
        }
        RectF rectF = qbbVar.c;
        if (!nf6.e(8200) || !nf6.e(131072)) {
            return false;
        }
        RectF rectF2 = bm.P;
        rectF2.set(f, f2, this.z + f, this.A + f2);
        float f3 = this.A / 2.0f;
        rectF.set(rectF2);
        rectF.inset(-bm.M(4.0f), -bm.M(4.0f));
        qbbVar.g(rectF);
        boolean d = qbbVar.d();
        qbbVar.a(canvas, fp2.f(j(), fp2.p(this.I, xw7.d4), fp2.f(0.4f, this.L, fp2.p(this.I, xw7.d4))));
        if (this.P) {
            this.c0.rewind();
            this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.c0);
            qbbVar.a(canvas, this.J);
            canvas.restore();
        }
        return d;
    }

    public final void g(Canvas canvas, RectF rectF, float f, Paint paint) {
        if (!this.R) {
            canvas.drawRoundRect(rectF, f, f, paint);
            return;
        }
        RectF rectF2 = this.a0;
        if (rectF2.left != rectF.left || rectF2.top != rectF.top || rectF2.right != rectF.right || rectF2.bottom != rectF.bottom) {
            rectF2.set(rectF);
            wf9.h(rectF2, this.b0, this.c0);
        }
        canvas.drawPath(this.c0, paint);
    }

    public boolean h() {
        return true;
    }

    public int i() {
        return this.R ? 18 : 3;
    }

    public float j() {
        return 0.0f;
    }

    public ImageReceiver k() {
        return null;
    }

    public wja l() {
        return null;
    }

    public boolean m() {
        return false;
    }

    public boolean n() {
        return false;
    }

    public final void p(ArrayList arrayList) {
        this.T = arrayList;
        if (arrayList != null) {
            Collections.sort(arrayList, wf9.a0);
            if (this.S == null) {
                rd0 rd0Var = new rd0(this.V, false);
                this.S = rd0Var;
                rd0Var.v = (short) 250;
                a73 a73Var = bd2.V;
                rd0Var.s = bm.M(20.0f);
                this.S.p = bm.M(100.0f);
                rd0 rd0Var2 = this.S;
                rd0Var2.o = this.A;
                rd0Var2.h(bm.M(22.0f));
            }
            if (this.d0) {
                this.S.e();
            }
            for (int i = 0; i < arrayList.size() && i != 3; i++) {
                this.S.j(i, this.U, (TLObject) arrayList.get(i));
            }
            this.S.a(false, true);
        }
    }

    public final void q() {
        ImageReceiver imageReceiver;
        qm qmVar = this.C;
        if (qmVar == null || (imageReceiver = qmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            cd9 x = imageReceiver.x();
            if (x != null) {
                x.D(true);
                return;
            }
            fn l = imageReceiver.l();
            if (l != null) {
                l.start();
            }
        }
    }

    public final void r() {
        ImageReceiver imageReceiver;
        qm qmVar = this.C;
        if (qmVar == null || (imageReceiver = qmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            cd9 x = imageReceiver.x();
            if (x != null) {
                x.stop();
                return;
            }
            fn l = imageReceiver.l();
            if (l != null) {
                l.stop();
            }
        }
    }

    public void s(float f) {
        this.M = fp2.f(f, this.h, fp2.f(j(), this.J, this.L));
        int f2 = fp2.f(f, this.f, fp2.f(j(), this.I, this.K));
        this.N = f2;
        this.O = fp2.f(f, this.g, bm.B(f2) > 0.8f ? 0 : 1526726655);
    }

    public void o() {
    }
}
