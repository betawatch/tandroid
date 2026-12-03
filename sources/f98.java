// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes2.dex */
public class f98 extends FrameLayout implements ptb {
    public pg7 E;
    public byte F;
    public final RectF G;
    public final stb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final oc0 e;
    public final ot1 f;
    public final ura h;
    public boolean n;
    public final bm r;
    public final bm s;
    public final bm w;
    public final lcb x;
    public final tm y;

    public f98(int i, long j, stb stbVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        oc0 oc0Var = new oc0((stb) null);
        this.e = oc0Var;
        this.w = new bm(ol.M(20.0f), 13, this, false);
        this.x = new lcb(this);
        this.y = new tm(320L, this, j63.h);
        this.G = new RectF();
        this.b = i;
        this.a = stbVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        ot1 ot1Var = new ot1((byte) 2, context, this);
        this.f = ot1Var;
        this.r = new bm(ol.M(17.0f), ot1Var);
        this.s = new bm(ol.M(24.0f), ot1Var);
        ot1Var.setLeftDrawableOutside(true);
        ot1Var.setRightDrawableOutside(true);
        ot1Var.setTextColor(-1);
        ot1Var.setTextSize(20);
        ot1Var.setTypeface(ol.o());
        ot1Var.setWidthWrapContent(true);
        addView(ot1Var, tye.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        ura uraVar = new ura(context);
        this.h = uraVar;
        uraVar.setTextSize(14);
        uraVar.setTextColor(-2130706433);
        uraVar.setGravity(1);
        addView(uraVar, tye.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(ol.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = zg7.s1(i).M0(Long.valueOf(-j));
            r = M0 == null ? "" : M0.title;
            oc0Var.p(M0);
            imageReceiver.U(M0, oc0Var, null);
            c = uh3.c(M0);
            if (M0 != null) {
                j2 = uh3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = ygc.h(i).f();
            r = mhc.r(f);
            oc0Var.q(f);
            imageReceiver.U(f, oc0Var, null);
            c = uh3.c(f);
            if (f != null) {
                j2 = uh3.f(f.emoji_status);
            }
        }
        try {
            r = sx3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = zg7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = zg7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = ne2.V(M02);
                ura uraVar2 = this.h;
                int i2 = N0.participants_count;
                if (V) {
                    uraVar2.l(pf6.H(',', "Subscribers", i2), false);
                } else {
                    uraVar2.l(pf6.H(',', "Members", i2), false);
                }
            } else if (M02 == null || M02.participants_count <= 0) {
                boolean t0 = ne2.t0(M02);
                boolean V2 = ne2.V(M02);
                ura uraVar3 = this.h;
                if (V2) {
                    uraVar3.l(pf6.M0(t0 ? 2131752280 : 2131752291, null).toLowerCase(), false);
                } else {
                    uraVar3.l(pf6.M0(t0 ? 2131748381 : 2131748384, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = ne2.V(M02);
                ura uraVar4 = this.h;
                int i3 = M02.participants_count;
                if (V3) {
                    uraVar4.l(pf6.H(',', "Subscribers", i3), false);
                } else {
                    uraVar4.l(pf6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(pf6.M0(2131747540, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int v0;
        int v02;
        stb stbVar = this.a;
        if (i >= 14) {
            qg7 qg7Var = zg7.s1(ygc.t0).F3;
            pg7 d = qg7Var != null ? qg7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                v0 = xtb.v0(xtb.p8[oc0.e(f)], stbVar);
                v02 = xtb.v0(xtb.q8[oc0.e(f)], stbVar);
            } else {
                long j = i;
                v0 = xtb.v0(xtb.p8[oc0.d(j)], stbVar);
                v02 = xtb.v0(xtb.q8[oc0.d(j)], stbVar);
            }
        } else {
            long j2 = i;
            v0 = xtb.v0(xtb.p8[oc0.d(j2)], stbVar);
            v02 = xtb.v0(xtb.q8[oc0.d(j2)], stbVar);
        }
        this.e.h(v0, v02);
        invalidate();
    }

    @Override // ptb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(xtb.s8));
        hashSet.add(Integer.valueOf(xtb.A8));
        hashSet.add(Integer.valueOf(xtb.B8));
        hashSet.add(Integer.valueOf(xtb.n6));
        hashSet.add(Integer.valueOf(xtb.qi));
        hashSet.add(Integer.valueOf(xtb.h8));
    }

    public void b(int i, boolean z) {
        qg7 qg7Var = zg7.s1(this.b).G3;
        c(qg7Var == null ? null : qg7Var.d(i), z);
    }

    public final void c(pg7 pg7Var, boolean z) {
        this.E = pg7Var;
        stb stbVar = this.a;
        boolean b = stbVar != null ? stbVar.b() : xtb.I.o();
        ot1 ot1Var = this.f;
        ura uraVar = this.h;
        bm bmVar = this.r;
        bm bmVar2 = this.s;
        bm bmVar3 = this.w;
        if (pg7Var != null) {
            int i = pg7Var.a;
            if (i != 0) {
                bmVar3.k(Integer.valueOf(i));
            } else {
                bmVar3.k(Integer.valueOf(h98.z0(pg7Var.c(b))));
            }
            bmVar2.k(Integer.valueOf(lo2.f(0.25f, pg7Var.m(xtb.I.o()), -1)));
            bmVar.k(Integer.valueOf(lo2.f(0.25f, pg7Var.m(xtb.I.o()), -1)));
            int f = lo2.f(0.5f, pg7Var.m(b), pg7Var.n(b));
            int i2 = xtb.s8;
            if (xtb.c1(xtb.v0(i2, stbVar))) {
                uraVar.setTextColor(xtb.C(b, xtb.v0(i2, stbVar), f, xtb.v0(xtb.h8, stbVar), f));
            } else {
                uraVar.setTextColor(f);
            }
            ot1Var.setTextColor(-1);
        } else {
            int i3 = xtb.s8;
            if (ol.B(xtb.v0(i3, stbVar)) > 0.8f) {
                bmVar3.k(Integer.valueOf(xtb.v0(xtb.n6, stbVar)));
            } else if (ol.B(xtb.v0(i3, stbVar)) < 0.2f) {
                bmVar3.k(Integer.valueOf(xtb.p1(0.5f, xtb.v0(xtb.A8, stbVar))));
            } else {
                bmVar3.k(Integer.valueOf(h98.z0(xtb.v0(i3, stbVar))));
            }
            int i4 = xtb.qi;
            bmVar2.k(Integer.valueOf(xtb.v0(i4, stbVar)));
            bmVar.k(Integer.valueOf(xtb.v0(i4, stbVar)));
            uraVar.setTextColor(xtb.v0(xtb.B8, stbVar));
            ot1Var.setTextColor(xtb.v0(xtb.A8, stbVar));
        }
        this.F = (byte) 0;
        this.x.c(pg7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        bm bmVar = this.w;
        if (j == 0) {
            bmVar.g(null, z2);
        } else {
            bmVar.j(j, z2);
        }
        stb stbVar = this.a;
        boolean b = stbVar != null ? stbVar.b() : xtb.I.o();
        pg7 pg7Var = this.E;
        if (pg7Var != null) {
            int i = pg7Var.a;
            if (i != 0) {
                bmVar.k(Integer.valueOf(i));
            } else {
                bmVar.k(Integer.valueOf(h98.z0(pg7Var.c(b))));
            }
        } else {
            int i2 = xtb.s8;
            if (ol.B(xtb.v0(i2, stbVar)) > 0.8f) {
                bmVar.k(Integer.valueOf(xtb.v0(xtb.n6, stbVar)));
            } else if (ol.B(xtb.v0(i2, stbVar)) < 0.2f) {
                bmVar.k(Integer.valueOf(xtb.p1(0.5f, xtb.w0(null, xtb.A8, false))));
            } else {
                bmVar.k(Integer.valueOf(h98.z0(xtb.w0(null, i2, false))));
            }
        }
        pg7 pg7Var2 = this.E;
        bm bmVar2 = this.s;
        if (pg7Var2 != null) {
            bmVar2.k(Integer.valueOf(lo2.f(0.5f, pg7Var2.e(1, stbVar), this.E.e(this.E.o(b) ? 4 : 2, stbVar))));
        } else {
            bmVar2.k(Integer.valueOf(xtb.v0(xtb.qi, stbVar)));
        }
        this.F = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight() - ol.M(82.0f);
        RectF rectF = this.G;
        rectF.set((getWidth() - ol.M(86.0f)) / 2.0f, getHeight() - ol.M(168.0f), (ol.M(86.0f) + getWidth()) / 2.0f, height);
        pwa.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        int M = ol.M(this.n ? 18.0f : 54.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width = (rectF.width() / 2.0f) + ol.M(4.0f);
        float M2 = ol.M(this.n ? 22.0f : 58.0f);
        canvas.drawRoundRect(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        int j2;
        bm bmVar = this.s;
        bmVar.j(j, z2);
        bmVar.m(z, z2);
        stb stbVar = this.a;
        boolean b = stbVar != null ? stbVar.b() : xtb.I.o();
        pg7 pg7Var = this.E;
        if (pg7Var != null) {
            int h = pg7Var.h(b);
            boolean o = this.E.o(b);
            pg7 pg7Var2 = this.E;
            if (o) {
                j2 = (b ? pg7Var2.h : pg7Var2.g)[4];
            } else {
                j2 = pg7Var2.j(b);
            }
            bmVar.k(Integer.valueOf(lo2.f(0.5f, h, j2)));
        } else {
            bmVar.k(Integer.valueOf(xtb.v0(xtb.qi, stbVar)));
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
        bm bmVar;
        bm bmVar2;
        ot1 ot1Var;
        ura uraVar;
        int j;
        bm bmVar3 = this.w;
        if (bmVar3 == null || (bmVar = this.s) == null || (bmVar2 = this.r) == null || (ot1Var = this.f) == null || (uraVar = this.h) == null) {
            return;
        }
        stb stbVar = this.a;
        try {
            boolean b = stbVar != null ? stbVar.b() : xtb.I.o();
            pg7 pg7Var = this.E;
            if (pg7Var != null) {
                int i = pg7Var.a;
                if (i != 0) {
                    bmVar3.k(Integer.valueOf(i));
                } else {
                    bmVar3.k(Integer.valueOf(h98.z0(pg7Var.c(b))));
                }
                bmVar2.k(Integer.valueOf(lo2.f(0.25f, this.E.m(xtb.I.o()), -1)));
                byte b2 = this.F;
                if (b2 == 1) {
                    int e = this.E.e(1, stbVar);
                    boolean o = this.E.o(b);
                    pg7 pg7Var2 = this.E;
                    bmVar.k(Integer.valueOf(lo2.f(0.5f, e, o ? pg7Var2.e(4, stbVar) : pg7Var2.e(2, stbVar))));
                } else {
                    pg7 pg7Var3 = this.E;
                    if (b2 == 2) {
                        int h = pg7Var3.h(b);
                        boolean o2 = this.E.o(b);
                        pg7 pg7Var4 = this.E;
                        if (o2) {
                            j = (b ? pg7Var4.h : pg7Var4.g)[4];
                        } else {
                            j = pg7Var4.j(b);
                        }
                        bmVar.k(Integer.valueOf(lo2.f(0.5f, h, j)));
                    } else {
                        bmVar.k(Integer.valueOf(lo2.f(0.25f, pg7Var3.m(xtb.I.o()), -1)));
                    }
                }
                int f = lo2.f(0.5f, this.E.m(b), this.E.n(b));
                int i2 = xtb.s8;
                if (xtb.c1(xtb.v0(i2, stbVar))) {
                    uraVar.setTextColor(xtb.C(b, xtb.v0(i2, stbVar), f, xtb.v0(xtb.h8, stbVar), f));
                } else {
                    uraVar.setTextColor(f);
                }
                ot1Var.setTextColor(-1);
            } else {
                int i3 = xtb.s8;
                if (ol.B(xtb.v0(i3, stbVar)) > 0.8f) {
                    bmVar3.k(Integer.valueOf(xtb.v0(xtb.n6, stbVar)));
                } else if (ol.B(xtb.v0(i3, stbVar)) < 0.2f) {
                    bmVar3.k(Integer.valueOf(xtb.p1(0.5f, xtb.v0(xtb.A8, stbVar))));
                } else {
                    bmVar3.k(Integer.valueOf(h98.z0(xtb.v0(i3, stbVar))));
                }
                int i4 = xtb.qi;
                bmVar.k(Integer.valueOf(xtb.v0(i4, stbVar)));
                bmVar2.k(Integer.valueOf(xtb.v0(i4, stbVar)));
                uraVar.setTextColor(xtb.v0(xtb.B8, stbVar));
                ot1Var.setTextColor(xtb.v0(xtb.A8, stbVar));
            }
            invalidate();
        } catch (Exception e2) {
            ve4.g(e2, true);
        }
    }
}
