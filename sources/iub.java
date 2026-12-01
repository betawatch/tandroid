// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iub implements oq5, ib9, e1d, ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;

    public /* synthetic */ iub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override // oq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        svb svbVar = this.b;
        if (svbVar.D1 instanceof o1d) {
            return;
        }
        Drawable t = imageReceiver.t();
        if (!z || t == null) {
            return;
        }
        tub tubVar = svbVar.a;
        gl.q(t);
        tubVar.a(svbVar.P0(t), t, Float.valueOf(svbVar.n1));
        if (!z2 && svbVar.H1 && svbVar.y1 == null) {
            svbVar.z0.getImageReceiver().B0 = false;
            svbVar.m1();
            svbVar.z0.getImageReceiver().B0 = true;
        }
        svbVar.W0();
    }

    @Override // ib9
    public final boolean f0(View view) {
        return false;
    }

    @Override // ib9
    public final void h(float f, float f2, int i, View view) {
        if (view instanceof yc2) {
            yc2 yc2Var = (yc2) view;
            boolean E2 = yc2Var.E2(f);
            svb svbVar = this.b;
            if (!E2) {
                svbVar.c1(2, true);
            } else if (yc2Var.getMessageObject().O3()) {
                svbVar.c1(3, true);
            } else {
                svbVar.c1(1, true);
            }
        }
    }

    @Override // e1d
    public final void i(int i, int i2) {
        svb svbVar = this.b;
        if (svbVar.G1) {
            svbVar.z0.getBackground();
            float scaleX = svbVar.D0 != null ? (svbVar.z0.getScaleX() - 1.0f) / (svbVar.A1 - 1.0f) : 1.0f;
            svbVar.z0.setTranslationX(i * scaleX);
            svbVar.z0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 3:
                svbVar.u0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                svbVar.O0(false);
                break;
            case 5:
                atb atbVar = svbVar.w;
                if (atbVar.j == 4294967296L) {
                    atbVar.j = 0L;
                    atbVar.k = 0L;
                    atbVar.l = 0L;
                    atbVar.m = 0L;
                    svbVar.q1(false);
                    ctb.r1(false, false);
                }
                svbVar.x = true;
                ctb.t1(true);
                svbVar.c1(2, false);
                break;
            case 6:
                atb atbVar2 = svbVar.w;
                if (ctb.a1() && ctb.I.j0.d != 0) {
                    xsb xsbVar = atbVar2.y;
                    atbVar2.j = xsbVar.d;
                    atbVar2.k = xsbVar.e;
                    atbVar2.l = xsbVar.f;
                    atbVar2.m = xsbVar.g;
                    atbVar2.n = xsbVar.h;
                    String str = xsbVar.c;
                    atbVar2.o = str;
                    float f = xsbVar.k;
                    atbVar2.p = f;
                    svbVar.n1 = f;
                    if (str == null || "c".equals(str)) {
                        svbVar.Y0 = null;
                    } else {
                        int size = svbVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) svbVar.W0.get(i2);
                                if (tL_wallPaper.pattern && atbVar2.o.equals(tL_wallPaper.slug)) {
                                    svbVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    svbVar.x = true;
                    svbVar.L0[1].a(svbVar.Y0 != null, true);
                    svbVar.q1(false);
                    ctb.r1(false, false);
                }
                Drawable background = svbVar.z0.getBackground();
                if (background instanceof tk7) {
                    tk7 tk7Var = (tk7) background;
                    tk7Var.r(100, null);
                    boolean o = ctb.I.o();
                    float f2 = svbVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            svbVar.z0.getImageReceiver().W(tk7Var.k);
                        }
                        nz0 nz0Var = svbVar.V0;
                        if (nz0Var != null) {
                            nz0Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        svbVar.n1 = -f2;
                    }
                }
                nz0 nz0Var2 = svbVar.V0;
                if (nz0Var2 != null) {
                    nz0Var2.setProgress(svbVar.n1);
                }
                ctb.t1(true);
                svbVar.c1(2, false);
                break;
            default:
                atb atbVar3 = svbVar.w;
                if (atbVar3.j == 4294967296L) {
                    atbVar3.j = 0L;
                    atbVar3.k = 0L;
                    atbVar3.l = 0L;
                    atbVar3.m = 0L;
                    svbVar.q1(false);
                    ctb.r1(false, false);
                }
                svbVar.x = true;
                ctb.t1(true);
                svbVar.c1(2, false);
                break;
        }
    }

    @Override // oq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // oq5
    public final void B0(int i, Drawable drawable) {
    }

    @Override // ib9
    public final void H(View view, float f, float f2) {
    }
}
