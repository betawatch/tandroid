// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public class sc8 extends FrameLayout implements oxb {
    public xi7 E;
    public byte F;
    public final RectF G;
    public final rxb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final ad0 e;
    public final ut1 f;
    public final sva h;
    public boolean n;
    public final om r;
    public final om s;
    public final om w;
    public final mgb x;
    public final gn y;

    public sc8(int i, long j, rxb rxbVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        ad0 ad0Var = new ad0((rxb) null);
        this.e = ad0Var;
        this.w = new om(bm.M(20.0f), 13, this, false);
        this.x = new mgb(this);
        this.y = new gn(320L, this, f73.h);
        this.G = new RectF();
        this.b = i;
        this.a = rxbVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        ut1 ut1Var = new ut1((byte) 2, context, this);
        this.f = ut1Var;
        this.r = new om(bm.M(17.0f), ut1Var);
        this.s = new om(bm.M(24.0f), ut1Var);
        ut1Var.setLeftDrawableOutside(true);
        ut1Var.setRightDrawableOutside(true);
        ut1Var.setTextColor(-1);
        ut1Var.setTextSize(20);
        ut1Var.setTypeface(bm.o());
        ut1Var.setWidthWrapContent(true);
        addView(ut1Var, x2f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        sva svaVar = new sva(context);
        this.h = svaVar;
        svaVar.setTextSize(14);
        svaVar.setTextColor(-2130706433);
        svaVar.setGravity(1);
        addView(svaVar, x2f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(bm.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = ij7.s1(i).M0(Long.valueOf(-j));
            r = M0 == null ? "" : M0.title;
            ad0Var.p(M0);
            imageReceiver.U(M0, ad0Var, null);
            c = ri3.c(M0);
            if (M0 != null) {
                j2 = ri3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = wkc.h(i).f();
            r = klc.r(f);
            ad0Var.q(f);
            imageReceiver.U(f, ad0Var, null);
            c = ri3.c(f);
            if (f != null) {
                j2 = ri3.f(f.emoji_status);
            }
        }
        try {
            r = oy3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = ij7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = ij7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = bf2.V(M02);
                sva svaVar2 = this.h;
                int i2 = N0.participants_count;
                if (V) {
                    svaVar2.l(fi6.H(',', "Subscribers", i2), false);
                } else {
                    svaVar2.l(fi6.H(',', "Members", i2), false);
                }
            } else if (M02 == null || M02.participants_count <= 0) {
                boolean t0 = bf2.t0(M02);
                boolean V2 = bf2.V(M02);
                sva svaVar3 = this.h;
                if (V2) {
                    svaVar3.l(fi6.M0(t0 ? 2131752282 : 2131752293, null).toLowerCase(), false);
                } else {
                    svaVar3.l(fi6.M0(t0 ? 2131748356 : 2131748359, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = bf2.V(M02);
                sva svaVar4 = this.h;
                int i3 = M02.participants_count;
                if (V3) {
                    svaVar4.l(fi6.H(',', "Subscribers", i3), false);
                } else {
                    svaVar4.l(fi6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(fi6.M0(2131747468, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        rxb rxbVar = this.a;
        if (i >= 14) {
            yi7 yi7Var = ij7.s1(wkc.t0).H3;
            xi7 d = yi7Var != null ? yi7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                u0 = vxb.u0(vxb.j8[ad0.e(f)], rxbVar);
                u02 = vxb.u0(vxb.k8[ad0.e(f)], rxbVar);
            } else {
                long j = i;
                u0 = vxb.u0(vxb.j8[ad0.d(j)], rxbVar);
                u02 = vxb.u0(vxb.k8[ad0.d(j)], rxbVar);
            }
        } else {
            long j2 = i;
            u0 = vxb.u0(vxb.j8[ad0.d(j2)], rxbVar);
            u02 = vxb.u0(vxb.k8[ad0.d(j2)], rxbVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override // oxb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(vxb.m8));
        hashSet.add(Integer.valueOf(vxb.u8));
        hashSet.add(Integer.valueOf(vxb.v8));
        hashSet.add(Integer.valueOf(vxb.h6));
        hashSet.add(Integer.valueOf(vxb.ii));
        hashSet.add(Integer.valueOf(vxb.b8));
    }

    public void b(int i, boolean z) {
        yi7 yi7Var = ij7.s1(this.b).I3;
        c(yi7Var == null ? null : yi7Var.d(i), z);
    }

    public final void c(xi7 xi7Var, boolean z) {
        this.E = xi7Var;
        rxb rxbVar = this.a;
        boolean a = rxbVar != null ? rxbVar.a() : vxb.I.o();
        ut1 ut1Var = this.f;
        sva svaVar = this.h;
        om omVar = this.r;
        om omVar2 = this.s;
        om omVar3 = this.w;
        if (xi7Var != null) {
            int i = xi7Var.a;
            if (i != 0) {
                omVar3.k(Integer.valueOf(i));
            } else {
                omVar3.k(Integer.valueOf(uc8.A0(xi7Var.c(a))));
            }
            omVar2.k(Integer.valueOf(hp2.f(0.25f, xi7Var.m(vxb.I.o()), -1)));
            omVar.k(Integer.valueOf(hp2.f(0.25f, xi7Var.m(vxb.I.o()), -1)));
            int f = hp2.f(0.5f, xi7Var.m(a), xi7Var.n(a));
            int i2 = vxb.m8;
            if (vxb.c1(vxb.u0(i2, rxbVar))) {
                svaVar.setTextColor(vxb.z(a, vxb.u0(i2, rxbVar), f, vxb.u0(vxb.b8, rxbVar), f));
            } else {
                svaVar.setTextColor(f);
            }
            ut1Var.setTextColor(-1);
        } else {
            int i3 = vxb.m8;
            if (bm.B(vxb.u0(i3, rxbVar)) > 0.8f) {
                omVar3.k(Integer.valueOf(vxb.u0(vxb.h6, rxbVar)));
            } else if (bm.B(vxb.u0(i3, rxbVar)) < 0.2f) {
                omVar3.k(Integer.valueOf(vxb.p1(0.5f, vxb.u0(vxb.u8, rxbVar))));
            } else {
                omVar3.k(Integer.valueOf(uc8.A0(vxb.u0(i3, rxbVar))));
            }
            int i4 = vxb.ii;
            omVar2.k(Integer.valueOf(vxb.u0(i4, rxbVar)));
            omVar.k(Integer.valueOf(vxb.u0(i4, rxbVar)));
            svaVar.setTextColor(vxb.u0(vxb.v8, rxbVar));
            ut1Var.setTextColor(vxb.u0(vxb.u8, rxbVar));
        }
        this.F = (byte) 0;
        this.x.c(xi7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        om omVar = this.w;
        if (j == 0) {
            omVar.g(null, z2);
        } else {
            omVar.j(j, z2);
        }
        rxb rxbVar = this.a;
        boolean a = rxbVar != null ? rxbVar.a() : vxb.I.o();
        xi7 xi7Var = this.E;
        if (xi7Var != null) {
            int i = xi7Var.a;
            if (i != 0) {
                omVar.k(Integer.valueOf(i));
            } else {
                omVar.k(Integer.valueOf(uc8.A0(xi7Var.c(a))));
            }
        } else {
            int i2 = vxb.m8;
            if (bm.B(vxb.u0(i2, rxbVar)) > 0.8f) {
                omVar.k(Integer.valueOf(vxb.u0(vxb.h6, rxbVar)));
            } else if (bm.B(vxb.u0(i2, rxbVar)) < 0.2f) {
                omVar.k(Integer.valueOf(vxb.p1(0.5f, vxb.v0(null, vxb.u8, false))));
            } else {
                omVar.k(Integer.valueOf(uc8.A0(vxb.v0(null, i2, false))));
            }
        }
        xi7 xi7Var2 = this.E;
        om omVar2 = this.s;
        if (xi7Var2 != null) {
            omVar2.k(Integer.valueOf(hp2.f(0.5f, xi7Var2.e(1, rxbVar), this.E.e(this.E.o(a) ? 4 : 2, rxbVar))));
        } else {
            omVar2.k(Integer.valueOf(vxb.u0(vxb.ii, rxbVar)));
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
        l0b.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        int M = bm.M(this.n ? 18.0f : 54.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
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
        rxb rxbVar = this.a;
        boolean a = rxbVar != null ? rxbVar.a() : vxb.I.o();
        xi7 xi7Var = this.E;
        if (xi7Var != null) {
            int h = xi7Var.h(a);
            boolean o = this.E.o(a);
            xi7 xi7Var2 = this.E;
            if (o) {
                j2 = (a ? xi7Var2.h : xi7Var2.g)[4];
            } else {
                j2 = xi7Var2.j(a);
            }
            omVar.k(Integer.valueOf(hp2.f(0.5f, h, j2)));
        } else {
            omVar.k(Integer.valueOf(vxb.u0(vxb.ii, rxbVar)));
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

    @Override // oxb
    public final void updateColors() {
        om omVar;
        om omVar2;
        ut1 ut1Var;
        sva svaVar;
        int j;
        om omVar3 = this.w;
        if (omVar3 == null || (omVar = this.s) == null || (omVar2 = this.r) == null || (ut1Var = this.f) == null || (svaVar = this.h) == null) {
            return;
        }
        rxb rxbVar = this.a;
        try {
            boolean a = rxbVar != null ? rxbVar.a() : vxb.I.o();
            xi7 xi7Var = this.E;
            if (xi7Var != null) {
                int i = xi7Var.a;
                if (i != 0) {
                    omVar3.k(Integer.valueOf(i));
                } else {
                    omVar3.k(Integer.valueOf(uc8.A0(xi7Var.c(a))));
                }
                omVar2.k(Integer.valueOf(hp2.f(0.25f, this.E.m(vxb.I.o()), -1)));
                byte b = this.F;
                if (b == 1) {
                    int e = this.E.e(1, rxbVar);
                    boolean o = this.E.o(a);
                    xi7 xi7Var2 = this.E;
                    omVar.k(Integer.valueOf(hp2.f(0.5f, e, o ? xi7Var2.e(4, rxbVar) : xi7Var2.e(2, rxbVar))));
                } else {
                    xi7 xi7Var3 = this.E;
                    if (b == 2) {
                        int h = xi7Var3.h(a);
                        boolean o2 = this.E.o(a);
                        xi7 xi7Var4 = this.E;
                        if (o2) {
                            j = (a ? xi7Var4.h : xi7Var4.g)[4];
                        } else {
                            j = xi7Var4.j(a);
                        }
                        omVar.k(Integer.valueOf(hp2.f(0.5f, h, j)));
                    } else {
                        omVar.k(Integer.valueOf(hp2.f(0.25f, xi7Var3.m(vxb.I.o()), -1)));
                    }
                }
                int f = hp2.f(0.5f, this.E.m(a), this.E.n(a));
                int i2 = vxb.m8;
                if (vxb.c1(vxb.u0(i2, rxbVar))) {
                    svaVar.setTextColor(vxb.z(a, vxb.u0(i2, rxbVar), f, vxb.u0(vxb.b8, rxbVar), f));
                } else {
                    svaVar.setTextColor(f);
                }
                ut1Var.setTextColor(-1);
            } else {
                int i3 = vxb.m8;
                if (bm.B(vxb.u0(i3, rxbVar)) > 0.8f) {
                    omVar3.k(Integer.valueOf(vxb.u0(vxb.h6, rxbVar)));
                } else if (bm.B(vxb.u0(i3, rxbVar)) < 0.2f) {
                    omVar3.k(Integer.valueOf(vxb.p1(0.5f, vxb.u0(vxb.u8, rxbVar))));
                } else {
                    omVar3.k(Integer.valueOf(uc8.A0(vxb.u0(i3, rxbVar))));
                }
                int i4 = vxb.ii;
                omVar.k(Integer.valueOf(vxb.u0(i4, rxbVar)));
                omVar2.k(Integer.valueOf(vxb.u0(i4, rxbVar)));
                svaVar.setTextColor(vxb.u0(vxb.v8, rxbVar));
                ut1Var.setTextColor(vxb.u0(vxb.u8, rxbVar));
            }
            invalidate();
        } catch (Exception e2) {
            zf4.g(e2, true);
        }
    }
}
