// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public class f98 extends FrameLayout implements ptb {
    public qg7 E;
    public byte F;
    public final RectF G;
    public final stb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final pc0 e;
    public final pt1 f;
    public final ura h;
    public boolean n;
    public final cm r;
    public final cm s;
    public final cm w;
    public final mcb x;
    public final um y;

    public f98(int i, long j, stb stbVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        pc0 pc0Var = new pc0((stb) null);
        this.e = pc0Var;
        this.w = new cm(pl.M(20.0f), 13, this, false);
        this.x = new mcb(this);
        this.y = new um(320L, this, k63.h);
        this.G = new RectF();
        this.b = i;
        this.a = stbVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        pt1 pt1Var = new pt1((byte) 2, context, this);
        this.f = pt1Var;
        this.r = new cm(pl.M(17.0f), pt1Var);
        this.s = new cm(pl.M(24.0f), pt1Var);
        pt1Var.setLeftDrawableOutside(true);
        pt1Var.setRightDrawableOutside(true);
        pt1Var.setTextColor(-1);
        pt1Var.setTextSize(20);
        pt1Var.setTypeface(pl.o());
        pt1Var.setWidthWrapContent(true);
        addView(pt1Var, sye.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        ura uraVar = new ura(context);
        this.h = uraVar;
        uraVar.setTextSize(14);
        uraVar.setTextColor(-2130706433);
        uraVar.setGravity(1);
        addView(uraVar, sye.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(pl.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = ah7.s1(i).M0(Long.valueOf(-j));
            r = M0 == null ? "" : M0.title;
            pc0Var.p(M0);
            imageReceiver.U(M0, pc0Var, null);
            c = vh3.c(M0);
            if (M0 != null) {
                j2 = vh3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = ygc.h(i).f();
            r = mhc.r(f);
            pc0Var.q(f);
            imageReceiver.U(f, pc0Var, null);
            c = vh3.c(f);
            if (f != null) {
                j2 = vh3.f(f.emoji_status);
            }
        }
        try {
            r = tx3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = ah7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = ah7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = oe2.V(M02);
                ura uraVar2 = this.h;
                int i2 = N0.participants_count;
                if (V) {
                    uraVar2.l(qf6.H(',', "Subscribers", i2), false);
                } else {
                    uraVar2.l(qf6.H(',', "Members", i2), false);
                }
            } else if (M02 == null || M02.participants_count <= 0) {
                boolean t0 = oe2.t0(M02);
                boolean V2 = oe2.V(M02);
                ura uraVar3 = this.h;
                if (V2) {
                    uraVar3.l(qf6.M0(t0 ? 2131752280 : 2131752291, null).toLowerCase(), false);
                } else {
                    uraVar3.l(qf6.M0(t0 ? 2131748381 : 2131748384, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = oe2.V(M02);
                ura uraVar4 = this.h;
                int i3 = M02.participants_count;
                if (V3) {
                    uraVar4.l(qf6.H(',', "Subscribers", i3), false);
                } else {
                    uraVar4.l(qf6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(qf6.M0(2131747540, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int v0;
        int v02;
        stb stbVar = this.a;
        if (i >= 14) {
            rg7 rg7Var = ah7.s1(ygc.t0).H3;
            qg7 d = rg7Var != null ? rg7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                v0 = wtb.v0(wtb.p8[pc0.e(f)], stbVar);
                v02 = wtb.v0(wtb.q8[pc0.e(f)], stbVar);
            } else {
                long j = i;
                v0 = wtb.v0(wtb.p8[pc0.d(j)], stbVar);
                v02 = wtb.v0(wtb.q8[pc0.d(j)], stbVar);
            }
        } else {
            long j2 = i;
            v0 = wtb.v0(wtb.p8[pc0.d(j2)], stbVar);
            v02 = wtb.v0(wtb.q8[pc0.d(j2)], stbVar);
        }
        this.e.h(v0, v02);
        invalidate();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.B8));
        hashSet.add(Integer.valueOf(wtb.n6));
        hashSet.add(Integer.valueOf(wtb.qi));
        hashSet.add(Integer.valueOf(wtb.h8));
    }

    public void b(int i, boolean z) {
        rg7 rg7Var = ah7.s1(this.b).I3;
        c(rg7Var == null ? null : rg7Var.d(i), z);
    }

    public final void c(qg7 qg7Var, boolean z) {
        this.E = qg7Var;
        stb stbVar = this.a;
        boolean b = stbVar != null ? stbVar.b() : wtb.I.o();
        pt1 pt1Var = this.f;
        ura uraVar = this.h;
        cm cmVar = this.r;
        cm cmVar2 = this.s;
        cm cmVar3 = this.w;
        if (qg7Var != null) {
            int i = qg7Var.a;
            if (i != 0) {
                cmVar3.k(Integer.valueOf(i));
            } else {
                cmVar3.k(Integer.valueOf(h98.z0(qg7Var.c(b))));
            }
            cmVar2.k(Integer.valueOf(mo2.f(0.25f, qg7Var.m(wtb.I.o()), -1)));
            cmVar.k(Integer.valueOf(mo2.f(0.25f, qg7Var.m(wtb.I.o()), -1)));
            int f = mo2.f(0.5f, qg7Var.m(b), qg7Var.n(b));
            int i2 = wtb.s8;
            if (wtb.c1(wtb.v0(i2, stbVar))) {
                uraVar.setTextColor(wtb.C(b, wtb.v0(i2, stbVar), f, wtb.v0(wtb.h8, stbVar), f));
            } else {
                uraVar.setTextColor(f);
            }
            pt1Var.setTextColor(-1);
        } else {
            int i3 = wtb.s8;
            if (pl.B(wtb.v0(i3, stbVar)) > 0.8f) {
                cmVar3.k(Integer.valueOf(wtb.v0(wtb.n6, stbVar)));
            } else if (pl.B(wtb.v0(i3, stbVar)) < 0.2f) {
                cmVar3.k(Integer.valueOf(wtb.p1(0.5f, wtb.v0(wtb.A8, stbVar))));
            } else {
                cmVar3.k(Integer.valueOf(h98.z0(wtb.v0(i3, stbVar))));
            }
            int i4 = wtb.qi;
            cmVar2.k(Integer.valueOf(wtb.v0(i4, stbVar)));
            cmVar.k(Integer.valueOf(wtb.v0(i4, stbVar)));
            uraVar.setTextColor(wtb.v0(wtb.B8, stbVar));
            pt1Var.setTextColor(wtb.v0(wtb.A8, stbVar));
        }
        this.F = (byte) 0;
        this.x.c(qg7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        cm cmVar = this.w;
        if (j == 0) {
            cmVar.g(null, z2);
        } else {
            cmVar.j(j, z2);
        }
        stb stbVar = this.a;
        boolean b = stbVar != null ? stbVar.b() : wtb.I.o();
        qg7 qg7Var = this.E;
        if (qg7Var != null) {
            int i = qg7Var.a;
            if (i != 0) {
                cmVar.k(Integer.valueOf(i));
            } else {
                cmVar.k(Integer.valueOf(h98.z0(qg7Var.c(b))));
            }
        } else {
            int i2 = wtb.s8;
            if (pl.B(wtb.v0(i2, stbVar)) > 0.8f) {
                cmVar.k(Integer.valueOf(wtb.v0(wtb.n6, stbVar)));
            } else if (pl.B(wtb.v0(i2, stbVar)) < 0.2f) {
                cmVar.k(Integer.valueOf(wtb.p1(0.5f, wtb.w0(null, wtb.A8, false))));
            } else {
                cmVar.k(Integer.valueOf(h98.z0(wtb.w0(null, i2, false))));
            }
        }
        qg7 qg7Var2 = this.E;
        cm cmVar2 = this.s;
        if (qg7Var2 != null) {
            cmVar2.k(Integer.valueOf(mo2.f(0.5f, qg7Var2.e(1, stbVar), this.E.e(this.E.o(b) ? 4 : 2, stbVar))));
        } else {
            cmVar2.k(Integer.valueOf(wtb.v0(wtb.qi, stbVar)));
        }
        this.F = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight() - pl.M(82.0f);
        RectF rectF = this.G;
        rectF.set((getWidth() - pl.M(86.0f)) / 2.0f, getHeight() - pl.M(168.0f), (pl.M(86.0f) + getWidth()) / 2.0f, height);
        pwa.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        int M = pl.M(this.n ? 18.0f : 54.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width = (rectF.width() / 2.0f) + pl.M(4.0f);
        float M2 = pl.M(this.n ? 22.0f : 58.0f);
        canvas.drawRoundRect(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        int j2;
        cm cmVar = this.s;
        cmVar.j(j, z2);
        cmVar.m(z, z2);
        stb stbVar = this.a;
        boolean b = stbVar != null ? stbVar.b() : wtb.I.o();
        qg7 qg7Var = this.E;
        if (qg7Var != null) {
            int h = qg7Var.h(b);
            boolean o = this.E.o(b);
            qg7 qg7Var2 = this.E;
            if (o) {
                j2 = (b ? qg7Var2.h : qg7Var2.g)[4];
            } else {
                j2 = qg7Var2.j(b);
            }
            cmVar.k(Integer.valueOf(mo2.f(0.5f, h, j2)));
        } else {
            cmVar.k(Integer.valueOf(wtb.v0(wtb.qi, stbVar)));
        }
        this.F = (byte) 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w.a();
        this.d.I();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w.b();
        this.d.K();
    }

    public void setForum(boolean z) {
        if (this.n != z) {
            invalidate();
        }
        this.n = z;
    }

    @Override // ptb
    public final void updateColors() {
        cm cmVar;
        cm cmVar2;
        pt1 pt1Var;
        ura uraVar;
        int j;
        cm cmVar3 = this.w;
        if (cmVar3 == null || (cmVar = this.s) == null || (cmVar2 = this.r) == null || (pt1Var = this.f) == null || (uraVar = this.h) == null) {
            return;
        }
        stb stbVar = this.a;
        try {
            boolean b = stbVar != null ? stbVar.b() : wtb.I.o();
            qg7 qg7Var = this.E;
            if (qg7Var != null) {
                int i = qg7Var.a;
                if (i != 0) {
                    cmVar3.k(Integer.valueOf(i));
                } else {
                    cmVar3.k(Integer.valueOf(h98.z0(qg7Var.c(b))));
                }
                cmVar2.k(Integer.valueOf(mo2.f(0.25f, this.E.m(wtb.I.o()), -1)));
                byte b2 = this.F;
                if (b2 == 1) {
                    int e = this.E.e(1, stbVar);
                    boolean o = this.E.o(b);
                    qg7 qg7Var2 = this.E;
                    cmVar.k(Integer.valueOf(mo2.f(0.5f, e, o ? qg7Var2.e(4, stbVar) : qg7Var2.e(2, stbVar))));
                } else {
                    qg7 qg7Var3 = this.E;
                    if (b2 == 2) {
                        int h = qg7Var3.h(b);
                        boolean o2 = this.E.o(b);
                        qg7 qg7Var4 = this.E;
                        if (o2) {
                            j = (b ? qg7Var4.h : qg7Var4.g)[4];
                        } else {
                            j = qg7Var4.j(b);
                        }
                        cmVar.k(Integer.valueOf(mo2.f(0.5f, h, j)));
                    } else {
                        cmVar.k(Integer.valueOf(mo2.f(0.25f, qg7Var3.m(wtb.I.o()), -1)));
                    }
                }
                int f = mo2.f(0.5f, this.E.m(b), this.E.n(b));
                int i2 = wtb.s8;
                if (wtb.c1(wtb.v0(i2, stbVar))) {
                    uraVar.setTextColor(wtb.C(b, wtb.v0(i2, stbVar), f, wtb.v0(wtb.h8, stbVar), f));
                } else {
                    uraVar.setTextColor(f);
                }
                pt1Var.setTextColor(-1);
            } else {
                int i3 = wtb.s8;
                if (pl.B(wtb.v0(i3, stbVar)) > 0.8f) {
                    cmVar3.k(Integer.valueOf(wtb.v0(wtb.n6, stbVar)));
                } else if (pl.B(wtb.v0(i3, stbVar)) < 0.2f) {
                    cmVar3.k(Integer.valueOf(wtb.p1(0.5f, wtb.v0(wtb.A8, stbVar))));
                } else {
                    cmVar3.k(Integer.valueOf(h98.z0(wtb.v0(i3, stbVar))));
                }
                int i4 = wtb.qi;
                cmVar.k(Integer.valueOf(wtb.v0(i4, stbVar)));
                cmVar2.k(Integer.valueOf(wtb.v0(i4, stbVar)));
                uraVar.setTextColor(wtb.v0(wtb.B8, stbVar));
                pt1Var.setTextColor(wtb.v0(wtb.A8, stbVar));
            }
            invalidate();
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }
}
