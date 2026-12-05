// default package

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.widget.FrameLayout;
import java.util.HashSet;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public class na8 extends FrameLayout implements evb {
    public ah7 E;
    public byte F;
    public final RectF G;
    public final hvb a;
    public final int b;
    public final boolean c;
    public final ImageReceiver d;
    public final pc0 e;
    public final ot1 f;
    public final gta h;
    public boolean n;
    public final cm r;
    public final cm s;
    public final cm w;
    public final beb x;
    public final um y;

    public na8(int i, long j, hvb hvbVar, Context context) {
        super(context);
        CharSequence r;
        long c;
        ImageReceiver imageReceiver = new ImageReceiver(this);
        this.d = imageReceiver;
        pc0 pc0Var = new pc0((hvb) null);
        this.e = pc0Var;
        this.w = new cm(pl.M(20.0f), 13, this, false);
        this.x = new beb(this);
        this.y = new um(320L, this, j63.h);
        this.G = new RectF();
        this.b = i;
        this.a = hvbVar;
        long j2 = 0;
        boolean z = j < 0;
        this.c = z;
        ot1 ot1Var = new ot1((byte) 2, context, this);
        this.f = ot1Var;
        this.r = new cm(pl.M(17.0f), ot1Var);
        this.s = new cm(pl.M(24.0f), ot1Var);
        ot1Var.setLeftDrawableOutside(true);
        ot1Var.setRightDrawableOutside(true);
        ot1Var.setTextColor(-1);
        ot1Var.setTextSize(20);
        ot1Var.setTypeface(pl.o());
        ot1Var.setWidthWrapContent(true);
        addView(ot1Var, j0f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 40.33f));
        gta gtaVar = new gta(context);
        this.h = gtaVar;
        gtaVar.setTextSize(14);
        gtaVar.setTextColor(-2130706433);
        gtaVar.setGravity(1);
        addView(gtaVar, j0f.d(-2, -2.0f, 81, 16.0f, 0.0f, 16.0f, 20.66f));
        imageReceiver.q0(pl.M(96.0f));
        if (z) {
            TLRPC.Chat M0 = kh7.s1(i).M0(Long.valueOf(-j));
            r = M0 == null ? "" : M0.title;
            pc0Var.p(M0);
            imageReceiver.U(M0, pc0Var, null);
            c = uh3.c(M0);
            if (M0 != null) {
                j2 = uh3.f(M0.emoji_status);
            }
        } else {
            TLRPC.User f = nic.h(i).f();
            r = bjc.r(f);
            pc0Var.q(f);
            imageReceiver.U(f, pc0Var, null);
            c = uh3.c(f);
            if (f != null) {
                j2 = uh3.f(f.emoji_status);
            }
        }
        try {
            r = ux3.m(r, null, false, null, 0);
        } catch (Exception unused) {
        }
        this.f.l(r, false);
        this.r.j(c, false);
        this.f.setLeftDrawable(this.r);
        this.s.j(j2, false);
        this.f.i(this.s);
        if (this.c) {
            long j3 = -j;
            TLRPC.Chat M02 = kh7.s1(i).M0(Long.valueOf(j3));
            TLRPC.ChatFull N0 = kh7.s1(i).N0(j3);
            if (N0 != null && N0.participants_count > 0) {
                boolean V = ne2.V(M02);
                gta gtaVar2 = this.h;
                int i2 = N0.participants_count;
                if (V) {
                    gtaVar2.l(ag6.H(',', "Subscribers", i2), false);
                } else {
                    gtaVar2.l(ag6.H(',', "Members", i2), false);
                }
            } else if (M02 == null || M02.participants_count <= 0) {
                boolean t0 = ne2.t0(M02);
                boolean V2 = ne2.V(M02);
                gta gtaVar3 = this.h;
                if (V2) {
                    gtaVar3.l(ag6.M0(t0 ? 2131752280 : 2131752291, null).toLowerCase(), false);
                } else {
                    gtaVar3.l(ag6.M0(t0 ? 2131748381 : 2131748384, null).toLowerCase(), false);
                }
            } else {
                boolean V3 = ne2.V(M02);
                gta gtaVar4 = this.h;
                int i3 = M02.participants_count;
                if (V3) {
                    gtaVar4.l(ag6.H(',', "Subscribers", i3), false);
                } else {
                    gtaVar4.l(ag6.H(',', "Members", i3), false);
                }
            }
        } else {
            this.h.l(ag6.M0(2131747500, null), false);
        }
        setWillNotDraw(false);
    }

    public final void a(int i) {
        int v0;
        int v02;
        hvb hvbVar = this.a;
        if (i >= 14) {
            bh7 bh7Var = kh7.s1(nic.t0).H3;
            ah7 d = bh7Var != null ? bh7Var.d(i) : null;
            if (d != null) {
                int f = d.f();
                v0 = lvb.v0(lvb.p8[pc0.e(f)], hvbVar);
                v02 = lvb.v0(lvb.q8[pc0.e(f)], hvbVar);
            } else {
                long j = i;
                v0 = lvb.v0(lvb.p8[pc0.d(j)], hvbVar);
                v02 = lvb.v0(lvb.q8[pc0.d(j)], hvbVar);
            }
        } else {
            long j2 = i;
            v0 = lvb.v0(lvb.p8[pc0.d(j2)], hvbVar);
            v02 = lvb.v0(lvb.q8[pc0.d(j2)], hvbVar);
        }
        this.e.h(v0, v02);
        invalidate();
    }

    @Override // evb
    public final void addColorKeys(HashSet hashSet) {
        hashSet.add(Integer.valueOf(lvb.s8));
        hashSet.add(Integer.valueOf(lvb.A8));
        hashSet.add(Integer.valueOf(lvb.B8));
        hashSet.add(Integer.valueOf(lvb.n6));
        hashSet.add(Integer.valueOf(lvb.qi));
        hashSet.add(Integer.valueOf(lvb.h8));
    }

    public void b(int i, boolean z) {
        bh7 bh7Var = kh7.s1(this.b).I3;
        c(bh7Var == null ? null : bh7Var.d(i), z);
    }

    public final void c(ah7 ah7Var, boolean z) {
        this.E = ah7Var;
        hvb hvbVar = this.a;
        boolean b = hvbVar != null ? hvbVar.b() : lvb.I.o();
        ot1 ot1Var = this.f;
        gta gtaVar = this.h;
        cm cmVar = this.r;
        cm cmVar2 = this.s;
        cm cmVar3 = this.w;
        if (ah7Var != null) {
            int i = ah7Var.a;
            if (i != 0) {
                cmVar3.k(Integer.valueOf(i));
            } else {
                cmVar3.k(Integer.valueOf(pa8.z0(ah7Var.c(b))));
            }
            cmVar2.k(Integer.valueOf(mo2.f(0.25f, ah7Var.m(lvb.I.o()), -1)));
            cmVar.k(Integer.valueOf(mo2.f(0.25f, ah7Var.m(lvb.I.o()), -1)));
            int f = mo2.f(0.5f, ah7Var.m(b), ah7Var.n(b));
            int i2 = lvb.s8;
            if (lvb.c1(lvb.v0(i2, hvbVar))) {
                gtaVar.setTextColor(lvb.C(b, lvb.v0(i2, hvbVar), f, lvb.v0(lvb.h8, hvbVar), f));
            } else {
                gtaVar.setTextColor(f);
            }
            ot1Var.setTextColor(-1);
        } else {
            int i3 = lvb.s8;
            if (pl.B(lvb.v0(i3, hvbVar)) > 0.8f) {
                cmVar3.k(Integer.valueOf(lvb.v0(lvb.n6, hvbVar)));
            } else if (pl.B(lvb.v0(i3, hvbVar)) < 0.2f) {
                cmVar3.k(Integer.valueOf(lvb.p1(0.5f, lvb.v0(lvb.A8, hvbVar))));
            } else {
                cmVar3.k(Integer.valueOf(pa8.z0(lvb.v0(i3, hvbVar))));
            }
            int i4 = lvb.qi;
            cmVar2.k(Integer.valueOf(lvb.v0(i4, hvbVar)));
            cmVar.k(Integer.valueOf(lvb.v0(i4, hvbVar)));
            gtaVar.setTextColor(lvb.v0(lvb.B8, hvbVar));
            ot1Var.setTextColor(lvb.v0(lvb.A8, hvbVar));
        }
        this.F = (byte) 0;
        this.x.c(ah7Var, z);
        invalidate();
    }

    public final void d(long j, boolean z, boolean z2) {
        cm cmVar = this.w;
        if (j == 0) {
            cmVar.g(null, z2);
        } else {
            cmVar.j(j, z2);
        }
        hvb hvbVar = this.a;
        boolean b = hvbVar != null ? hvbVar.b() : lvb.I.o();
        ah7 ah7Var = this.E;
        if (ah7Var != null) {
            int i = ah7Var.a;
            if (i != 0) {
                cmVar.k(Integer.valueOf(i));
            } else {
                cmVar.k(Integer.valueOf(pa8.z0(ah7Var.c(b))));
            }
        } else {
            int i2 = lvb.s8;
            if (pl.B(lvb.v0(i2, hvbVar)) > 0.8f) {
                cmVar.k(Integer.valueOf(lvb.v0(lvb.n6, hvbVar)));
            } else if (pl.B(lvb.v0(i2, hvbVar)) < 0.2f) {
                cmVar.k(Integer.valueOf(lvb.p1(0.5f, lvb.w0(null, lvb.A8, false))));
            } else {
                cmVar.k(Integer.valueOf(pa8.z0(lvb.w0(null, i2, false))));
            }
        }
        ah7 ah7Var2 = this.E;
        cm cmVar2 = this.s;
        if (ah7Var2 != null) {
            cmVar2.k(Integer.valueOf(mo2.f(0.5f, ah7Var2.e(1, hvbVar), this.E.e(this.E.o(b) ? 4 : 2, hvbVar))));
        } else {
            cmVar2.k(Integer.valueOf(lvb.v0(lvb.qi, hvbVar)));
        }
        this.F = (byte) 1;
        if (!z2) {
            this.y.a(z);
        }
        invalidate();
    }

    @Override // android.view.ViewGroup, android.view.View
    public final void dispatchDraw(Canvas canvas) {
        float height = getHeight() - pl.M(82.0f);
        RectF rectF = this.G;
        rectF.set((getWidth() - pl.M(86.0f)) / 2.0f, getHeight() - pl.M(168.0f), (pl.M(86.0f) + getWidth()) / 2.0f, height);
        cya.c(canvas, this.w, getWidth(), getHeight(), 1.0f, rectF, 1.0f);
        int M = pl.M(this.n ? 18.0f : 54.0f);
        ImageReceiver imageReceiver = this.d;
        imageReceiver.q0(M);
        imageReceiver.k0(rectF);
        imageReceiver.h(canvas, null);
        float width = (rectF.width() / 2.0f) + pl.M(4.0f);
        float M2 = pl.M(this.n ? 22.0f : 58.0f);
        canvas.drawRoundRect(rectF.centerX() - width, rectF.centerY() - width, rectF.centerX() + width, rectF.centerY() + width, M2, M2, this.x.a(rectF));
        super.dispatchDraw(canvas);
    }

    public final void e(long j, boolean z, boolean z2) {
        int j2;
        cm cmVar = this.s;
        cmVar.j(j, z2);
        cmVar.m(z, z2);
        hvb hvbVar = this.a;
        boolean b = hvbVar != null ? hvbVar.b() : lvb.I.o();
        ah7 ah7Var = this.E;
        if (ah7Var != null) {
            int h = ah7Var.h(b);
            boolean o = this.E.o(b);
            ah7 ah7Var2 = this.E;
            if (o) {
                j2 = (b ? ah7Var2.h : ah7Var2.g)[4];
            } else {
                j2 = ah7Var2.j(b);
            }
            cmVar.k(Integer.valueOf(mo2.f(0.5f, h, j2)));
        } else {
            cmVar.k(Integer.valueOf(lvb.v0(lvb.qi, hvbVar)));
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

    @Override // evb
    public final void updateColors() {
        cm cmVar;
        cm cmVar2;
        ot1 ot1Var;
        gta gtaVar;
        int j;
        cm cmVar3 = this.w;
        if (cmVar3 == null || (cmVar = this.s) == null || (cmVar2 = this.r) == null || (ot1Var = this.f) == null || (gtaVar = this.h) == null) {
            return;
        }
        hvb hvbVar = this.a;
        try {
            boolean b = hvbVar != null ? hvbVar.b() : lvb.I.o();
            ah7 ah7Var = this.E;
            if (ah7Var != null) {
                int i = ah7Var.a;
                if (i != 0) {
                    cmVar3.k(Integer.valueOf(i));
                } else {
                    cmVar3.k(Integer.valueOf(pa8.z0(ah7Var.c(b))));
                }
                cmVar2.k(Integer.valueOf(mo2.f(0.25f, this.E.m(lvb.I.o()), -1)));
                byte b2 = this.F;
                if (b2 == 1) {
                    int e = this.E.e(1, hvbVar);
                    boolean o = this.E.o(b);
                    ah7 ah7Var2 = this.E;
                    cmVar.k(Integer.valueOf(mo2.f(0.5f, e, o ? ah7Var2.e(4, hvbVar) : ah7Var2.e(2, hvbVar))));
                } else {
                    ah7 ah7Var3 = this.E;
                    if (b2 == 2) {
                        int h = ah7Var3.h(b);
                        boolean o2 = this.E.o(b);
                        ah7 ah7Var4 = this.E;
                        if (o2) {
                            j = (b ? ah7Var4.h : ah7Var4.g)[4];
                        } else {
                            j = ah7Var4.j(b);
                        }
                        cmVar.k(Integer.valueOf(mo2.f(0.5f, h, j)));
                    } else {
                        cmVar.k(Integer.valueOf(mo2.f(0.25f, ah7Var3.m(lvb.I.o()), -1)));
                    }
                }
                int f = mo2.f(0.5f, this.E.m(b), this.E.n(b));
                int i2 = lvb.s8;
                if (lvb.c1(lvb.v0(i2, hvbVar))) {
                    gtaVar.setTextColor(lvb.C(b, lvb.v0(i2, hvbVar), f, lvb.v0(lvb.h8, hvbVar), f));
                } else {
                    gtaVar.setTextColor(f);
                }
                ot1Var.setTextColor(-1);
            } else {
                int i3 = lvb.s8;
                if (pl.B(lvb.v0(i3, hvbVar)) > 0.8f) {
                    cmVar3.k(Integer.valueOf(lvb.v0(lvb.n6, hvbVar)));
                } else if (pl.B(lvb.v0(i3, hvbVar)) < 0.2f) {
                    cmVar3.k(Integer.valueOf(lvb.p1(0.5f, lvb.v0(lvb.A8, hvbVar))));
                } else {
                    cmVar3.k(Integer.valueOf(pa8.z0(lvb.v0(i3, hvbVar))));
                }
                int i4 = lvb.qi;
                cmVar.k(Integer.valueOf(lvb.v0(i4, hvbVar)));
                cmVar2.k(Integer.valueOf(lvb.v0(i4, hvbVar)));
                gtaVar.setTextColor(lvb.v0(lvb.B8, hvbVar));
                ot1Var.setTextColor(lvb.v0(lvb.A8, hvbVar));
            }
            invalidate();
        } catch (Exception e2) {
            ef4.g(e2, true);
        }
    }
}
