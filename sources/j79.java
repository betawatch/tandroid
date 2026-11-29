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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public abstract class j79 {
    public int A;
    public final ImageReceiver B;
    public final wm C;
    public int D;
    public final jz2 E;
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
    public id0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final wqb W;
    public final v51 X;
    public final s2b Y;
    public final q49 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public wm f0;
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
    public final l79 r;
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

    public j79(j79 j79Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, wqb wqbVar) {
        s2b s2bVar;
        q49 q49Var;
        ko koVar = new ko(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new v51(view);
        this.W = wqbVar;
        this.R = z;
        if (j79Var != null) {
            this.E = j79Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new jz2(view, false, null);
        }
        if (this.F == null) {
            io ioVar = new io(true, true, true);
            this.F = ioVar;
            ioVar.L = true;
            ioVar.n(0.4f, 320L, r53.h);
            ioVar.w(hm.L(13.0f));
            ioVar.setCallback(koVar);
            ioVar.x(hm.o());
            ioVar.N = hm.q.x;
        }
        if (this.G == null) {
            io ioVar2 = new io(false, false, false, true, false);
            this.G = ioVar2;
            ioVar2.w(hm.L(12.0f));
            ioVar2.setCallback(koVar);
            ioVar2.x(hm.o());
            ioVar2.N = hm.q.x;
            ioVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        l79 d = l79.d(reaction);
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
                qj4.k("unsupported");
                throw null;
            }
            this.n = Long.toString(((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
        }
        this.B.p0(view);
        this.P = reactionCount.chosen;
        jz2 jz2Var = this.E;
        jz2Var.F = false;
        jz2Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (ga6.e(8200)) {
                    if (j79Var == null || (q49Var = j79Var.Z) == null) {
                        q49Var = new q49(R.raw.star_reaction_click, hm.L(40.0f), hm.L(40.0f));
                        this.Z = q49Var;
                    } else {
                        this.Z = q49Var;
                    }
                    this.B.g0(q49Var);
                } else {
                    this.B.g0(a.b.getResources().getDrawable(R.drawable.star_reaction).mutate());
                }
                if (j79Var == null || (s2bVar = j79Var.Y) == null) {
                    s2bVar = new s2b(1, rha.o() == 2 ? 18 : 8);
                }
                this.Y = s2bVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) iu6.d0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.d0(ep5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", sq3.f(tL_availableReaction.static_icon, brb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new wm(i(), i, d.g);
            }
        }
        this.E.d(hm.L(26.0f), hm.L(100.0f));
        this.E.e = m79.V;
        if (z) {
            this.u = ye7.t1(i).K1(reaction);
            this.t = !TextUtils.isEmpty(r1);
        }
        boolean z2 = this.t;
        io ioVar3 = this.F;
        if (z2) {
            ioVar3.t(uw3.m(this.u, ioVar3.a.getFontMetricsInt(), false, null, 0), !nd6.a0, true);
            boolean z3 = this instanceof gz9;
            jz2 jz2Var2 = this.E;
            if (z3) {
                jz2Var2.c(this.v, false);
            } else {
                jz2Var2.c(0, false);
            }
        } else {
            if (ioVar3 != null) {
                ioVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        jz2 jz2Var3 = this.E;
        jz2Var3.H = (byte) 2;
        jz2Var3.z = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
        id0 id0Var = this.S;
        if (id0Var != null) {
            id0Var.e();
        }
        wm wmVar = this.C;
        if (wmVar != null) {
            wmVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
        id0 id0Var = this.S;
        if (id0Var != null) {
            id0Var.f();
        }
        wm wmVar = this.C;
        if (wmVar != null) {
            wmVar.o(this.V);
        }
        c();
    }

    public final void c() {
        ImageReceiver imageReceiver = this.e0;
        if (imageReceiver == null && this.f0 == null) {
            return;
        }
        if (imageReceiver != null) {
            imageReceiver.K();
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

    /* JADX WARN: Removed duplicated region for block: B:197:0x0617  */
    /* JADX WARN: Removed duplicated region for block: B:200:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:203:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:218:0x05c2  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x05cd  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x05d3  */
    /* JADX WARN: Removed duplicated region for block: B:226:0x05b2  */
    /* JADX WARN: Removed duplicated region for block: B:238:0x02a0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x032e  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0364  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0398  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void d(Canvas canvas, float f, float f2, float f3, float f4, boolean z, boolean z2, float f5) {
        jz2 jz2Var;
        float f6;
        ImageReceiver imageReceiver;
        io ioVar;
        wqb wqbVar;
        View view;
        float f7;
        float f8;
        float f9;
        RectF rectF;
        float f10;
        boolean z3;
        float f11;
        boolean z4;
        float f12;
        float f13;
        ImageReceiver imageReceiver2;
        float f14;
        float f15;
        id0 id0Var;
        float f16;
        float f17;
        int L;
        int L2;
        ImageReceiver imageReceiver3;
        gp5 gp5Var;
        float f18;
        gp5 gp5Var2;
        boolean z5;
        Paint paint;
        View view2;
        s57 O1;
        int v0;
        jz2 jz2Var2 = this.E;
        View view3 = this.V;
        boolean z6 = this.l;
        Rect rect = this.s;
        io ioVar2 = this.F;
        io ioVar3 = this.G;
        wqb wqbVar2 = this.W;
        wm wmVar = this.C;
        ImageReceiver imageReceiver4 = wmVar != null ? wmVar.k : this.B;
        if (this.o) {
            if (z6) {
                this.I = -1529086;
                this.J = -1;
                this.L = -1;
                this.K = -1529086;
            } else {
                this.I = brb.v0(l() ? brb.Jc : brb.tk, wqbVar2);
                this.J = brb.v0(l() ? brb.xk : brb.wk, wqbVar2);
                if (view3 instanceof dm1) {
                    this.L = brb.v0(brb.zk, wqbVar2);
                    this.K = brb.v0(brb.yk, wqbVar2);
                } else {
                    this.L = brb.v0(l() ? brb.Jc : brb.tk, wqbVar2);
                    this.K = brb.v0(l() ? brb.rb : brb.ra, wqbVar2);
                }
            }
        } else if (z6) {
            this.J = -1529086;
            this.I = 1088989954;
            this.L = -1;
            this.K = 0;
        } else {
            this.J = brb.v0(l() ? brb.uk : brb.vk, wqbVar2);
            int v02 = brb.v0(l() ? brb.Jc : brb.tk, wqbVar2);
            this.I = v02;
            this.I = co2.p(v02, (int) (Color.alpha(v02) * 0.156f));
            this.L = brb.v0(brb.Zc, wqbVar2);
            this.K = 0;
        }
        if (!z6 && (view3 instanceof bd2) && ((bd2) view3).w2()) {
            if (this.o) {
                this.I = brb.v0(brb.jb, wqbVar2);
                v0 = brb.v0(brb.kb, wqbVar2);
                this.J = v0;
            } else {
                this.I = co2.l(brb.v0(brb.hb, wqbVar2), l() ? co2.l(brb.v0(brb.La, wqbVar2), brb.v0(brb.ua, wqbVar2)) : brb.v0(brb.ua, wqbVar2));
                v0 = brb.v0(brb.ib, wqbVar2);
                this.J = v0;
            }
            this.L = v0;
            this.K = this.I;
        }
        if (this.p) {
            this.I = 0;
            this.K = 0;
        }
        r(f3);
        TextPaint textPaint = m79.V;
        textPaint.setColor(this.M);
        if (ioVar2 != null) {
            ioVar2.u(this.M);
        }
        Paint paint2 = m79.S;
        paint2.setColor(this.N);
        boolean z7 = this.R && h() && Color.alpha(this.O) == 0;
        if (f4 != 1.0f) {
            textPaint.setAlpha((int) (textPaint.getAlpha() * f4));
            paint2.setAlpha((int) (paint2.getAlpha() * f4));
        }
        if (imageReceiver4 != null) {
            imageReceiver4.setAlpha(f4);
        }
        if (f5 <= 0.0f || this.H == z2) {
            jz2Var = jz2Var2;
            f6 = 0.0f;
            imageReceiver = imageReceiver4;
            ioVar = ioVar3;
            wqbVar = wqbVar2;
            view = view3;
        } else {
            if (z2) {
                f6 = 0.0f;
                ioVar = ioVar3;
                jz2Var = jz2Var2;
                wqbVar = wqbVar2;
                imageReceiver = imageReceiver4;
                ioVar.m(0.6f, 650L, 1.6f, r53.k);
                ioVar.t(hm.o0(this.v, 0), false, true);
                view = view3;
                ioVar.t(nd6.E(this.v, ','), true, true);
            } else {
                jz2Var = jz2Var2;
                f6 = 0.0f;
                imageReceiver = imageReceiver4;
                ioVar = ioVar3;
                wqbVar = wqbVar2;
                view = view3;
                ioVar.m(0.6f, 320L, 1.6f, r53.h);
                ioVar.t(hm.o0(this.v, 0), true, true);
            }
            this.H = z2;
        }
        float a = this.X.a(0.1f);
        int i = this.z;
        if (f5 <= 0.0f || this.R || ioVar == null || this.S != null) {
            f7 = 1.0f;
            f8 = 8.0f;
            if (f3 != 1.0f) {
                f9 = 4.0f;
                if (this.b == 3) {
                    i = (int) te4.A(1.0f, f3, this.e, i * f3);
                }
                rectF = hm.P;
                float f19 = i;
                f10 = f7;
                rectF.set(f, f2, f + f19, this.A + f2);
                if (a == f10) {
                    canvas.save();
                    canvas.scale(a, a, (f19 / 2.0f) + f, (this.A / 2.0f) + f2);
                    z3 = true;
                } else {
                    z3 = false;
                }
                f11 = this.A / 2.0f;
                if (j() > f6 || this.p) {
                    z4 = z3;
                    f12 = 2.0f;
                    f13 = 20.0f;
                } else {
                    f12 = 2.0f;
                    wqb wqbVar3 = wqbVar;
                    Paint U0 = brb.U0("paintChatActionBackground", wqbVar3);
                    f13 = 20.0f;
                    Paint U02 = brb.U0("paintChatActionBackgroundDarken", wqbVar3);
                    z4 = z3;
                    int alpha = U0.getAlpha();
                    int alpha2 = U02.getAlpha();
                    U0.setAlpha((int) (alpha * f4 * j()));
                    U02.setAlpha((int) (alpha2 * f4 * j()));
                    g(canvas, rectF, f11, U0);
                    if (wqbVar3 == null ? brb.b1() : wqbVar3.g()) {
                        g(canvas, rectF, f11, U02);
                    }
                    U0.setAlpha(alpha);
                    U02.setAlpha(alpha2);
                }
                if (z && j() < f10) {
                    view2 = view;
                    if ((view2 instanceof bd2) && (O1 = ((bd2) view2).O1(false)) != null && !this.R) {
                        canvas.drawRoundRect(rectF, f11, f11, O1.c);
                    }
                }
                if (z7) {
                    rectF.right += hm.L(f9);
                    canvas.saveLayerAlpha(rectF, op7.d4, 31);
                    rectF.right -= hm.L(f9);
                }
                if (this.Y != null) {
                    ga6.e(8200);
                }
                g(canvas, rectF, f11, paint2);
                if (this.R && h()) {
                    if (z7) {
                        paint = m79.T;
                        paint.setColor(this.O);
                        paint.setAlpha((int) (paint.getAlpha() * f4));
                    } else {
                        paint = m79.U;
                    }
                    canvas.drawCircle(rectF.right - hm.L(8.4f), rectF.centerY(), hm.L(2.66f), paint);
                }
                if (z7) {
                    canvas.restore();
                }
                imageReceiver2 = imageReceiver;
                if (imageReceiver2 != null) {
                    if (z6) {
                        L = hm.L(22.0f);
                        L2 = hm.L(f9);
                    } else if (wmVar != null) {
                        L = hm.L(24.0f);
                        L2 = hm.L(6.0f);
                        imageReceiver2.q0(hm.L(6.0f));
                    } else {
                        L = hm.L(f13);
                        L2 = hm.L(f8);
                        imageReceiver2.q0(0);
                    }
                    int i2 = (int) ((this.A - L) / f12);
                    if (this.R) {
                        L2 -= hm.L(f12);
                    }
                    int i3 = ((int) f) + L2;
                    int i4 = ((int) f2) + i2;
                    rect.set(i3, i4, i3 + L, L + i4);
                    wm wmVar2 = this.C;
                    if (wmVar2 == null || (imageReceiver3 = wmVar2.k) == null) {
                        imageReceiver3 = this.B;
                    }
                    if (imageReceiver3 != null && rect != null) {
                        imageReceiver3.j0(rect);
                    }
                    wm wmVar3 = this.C;
                    if (wmVar3 != null && this.D != this.M) {
                        int i5 = this.M;
                        this.D = i5;
                        wmVar3.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
                    }
                    if (!this.k) {
                        gp5Var = null;
                        f18 = f6;
                    } else if (this.l || this.i > 1 || !m() || !this.P) {
                        ImageReceiver k = k();
                        if (k != null) {
                            boolean z8 = k.y() == null || !k.y().p();
                            if (f4 != f10) {
                                k.setAlpha(f4);
                                if (f4 <= f6) {
                                    k.K();
                                    n();
                                }
                            } else if (k.y() != null && !k.y().l0) {
                                float alpha3 = k.getAlpha() - 0.08f;
                                if (alpha3 <= f6) {
                                    k.K();
                                    n();
                                } else {
                                    k.setAlpha(alpha3);
                                }
                                this.V.invalidate();
                                z5 = true;
                                float f20 = imageReceiver3.L0 - (imageReceiver3.N0 / f12);
                                float f21 = imageReceiver3.M0 - (imageReceiver3.O0 / f12);
                                float floor = (int) Math.floor(f20);
                                float floor2 = (int) Math.floor(f21);
                                k.i0(floor, floor2, imageReceiver3.N0 * f12, imageReceiver3.O0 * f12);
                                canvas.save();
                                canvas.translate(f20 - floor, f21 - floor2);
                                gp5Var2 = null;
                                k.h(canvas, null);
                                canvas.restore();
                            }
                            z5 = z8;
                            float f202 = imageReceiver3.L0 - (imageReceiver3.N0 / f12);
                            float f212 = imageReceiver3.M0 - (imageReceiver3.O0 / f12);
                            float floor3 = (int) Math.floor(f202);
                            float floor22 = (int) Math.floor(f212);
                            k.i0(floor3, floor22, imageReceiver3.N0 * f12, imageReceiver3.O0 * f12);
                            canvas.save();
                            canvas.translate(f202 - floor3, f212 - floor22);
                            gp5Var2 = null;
                            k.h(canvas, null);
                            canvas.restore();
                        } else {
                            gp5Var2 = null;
                            z5 = true;
                        }
                        if (z5) {
                            imageReceiver3.h(canvas, gp5Var2);
                        }
                        this.m = true;
                    } else {
                        f18 = f6;
                        gp5Var = null;
                    }
                    imageReceiver3.setAlpha(f18);
                    imageReceiver3.h(canvas, gp5Var);
                    this.m = false;
                }
                if (ioVar2 != null || ioVar2.i() <= 0.0f) {
                    f14 = 0.0f;
                } else {
                    canvas.save();
                    if (!this.t || h()) {
                        f17 = this.t ? 9 : 8;
                    } else {
                        f17 = 10.0f;
                    }
                    canvas.translate(hm.L(f17) + f + hm.L(f13) + hm.L(f12), f2);
                    ioVar2.setBounds(0, 0, this.z, this.A);
                    ioVar2.draw(canvas);
                    ioVar2.C = (int) (f4 * 255.0f);
                    canvas.restore();
                    f14 = ioVar2.c() + (ioVar2.i() * hm.L(f9));
                }
                if (f5 <= 0.0f && !this.R && ioVar != null && this.S == null) {
                    float max = Math.max(0.0f, (hm.L(12.0f) - ioVar.c()) / f12);
                    canvas.save();
                    if (!this.t || h()) {
                        f16 = this.t ? 9 : 8;
                    } else {
                        f16 = 10.0f;
                    }
                    canvas.translate(hm.L(f16) + f + hm.L(f13) + hm.L(wmVar == null ? f12 : 5.0f) + max, f2 - hm.L(f10));
                    ioVar.setBounds(0, 0, this.z, this.A);
                    ioVar.draw(canvas);
                    ioVar.C = (int) (255.0f * f4);
                    canvas.restore();
                } else if (jz2Var != null && e()) {
                    canvas.save();
                    if (this.t || h()) {
                        f15 = this.t ? 9 : 8;
                    } else {
                        f15 = 10.0f;
                    }
                    canvas.translate(hm.L(f15) + f + hm.L(f13) + hm.L(wmVar == null ? f12 : 5.0f) + f14 + (!z6 ? -hm.L(f10) : 0), f2);
                    jz2Var.a(canvas);
                    canvas.restore();
                }
                if (!this.R && this.S != null) {
                    canvas.save();
                    canvas.translate(f + hm.L(10.0f) + hm.L(f13) + hm.L(f12), f2);
                    id0Var = this.S;
                    id0Var.u = f4;
                    if (id0Var.w && id0Var.e != f3) {
                        id0Var.e = f3;
                        if (f3 == f10) {
                            id0Var.k();
                            id0Var.w = false;
                        }
                    }
                    this.S.g(canvas);
                    canvas.restore();
                }
                if (z4) {
                    return;
                }
                canvas.restore();
                return;
            }
        } else {
            i = (int) (ioVar.c() + hm.L(wmVar != null ? 6.0f : 4.0f) + hm.L(20.0f) + hm.L(8.0f) + hm.L(8.0f));
            ioVar.u(this.M);
            f8 = 8.0f;
            f7 = 1.0f;
        }
        f9 = 4.0f;
        rectF = hm.P;
        float f192 = i;
        f10 = f7;
        rectF.set(f, f2, f + f192, this.A + f2);
        if (a == f10) {
        }
        f11 = this.A / 2.0f;
        if (j() > f6) {
        }
        z4 = z3;
        f12 = 2.0f;
        f13 = 20.0f;
        if (z) {
            view2 = view;
            if (view2 instanceof bd2) {
                canvas.drawRoundRect(rectF, f11, f11, O1.c);
            }
        }
        if (z7) {
        }
        if (this.Y != null) {
        }
        g(canvas, rectF, f11, paint2);
        if (this.R) {
            if (z7) {
            }
            canvas.drawCircle(rectF.right - hm.L(8.4f), rectF.centerY(), hm.L(2.66f), paint);
        }
        if (z7) {
        }
        imageReceiver2 = imageReceiver;
        if (imageReceiver2 != null) {
        }
        if (ioVar2 != null) {
        }
        f14 = 0.0f;
        if (f5 <= 0.0f) {
        }
        if (jz2Var != null) {
            canvas.save();
            if (this.t) {
            }
            f15 = this.t ? 9 : 8;
            canvas.translate(hm.L(f15) + f + hm.L(f13) + hm.L(wmVar == null ? f12 : 5.0f) + f14 + (!z6 ? -hm.L(f10) : 0), f2);
            jz2Var.a(canvas);
            canvas.restore();
        }
        if (!this.R) {
            canvas.save();
            canvas.translate(f + hm.L(10.0f) + hm.L(f13) + hm.L(f12), f2);
            id0Var = this.S;
            id0Var.u = f4;
            if (id0Var.w) {
                id0Var.e = f3;
                if (f3 == f10) {
                }
            }
            this.S.g(canvas);
            canvas.restore();
        }
        if (z4) {
        }
    }

    public boolean e() {
        int i = this.v;
        return ((i == 0 || (this.R && !this.t && i == 1)) && this.E.l == 1.0f) ? false : true;
    }

    public final boolean f(Canvas canvas, float f, float f2) {
        s2b s2bVar = this.Y;
        if (s2bVar == null) {
            return false;
        }
        RectF rectF = s2bVar.c;
        if (!ga6.e(8200) || !ga6.e(131072)) {
            return false;
        }
        RectF rectF2 = hm.P;
        rectF2.set(f, f2, this.z + f, this.A + f2);
        float f3 = this.A / 2.0f;
        rectF.set(rectF2);
        rectF.inset(-hm.L(4.0f), -hm.L(4.0f));
        s2bVar.g(rectF);
        boolean d = s2bVar.d();
        s2bVar.a(canvas, co2.f(j(), co2.p(this.I, op7.d4), co2.f(0.4f, this.L, co2.p(this.I, op7.d4))));
        if (this.P) {
            this.c0.rewind();
            this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.c0);
            s2bVar.a(canvas, this.J);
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
            m79.h(rectF2, this.b0, this.c0);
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

    public boolean l() {
        return false;
    }

    public boolean m() {
        return false;
    }

    public final void o(ArrayList arrayList) {
        this.T = arrayList;
        if (arrayList != null) {
            Collections.sort(arrayList, m79.Z);
            if (this.S == null) {
                id0 id0Var = new id0(this.V, false);
                this.S = id0Var;
                id0Var.v = (short) 250;
                r53 r53Var = fc2.V;
                id0Var.s = hm.L(20.0f);
                this.S.p = hm.L(100.0f);
                id0 id0Var2 = this.S;
                id0Var2.o = this.A;
                id0Var2.h(hm.L(22.0f));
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

    public final void p() {
        ImageReceiver imageReceiver;
        wm wmVar = this.C;
        if (wmVar == null || (imageReceiver = wmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            q49 y = imageReceiver.y();
            if (y != null) {
                y.C(true);
                return;
            }
            ln m = imageReceiver.m();
            if (m != null) {
                m.start();
            }
        }
    }

    public final void q() {
        ImageReceiver imageReceiver;
        wm wmVar = this.C;
        if (wmVar == null || (imageReceiver = wmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            q49 y = imageReceiver.y();
            if (y != null) {
                y.stop();
                return;
            }
            ln m = imageReceiver.m();
            if (m != null) {
                m.stop();
            }
        }
    }

    public void r(float f) {
        this.M = co2.f(f, this.h, co2.f(j(), this.J, this.L));
        int f2 = co2.f(f, this.f, co2.f(j(), this.I, this.K));
        this.N = f2;
        this.O = co2.f(f, this.g, hm.B(f2) > 0.8f ? 0 : 1526726655);
    }

    public void n() {
    }
}
