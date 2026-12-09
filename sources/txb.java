// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class txb implements bt5, we9, v4d, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dzb b;

    public /* synthetic */ txb(dzb dzbVar, byte b) {
        this.a = b;
        this.b = dzbVar;
    }

    @Override // bt5
    public final void a0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        dzb dzbVar = this.b;
        if (dzbVar.D1 instanceof g5d) {
            return;
        }
        Drawable t = imageReceiver.t();
        if (!z || t == null) {
            return;
        }
        eyb eybVar = dzbVar.a;
        bm.q(t);
        eybVar.a(dzbVar.Q0(t), t, Float.valueOf(dzbVar.n1));
        if (!z2 && dzbVar.H1 && dzbVar.y1 == null) {
            dzbVar.z0.getImageReceiver().B0 = false;
            dzbVar.n1();
            dzbVar.z0.getImageReceiver().B0 = true;
        }
        dzbVar.X0();
    }

    @Override // we9
    public final void c(float f, float f2, int i, View view) {
        if (view instanceof vd2) {
            vd2 vd2Var = (vd2) view;
            boolean C2 = vd2Var.C2(f);
            dzb dzbVar = this.b;
            if (!C2) {
                dzbVar.d1(2, true);
            } else if (vd2Var.getMessageObject().P3()) {
                dzbVar.d1(3, true);
            } else {
                dzbVar.d1(1, true);
            }
        }
    }

    @Override // v4d
    public final void e(int i, int i2) {
        dzb dzbVar = this.b;
        if (dzbVar.G1) {
            dzbVar.z0.getBackground();
            float scaleX = dzbVar.D0 != null ? (dzbVar.z0.getScaleX() - 1.0f) / (dzbVar.A1 - 1.0f) : 1.0f;
            dzbVar.z0.setTranslationX(i * scaleX);
            dzbVar.z0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // vd
    public final void m(de deVar, int i) {
        byte b = this.a;
        dzb dzbVar = this.b;
        switch (b) {
            case 3:
                dzbVar.u0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                dzbVar.P0(false);
                break;
            case 5:
                lwb lwbVar = dzbVar.w;
                if (lwbVar.j == 4294967296L) {
                    lwbVar.j = 0L;
                    lwbVar.k = 0L;
                    lwbVar.l = 0L;
                    lwbVar.m = 0L;
                    dzbVar.r1(false);
                    nwb.t1(false, false);
                }
                dzbVar.x = true;
                nwb.v1(true);
                dzbVar.d1(2, false);
                break;
            case 6:
                lwb lwbVar2 = dzbVar.w;
                if (nwb.c1() && nwb.I.j0.d != 0) {
                    hwb hwbVar = lwbVar2.y;
                    lwbVar2.j = hwbVar.d;
                    lwbVar2.k = hwbVar.e;
                    lwbVar2.l = hwbVar.f;
                    lwbVar2.m = hwbVar.g;
                    lwbVar2.n = hwbVar.h;
                    String str = hwbVar.c;
                    lwbVar2.o = str;
                    float f = hwbVar.k;
                    lwbVar2.p = f;
                    dzbVar.n1 = f;
                    if (str == null || "c".equals(str)) {
                        dzbVar.Y0 = null;
                    } else {
                        int size = dzbVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) dzbVar.W0.get(i2);
                                if (tL_wallPaper.pattern && lwbVar2.o.equals(tL_wallPaper.slug)) {
                                    dzbVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    dzbVar.x = true;
                    dzbVar.L0[1].a(dzbVar.Y0 != null, true);
                    dzbVar.r1(false);
                    nwb.t1(false, false);
                }
                Drawable background = dzbVar.z0.getBackground();
                if (background instanceof kn7) {
                    kn7 kn7Var = (kn7) background;
                    kn7Var.u(100, null);
                    boolean o = nwb.I.o();
                    float f2 = dzbVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            dzbVar.z0.getImageReceiver().W(kn7Var.h);
                        }
                        k01 k01Var = dzbVar.V0;
                        if (k01Var != null) {
                            k01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        dzbVar.n1 = -f2;
                    }
                }
                k01 k01Var2 = dzbVar.V0;
                if (k01Var2 != null) {
                    k01Var2.setProgress(dzbVar.n1);
                }
                nwb.v1(true);
                dzbVar.d1(2, false);
                break;
            default:
                lwb lwbVar3 = dzbVar.w;
                if (lwbVar3.j == 4294967296L) {
                    lwbVar3.j = 0L;
                    lwbVar3.k = 0L;
                    lwbVar3.l = 0L;
                    lwbVar3.m = 0L;
                    dzbVar.r1(false);
                    nwb.t1(false, false);
                }
                dzbVar.x = true;
                nwb.v1(true);
                dzbVar.d1(2, false);
                break;
        }
    }

    @Override // we9
    public final boolean p0(View view) {
        return false;
    }

    @Override // bt5
    public final void K(ImageReceiver imageReceiver) {
    }

    @Override // bt5
    public final void z0(int i, Drawable drawable) {
    }

    @Override // we9
    public final void Q(View view, float f, float f2) {
    }
}
