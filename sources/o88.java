// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public class o88 extends FrameLayout implements vsb {
    public vf7 E;
    public byte F;
    public final RectF G;
    public final ysb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final bc0 e;
    public final bt1 f;
    public final dra h;
    public boolean n;
    public final tl r;
    public final tl s;
    public final tl w;
    public final rbb x;
    public final lm y;

    public o88(int i, long j, ysb ysbVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        bc0 bc0Var = new bc0((ysb) null);
        this.e = bc0Var;
        this.w = new tl(gl.M(20.0f), 13, this, false);
        this.x = new rbb(this);
        this.y = new lm(320L, this, q53.h);
        this.G = new RectF();
        this.b = i;
        this.a = ysbVar;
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
        addView(bt1Var, uxe.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        dra draVar = new dra(context);
        this.h = draVar;
        draVar.setTextSize(14);
        draVar.setTextColor(-2130706433);
        draVar.setGravity(1);
        addView(draVar, uxe.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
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
            TLRPC.User f = bgc.h(i).f();
            r = ogc.r(f);
            bc0Var.q(f);
            imageReceiver.U(f, bc0Var, null);
            c = bh3.c(f);
            if (f != null) {
                j2 = bh3.f(f.emoji_status);
            }
        }
        try {
            r = zw3.m(r, null, false, null, 0);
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
                dra draVar2 = this.h;
                int i2 = N0.participants_count;
                if (V) {
                    draVar2.l(ve6.H(',', "Subscribers", i2), false);
                } else {
                    draVar2.l(ve6.H(',', "Members", i2), false);
                }
            } else if (M02 == null || M02.participants_count <= 0) {
                boolean t0 = ae2.t0(M02);
                boolean V2 = ae2.V(M02);
                dra draVar3 = this.h;
                if (V2) {
                    draVar3.l(ve6.M0(t0 ? 2131752280 : 2131752291, null).toLowerCase(), false);
                } else {
                    draVar3.l(ve6.M0(t0 ? 2131748384 : 2131748387, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = ae2.V(M02);
                dra draVar4 = this.h;
                int i3 = M02.participants_count;
                if (V3) {
                    draVar4.l(ve6.H(',', "Subscribers", i3), false);
                } else {
                    draVar4.l(ve6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(ve6.M0(2131747545, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int v0;
        int v02;
        ysb ysbVar = this.a;
        if (i >= 14) {
            wf7 wf7Var = fg7.s1(bgc.t0).F3;
            vf7 d = wf7Var != null ? wf7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                v0 = ctb.v0(ctb.p8[bc0.e(f)], ysbVar);
                v02 = ctb.v0(ctb.q8[bc0.e(f)], ysbVar);
            } else {
                long j = i;
                v0 = ctb.v0(ctb.p8[bc0.d(j)], ysbVar);
                v02 = ctb.v0(ctb.q8[bc0.d(j)], ysbVar);
            }
        } else {
            long j2 = i;
            v0 = ctb.v0(ctb.p8[bc0.d(j2)], ysbVar);
            v02 = ctb.v0(ctb.q8[bc0.d(j2)], ysbVar);
        }
        this.e.h(v0, v02);
        invalidate();
    }

    @Override // vsb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(ctb.s8));
        hashSet.add(Integer.valueOf(ctb.A8));
        hashSet.add(Integer.valueOf(ctb.B8));
        hashSet.add(Integer.valueOf(ctb.n6));
        hashSet.add(Integer.valueOf(ctb.qi));
        hashSet.add(Integer.valueOf(ctb.h8));
    }

    public void b(int i, boolean z) {
        wf7 wf7Var = fg7.s1(this.b).G3;
        c(wf7Var == null ? null : wf7Var.d(i), z);
    }

    public final void c(vf7 vf7Var, boolean z) {
        this.E = vf7Var;
        ysb ysbVar = this.a;
        boolean b = ysbVar != null ? ysbVar.b() : ctb.I.o();
        bt1 bt1Var = this.f;
        dra draVar = this.h;
        tl tlVar = this.r;
        tl tlVar2 = this.s;
        tl tlVar3 = this.w;
        if (vf7Var != null) {
            int i = vf7Var.a;
            if (i != 0) {
                tlVar3.k(Integer.valueOf(i));
            } else {
                tlVar3.k(Integer.valueOf(q88.y0(vf7Var.c(b))));
            }
            tlVar2.k(Integer.valueOf(yn2.f(0.25f, vf7Var.m(ctb.I.o()), -1)));
            tlVar.k(Integer.valueOf(yn2.f(0.25f, vf7Var.m(ctb.I.o()), -1)));
            int f = yn2.f(0.5f, vf7Var.m(b), vf7Var.n(b));
            int i2 = ctb.s8;
            if (ctb.c1(ctb.v0(i2, ysbVar))) {
                draVar.setTextColor(ctb.C(b, ctb.v0(i2, ysbVar), f, ctb.v0(ctb.h8, ysbVar), f));
            } else {
                draVar.setTextColor(f);
            }
            bt1Var.setTextColor(-1);
        } else {
            int i3 = ctb.s8;
            if (gl.B(ctb.v0(i3, ysbVar)) > 0.8f) {
                tlVar3.k(Integer.valueOf(ctb.v0(ctb.n6, ysbVar)));
            } else if (gl.B(ctb.v0(i3, ysbVar)) < 0.2f) {
                tlVar3.k(Integer.valueOf(ctb.p1(0.5f, ctb.v0(ctb.A8, ysbVar))));
            } else {
                tlVar3.k(Integer.valueOf(q88.y0(ctb.v0(i3, ysbVar))));
            }
            int i4 = ctb.qi;
            tlVar2.k(Integer.valueOf(ctb.v0(i4, ysbVar)));
            tlVar.k(Integer.valueOf(ctb.v0(i4, ysbVar)));
            draVar.setTextColor(ctb.v0(ctb.B8, ysbVar));
            bt1Var.setTextColor(ctb.v0(ctb.A8, ysbVar));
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
        ysb ysbVar = this.a;
        boolean b = ysbVar != null ? ysbVar.b() : ctb.I.o();
        vf7 vf7Var = this.E;
        if (vf7Var != null) {
            int i = vf7Var.a;
            if (i != 0) {
                tlVar.k(Integer.valueOf(i));
            } else {
                tlVar.k(Integer.valueOf(q88.y0(vf7Var.c(b))));
            }
        } else {
            int i2 = ctb.s8;
            if (gl.B(ctb.v0(i2, ysbVar)) > 0.8f) {
                tlVar.k(Integer.valueOf(ctb.v0(ctb.n6, ysbVar)));
            } else if (gl.B(ctb.v0(i2, ysbVar)) < 0.2f) {
                tlVar.k(Integer.valueOf(ctb.p1(0.5f, ctb.w0(null, ctb.A8, false))));
            } else {
                tlVar.k(Integer.valueOf(q88.y0(ctb.w0(null, i2, false))));
            }
        }
        vf7 vf7Var2 = this.E;
        tl tlVar2 = this.s;
        if (vf7Var2 != null) {
            tlVar2.k(Integer.valueOf(yn2.f(0.5f, vf7Var2.e(1, ysbVar), this.E.e(this.E.o(b) ? 4 : 2, ysbVar))));
        } else {
            tlVar2.k(Integer.valueOf(ctb.v0(ctb.qi, ysbVar)));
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
        vva.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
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
        ysb ysbVar = this.a;
        boolean b = ysbVar != null ? ysbVar.b() : ctb.I.o();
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
            tlVar.k(Integer.valueOf(ctb.v0(ctb.qi, ysbVar)));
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

    @Override // vsb
    public final void updateColors() {
        tl tlVar;
        tl tlVar2;
        bt1 bt1Var;
        dra draVar;
        int j;
        tl tlVar3 = this.w;
        if (tlVar3 == null || (tlVar = this.s) == null || (tlVar2 = this.r) == null || (bt1Var = this.f) == null || (draVar = this.h) == null) {
            return;
        }
        ysb ysbVar = this.a;
        try {
            boolean b = ysbVar != null ? ysbVar.b() : ctb.I.o();
            vf7 vf7Var = this.E;
            if (vf7Var != null) {
                int i = vf7Var.a;
                if (i != 0) {
                    tlVar3.k(Integer.valueOf(i));
                } else {
                    tlVar3.k(Integer.valueOf(q88.y0(vf7Var.c(b))));
                }
                tlVar2.k(Integer.valueOf(yn2.f(0.25f, this.E.m(ctb.I.o()), -1)));
                byte b2 = this.F;
                if (b2 == 1) {
                    int e = this.E.e(1, ysbVar);
                    boolean o = this.E.o(b);
                    vf7 vf7Var2 = this.E;
                    tlVar.k(Integer.valueOf(yn2.f(0.5f, e, o ? vf7Var2.e(4, ysbVar) : vf7Var2.e(2, ysbVar))));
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
                        tlVar.k(Integer.valueOf(yn2.f(0.25f, vf7Var3.m(ctb.I.o()), -1)));
                    }
                }
                int f = yn2.f(0.5f, this.E.m(b), this.E.n(b));
                int i2 = ctb.s8;
                if (ctb.c1(ctb.v0(i2, ysbVar))) {
                    draVar.setTextColor(ctb.C(b, ctb.v0(i2, ysbVar), f, ctb.v0(ctb.h8, ysbVar), f));
                } else {
                    draVar.setTextColor(f);
                }
                bt1Var.setTextColor(-1);
            } else {
                int i3 = ctb.s8;
                if (gl.B(ctb.v0(i3, ysbVar)) > 0.8f) {
                    tlVar3.k(Integer.valueOf(ctb.v0(ctb.n6, ysbVar)));
                } else if (gl.B(ctb.v0(i3, ysbVar)) < 0.2f) {
                    tlVar3.k(Integer.valueOf(ctb.p1(0.5f, ctb.v0(ctb.A8, ysbVar))));
                } else {
                    tlVar3.k(Integer.valueOf(q88.y0(ctb.v0(i3, ysbVar))));
                }
                int i4 = ctb.qi;
                tlVar.k(Integer.valueOf(ctb.v0(i4, ysbVar)));
                tlVar2.k(Integer.valueOf(ctb.v0(i4, ysbVar)));
                draVar.setTextColor(ctb.v0(ctb.B8, ysbVar));
                bt1Var.setTextColor(ctb.v0(ctb.A8, ysbVar));
            }
            invalidate();
        } catch (Exception e2) {
            ae4.g(e2, true);
        }
    }
}
