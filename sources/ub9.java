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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public abstract class ub9 {
    public int A;
    public final ImageReceiver B;
    public final jm C;
    public int D;
    public final f03 E;
    public final zn F;
    public final zn G;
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
    public ld0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final nvb W;
    public final z51 X;
    public final n7b Y;
    public final d99 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public jm f0;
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
    public final wb9 r;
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

    public ub9(ub9 ub9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, nvb nvbVar) {
        n7b n7bVar;
        d99 d99Var;
        bo boVar = new bo(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new z51(view);
        this.W = nvbVar;
        this.R = z;
        if (ub9Var != null) {
            this.E = ub9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new f03(view, false, null);
        }
        if (this.F == null) {
            zn znVar = new zn(true, true, true);
            this.F = znVar;
            znVar.L = true;
            znVar.n(0.4f, 320L, n63.h);
            znVar.w(ul.M(13.0f));
            znVar.setCallback(boVar);
            znVar.x(ul.o());
            znVar.N = ul.q.x;
        }
        if (this.G == null) {
            zn znVar2 = new zn(false, false, false, true, false);
            this.G = znVar2;
            znVar2.w(ul.M(12.0f));
            znVar2.setCallback(boVar);
            znVar2.x(ul.o());
            znVar2.N = ul.q.x;
            znVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        wb9 d = wb9.d(reaction);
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
                ql4.i("unsupported");
                throw null;
            }
            this.n = Long.toString(((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
        }
        this.B.p0(view);
        this.P = reactionCount.chosen;
        f03 f03Var = this.E;
        f03Var.F = false;
        f03Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (wc6.e(8200)) {
                    if (ub9Var == null || (d99Var = ub9Var.Z) == null) {
                        d99Var = new d99(R.raw.star_reaction_click, ul.M(40.0f), ul.M(40.0f));
                        this.Z = d99Var;
                    } else {
                        this.Z = d99Var;
                    }
                    this.B.g0(d99Var);
                } else {
                    this.B.g0(a.b.getResources().getDrawable(R.drawable.star_reaction).mutate());
                }
                if (ub9Var == null || (n7bVar = ub9Var.Y) == null) {
                    n7bVar = new n7b(1, fma.o() == 2 ? 18 : 8);
                }
                this.Y = n7bVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) yw6.d0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.d0(sr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", sr3.f(tL_availableReaction.static_icon, svb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new jm(i(), i, d.g);
            }
        }
        this.E.d(ul.M(26.0f), ul.M(100.0f));
        this.E.e = xb9.V;
        if (z) {
            this.u = qh7.s1(i).J1(reaction);
            this.t = !TextUtils.isEmpty(r1);
        }
        boolean z2 = this.t;
        zn znVar3 = this.F;
        if (z2) {
            znVar3.t(yx3.m(this.u, znVar3.a.getFontMetricsInt(), false, null, 0), !fg6.a0, true);
            boolean z3 = this instanceof p3a;
            f03 f03Var2 = this.E;
            if (z3) {
                f03Var2.c(this.v, false);
            } else {
                f03Var2.c(0, false);
            }
        } else {
            if (znVar3 != null) {
                znVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        f03 f03Var3 = this.E;
        f03Var3.H = (byte) 2;
        f03Var3.z = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
        ld0 ld0Var = this.S;
        if (ld0Var != null) {
            ld0Var.e();
        }
        jm jmVar = this.C;
        if (jmVar != null) {
            jmVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
        ld0 ld0Var = this.S;
        if (ld0Var != null) {
            ld0Var.f();
        }
        jm jmVar = this.C;
        if (jmVar != null) {
            jmVar.o(this.V);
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
        f03 f03Var;
        float f6;
        ImageReceiver imageReceiver;
        zn znVar;
        nvb nvbVar;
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
        ld0 ld0Var;
        float f16;
        float f17;
        int M;
        int M2;
        ImageReceiver imageReceiver3;
        ur5 ur5Var;
        float f18;
        ur5 ur5Var2;
        boolean z5;
        Paint paint;
        View view2;
        j87 N1;
        int w0;
        f03 f03Var2 = this.E;
        View view3 = this.V;
        boolean z6 = this.l;
        Rect rect = this.s;
        zn znVar2 = this.F;
        zn znVar3 = this.G;
        nvb nvbVar2 = this.W;
        jm jmVar = this.C;
        ImageReceiver imageReceiver4 = jmVar != null ? jmVar.k : this.B;
        if (this.o) {
            if (z6) {
                this.I = -1529086;
                this.J = -1;
                this.L = -1;
                this.K = -1529086;
            } else {
                this.I = svb.w0(l() ? svb.Jc : svb.rk, nvbVar2);
                this.J = svb.w0(l() ? svb.vk : svb.uk, nvbVar2);
                if (view3 instanceof km1) {
                    this.L = svb.w0(svb.xk, nvbVar2);
                    this.K = svb.w0(svb.wk, nvbVar2);
                } else {
                    this.L = svb.w0(l() ? svb.Jc : svb.rk, nvbVar2);
                    this.K = svb.w0(l() ? svb.rb : svb.ra, nvbVar2);
                }
            }
        } else if (z6) {
            this.J = -1529086;
            this.I = 1088989954;
            this.L = -1;
            this.K = 0;
        } else {
            this.J = svb.w0(l() ? svb.sk : svb.tk, nvbVar2);
            int w02 = svb.w0(l() ? svb.Jc : svb.rk, nvbVar2);
            this.I = w02;
            this.I = qo2.o(w02, (int) (Color.alpha(w02) * 0.156f));
            this.L = svb.w0(svb.Zc, nvbVar2);
            this.K = 0;
        }
        if (!z6 && (view3 instanceof qd2) && ((qd2) view3).u2()) {
            if (this.o) {
                this.I = svb.w0(svb.jb, nvbVar2);
                w0 = svb.w0(svb.kb, nvbVar2);
                this.J = w0;
            } else {
                this.I = qo2.k(svb.w0(svb.hb, nvbVar2), l() ? qo2.k(svb.w0(svb.La, nvbVar2), svb.w0(svb.ua, nvbVar2)) : svb.w0(svb.ua, nvbVar2));
                w0 = svb.w0(svb.ib, nvbVar2);
                this.J = w0;
            }
            this.L = w0;
            this.K = this.I;
        }
        if (this.p) {
            this.I = 0;
            this.K = 0;
        }
        r(f3);
        TextPaint textPaint = xb9.V;
        textPaint.setColor(this.M);
        if (znVar2 != null) {
            znVar2.u(this.M);
        }
        Paint paint2 = xb9.S;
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
            f03Var = f03Var2;
            f6 = 0.0f;
            imageReceiver = imageReceiver4;
            znVar = znVar3;
            nvbVar = nvbVar2;
            view = view3;
        } else {
            if (z2) {
                f6 = 0.0f;
                znVar = znVar3;
                f03Var = f03Var2;
                nvbVar = nvbVar2;
                imageReceiver = imageReceiver4;
                znVar.m(0.6f, 650L, 1.6f, n63.k);
                znVar.t(ul.p0(this.v, 0), false, true);
                view = view3;
                znVar.t(fg6.E(this.v, ','), true, true);
            } else {
                f03Var = f03Var2;
                f6 = 0.0f;
                imageReceiver = imageReceiver4;
                znVar = znVar3;
                nvbVar = nvbVar2;
                view = view3;
                znVar.m(0.6f, 320L, 1.6f, n63.h);
                znVar.t(ul.p0(this.v, 0), true, true);
            }
            this.H = z2;
        }
        float a = this.X.a(0.1f);
        int i = this.z;
        if (f5 <= 0.0f || this.R || znVar == null || this.S != null) {
            f7 = 1.0f;
            f8 = 8.0f;
            if (f3 != 1.0f) {
                f9 = 4.0f;
                if (this.b == 3) {
                    i = (int) xg4.A(1.0f, f3, this.e, i * f3);
                }
                rectF = ul.P;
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
                    nvb nvbVar3 = nvbVar;
                    Paint V0 = svb.V0("paintChatActionBackground", nvbVar3);
                    f13 = 20.0f;
                    Paint V02 = svb.V0("paintChatActionBackgroundDarken", nvbVar3);
                    z4 = z3;
                    int alpha = V0.getAlpha();
                    int alpha2 = V02.getAlpha();
                    V0.setAlpha((int) (alpha * f4 * j()));
                    V02.setAlpha((int) (alpha2 * f4 * j()));
                    g(canvas, rectF, f11, V0);
                    if (nvbVar3 == null ? svb.d1() : nvbVar3.h()) {
                        g(canvas, rectF, f11, V02);
                    }
                    V0.setAlpha(alpha);
                    V02.setAlpha(alpha2);
                }
                if (z && j() < f10) {
                    view2 = view;
                    if ((view2 instanceof qd2) && (N1 = ((qd2) view2).N1(false)) != null && !this.R) {
                        canvas.drawRoundRect(rectF, f11, f11, N1.c);
                    }
                }
                if (z7) {
                    rectF.right += ul.M(f9);
                    canvas.saveLayerAlpha(rectF, yt7.d4, 31);
                    rectF.right -= ul.M(f9);
                }
                if (this.Y != null) {
                    wc6.e(8200);
                }
                g(canvas, rectF, f11, paint2);
                if (this.R && h()) {
                    if (z7) {
                        paint = xb9.T;
                        paint.setColor(this.O);
                        paint.setAlpha((int) (paint.getAlpha() * f4));
                    } else {
                        paint = xb9.U;
                    }
                    canvas.drawCircle(rectF.right - ul.M(8.4f), rectF.centerY(), ul.M(2.66f), paint);
                }
                if (z7) {
                    canvas.restore();
                }
                imageReceiver2 = imageReceiver;
                if (imageReceiver2 != null) {
                    if (z6) {
                        M = ul.M(22.0f);
                        M2 = ul.M(f9);
                    } else if (jmVar != null) {
                        M = ul.M(24.0f);
                        M2 = ul.M(6.0f);
                        imageReceiver2.q0(ul.M(6.0f));
                    } else {
                        M = ul.M(f13);
                        M2 = ul.M(f8);
                        imageReceiver2.q0(0);
                    }
                    int i2 = (int) ((this.A - M) / f12);
                    if (this.R) {
                        M2 -= ul.M(f12);
                    }
                    int i3 = ((int) f) + M2;
                    int i4 = ((int) f2) + i2;
                    rect.set(i3, i4, i3 + M, M + i4);
                    jm jmVar2 = this.C;
                    if (jmVar2 == null || (imageReceiver3 = jmVar2.k) == null) {
                        imageReceiver3 = this.B;
                    }
                    if (imageReceiver3 != null && rect != null) {
                        imageReceiver3.j0(rect);
                    }
                    jm jmVar3 = this.C;
                    if (jmVar3 != null && this.D != this.M) {
                        int i5 = this.M;
                        this.D = i5;
                        jmVar3.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
                    }
                    if (!this.k) {
                        ur5Var = null;
                        f18 = f6;
                    } else if (this.l || this.i > 1 || !m() || !this.P) {
                        ImageReceiver k = k();
                        if (k != null) {
                            boolean z8 = k.y() == null || !k.y().q();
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
                                ur5Var2 = null;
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
                            ur5Var2 = null;
                            k.h(canvas, null);
                            canvas.restore();
                        } else {
                            ur5Var2 = null;
                            z5 = true;
                        }
                        if (z5) {
                            imageReceiver3.h(canvas, ur5Var2);
                        }
                        this.m = true;
                    } else {
                        f18 = f6;
                        ur5Var = null;
                    }
                    imageReceiver3.setAlpha(f18);
                    imageReceiver3.h(canvas, ur5Var);
                    this.m = false;
                }
                if (znVar2 != null || znVar2.i() <= 0.0f) {
                    f14 = 0.0f;
                } else {
                    canvas.save();
                    if (!this.t || h()) {
                        f17 = this.t ? 9 : 8;
                    } else {
                        f17 = 10.0f;
                    }
                    canvas.translate(ul.M(f17) + f + ul.M(f13) + ul.M(f12), f2);
                    znVar2.setBounds(0, 0, this.z, this.A);
                    znVar2.draw(canvas);
                    znVar2.C = (int) (f4 * 255.0f);
                    canvas.restore();
                    f14 = znVar2.c() + (znVar2.i() * ul.M(f9));
                }
                if (f5 <= 0.0f && !this.R && znVar != null && this.S == null) {
                    float max = Math.max(0.0f, (ul.M(12.0f) - znVar.c()) / f12);
                    canvas.save();
                    if (!this.t || h()) {
                        f16 = this.t ? 9 : 8;
                    } else {
                        f16 = 10.0f;
                    }
                    canvas.translate(ul.M(f16) + f + ul.M(f13) + ul.M(jmVar == null ? f12 : 5.0f) + max, f2 - ul.M(f10));
                    znVar.setBounds(0, 0, this.z, this.A);
                    znVar.draw(canvas);
                    znVar.C = (int) (255.0f * f4);
                    canvas.restore();
                } else if (f03Var != null && e()) {
                    canvas.save();
                    if (this.t || h()) {
                        f15 = this.t ? 9 : 8;
                    } else {
                        f15 = 10.0f;
                    }
                    canvas.translate(ul.M(f15) + f + ul.M(f13) + ul.M(jmVar == null ? f12 : 5.0f) + f14 + (!z6 ? -ul.M(f10) : 0), f2);
                    f03Var.a(canvas);
                    canvas.restore();
                }
                if (!this.R && this.S != null) {
                    canvas.save();
                    canvas.translate(f + ul.M(10.0f) + ul.M(f13) + ul.M(f12), f2);
                    ld0Var = this.S;
                    ld0Var.u = f4;
                    if (ld0Var.w && ld0Var.e != f3) {
                        ld0Var.e = f3;
                        if (f3 == f10) {
                            ld0Var.k();
                            ld0Var.w = false;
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
            i = (int) (znVar.c() + ul.M(jmVar != null ? 6.0f : 4.0f) + ul.M(20.0f) + ul.M(8.0f) + ul.M(8.0f));
            znVar.u(this.M);
            f8 = 8.0f;
            f7 = 1.0f;
        }
        f9 = 4.0f;
        rectF = ul.P;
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
            if (view2 instanceof qd2) {
                canvas.drawRoundRect(rectF, f11, f11, N1.c);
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
            canvas.drawCircle(rectF.right - ul.M(8.4f), rectF.centerY(), ul.M(2.66f), paint);
        }
        if (z7) {
        }
        imageReceiver2 = imageReceiver;
        if (imageReceiver2 != null) {
        }
        if (znVar2 != null) {
        }
        f14 = 0.0f;
        if (f5 <= 0.0f) {
        }
        if (f03Var != null) {
            canvas.save();
            if (this.t) {
            }
            f15 = this.t ? 9 : 8;
            canvas.translate(ul.M(f15) + f + ul.M(f13) + ul.M(jmVar == null ? f12 : 5.0f) + f14 + (!z6 ? -ul.M(f10) : 0), f2);
            f03Var.a(canvas);
            canvas.restore();
        }
        if (!this.R) {
            canvas.save();
            canvas.translate(f + ul.M(10.0f) + ul.M(f13) + ul.M(f12), f2);
            ld0Var = this.S;
            ld0Var.u = f4;
            if (ld0Var.w) {
                ld0Var.e = f3;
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
        n7b n7bVar = this.Y;
        if (n7bVar == null) {
            return false;
        }
        RectF rectF = n7bVar.c;
        if (!wc6.e(8200) || !wc6.e(131072)) {
            return false;
        }
        RectF rectF2 = ul.P;
        rectF2.set(f, f2, this.z + f, this.A + f2);
        float f3 = this.A / 2.0f;
        rectF.set(rectF2);
        rectF.inset(-ul.M(4.0f), -ul.M(4.0f));
        n7bVar.g(rectF);
        boolean d = n7bVar.d();
        n7bVar.a(canvas, qo2.f(j(), qo2.o(this.I, yt7.d4), qo2.f(0.4f, this.L, qo2.o(this.I, yt7.d4))));
        if (this.P) {
            this.c0.rewind();
            this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.c0);
            n7bVar.a(canvas, this.J);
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
            xb9.h(rectF2, this.b0, this.c0);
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
            Collections.sort(arrayList, xb9.Z);
            if (this.S == null) {
                ld0 ld0Var = new ld0(this.V, false);
                this.S = ld0Var;
                ld0Var.v = (short) 250;
                n63 n63Var = uc2.V;
                ld0Var.s = ul.M(20.0f);
                this.S.p = ul.M(100.0f);
                ld0 ld0Var2 = this.S;
                ld0Var2.o = this.A;
                ld0Var2.h(ul.M(22.0f));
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
        jm jmVar = this.C;
        if (jmVar == null || (imageReceiver = jmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            d99 y = imageReceiver.y();
            if (y != null) {
                y.D(true);
                return;
            }
            ym m = imageReceiver.m();
            if (m != null) {
                m.start();
            }
        }
    }

    public final void q() {
        ImageReceiver imageReceiver;
        jm jmVar = this.C;
        if (jmVar == null || (imageReceiver = jmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            d99 y = imageReceiver.y();
            if (y != null) {
                y.stop();
                return;
            }
            ym m = imageReceiver.m();
            if (m != null) {
                m.stop();
            }
        }
    }

    public void r(float f) {
        this.M = qo2.f(f, this.h, qo2.f(j(), this.J, this.L));
        int f2 = qo2.f(f, this.f, qo2.f(j(), this.I, this.K));
        this.N = f2;
        this.O = qo2.f(f, this.g, ul.B(f2) > 0.8f ? 0 : 1526726655);
    }

    public void n() {
    }
}
