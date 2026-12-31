// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public class t98 extends FrameLayout implements tue {
    public wf7 H;
    public byte I;
    public final RectF J;
    public final wue a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final nd0 e;
    public final ts1 f;
    public final kpa h;
    public boolean n;
    public final cn r;
    public final cn s;
    public final cn w;
    public final g9b x;
    public final un y;

    public t98(int i, long j, wue wueVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        nd0 nd0Var = new nd0((wue) null);
        this.e = nd0Var;
        this.w = new cn(pm.M(20.0f), 13, this, false);
        this.x = new g9b(this);
        this.y = new un(320L, this, t43.h);
        this.J = new RectF();
        this.b = i;
        this.a = wueVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        ts1 ts1Var = new ts1((byte) 2, context, this);
        this.f = ts1Var;
        this.r = new cn(pm.M(17.0f), ts1Var);
        this.s = new cn(pm.M(24.0f), ts1Var);
        ts1Var.setLeftDrawableOutside(true);
        ts1Var.setRightDrawableOutside(true);
        ts1Var.setTextColor(-1);
        ts1Var.setTextSize(20);
        ts1Var.setTypeface(pm.o());
        ts1Var.setWidthWrapContent(true);
        addView(ts1Var, g2i.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        kpa kpaVar = new kpa(context);
        this.h = kpaVar;
        kpaVar.setTextSize(14);
        kpaVar.setTextColor(-2130706433);
        kpaVar.setGravity(1);
        addView(kpaVar, g2i.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.o0(pm.M(96.0f));
        if (z) {
            iqb O0 = gg7.w1(i).O0(Long.valueOf(-j));
            r = O0 == null ? "" : O0.title;
            nd0Var.o(O0);
            imageReceiver.S(O0, nd0Var, null);
            c = nth.c(O0);
            if (O0 != null) {
                j2 = nth.f(O0.emoji_status);
            }
        } else {
            s8d f = zhf.h(i).f();
            r = iif.r(f);
            nd0Var.p(f);
            imageReceiver.S(f, nd0Var, null);
            c = nth.c(f);
            if (f != null) {
                j2 = nth.f(f.emoji_status);
            }
        }
        try {
            r = wx3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            iqb O02 = gg7.w1(i).O0(Long.valueOf(j3));
            lqb P0 = gg7.w1(i).P0(j3);
            if (P0 != null && P0.participants_count > 0) {
                boolean V = gd2.V(O02);
                kpa kpaVar2 = this.h;
                int i2 = P0.participants_count;
                if (V) {
                    kpaVar2.l(rf6.H(',', "Subscribers", i2), false);
                } else {
                    kpaVar2.l(rf6.H(',', "Members", i2), false);
                }
            } else if (O02 == null || O02.participants_count <= 0) {
                boolean t0 = gd2.t0(O02);
                boolean V2 = gd2.V(O02);
                kpa kpaVar3 = this.h;
                if (V2) {
                    kpaVar3.l(rf6.M0(t0 ? 2131752247 : 2131752258, null).toLowerCase(), false);
                } else {
                    kpaVar3.l(rf6.M0(t0 ? 2131748244 : 2131748247, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = gd2.V(O02);
                kpa kpaVar4 = this.h;
                int i3 = O02.participants_count;
                if (V3) {
                    kpaVar4.l(rf6.H(',', "Subscribers", i3), false);
                } else {
                    kpaVar4.l(rf6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(rf6.M0(2131747358, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        wue wueVar = this.a;
        if (i >= 14) {
            a01 a01Var = gg7.w1(zhf.w0).K3;
            wf7 g = a01Var != null ? a01Var.g(i) : null;
            if (g != null) {
                int f = g.f();
                u0 = ave.u0(ave.j8[nd0.e(f)], wueVar);
                u02 = ave.u0(ave.k8[nd0.e(f)], wueVar);
            } else {
                long j = i;
                u0 = ave.u0(ave.j8[nd0.d(j)], wueVar);
                u02 = ave.u0(ave.k8[nd0.d(j)], wueVar);
            }
        } else {
            long j2 = i;
            u0 = ave.u0(ave.j8[nd0.d(j2)], wueVar);
            u02 = ave.u0(ave.k8[nd0.d(j2)], wueVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override // tue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ave.m8));
        hashSet.add(Integer.valueOf(ave.u8));
        hashSet.add(Integer.valueOf(ave.v8));
        hashSet.add(Integer.valueOf(ave.h6));
        hashSet.add(Integer.valueOf(ave.ii));
        hashSet.add(Integer.valueOf(ave.b8));
    }

    public void b(int i, boolean z) {
        a01 a01Var = gg7.w1(this.b).L3;
        c(a01Var == null ? null : a01Var.g(i), z);
    }

    public final void c(wf7 wf7Var, boolean z) {
        this.H = wf7Var;
        wue wueVar = this.a;
        boolean a = wueVar != null ? wueVar.a() : ave.I.o();
        ts1 ts1Var = this.f;
        kpa kpaVar = this.h;
        cn cnVar = this.r;
        cn cnVar2 = this.s;
        cn cnVar3 = this.w;
        if (wf7Var != null) {
            int i = wf7Var.a;
            if (i != 0) {
                cnVar3.k(Integer.valueOf(i));
            } else {
                cnVar3.k(Integer.valueOf(w98.H0(wf7Var.c(a))));
            }
            cnVar2.k(Integer.valueOf(en2.f(0.25f, wf7Var.m(ave.I.o()), -1)));
            cnVar.k(Integer.valueOf(en2.f(0.25f, wf7Var.m(ave.I.o()), -1)));
            int f = en2.f(0.5f, wf7Var.m(a), wf7Var.n(a));
            int i2 = ave.m8;
            if (ave.d1(ave.u0(i2, wueVar))) {
                kpaVar.setTextColor(ave.z(a, ave.u0(i2, wueVar), f, ave.u0(ave.b8, wueVar), f));
            } else {
                kpaVar.setTextColor(f);
            }
            ts1Var.setTextColor(-1);
        } else {
            int i3 = ave.m8;
            if (pm.B(ave.u0(i3, wueVar)) > 0.8f) {
                cnVar3.k(Integer.valueOf(ave.u0(ave.h6, wueVar)));
            } else if (pm.B(ave.u0(i3, wueVar)) < 0.2f) {
                cnVar3.k(Integer.valueOf(ave.q1(0.5f, ave.u0(ave.u8, wueVar))));
            } else {
                cnVar3.k(Integer.valueOf(w98.H0(ave.u0(i3, wueVar))));
            }
            int i4 = ave.ii;
            cnVar2.k(Integer.valueOf(ave.u0(i4, wueVar)));
            cnVar.k(Integer.valueOf(ave.u0(i4, wueVar)));
            kpaVar.setTextColor(ave.u0(ave.v8, wueVar));
            ts1Var.setTextColor(ave.u0(ave.u8, wueVar));
        }
        this.I = (byte) 0;
        this.x.c(wf7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        cn cnVar = this.w;
        if (j == 0) {
            cnVar.g(null, z2);
        } else {
            cnVar.j(j, z2);
        }
        wue wueVar = this.a;
        boolean a = wueVar != null ? wueVar.a() : ave.I.o();
        wf7 wf7Var = this.H;
        if (wf7Var != null) {
            int i = wf7Var.a;
            if (i != 0) {
                cnVar.k(Integer.valueOf(i));
            } else {
                cnVar.k(Integer.valueOf(w98.H0(wf7Var.c(a))));
            }
        } else {
            int i2 = ave.m8;
            if (pm.B(ave.u0(i2, wueVar)) > 0.8f) {
                cnVar.k(Integer.valueOf(ave.u0(ave.h6, wueVar)));
            } else if (pm.B(ave.u0(i2, wueVar)) < 0.2f) {
                cnVar.k(Integer.valueOf(ave.q1(0.5f, ave.v0(null, ave.u8, false))));
            } else {
                cnVar.k(Integer.valueOf(w98.H0(ave.v0(null, i2, false))));
            }
        }
        wf7 wf7Var2 = this.H;
        cn cnVar2 = this.s;
        if (wf7Var2 != null) {
            cnVar2.k(Integer.valueOf(en2.f(0.5f, wf7Var2.e(1, wueVar), this.H.e(this.H.o(a) ? 4 : 2, wueVar))));
        } else {
            cnVar2.k(Integer.valueOf(ave.u0(ave.ii, wueVar)));
        }
        this.I = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight() - pm.M(82.0f);
        RectF rectF = this.J;
        rectF.set((getWidth() - pm.M(86.0f)) / 2.0f, getHeight() - pm.M(168.0f), (pm.M(86.0f) + getWidth()) / 2.0f, height);
        aua.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        int M = pm.M(this.n ? 18.0f : 54.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.o0(M);
        imageReceiver.i0(rectF);
        imageReceiver.g(canvas);
        float width = (rectF.width() / 2.0f) + pm.M(4.0f);
        float M2 = pm.M(this.n ? 22.0f : 58.0f);
        canvas.drawRoundRect(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        int j2;
        cn cnVar = this.s;
        cnVar.j(j, z2);
        cnVar.m(z, z2);
        wue wueVar = this.a;
        boolean a = wueVar != null ? wueVar.a() : ave.I.o();
        wf7 wf7Var = this.H;
        if (wf7Var != null) {
            int h = wf7Var.h(a);
            boolean o = this.H.o(a);
            wf7 wf7Var2 = this.H;
            if (o) {
                j2 = (a ? wf7Var2.h : wf7Var2.g)[4];
            } else {
                j2 = wf7Var2.j(a);
            }
            cnVar.k(Integer.valueOf(en2.f(0.5f, h, j2)));
        } else {
            cnVar.k(Integer.valueOf(ave.u0(ave.ii, wueVar)));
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

    @Override // tue
    public final void updateColors() {
        cn cnVar;
        cn cnVar2;
        ts1 ts1Var;
        kpa kpaVar;
        int j;
        cn cnVar3 = this.w;
        if (cnVar3 == null || (cnVar = this.s) == null || (cnVar2 = this.r) == null || (ts1Var = this.f) == null || (kpaVar = this.h) == null) {
            return;
        }
        wue wueVar = this.a;
        try {
            boolean a = wueVar != null ? wueVar.a() : ave.I.o();
            wf7 wf7Var = this.H;
            if (wf7Var != null) {
                int i = wf7Var.a;
                if (i != 0) {
                    cnVar3.k(Integer.valueOf(i));
                } else {
                    cnVar3.k(Integer.valueOf(w98.H0(wf7Var.c(a))));
                }
                cnVar2.k(Integer.valueOf(en2.f(0.25f, this.H.m(ave.I.o()), -1)));
                byte b = this.I;
                if (b == 1) {
                    int e = this.H.e(1, wueVar);
                    boolean o = this.H.o(a);
                    wf7 wf7Var2 = this.H;
                    cnVar.k(Integer.valueOf(en2.f(0.5f, e, o ? wf7Var2.e(4, wueVar) : wf7Var2.e(2, wueVar))));
                } else {
                    wf7 wf7Var3 = this.H;
                    if (b == 2) {
                        int h = wf7Var3.h(a);
                        boolean o2 = this.H.o(a);
                        wf7 wf7Var4 = this.H;
                        if (o2) {
                            j = (a ? wf7Var4.h : wf7Var4.g)[4];
                        } else {
                            j = wf7Var4.j(a);
                        }
                        cnVar.k(Integer.valueOf(en2.f(0.5f, h, j)));
                    } else {
                        cnVar.k(Integer.valueOf(en2.f(0.25f, wf7Var3.m(ave.I.o()), -1)));
                    }
                }
                int f = en2.f(0.5f, this.H.m(a), this.H.n(a));
                int i2 = ave.m8;
                if (ave.d1(ave.u0(i2, wueVar))) {
                    kpaVar.setTextColor(ave.z(a, ave.u0(i2, wueVar), f, ave.u0(ave.b8, wueVar), f));
                } else {
                    kpaVar.setTextColor(f);
                }
                ts1Var.setTextColor(-1);
            } else {
                int i3 = ave.m8;
                if (pm.B(ave.u0(i3, wueVar)) > 0.8f) {
                    cnVar3.k(Integer.valueOf(ave.u0(ave.h6, wueVar)));
                } else if (pm.B(ave.u0(i3, wueVar)) < 0.2f) {
                    cnVar3.k(Integer.valueOf(ave.q1(0.5f, ave.u0(ave.u8, wueVar))));
                } else {
                    cnVar3.k(Integer.valueOf(w98.H0(ave.u0(i3, wueVar))));
                }
                int i4 = ave.ii;
                cnVar.k(Integer.valueOf(ave.u0(i4, wueVar)));
                cnVar2.k(Integer.valueOf(ave.u0(i4, wueVar)));
                kpaVar.setTextColor(ave.u0(ave.v8, wueVar));
                ts1Var.setTextColor(ave.u0(ave.u8, wueVar));
            }
            invalidate();
        } catch (Exception e2) {
            qe4.g(e2, true);
        }
    }
}
