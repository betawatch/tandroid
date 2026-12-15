// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class qzb implements au5, vf9, s6d, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1c b;

    public /* synthetic */ qzb(a1c a1cVar, byte b) {
        this.a = b;
        this.b = a1cVar;
    }

    @Override // vf9
    public final void g(float f, float f2, int i, View view) {
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            boolean E2 = yd2Var.E2(f);
            a1c a1cVar = this.b;
            if (!E2) {
                a1cVar.e1(2, true);
            } else if (yd2Var.getMessageObject().Q3()) {
                a1cVar.e1(3, true);
            } else {
                a1cVar.e1(1, true);
            }
        }
    }

    @Override // s6d
    public final void i(int i, int i2) {
        a1c a1cVar = this.b;
        if (a1cVar.G1) {
            a1cVar.z0.getBackground();
            float scaleX = a1cVar.D0 != null ? (a1cVar.z0.getScaleX() - 1.0f) / (a1cVar.A1 - 1.0f) : 1.0f;
            a1cVar.z0.setTranslationX(i * scaleX);
            a1cVar.z0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        a1c a1cVar = this.b;
        switch (b) {
            case 3:
                a1cVar.u0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                a1cVar.Q0(false);
                break;
            case 5:
                eyb eybVar = a1cVar.w;
                if (eybVar.j == 4294967296L) {
                    eybVar.j = 0L;
                    eybVar.k = 0L;
                    eybVar.l = 0L;
                    eybVar.m = 0L;
                    a1cVar.s1(false);
                    gyb.r1(false, false);
                }
                a1cVar.x = true;
                gyb.t1(true);
                a1cVar.e1(2, false);
                break;
            case 6:
                eyb eybVar2 = a1cVar.w;
                if (gyb.b1() && gyb.I.j0.d != 0) {
                    byb bybVar = eybVar2.y;
                    eybVar2.j = bybVar.d;
                    eybVar2.k = bybVar.e;
                    eybVar2.l = bybVar.f;
                    eybVar2.m = bybVar.g;
                    eybVar2.n = bybVar.h;
                    String str = bybVar.c;
                    eybVar2.o = str;
                    float f = bybVar.k;
                    eybVar2.p = f;
                    a1cVar.n1 = f;
                    if (str == null || "c".equals(str)) {
                        a1cVar.Y0 = null;
                    } else {
                        int size = a1cVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) a1cVar.W0.get(i2);
                                if (tL_wallPaper.pattern && eybVar2.o.equals(tL_wallPaper.slug)) {
                                    a1cVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    a1cVar.x = true;
                    a1cVar.L0[1].a(a1cVar.Y0 != null, true);
                    a1cVar.s1(false);
                    gyb.r1(false, false);
                }
                Drawable background = a1cVar.z0.getBackground();
                if (background instanceof ao7) {
                    ao7 ao7Var = (ao7) background;
                    ao7Var.v(100, null);
                    boolean o = gyb.I.o();
                    float f2 = a1cVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            a1cVar.z0.getImageReceiver().W(ao7Var.h);
                        }
                        k01 k01Var = a1cVar.V0;
                        if (k01Var != null) {
                            k01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        a1cVar.n1 = -f2;
                    }
                }
                k01 k01Var2 = a1cVar.V0;
                if (k01Var2 != null) {
                    k01Var2.setProgress(a1cVar.n1);
                }
                gyb.t1(true);
                a1cVar.e1(2, false);
                break;
            default:
                eyb eybVar3 = a1cVar.w;
                if (eybVar3.j == 4294967296L) {
                    eybVar3.j = 0L;
                    eybVar3.k = 0L;
                    eybVar3.l = 0L;
                    eybVar3.m = 0L;
                    a1cVar.s1(false);
                    gyb.r1(false, false);
                }
                a1cVar.x = true;
                gyb.t1(true);
                a1cVar.e1(2, false);
                break;
        }
    }

    @Override // au5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        a1c a1cVar = this.b;
        if (a1cVar.D1 instanceof d7d) {
            return;
        }
        Drawable t = imageReceiver.t();
        if (!z || t == null) {
            return;
        }
        c0c c0cVar = a1cVar.a;
        bm.q(t);
        c0cVar.l(a1cVar.R0(t), t, Float.valueOf(a1cVar.n1));
        if (!z2 && a1cVar.H1 && a1cVar.y1 == null) {
            a1cVar.z0.getImageReceiver().B0 = false;
            a1cVar.o1();
            a1cVar.z0.getImageReceiver().B0 = true;
        }
        a1cVar.Y0();
    }

    @Override // vf9
    public final boolean z(View view) {
        return false;
    }

    @Override // au5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // au5
    public final void x(int i, Drawable drawable) {
    }

    @Override // vf9
    public final void l(View view, float f, float f2) {
    }
}
