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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public abstract class hm9 {
    public int A;
    public final ImageReceiver B;
    public final pn C;
    public int D;
    public final t23 E;
    public final hp F;
    public final hp G;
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
    public af0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final krd W;
    public final p71 X;
    public final hjb Y;
    public final qj9 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public pn f0;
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
    public final jm9 r;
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

    public hm9(hm9 hm9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, krd krdVar) {
        hjb hjbVar;
        qj9 qj9Var;
        jp jpVar = new jp(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new p71(view);
        this.W = krdVar;
        this.R = z;
        if (hm9Var != null) {
            this.E = hm9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new t23(null, view, false);
        }
        if (this.F == null) {
            hp hpVar = new hp(true, true, true);
            this.F = hpVar;
            hpVar.L = true;
            hpVar.n(0.4f, 320L, d93.h);
            hpVar.w(an.M(13.0f));
            hpVar.setCallback(jpVar);
            hpVar.x(an.o());
            hpVar.N = an.q.x;
        }
        if (this.G == null) {
            hp hpVar2 = new hp(false, false, false, true, false);
            this.G = hpVar2;
            hpVar2.w(an.M(12.0f));
            hpVar2.setCallback(jpVar);
            hpVar2.x(an.o());
            hpVar2.N = an.q.x;
            hpVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        jm9 d = jm9.d(reaction);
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
                ar4.i("unsupported");
                throw null;
            }
            this.n = Long.toString(((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
        }
        this.B.o0(view);
        this.P = reactionCount.chosen;
        t23 t23Var = this.E;
        t23Var.E = false;
        t23Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (il6.e(8200)) {
                    if (hm9Var == null || (qj9Var = hm9Var.Z) == null) {
                        qj9Var = new qj9(R.raw.star_reaction_click, an.M(40.0f), an.M(40.0f));
                        this.Z = qj9Var;
                    } else {
                        this.Z = qj9Var;
                    }
                    this.B.f0(qj9Var);
                } else {
                    this.B.f0(a.b.getResources().getDrawable(R.drawable.star_reaction).mutate());
                }
                if (hm9Var == null || (hjbVar = hm9Var.Y) == null) {
                    hjbVar = new hjb(1, pxa.o() == 2 ? 18 : 8);
                }
                this.Y = hjbVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) q57.e0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.c0(oz5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", bw3.f(tL_availableReaction.static_icon, ord.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new pn(i(), i, d.g);
            }
        }
        this.E.d(an.M(26.0f), an.M(100.0f));
        this.E.e = km9.W;
        if (z) {
            this.u = kq7.w1(i).N1(reaction);
            this.t = !TextUtils.isEmpty(r1);
        }
        boolean z2 = this.t;
        hp hpVar3 = this.F;
        if (z2) {
            hpVar3.t(p24.m(this.u, hpVar3.a.getFontMetricsInt(), false, null, 0), !qo6.a0, true);
            boolean z3 = this instanceof kea;
            t23 t23Var2 = this.E;
            if (z3) {
                t23Var2.c(this.v, false);
            } else {
                t23Var2.c(0, false);
            }
        } else {
            if (hpVar3 != null) {
                hpVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        t23 t23Var3 = this.E;
        t23Var3.G = (byte) 2;
        t23Var3.y = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
        af0 af0Var = this.S;
        if (af0Var != null) {
            af0Var.e();
        }
        pn pnVar = this.C;
        if (pnVar != null) {
            pnVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        af0 af0Var = this.S;
        if (af0Var != null) {
            af0Var.f();
        }
        pn pnVar = this.C;
        if (pnVar != null) {
            pnVar.o(this.V);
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
        af0 af0Var;
        float f12;
        float f13;
        int M;
        int M2;
        ImageReceiver imageReceiver3;
        boolean z4;
        Paint paint2;
        vg7 S1;
        int u0;
        t23 t23Var = this.E;
        View view = this.V;
        boolean z5 = this.l;
        Rect rect2 = this.s;
        hp hpVar = this.F;
        hp hpVar2 = this.G;
        krd krdVar = this.W;
        pn pnVar = this.C;
        ImageReceiver imageReceiver4 = pnVar != null ? pnVar.k : this.B;
        if (this.o) {
            if (z5) {
                this.I = -1529086;
                this.J = -1;
                this.L = -1;
                this.K = -1529086;
            } else {
                this.I = ord.u0(m() ? ord.Dc : ord.lk, krdVar);
                this.J = ord.u0(m() ? ord.pk : ord.ok, krdVar);
                if (view instanceof zn1) {
                    this.L = ord.u0(ord.rk, krdVar);
                    this.K = ord.u0(ord.qk, krdVar);
                } else {
                    this.L = ord.u0(m() ? ord.Dc : ord.lk, krdVar);
                    this.K = ord.u0(m() ? ord.lb : ord.la, krdVar);
                }
            }
        } else if (z5) {
            this.J = -1529086;
            this.I = 1088989954;
            this.L = -1;
            this.K = 0;
        } else {
            this.J = ord.u0(m() ? ord.mk : ord.nk, krdVar);
            int u02 = ord.u0(m() ? ord.Dc : ord.lk, krdVar);
            this.I = u02;
            this.I = gr2.p(u02, (int) (Color.alpha(u02) * 0.156f));
            this.L = ord.u0(ord.Tc, krdVar);
            this.K = 0;
        }
        if (!z5) {
            Paint paint3 = km9.T;
            if ((view instanceof wf2) && ((wf2) view).D2()) {
                if (this.o) {
                    this.I = ord.u0(ord.Je, krdVar) | (-16777216);
                    u0 = ord.u0(ord.Bi, krdVar);
                    this.J = u0;
                } else {
                    this.I = gr2.l(ord.u0(ord.bb, krdVar), m() ? ord.y0(krdVar) : ord.u0(ord.oa, krdVar));
                    u0 = krdVar != null ? krdVar.a() : ord.I.o() ? ord.u0(ord.cb, krdVar) : ord.u0(ord.Ba, krdVar) | (-16777216);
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
        TextPaint textPaint = km9.W;
        textPaint.setColor(this.M);
        if (hpVar != null) {
            hpVar.u(this.M);
        }
        Paint paint4 = km9.T;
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
                hpVar2.m(0.6f, 650L, 1.6f, d93.k);
                hpVar2.t(an.p0(this.v, 0), false, true);
                rect = rect2;
                hpVar2.t(qo6.E(this.v, ','), true, true);
            } else {
                f6 = 0.0f;
                rect = rect2;
                paint = paint4;
                imageReceiver = imageReceiver4;
                hpVar2.m(0.6f, 320L, 1.6f, d93.h);
                hpVar2.t(an.p0(this.v, 0), true, true);
            }
            this.H = z2;
        }
        float a = this.X.a(0.1f);
        int i = this.z;
        if (f5 > 0.0f && !this.R && hpVar2 != null && this.S == null) {
            i = (int) (hpVar2.c() + an.M(pnVar != null ? 6.0f : 4.0f) + an.M(20.0f) + an.M(8.0f) + an.M(8.0f));
            hpVar2.u(this.M);
        } else if (f3 != 1.0f) {
            f7 = 8.0f;
            if (this.b == 3) {
                i = (int) kl4.z(1.0f, f3, this.e, i * f3);
            }
            RectF rectF = an.P;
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
            gra l = l();
            if (j() > f6 || l == null) {
                f8 = 2.0f;
            } else {
                f8 = 2.0f;
                if (!this.p) {
                    f9 = 20.0f;
                    g(canvas, rectF, f15, l.b(j() * f4, 1));
                    if (z && j() < 1.0f && (view instanceof wf2) && (S1 = ((wf2) view).S1(false)) != null && !this.R) {
                        canvas.drawRoundRect(rectF, f15, f15, S1.c);
                    }
                    if (z6) {
                        rectF.right += an.M(4.0f);
                        canvas.saveLayerAlpha(rectF, e38.d4, 31);
                        rectF.right -= an.M(4.0f);
                    }
                    if (this.Y != null) {
                        il6.e(8200);
                    }
                    g(canvas, rectF, f15, paint);
                    if (this.R && h()) {
                        if (z6) {
                            paint2 = km9.U;
                            paint2.setColor(this.O);
                            paint2.setAlpha((int) (paint2.getAlpha() * f4));
                        } else {
                            paint2 = km9.V;
                        }
                        canvas.drawCircle(rectF.right - an.M(8.4f), rectF.centerY(), an.M(2.66f), paint2);
                    }
                    if (z6) {
                        canvas.restore();
                    }
                    imageReceiver2 = imageReceiver;
                    if (imageReceiver2 != null) {
                        int i2 = ((view instanceof wf2) && ((wf2) view).D2()) ? 2 : 0;
                        if (z5) {
                            M = an.M(22 - i2);
                            M2 = (an.M(i2) / 2) + an.M(4.0f);
                        } else if (pnVar != null) {
                            M = an.M(24 - i2);
                            M2 = (an.M(i2) / 2) + an.M(6.0f);
                            imageReceiver2.p0(an.M(6.0f));
                        } else {
                            M = an.M(20 - i2);
                            M2 = (an.M(i2) / 2) + an.M(f7);
                            imageReceiver2.p0(0);
                        }
                        int i3 = (int) ((this.A - M) / f8);
                        if (this.R) {
                            M2 -= an.M(f8);
                        }
                        int i4 = ((int) f) + M2;
                        int i5 = ((int) f2) + i3;
                        Rect rect3 = rect;
                        rect3.set(i4, i5, i4 + M, M + i5);
                        pn pnVar2 = this.C;
                        if (pnVar2 == null || (imageReceiver3 = pnVar2.k) == null) {
                            imageReceiver3 = this.B;
                        }
                        if (imageReceiver3 != null && rect3 != null) {
                            imageReceiver3.i0(rect3);
                        }
                        pn pnVar3 = this.C;
                        if (pnVar3 != null && this.D != this.M) {
                            int i6 = this.M;
                            this.D = i6;
                            pnVar3.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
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
                                } else if (k.x() != null && !k.x().m0) {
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
                                float f16 = imageReceiver3.O0 - (imageReceiver3.Q0 / f8);
                                float f17 = imageReceiver3.P0 - (imageReceiver3.R0 / f8);
                                float floor = (int) Math.floor(f16);
                                float floor2 = (int) Math.floor(f17);
                                k.h0(floor, floor2, imageReceiver3.Q0 * f8, imageReceiver3.R0 * f8);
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
                    if (hpVar != null || hpVar.i() <= 0.0f) {
                        f10 = 0.0f;
                    } else {
                        canvas.save();
                        if (!this.t || h()) {
                            f13 = this.t ? 9 : 8;
                        } else {
                            f13 = 10.0f;
                        }
                        canvas.translate(an.M(f13) + f + an.M(f9) + an.M(f8), f2);
                        hpVar.setBounds(0, 0, this.z, this.A);
                        hpVar.draw(canvas);
                        hpVar.C = (int) (f4 * 255.0f);
                        canvas.restore();
                        f10 = hpVar.c() + (hpVar.i() * an.M(4.0f));
                    }
                    if (f5 <= 0.0f && !this.R && hpVar2 != null && this.S == null) {
                        float max = Math.max(0.0f, (an.M(12.0f) - hpVar2.c()) / f8);
                        canvas.save();
                        if (!this.t || h()) {
                            f12 = this.t ? 9 : 8;
                        } else {
                            f12 = 10.0f;
                        }
                        canvas.translate(an.M(f12) + f + an.M(f9) + an.M(pnVar == null ? f8 : 5.0f) + max, f2 - an.M(1.0f));
                        hpVar2.setBounds(0, 0, this.z, this.A);
                        hpVar2.draw(canvas);
                        hpVar2.C = (int) (255.0f * f4);
                        canvas.restore();
                    } else if (t23Var != null && e()) {
                        canvas.save();
                        if (this.t || h()) {
                            f11 = this.t ? 9 : 8;
                        } else {
                            f11 = 10.0f;
                        }
                        canvas.translate(an.M(f11) + f + an.M(f9) + an.M(pnVar == null ? f8 : 5.0f) + f10 + (!z5 ? -an.M(1.0f) : 0), f2);
                        t23Var.a(canvas);
                        canvas.restore();
                    }
                    if (!this.R && this.S != null) {
                        canvas.save();
                        canvas.translate(f + an.M(10.0f) + an.M(f9) + an.M(f8), f2);
                        af0Var = this.S;
                        af0Var.u = f4;
                        if (af0Var.w && af0Var.e != f3) {
                            af0Var.e = f3;
                            if (f3 == 1.0f) {
                                af0Var.k();
                                af0Var.w = false;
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
                canvas.drawRoundRect(rectF, f15, f15, S1.c);
            }
            if (z6) {
            }
            if (this.Y != null) {
            }
            g(canvas, rectF, f15, paint);
            if (this.R) {
                if (z6) {
                }
                canvas.drawCircle(rectF.right - an.M(8.4f), rectF.centerY(), an.M(2.66f), paint2);
            }
            if (z6) {
            }
            imageReceiver2 = imageReceiver;
            if (imageReceiver2 != null) {
            }
            if (hpVar != null) {
            }
            f10 = 0.0f;
            if (f5 <= 0.0f) {
            }
            if (t23Var != null) {
                canvas.save();
                if (this.t) {
                }
                f11 = this.t ? 9 : 8;
                canvas.translate(an.M(f11) + f + an.M(f9) + an.M(pnVar == null ? f8 : 5.0f) + f10 + (!z5 ? -an.M(1.0f) : 0), f2);
                t23Var.a(canvas);
                canvas.restore();
            }
            if (!this.R) {
                canvas.save();
                canvas.translate(f + an.M(10.0f) + an.M(f9) + an.M(f8), f2);
                af0Var = this.S;
                af0Var.u = f4;
                if (af0Var.w) {
                    af0Var.e = f3;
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
        RectF rectF2 = an.P;
        float f142 = i;
        rectF2.set(f, f2, f + f142, this.A + f2);
        if (a == 1.0f) {
        }
        float f152 = this.A / 2.0f;
        gra l2 = l();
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
        if (hpVar != null) {
        }
        f10 = 0.0f;
        if (f5 <= 0.0f) {
        }
        if (t23Var != null) {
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
        hjb hjbVar = this.Y;
        if (hjbVar == null) {
            return false;
        }
        RectF rectF = hjbVar.c;
        if (!il6.e(8200) || !il6.e(131072)) {
            return false;
        }
        RectF rectF2 = an.P;
        rectF2.set(f, f2, this.z + f, this.A + f2);
        float f3 = this.A / 2.0f;
        rectF.set(rectF2);
        rectF.inset(-an.M(4.0f), -an.M(4.0f));
        hjbVar.g(rectF);
        boolean d = hjbVar.d();
        hjbVar.a(canvas, gr2.f(j(), gr2.p(this.I, e38.d4), gr2.f(0.4f, this.L, gr2.p(this.I, e38.d4))));
        if (this.P) {
            this.c0.rewind();
            this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.c0);
            hjbVar.a(canvas, this.J);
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
            km9.h(rectF2, this.b0, this.c0);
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

    public gra l() {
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
            Collections.sort(arrayList, km9.a0);
            if (this.S == null) {
                af0 af0Var = new af0(this.V, false);
                this.S = af0Var;
                af0Var.v = (short) 250;
                d93 d93Var = ye2.V;
                af0Var.s = an.M(20.0f);
                this.S.p = an.M(100.0f);
                af0 af0Var2 = this.S;
                af0Var2.o = this.A;
                af0Var2.h(an.M(22.0f));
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
        pn pnVar = this.C;
        if (pnVar == null || (imageReceiver = pnVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            qj9 x = imageReceiver.x();
            if (x != null) {
                x.D(true);
                return;
            }
            fo l = imageReceiver.l();
            if (l != null) {
                l.start();
            }
        }
    }

    public final void r() {
        ImageReceiver imageReceiver;
        pn pnVar = this.C;
        if (pnVar == null || (imageReceiver = pnVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            qj9 x = imageReceiver.x();
            if (x != null) {
                x.stop();
                return;
            }
            fo l = imageReceiver.l();
            if (l != null) {
                l.stop();
            }
        }
    }

    public void s(float f) {
        this.M = gr2.f(f, this.h, gr2.f(j(), this.J, this.L));
        int f2 = gr2.f(f, this.f, gr2.f(j(), this.I, this.K));
        this.N = f2;
        this.O = gr2.f(f, this.g, an.B(f2) > 0.8f ? 0 : 1526726655);
    }

    public void o() {
    }
}
