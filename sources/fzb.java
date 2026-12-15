// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fzb implements vt5, pf9, e6d, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p0c b;

    public /* synthetic */ fzb(p0c p0cVar, byte b) {
        this.a = b;
        this.b = p0cVar;
    }

    @Override // pf9
    public final void g(float f, float f2, int i, View view) {
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            boolean D2 = yd2Var.D2(f);
            p0c p0cVar = this.b;
            if (!D2) {
                p0cVar.e1(2, true);
            } else if (yd2Var.getMessageObject().Q3()) {
                p0cVar.e1(3, true);
            } else {
                p0cVar.e1(1, true);
            }
        }
    }

    @Override // e6d
    public final void i(int i, int i2) {
        p0c p0cVar = this.b;
        if (p0cVar.G1) {
            p0cVar.z0.getBackground();
            float scaleX = p0cVar.D0 != null ? (p0cVar.z0.getScaleX() - 1.0f) / (p0cVar.A1 - 1.0f) : 1.0f;
            p0cVar.z0.setTranslationX(i * scaleX);
            p0cVar.z0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        p0c p0cVar = this.b;
        switch (b) {
            case 3:
                p0cVar.u0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                p0cVar.Q0(false);
                break;
            case 5:
                txb txbVar = p0cVar.w;
                if (txbVar.j == 4294967296L) {
                    txbVar.j = 0L;
                    txbVar.k = 0L;
                    txbVar.l = 0L;
                    txbVar.m = 0L;
                    p0cVar.s1(false);
                    vxb.r1(false, false);
                }
                p0cVar.x = true;
                vxb.t1(true);
                p0cVar.e1(2, false);
                break;
            case 6:
                txb txbVar2 = p0cVar.w;
                if (vxb.b1() && vxb.I.j0.d != 0) {
                    qxb qxbVar = txbVar2.y;
                    txbVar2.j = qxbVar.d;
                    txbVar2.k = qxbVar.e;
                    txbVar2.l = qxbVar.f;
                    txbVar2.m = qxbVar.g;
                    txbVar2.n = qxbVar.h;
                    String str = qxbVar.c;
                    txbVar2.o = str;
                    float f = qxbVar.k;
                    txbVar2.p = f;
                    p0cVar.n1 = f;
                    if (str == null || "c".equals(str)) {
                        p0cVar.Y0 = null;
                    } else {
                        int size = p0cVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) p0cVar.W0.get(i2);
                                if (tL_wallPaper.pattern && txbVar2.o.equals(tL_wallPaper.slug)) {
                                    p0cVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    p0cVar.x = true;
                    p0cVar.L0[1].a(p0cVar.Y0 != null, true);
                    p0cVar.s1(false);
                    vxb.r1(false, false);
                }
                Drawable background = p0cVar.z0.getBackground();
                if (background instanceof un7) {
                    un7 un7Var = (un7) background;
                    un7Var.v(100, null);
                    boolean o = vxb.I.o();
                    float f2 = p0cVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            p0cVar.z0.getImageReceiver().W(un7Var.h);
                        }
                        k01 k01Var = p0cVar.V0;
                        if (k01Var != null) {
                            k01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        p0cVar.n1 = -f2;
                    }
                }
                k01 k01Var2 = p0cVar.V0;
                if (k01Var2 != null) {
                    k01Var2.setProgress(p0cVar.n1);
                }
                vxb.t1(true);
                p0cVar.e1(2, false);
                break;
            default:
                txb txbVar3 = p0cVar.w;
                if (txbVar3.j == 4294967296L) {
                    txbVar3.j = 0L;
                    txbVar3.k = 0L;
                    txbVar3.l = 0L;
                    txbVar3.m = 0L;
                    p0cVar.s1(false);
                    vxb.r1(false, false);
                }
                p0cVar.x = true;
                vxb.t1(true);
                p0cVar.e1(2, false);
                break;
        }
    }

    @Override // vt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        p0c p0cVar = this.b;
        if (p0cVar.D1 instanceof p6d) {
            return;
        }
        Drawable t = imageReceiver.t();
        if (!z || t == null) {
            return;
        }
        rzb rzbVar = p0cVar.a;
        bm.q(t);
        rzbVar.l(p0cVar.R0(t), t, Float.valueOf(p0cVar.n1));
        if (!z2 && p0cVar.H1 && p0cVar.y1 == null) {
            p0cVar.z0.getImageReceiver().B0 = false;
            p0cVar.o1();
            p0cVar.z0.getImageReceiver().B0 = true;
        }
        p0cVar.Y0();
    }

    @Override // pf9
    public final boolean z(View view) {
        return false;
    }

    @Override // vt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // vt5
    public final void x(int i, Drawable drawable) {
    }

    @Override // pf9
    public final void l(View view, float f, float f2) {
    }
}
