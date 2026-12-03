// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public class e98 extends FrameLayout implements otb {
    public og7 E;
    public byte F;
    public final RectF G;
    public final rtb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final oc0 e;
    public final ot1 f;
    public final tra h;
    public boolean n;
    public final bm r;
    public final bm s;
    public final bm w;
    public final kcb x;
    public final tm y;

    public e98(int i, long j, rtb rtbVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        oc0 oc0Var = new oc0((rtb) null);
        this.e = oc0Var;
        this.w = new bm(ol.M(20.0f), 13, this, false);
        this.x = new kcb(this);
        this.y = new tm(320L, this, j63.h);
        this.G = new RectF();
        this.b = i;
        this.a = rtbVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        ot1 ot1Var = new ot1((byte) 2, context, this);
        this.f = ot1Var;
        this.r = new bm(ol.M(17.0f), ot1Var);
        this.s = new bm(ol.M(24.0f), ot1Var);
        ot1Var.setLeftDrawableOutside(true);
        ot1Var.setRightDrawableOutside(true);
        ot1Var.setTextColor(-1);
        ot1Var.setTextSize(20);
        ot1Var.setTypeface(ol.o());
        ot1Var.setWidthWrapContent(true);
        addView(ot1Var, sye.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        tra traVar = new tra(context);
        this.h = traVar;
        traVar.setTextSize(14);
        traVar.setTextColor(-2130706433);
        traVar.setGravity(1);
        addView(traVar, sye.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(ol.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = yg7.s1(i).M0(Long.valueOf(-j));
            r = M0 == null ? "" : M0.title;
            oc0Var.p(M0);
            imageReceiver.U(M0, oc0Var, null);
            c = uh3.c(M0);
            if (M0 != null) {
                j2 = uh3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = xgc.h(i).f();
            r = lhc.r(f);
            oc0Var.q(f);
            imageReceiver.U(f, oc0Var, null);
            c = uh3.c(f);
            if (f != null) {
                j2 = uh3.f(f.emoji_status);
            }
        }
        try {
            r = sx3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = yg7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = yg7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = ne2.V(M02);
                tra traVar2 = this.h;
                int i2 = N0.participants_count;
                if (V) {
                    traVar2.l(of6.H(',', "Subscribers", i2), false);
                } else {
                    traVar2.l(of6.H(',', "Members", i2), false);
                }
            } else if (M02 == null || M02.participants_count <= 0) {
                boolean t0 = ne2.t0(M02);
                boolean V2 = ne2.V(M02);
                tra traVar3 = this.h;
                if (V2) {
                    traVar3.l(of6.M0(t0 ? 2131752280 : 2131752291, null).toLowerCase(), false);
                } else {
                    traVar3.l(of6.M0(t0 ? 2131748381 : 2131748384, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = ne2.V(M02);
                tra traVar4 = this.h;
                int i3 = M02.participants_count;
                if (V3) {
                    traVar4.l(of6.H(',', "Subscribers", i3), false);
                } else {
                    traVar4.l(of6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(of6.M0(2131747540, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int v0;
        int v02;
        rtb rtbVar = this.a;
        if (i >= 14) {
            pg7 pg7Var = yg7.s1(xgc.t0).F3;
            og7 d = pg7Var != null ? pg7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                v0 = wtb.v0(wtb.p8[oc0.e(f)], rtbVar);
                v02 = wtb.v0(wtb.q8[oc0.e(f)], rtbVar);
            } else {
                long j = i;
                v0 = wtb.v0(wtb.p8[oc0.d(j)], rtbVar);
                v02 = wtb.v0(wtb.q8[oc0.d(j)], rtbVar);
            }
        } else {
            long j2 = i;
            v0 = wtb.v0(wtb.p8[oc0.d(j2)], rtbVar);
            v02 = wtb.v0(wtb.q8[oc0.d(j2)], rtbVar);
        }
        this.e.h(v0, v02);
        invalidate();
    }

    @Override // otb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(wtb.s8));
        hashSet.add(Integer.valueOf(wtb.A8));
        hashSet.add(Integer.valueOf(wtb.B8));
        hashSet.add(Integer.valueOf(wtb.n6));
        hashSet.add(Integer.valueOf(wtb.qi));
        hashSet.add(Integer.valueOf(wtb.h8));
    }

    public void b(int i, boolean z) {
        pg7 pg7Var = yg7.s1(this.b).G3;
        c(pg7Var == null ? null : pg7Var.d(i), z);
    }

    public final void c(og7 og7Var, boolean z) {
        this.E = og7Var;
        rtb rtbVar = this.a;
        boolean b = rtbVar != null ? rtbVar.b() : wtb.I.o();
        ot1 ot1Var = this.f;
        tra traVar = this.h;
        bm bmVar = this.r;
        bm bmVar2 = this.s;
        bm bmVar3 = this.w;
        if (og7Var != null) {
            int i = og7Var.a;
            if (i != 0) {
                bmVar3.k(Integer.valueOf(i));
            } else {
                bmVar3.k(Integer.valueOf(g98.z0(og7Var.c(b))));
            }
            bmVar2.k(Integer.valueOf(lo2.f(0.25f, og7Var.m(wtb.I.o()), -1)));
            bmVar.k(Integer.valueOf(lo2.f(0.25f, og7Var.m(wtb.I.o()), -1)));
            int f = lo2.f(0.5f, og7Var.m(b), og7Var.n(b));
            int i2 = wtb.s8;
            if (wtb.c1(wtb.v0(i2, rtbVar))) {
                traVar.setTextColor(wtb.C(b, wtb.v0(i2, rtbVar), f, wtb.v0(wtb.h8, rtbVar), f));
            } else {
                traVar.setTextColor(f);
            }
            ot1Var.setTextColor(-1);
        } else {
            int i3 = wtb.s8;
            if (ol.B(wtb.v0(i3, rtbVar)) > 0.8f) {
                bmVar3.k(Integer.valueOf(wtb.v0(wtb.n6, rtbVar)));
            } else if (ol.B(wtb.v0(i3, rtbVar)) < 0.2f) {
                bmVar3.k(Integer.valueOf(wtb.p1(0.5f, wtb.v0(wtb.A8, rtbVar))));
            } else {
                bmVar3.k(Integer.valueOf(g98.z0(wtb.v0(i3, rtbVar))));
            }
            int i4 = wtb.qi;
            bmVar2.k(Integer.valueOf(wtb.v0(i4, rtbVar)));
            bmVar.k(Integer.valueOf(wtb.v0(i4, rtbVar)));
            traVar.setTextColor(wtb.v0(wtb.B8, rtbVar));
            ot1Var.setTextColor(wtb.v0(wtb.A8, rtbVar));
        }
        this.F = (byte) 0;
        this.x.c(og7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        bm bmVar = this.w;
        if (j == 0) {
            bmVar.g(null, z2);
        } else {
            bmVar.j(j, z2);
        }
        rtb rtbVar = this.a;
        boolean b = rtbVar != null ? rtbVar.b() : wtb.I.o();
        og7 og7Var = this.E;
        if (og7Var != null) {
            int i = og7Var.a;
            if (i != 0) {
                bmVar.k(Integer.valueOf(i));
            } else {
                bmVar.k(Integer.valueOf(g98.z0(og7Var.c(b))));
            }
        } else {
            int i2 = wtb.s8;
            if (ol.B(wtb.v0(i2, rtbVar)) > 0.8f) {
                bmVar.k(Integer.valueOf(wtb.v0(wtb.n6, rtbVar)));
            } else if (ol.B(wtb.v0(i2, rtbVar)) < 0.2f) {
                bmVar.k(Integer.valueOf(wtb.p1(0.5f, wtb.w0(null, wtb.A8, false))));
            } else {
                bmVar.k(Integer.valueOf(g98.z0(wtb.w0(null, i2, false))));
            }
        }
        og7 og7Var2 = this.E;
        bm bmVar2 = this.s;
        if (og7Var2 != null) {
            bmVar2.k(Integer.valueOf(lo2.f(0.5f, og7Var2.e(1, rtbVar), this.E.e(this.E.o(b) ? 4 : 2, rtbVar))));
        } else {
            bmVar2.k(Integer.valueOf(wtb.v0(wtb.qi, rtbVar)));
        }
        this.F = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight() - ol.M(82.0f);
        RectF rectF = this.G;
        rectF.set((getWidth() - ol.M(86.0f)) / 2.0f, getHeight() - ol.M(168.0f), (ol.M(86.0f) + getWidth()) / 2.0f, height);
        owa.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        int M = ol.M(this.n ? 18.0f : 54.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width = (rectF.width() / 2.0f) + ol.M(4.0f);
        float M2 = ol.M(this.n ? 22.0f : 58.0f);
        canvas.drawRoundRect(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        int j2;
        bm bmVar = this.s;
        bmVar.j(j, z2);
        bmVar.m(z, z2);
        rtb rtbVar = this.a;
        boolean b = rtbVar != null ? rtbVar.b() : wtb.I.o();
        og7 og7Var = this.E;
        if (og7Var != null) {
            int h = og7Var.h(b);
            boolean o = this.E.o(b);
            og7 og7Var2 = this.E;
            if (o) {
                j2 = (b ? og7Var2.h : og7Var2.g)[4];
            } else {
                j2 = og7Var2.j(b);
            }
            bmVar.k(Integer.valueOf(lo2.f(0.5f, h, j2)));
        } else {
            bmVar.k(Integer.valueOf(wtb.v0(wtb.qi, rtbVar)));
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

    @Override // otb
    public final void updateColors() {
        bm bmVar;
        bm bmVar2;
        ot1 ot1Var;
        tra traVar;
        int j;
        bm bmVar3 = this.w;
        if (bmVar3 == null || (bmVar = this.s) == null || (bmVar2 = this.r) == null || (ot1Var = this.f) == null || (traVar = this.h) == null) {
            return;
        }
        rtb rtbVar = this.a;
        try {
            boolean b = rtbVar != null ? rtbVar.b() : wtb.I.o();
            og7 og7Var = this.E;
            if (og7Var != null) {
                int i = og7Var.a;
                if (i != 0) {
                    bmVar3.k(Integer.valueOf(i));
                } else {
                    bmVar3.k(Integer.valueOf(g98.z0(og7Var.c(b))));
                }
                bmVar2.k(Integer.valueOf(lo2.f(0.25f, this.E.m(wtb.I.o()), -1)));
                byte b2 = this.F;
                if (b2 == 1) {
                    int e = this.E.e(1, rtbVar);
                    boolean o = this.E.o(b);
                    og7 og7Var2 = this.E;
                    bmVar.k(Integer.valueOf(lo2.f(0.5f, e, o ? og7Var2.e(4, rtbVar) : og7Var2.e(2, rtbVar))));
                } else {
                    og7 og7Var3 = this.E;
                    if (b2 == 2) {
                        int h = og7Var3.h(b);
                        boolean o2 = this.E.o(b);
                        og7 og7Var4 = this.E;
                        if (o2) {
                            j = (b ? og7Var4.h : og7Var4.g)[4];
                        } else {
                            j = og7Var4.j(b);
                        }
                        bmVar.k(Integer.valueOf(lo2.f(0.5f, h, j)));
                    } else {
                        bmVar.k(Integer.valueOf(lo2.f(0.25f, og7Var3.m(wtb.I.o()), -1)));
                    }
                }
                int f = lo2.f(0.5f, this.E.m(b), this.E.n(b));
                int i2 = wtb.s8;
                if (wtb.c1(wtb.v0(i2, rtbVar))) {
                    traVar.setTextColor(wtb.C(b, wtb.v0(i2, rtbVar), f, wtb.v0(wtb.h8, rtbVar), f));
                } else {
                    traVar.setTextColor(f);
                }
                ot1Var.setTextColor(-1);
            } else {
                int i3 = wtb.s8;
                if (ol.B(wtb.v0(i3, rtbVar)) > 0.8f) {
                    bmVar3.k(Integer.valueOf(wtb.v0(wtb.n6, rtbVar)));
                } else if (ol.B(wtb.v0(i3, rtbVar)) < 0.2f) {
                    bmVar3.k(Integer.valueOf(wtb.p1(0.5f, wtb.v0(wtb.A8, rtbVar))));
                } else {
                    bmVar3.k(Integer.valueOf(g98.z0(wtb.v0(i3, rtbVar))));
                }
                int i4 = wtb.qi;
                bmVar.k(Integer.valueOf(wtb.v0(i4, rtbVar)));
                bmVar2.k(Integer.valueOf(wtb.v0(i4, rtbVar)));
                traVar.setTextColor(wtb.v0(wtb.B8, rtbVar));
                ot1Var.setTextColor(wtb.v0(wtb.A8, rtbVar));
            }
            invalidate();
        } catch (Exception e2) {
            ue4.g(e2, true);
        }
    }
}
