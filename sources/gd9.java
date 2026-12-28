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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public abstract class gd9 {
    public int A;
    public final ImageReceiver B;
    public final cn C;
    public int D;
    public final yz2 E;
    public final uo F;
    public final uo G;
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
    public he0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final wie W;
    public final l61 X;
    public final d8b Y;
    public final pa9 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public cn f0;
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
    public final id9 r;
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

    public gd9(gd9 gd9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, wie wieVar) {
        d8b d8bVar;
        pa9 pa9Var;
        wo woVar = new wo(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new l61(view);
        this.W = wieVar;
        this.R = z;
        if (gd9Var != null) {
            this.E = gd9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new yz2(null, view, false);
        }
        if (this.F == null) {
            uo uoVar = new uo(true, true, true);
            this.F = uoVar;
            uoVar.L = true;
            uoVar.n(0.4f, 320L, h63.h);
            uoVar.w(nm.M(13.0f));
            uoVar.setCallback(woVar);
            uoVar.x(nm.o());
            uoVar.N = nm.q.x;
        }
        if (this.G == null) {
            uo uoVar2 = new uo(false, false, false, true, false);
            this.G = uoVar2;
            uoVar2.w(nm.M(12.0f));
            uoVar2.setCallback(woVar);
            uoVar2.x(nm.o());
            uoVar2.N = nm.q.x;
            uoVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        id9 e = id9.e(reaction);
        this.r = e;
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
                fn4.g("unsupported");
                throw null;
            }
            this.n = Long.toString(((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
        }
        this.B.n0(view);
        this.P = reactionCount.chosen;
        yz2 yz2Var = this.E;
        yz2Var.E = false;
        yz2Var.a = true;
        if (reaction != null) {
            if (e.a) {
                this.l = true;
                if (crh.e(8200)) {
                    if (gd9Var == null || (pa9Var = gd9Var.Z) == null) {
                        pa9Var = new pa9(R.raw.star_reaction_click, nm.M(40.0f), nm.M(40.0f));
                        this.Z = pa9Var;
                    } else {
                        this.Z = pa9Var;
                    }
                    this.B.e0(pa9Var);
                } else {
                    this.B.e0(a.b.getResources().getDrawable(R.drawable.star_reaction).mutate());
                }
                if (gd9Var == null || (d8bVar = gd9Var.Y) == null) {
                    d8bVar = new d8b(1, fna.o() == 2 ? 18 : 8);
                }
                this.Y = d8bVar;
            } else if (e.f != null) {
                dqb dqbVar = (dqb) sy6.e0(i).r.get(e.f);
                if (dqbVar != null) {
                    this.B.b0(yt5.b(dqbVar.center_icon), "40_40_lastreactframe", at3.f(dqbVar.static_icon, aje.U6, 1.0f, null), "webp", dqbVar, 1);
                }
            } else if (e.g != 0) {
                this.C = new cn(i(), i, e.g);
            }
        }
        this.E.d(nm.M(26.0f), nm.M(100.0f));
        this.E.e = jd9.W;
        if (z) {
            this.u = gj7.w1(i).N1(reaction);
            this.t = !TextUtils.isEmpty(r1);
        }
        boolean z2 = this.t;
        uo uoVar3 = this.F;
        if (z2) {
            uoVar3.t(nz3.m(this.u, uoVar3.a.getFontMetricsInt(), false, null, 0), !ki6.a0, true);
            boolean z3 = this instanceof p4a;
            yz2 yz2Var2 = this.E;
            if (z3) {
                yz2Var2.c(this.v, false);
            } else {
                yz2Var2.c(0, false);
            }
        } else {
            if (uoVar3 != null) {
                uoVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        yz2 yz2Var3 = this.E;
        yz2Var3.G = (byte) 2;
        yz2Var3.y = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
        he0 he0Var = this.S;
        if (he0Var != null) {
            he0Var.e();
        }
        cn cnVar = this.C;
        if (cnVar != null) {
            cnVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        he0 he0Var = this.S;
        if (he0Var != null) {
            he0Var.f();
        }
        cn cnVar = this.C;
        if (cnVar != null) {
            cnVar.o(this.V);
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
        he0 he0Var;
        float f12;
        float f13;
        int M;
        int M2;
        ImageReceiver imageReceiver3;
        boolean z4;
        Paint paint2;
        x97 S1;
        int u0;
        yz2 yz2Var = this.E;
        View view = this.V;
        boolean z5 = this.l;
        Rect rect2 = this.s;
        uo uoVar = this.F;
        uo uoVar2 = this.G;
        wie wieVar = this.W;
        cn cnVar = this.C;
        ImageReceiver imageReceiver4 = cnVar != null ? cnVar.k : this.B;
        if (this.o) {
            if (z5) {
                this.I = -1529086;
                this.J = -1;
                this.L = -1;
                this.K = -1529086;
            } else {
                this.I = aje.u0(m() ? aje.Dc : aje.lk, wieVar);
                this.J = aje.u0(m() ? aje.pk : aje.ok, wieVar);
                if (view instanceof om1) {
                    this.L = aje.u0(aje.rk, wieVar);
                    this.K = aje.u0(aje.qk, wieVar);
                } else {
                    this.L = aje.u0(m() ? aje.Dc : aje.lk, wieVar);
                    this.K = aje.u0(m() ? aje.lb : aje.la, wieVar);
                }
            }
        } else if (z5) {
            this.J = -1529086;
            this.I = 1088989954;
            this.L = -1;
            this.K = 0;
        } else {
            this.J = aje.u0(m() ? aje.mk : aje.nk, wieVar);
            int u02 = aje.u0(m() ? aje.Dc : aje.lk, wieVar);
            this.I = u02;
            this.I = ro2.p(u02, (int) (Color.alpha(u02) * 0.156f));
            this.L = aje.u0(aje.Tc, wieVar);
            this.K = 0;
        }
        if (!z5) {
            Paint paint3 = jd9.T;
            if ((view instanceof od2) && ((od2) view).D2()) {
                if (this.o) {
                    this.I = aje.u0(aje.Je, wieVar) | (-16777216);
                    u0 = aje.u0(aje.Bi, wieVar);
                    this.J = u0;
                } else {
                    this.I = ro2.l(aje.u0(aje.bb, wieVar), m() ? aje.y0(wieVar) : aje.u0(aje.oa, wieVar));
                    u0 = wieVar != null ? wieVar.a() : aje.I.o() ? aje.u0(aje.cb, wieVar) : aje.u0(aje.Ba, wieVar) | (-16777216);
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
        TextPaint textPaint = jd9.W;
        textPaint.setColor(this.M);
        if (uoVar != null) {
            uoVar.u(this.M);
        }
        Paint paint4 = jd9.T;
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
                uoVar2.m(0.6f, 650L, 1.6f, h63.k);
                uoVar2.t(nm.p0(this.v, 0), false, true);
                rect = rect2;
                uoVar2.t(ki6.E(this.v, ','), true, true);
            } else {
                f6 = 0.0f;
                rect = rect2;
                paint = paint4;
                imageReceiver = imageReceiver4;
                uoVar2.m(0.6f, 320L, 1.6f, h63.h);
                uoVar2.t(nm.p0(this.v, 0), true, true);
            }
            this.H = z2;
        }
        float a = this.X.a(0.1f);
        int i = this.z;
        if (f5 > 0.0f && !this.R && uoVar2 != null && this.S == null) {
            i = (int) (uoVar2.c() + nm.M(cnVar != null ? 6.0f : 4.0f) + nm.M(20.0f) + nm.M(8.0f) + nm.M(8.0f));
            uoVar2.u(this.M);
        } else if (f3 != 1.0f) {
            f7 = 8.0f;
            if (this.b == 3) {
                i = (int) rh4.z(1.0f, f3, this.e, i * f3);
            }
            RectF rectF = nm.P;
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
            dha l = l();
            if (j() > f6 || l == null) {
                f8 = 2.0f;
            } else {
                f8 = 2.0f;
                if (!this.p) {
                    f9 = 20.0f;
                    g(canvas, rectF, f15, l.b(j() * f4, 1));
                    if (z && j() < 1.0f && (view instanceof od2) && (S1 = ((od2) view).S1(false)) != null && !this.R) {
                        canvas.drawRoundRect(rectF, f15, f15, S1.c);
                    }
                    if (z6) {
                        rectF.right += nm.M(4.0f);
                        canvas.saveLayerAlpha(rectF, yv7.d4, 31);
                        rectF.right -= nm.M(4.0f);
                    }
                    if (this.Y != null) {
                        crh.e(8200);
                    }
                    g(canvas, rectF, f15, paint);
                    if (this.R && h()) {
                        if (z6) {
                            paint2 = jd9.U;
                            paint2.setColor(this.O);
                            paint2.setAlpha((int) (paint2.getAlpha() * f4));
                        } else {
                            paint2 = jd9.V;
                        }
                        canvas.drawCircle(rectF.right - nm.M(8.4f), rectF.centerY(), nm.M(2.66f), paint2);
                    }
                    if (z6) {
                        canvas.restore();
                    }
                    imageReceiver2 = imageReceiver;
                    if (imageReceiver2 != null) {
                        int i2 = ((view instanceof od2) && ((od2) view).D2()) ? 2 : 0;
                        if (z5) {
                            M = nm.M(22 - i2);
                            M2 = (nm.M(i2) / 2) + nm.M(4.0f);
                        } else if (cnVar != null) {
                            M = nm.M(24 - i2);
                            M2 = (nm.M(i2) / 2) + nm.M(6.0f);
                            imageReceiver2.o0(nm.M(6.0f));
                        } else {
                            M = nm.M(20 - i2);
                            M2 = (nm.M(i2) / 2) + nm.M(f7);
                            imageReceiver2.o0(0);
                        }
                        int i3 = (int) ((this.A - M) / f8);
                        if (this.R) {
                            M2 -= nm.M(f8);
                        }
                        int i4 = ((int) f) + M2;
                        int i5 = ((int) f2) + i3;
                        Rect rect3 = rect;
                        rect3.set(i4, i5, i4 + M, M + i5);
                        cn cnVar2 = this.C;
                        if (cnVar2 == null || (imageReceiver3 = cnVar2.k) == null) {
                            imageReceiver3 = this.B;
                        }
                        if (imageReceiver3 != null && rect3 != null) {
                            imageReceiver3.h0(rect3);
                        }
                        cn cnVar3 = this.C;
                        if (cnVar3 != null && this.D != this.M) {
                            int i6 = this.M;
                            this.D = i6;
                            cnVar3.setColorFilter(new PorterDuffColorFilter(i6, PorterDuff.Mode.SRC_IN));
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
                                k.g0(floor, floor2, imageReceiver3.Q0 * f8, imageReceiver3.R0 * f8);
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
                    if (uoVar != null || uoVar.i() <= 0.0f) {
                        f10 = 0.0f;
                    } else {
                        canvas.save();
                        if (!this.t || h()) {
                            f13 = this.t ? 9 : 8;
                        } else {
                            f13 = 10.0f;
                        }
                        canvas.translate(nm.M(f13) + f + nm.M(f9) + nm.M(f8), f2);
                        uoVar.setBounds(0, 0, this.z, this.A);
                        uoVar.draw(canvas);
                        uoVar.C = (int) (f4 * 255.0f);
                        canvas.restore();
                        f10 = uoVar.c() + (uoVar.i() * nm.M(4.0f));
                    }
                    if (f5 <= 0.0f && !this.R && uoVar2 != null && this.S == null) {
                        float max = Math.max(0.0f, (nm.M(12.0f) - uoVar2.c()) / f8);
                        canvas.save();
                        if (!this.t || h()) {
                            f12 = this.t ? 9 : 8;
                        } else {
                            f12 = 10.0f;
                        }
                        canvas.translate(nm.M(f12) + f + nm.M(f9) + nm.M(cnVar == null ? f8 : 5.0f) + max, f2 - nm.M(1.0f));
                        uoVar2.setBounds(0, 0, this.z, this.A);
                        uoVar2.draw(canvas);
                        uoVar2.C = (int) (255.0f * f4);
                        canvas.restore();
                    } else if (yz2Var != null && e()) {
                        canvas.save();
                        if (this.t || h()) {
                            f11 = this.t ? 9 : 8;
                        } else {
                            f11 = 10.0f;
                        }
                        canvas.translate(nm.M(f11) + f + nm.M(f9) + nm.M(cnVar == null ? f8 : 5.0f) + f10 + (!z5 ? -nm.M(1.0f) : 0), f2);
                        yz2Var.a(canvas);
                        canvas.restore();
                    }
                    if (!this.R && this.S != null) {
                        canvas.save();
                        canvas.translate(f + nm.M(10.0f) + nm.M(f9) + nm.M(f8), f2);
                        he0Var = this.S;
                        he0Var.u = f4;
                        if (he0Var.w && he0Var.e != f3) {
                            he0Var.e = f3;
                            if (f3 == 1.0f) {
                                he0Var.k();
                                he0Var.w = false;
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
                canvas.drawCircle(rectF.right - nm.M(8.4f), rectF.centerY(), nm.M(2.66f), paint2);
            }
            if (z6) {
            }
            imageReceiver2 = imageReceiver;
            if (imageReceiver2 != null) {
            }
            if (uoVar != null) {
            }
            f10 = 0.0f;
            if (f5 <= 0.0f) {
            }
            if (yz2Var != null) {
                canvas.save();
                if (this.t) {
                }
                f11 = this.t ? 9 : 8;
                canvas.translate(nm.M(f11) + f + nm.M(f9) + nm.M(cnVar == null ? f8 : 5.0f) + f10 + (!z5 ? -nm.M(1.0f) : 0), f2);
                yz2Var.a(canvas);
                canvas.restore();
            }
            if (!this.R) {
                canvas.save();
                canvas.translate(f + nm.M(10.0f) + nm.M(f9) + nm.M(f8), f2);
                he0Var = this.S;
                he0Var.u = f4;
                if (he0Var.w) {
                    he0Var.e = f3;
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
        RectF rectF2 = nm.P;
        float f142 = i;
        rectF2.set(f, f2, f + f142, this.A + f2);
        if (a == 1.0f) {
        }
        float f152 = this.A / 2.0f;
        dha l2 = l();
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
        if (uoVar != null) {
        }
        f10 = 0.0f;
        if (f5 <= 0.0f) {
        }
        if (yz2Var != null) {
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
        d8b d8bVar = this.Y;
        if (d8bVar == null) {
            return false;
        }
        RectF rectF = d8bVar.c;
        if (!crh.e(8200) || !crh.e(131072)) {
            return false;
        }
        RectF rectF2 = nm.P;
        rectF2.set(f, f2, this.z + f, this.A + f2);
        float f3 = this.A / 2.0f;
        rectF.set(rectF2);
        rectF.inset(-nm.M(4.0f), -nm.M(4.0f));
        d8bVar.g(rectF);
        boolean d = d8bVar.d();
        d8bVar.a(canvas, ro2.f(j(), ro2.p(this.I, yv7.d4), ro2.f(0.4f, this.L, ro2.p(this.I, yv7.d4))));
        if (this.P) {
            this.c0.rewind();
            this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.c0);
            d8bVar.a(canvas, this.J);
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
            jd9.h(rectF2, this.b0, this.c0);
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

    public dha l() {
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
            Collections.sort(arrayList, jd9.a0);
            if (this.S == null) {
                he0 he0Var = new he0(this.V, false);
                this.S = he0Var;
                he0Var.v = (short) 250;
                h63 h63Var = qc2.V;
                he0Var.s = nm.M(20.0f);
                this.S.p = nm.M(100.0f);
                he0 he0Var2 = this.S;
                he0Var2.o = this.A;
                he0Var2.h(nm.M(22.0f));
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
        cn cnVar = this.C;
        if (cnVar == null || (imageReceiver = cnVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            pa9 x = imageReceiver.x();
            if (x != null) {
                x.D(true);
                return;
            }
            rn l = imageReceiver.l();
            if (l != null) {
                l.start();
            }
        }
    }

    public final void r() {
        ImageReceiver imageReceiver;
        cn cnVar = this.C;
        if (cnVar == null || (imageReceiver = cnVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            pa9 x = imageReceiver.x();
            if (x != null) {
                x.stop();
                return;
            }
            rn l = imageReceiver.l();
            if (l != null) {
                l.stop();
            }
        }
    }

    public void s(float f) {
        this.M = ro2.f(f, this.h, ro2.f(j(), this.J, this.L));
        int f2 = ro2.f(f, this.f, ro2.f(j(), this.I, this.K));
        this.N = f2;
        this.O = ro2.f(f, this.g, nm.B(f2) > 0.8f ? 0 : 1526726655);
    }

    public void o() {
    }
}
