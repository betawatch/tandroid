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

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public abstract class c79 {
    public int A;
    public final ImageReceiver B;
    public final vl C;
    public int D;
    public final my2 E;
    public final gn F;
    public final gn G;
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
    public ic0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final kqb W;
    public final w41 X;
    public final m2b Y;
    public final j49 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public vl f0;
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
    public final e79 r;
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

    public c79(c79 c79Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, kqb kqbVar) {
        m2b m2bVar;
        j49 j49Var;
        in inVar = new in(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new w41(view);
        this.W = kqbVar;
        this.R = z;
        if (c79Var != null) {
            this.E = c79Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new my2(view, false, null);
        }
        if (this.F == null) {
            gn gnVar = new gn(true, true, true);
            this.F = gnVar;
            gnVar.L = true;
            gnVar.n(0.4f, 320L, t43.h);
            gnVar.w(gl.M(13.0f));
            gnVar.setCallback(inVar);
            gnVar.x(gl.o());
            gnVar.N = gl.q.x;
        }
        if (this.G == null) {
            gn gnVar2 = new gn(false, false, false, true, false);
            this.G = gnVar2;
            gnVar2.w(gl.M(12.0f));
            gnVar2.setCallback(inVar);
            gnVar2.x(gl.o());
            gnVar2.N = gl.q.x;
            gnVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        e79 d = e79.d(reaction);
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
                uj4.l("unsupported");
                throw null;
            }
            this.n = Long.toString(((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
        }
        this.B.p0(view);
        this.P = reactionCount.chosen;
        my2 my2Var = this.E;
        my2Var.F = false;
        my2Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (l96.e(8200)) {
                    if (c79Var == null || (j49Var = c79Var.Z) == null) {
                        j49Var = new j49(R.raw.star_reaction_click, gl.M(40.0f), gl.M(40.0f));
                        this.Z = j49Var;
                    } else {
                        this.Z = j49Var;
                    }
                    this.B.g0(j49Var);
                } else {
                    this.B.g0(a.b.getResources().getDrawable(R.drawable.star_reaction).mutate());
                }
                if (c79Var == null || (m2bVar = c79Var.Y) == null) {
                    m2bVar = new m2b(1, kha.o() == 2 ? 18 : 8);
                }
                this.Y = m2bVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) ot6.d0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.d0(io5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", vp3.f(tL_availableReaction.static_icon, pqb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new vl(i(), i, d.g);
            }
        }
        this.E.d(gl.M(26.0f), gl.M(100.0f));
        this.E.e = f79.V;
        if (z) {
            this.u = ce7.s1(i).J1(reaction);
            this.t = !TextUtils.isEmpty(r1);
        }
        boolean z2 = this.t;
        gn gnVar3 = this.F;
        if (z2) {
            gnVar3.t(yv3.m(this.u, gnVar3.a.getFontMetricsInt(), false, null, 0), !sc6.a0, true);
            boolean z3 = this instanceof xy9;
            my2 my2Var2 = this.E;
            if (z3) {
                my2Var2.c(this.v, false);
            } else {
                my2Var2.c(0, false);
            }
        } else {
            if (gnVar3 != null) {
                gnVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        my2 my2Var3 = this.E;
        my2Var3.H = (byte) 2;
        my2Var3.z = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
        ic0 ic0Var = this.S;
        if (ic0Var != null) {
            ic0Var.e();
        }
        vl vlVar = this.C;
        if (vlVar != null) {
            vlVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
        ic0 ic0Var = this.S;
        if (ic0Var != null) {
            ic0Var.f();
        }
        vl vlVar = this.C;
        if (vlVar != null) {
            vlVar.o(this.V);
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
        my2 my2Var;
        float f6;
        ImageReceiver imageReceiver;
        gn gnVar;
        kqb kqbVar;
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
        ic0 ic0Var;
        float f16;
        float f17;
        int M;
        int M2;
        ImageReceiver imageReceiver3;
        ko5 ko5Var;
        float f18;
        ko5 ko5Var2;
        boolean z5;
        Paint paint;
        View view2;
        y47 O1;
        int v0;
        my2 my2Var2 = this.E;
        View view3 = this.V;
        boolean z6 = this.l;
        Rect rect = this.s;
        gn gnVar2 = this.F;
        gn gnVar3 = this.G;
        kqb kqbVar2 = this.W;
        vl vlVar = this.C;
        ImageReceiver imageReceiver4 = vlVar != null ? vlVar.k : this.B;
        if (this.o) {
            if (z6) {
                this.I = -1529086;
                this.J = -1;
                this.L = -1;
                this.K = -1529086;
            } else {
                this.I = pqb.v0(l() ? pqb.Jc : pqb.tk, kqbVar2);
                this.J = pqb.v0(l() ? pqb.xk : pqb.wk, kqbVar2);
                if (view3 instanceof fl1) {
                    this.L = pqb.v0(pqb.zk, kqbVar2);
                    this.K = pqb.v0(pqb.yk, kqbVar2);
                } else {
                    this.L = pqb.v0(l() ? pqb.Jc : pqb.tk, kqbVar2);
                    this.K = pqb.v0(l() ? pqb.rb : pqb.ra, kqbVar2);
                }
            }
        } else if (z6) {
            this.J = -1529086;
            this.I = 1088989954;
            this.L = -1;
            this.K = 0;
        } else {
            this.J = pqb.v0(l() ? pqb.uk : pqb.vk, kqbVar2);
            int v02 = pqb.v0(l() ? pqb.Jc : pqb.tk, kqbVar2);
            this.I = v02;
            this.I = en2.o(v02, (int) (Color.alpha(v02) * 0.156f));
            this.L = pqb.v0(pqb.Zc, kqbVar2);
            this.K = 0;
        }
        if (!z6 && (view3 instanceof ec2) && ((ec2) view3).w2()) {
            if (this.o) {
                this.I = pqb.v0(pqb.jb, kqbVar2);
                v0 = pqb.v0(pqb.kb, kqbVar2);
                this.J = v0;
            } else {
                this.I = en2.k(pqb.v0(pqb.hb, kqbVar2), l() ? en2.k(pqb.v0(pqb.La, kqbVar2), pqb.v0(pqb.ua, kqbVar2)) : pqb.v0(pqb.ua, kqbVar2));
                v0 = pqb.v0(pqb.ib, kqbVar2);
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
        TextPaint textPaint = f79.V;
        textPaint.setColor(this.M);
        if (gnVar2 != null) {
            gnVar2.u(this.M);
        }
        Paint paint2 = f79.S;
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
            my2Var = my2Var2;
            f6 = 0.0f;
            imageReceiver = imageReceiver4;
            gnVar = gnVar3;
            kqbVar = kqbVar2;
            view = view3;
        } else {
            if (z2) {
                f6 = 0.0f;
                gnVar = gnVar3;
                my2Var = my2Var2;
                kqbVar = kqbVar2;
                imageReceiver = imageReceiver4;
                gnVar.m(0.6f, 650L, 1.6f, t43.k);
                gnVar.t(gl.p0(this.v, 0), false, true);
                view = view3;
                gnVar.t(sc6.E(this.v, ','), true, true);
            } else {
                my2Var = my2Var2;
                f6 = 0.0f;
                imageReceiver = imageReceiver4;
                gnVar = gnVar3;
                kqbVar = kqbVar2;
                view = view3;
                gnVar.m(0.6f, 320L, 1.6f, t43.h);
                gnVar.t(gl.p0(this.v, 0), true, true);
            }
            this.H = z2;
        }
        float a = this.X.a(0.1f);
        int i = this.z;
        if (f5 <= 0.0f || this.R || gnVar == null || this.S != null) {
            f7 = 1.0f;
            f8 = 8.0f;
            if (f3 != 1.0f) {
                f9 = 4.0f;
                if (this.b == 3) {
                    i = (int) me4.A(1.0f, f3, this.e, i * f3);
                }
                rectF = gl.P;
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
                    kqb kqbVar3 = kqbVar;
                    Paint U0 = pqb.U0("paintChatActionBackground", kqbVar3);
                    f13 = 20.0f;
                    Paint U02 = pqb.U0("paintChatActionBackgroundDarken", kqbVar3);
                    z4 = z3;
                    int alpha = U0.getAlpha();
                    int alpha2 = U02.getAlpha();
                    U0.setAlpha((int) (alpha * f4 * j()));
                    U02.setAlpha((int) (alpha2 * f4 * j()));
                    g(canvas, rectF, f11, U0);
                    if (kqbVar3 == null ? pqb.b1() : kqbVar3.g()) {
                        g(canvas, rectF, f11, U02);
                    }
                    U0.setAlpha(alpha);
                    U02.setAlpha(alpha2);
                }
                if (z && j() < f10) {
                    view2 = view;
                    if ((view2 instanceof ec2) && (O1 = ((ec2) view2).O1(false)) != null && !this.R) {
                        canvas.drawRoundRect(rectF, f11, f11, O1.c);
                    }
                }
                if (z7) {
                    rectF.right += gl.M(f9);
                    canvas.saveLayerAlpha(rectF, ep7.d4, 31);
                    rectF.right -= gl.M(f9);
                }
                if (this.Y != null) {
                    l96.e(8200);
                }
                g(canvas, rectF, f11, paint2);
                if (this.R && h()) {
                    if (z7) {
                        paint = f79.T;
                        paint.setColor(this.O);
                        paint.setAlpha((int) (paint.getAlpha() * f4));
                    } else {
                        paint = f79.U;
                    }
                    canvas.drawCircle(rectF.right - gl.M(8.4f), rectF.centerY(), gl.M(2.66f), paint);
                }
                if (z7) {
                    canvas.restore();
                }
                imageReceiver2 = imageReceiver;
                if (imageReceiver2 != null) {
                    if (z6) {
                        M = gl.M(22.0f);
                        M2 = gl.M(f9);
                    } else if (vlVar != null) {
                        M = gl.M(24.0f);
                        M2 = gl.M(6.0f);
                        imageReceiver2.q0(gl.M(6.0f));
                    } else {
                        M = gl.M(f13);
                        M2 = gl.M(f8);
                        imageReceiver2.q0(0);
                    }
                    int i2 = (int) ((this.A - M) / f12);
                    if (this.R) {
                        M2 -= gl.M(f12);
                    }
                    int i3 = ((int) f) + M2;
                    int i4 = ((int) f2) + i2;
                    rect.set(i3, i4, i3 + M, M + i4);
                    vl vlVar2 = this.C;
                    if (vlVar2 == null || (imageReceiver3 = vlVar2.k) == null) {
                        imageReceiver3 = this.B;
                    }
                    if (imageReceiver3 != null && rect != null) {
                        imageReceiver3.j0(rect);
                    }
                    vl vlVar3 = this.C;
                    if (vlVar3 != null && this.D != this.M) {
                        int i5 = this.M;
                        this.D = i5;
                        vlVar3.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
                    }
                    if (!this.k) {
                        ko5Var = null;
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
                                ko5Var2 = null;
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
                            ko5Var2 = null;
                            k.h(canvas, null);
                            canvas.restore();
                        } else {
                            ko5Var2 = null;
                            z5 = true;
                        }
                        if (z5) {
                            imageReceiver3.h(canvas, ko5Var2);
                        }
                        this.m = true;
                    } else {
                        f18 = f6;
                        ko5Var = null;
                    }
                    imageReceiver3.setAlpha(f18);
                    imageReceiver3.h(canvas, ko5Var);
                    this.m = false;
                }
                if (gnVar2 != null || gnVar2.i() <= 0.0f) {
                    f14 = 0.0f;
                } else {
                    canvas.save();
                    if (!this.t || h()) {
                        f17 = this.t ? 9 : 8;
                    } else {
                        f17 = 10.0f;
                    }
                    canvas.translate(gl.M(f17) + f + gl.M(f13) + gl.M(f12), f2);
                    gnVar2.setBounds(0, 0, this.z, this.A);
                    gnVar2.draw(canvas);
                    gnVar2.C = (int) (f4 * 255.0f);
                    canvas.restore();
                    f14 = gnVar2.c() + (gnVar2.i() * gl.M(f9));
                }
                if (f5 <= 0.0f && !this.R && gnVar != null && this.S == null) {
                    float max = Math.max(0.0f, (gl.M(12.0f) - gnVar.c()) / f12);
                    canvas.save();
                    if (!this.t || h()) {
                        f16 = this.t ? 9 : 8;
                    } else {
                        f16 = 10.0f;
                    }
                    canvas.translate(gl.M(f16) + f + gl.M(f13) + gl.M(vlVar == null ? f12 : 5.0f) + max, f2 - gl.M(f10));
                    gnVar.setBounds(0, 0, this.z, this.A);
                    gnVar.draw(canvas);
                    gnVar.C = (int) (255.0f * f4);
                    canvas.restore();
                } else if (my2Var != null && e()) {
                    canvas.save();
                    if (this.t || h()) {
                        f15 = this.t ? 9 : 8;
                    } else {
                        f15 = 10.0f;
                    }
                    canvas.translate(gl.M(f15) + f + gl.M(f13) + gl.M(vlVar == null ? f12 : 5.0f) + f14 + (!z6 ? -gl.M(f10) : 0), f2);
                    my2Var.a(canvas);
                    canvas.restore();
                }
                if (!this.R && this.S != null) {
                    canvas.save();
                    canvas.translate(f + gl.M(10.0f) + gl.M(f13) + gl.M(f12), f2);
                    ic0Var = this.S;
                    ic0Var.u = f4;
                    if (ic0Var.w && ic0Var.e != f3) {
                        ic0Var.e = f3;
                        if (f3 == f10) {
                            ic0Var.k();
                            ic0Var.w = false;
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
            i = (int) (gnVar.c() + gl.M(vlVar != null ? 6.0f : 4.0f) + gl.M(20.0f) + gl.M(8.0f) + gl.M(8.0f));
            gnVar.u(this.M);
            f8 = 8.0f;
            f7 = 1.0f;
        }
        f9 = 4.0f;
        rectF = gl.P;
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
            if (view2 instanceof ec2) {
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
            canvas.drawCircle(rectF.right - gl.M(8.4f), rectF.centerY(), gl.M(2.66f), paint);
        }
        if (z7) {
        }
        imageReceiver2 = imageReceiver;
        if (imageReceiver2 != null) {
        }
        if (gnVar2 != null) {
        }
        f14 = 0.0f;
        if (f5 <= 0.0f) {
        }
        if (my2Var != null) {
            canvas.save();
            if (this.t) {
            }
            f15 = this.t ? 9 : 8;
            canvas.translate(gl.M(f15) + f + gl.M(f13) + gl.M(vlVar == null ? f12 : 5.0f) + f14 + (!z6 ? -gl.M(f10) : 0), f2);
            my2Var.a(canvas);
            canvas.restore();
        }
        if (!this.R) {
            canvas.save();
            canvas.translate(f + gl.M(10.0f) + gl.M(f13) + gl.M(f12), f2);
            ic0Var = this.S;
            ic0Var.u = f4;
            if (ic0Var.w) {
                ic0Var.e = f3;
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
        m2b m2bVar = this.Y;
        if (m2bVar == null) {
            return false;
        }
        RectF rectF = m2bVar.c;
        if (!l96.e(8200) || !l96.e(131072)) {
            return false;
        }
        RectF rectF2 = gl.P;
        rectF2.set(f, f2, this.z + f, this.A + f2);
        float f3 = this.A / 2.0f;
        rectF.set(rectF2);
        rectF.inset(-gl.M(4.0f), -gl.M(4.0f));
        m2bVar.g(rectF);
        boolean d = m2bVar.d();
        m2bVar.a(canvas, en2.f(j(), en2.o(this.I, ep7.d4), en2.f(0.4f, this.L, en2.o(this.I, ep7.d4))));
        if (this.P) {
            this.c0.rewind();
            this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.c0);
            m2bVar.a(canvas, this.J);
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
            f79.h(rectF2, this.b0, this.c0);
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
            Collections.sort(arrayList, f79.Z);
            if (this.S == null) {
                ic0 ic0Var = new ic0(this.V, false);
                this.S = ic0Var;
                ic0Var.v = (short) 250;
                t43 t43Var = ib2.V;
                ic0Var.s = gl.M(20.0f);
                this.S.p = gl.M(100.0f);
                ic0 ic0Var2 = this.S;
                ic0Var2.o = this.A;
                ic0Var2.h(gl.M(22.0f));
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
        vl vlVar = this.C;
        if (vlVar == null || (imageReceiver = vlVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            j49 y = imageReceiver.y();
            if (y != null) {
                y.C(true);
                return;
            }
            km m = imageReceiver.m();
            if (m != null) {
                m.start();
            }
        }
    }

    public final void q() {
        ImageReceiver imageReceiver;
        vl vlVar = this.C;
        if (vlVar == null || (imageReceiver = vlVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            j49 y = imageReceiver.y();
            if (y != null) {
                y.stop();
                return;
            }
            km m = imageReceiver.m();
            if (m != null) {
                m.stop();
            }
        }
    }

    public void r(float f) {
        this.M = en2.f(f, this.h, en2.f(j(), this.J, this.L));
        int f2 = en2.f(f, this.f, en2.f(j(), this.I, this.K));
        this.N = f2;
        this.O = en2.f(f, this.g, gl.B(f2) > 0.8f ? 0 : 1526726655);
    }

    public void n() {
    }
}
