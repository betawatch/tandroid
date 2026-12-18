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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public abstract class tk9 {
    public int A;
    public final ImageReceiver B;
    public final rm C;
    public int D;
    public final z13 E;
    public final jo F;
    public final jo G;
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
    public ce0 S;
    public ArrayList T;
    public final int U;
    public final View V;
    public final f6c W;
    public final v61 X;
    public final qhb Y;
    public final bi9 Z;
    public final TLRPC.ReactionCount a;
    public byte b;
    public int c;
    public int d;
    public boolean d0;
    public int e;
    public ImageReceiver e0;
    public int f;
    public rm f0;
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
    public final vk9 r;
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

    public tk9(tk9 tk9Var, int i, View view, TLRPC.ReactionCount reactionCount, boolean z, f6c f6cVar) {
        qhb qhbVar;
        bi9 bi9Var;
        lo loVar = new lo(this, (byte) 8);
        this.U = i;
        this.V = view;
        this.X = new v61(view);
        this.W = f6cVar;
        this.R = z;
        if (tk9Var != null) {
            this.E = tk9Var.E;
        }
        if (this.B == null) {
            this.B = new ImageReceiver(null);
        }
        if (this.E == null) {
            this.E = new z13(null, view, false);
        }
        if (this.F == null) {
            jo joVar = new jo(true, true, true);
            this.F = joVar;
            joVar.L = true;
            joVar.n(0.4f, 320L, i83.h);
            joVar.w(cm.M(13.0f));
            joVar.setCallback(loVar);
            joVar.x(cm.o());
            joVar.N = cm.q.x;
        }
        if (this.G == null) {
            jo joVar2 = new jo(false, false, false, true, false);
            this.G = joVar2;
            joVar2.w(cm.M(12.0f));
            joVar2.setCallback(loVar);
            joVar2.x(cm.o());
            joVar2.N = cm.q.x;
            joVar2.B = 0.35f;
        }
        this.a = reactionCount;
        TLRPC.Reaction reaction = reactionCount.reaction;
        this.q = reaction;
        vk9 d = vk9.d(reaction);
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
                cq4.i("unsupported");
                throw null;
            }
            this.n = Long.toString(((TLRPC.TL_reactionCustomEmoji) reaction).document_id);
        }
        this.B.o0(view);
        this.P = reactionCount.chosen;
        z13 z13Var = this.E;
        z13Var.E = false;
        z13Var.a = true;
        if (reaction != null) {
            if (d.a) {
                this.l = true;
                if (fk6.e(8200)) {
                    if (tk9Var == null || (bi9Var = tk9Var.Z) == null) {
                        bi9Var = new bi9(R.raw.star_reaction_click, cm.M(40.0f), cm.M(40.0f));
                        this.Z = bi9Var;
                    } else {
                        this.Z = bi9Var;
                    }
                    this.B.f0(bi9Var);
                } else {
                    this.B.f0(a.b.getResources().getDrawable(R.drawable.star_reaction).mutate());
                }
                if (tk9Var == null || (qhbVar = tk9Var.Y) == null) {
                    qhbVar = new qhb(1, hwa.o() == 2 ? 18 : 8);
                }
                this.Y = qhbVar;
            } else if (d.f != null) {
                TLRPC.TL_availableReaction tL_availableReaction = (TLRPC.TL_availableReaction) l47.d0(i).r.get(d.f);
                if (tL_availableReaction != null) {
                    this.B.c0(qy5.b(tL_availableReaction.center_icon), "40_40_lastreactframe", av3.f(tL_availableReaction.static_icon, j6c.U6, 1.0f, null), "webp", tL_availableReaction, 1);
                }
            } else if (d.g != 0) {
                this.C = new rm(i(), i, d.g);
            }
        }
        this.E.d(cm.M(26.0f), cm.M(100.0f));
        this.E.e = wk9.W;
        if (z) {
            this.u = ep7.s1(i).J1(reaction);
            this.t = !TextUtils.isEmpty(r1);
        }
        boolean z2 = this.t;
        jo joVar3 = this.F;
        if (z2) {
            joVar3.t(m14.m(this.u, joVar3.a.getFontMetricsInt(), false, null, 0), !on6.a0, true);
            boolean z3 = this instanceof dda;
            z13 z13Var2 = this.E;
            if (z3) {
                z13Var2.c(this.v, false);
            } else {
                z13Var2.c(0, false);
            }
        } else {
            if (joVar3 != null) {
                joVar3.t("", false, true);
            }
            this.E.c(this.v, false);
        }
        z13 z13Var3 = this.E;
        z13Var3.G = (byte) 2;
        z13Var3.y = 3;
    }

    public final void a() {
        this.d0 = true;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.H();
        }
        ce0 ce0Var = this.S;
        if (ce0Var != null) {
            ce0Var.e();
        }
        rm rmVar = this.C;
        if (rmVar != null) {
            rmVar.b(this.V);
        }
    }

    public final void b() {
        this.d0 = false;
        ImageReceiver imageReceiver = this.B;
        if (imageReceiver != null) {
            imageReceiver.J();
        }
        ce0 ce0Var = this.S;
        if (ce0Var != null) {
            ce0Var.f();
        }
        rm rmVar = this.C;
        if (rmVar != null) {
            rmVar.o(this.V);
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

    /* JADX WARN: Removed duplicated region for block: B:158:0x048a  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x04e8  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x059f  */
    /* JADX WARN: Removed duplicated region for block: B:192:0x05d5  */
    /* JADX WARN: Removed duplicated region for block: B:195:0x05e5  */
    /* JADX WARN: Removed duplicated region for block: B:198:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:204:0x0553  */
    /* JADX WARN: Removed duplicated region for block: B:213:0x057c  */
    /* JADX WARN: Removed duplicated region for block: B:216:0x0587  */
    /* JADX WARN: Removed duplicated region for block: B:218:0x058f  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x056c  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0282  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x02c2  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0303  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0311  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x031c  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0349  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0350  */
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
        ce0 ce0Var;
        float f12;
        float f13;
        int M;
        int M2;
        ImageReceiver imageReceiver3;
        boolean z4;
        Paint paint2;
        sf7 O1;
        int u0;
        z13 z13Var = this.E;
        View view = this.V;
        boolean z5 = this.l;
        Rect rect2 = this.s;
        jo joVar = this.F;
        jo joVar2 = this.G;
        f6c f6cVar = this.W;
        rm rmVar = this.C;
        ImageReceiver imageReceiver4 = rmVar != null ? rmVar.k : this.B;
        if (this.o) {
            if (z5) {
                this.I = -1529086;
                this.J = -1;
                this.L = -1;
                this.K = -1529086;
            } else {
                this.I = j6c.u0(m() ? j6c.Dc : j6c.lk, f6cVar);
                this.J = j6c.u0(m() ? j6c.pk : j6c.ok, f6cVar);
                if (view instanceof hn1) {
                    this.L = j6c.u0(j6c.rk, f6cVar);
                    this.K = j6c.u0(j6c.qk, f6cVar);
                } else {
                    this.L = j6c.u0(m() ? j6c.Dc : j6c.lk, f6cVar);
                    this.K = j6c.u0(m() ? j6c.lb : j6c.la, f6cVar);
                }
            }
        } else if (z5) {
            this.J = -1529086;
            this.I = 1088989954;
            this.L = -1;
            this.K = 0;
        } else {
            this.J = j6c.u0(m() ? j6c.mk : j6c.nk, f6cVar);
            int u02 = j6c.u0(m() ? j6c.Dc : j6c.lk, f6cVar);
            this.I = u02;
            this.I = lq2.o(u02, (int) (Color.alpha(u02) * 0.156f));
            this.L = j6c.u0(j6c.Tc, f6cVar);
            this.K = 0;
        }
        if (!z5 && (view instanceof bf2) && ((bf2) view).x2()) {
            if (this.o) {
                this.I = j6c.u0(j6c.db, f6cVar);
                u0 = j6c.u0(j6c.eb, f6cVar);
                this.J = u0;
            } else {
                this.I = lq2.k(j6c.u0(j6c.bb, f6cVar), m() ? lq2.k(j6c.u0(j6c.Fa, f6cVar), j6c.u0(j6c.oa, f6cVar)) : j6c.u0(j6c.oa, f6cVar));
                u0 = j6c.u0(j6c.cb, f6cVar);
                this.J = u0;
            }
            this.L = u0;
            this.K = this.I;
        }
        if (this.p) {
            this.I = 0;
            this.K = 0;
        }
        s(f3);
        TextPaint textPaint = wk9.W;
        textPaint.setColor(this.M);
        if (joVar != null) {
            joVar.u(this.M);
        }
        Paint paint3 = wk9.T;
        paint3.setColor(this.N);
        boolean z6 = this.R && h() && Color.alpha(this.O) == 0;
        if (f4 != 1.0f) {
            textPaint.setAlpha((int) (textPaint.getAlpha() * f4));
            paint3.setAlpha((int) (paint3.getAlpha() * f4));
        }
        if (imageReceiver4 != null) {
            imageReceiver4.setAlpha(f4);
        }
        if (f5 <= 0.0f || this.H == z2) {
            f6 = 0.0f;
            rect = rect2;
            paint = paint3;
            imageReceiver = imageReceiver4;
        } else {
            if (z2) {
                f6 = 0.0f;
                imageReceiver = imageReceiver4;
                paint = paint3;
                joVar2.m(0.6f, 650L, 1.6f, i83.k);
                joVar2.t(cm.p0(this.v, 0), false, true);
                rect = rect2;
                joVar2.t(on6.E(this.v, ','), true, true);
            } else {
                f6 = 0.0f;
                rect = rect2;
                paint = paint3;
                imageReceiver = imageReceiver4;
                joVar2.m(0.6f, 320L, 1.6f, i83.h);
                joVar2.t(cm.p0(this.v, 0), true, true);
            }
            this.H = z2;
        }
        float a = this.X.a(0.1f);
        int i = this.z;
        if (f5 > 0.0f && !this.R && joVar2 != null && this.S == null) {
            i = (int) (joVar2.c() + cm.M(rmVar != null ? 6.0f : 4.0f) + cm.M(20.0f) + cm.M(8.0f) + cm.M(8.0f));
            joVar2.u(this.M);
        } else if (f3 != 1.0f) {
            f7 = 8.0f;
            if (this.b == 3) {
                i = (int) nk4.z(1.0f, f3, this.e, i * f3);
            }
            RectF rectF = cm.P;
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
            xpa l = l();
            if (j() > f6 || l == null) {
                f8 = 2.0f;
            } else {
                f8 = 2.0f;
                if (!this.p) {
                    f9 = 20.0f;
                    g(canvas, rectF, f15, l.b(j() * f4, 1));
                    if (z && j() < 1.0f && (view instanceof bf2) && (O1 = ((bf2) view).O1(false)) != null && !this.R) {
                        canvas.drawRoundRect(rectF, f15, f15, O1.c);
                    }
                    if (z6) {
                        rectF.right += cm.M(4.0f);
                        canvas.saveLayerAlpha(rectF, v18.d4, 31);
                        rectF.right -= cm.M(4.0f);
                    }
                    if (this.Y != null) {
                        fk6.e(8200);
                    }
                    g(canvas, rectF, f15, paint);
                    if (this.R && h()) {
                        if (z6) {
                            paint2 = wk9.U;
                            paint2.setColor(this.O);
                            paint2.setAlpha((int) (paint2.getAlpha() * f4));
                        } else {
                            paint2 = wk9.V;
                        }
                        canvas.drawCircle(rectF.right - cm.M(8.4f), rectF.centerY(), cm.M(2.66f), paint2);
                    }
                    if (z6) {
                        canvas.restore();
                    }
                    imageReceiver2 = imageReceiver;
                    if (imageReceiver2 != null) {
                        if (z5) {
                            M = cm.M(22.0f);
                            M2 = cm.M(4.0f);
                        } else if (rmVar != null) {
                            M = cm.M(24.0f);
                            M2 = cm.M(6.0f);
                            imageReceiver2.p0(cm.M(6.0f));
                        } else {
                            M = cm.M(f9);
                            M2 = cm.M(f7);
                            imageReceiver2.p0(0);
                        }
                        int i2 = (int) ((this.A - M) / f8);
                        if (this.R) {
                            M2 -= cm.M(f8);
                        }
                        int i3 = ((int) f) + M2;
                        int i4 = ((int) f2) + i2;
                        Rect rect3 = rect;
                        rect3.set(i3, i4, i3 + M, M + i4);
                        rm rmVar2 = this.C;
                        if (rmVar2 == null || (imageReceiver3 = rmVar2.k) == null) {
                            imageReceiver3 = this.B;
                        }
                        if (imageReceiver3 != null && rect3 != null) {
                            imageReceiver3.i0(rect3);
                        }
                        rm rmVar3 = this.C;
                        if (rmVar3 != null && this.D != this.M) {
                            int i5 = this.M;
                            this.D = i5;
                            rmVar3.setColorFilter(new PorterDuffColorFilter(i5, PorterDuff.Mode.SRC_IN));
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
                    if (joVar != null || joVar.i() <= 0.0f) {
                        f10 = 0.0f;
                    } else {
                        canvas.save();
                        if (!this.t || h()) {
                            f13 = this.t ? 9 : 8;
                        } else {
                            f13 = 10.0f;
                        }
                        canvas.translate(cm.M(f13) + f + cm.M(f9) + cm.M(f8), f2);
                        joVar.setBounds(0, 0, this.z, this.A);
                        joVar.draw(canvas);
                        joVar.C = (int) (f4 * 255.0f);
                        canvas.restore();
                        f10 = joVar.c() + (joVar.i() * cm.M(4.0f));
                    }
                    if (f5 <= 0.0f && !this.R && joVar2 != null && this.S == null) {
                        float max = Math.max(0.0f, (cm.M(12.0f) - joVar2.c()) / f8);
                        canvas.save();
                        if (!this.t || h()) {
                            f12 = this.t ? 9 : 8;
                        } else {
                            f12 = 10.0f;
                        }
                        canvas.translate(cm.M(f12) + f + cm.M(f9) + cm.M(rmVar == null ? f8 : 5.0f) + max, f2 - cm.M(1.0f));
                        joVar2.setBounds(0, 0, this.z, this.A);
                        joVar2.draw(canvas);
                        joVar2.C = (int) (255.0f * f4);
                        canvas.restore();
                    } else if (z13Var != null && e()) {
                        canvas.save();
                        if (this.t || h()) {
                            f11 = this.t ? 9 : 8;
                        } else {
                            f11 = 10.0f;
                        }
                        canvas.translate(cm.M(f11) + f + cm.M(f9) + cm.M(rmVar == null ? f8 : 5.0f) + f10 + (!z5 ? -cm.M(1.0f) : 0), f2);
                        z13Var.a(canvas);
                        canvas.restore();
                    }
                    if (!this.R && this.S != null) {
                        canvas.save();
                        canvas.translate(f + cm.M(10.0f) + cm.M(f9) + cm.M(f8), f2);
                        ce0Var = this.S;
                        ce0Var.u = f4;
                        if (ce0Var.w && ce0Var.e != f3) {
                            ce0Var.e = f3;
                            if (f3 == 1.0f) {
                                ce0Var.k();
                                ce0Var.w = false;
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
                canvas.drawRoundRect(rectF, f15, f15, O1.c);
            }
            if (z6) {
            }
            if (this.Y != null) {
            }
            g(canvas, rectF, f15, paint);
            if (this.R) {
                if (z6) {
                }
                canvas.drawCircle(rectF.right - cm.M(8.4f), rectF.centerY(), cm.M(2.66f), paint2);
            }
            if (z6) {
            }
            imageReceiver2 = imageReceiver;
            if (imageReceiver2 != null) {
            }
            if (joVar != null) {
            }
            f10 = 0.0f;
            if (f5 <= 0.0f) {
            }
            if (z13Var != null) {
                canvas.save();
                if (this.t) {
                }
                f11 = this.t ? 9 : 8;
                canvas.translate(cm.M(f11) + f + cm.M(f9) + cm.M(rmVar == null ? f8 : 5.0f) + f10 + (!z5 ? -cm.M(1.0f) : 0), f2);
                z13Var.a(canvas);
                canvas.restore();
            }
            if (!this.R) {
                canvas.save();
                canvas.translate(f + cm.M(10.0f) + cm.M(f9) + cm.M(f8), f2);
                ce0Var = this.S;
                ce0Var.u = f4;
                if (ce0Var.w) {
                    ce0Var.e = f3;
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
        RectF rectF2 = cm.P;
        float f142 = i;
        rectF2.set(f, f2, f + f142, this.A + f2);
        if (a == 1.0f) {
        }
        float f152 = this.A / 2.0f;
        xpa l2 = l();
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
        if (joVar != null) {
        }
        f10 = 0.0f;
        if (f5 <= 0.0f) {
        }
        if (z13Var != null) {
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
        qhb qhbVar = this.Y;
        if (qhbVar == null) {
            return false;
        }
        RectF rectF = qhbVar.c;
        if (!fk6.e(8200) || !fk6.e(131072)) {
            return false;
        }
        RectF rectF2 = cm.P;
        rectF2.set(f, f2, this.z + f, this.A + f2);
        float f3 = this.A / 2.0f;
        rectF.set(rectF2);
        rectF.inset(-cm.M(4.0f), -cm.M(4.0f));
        qhbVar.g(rectF);
        boolean d = qhbVar.d();
        qhbVar.a(canvas, lq2.f(j(), lq2.o(this.I, v18.d4), lq2.f(0.4f, this.L, lq2.o(this.I, v18.d4))));
        if (this.P) {
            this.c0.rewind();
            this.c0.addRoundRect(rectF2, f3, f3, Path.Direction.CW);
            canvas.save();
            canvas.clipPath(this.c0);
            qhbVar.a(canvas, this.J);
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
            wk9.h(rectF2, this.b0, this.c0);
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

    public xpa l() {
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
            Collections.sort(arrayList, wk9.a0);
            if (this.S == null) {
                ce0 ce0Var = new ce0(this.V, false);
                this.S = ce0Var;
                ce0Var.v = (short) 250;
                i83 i83Var = fe2.V;
                ce0Var.s = cm.M(20.0f);
                this.S.p = cm.M(100.0f);
                ce0 ce0Var2 = this.S;
                ce0Var2.o = this.A;
                ce0Var2.h(cm.M(22.0f));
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
        rm rmVar = this.C;
        if (rmVar == null || (imageReceiver = rmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            bi9 x = imageReceiver.x();
            if (x != null) {
                x.D(true);
                return;
            }
            gn l = imageReceiver.l();
            if (l != null) {
                l.start();
            }
        }
    }

    public final void r() {
        ImageReceiver imageReceiver;
        rm rmVar = this.C;
        if (rmVar == null || (imageReceiver = rmVar.k) == null) {
            imageReceiver = this.B;
        }
        if (imageReceiver != null) {
            bi9 x = imageReceiver.x();
            if (x != null) {
                x.stop();
                return;
            }
            gn l = imageReceiver.l();
            if (l != null) {
                l.stop();
            }
        }
    }

    public void s(float f) {
        this.M = lq2.f(f, this.h, lq2.f(j(), this.J, this.L));
        int f2 = lq2.f(f, this.f, lq2.f(j(), this.I, this.K));
        this.N = f2;
        this.O = lq2.f(f, this.g, cm.B(f2) > 0.8f ? 0 : 1526726655);
    }

    public void o() {
    }
}
