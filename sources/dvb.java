// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class dvb implements ir5, bc9, d2d, md {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nwb b;

    public /* synthetic */ dvb(nwb nwbVar, byte b) {
        this.a = b;
        this.b = nwbVar;
    }

    @Override // ir5
    public final void E(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        nwb nwbVar = this.b;
        if (nwbVar.D1 instanceof o2d) {
            return;
        }
        Drawable t = imageReceiver.t();
        if (!z || t == null) {
            return;
        }
        ovb ovbVar = nwbVar.a;
        ol.q(t);
        ovbVar.a(nwbVar.Q0(t), t, Float.valueOf(nwbVar.n1));
        if (!z2 && nwbVar.H1 && nwbVar.y1 == null) {
            nwbVar.z0.getImageReceiver().B0 = false;
            nwbVar.n1();
            nwbVar.z0.getImageReceiver().B0 = true;
        }
        nwbVar.X0();
    }

    @Override // d2d
    public final void e(int i, int i2) {
        nwb nwbVar = this.b;
        if (nwbVar.G1) {
            nwbVar.z0.getBackground();
            float scaleX = nwbVar.D0 != null ? (nwbVar.z0.getScaleX() - 1.0f) / (nwbVar.A1 - 1.0f) : 1.0f;
            nwbVar.z0.setTranslationX(i * scaleX);
            nwbVar.z0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // bc9
    public final boolean f0(View view) {
        return false;
    }

    @Override // bc9
    public final void h(float f, float f2, int i, View view) {
        if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            boolean E2 = ld2Var.E2(f);
            nwb nwbVar = this.b;
            if (!E2) {
                nwbVar.d1(2, true);
            } else if (ld2Var.getMessageObject().O3()) {
                nwbVar.d1(3, true);
            } else {
                nwbVar.d1(1, true);
            }
        }
    }

    @Override // md
    public final void n(pd pdVar, int i) {
        byte b = this.a;
        nwb nwbVar = this.b;
        switch (b) {
            case 3:
                nwbVar.u0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                nwbVar.P0(false);
                break;
            case 5:
                vtb vtbVar = nwbVar.w;
                if (vtbVar.j == 4294967296L) {
                    vtbVar.j = 0L;
                    vtbVar.k = 0L;
                    vtbVar.l = 0L;
                    vtbVar.m = 0L;
                    nwbVar.r1(false);
                    xtb.r1(false, false);
                }
                nwbVar.x = true;
                xtb.t1(true);
                nwbVar.d1(2, false);
                break;
            case 6:
                vtb vtbVar2 = nwbVar.w;
                if (xtb.a1() && xtb.I.j0.d != 0) {
                    rtb rtbVar = vtbVar2.y;
                    vtbVar2.j = rtbVar.d;
                    vtbVar2.k = rtbVar.e;
                    vtbVar2.l = rtbVar.f;
                    vtbVar2.m = rtbVar.g;
                    vtbVar2.n = rtbVar.h;
                    String str = rtbVar.c;
                    vtbVar2.o = str;
                    float f = rtbVar.k;
                    vtbVar2.p = f;
                    nwbVar.n1 = f;
                    if (str == null || "c".equals(str)) {
                        nwbVar.Y0 = null;
                    } else {
                        int size = nwbVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) nwbVar.W0.get(i2);
                                if (tL_wallPaper.pattern && vtbVar2.o.equals(tL_wallPaper.slug)) {
                                    nwbVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    nwbVar.x = true;
                    nwbVar.L0[1].a(nwbVar.Y0 != null, true);
                    nwbVar.r1(false);
                    xtb.r1(false, false);
                }
                Drawable background = nwbVar.z0.getBackground();
                if (background instanceof nl7) {
                    nl7 nl7Var = (nl7) background;
                    nl7Var.u(100, null);
                    boolean o = xtb.I.o();
                    float f2 = nwbVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            nwbVar.z0.getImageReceiver().W(nl7Var.h);
                        }
                        zz0 zz0Var = nwbVar.V0;
                        if (zz0Var != null) {
                            zz0Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        nwbVar.n1 = -f2;
                    }
                }
                zz0 zz0Var2 = nwbVar.V0;
                if (zz0Var2 != null) {
                    zz0Var2.setProgress(nwbVar.n1);
                }
                xtb.t1(true);
                nwbVar.d1(2, false);
                break;
            default:
                vtb vtbVar3 = nwbVar.w;
                if (vtbVar3.j == 4294967296L) {
                    vtbVar3.j = 0L;
                    vtbVar3.k = 0L;
                    vtbVar3.l = 0L;
                    vtbVar3.m = 0L;
                    nwbVar.r1(false);
                    xtb.r1(false, false);
                }
                nwbVar.x = true;
                xtb.t1(true);
                nwbVar.d1(2, false);
                break;
        }
    }

    @Override // ir5
    public final void w(ImageReceiver imageReceiver) {
    }

    @Override // ir5
    public final void H(int i, Drawable drawable) {
    }

    @Override // bc9
    public final void J(View view, float f, float f2) {
    }
}
