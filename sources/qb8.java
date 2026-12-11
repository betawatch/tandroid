// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public class qb8 extends FrameLayout implements bwb {
    public ai7 E;
    public byte F;
    public final RectF G;
    public final ewb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final zc0 e;
    public final ut1 f;
    public final kua h;
    public boolean n;
    public final nm r;
    public final nm s;
    public final nm w;
    public final afb x;
    public final fn y;

    public qb8(int i, long j, ewb ewbVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        zc0 zc0Var = new zc0((ewb) null);
        this.e = zc0Var;
        this.w = new nm(am.M(20.0f), 13, this, false);
        this.x = new afb(this);
        this.y = new fn(320L, this, r63.h);
        this.G = new RectF();
        this.b = i;
        this.a = ewbVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        ut1 ut1Var = new ut1((byte) 2, context, this);
        this.f = ut1Var;
        this.r = new nm(am.M(17.0f), ut1Var);
        this.s = new nm(am.M(24.0f), ut1Var);
        ut1Var.setLeftDrawableOutside(true);
        ut1Var.setRightDrawableOutside(true);
        ut1Var.setTextColor(-1);
        ut1Var.setTextSize(20);
        ut1Var.setTypeface(am.o());
        ut1Var.setWidthWrapContent(true);
        addView(ut1Var, b1f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        kua kuaVar = new kua(context);
        this.h = kuaVar;
        kuaVar.setTextSize(14);
        kuaVar.setTextColor(-2130706433);
        kuaVar.setGravity(1);
        addView(kuaVar, b1f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(am.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = li7.s1(i).M0(Long.valueOf(-j));
            r = M0 == null ? "" : M0.title;
            zc0Var.p(M0);
            imageReceiver.U(M0, zc0Var, null);
            c = fi3.c(M0);
            if (M0 != null) {
                j2 = fi3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = djc.h(i).f();
            r = rjc.r(f);
            zc0Var.q(f);
            imageReceiver.U(f, zc0Var, null);
            c = fi3.c(f);
            if (f != null) {
                j2 = fi3.f(f.emoji_status);
            }
        }
        try {
            r = ay3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = li7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = li7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = ve2.V(M02);
                kua kuaVar2 = this.h;
                int i2 = N0.participants_count;
                if (V) {
                    kuaVar2.l(jh6.H(',', "Subscribers", i2), false);
                } else {
                    kuaVar2.l(jh6.H(',', "Members", i2), false);
                }
            } else if (M02 == null || M02.participants_count <= 0) {
                boolean t0 = ve2.t0(M02);
                boolean V2 = ve2.V(M02);
                kua kuaVar3 = this.h;
                if (V2) {
                    kuaVar3.l(jh6.M0(t0 ? 2131752282 : 2131752293, null).toLowerCase(), false);
                } else {
                    kuaVar3.l(jh6.M0(t0 ? 2131748365 : 2131748368, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = ve2.V(M02);
                kua kuaVar4 = this.h;
                int i3 = M02.participants_count;
                if (V3) {
                    kuaVar4.l(jh6.H(',', "Subscribers", i3), false);
                } else {
                    kuaVar4.l(jh6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(jh6.M0(2131747484, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int w0;
        int w02;
        ewb ewbVar = this.a;
        if (i >= 14) {
            bi7 bi7Var = li7.s1(djc.t0).H3;
            ai7 d = bi7Var != null ? bi7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                w0 = jwb.w0(jwb.p8[zc0.e(f)], ewbVar);
                w02 = jwb.w0(jwb.q8[zc0.e(f)], ewbVar);
            } else {
                long j = i;
                w0 = jwb.w0(jwb.p8[zc0.d(j)], ewbVar);
                w02 = jwb.w0(jwb.q8[zc0.d(j)], ewbVar);
            }
        } else {
            long j2 = i;
            w0 = jwb.w0(jwb.p8[zc0.d(j2)], ewbVar);
            w02 = jwb.w0(jwb.q8[zc0.d(j2)], ewbVar);
        }
        this.e.h(w0, w02);
        invalidate();
    }

    @Override // bwb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(jwb.s8));
        hashSet.add(Integer.valueOf(jwb.A8));
        hashSet.add(Integer.valueOf(jwb.B8));
        hashSet.add(Integer.valueOf(jwb.n6));
        hashSet.add(Integer.valueOf(jwb.oi));
        hashSet.add(Integer.valueOf(jwb.h8));
    }

    public void b(int i, boolean z) {
        bi7 bi7Var = li7.s1(this.b).I3;
        c(bi7Var == null ? null : bi7Var.d(i), z);
    }

    public final void c(ai7 ai7Var, boolean z) {
        this.E = ai7Var;
        ewb ewbVar = this.a;
        boolean b = ewbVar != null ? ewbVar.b() : jwb.I.o();
        ut1 ut1Var = this.f;
        kua kuaVar = this.h;
        nm nmVar = this.r;
        nm nmVar2 = this.s;
        nm nmVar3 = this.w;
        if (ai7Var != null) {
            int i = ai7Var.a;
            if (i != 0) {
                nmVar3.k(Integer.valueOf(i));
            } else {
                nmVar3.k(Integer.valueOf(sb8.A0(ai7Var.c(b))));
            }
            nmVar2.k(Integer.valueOf(vo2.f(0.25f, ai7Var.m(jwb.I.o()), -1)));
            nmVar.k(Integer.valueOf(vo2.f(0.25f, ai7Var.m(jwb.I.o()), -1)));
            int f = vo2.f(0.5f, ai7Var.m(b), ai7Var.n(b));
            int i2 = jwb.s8;
            if (jwb.e1(jwb.w0(i2, ewbVar))) {
                kuaVar.setTextColor(jwb.C(b, jwb.w0(i2, ewbVar), f, jwb.w0(jwb.h8, ewbVar), f));
            } else {
                kuaVar.setTextColor(f);
            }
            ut1Var.setTextColor(-1);
        } else {
            int i3 = jwb.s8;
            if (am.B(jwb.w0(i3, ewbVar)) > 0.8f) {
                nmVar3.k(Integer.valueOf(jwb.w0(jwb.n6, ewbVar)));
            } else if (am.B(jwb.w0(i3, ewbVar)) < 0.2f) {
                nmVar3.k(Integer.valueOf(jwb.r1(0.5f, jwb.w0(jwb.A8, ewbVar))));
            } else {
                nmVar3.k(Integer.valueOf(sb8.A0(jwb.w0(i3, ewbVar))));
            }
            int i4 = jwb.oi;
            nmVar2.k(Integer.valueOf(jwb.w0(i4, ewbVar)));
            nmVar.k(Integer.valueOf(jwb.w0(i4, ewbVar)));
            kuaVar.setTextColor(jwb.w0(jwb.B8, ewbVar));
            ut1Var.setTextColor(jwb.w0(jwb.A8, ewbVar));
        }
        this.F = (byte) 0;
        this.x.c(ai7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        nm nmVar = this.w;
        if (j == 0) {
            nmVar.g(null, z2);
        } else {
            nmVar.j(j, z2);
        }
        ewb ewbVar = this.a;
        boolean b = ewbVar != null ? ewbVar.b() : jwb.I.o();
        ai7 ai7Var = this.E;
        if (ai7Var != null) {
            int i = ai7Var.a;
            if (i != 0) {
                nmVar.k(Integer.valueOf(i));
            } else {
                nmVar.k(Integer.valueOf(sb8.A0(ai7Var.c(b))));
            }
        } else {
            int i2 = jwb.s8;
            if (am.B(jwb.w0(i2, ewbVar)) > 0.8f) {
                nmVar.k(Integer.valueOf(jwb.w0(jwb.n6, ewbVar)));
            } else if (am.B(jwb.w0(i2, ewbVar)) < 0.2f) {
                nmVar.k(Integer.valueOf(jwb.r1(0.5f, jwb.x0(null, jwb.A8, false))));
            } else {
                nmVar.k(Integer.valueOf(sb8.A0(jwb.x0(null, i2, false))));
            }
        }
        ai7 ai7Var2 = this.E;
        nm nmVar2 = this.s;
        if (ai7Var2 != null) {
            nmVar2.k(Integer.valueOf(vo2.f(0.5f, ai7Var2.e(1, ewbVar), this.E.e(this.E.o(b) ? 4 : 2, ewbVar))));
        } else {
            nmVar2.k(Integer.valueOf(jwb.w0(jwb.oi, ewbVar)));
        }
        this.F = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight() - am.M(82.0f);
        RectF rectF = this.G;
        rectF.set((getWidth() - am.M(86.0f)) / 2.0f, getHeight() - am.M(168.0f), (am.M(86.0f) + getWidth()) / 2.0f, height);
        bza.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        int M = am.M(this.n ? 18.0f : 54.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width = (rectF.width() / 2.0f) + am.M(4.0f);
        float M2 = am.M(this.n ? 22.0f : 58.0f);
        canvas.drawRoundRect(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        int j2;
        nm nmVar = this.s;
        nmVar.j(j, z2);
        nmVar.m(z, z2);
        ewb ewbVar = this.a;
        boolean b = ewbVar != null ? ewbVar.b() : jwb.I.o();
        ai7 ai7Var = this.E;
        if (ai7Var != null) {
            int h = ai7Var.h(b);
            boolean o = this.E.o(b);
            ai7 ai7Var2 = this.E;
            if (o) {
                j2 = (b ? ai7Var2.h : ai7Var2.g)[4];
            } else {
                j2 = ai7Var2.j(b);
            }
            nmVar.k(Integer.valueOf(vo2.f(0.5f, h, j2)));
        } else {
            nmVar.k(Integer.valueOf(jwb.w0(jwb.oi, ewbVar)));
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

    @Override // bwb
    public final void updateColors() {
        nm nmVar;
        nm nmVar2;
        ut1 ut1Var;
        kua kuaVar;
        int j;
        nm nmVar3 = this.w;
        if (nmVar3 == null || (nmVar = this.s) == null || (nmVar2 = this.r) == null || (ut1Var = this.f) == null || (kuaVar = this.h) == null) {
            return;
        }
        ewb ewbVar = this.a;
        try {
            boolean b = ewbVar != null ? ewbVar.b() : jwb.I.o();
            ai7 ai7Var = this.E;
            if (ai7Var != null) {
                int i = ai7Var.a;
                if (i != 0) {
                    nmVar3.k(Integer.valueOf(i));
                } else {
                    nmVar3.k(Integer.valueOf(sb8.A0(ai7Var.c(b))));
                }
                nmVar2.k(Integer.valueOf(vo2.f(0.25f, this.E.m(jwb.I.o()), -1)));
                byte b2 = this.F;
                if (b2 == 1) {
                    int e = this.E.e(1, ewbVar);
                    boolean o = this.E.o(b);
                    ai7 ai7Var2 = this.E;
                    nmVar.k(Integer.valueOf(vo2.f(0.5f, e, o ? ai7Var2.e(4, ewbVar) : ai7Var2.e(2, ewbVar))));
                } else {
                    ai7 ai7Var3 = this.E;
                    if (b2 == 2) {
                        int h = ai7Var3.h(b);
                        boolean o2 = this.E.o(b);
                        ai7 ai7Var4 = this.E;
                        if (o2) {
                            j = (b ? ai7Var4.h : ai7Var4.g)[4];
                        } else {
                            j = ai7Var4.j(b);
                        }
                        nmVar.k(Integer.valueOf(vo2.f(0.5f, h, j)));
                    } else {
                        nmVar.k(Integer.valueOf(vo2.f(0.25f, ai7Var3.m(jwb.I.o()), -1)));
                    }
                }
                int f = vo2.f(0.5f, this.E.m(b), this.E.n(b));
                int i2 = jwb.s8;
                if (jwb.e1(jwb.w0(i2, ewbVar))) {
                    kuaVar.setTextColor(jwb.C(b, jwb.w0(i2, ewbVar), f, jwb.w0(jwb.h8, ewbVar), f));
                } else {
                    kuaVar.setTextColor(f);
                }
                ut1Var.setTextColor(-1);
            } else {
                int i3 = jwb.s8;
                if (am.B(jwb.w0(i3, ewbVar)) > 0.8f) {
                    nmVar3.k(Integer.valueOf(jwb.w0(jwb.n6, ewbVar)));
                } else if (am.B(jwb.w0(i3, ewbVar)) < 0.2f) {
                    nmVar3.k(Integer.valueOf(jwb.r1(0.5f, jwb.w0(jwb.A8, ewbVar))));
                } else {
                    nmVar3.k(Integer.valueOf(sb8.A0(jwb.w0(i3, ewbVar))));
                }
                int i4 = jwb.oi;
                nmVar.k(Integer.valueOf(jwb.w0(i4, ewbVar)));
                nmVar2.k(Integer.valueOf(jwb.w0(i4, ewbVar)));
                kuaVar.setTextColor(jwb.w0(jwb.B8, ewbVar));
                ut1Var.setTextColor(jwb.w0(jwb.A8, ewbVar));
            }
            invalidate();
        } catch (Exception e2) {
            lf4.g(e2, true);
        }
    }
}
