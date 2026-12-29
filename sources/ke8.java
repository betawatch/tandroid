// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public class ke8 extends FrameLayout implements rle {
    public ck7 H;
    public byte I;
    public final RectF J;
    public final ule a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final sd0 e;
    public final rt1 f;
    public final bwa h;
    public boolean n;
    public final an r;
    public final an s;
    public final an w;
    public final kgb x;
    public final sn y;

    public ke8(int i, long j, ule uleVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        sd0 sd0Var = new sd0((ule) null);
        this.e = sd0Var;
        this.w = new an(nm.M(20.0f), 13, this, false);
        this.x = new kgb(this);
        this.y = new sn(320L, this, i63.h);
        this.J = new RectF();
        this.b = i;
        this.a = uleVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        rt1 rt1Var = new rt1((byte) 2, context, this);
        this.f = rt1Var;
        this.r = new an(nm.M(17.0f), rt1Var);
        this.s = new an(nm.M(24.0f), rt1Var);
        rt1Var.setLeftDrawableOutside(true);
        rt1Var.setRightDrawableOutside(true);
        rt1Var.setTextColor(-1);
        rt1Var.setTextSize(20);
        rt1Var.setTypeface(nm.o());
        rt1Var.setWidthWrapContent(true);
        addView(rt1Var, euh.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        bwa bwaVar = new bwa(context);
        this.h = bwaVar;
        bwaVar.setTextSize(14);
        bwaVar.setTextColor(-2130706433);
        bwaVar.setGravity(1);
        addView(bwaVar, euh.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.o0(nm.M(96.0f));
        if (z) {
            bxb O0 = mk7.w1(i).O0(Long.valueOf(-j));
            r = O0 == null ? "" : O0.title;
            sd0Var.o(O0);
            imageReceiver.S(O0, sd0Var, null);
            c = gj3.c(O0);
            if (O0 != null) {
                j2 = gj3.f(O0.emoji_status);
            }
        } else {
            k2d f = t9f.h(i).f();
            r = faf.r(f);
            sd0Var.p(f);
            imageReceiver.S(f, sd0Var, null);
            c = gj3.c(f);
            if (f != null) {
                j2 = gj3.f(f.emoji_status);
            }
        }
        try {
            r = oz3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            bxb O02 = mk7.w1(i).O0(Long.valueOf(j3));
            dxb P0 = mk7.w1(i).P0(j3);
            if (P0 != null && P0.participants_count > 0) {
                boolean V = qe2.V(O02);
                bwa bwaVar2 = this.h;
                int i2 = P0.participants_count;
                if (V) {
                    bwaVar2.l(fj6.H(',', "Subscribers", i2), false);
                } else {
                    bwaVar2.l(fj6.H(',', "Members", i2), false);
                }
            } else if (O02 == null || O02.participants_count <= 0) {
                boolean t0 = qe2.t0(O02);
                boolean V2 = qe2.V(O02);
                bwa bwaVar3 = this.h;
                if (V2) {
                    bwaVar3.l(fj6.M0(t0 ? 2131752247 : 2131752258, null).toLowerCase(), false);
                } else {
                    bwaVar3.l(fj6.M0(t0 ? 2131748244 : 2131748247, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = qe2.V(O02);
                bwa bwaVar4 = this.h;
                int i3 = O02.participants_count;
                if (V3) {
                    bwaVar4.l(fj6.H(',', "Subscribers", i3), false);
                } else {
                    bwaVar4.l(fj6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(fj6.M0(2131747358, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        ule uleVar = this.a;
        if (i >= 14) {
            l01 l01Var = mk7.w1(t9f.w0).K3;
            ck7 g = l01Var != null ? l01Var.g(i) : null;
            if (g != null) {
                int f = g.f();
                u0 = yle.u0(yle.j8[sd0.e(f)], uleVar);
                u02 = yle.u0(yle.k8[sd0.e(f)], uleVar);
            } else {
                long j = i;
                u0 = yle.u0(yle.j8[sd0.d(j)], uleVar);
                u02 = yle.u0(yle.k8[sd0.d(j)], uleVar);
            }
        } else {
            long j2 = i;
            u0 = yle.u0(yle.j8[sd0.d(j2)], uleVar);
            u02 = yle.u0(yle.k8[sd0.d(j2)], uleVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override // rle
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(yle.m8));
        hashSet.add(Integer.valueOf(yle.u8));
        hashSet.add(Integer.valueOf(yle.v8));
        hashSet.add(Integer.valueOf(yle.h6));
        hashSet.add(Integer.valueOf(yle.ii));
        hashSet.add(Integer.valueOf(yle.b8));
    }

    public void b(int i, boolean z) {
        l01 l01Var = mk7.w1(this.b).L3;
        c(l01Var == null ? null : l01Var.g(i), z);
    }

    public final void c(ck7 ck7Var, boolean z) {
        this.H = ck7Var;
        ule uleVar = this.a;
        boolean a = uleVar != null ? uleVar.a() : yle.I.o();
        rt1 rt1Var = this.f;
        bwa bwaVar = this.h;
        an anVar = this.r;
        an anVar2 = this.s;
        an anVar3 = this.w;
        if (ck7Var != null) {
            int i = ck7Var.a;
            if (i != 0) {
                anVar3.k(Integer.valueOf(i));
            } else {
                anVar3.k(Integer.valueOf(ne8.H0(ck7Var.c(a))));
            }
            anVar2.k(Integer.valueOf(so2.f(0.25f, ck7Var.m(yle.I.o()), -1)));
            anVar.k(Integer.valueOf(so2.f(0.25f, ck7Var.m(yle.I.o()), -1)));
            int f = so2.f(0.5f, ck7Var.m(a), ck7Var.n(a));
            int i2 = yle.m8;
            if (yle.d1(yle.u0(i2, uleVar))) {
                bwaVar.setTextColor(yle.z(a, yle.u0(i2, uleVar), f, yle.u0(yle.b8, uleVar), f));
            } else {
                bwaVar.setTextColor(f);
            }
            rt1Var.setTextColor(-1);
        } else {
            int i3 = yle.m8;
            if (nm.B(yle.u0(i3, uleVar)) > 0.8f) {
                anVar3.k(Integer.valueOf(yle.u0(yle.h6, uleVar)));
            } else if (nm.B(yle.u0(i3, uleVar)) < 0.2f) {
                anVar3.k(Integer.valueOf(yle.q1(0.5f, yle.u0(yle.u8, uleVar))));
            } else {
                anVar3.k(Integer.valueOf(ne8.H0(yle.u0(i3, uleVar))));
            }
            int i4 = yle.ii;
            anVar2.k(Integer.valueOf(yle.u0(i4, uleVar)));
            anVar.k(Integer.valueOf(yle.u0(i4, uleVar)));
            bwaVar.setTextColor(yle.u0(yle.v8, uleVar));
            rt1Var.setTextColor(yle.u0(yle.u8, uleVar));
        }
        this.I = (byte) 0;
        this.x.c(ck7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        an anVar = this.w;
        if (j == 0) {
            anVar.g(null, z2);
        } else {
            anVar.j(j, z2);
        }
        ule uleVar = this.a;
        boolean a = uleVar != null ? uleVar.a() : yle.I.o();
        ck7 ck7Var = this.H;
        if (ck7Var != null) {
            int i = ck7Var.a;
            if (i != 0) {
                anVar.k(Integer.valueOf(i));
            } else {
                anVar.k(Integer.valueOf(ne8.H0(ck7Var.c(a))));
            }
        } else {
            int i2 = yle.m8;
            if (nm.B(yle.u0(i2, uleVar)) > 0.8f) {
                anVar.k(Integer.valueOf(yle.u0(yle.h6, uleVar)));
            } else if (nm.B(yle.u0(i2, uleVar)) < 0.2f) {
                anVar.k(Integer.valueOf(yle.q1(0.5f, yle.v0(null, yle.u8, false))));
            } else {
                anVar.k(Integer.valueOf(ne8.H0(yle.v0(null, i2, false))));
            }
        }
        ck7 ck7Var2 = this.H;
        an anVar2 = this.s;
        if (ck7Var2 != null) {
            anVar2.k(Integer.valueOf(so2.f(0.5f, ck7Var2.e(1, uleVar), this.H.e(this.H.o(a) ? 4 : 2, uleVar))));
        } else {
            anVar2.k(Integer.valueOf(yle.u0(yle.ii, uleVar)));
        }
        this.I = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight() - nm.M(82.0f);
        RectF rectF = this.J;
        rectF.set((getWidth() - nm.M(86.0f)) / 2.0f, getHeight() - nm.M(168.0f), (nm.M(86.0f) + getWidth()) / 2.0f, height);
        s0b.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        int M = nm.M(this.n ? 18.0f : 54.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.o0(M);
        imageReceiver.i0(rectF);
        imageReceiver.g(canvas);
        float width = (rectF.width() / 2.0f) + nm.M(4.0f);
        float M2 = nm.M(this.n ? 22.0f : 58.0f);
        canvas.drawRoundRect(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        int j2;
        an anVar = this.s;
        anVar.j(j, z2);
        anVar.m(z, z2);
        ule uleVar = this.a;
        boolean a = uleVar != null ? uleVar.a() : yle.I.o();
        ck7 ck7Var = this.H;
        if (ck7Var != null) {
            int h = ck7Var.h(a);
            boolean o = this.H.o(a);
            ck7 ck7Var2 = this.H;
            if (o) {
                j2 = (a ? ck7Var2.h : ck7Var2.g)[4];
            } else {
                j2 = ck7Var2.j(a);
            }
            anVar.k(Integer.valueOf(so2.f(0.5f, h, j2)));
        } else {
            anVar.k(Integer.valueOf(yle.u0(yle.ii, uleVar)));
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

    @Override // rle
    public final void updateColors() {
        an anVar;
        an anVar2;
        rt1 rt1Var;
        bwa bwaVar;
        int j;
        an anVar3 = this.w;
        if (anVar3 == null || (anVar = this.s) == null || (anVar2 = this.r) == null || (rt1Var = this.f) == null || (bwaVar = this.h) == null) {
            return;
        }
        ule uleVar = this.a;
        try {
            boolean a = uleVar != null ? uleVar.a() : yle.I.o();
            ck7 ck7Var = this.H;
            if (ck7Var != null) {
                int i = ck7Var.a;
                if (i != 0) {
                    anVar3.k(Integer.valueOf(i));
                } else {
                    anVar3.k(Integer.valueOf(ne8.H0(ck7Var.c(a))));
                }
                anVar2.k(Integer.valueOf(so2.f(0.25f, this.H.m(yle.I.o()), -1)));
                byte b = this.I;
                if (b == 1) {
                    int e = this.H.e(1, uleVar);
                    boolean o = this.H.o(a);
                    ck7 ck7Var2 = this.H;
                    anVar.k(Integer.valueOf(so2.f(0.5f, e, o ? ck7Var2.e(4, uleVar) : ck7Var2.e(2, uleVar))));
                } else {
                    ck7 ck7Var3 = this.H;
                    if (b == 2) {
                        int h = ck7Var3.h(a);
                        boolean o2 = this.H.o(a);
                        ck7 ck7Var4 = this.H;
                        if (o2) {
                            j = (a ? ck7Var4.h : ck7Var4.g)[4];
                        } else {
                            j = ck7Var4.j(a);
                        }
                        anVar.k(Integer.valueOf(so2.f(0.5f, h, j)));
                    } else {
                        anVar.k(Integer.valueOf(so2.f(0.25f, ck7Var3.m(yle.I.o()), -1)));
                    }
                }
                int f = so2.f(0.5f, this.H.m(a), this.H.n(a));
                int i2 = yle.m8;
                if (yle.d1(yle.u0(i2, uleVar))) {
                    bwaVar.setTextColor(yle.z(a, yle.u0(i2, uleVar), f, yle.u0(yle.b8, uleVar), f));
                } else {
                    bwaVar.setTextColor(f);
                }
                rt1Var.setTextColor(-1);
            } else {
                int i3 = yle.m8;
                if (nm.B(yle.u0(i3, uleVar)) > 0.8f) {
                    anVar3.k(Integer.valueOf(yle.u0(yle.h6, uleVar)));
                } else if (nm.B(yle.u0(i3, uleVar)) < 0.2f) {
                    anVar3.k(Integer.valueOf(yle.q1(0.5f, yle.u0(yle.u8, uleVar))));
                } else {
                    anVar3.k(Integer.valueOf(ne8.H0(yle.u0(i3, uleVar))));
                }
                int i4 = yle.ii;
                anVar.k(Integer.valueOf(yle.u0(i4, uleVar)));
                anVar2.k(Integer.valueOf(yle.u0(i4, uleVar)));
                bwaVar.setTextColor(yle.u0(yle.v8, uleVar));
                rt1Var.setTextColor(yle.u0(yle.u8, uleVar));
            }
            invalidate();
        } catch (Exception e2) {
            ug4.g(e2, true);
        }
    }
}
