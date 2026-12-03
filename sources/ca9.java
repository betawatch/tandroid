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

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public abstract class ca9 {
    public int A;
    public final ImageReceiver B;
    public final dm C;
    public int D;
    public final a03 E;
    public final tn F;
    public final tn G;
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
    public fd0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final rtb W;
    public final t51 X;
    public final p5b Y;
    public final k79 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public dm f0;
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
    public final ea9 r;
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

    public ca9(ca9 ca9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, rtb rtbVar) {
        p5b p5bVar;
        k79 k79Var;
        vn vnVar = new vn(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new t51(view);
        this.W = rtbVar;
        this.R = z;
        if (ca9Var != null) {
            this.E = ca9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new a03(view, false, null);
        }
        if (this.F == null) {
            tn tnVar = new tn(true, true, true);
            this.F = tnVar;
            tnVar.L = true;
            tnVar.n(0.4f, 320L, j63.h);
            tnVar.w(ol.M(13.0f));
            tnVar.setCallback(vnVar);
            tnVar.x(ol.o());
            tnVar.N = ol.q.x;
        }
        if (this.G == null) {
            tn tnVar2 = new tn(false, false, false, true, false);
            this.G = tnVar2;
            tnVar2.w(ol.M(12.0f));
            tnVar2.setCallback(vnVar);
            tnVar2.x(ol.o());
            tnVar2.N = ol.q.x;
            tnVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        ea9 d = ea9.d(reaction);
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
                dl4.i("unsupported");
                throw null;
            }
            this.n = Long.toString(((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
        }
        this.B.p0(view);
        this.P = reactionCount.chosen;
        a03 a03Var = this.E;
        a03Var.F = false;
        a03Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (fc6.e(8200)) {
                    if (ca9Var == null || (k79Var = ca9Var.Z) == null) {
                        k79Var = new k79(R.raw.star_reaction_click, ol.M(40.0f), ol.M(40.0f));
                        this.Z = k79Var;
                    } else {
                        this.Z = k79Var;
                    }
                    this.B.g0(k79Var);
                } else {
                    this.B.g0(a.b.getResources().getDrawable(R.drawable.star_reaction).mutate());
                }
                if (ca9Var == null || (p5bVar = ca9Var.Y) == null) {
                    p5bVar = new p5b(1, lka.o() == 2 ? 18 : 8);
                }
                this.Y = p5bVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) gw6.d0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.d0(cr5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", mr3.f(tL_availableReaction.static_icon, wtb.a7, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new dm(i(), i, d.g);
            }
        }
        this.E.d(ol.M(26.0f), ol.M(100.0f));
        this.E.e = fa9.V;
        if (z) {
            this.u = yg7.s1(i).J1(reaction);
            this.t = !TextUtils.isEmpty(r1);
        }
        boolean z2 = this.t;
        tn tnVar3 = this.F;
        if (z2) {
            tnVar3.t(sx3.m(this.u, tnVar3.a.getFontMetricsInt(), false, null, 0), !of6.a0, true);
            boolean z3 = this instanceof x1a;
            a03 a03Var2 = this.E;
            if (z3) {
                a03Var2.c(this.v, false);
            } else {
                a03Var2.c(0, false);
            }
        } else {
            if (tnVar3 != null) {
                tnVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        a03 a03Var3 = this.E;
        a03Var3.H = (byte) 2;
        a03Var3.z = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.I();
        }
        fd0 fd0Var = this.S;
        if (fd0Var != null) {
            fd0Var.e();
        }
        dm dmVar = this.C;
        if (dmVar != null) {
            dmVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.K();
        }
        fd0 fd0Var = this.S;
        if (fd0Var != null) {
            fd0Var.f();
        }
        dm dmVar = this.C;
        if (dmVar != null) {
            dmVar.o(this.V);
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
        a03 a03Var;
        float f6;
        ImageReceiver imageReceiver;
        tn tnVar;
        rtb rtbVar;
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
        fd0 fd0Var;
        float f16;
        float f17;
        int M;
        int M2;
        ImageReceiver imageReceiver3;
        er5 er5Var;
        float f18;
        er5 er5Var2;
        boolean z5;
        Paint paint;
        View view2;
        r77 O1;
        int v0;
        a03 a03Var2 = this.E;
        View view3 = this.V;
        boolean z6 = this.l;
        Rect rect = this.s;
        tn tnVar2 = this.F;
        tn tnVar3 = this.G;
        rtb rtbVar2 = this.W;
        dm dmVar = this.C;
        ImageReceiver imageReceiver4 = dmVar != null ? dmVar.k : this.B;
        if (this.o) {
            if (z6) {
                this.I = -1529086;
                this.J = -1;
                this.L = -1;
                this.K = -1529086;
            } else {
                this.I = wtb.v0(l() ? wtb.Jc : wtb.tk, rtbVar2);
                this.J = wtb.v0(l() ? wtb.xk : wtb.wk, rtbVar2);
                if (view3 instanceof em1) {
                    this.L = wtb.v0(wtb.zk, rtbVar2);
                    this.K = wtb.v0(wtb.yk, rtbVar2);
                } else {
                    this.L = wtb.v0(l() ? wtb.Jc : wtb.tk, rtbVar2);
                    this.K = wtb.v0(l() ? wtb.rb : wtb.ra, rtbVar2);
                }
            }
        } else if (z6) {
            this.J = -1529086;
            this.I = 1088989954;
            this.L = -1;
            this.K = 0;
        } else {
            this.J = wtb.v0(l() ? wtb.uk : wtb.vk, rtbVar2);
            int v02 = wtb.v0(l() ? wtb.Jc : wtb.tk, rtbVar2);
            this.I = v02;
            this.I = lo2.o(v02, (int) (Color.alpha(v02) * 0.156f));
            this.L = wtb.v0(wtb.Zc, rtbVar2);
            this.K = 0;
        }
        if (!z6 && (view3 instanceof ld2) && ((ld2) view3).w2()) {
            if (this.o) {
                this.I = wtb.v0(wtb.jb, rtbVar2);
                v0 = wtb.v0(wtb.kb, rtbVar2);
                this.J = v0;
            } else {
                this.I = lo2.k(wtb.v0(wtb.hb, rtbVar2), l() ? lo2.k(wtb.v0(wtb.La, rtbVar2), wtb.v0(wtb.ua, rtbVar2)) : wtb.v0(wtb.ua, rtbVar2));
                v0 = wtb.v0(wtb.ib, rtbVar2);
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
        TextPaint textPaint = fa9.V;
        textPaint.setColor(this.M);
        if (tnVar2 != null) {
            tnVar2.u(this.M);
        }
        Paint paint2 = fa9.S;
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
            a03Var = a03Var2;
            f6 = 0.0f;
            imageReceiver = imageReceiver4;
            tnVar = tnVar3;
            rtbVar = rtbVar2;
            view = view3;
        } else {
            if (z2) {
                f6 = 0.0f;
                tnVar = tnVar3;
                a03Var = a03Var2;
                rtbVar = rtbVar2;
                imageReceiver = imageReceiver4;
                tnVar.m(0.6f, 650L, 1.6f, j63.k);
                tnVar.t(ol.p0(this.v, 0), false, true);
                view = view3;
                tnVar.t(of6.E(this.v, ','), true, true);
            } else {
                a03Var = a03Var2;
                f6 = 0.0f;
                imageReceiver = imageReceiver4;
                tnVar = tnVar3;
                rtbVar = rtbVar2;
                view = view3;
                tnVar.m(0.6f, 320L, 1.6f, j63.h);
                tnVar.t(ol.p0(this.v, 0), true, true);
            }
            this.H = z2;
        }
        float a = this.X.a(0.1f);
        int i = this.z;
        if (f5 <= 0.0f || this.R || tnVar == null || this.S != null) {
            f7 = 1.0f;
            f8 = 8.0f;
            if (f3 != 1.0f) {
                f9 = 4.0f;
                if (this.b == 3) {
                    i = (int) ig4.A(1.0f, f3, this.e, i * f3);
                }
                rectF = ol.P;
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
                    rtb rtbVar3 = rtbVar;
                    Paint U0 = wtb.U0("paintChatActionBackground", rtbVar3);
                    f13 = 20.0f;
                    Paint U02 = wtb.U0("paintChatActionBackgroundDarken", rtbVar3);
                    z4 = z3;
                    int alpha = U0.getAlpha();
                    int alpha2 = U02.getAlpha();
                    U0.setAlpha((int) (alpha * f4 * j()));
                    U02.setAlpha((int) (alpha2 * f4 * j()));
                    g(canvas, rectF, f11, U0);
                    if (rtbVar3 == null ? wtb.b1() : rtbVar3.h()) {
                        g(canvas, rectF, f11, U02);
                    }
                    U0.setAlpha(alpha);
                    U02.setAlpha(alpha2);
                }
                if (z && j() < f10) {
                    view2 = view;
                    if ((view2 instanceof ld2) && (O1 = ((ld2) view2).O1(false)) != null && !this.R) {
                        canvas.drawRoundRect(rectF, f11, f11, O1.c);
                    }
                }
                if (z7) {
                    rectF.right += ol.M(f9);
                    canvas.saveLayerAlpha(rectF, ds7.d4, 31);
                    rectF.right -= ol.M(f9);
                }
                if (this.Y != null) {
                    fc6.e(8200);
                }
                g(canvas, rectF, f11, paint2);
                if (this.R && h()) {
                    if (z7) {
                        paint = fa9.T;
                        paint.setColor(this.O);
                        paint.setAlpha((int) (paint.getAlpha() * f4));
                    } else {
                        paint = fa9.U;
                    }
                    canvas.drawCircle(rectF.right - ol.M(8.4f), rectF.centerY(), ol.M(2.66f), paint);
                }
                if (z7) {
                    canvas.restore();
                }
                imageReceiver2 = imageReceiver;
                if (imageReceiver2 != null) {
                    if (z6) {
                        M = ol.M(22.0f);
                        M2 = ol.M(f9);
                    } else if (dmVar != null) {
                        M = ol.M(24.0f);
                        M2 = ol.M(6.0f);
                        imageReceiver2.q0(ol.M(6.0f));
                    } else {
                        M = ol.M(f13);
                        M2 = ol.M(f8);
                        imageReceiver2.q0(0);
                    }
                    int i2 = (int) ((this.A - M) / f12);
                    if (this.R) {
                        M2 -= ol.M(f12);
                    }
                    int i3 = ((int) f) + M2;
                    int i4 = ((int) f2) + i2;
                    rect.set(i3, i4, i3 + M, M + i4);
                    dm dmVar2 = this.C;
                    if (dmVar2 == null || (imageReceiver3 = dmVar2.k) == null) {
                        imageReceiver3 = this.B;
                    }
                    if (imageReceiver3 != null && rect != null) {
                        imageReceiver3.j0(rect);
                    }
                    dm dmVar3 = this.C;
                    if (dmVar3 != null && this.D != this.M) {
                        int i5 = this.M;
                        this.D = i5;
                        dmVar3.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
                    }
                    if (!this.k) {
                        er5Var = null;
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
                                er5Var2 = null;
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
                            er5Var2 = null;
                            k.h(canvas, null);
                            canvas.restore();
                        } else {
                            er5Var2 = null;
                            z5 = true;
                        }
                        if (z5) {
                            imageReceiver3.h(canvas, er5Var2);
                        }
                        this.m = true;
                    } else {
                        f18 = f6;
                        er5Var = null;
                    }
                    imageReceiver3.setAlpha(f18);
                    imageReceiver3.h(canvas, er5Var);
                    this.m = false;
                }
                if (tnVar2 != null || tnVar2.i() <= 0.0f) {
                    f14 = 0.0f;
                } else {
                    canvas.save();
                    if (!this.t || h()) {
                        f17 = this.t ? 9 : 8;
                    } else {
                        f17 = 10.0f;
                    }
                    canvas.translate(ol.M(f17) + f + ol.M(f13) + ol.M(f12), f2);
                    tnVar2.setBounds(0, 0, this.z, this.A);
                    tnVar2.draw(canvas);
                    tnVar2.C = (int) (f4 * 255.0f);
                    canvas.restore();
                    f14 = tnVar2.c() + (tnVar2.i() * ol.M(f9));
                }
                if (f5 <= 0.0f && !this.R && tnVar != null && this.S == null) {
                    float max = Math.max(0.0f, (ol.M(12.0f) - tnVar.c()) / f12);
                    canvas.save();
                    if (!this.t || h()) {
                        f16 = this.t ? 9 : 8;
                    } else {
                        f16 = 10.0f;
                    }
                    canvas.translate(ol.M(f16) + f + ol.M(f13) + ol.M(dmVar == null ? f12 : 5.0f) + max, f2 - ol.M(f10));
                    tnVar.setBounds(0, 0, this.z, this.A);
                    tnVar.draw(canvas);
                    tnVar.C = (int) (255.0f * f4);
                    canvas.restore();
                } else if (a03Var != null && e()) {
                    canvas.save();
                    if (this.t || h()) {
                        f15 = this.t ? 9 : 8;
                    } else {
                        f15 = 10.0f;
                    }
                    canvas.translate(ol.M(f15) + f + ol.M(f13) + ol.M(dmVar == null ? f12 : 5.0f) + f14 + (!z6 ? -ol.M(f10) : 0), f2);
                    a03Var.a(canvas);
                    canvas.restore();
                }
                if (!this.R && this.S != null) {
                    canvas.save();
                    canvas.translate(f + ol.M(10.0f) + ol.M(f13) + ol.M(f12), f2);
                    fd0Var = this.S;
                    fd0Var.u = f4;
                    if (fd0Var.w && fd0Var.e != f3) {
                        fd0Var.e = f3;
                        if (f3 == f10) {
                            fd0Var.k();
                            fd0Var.w = false;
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
            i = (int) (tnVar.c() + ol.M(dmVar != null ? 6.0f : 4.0f) + ol.M(20.0f) + ol.M(8.0f) + ol.M(8.0f));
            tnVar.u(this.M);
            f8 = 8.0f;
            f7 = 1.0f;
        }
        f9 = 4.0f;
        rectF = ol.P;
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
            if (view2 instanceof ld2) {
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
            canvas.drawCircle(rectF.right - ol.M(8.4f), rectF.centerY(), ol.M(2.66f), paint);
        }
        if (z7) {
        }
        imageReceiver2 = imageReceiver;
        if (imageReceiver2 != null) {
        }
        if (tnVar2 != null) {
        }
        f14 = 0.0f;
        if (f5 <= 0.0f) {
        }
        if (a03Var != null) {
            canvas.save();
            if (this.t) {
            }
            f15 = this.t ? 9 : 8;
            canvas.translate(ol.M(f15) + f + ol.M(f13) + ol.M(dmVar == null ? f12 : 5.0f) + f14 + (!z6 ? -ol.M(f10) : 0), f2);
            a03Var.a(canvas);
            canvas.restore();
        }
        if (!this.R) {
            canvas.save();
            canvas.translate(f + ol.M(10.0f) + ol.M(f13) + ol.M(f12), f2);
            fd0Var = this.S;
            fd0Var.u = f4;
            if (fd0Var.w) {
                fd0Var.e = f3;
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
        p5b p5bVar = this.Y;
        if (p5bVar == null) {
            return false;
        }
        RectF rectF = p5bVar.c;
        if (!fc6.e(8200) || !fc6.e(131072)) {
            return false;
        }
        RectF rectF2 = ol.P;
        rectF2.set(f, f2, this.z + f, this.A + f2);
        float f3 = this.A / 2.0f;
        rectF.set(rectF2);
        rectF.inset(-ol.M(4.0f), -ol.M(4.0f));
        p5bVar.g(rectF);
        boolean d = p5bVar.d();
        p5bVar.a(canvas, lo2.f(j(), lo2.o(this.I, ds7.d4), lo2.f(0.4f, this.L, lo2.o(this.I, ds7.d4))));
        if (this.P) {
            this.c0.rewind();
            this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.c0);
            p5bVar.a(canvas, this.J);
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
            fa9.h(rectF2, this.b0, this.c0);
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
            Collections.sort(arrayList, fa9.Z);
            if (this.S == null) {
                fd0 fd0Var = new fd0(this.V, false);
                this.S = fd0Var;
                fd0Var.v = (short) 250;
                j63 j63Var = pc2.V;
                fd0Var.s = ol.M(20.0f);
                this.S.p = ol.M(100.0f);
                fd0 fd0Var2 = this.S;
                fd0Var2.o = this.A;
                fd0Var2.h(ol.M(22.0f));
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
        dm dmVar = this.C;
        if (dmVar == null || (imageReceiver = dmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            k79 y = imageReceiver.y();
            if (y != null) {
                y.D(true);
                return;
            }
            sm m = imageReceiver.m();
            if (m != null) {
                m.start();
            }
        }
    }

    public final void q() {
        ImageReceiver imageReceiver;
        dm dmVar = this.C;
        if (dmVar == null || (imageReceiver = dmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            k79 y = imageReceiver.y();
            if (y != null) {
                y.stop();
                return;
            }
            sm m = imageReceiver.m();
            if (m != null) {
                m.stop();
            }
        }
    }

    public void r(float f) {
        this.M = lo2.f(f, this.h, lo2.f(j(), this.J, this.L));
        int f2 = lo2.f(f, this.f, lo2.f(j(), this.I, this.K));
        this.N = f2;
        this.O = lo2.f(f, this.g, ol.B(f2) > 0.8f ? 0 : 1526726655);
    }

    public void n() {
    }
}
