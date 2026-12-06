// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes2.dex */
public class ua8 extends FrameLayout implements kvb {
    public gh7 E;
    public byte F;
    public final RectF G;
    public final nvb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final uc0 e;
    public final tt1 f;
    public final tta h;
    public boolean n;
    public final hm r;
    public final hm s;
    public final hm w;
    public final keb x;
    public final zm y;

    public ua8(int i, long j, nvb nvbVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        uc0 uc0Var = new uc0((nvb) null);
        this.e = uc0Var;
        this.w = new hm(ul.M(20.0f), 13, this, false);
        this.x = new keb(this);
        this.y = new zm(320L, this, n63.h);
        this.G = new RectF();
        this.b = i;
        this.a = nvbVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        tt1 tt1Var = new tt1((byte) 2, context, this);
        this.f = tt1Var;
        this.r = new hm(ul.M(17.0f), tt1Var);
        this.s = new hm(ul.M(24.0f), tt1Var);
        tt1Var.setLeftDrawableOutside(true);
        tt1Var.setRightDrawableOutside(true);
        tt1Var.setTextColor(-1);
        tt1Var.setTextSize(20);
        tt1Var.setTypeface(ul.o());
        tt1Var.setWidthWrapContent(true);
        addView(tt1Var, n0f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        tta ttaVar = new tta(context);
        this.h = ttaVar;
        ttaVar.setTextSize(14);
        ttaVar.setTextColor(-2130706433);
        ttaVar.setGravity(1);
        addView(ttaVar, n0f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(ul.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = qh7.s1(i).M0(Long.valueOf(-j));
            r = M0 == null ? "" : M0.title;
            uc0Var.p(M0);
            imageReceiver.U(M0, uc0Var, null);
            c = ai3.c(M0);
            if (M0 != null) {
                j2 = ai3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = uic.h(i).f();
            r = ijc.r(f);
            uc0Var.q(f);
            imageReceiver.U(f, uc0Var, null);
            c = ai3.c(f);
            if (f != null) {
                j2 = ai3.f(f.emoji_status);
            }
        }
        try {
            r = yx3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = qh7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = qh7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = se2.V(M02);
                tta ttaVar2 = this.h;
                int i2 = N0.participants_count;
                if (V) {
                    ttaVar2.l(fg6.H(',', "Subscribers", i2), false);
                } else {
                    ttaVar2.l(fg6.H(',', "Members", i2), false);
                }
            } else if (M02 == null || M02.participants_count <= 0) {
                boolean t0 = se2.t0(M02);
                boolean V2 = se2.V(M02);
                tta ttaVar3 = this.h;
                if (V2) {
                    ttaVar3.l(fg6.M0(t0 ? 2131752281 : 2131752292, null).toLowerCase(), false);
                } else {
                    ttaVar3.l(fg6.M0(t0 ? 2131748382 : 2131748385, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = se2.V(M02);
                tta ttaVar4 = this.h;
                int i3 = M02.participants_count;
                if (V3) {
                    ttaVar4.l(fg6.H(',', "Subscribers", i3), false);
                } else {
                    ttaVar4.l(fg6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(fg6.M0(2131747501, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int w0;
        int w02;
        nvb nvbVar = this.a;
        if (i >= 14) {
            hh7 hh7Var = qh7.s1(uic.t0).H3;
            gh7 d = hh7Var != null ? hh7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                w0 = svb.w0(svb.p8[uc0.e(f)], nvbVar);
                w02 = svb.w0(svb.q8[uc0.e(f)], nvbVar);
            } else {
                long j = i;
                w0 = svb.w0(svb.p8[uc0.d(j)], nvbVar);
                w02 = svb.w0(svb.q8[uc0.d(j)], nvbVar);
            }
        } else {
            long j2 = i;
            w0 = svb.w0(svb.p8[uc0.d(j2)], nvbVar);
            w02 = svb.w0(svb.q8[uc0.d(j2)], nvbVar);
        }
        this.e.h(w0, w02);
        invalidate();
    }

    @Override // kvb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(svb.s8));
        hashSet.add(Integer.valueOf(svb.A8));
        hashSet.add(Integer.valueOf(svb.B8));
        hashSet.add(Integer.valueOf(svb.n6));
        hashSet.add(Integer.valueOf(svb.oi));
        hashSet.add(Integer.valueOf(svb.h8));
    }

    public void b(int i, boolean z) {
        hh7 hh7Var = qh7.s1(this.b).I3;
        c(hh7Var == null ? null : hh7Var.d(i), z);
    }

    public final void c(gh7 gh7Var, boolean z) {
        this.E = gh7Var;
        nvb nvbVar = this.a;
        boolean b = nvbVar != null ? nvbVar.b() : svb.I.o();
        tt1 tt1Var = this.f;
        tta ttaVar = this.h;
        hm hmVar = this.r;
        hm hmVar2 = this.s;
        hm hmVar3 = this.w;
        if (gh7Var != null) {
            int i = gh7Var.a;
            if (i != 0) {
                hmVar3.k(Integer.valueOf(i));
            } else {
                hmVar3.k(Integer.valueOf(wa8.z0(gh7Var.c(b))));
            }
            hmVar2.k(Integer.valueOf(qo2.f(0.25f, gh7Var.m(svb.I.o()), -1)));
            hmVar.k(Integer.valueOf(qo2.f(0.25f, gh7Var.m(svb.I.o()), -1)));
            int f = qo2.f(0.5f, gh7Var.m(b), gh7Var.n(b));
            int i2 = svb.s8;
            if (svb.e1(svb.w0(i2, nvbVar))) {
                ttaVar.setTextColor(svb.C(b, svb.w0(i2, nvbVar), f, svb.w0(svb.h8, nvbVar), f));
            } else {
                ttaVar.setTextColor(f);
            }
            tt1Var.setTextColor(-1);
        } else {
            int i3 = svb.s8;
            if (ul.B(svb.w0(i3, nvbVar)) > 0.8f) {
                hmVar3.k(Integer.valueOf(svb.w0(svb.n6, nvbVar)));
            } else if (ul.B(svb.w0(i3, nvbVar)) < 0.2f) {
                hmVar3.k(Integer.valueOf(svb.r1(0.5f, svb.w0(svb.A8, nvbVar))));
            } else {
                hmVar3.k(Integer.valueOf(wa8.z0(svb.w0(i3, nvbVar))));
            }
            int i4 = svb.oi;
            hmVar2.k(Integer.valueOf(svb.w0(i4, nvbVar)));
            hmVar.k(Integer.valueOf(svb.w0(i4, nvbVar)));
            ttaVar.setTextColor(svb.w0(svb.B8, nvbVar));
            tt1Var.setTextColor(svb.w0(svb.A8, nvbVar));
        }
        this.F = (byte) 0;
        this.x.c(gh7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        hm hmVar = this.w;
        if (j == 0) {
            hmVar.g(null, z2);
        } else {
            hmVar.j(j, z2);
        }
        nvb nvbVar = this.a;
        boolean b = nvbVar != null ? nvbVar.b() : svb.I.o();
        gh7 gh7Var = this.E;
        if (gh7Var != null) {
            int i = gh7Var.a;
            if (i != 0) {
                hmVar.k(Integer.valueOf(i));
            } else {
                hmVar.k(Integer.valueOf(wa8.z0(gh7Var.c(b))));
            }
        } else {
            int i2 = svb.s8;
            if (ul.B(svb.w0(i2, nvbVar)) > 0.8f) {
                hmVar.k(Integer.valueOf(svb.w0(svb.n6, nvbVar)));
            } else if (ul.B(svb.w0(i2, nvbVar)) < 0.2f) {
                hmVar.k(Integer.valueOf(svb.r1(0.5f, svb.x0(null, svb.A8, false))));
            } else {
                hmVar.k(Integer.valueOf(wa8.z0(svb.x0(null, i2, false))));
            }
        }
        gh7 gh7Var2 = this.E;
        hm hmVar2 = this.s;
        if (gh7Var2 != null) {
            hmVar2.k(Integer.valueOf(qo2.f(0.5f, gh7Var2.e(1, nvbVar), this.E.e(this.E.o(b) ? 4 : 2, nvbVar))));
        } else {
            hmVar2.k(Integer.valueOf(svb.w0(svb.oi, nvbVar)));
        }
        this.F = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight() - ul.M(82.0f);
        RectF rectF = this.G;
        rectF.set((getWidth() - ul.M(86.0f)) / 2.0f, getHeight() - ul.M(168.0f), (ul.M(86.0f) + getWidth()) / 2.0f, height);
        lya.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        int M = ul.M(this.n ? 18.0f : 54.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width = (rectF.width() / 2.0f) + ul.M(4.0f);
        float M2 = ul.M(this.n ? 22.0f : 58.0f);
        canvas.drawRoundRect(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        int j2;
        hm hmVar = this.s;
        hmVar.j(j, z2);
        hmVar.m(z, z2);
        nvb nvbVar = this.a;
        boolean b = nvbVar != null ? nvbVar.b() : svb.I.o();
        gh7 gh7Var = this.E;
        if (gh7Var != null) {
            int h = gh7Var.h(b);
            boolean o = this.E.o(b);
            gh7 gh7Var2 = this.E;
            if (o) {
                j2 = (b ? gh7Var2.h : gh7Var2.g)[4];
            } else {
                j2 = gh7Var2.j(b);
            }
            hmVar.k(Integer.valueOf(qo2.f(0.5f, h, j2)));
        } else {
            hmVar.k(Integer.valueOf(svb.w0(svb.oi, nvbVar)));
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

    @Override // kvb
    public final void updateColors() {
        hm hmVar;
        hm hmVar2;
        tt1 tt1Var;
        tta ttaVar;
        int j;
        hm hmVar3 = this.w;
        if (hmVar3 == null || (hmVar = this.s) == null || (hmVar2 = this.r) == null || (tt1Var = this.f) == null || (ttaVar = this.h) == null) {
            return;
        }
        nvb nvbVar = this.a;
        try {
            boolean b = nvbVar != null ? nvbVar.b() : svb.I.o();
            gh7 gh7Var = this.E;
            if (gh7Var != null) {
                int i = gh7Var.a;
                if (i != 0) {
                    hmVar3.k(Integer.valueOf(i));
                } else {
                    hmVar3.k(Integer.valueOf(wa8.z0(gh7Var.c(b))));
                }
                hmVar2.k(Integer.valueOf(qo2.f(0.25f, this.E.m(svb.I.o()), -1)));
                byte b2 = this.F;
                if (b2 == 1) {
                    int e = this.E.e(1, nvbVar);
                    boolean o = this.E.o(b);
                    gh7 gh7Var2 = this.E;
                    hmVar.k(Integer.valueOf(qo2.f(0.5f, e, o ? gh7Var2.e(4, nvbVar) : gh7Var2.e(2, nvbVar))));
                } else {
                    gh7 gh7Var3 = this.E;
                    if (b2 == 2) {
                        int h = gh7Var3.h(b);
                        boolean o2 = this.E.o(b);
                        gh7 gh7Var4 = this.E;
                        if (o2) {
                            j = (b ? gh7Var4.h : gh7Var4.g)[4];
                        } else {
                            j = gh7Var4.j(b);
                        }
                        hmVar.k(Integer.valueOf(qo2.f(0.5f, h, j)));
                    } else {
                        hmVar.k(Integer.valueOf(qo2.f(0.25f, gh7Var3.m(svb.I.o()), -1)));
                    }
                }
                int f = qo2.f(0.5f, this.E.m(b), this.E.n(b));
                int i2 = svb.s8;
                if (svb.e1(svb.w0(i2, nvbVar))) {
                    ttaVar.setTextColor(svb.C(b, svb.w0(i2, nvbVar), f, svb.w0(svb.h8, nvbVar), f));
                } else {
                    ttaVar.setTextColor(f);
                }
                tt1Var.setTextColor(-1);
            } else {
                int i3 = svb.s8;
                if (ul.B(svb.w0(i3, nvbVar)) > 0.8f) {
                    hmVar3.k(Integer.valueOf(svb.w0(svb.n6, nvbVar)));
                } else if (ul.B(svb.w0(i3, nvbVar)) < 0.2f) {
                    hmVar3.k(Integer.valueOf(svb.r1(0.5f, svb.w0(svb.A8, nvbVar))));
                } else {
                    hmVar3.k(Integer.valueOf(wa8.z0(svb.w0(i3, nvbVar))));
                }
                int i4 = svb.oi;
                hmVar.k(Integer.valueOf(svb.w0(i4, nvbVar)));
                hmVar2.k(Integer.valueOf(svb.w0(i4, nvbVar)));
                ttaVar.setTextColor(svb.w0(svb.B8, nvbVar));
                tt1Var.setTextColor(svb.w0(svb.A8, nvbVar));
            }
            invalidate();
        } catch (Exception e2) {
            if4.g(e2, true);
        }
    }
}
