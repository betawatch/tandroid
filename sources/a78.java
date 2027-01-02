// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public class a78 extends FrameLayout implements xue {
    public hd7 H;
    public byte I;
    public final RectF J;
    public final ave a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final md0 e;
    public final ks1 f;
    public final nka h;
    public boolean n;
    public final cn r;
    public final cn s;
    public final cn w;
    public final b4b x;
    public final un y;

    public a78(int i, long j, ave aveVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        md0 md0Var = new md0((ave) null);
        this.e = md0Var;
        this.w = new cn(pm.M(20.0f), 13, this, false);
        this.x = new b4b(this);
        this.y = new un(320L, this, q33.h);
        this.J = new RectF();
        this.b = i;
        this.a = aveVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        ks1 ks1Var = new ks1((byte) 2, context, this);
        this.f = ks1Var;
        this.r = new cn(pm.M(17.0f), ks1Var);
        this.s = new cn(pm.M(24.0f), ks1Var);
        ks1Var.setLeftDrawableOutside(true);
        ks1Var.setRightDrawableOutside(true);
        ks1Var.setTextColor(-1);
        ks1Var.setTextSize(20);
        ks1Var.setTypeface(pm.o());
        ks1Var.setWidthWrapContent(true);
        addView(ks1Var, f2i.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        nka nkaVar = new nka(context);
        this.h = nkaVar;
        nkaVar.setTextSize(14);
        nkaVar.setTextColor(-2130706433);
        nkaVar.setGravity(1);
        addView(nkaVar, f2i.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.o0(pm.M(96.0f));
        if (z) {
            jlb O0 = rd7.w1(i).O0(Long.valueOf(-j));
            r = O0 == null ? "" : O0.title;
            md0Var.o(O0);
            imageReceiver.S(O0, md0Var, null);
            c = pth.c(O0);
            if (O0 != null) {
                j2 = pth.f(O0.emoji_status);
            }
        } else {
            w8d f = yhf.h(i).f();
            r = hif.r(f);
            md0Var.p(f);
            imageReceiver.S(f, md0Var, null);
            c = pth.c(f);
            if (f != null) {
                j2 = pth.f(f.emoji_status);
            }
        }
        try {
            r = lw3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            jlb O02 = rd7.w1(i).O0(Long.valueOf(j3));
            nlb P0 = rd7.w1(i).P0(j3);
            if (P0 != null && P0.participants_count > 0) {
                boolean V = lc2.V(O02);
                nka nkaVar2 = this.h;
                int i2 = P0.participants_count;
                if (V) {
                    nkaVar2.l(md6.H(',', "Subscribers", i2), false);
                } else {
                    nkaVar2.l(md6.H(',', "Members", i2), false);
                }
            } else if (O02 == null || O02.participants_count <= 0) {
                boolean t0 = lc2.t0(O02);
                boolean V2 = lc2.V(O02);
                nka nkaVar3 = this.h;
                if (V2) {
                    nkaVar3.l(md6.M0(t0 ? 2131752247 : 2131752258, null).toLowerCase(), false);
                } else {
                    nkaVar3.l(md6.M0(t0 ? 2131748244 : 2131748247, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = lc2.V(O02);
                nka nkaVar4 = this.h;
                int i3 = O02.participants_count;
                if (V3) {
                    nkaVar4.l(md6.H(',', "Subscribers", i3), false);
                } else {
                    nkaVar4.l(md6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(md6.M0(2131747358, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int u0;
        int u02;
        ave aveVar = this.a;
        if (i >= 14) {
            vz0 vz0Var = rd7.w1(yhf.w0).K3;
            hd7 g = vz0Var != null ? vz0Var.g(i) : null;
            if (g != null) {
                int f = g.f();
                u0 = eve.u0(eve.j8[md0.e(f)], aveVar);
                u02 = eve.u0(eve.k8[md0.e(f)], aveVar);
            } else {
                long j = i;
                u0 = eve.u0(eve.j8[md0.d(j)], aveVar);
                u02 = eve.u0(eve.k8[md0.d(j)], aveVar);
            }
        } else {
            long j2 = i;
            u0 = eve.u0(eve.j8[md0.d(j2)], aveVar);
            u02 = eve.u0(eve.k8[md0.d(j2)], aveVar);
        }
        this.e.h(u0, u02);
        invalidate();
    }

    @Override // xue
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(eve.m8));
        hashSet.add(Integer.valueOf(eve.u8));
        hashSet.add(Integer.valueOf(eve.v8));
        hashSet.add(Integer.valueOf(eve.h6));
        hashSet.add(Integer.valueOf(eve.ii));
        hashSet.add(Integer.valueOf(eve.b8));
    }

    public void b(int i, boolean z) {
        vz0 vz0Var = rd7.w1(this.b).L3;
        c(vz0Var == null ? null : vz0Var.g(i), z);
    }

    public final void c(hd7 hd7Var, boolean z) {
        this.H = hd7Var;
        ave aveVar = this.a;
        boolean a = aveVar != null ? aveVar.a() : eve.I.o();
        ks1 ks1Var = this.f;
        nka nkaVar = this.h;
        cn cnVar = this.r;
        cn cnVar2 = this.s;
        cn cnVar3 = this.w;
        if (hd7Var != null) {
            int i = hd7Var.a;
            if (i != 0) {
                cnVar3.k(Integer.valueOf(i));
            } else {
                cnVar3.k(Integer.valueOf(d78.H0(hd7Var.c(a))));
            }
            cnVar2.k(Integer.valueOf(im2.f(0.25f, hd7Var.m(eve.I.o()), -1)));
            cnVar.k(Integer.valueOf(im2.f(0.25f, hd7Var.m(eve.I.o()), -1)));
            int f = im2.f(0.5f, hd7Var.m(a), hd7Var.n(a));
            int i2 = eve.m8;
            if (eve.d1(eve.u0(i2, aveVar))) {
                nkaVar.setTextColor(eve.z(a, eve.u0(i2, aveVar), f, eve.u0(eve.b8, aveVar), f));
            } else {
                nkaVar.setTextColor(f);
            }
            ks1Var.setTextColor(-1);
        } else {
            int i3 = eve.m8;
            if (pm.B(eve.u0(i3, aveVar)) > 0.8f) {
                cnVar3.k(Integer.valueOf(eve.u0(eve.h6, aveVar)));
            } else if (pm.B(eve.u0(i3, aveVar)) < 0.2f) {
                cnVar3.k(Integer.valueOf(eve.q1(0.5f, eve.u0(eve.u8, aveVar))));
            } else {
                cnVar3.k(Integer.valueOf(d78.H0(eve.u0(i3, aveVar))));
            }
            int i4 = eve.ii;
            cnVar2.k(Integer.valueOf(eve.u0(i4, aveVar)));
            cnVar.k(Integer.valueOf(eve.u0(i4, aveVar)));
            nkaVar.setTextColor(eve.u0(eve.v8, aveVar));
            ks1Var.setTextColor(eve.u0(eve.u8, aveVar));
        }
        this.I = (byte) 0;
        this.x.c(hd7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        cn cnVar = this.w;
        if (j == 0) {
            cnVar.i(null, z2);
        } else {
            cnVar.j(j, z2);
        }
        ave aveVar = this.a;
        boolean a = aveVar != null ? aveVar.a() : eve.I.o();
        hd7 hd7Var = this.H;
        if (hd7Var != null) {
            int i = hd7Var.a;
            if (i != 0) {
                cnVar.k(Integer.valueOf(i));
            } else {
                cnVar.k(Integer.valueOf(d78.H0(hd7Var.c(a))));
            }
        } else {
            int i2 = eve.m8;
            if (pm.B(eve.u0(i2, aveVar)) > 0.8f) {
                cnVar.k(Integer.valueOf(eve.u0(eve.h6, aveVar)));
            } else if (pm.B(eve.u0(i2, aveVar)) < 0.2f) {
                cnVar.k(Integer.valueOf(eve.q1(0.5f, eve.v0(null, eve.u8, false))));
            } else {
                cnVar.k(Integer.valueOf(d78.H0(eve.v0(null, i2, false))));
            }
        }
        hd7 hd7Var2 = this.H;
        cn cnVar2 = this.s;
        if (hd7Var2 != null) {
            cnVar2.k(Integer.valueOf(im2.f(0.5f, hd7Var2.e(1, aveVar), this.H.e(this.H.o(a) ? 4 : 2, aveVar))));
        } else {
            cnVar2.k(Integer.valueOf(eve.u0(eve.ii, aveVar)));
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
        epa.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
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
        ave aveVar = this.a;
        boolean a = aveVar != null ? aveVar.a() : eve.I.o();
        hd7 hd7Var = this.H;
        if (hd7Var != null) {
            int h = hd7Var.h(a);
            boolean o = this.H.o(a);
            hd7 hd7Var2 = this.H;
            if (o) {
                j2 = (a ? hd7Var2.h : hd7Var2.g)[4];
            } else {
                j2 = hd7Var2.j(a);
            }
            cnVar.k(Integer.valueOf(im2.f(0.5f, h, j2)));
        } else {
            cnVar.k(Integer.valueOf(eve.u0(eve.ii, aveVar)));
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

    @Override // xue
    public final void updateColors() {
        cn cnVar;
        cn cnVar2;
        ks1 ks1Var;
        nka nkaVar;
        int j;
        cn cnVar3 = this.w;
        if (cnVar3 == null || (cnVar = this.s) == null || (cnVar2 = this.r) == null || (ks1Var = this.f) == null || (nkaVar = this.h) == null) {
            return;
        }
        ave aveVar = this.a;
        try {
            boolean a = aveVar != null ? aveVar.a() : eve.I.o();
            hd7 hd7Var = this.H;
            if (hd7Var != null) {
                int i = hd7Var.a;
                if (i != 0) {
                    cnVar3.k(Integer.valueOf(i));
                } else {
                    cnVar3.k(Integer.valueOf(d78.H0(hd7Var.c(a))));
                }
                cnVar2.k(Integer.valueOf(im2.f(0.25f, this.H.m(eve.I.o()), -1)));
                byte b = this.I;
                if (b == 1) {
                    int e = this.H.e(1, aveVar);
                    boolean o = this.H.o(a);
                    hd7 hd7Var2 = this.H;
                    cnVar.k(Integer.valueOf(im2.f(0.5f, e, o ? hd7Var2.e(4, aveVar) : hd7Var2.e(2, aveVar))));
                } else {
                    hd7 hd7Var3 = this.H;
                    if (b == 2) {
                        int h = hd7Var3.h(a);
                        boolean o2 = this.H.o(a);
                        hd7 hd7Var4 = this.H;
                        if (o2) {
                            j = (a ? hd7Var4.h : hd7Var4.g)[4];
                        } else {
                            j = hd7Var4.j(a);
                        }
                        cnVar.k(Integer.valueOf(im2.f(0.5f, h, j)));
                    } else {
                        cnVar.k(Integer.valueOf(im2.f(0.25f, hd7Var3.m(eve.I.o()), -1)));
                    }
                }
                int f = im2.f(0.5f, this.H.m(a), this.H.n(a));
                int i2 = eve.m8;
                if (eve.d1(eve.u0(i2, aveVar))) {
                    nkaVar.setTextColor(eve.z(a, eve.u0(i2, aveVar), f, eve.u0(eve.b8, aveVar), f));
                } else {
                    nkaVar.setTextColor(f);
                }
                ks1Var.setTextColor(-1);
            } else {
                int i3 = eve.m8;
                if (pm.B(eve.u0(i3, aveVar)) > 0.8f) {
                    cnVar3.k(Integer.valueOf(eve.u0(eve.h6, aveVar)));
                } else if (pm.B(eve.u0(i3, aveVar)) < 0.2f) {
                    cnVar3.k(Integer.valueOf(eve.q1(0.5f, eve.u0(eve.u8, aveVar))));
                } else {
                    cnVar3.k(Integer.valueOf(d78.H0(eve.u0(i3, aveVar))));
                }
                int i4 = eve.ii;
                cnVar.k(Integer.valueOf(eve.u0(i4, aveVar)));
                cnVar2.k(Integer.valueOf(eve.u0(i4, aveVar)));
                nkaVar.setTextColor(eve.u0(eve.v8, aveVar));
                ks1Var.setTextColor(eve.u0(eve.u8, aveVar));
            }
            invalidate();
        } catch (Exception e2) {
            xc4.g(e2, true);
        }
    }
}
