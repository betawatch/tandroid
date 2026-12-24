// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public class me8 extends FrameLayout implements h0c {
    public fk7 E;
    public byte F;
    public final RectF G;
    public final k0c a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final ad0 e;
    public final nt1 f;
    public final xxa h;
    public boolean n;
    public final om r;
    public final om s;
    public final om w;
    public final mib x;
    public final gn y;

    public me8(int i, long j, k0c k0cVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        ad0 ad0Var = new ad0((k0c) null);
        this.e = ad0Var;
        this.w = new om(bm.M(20.0f), 13, this, false);
        this.x = new mib(this);
        this.y = new gn(320L, this, a73.h);
        this.G = new RectF();
        this.b = i;
        this.a = k0cVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        nt1 nt1Var = new nt1((byte) 2, context, this);
        this.f = nt1Var;
        this.r = new om(bm.M(17.0f), nt1Var);
        this.s = new om(bm.M(24.0f), nt1Var);
        nt1Var.setLeftDrawableOutside(true);
        nt1Var.setRightDrawableOutside(true);
        nt1Var.setTextColor(-1);
        nt1Var.setTextSize(20);
        nt1Var.setTypeface(bm.o());
        nt1Var.setWidthWrapContent(true);
        addView(nt1Var, n6f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        xxa xxaVar = new xxa(context);
        this.h = xxaVar;
        xxaVar.setTextSize(14);
        xxaVar.setTextColor(-2130706433);
        xxaVar.setGravity(1);
        addView(xxaVar, n6f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.o0(bm.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = pk7.u1(i).M0(Long.valueOf(-j));
            r = M0 == null ? "" : M0.title;
            ad0Var.p(M0);
            imageReceiver.S(M0, ad0Var, null);
            c = qi3.c(M0);
            if (M0 != null) {
                j2 = qi3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = znc.h(i).f();
            r = moc.r(f);
            ad0Var.q(f);
            imageReceiver.S(f, ad0Var, null);
            c = qi3.c(f);
            if (f != null) {
                j2 = qi3.f(f.emoji_status);
            }
        }
        try {
            r = sy3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = pk7.u1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = pk7.u1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = bf2.V(M02);
                xxa xxaVar2 = this.h;
                int i2 = N0.participants_count;
                if (V) {
                    xxaVar2.l(wi6.H(',', "Subscribers", i2), false);
                } else {
                    xxaVar2.l(wi6.H(',', "Members", i2), false);
                }
            } else if (M02 == null || M02.participants_count <= 0) {
                boolean t0 = bf2.t0(M02);
                boolean V2 = bf2.V(M02);
                xxa xxaVar3 = this.h;
                if (V2) {
                    xxaVar3.l(wi6.M0(t0 ? 2131752279 : 2131752290, null).toLowerCase(), false);
                } else {
                    xxaVar3.l(wi6.M0(t0 ? 2131748307 : 2131748310, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = bf2.V(M02);
                xxa xxaVar4 = this.h;
                int i3 = M02.participants_count;
                if (V3) {
                    xxaVar4.l(wi6.H(',', "Subscribers", i3), false);
                } else {
                    xxaVar4.l(wi6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(wi6.M0(2131747419, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        k0c k0cVar = this.a;
        if (i >= 14) {
            gk7 gk7Var = pk7.u1(znc.t0).H3;
            fk7 d = gk7Var != null ? gk7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                u0 = p0c.u0(p0c.j8[ad0.e(f)], k0cVar);
                u02 = p0c.u0(p0c.k8[ad0.e(f)], k0cVar);
            } else {
                long j = i;
                u0 = p0c.u0(p0c.j8[ad0.d(j)], k0cVar);
                u02 = p0c.u0(p0c.k8[ad0.d(j)], k0cVar);
            }
        } else {
            long j2 = i;
            u0 = p0c.u0(p0c.j8[ad0.d(j2)], k0cVar);
            u02 = p0c.u0(p0c.k8[ad0.d(j2)], k0cVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override // h0c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(p0c.m8));
        hashSet.add(Integer.valueOf(p0c.u8));
        hashSet.add(Integer.valueOf(p0c.v8));
        hashSet.add(Integer.valueOf(p0c.h6));
        hashSet.add(Integer.valueOf(p0c.ii));
        hashSet.add(Integer.valueOf(p0c.b8));
    }

    public void b(int i, boolean z) {
        gk7 gk7Var = pk7.u1(this.b).I3;
        c(gk7Var == null ? null : gk7Var.d(i), z);
    }

    public final void c(fk7 fk7Var, boolean z) {
        this.E = fk7Var;
        k0c k0cVar = this.a;
        boolean a = k0cVar != null ? k0cVar.a() : p0c.I.o();
        nt1 nt1Var = this.f;
        xxa xxaVar = this.h;
        om omVar = this.r;
        om omVar2 = this.s;
        om omVar3 = this.w;
        if (fk7Var != null) {
            int i = fk7Var.a;
            if (i != 0) {
                omVar3.k(Integer.valueOf(i));
            } else {
                omVar3.k(Integer.valueOf(oe8.A0(fk7Var.c(a))));
            }
            omVar2.k(Integer.valueOf(fp2.f(0.25f, fk7Var.m(p0c.I.o()), -1)));
            omVar.k(Integer.valueOf(fp2.f(0.25f, fk7Var.m(p0c.I.o()), -1)));
            int f = fp2.f(0.5f, fk7Var.m(a), fk7Var.n(a));
            int i2 = p0c.m8;
            if (p0c.c1(p0c.u0(i2, k0cVar))) {
                xxaVar.setTextColor(p0c.z(a, p0c.u0(i2, k0cVar), f, p0c.u0(p0c.b8, k0cVar), f));
            } else {
                xxaVar.setTextColor(f);
            }
            nt1Var.setTextColor(-1);
        } else {
            int i3 = p0c.m8;
            if (bm.B(p0c.u0(i3, k0cVar)) > 0.8f) {
                omVar3.k(Integer.valueOf(p0c.u0(p0c.h6, k0cVar)));
            } else if (bm.B(p0c.u0(i3, k0cVar)) < 0.2f) {
                omVar3.k(Integer.valueOf(p0c.p1(0.5f, p0c.u0(p0c.u8, k0cVar))));
            } else {
                omVar3.k(Integer.valueOf(oe8.A0(p0c.u0(i3, k0cVar))));
            }
            int i4 = p0c.ii;
            omVar2.k(Integer.valueOf(p0c.u0(i4, k0cVar)));
            omVar.k(Integer.valueOf(p0c.u0(i4, k0cVar)));
            xxaVar.setTextColor(p0c.u0(p0c.v8, k0cVar));
            nt1Var.setTextColor(p0c.u0(p0c.u8, k0cVar));
        }
        this.F = (byte) 0;
        this.x.c(fk7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        om omVar = this.w;
        if (j == 0) {
            omVar.g(null, z2);
        } else {
            omVar.j(j, z2);
        }
        k0c k0cVar = this.a;
        boolean a = k0cVar != null ? k0cVar.a() : p0c.I.o();
        fk7 fk7Var = this.E;
        if (fk7Var != null) {
            int i = fk7Var.a;
            if (i != 0) {
                omVar.k(Integer.valueOf(i));
            } else {
                omVar.k(Integer.valueOf(oe8.A0(fk7Var.c(a))));
            }
        } else {
            int i2 = p0c.m8;
            if (bm.B(p0c.u0(i2, k0cVar)) > 0.8f) {
                omVar.k(Integer.valueOf(p0c.u0(p0c.h6, k0cVar)));
            } else if (bm.B(p0c.u0(i2, k0cVar)) < 0.2f) {
                omVar.k(Integer.valueOf(p0c.p1(0.5f, p0c.v0(null, p0c.u8, false))));
            } else {
                omVar.k(Integer.valueOf(oe8.A0(p0c.v0(null, i2, false))));
            }
        }
        fk7 fk7Var2 = this.E;
        om omVar2 = this.s;
        if (fk7Var2 != null) {
            omVar2.k(Integer.valueOf(fp2.f(0.5f, fk7Var2.e(1, k0cVar), this.E.e(this.E.o(a) ? 4 : 2, k0cVar))));
        } else {
            omVar2.k(Integer.valueOf(p0c.u0(p0c.ii, k0cVar)));
        }
        this.F = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight() - bm.M(82.0f);
        RectF rectF = this.G;
        rectF.set((getWidth() - bm.M(86.0f)) / 2.0f, getHeight() - bm.M(168.0f), (bm.M(86.0f) + getWidth()) / 2.0f, height);
        l2b.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        int M = bm.M(this.n ? 18.0f : 54.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.o0(M);
        imageReceiver.i0(rectF);
        imageReceiver.g(canvas);
        float width = (rectF.width() / 2.0f) + bm.M(4.0f);
        float M2 = bm.M(this.n ? 22.0f : 58.0f);
        canvas.drawRoundRect(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        int j2;
        om omVar = this.s;
        omVar.j(j, z2);
        omVar.m(z, z2);
        k0c k0cVar = this.a;
        boolean a = k0cVar != null ? k0cVar.a() : p0c.I.o();
        fk7 fk7Var = this.E;
        if (fk7Var != null) {
            int h = fk7Var.h(a);
            boolean o = this.E.o(a);
            fk7 fk7Var2 = this.E;
            if (o) {
                j2 = (a ? fk7Var2.h : fk7Var2.g)[4];
            } else {
                j2 = fk7Var2.j(a);
            }
            omVar.k(Integer.valueOf(fp2.f(0.5f, h, j2)));
        } else {
            omVar.k(Integer.valueOf(p0c.u0(p0c.ii, k0cVar)));
        }
        this.F = (byte) 2;
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.w.a();
        this.d.H();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.w.b();
        this.d.J();
    }

    public void setForum(boolean z) {
        if (this.n != z) {
            invalidate();
        }
        this.n = z;
    }

    @Override // h0c
    public final void updateColors() {
        om omVar;
        om omVar2;
        nt1 nt1Var;
        xxa xxaVar;
        int j;
        om omVar3 = this.w;
        if (omVar3 == null || (omVar = this.s) == null || (omVar2 = this.r) == null || (nt1Var = this.f) == null || (xxaVar = this.h) == null) {
            return;
        }
        k0c k0cVar = this.a;
        try {
            boolean a = k0cVar != null ? k0cVar.a() : p0c.I.o();
            fk7 fk7Var = this.E;
            if (fk7Var != null) {
                int i = fk7Var.a;
                if (i != 0) {
                    omVar3.k(Integer.valueOf(i));
                } else {
                    omVar3.k(Integer.valueOf(oe8.A0(fk7Var.c(a))));
                }
                omVar2.k(Integer.valueOf(fp2.f(0.25f, this.E.m(p0c.I.o()), -1)));
                byte b = this.F;
                if (b == 1) {
                    int e = this.E.e(1, k0cVar);
                    boolean o = this.E.o(a);
                    fk7 fk7Var2 = this.E;
                    omVar.k(Integer.valueOf(fp2.f(0.5f, e, o ? fk7Var2.e(4, k0cVar) : fk7Var2.e(2, k0cVar))));
                } else {
                    fk7 fk7Var3 = this.E;
                    if (b == 2) {
                        int h = fk7Var3.h(a);
                        boolean o2 = this.E.o(a);
                        fk7 fk7Var4 = this.E;
                        if (o2) {
                            j = (a ? fk7Var4.h : fk7Var4.g)[4];
                        } else {
                            j = fk7Var4.j(a);
                        }
                        omVar.k(Integer.valueOf(fp2.f(0.5f, h, j)));
                    } else {
                        omVar.k(Integer.valueOf(fp2.f(0.25f, fk7Var3.m(p0c.I.o()), -1)));
                    }
                }
                int f = fp2.f(0.5f, this.E.m(a), this.E.n(a));
                int i2 = p0c.m8;
                if (p0c.c1(p0c.u0(i2, k0cVar))) {
                    xxaVar.setTextColor(p0c.z(a, p0c.u0(i2, k0cVar), f, p0c.u0(p0c.b8, k0cVar), f));
                } else {
                    xxaVar.setTextColor(f);
                }
                nt1Var.setTextColor(-1);
            } else {
                int i3 = p0c.m8;
                if (bm.B(p0c.u0(i3, k0cVar)) > 0.8f) {
                    omVar3.k(Integer.valueOf(p0c.u0(p0c.h6, k0cVar)));
                } else if (bm.B(p0c.u0(i3, k0cVar)) < 0.2f) {
                    omVar3.k(Integer.valueOf(p0c.p1(0.5f, p0c.u0(p0c.u8, k0cVar))));
                } else {
                    omVar3.k(Integer.valueOf(oe8.A0(p0c.u0(i3, k0cVar))));
                }
                int i4 = p0c.ii;
                omVar.k(Integer.valueOf(p0c.u0(i4, k0cVar)));
                omVar2.k(Integer.valueOf(p0c.u0(i4, k0cVar)));
                xxaVar.setTextColor(p0c.u0(p0c.v8, k0cVar));
                nt1Var.setTextColor(p0c.u0(p0c.u8, k0cVar));
            }
            invalidate();
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }
}
