// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public class ak8 extends FrameLayout implements w6c {
    public sp7 H;
    public byte I;
    public final RectF J;
    public final z6c a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final le0 e;
    public final iv1 f;
    public final q4b h;
    public boolean n;
    public final pn r;
    public final pn s;
    public final pn w;
    public final jpb x;
    public final io y;

    public ak8(int i, long j, z6c z6cVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        le0 le0Var = new le0((z6c) null);
        this.e = le0Var;
        this.w = new pn(cn.M(20.0f), 13, this, false);
        this.x = new jpb(this);
        this.y = new io(320L, this, k93.h);
        this.J = new RectF();
        this.b = i;
        this.a = z6cVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        iv1 iv1Var = new iv1((byte) 2, context, this);
        this.f = iv1Var;
        this.r = new pn(cn.M(17.0f), iv1Var);
        this.s = new pn(cn.M(24.0f), iv1Var);
        iv1Var.setLeftDrawableOutside(true);
        iv1Var.setRightDrawableOutside(true);
        iv1Var.setTextColor(-1);
        iv1Var.setTextSize(20);
        iv1Var.setTypeface(cn.o());
        iv1Var.setWidthWrapContent(true);
        addView(iv1Var, eff.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        q4b q4bVar = new q4b(context);
        this.h = q4bVar;
        q4bVar.setTextSize(14);
        q4bVar.setTextColor(-2130706433);
        q4bVar.setGravity(1);
        addView(q4bVar, eff.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.p0(cn.M(96.0f));
        if (z) {
            TLRPC.Chat O0 = cq7.w1(i).O0(Long.valueOf(-j));
            r = O0 == null ? "" : O0.title;
            le0Var.p(O0);
            imageReceiver.T(O0, le0Var, null);
            c = im3.c(O0);
            if (O0 != null) {
                j2 = im3.f(O0.emoji_status);
            }
        } else {
            TLRPC.User f = yuc.h(i).f();
            r = lvc.r(f);
            le0Var.q(f);
            imageReceiver.T(f, le0Var, null);
            c = im3.c(f);
            if (f != null) {
                j2 = im3.f(f.emoji_status);
            }
        }
        try {
            r = s24.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat O02 = cq7.w1(i).O0(Long.valueOf(j3));
            TLRPC.ChatFull P0 = cq7.w1(i).P0(j3);
            if (P0 != null && P0.participants_count > 0) {
                boolean V = fh2.V(O02);
                q4b q4bVar2 = this.h;
                int i2 = P0.participants_count;
                if (V) {
                    q4bVar2.l(uo6.H(',', "Subscribers", i2), false);
                } else {
                    q4bVar2.l(uo6.H(',', "Members", i2), false);
                }
            } else if (O02 == null || O02.participants_count <= 0) {
                boolean t0 = fh2.t0(O02);
                boolean V2 = fh2.V(O02);
                q4b q4bVar3 = this.h;
                if (V2) {
                    q4bVar3.l(uo6.M0(t0 ? 2131752247 : 2131752258, null).toLowerCase(), false);
                } else {
                    q4bVar3.l(uo6.M0(t0 ? 2131748277 : 2131748280, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = fh2.V(O02);
                q4b q4bVar4 = this.h;
                int i3 = O02.participants_count;
                if (V3) {
                    q4bVar4.l(uo6.H(',', "Subscribers", i3), false);
                } else {
                    q4bVar4.l(uo6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(uo6.M0(2131747391, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        z6c z6cVar = this.a;
        if (i >= 14) {
            tp7 tp7Var = cq7.w1(yuc.w0).K3;
            sp7 d = tp7Var != null ? tp7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                u0 = d7c.u0(d7c.j8[le0.e(f)], z6cVar);
                u02 = d7c.u0(d7c.k8[le0.e(f)], z6cVar);
            } else {
                long j = i;
                u0 = d7c.u0(d7c.j8[le0.d(j)], z6cVar);
                u02 = d7c.u0(d7c.k8[le0.d(j)], z6cVar);
            }
        } else {
            long j2 = i;
            u0 = d7c.u0(d7c.j8[le0.d(j2)], z6cVar);
            u02 = d7c.u0(d7c.k8[le0.d(j2)], z6cVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override // w6c
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(d7c.m8));
        hashSet.add(Integer.valueOf(d7c.u8));
        hashSet.add(Integer.valueOf(d7c.v8));
        hashSet.add(Integer.valueOf(d7c.h6));
        hashSet.add(Integer.valueOf(d7c.ii));
        hashSet.add(Integer.valueOf(d7c.b8));
    }

    public void b(int i, boolean z) {
        tp7 tp7Var = cq7.w1(this.b).L3;
        c(tp7Var == null ? null : tp7Var.d(i), z);
    }

    public final void c(sp7 sp7Var, boolean z) {
        this.H = sp7Var;
        z6c z6cVar = this.a;
        boolean a = z6cVar != null ? z6cVar.a() : d7c.I.o();
        iv1 iv1Var = this.f;
        q4b q4bVar = this.h;
        pn pnVar = this.r;
        pn pnVar2 = this.s;
        pn pnVar3 = this.w;
        if (sp7Var != null) {
            int i = sp7Var.a;
            if (i != 0) {
                pnVar3.k(Integer.valueOf(i));
            } else {
                pnVar3.k(Integer.valueOf(ck8.H0(sp7Var.c(a))));
            }
            pnVar2.k(Integer.valueOf(mr2.f(0.25f, sp7Var.m(d7c.I.o()), -1)));
            pnVar.k(Integer.valueOf(mr2.f(0.25f, sp7Var.m(d7c.I.o()), -1)));
            int f = mr2.f(0.5f, sp7Var.m(a), sp7Var.n(a));
            int i2 = d7c.m8;
            if (d7c.d1(d7c.u0(i2, z6cVar))) {
                q4bVar.setTextColor(d7c.z(a, d7c.u0(i2, z6cVar), f, d7c.u0(d7c.b8, z6cVar), f));
            } else {
                q4bVar.setTextColor(f);
            }
            iv1Var.setTextColor(-1);
        } else {
            int i3 = d7c.m8;
            if (cn.B(d7c.u0(i3, z6cVar)) > 0.8f) {
                pnVar3.k(Integer.valueOf(d7c.u0(d7c.h6, z6cVar)));
            } else if (cn.B(d7c.u0(i3, z6cVar)) < 0.2f) {
                pnVar3.k(Integer.valueOf(d7c.q1(0.5f, d7c.u0(d7c.u8, z6cVar))));
            } else {
                pnVar3.k(Integer.valueOf(ck8.H0(d7c.u0(i3, z6cVar))));
            }
            int i4 = d7c.ii;
            pnVar2.k(Integer.valueOf(d7c.u0(i4, z6cVar)));
            pnVar.k(Integer.valueOf(d7c.u0(i4, z6cVar)));
            q4bVar.setTextColor(d7c.u0(d7c.v8, z6cVar));
            iv1Var.setTextColor(d7c.u0(d7c.u8, z6cVar));
        }
        this.I = (byte) 0;
        this.x.c(sp7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        pn pnVar = this.w;
        if (j == 0) {
            pnVar.g(null, z2);
        } else {
            pnVar.j(j, z2);
        }
        z6c z6cVar = this.a;
        boolean a = z6cVar != null ? z6cVar.a() : d7c.I.o();
        sp7 sp7Var = this.H;
        if (sp7Var != null) {
            int i = sp7Var.a;
            if (i != 0) {
                pnVar.k(Integer.valueOf(i));
            } else {
                pnVar.k(Integer.valueOf(ck8.H0(sp7Var.c(a))));
            }
        } else {
            int i2 = d7c.m8;
            if (cn.B(d7c.u0(i2, z6cVar)) > 0.8f) {
                pnVar.k(Integer.valueOf(d7c.u0(d7c.h6, z6cVar)));
            } else if (cn.B(d7c.u0(i2, z6cVar)) < 0.2f) {
                pnVar.k(Integer.valueOf(d7c.q1(0.5f, d7c.v0(null, d7c.u8, false))));
            } else {
                pnVar.k(Integer.valueOf(ck8.H0(d7c.v0(null, i2, false))));
            }
        }
        sp7 sp7Var2 = this.H;
        pn pnVar2 = this.s;
        if (sp7Var2 != null) {
            pnVar2.k(Integer.valueOf(mr2.f(0.5f, sp7Var2.e(1, z6cVar), this.H.e(this.H.o(a) ? 4 : 2, z6cVar))));
        } else {
            pnVar2.k(Integer.valueOf(d7c.u0(d7c.ii, z6cVar)));
        }
        this.I = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight() - cn.M(82.0f);
        RectF rectF = this.J;
        rectF.set((getWidth() - cn.M(86.0f)) / 2.0f, getHeight() - cn.M(168.0f), (cn.M(86.0f) + getWidth()) / 2.0f, height);
        h9b.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        int M = cn.M(this.n ? 18.0f : 54.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.p0(M);
        imageReceiver.j0(rectF);
        imageReceiver.g(canvas);
        float width = (rectF.width() / 2.0f) + cn.M(4.0f);
        float M2 = cn.M(this.n ? 22.0f : 58.0f);
        canvas.drawRoundRect(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        int j2;
        pn pnVar = this.s;
        pnVar.j(j, z2);
        pnVar.m(z, z2);
        z6c z6cVar = this.a;
        boolean a = z6cVar != null ? z6cVar.a() : d7c.I.o();
        sp7 sp7Var = this.H;
        if (sp7Var != null) {
            int h = sp7Var.h(a);
            boolean o = this.H.o(a);
            sp7 sp7Var2 = this.H;
            if (o) {
                j2 = (a ? sp7Var2.h : sp7Var2.g)[4];
            } else {
                j2 = sp7Var2.j(a);
            }
            pnVar.k(Integer.valueOf(mr2.f(0.5f, h, j2)));
        } else {
            pnVar.k(Integer.valueOf(d7c.u0(d7c.ii, z6cVar)));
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

    @Override // w6c
    public final void updateColors() {
        pn pnVar;
        pn pnVar2;
        iv1 iv1Var;
        q4b q4bVar;
        int j;
        pn pnVar3 = this.w;
        if (pnVar3 == null || (pnVar = this.s) == null || (pnVar2 = this.r) == null || (iv1Var = this.f) == null || (q4bVar = this.h) == null) {
            return;
        }
        z6c z6cVar = this.a;
        try {
            boolean a = z6cVar != null ? z6cVar.a() : d7c.I.o();
            sp7 sp7Var = this.H;
            if (sp7Var != null) {
                int i = sp7Var.a;
                if (i != 0) {
                    pnVar3.k(Integer.valueOf(i));
                } else {
                    pnVar3.k(Integer.valueOf(ck8.H0(sp7Var.c(a))));
                }
                pnVar2.k(Integer.valueOf(mr2.f(0.25f, this.H.m(d7c.I.o()), -1)));
                byte b = this.I;
                if (b == 1) {
                    int e = this.H.e(1, z6cVar);
                    boolean o = this.H.o(a);
                    sp7 sp7Var2 = this.H;
                    pnVar.k(Integer.valueOf(mr2.f(0.5f, e, o ? sp7Var2.e(4, z6cVar) : sp7Var2.e(2, z6cVar))));
                } else {
                    sp7 sp7Var3 = this.H;
                    if (b == 2) {
                        int h = sp7Var3.h(a);
                        boolean o2 = this.H.o(a);
                        sp7 sp7Var4 = this.H;
                        if (o2) {
                            j = (a ? sp7Var4.h : sp7Var4.g)[4];
                        } else {
                            j = sp7Var4.j(a);
                        }
                        pnVar.k(Integer.valueOf(mr2.f(0.5f, h, j)));
                    } else {
                        pnVar.k(Integer.valueOf(mr2.f(0.25f, sp7Var3.m(d7c.I.o()), -1)));
                    }
                }
                int f = mr2.f(0.5f, this.H.m(a), this.H.n(a));
                int i2 = d7c.m8;
                if (d7c.d1(d7c.u0(i2, z6cVar))) {
                    q4bVar.setTextColor(d7c.z(a, d7c.u0(i2, z6cVar), f, d7c.u0(d7c.b8, z6cVar), f));
                } else {
                    q4bVar.setTextColor(f);
                }
                iv1Var.setTextColor(-1);
            } else {
                int i3 = d7c.m8;
                if (cn.B(d7c.u0(i3, z6cVar)) > 0.8f) {
                    pnVar3.k(Integer.valueOf(d7c.u0(d7c.h6, z6cVar)));
                } else if (cn.B(d7c.u0(i3, z6cVar)) < 0.2f) {
                    pnVar3.k(Integer.valueOf(d7c.q1(0.5f, d7c.u0(d7c.u8, z6cVar))));
                } else {
                    pnVar3.k(Integer.valueOf(ck8.H0(d7c.u0(i3, z6cVar))));
                }
                int i4 = d7c.ii;
                pnVar.k(Integer.valueOf(d7c.u0(i4, z6cVar)));
                pnVar2.k(Integer.valueOf(d7c.u0(i4, z6cVar)));
                q4bVar.setTextColor(d7c.u0(d7c.v8, z6cVar));
                iv1Var.setTextColor(d7c.u0(d7c.u8, z6cVar));
            }
            invalidate();
        } catch (Exception e2) {
            rk4.g(e2, true);
        }
    }
}
