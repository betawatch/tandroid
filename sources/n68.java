// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public class n68 extends FrameLayout implements tqb {
    public oe7 E;
    public byte F;
    public final RectF G;
    public final wqb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final rc0 e;
    public final nt1 f;
    public final yoa h;
    public boolean n;
    public final um r;
    public final um s;
    public final um w;
    public final o9b x;
    public final mn y;

    public n68(int i, long j, wqb wqbVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        rc0 rc0Var = new rc0((wqb) null);
        this.e = rc0Var;
        this.w = new um(hm.L(20.0f), 13, this, false);
        this.x = new o9b(this);
        this.y = new mn(320L, this, r53.h);
        this.G = new RectF();
        this.b = i;
        this.a = wqbVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        nt1 nt1Var = new nt1((byte) 2, context, this);
        this.f = nt1Var;
        this.r = new um(hm.L(17.0f), nt1Var);
        this.s = new um(hm.L(24.0f), nt1Var);
        nt1Var.setLeftDrawableOutside(true);
        nt1Var.setRightDrawableOutside(true);
        nt1Var.setTextColor(-1);
        nt1Var.setTextSize(20);
        nt1Var.setTypeface(hm.o());
        nt1Var.setWidthWrapContent(true);
        addView(nt1Var, dve.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        yoa yoaVar = new yoa(context);
        this.h = yoaVar;
        yoaVar.setTextSize(14);
        yoaVar.setTextColor(-2130706433);
        yoaVar.setGravity(1);
        addView(yoaVar, dve.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(hm.L(96.0f));
        if (z) {
            TLRPC.Chat N0 = ye7.t1(i).N0(Long.valueOf(-j));
            r = N0 == null ? "" : N0.title;
            rc0Var.p(N0);
            imageReceiver.U(N0, rc0Var, null);
            c = fh3.c(N0);
            if (N0 != null) {
                j2 = fh3.f(N0.emoji_status);
            }
        } else {
            TLRPC.User f = aec.h(i).f();
            r = nec.r(f);
            rc0Var.q(f);
            imageReceiver.U(f, rc0Var, null);
            c = fh3.c(f);
            if (f != null) {
                j2 = fh3.f(f.emoji_status);
            }
        }
        try {
            r = uw3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat N02 = ye7.t1(i).N0(Long.valueOf(j3));
            TLRPC.ChatFull O0 = ye7.t1(i).O0(j3);
            if (O0 != null && O0.participants_count > 0) {
                boolean V = de2.V(N02);
                yoa yoaVar2 = this.h;
                int i2 = O0.participants_count;
                if (V) {
                    yoaVar2.l(nd6.H(',', "Subscribers", i2), false);
                } else {
                    yoaVar2.l(nd6.H(',', "Members", i2), false);
                }
            } else if (N02 == null || N02.participants_count <= 0) {
                boolean t0 = de2.t0(N02);
                boolean V2 = de2.V(N02);
                yoa yoaVar3 = this.h;
                if (V2) {
                    yoaVar3.l(nd6.M0(t0 ? 2131752256 : 2131752267, null).toLowerCase(), false);
                } else {
                    yoaVar3.l(nd6.M0(t0 ? 2131748360 : 2131748363, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = de2.V(N02);
                yoa yoaVar4 = this.h;
                int i3 = N02.participants_count;
                if (V3) {
                    yoaVar4.l(nd6.H(',', "Subscribers", i3), false);
                } else {
                    yoaVar4.l(nd6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(nd6.M0(2131747521, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int v0;
        int v02;
        wqb wqbVar = this.a;
        if (i >= 14) {
            pe7 pe7Var = ye7.t1(aec.t0).F3;
            oe7 d = pe7Var != null ? pe7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                v0 = brb.v0(brb.p8[rc0.e(f)], wqbVar);
                v02 = brb.v0(brb.q8[rc0.e(f)], wqbVar);
            } else {
                long j = i;
                v0 = brb.v0(brb.p8[rc0.d(j)], wqbVar);
                v02 = brb.v0(brb.q8[rc0.d(j)], wqbVar);
            }
        } else {
            long j2 = i;
            v0 = brb.v0(brb.p8[rc0.d(j2)], wqbVar);
            v02 = brb.v0(brb.q8[rc0.d(j2)], wqbVar);
        }
        this.e.h(v0, v02);
        invalidate();
    }

    @Override // tqb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(brb.s8));
        hashSet.add(Integer.valueOf(brb.A8));
        hashSet.add(Integer.valueOf(brb.B8));
        hashSet.add(Integer.valueOf(brb.n6));
        hashSet.add(Integer.valueOf(brb.qi));
        hashSet.add(Integer.valueOf(brb.h8));
    }

    public void b(int i, boolean z) {
        pe7 pe7Var = ye7.t1(this.b).G3;
        c(pe7Var == null ? null : pe7Var.d(i), z);
    }

    public final void c(oe7 oe7Var, boolean z) {
        this.E = oe7Var;
        wqb wqbVar = this.a;
        boolean a = wqbVar != null ? wqbVar.a() : brb.I.o();
        nt1 nt1Var = this.f;
        yoa yoaVar = this.h;
        um umVar = this.r;
        um umVar2 = this.s;
        um umVar3 = this.w;
        if (oe7Var != null) {
            int i = oe7Var.a;
            if (i != 0) {
                umVar3.k(Integer.valueOf(i));
            } else {
                umVar3.k(Integer.valueOf(p68.z0(oe7Var.c(a))));
            }
            umVar2.k(Integer.valueOf(co2.f(0.25f, oe7Var.m(brb.I.o()), -1)));
            umVar.k(Integer.valueOf(co2.f(0.25f, oe7Var.m(brb.I.o()), -1)));
            int f = co2.f(0.5f, oe7Var.m(a), oe7Var.n(a));
            int i2 = brb.s8;
            if (brb.c1(brb.v0(i2, wqbVar))) {
                yoaVar.setTextColor(brb.C(a, brb.v0(i2, wqbVar), f, brb.v0(brb.h8, wqbVar), f));
            } else {
                yoaVar.setTextColor(f);
            }
            nt1Var.setTextColor(-1);
        } else {
            int i3 = brb.s8;
            if (hm.B(brb.v0(i3, wqbVar)) > 0.8f) {
                umVar3.k(Integer.valueOf(brb.v0(brb.n6, wqbVar)));
            } else if (hm.B(brb.v0(i3, wqbVar)) < 0.2f) {
                umVar3.k(Integer.valueOf(brb.p1(0.5f, brb.v0(brb.A8, wqbVar))));
            } else {
                umVar3.k(Integer.valueOf(p68.z0(brb.v0(i3, wqbVar))));
            }
            int i4 = brb.qi;
            umVar2.k(Integer.valueOf(brb.v0(i4, wqbVar)));
            umVar.k(Integer.valueOf(brb.v0(i4, wqbVar)));
            yoaVar.setTextColor(brb.v0(brb.B8, wqbVar));
            nt1Var.setTextColor(brb.v0(brb.A8, wqbVar));
        }
        this.F = (byte) 0;
        this.x.c(oe7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        um umVar = this.w;
        if (j == 0) {
            umVar.g(null, z2);
        } else {
            umVar.j(j, z2);
        }
        wqb wqbVar = this.a;
        boolean a = wqbVar != null ? wqbVar.a() : brb.I.o();
        oe7 oe7Var = this.E;
        if (oe7Var != null) {
            int i = oe7Var.a;
            if (i != 0) {
                umVar.k(Integer.valueOf(i));
            } else {
                umVar.k(Integer.valueOf(p68.z0(oe7Var.c(a))));
            }
        } else {
            int i2 = brb.s8;
            if (hm.B(brb.v0(i2, wqbVar)) > 0.8f) {
                umVar.k(Integer.valueOf(brb.v0(brb.n6, wqbVar)));
            } else if (hm.B(brb.v0(i2, wqbVar)) < 0.2f) {
                umVar.k(Integer.valueOf(brb.p1(0.5f, brb.w0(null, brb.A8, false))));
            } else {
                umVar.k(Integer.valueOf(p68.z0(brb.w0(null, i2, false))));
            }
        }
        oe7 oe7Var2 = this.E;
        um umVar2 = this.s;
        if (oe7Var2 != null) {
            umVar2.k(Integer.valueOf(co2.f(0.5f, oe7Var2.e(1, wqbVar), this.E.e(this.E.o(a) ? 4 : 2, wqbVar))));
        } else {
            umVar2.k(Integer.valueOf(brb.v0(brb.qi, wqbVar)));
        }
        this.F = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight() - hm.L(82.0f);
        RectF rectF = this.G;
        rectF.set((getWidth() - hm.L(86.0f)) / 2.0f, getHeight() - hm.L(168.0f), (hm.L(86.0f) + getWidth()) / 2.0f, height);
        sta.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        int L = hm.L(this.n ? 18.0f : 54.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(L);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width = (rectF.width() / 2.0f) + hm.L(4.0f);
        float L2 = hm.L(this.n ? 22.0f : 58.0f);
        canvas.drawRoundRect(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width, L2, L2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        int j2;
        um umVar = this.s;
        umVar.j(j, z2);
        umVar.m(z, z2);
        wqb wqbVar = this.a;
        boolean a = wqbVar != null ? wqbVar.a() : brb.I.o();
        oe7 oe7Var = this.E;
        if (oe7Var != null) {
            int h = oe7Var.h(a);
            boolean o = this.E.o(a);
            oe7 oe7Var2 = this.E;
            if (o) {
                j2 = (a ? oe7Var2.h : oe7Var2.g)[4];
            } else {
                j2 = oe7Var2.j(a);
            }
            umVar.k(Integer.valueOf(co2.f(0.5f, h, j2)));
        } else {
            umVar.k(Integer.valueOf(brb.v0(brb.qi, wqbVar)));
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

    @Override // tqb
    public final void updateColors() {
        um umVar;
        um umVar2;
        nt1 nt1Var;
        yoa yoaVar;
        int j;
        um umVar3 = this.w;
        if (umVar3 == null || (umVar = this.s) == null || (umVar2 = this.r) == null || (nt1Var = this.f) == null || (yoaVar = this.h) == null) {
            return;
        }
        wqb wqbVar = this.a;
        try {
            boolean a = wqbVar != null ? wqbVar.a() : brb.I.o();
            oe7 oe7Var = this.E;
            if (oe7Var != null) {
                int i = oe7Var.a;
                if (i != 0) {
                    umVar3.k(Integer.valueOf(i));
                } else {
                    umVar3.k(Integer.valueOf(p68.z0(oe7Var.c(a))));
                }
                umVar2.k(Integer.valueOf(co2.f(0.25f, this.E.m(brb.I.o()), -1)));
                byte b = this.F;
                if (b == 1) {
                    int e = this.E.e(1, wqbVar);
                    boolean o = this.E.o(a);
                    oe7 oe7Var2 = this.E;
                    umVar.k(Integer.valueOf(co2.f(0.5f, e, o ? oe7Var2.e(4, wqbVar) : oe7Var2.e(2, wqbVar))));
                } else {
                    oe7 oe7Var3 = this.E;
                    if (b == 2) {
                        int h = oe7Var3.h(a);
                        boolean o2 = this.E.o(a);
                        oe7 oe7Var4 = this.E;
                        if (o2) {
                            j = (a ? oe7Var4.h : oe7Var4.g)[4];
                        } else {
                            j = oe7Var4.j(a);
                        }
                        umVar.k(Integer.valueOf(co2.f(0.5f, h, j)));
                    } else {
                        umVar.k(Integer.valueOf(co2.f(0.25f, oe7Var3.m(brb.I.o()), -1)));
                    }
                }
                int f = co2.f(0.5f, this.E.m(a), this.E.n(a));
                int i2 = brb.s8;
                if (brb.c1(brb.v0(i2, wqbVar))) {
                    yoaVar.setTextColor(brb.C(a, brb.v0(i2, wqbVar), f, brb.v0(brb.h8, wqbVar), f));
                } else {
                    yoaVar.setTextColor(f);
                }
                nt1Var.setTextColor(-1);
            } else {
                int i3 = brb.s8;
                if (hm.B(brb.v0(i3, wqbVar)) > 0.8f) {
                    umVar3.k(Integer.valueOf(brb.v0(brb.n6, wqbVar)));
                } else if (hm.B(brb.v0(i3, wqbVar)) < 0.2f) {
                    umVar3.k(Integer.valueOf(brb.p1(0.5f, brb.v0(brb.A8, wqbVar))));
                } else {
                    umVar3.k(Integer.valueOf(p68.z0(brb.v0(i3, wqbVar))));
                }
                int i4 = brb.qi;
                umVar.k(Integer.valueOf(brb.v0(i4, wqbVar)));
                umVar2.k(Integer.valueOf(brb.v0(i4, wqbVar)));
                yoaVar.setTextColor(brb.v0(brb.B8, wqbVar));
                nt1Var.setTextColor(brb.v0(brb.A8, wqbVar));
            }
            invalidate();
        } catch (Exception e2) {
            fd4.g(e2, true);
        }
    }
}
