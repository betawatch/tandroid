// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public class p88 extends FrameLayout implements xsb {
    public vf7 E;
    public byte F;
    public final RectF G;
    public final atb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final bc0 e;
    public final bt1 f;
    public final era h;
    public boolean n;
    public final tl r;
    public final tl s;
    public final tl w;
    public final tbb x;
    public final lm y;

    public p88(int i, long j, atb atbVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        bc0 bc0Var = new bc0((atb) null);
        this.e = bc0Var;
        this.w = new tl(gl.M(20.0f), 13, this, false);
        this.x = new tbb(this);
        this.y = new lm(320L, this, q53.h);
        this.G = new RectF();
        this.b = i;
        this.a = atbVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        bt1 bt1Var = new bt1((byte) 2, context, this);
        this.f = bt1Var;
        this.r = new tl(gl.M(17.0f), bt1Var);
        this.s = new tl(gl.M(24.0f), bt1Var);
        bt1Var.setLeftDrawableOutside(true);
        bt1Var.setRightDrawableOutside(true);
        bt1Var.setTextColor(-1);
        bt1Var.setTextSize(20);
        bt1Var.setTypeface(gl.o());
        bt1Var.setWidthWrapContent(true);
        addView(bt1Var, vxe.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        era eraVar = new era(context);
        this.h = eraVar;
        eraVar.setTextSize(14);
        eraVar.setTextColor(-2130706433);
        eraVar.setGravity(1);
        addView(eraVar, vxe.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(gl.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = fg7.s1(i).M0(Long.valueOf(-j));
            r = M0 == null ? "" : M0.title;
            bc0Var.p(M0);
            imageReceiver.U(M0, bc0Var, null);
            c = bh3.c(M0);
            if (M0 != null) {
                j2 = bh3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = dgc.h(i).f();
            r = rgc.r(f);
            bc0Var.q(f);
            imageReceiver.U(f, bc0Var, null);
            c = bh3.c(f);
            if (f != null) {
                j2 = bh3.f(f.emoji_status);
            }
        }
        try {
            r = yw3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = fg7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = fg7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = ae2.V(M02);
                era eraVar2 = this.h;
                int i2 = N0.participants_count;
                if (V) {
                    eraVar2.l(ue6.H(',', "Subscribers", i2), false);
                } else {
                    eraVar2.l(ue6.H(',', "Members", i2), false);
                }
            } else if (M02 == null || M02.participants_count <= 0) {
                boolean t0 = ae2.t0(M02);
                boolean V2 = ae2.V(M02);
                era eraVar3 = this.h;
                if (V2) {
                    eraVar3.l(ue6.M0(t0 ? 2131752280 : 2131752291, null).toLowerCase(), false);
                } else {
                    eraVar3.l(ue6.M0(t0 ? 2131748381 : 2131748384, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = ae2.V(M02);
                era eraVar4 = this.h;
                int i3 = M02.participants_count;
                if (V3) {
                    eraVar4.l(ue6.H(',', "Subscribers", i3), false);
                } else {
                    eraVar4.l(ue6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(ue6.M0(2131747540, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int v0;
        int v02;
        atb atbVar = this.a;
        if (i >= 14) {
            wf7 wf7Var = fg7.s1(dgc.t0).F3;
            vf7 d = wf7Var != null ? wf7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                v0 = etb.v0(etb.p8[bc0.e(f)], atbVar);
                v02 = etb.v0(etb.q8[bc0.e(f)], atbVar);
            } else {
                long j = i;
                v0 = etb.v0(etb.p8[bc0.d(j)], atbVar);
                v02 = etb.v0(etb.q8[bc0.d(j)], atbVar);
            }
        } else {
            long j2 = i;
            v0 = etb.v0(etb.p8[bc0.d(j2)], atbVar);
            v02 = etb.v0(etb.q8[bc0.d(j2)], atbVar);
        }
        this.e.h(v0, v02);
        invalidate();
    }

    @Override // xsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(etb.s8));
        hashSet.add(Integer.valueOf(etb.A8));
        hashSet.add(Integer.valueOf(etb.B8));
        hashSet.add(Integer.valueOf(etb.n6));
        hashSet.add(Integer.valueOf(etb.qi));
        hashSet.add(Integer.valueOf(etb.h8));
    }

    public void b(int i, boolean z) {
        wf7 wf7Var = fg7.s1(this.b).G3;
        c(wf7Var == null ? null : wf7Var.d(i), z);
    }

    public final void c(vf7 vf7Var, boolean z) {
        this.E = vf7Var;
        atb atbVar = this.a;
        boolean b = atbVar != null ? atbVar.b() : etb.I.o();
        bt1 bt1Var = this.f;
        era eraVar = this.h;
        tl tlVar = this.r;
        tl tlVar2 = this.s;
        tl tlVar3 = this.w;
        if (vf7Var != null) {
            int i = vf7Var.a;
            if (i != 0) {
                tlVar3.k(Integer.valueOf(i));
            } else {
                tlVar3.k(Integer.valueOf(r88.z0(vf7Var.c(b))));
            }
            tlVar2.k(Integer.valueOf(yn2.f(0.25f, vf7Var.m(etb.I.o()), -1)));
            tlVar.k(Integer.valueOf(yn2.f(0.25f, vf7Var.m(etb.I.o()), -1)));
            int f = yn2.f(0.5f, vf7Var.m(b), vf7Var.n(b));
            int i2 = etb.s8;
            if (etb.c1(etb.v0(i2, atbVar))) {
                eraVar.setTextColor(etb.C(b, etb.v0(i2, atbVar), f, etb.v0(etb.h8, atbVar), f));
            } else {
                eraVar.setTextColor(f);
            }
            bt1Var.setTextColor(-1);
        } else {
            int i3 = etb.s8;
            if (gl.B(etb.v0(i3, atbVar)) > 0.8f) {
                tlVar3.k(Integer.valueOf(etb.v0(etb.n6, atbVar)));
            } else if (gl.B(etb.v0(i3, atbVar)) < 0.2f) {
                tlVar3.k(Integer.valueOf(etb.p1(0.5f, etb.v0(etb.A8, atbVar))));
            } else {
                tlVar3.k(Integer.valueOf(r88.z0(etb.v0(i3, atbVar))));
            }
            int i4 = etb.qi;
            tlVar2.k(Integer.valueOf(etb.v0(i4, atbVar)));
            tlVar.k(Integer.valueOf(etb.v0(i4, atbVar)));
            eraVar.setTextColor(etb.v0(etb.B8, atbVar));
            bt1Var.setTextColor(etb.v0(etb.A8, atbVar));
        }
        this.F = (byte) 0;
        this.x.c(vf7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        tl tlVar = this.w;
        if (j == 0) {
            tlVar.g(null, z2);
        } else {
            tlVar.j(j, z2);
        }
        atb atbVar = this.a;
        boolean b = atbVar != null ? atbVar.b() : etb.I.o();
        vf7 vf7Var = this.E;
        if (vf7Var != null) {
            int i = vf7Var.a;
            if (i != 0) {
                tlVar.k(Integer.valueOf(i));
            } else {
                tlVar.k(Integer.valueOf(r88.z0(vf7Var.c(b))));
            }
        } else {
            int i2 = etb.s8;
            if (gl.B(etb.v0(i2, atbVar)) > 0.8f) {
                tlVar.k(Integer.valueOf(etb.v0(etb.n6, atbVar)));
            } else if (gl.B(etb.v0(i2, atbVar)) < 0.2f) {
                tlVar.k(Integer.valueOf(etb.p1(0.5f, etb.w0(null, etb.A8, false))));
            } else {
                tlVar.k(Integer.valueOf(r88.z0(etb.w0(null, i2, false))));
            }
        }
        vf7 vf7Var2 = this.E;
        tl tlVar2 = this.s;
        if (vf7Var2 != null) {
            tlVar2.k(Integer.valueOf(yn2.f(0.5f, vf7Var2.e(1, atbVar), this.E.e(this.E.o(b) ? 4 : 2, atbVar))));
        } else {
            tlVar2.k(Integer.valueOf(etb.v0(etb.qi, atbVar)));
        }
        this.F = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight() - gl.M(82.0f);
        RectF rectF = this.G;
        rectF.set((getWidth() - gl.M(86.0f)) / 2.0f, getHeight() - gl.M(168.0f), (gl.M(86.0f) + getWidth()) / 2.0f, height);
        wva.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        int M = gl.M(this.n ? 18.0f : 54.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width = (rectF.width() / 2.0f) + gl.M(4.0f);
        float M2 = gl.M(this.n ? 22.0f : 58.0f);
        canvas.drawRoundRect(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        int j2;
        tl tlVar = this.s;
        tlVar.j(j, z2);
        tlVar.m(z, z2);
        atb atbVar = this.a;
        boolean b = atbVar != null ? atbVar.b() : etb.I.o();
        vf7 vf7Var = this.E;
        if (vf7Var != null) {
            int h = vf7Var.h(b);
            boolean o = this.E.o(b);
            vf7 vf7Var2 = this.E;
            if (o) {
                j2 = (b ? vf7Var2.h : vf7Var2.g)[4];
            } else {
                j2 = vf7Var2.j(b);
            }
            tlVar.k(Integer.valueOf(yn2.f(0.5f, h, j2)));
        } else {
            tlVar.k(Integer.valueOf(etb.v0(etb.qi, atbVar)));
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

    @Override // xsb
    public final void updateColors() {
        tl tlVar;
        tl tlVar2;
        bt1 bt1Var;
        era eraVar;
        int j;
        tl tlVar3 = this.w;
        if (tlVar3 == null || (tlVar = this.s) == null || (tlVar2 = this.r) == null || (bt1Var = this.f) == null || (eraVar = this.h) == null) {
            return;
        }
        atb atbVar = this.a;
        try {
            boolean b = atbVar != null ? atbVar.b() : etb.I.o();
            vf7 vf7Var = this.E;
            if (vf7Var != null) {
                int i = vf7Var.a;
                if (i != 0) {
                    tlVar3.k(Integer.valueOf(i));
                } else {
                    tlVar3.k(Integer.valueOf(r88.z0(vf7Var.c(b))));
                }
                tlVar2.k(Integer.valueOf(yn2.f(0.25f, this.E.m(etb.I.o()), -1)));
                byte b2 = this.F;
                if (b2 == 1) {
                    int e = this.E.e(1, atbVar);
                    boolean o = this.E.o(b);
                    vf7 vf7Var2 = this.E;
                    tlVar.k(Integer.valueOf(yn2.f(0.5f, e, o ? vf7Var2.e(4, atbVar) : vf7Var2.e(2, atbVar))));
                } else {
                    vf7 vf7Var3 = this.E;
                    if (b2 == 2) {
                        int h = vf7Var3.h(b);
                        boolean o2 = this.E.o(b);
                        vf7 vf7Var4 = this.E;
                        if (o2) {
                            j = (b ? vf7Var4.h : vf7Var4.g)[4];
                        } else {
                            j = vf7Var4.j(b);
                        }
                        tlVar.k(Integer.valueOf(yn2.f(0.5f, h, j)));
                    } else {
                        tlVar.k(Integer.valueOf(yn2.f(0.25f, vf7Var3.m(etb.I.o()), -1)));
                    }
                }
                int f = yn2.f(0.5f, this.E.m(b), this.E.n(b));
                int i2 = etb.s8;
                if (etb.c1(etb.v0(i2, atbVar))) {
                    eraVar.setTextColor(etb.C(b, etb.v0(i2, atbVar), f, etb.v0(etb.h8, atbVar), f));
                } else {
                    eraVar.setTextColor(f);
                }
                bt1Var.setTextColor(-1);
            } else {
                int i3 = etb.s8;
                if (gl.B(etb.v0(i3, atbVar)) > 0.8f) {
                    tlVar3.k(Integer.valueOf(etb.v0(etb.n6, atbVar)));
                } else if (gl.B(etb.v0(i3, atbVar)) < 0.2f) {
                    tlVar3.k(Integer.valueOf(etb.p1(0.5f, etb.v0(etb.A8, atbVar))));
                } else {
                    tlVar3.k(Integer.valueOf(r88.z0(etb.v0(i3, atbVar))));
                }
                int i4 = etb.qi;
                tlVar.k(Integer.valueOf(etb.v0(i4, atbVar)));
                tlVar2.k(Integer.valueOf(etb.v0(i4, atbVar)));
                eraVar.setTextColor(etb.v0(etb.B8, atbVar));
                bt1Var.setTextColor(etb.v0(etb.A8, atbVar));
            }
            invalidate();
        } catch (Exception e2) {
            zd4.g(e2, true);
        }
    }
}
