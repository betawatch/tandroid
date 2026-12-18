// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public class oj8 extends FrameLayout implements c6c {
    public uo7 H;
    public byte I;
    public final RectF J;
    public final f6c a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final ld0 e;
    public final mu1 f;
    public final t3b h;
    public boolean n;
    public final pm r;
    public final pm s;
    public final pm w;
    public final kob x;
    public final hn y;

    public oj8(int i, long j, f6c f6cVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        ld0 ld0Var = new ld0((f6c) null);
        this.e = ld0Var;
        this.w = new pm(cm.M(20.0f), 13, this, false);
        this.x = new kob(this);
        this.y = new hn(320L, this, i83.h);
        this.J = new RectF();
        this.b = i;
        this.a = f6cVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        mu1 mu1Var = new mu1((byte) 2, context, this);
        this.f = mu1Var;
        this.r = new pm(cm.M(17.0f), mu1Var);
        this.s = new pm(cm.M(24.0f), mu1Var);
        mu1Var.setLeftDrawableOutside(true);
        mu1Var.setRightDrawableOutside(true);
        mu1Var.setTextColor(-1);
        mu1Var.setTextSize(20);
        mu1Var.setTypeface(cm.o());
        mu1Var.setWidthWrapContent(true);
        addView(mu1Var, zdf.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        t3b t3bVar = new t3b(context);
        this.h = t3bVar;
        t3bVar.setTextSize(14);
        t3bVar.setTextColor(-2130706433);
        t3bVar.setGravity(1);
        addView(t3bVar, zdf.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.p0(cm.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = ep7.s1(i).M0(Long.valueOf(-j));
            r = M0 == null ? "" : M0.title;
            ld0Var.p(M0);
            imageReceiver.T(M0, ld0Var, null);
            c = gl3.c(M0);
            if (M0 != null) {
                j2 = gl3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = ztc.h(i).f();
            r = muc.r(f);
            ld0Var.q(f);
            imageReceiver.T(f, ld0Var, null);
            c = gl3.c(f);
            if (f != null) {
                j2 = gl3.f(f.emoji_status);
            }
        }
        try {
            r = m14.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = ep7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = ep7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = dg2.V(M02);
                t3b t3bVar2 = this.h;
                int i2 = N0.participants_count;
                if (V) {
                    t3bVar2.l(on6.H(',', "Subscribers", i2), false);
                } else {
                    t3bVar2.l(on6.H(',', "Members", i2), false);
                }
            } else if (M02 == null || M02.participants_count <= 0) {
                boolean t0 = dg2.t0(M02);
                boolean V2 = dg2.V(M02);
                t3b t3bVar3 = this.h;
                if (V2) {
                    t3bVar3.l(on6.M0(t0 ? 2131752282 : 2131752293, null).toLowerCase(), false);
                } else {
                    t3bVar3.l(on6.M0(t0 ? 2131748320 : 2131748323, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = dg2.V(M02);
                t3b t3bVar4 = this.h;
                int i3 = M02.participants_count;
                if (V3) {
                    t3bVar4.l(on6.H(',', "Subscribers", i3), false);
                } else {
                    t3bVar4.l(on6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(on6.M0(2131747432, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        f6c f6cVar = this.a;
        if (i >= 14) {
            vo7 vo7Var = ep7.s1(ztc.w0).K3;
            uo7 d = vo7Var != null ? vo7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                u0 = j6c.u0(j6c.j8[ld0.e(f)], f6cVar);
                u02 = j6c.u0(j6c.k8[ld0.e(f)], f6cVar);
            } else {
                long j = i;
                u0 = j6c.u0(j6c.j8[ld0.d(j)], f6cVar);
                u02 = j6c.u0(j6c.k8[ld0.d(j)], f6cVar);
            }
        } else {
            long j2 = i;
            u0 = j6c.u0(j6c.j8[ld0.d(j2)], f6cVar);
            u02 = j6c.u0(j6c.k8[ld0.d(j2)], f6cVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override // c6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(j6c.m8));
        hashSet.add(Integer.valueOf(j6c.u8));
        hashSet.add(Integer.valueOf(j6c.v8));
        hashSet.add(Integer.valueOf(j6c.h6));
        hashSet.add(Integer.valueOf(j6c.ii));
        hashSet.add(Integer.valueOf(j6c.b8));
    }

    public void b(int i, boolean z) {
        vo7 vo7Var = ep7.s1(this.b).L3;
        c(vo7Var == null ? null : vo7Var.d(i), z);
    }

    public final void c(uo7 uo7Var, boolean z) {
        this.H = uo7Var;
        f6c f6cVar = this.a;
        boolean a = f6cVar != null ? f6cVar.a() : j6c.I.o();
        mu1 mu1Var = this.f;
        t3b t3bVar = this.h;
        pm pmVar = this.r;
        pm pmVar2 = this.s;
        pm pmVar3 = this.w;
        if (uo7Var != null) {
            int i = uo7Var.a;
            if (i != 0) {
                pmVar3.k(Integer.valueOf(i));
            } else {
                pmVar3.k(Integer.valueOf(qj8.H0(uo7Var.c(a))));
            }
            pmVar2.k(Integer.valueOf(lq2.f(0.25f, uo7Var.m(j6c.I.o()), -1)));
            pmVar.k(Integer.valueOf(lq2.f(0.25f, uo7Var.m(j6c.I.o()), -1)));
            int f = lq2.f(0.5f, uo7Var.m(a), uo7Var.n(a));
            int i2 = j6c.m8;
            if (j6c.c1(j6c.u0(i2, f6cVar))) {
                t3bVar.setTextColor(j6c.z(a, j6c.u0(i2, f6cVar), f, j6c.u0(j6c.b8, f6cVar), f));
            } else {
                t3bVar.setTextColor(f);
            }
            mu1Var.setTextColor(-1);
        } else {
            int i3 = j6c.m8;
            if (cm.B(j6c.u0(i3, f6cVar)) > 0.8f) {
                pmVar3.k(Integer.valueOf(j6c.u0(j6c.h6, f6cVar)));
            } else if (cm.B(j6c.u0(i3, f6cVar)) < 0.2f) {
                pmVar3.k(Integer.valueOf(j6c.p1(0.5f, j6c.u0(j6c.u8, f6cVar))));
            } else {
                pmVar3.k(Integer.valueOf(qj8.H0(j6c.u0(i3, f6cVar))));
            }
            int i4 = j6c.ii;
            pmVar2.k(Integer.valueOf(j6c.u0(i4, f6cVar)));
            pmVar.k(Integer.valueOf(j6c.u0(i4, f6cVar)));
            t3bVar.setTextColor(j6c.u0(j6c.v8, f6cVar));
            mu1Var.setTextColor(j6c.u0(j6c.u8, f6cVar));
        }
        this.I = (byte) 0;
        this.x.c(uo7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        pm pmVar = this.w;
        if (j == 0) {
            pmVar.g(null, z2);
        } else {
            pmVar.j(j, z2);
        }
        f6c f6cVar = this.a;
        boolean a = f6cVar != null ? f6cVar.a() : j6c.I.o();
        uo7 uo7Var = this.H;
        if (uo7Var != null) {
            int i = uo7Var.a;
            if (i != 0) {
                pmVar.k(Integer.valueOf(i));
            } else {
                pmVar.k(Integer.valueOf(qj8.H0(uo7Var.c(a))));
            }
        } else {
            int i2 = j6c.m8;
            if (cm.B(j6c.u0(i2, f6cVar)) > 0.8f) {
                pmVar.k(Integer.valueOf(j6c.u0(j6c.h6, f6cVar)));
            } else if (cm.B(j6c.u0(i2, f6cVar)) < 0.2f) {
                pmVar.k(Integer.valueOf(j6c.p1(0.5f, j6c.v0(null, j6c.u8, false))));
            } else {
                pmVar.k(Integer.valueOf(qj8.H0(j6c.v0(null, i2, false))));
            }
        }
        uo7 uo7Var2 = this.H;
        pm pmVar2 = this.s;
        if (uo7Var2 != null) {
            pmVar2.k(Integer.valueOf(lq2.f(0.5f, uo7Var2.e(1, f6cVar), this.H.e(this.H.o(a) ? 4 : 2, f6cVar))));
        } else {
            pmVar2.k(Integer.valueOf(j6c.u0(j6c.ii, f6cVar)));
        }
        this.I = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight() - cm.M(82.0f);
        RectF rectF = this.J;
        rectF.set((getWidth() - cm.M(86.0f)) / 2.0f, getHeight() - cm.M(168.0f), (cm.M(86.0f) + getWidth()) / 2.0f, height);
        k8b.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        int M = cm.M(this.n ? 18.0f : 54.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.p0(M);
        imageReceiver.j0(rectF);
        imageReceiver.g(canvas);
        float width = (rectF.width() / 2.0f) + cm.M(4.0f);
        float M2 = cm.M(this.n ? 22.0f : 58.0f);
        canvas.drawRoundRect(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        int j2;
        pm pmVar = this.s;
        pmVar.j(j, z2);
        pmVar.m(z, z2);
        f6c f6cVar = this.a;
        boolean a = f6cVar != null ? f6cVar.a() : j6c.I.o();
        uo7 uo7Var = this.H;
        if (uo7Var != null) {
            int h = uo7Var.h(a);
            boolean o = this.H.o(a);
            uo7 uo7Var2 = this.H;
            if (o) {
                j2 = (a ? uo7Var2.h : uo7Var2.g)[4];
            } else {
                j2 = uo7Var2.j(a);
            }
            pmVar.k(Integer.valueOf(lq2.f(0.5f, h, j2)));
        } else {
            pmVar.k(Integer.valueOf(j6c.u0(j6c.ii, f6cVar)));
        }
        this.I = (byte) 2;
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

    @Override // c6c
    public final void updateColors() {
        pm pmVar;
        pm pmVar2;
        mu1 mu1Var;
        t3b t3bVar;
        int j;
        pm pmVar3 = this.w;
        if (pmVar3 == null || (pmVar = this.s) == null || (pmVar2 = this.r) == null || (mu1Var = this.f) == null || (t3bVar = this.h) == null) {
            return;
        }
        f6c f6cVar = this.a;
        try {
            boolean a = f6cVar != null ? f6cVar.a() : j6c.I.o();
            uo7 uo7Var = this.H;
            if (uo7Var != null) {
                int i = uo7Var.a;
                if (i != 0) {
                    pmVar3.k(Integer.valueOf(i));
                } else {
                    pmVar3.k(Integer.valueOf(qj8.H0(uo7Var.c(a))));
                }
                pmVar2.k(Integer.valueOf(lq2.f(0.25f, this.H.m(j6c.I.o()), -1)));
                byte b = this.I;
                if (b == 1) {
                    int e = this.H.e(1, f6cVar);
                    boolean o = this.H.o(a);
                    uo7 uo7Var2 = this.H;
                    pmVar.k(Integer.valueOf(lq2.f(0.5f, e, o ? uo7Var2.e(4, f6cVar) : uo7Var2.e(2, f6cVar))));
                } else {
                    uo7 uo7Var3 = this.H;
                    if (b == 2) {
                        int h = uo7Var3.h(a);
                        boolean o2 = this.H.o(a);
                        uo7 uo7Var4 = this.H;
                        if (o2) {
                            j = (a ? uo7Var4.h : uo7Var4.g)[4];
                        } else {
                            j = uo7Var4.j(a);
                        }
                        pmVar.k(Integer.valueOf(lq2.f(0.5f, h, j)));
                    } else {
                        pmVar.k(Integer.valueOf(lq2.f(0.25f, uo7Var3.m(j6c.I.o()), -1)));
                    }
                }
                int f = lq2.f(0.5f, this.H.m(a), this.H.n(a));
                int i2 = j6c.m8;
                if (j6c.c1(j6c.u0(i2, f6cVar))) {
                    t3bVar.setTextColor(j6c.z(a, j6c.u0(i2, f6cVar), f, j6c.u0(j6c.b8, f6cVar), f));
                } else {
                    t3bVar.setTextColor(f);
                }
                mu1Var.setTextColor(-1);
            } else {
                int i3 = j6c.m8;
                if (cm.B(j6c.u0(i3, f6cVar)) > 0.8f) {
                    pmVar3.k(Integer.valueOf(j6c.u0(j6c.h6, f6cVar)));
                } else if (cm.B(j6c.u0(i3, f6cVar)) < 0.2f) {
                    pmVar3.k(Integer.valueOf(j6c.p1(0.5f, j6c.u0(j6c.u8, f6cVar))));
                } else {
                    pmVar3.k(Integer.valueOf(qj8.H0(j6c.u0(i3, f6cVar))));
                }
                int i4 = j6c.ii;
                pmVar.k(Integer.valueOf(j6c.u0(i4, f6cVar)));
                pmVar2.k(Integer.valueOf(j6c.u0(i4, f6cVar)));
                t3bVar.setTextColor(j6c.u0(j6c.v8, f6cVar));
                mu1Var.setTextColor(j6c.u0(j6c.u8, f6cVar));
            }
            invalidate();
        } catch (Exception e2) {
            pj4.g(e2, true);
        }
    }
}
