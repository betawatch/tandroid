// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kub implements nq5, jb9, f1d, ed {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uvb b;

    public /* synthetic */ kub(uvb uvbVar, byte b) {
        this.a = b;
        this.b = uvbVar;
    }

    @Override // nq5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        uvb uvbVar = this.b;
        if (uvbVar.D1 instanceof p1d) {
            return;
        }
        Drawable t = imageReceiver.t();
        if (!z || t == null) {
            return;
        }
        vub vubVar = uvbVar.a;
        gl.q(t);
        vubVar.a(uvbVar.Q0(t), t, Float.valueOf(uvbVar.n1));
        if (!z2 && uvbVar.H1 && uvbVar.y1 == null) {
            uvbVar.z0.getImageReceiver().B0 = false;
            uvbVar.n1();
            uvbVar.z0.getImageReceiver().B0 = true;
        }
        uvbVar.X0();
    }

    @Override // f1d
    public final void e(int i, int i2) {
        uvb uvbVar = this.b;
        if (uvbVar.G1) {
            uvbVar.z0.getBackground();
            float scaleX = uvbVar.D0 != null ? (uvbVar.z0.getScaleX() - 1.0f) / (uvbVar.A1 - 1.0f) : 1.0f;
            uvbVar.z0.setTranslationX(i * scaleX);
            uvbVar.z0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // jb9
    public final boolean f0(View view) {
        return false;
    }

    @Override // jb9
    public final void h(float f, float f2, int i, View view) {
        if (view instanceof yc2) {
            yc2 yc2Var = (yc2) view;
            boolean E2 = yc2Var.E2(f);
            uvb uvbVar = this.b;
            if (!E2) {
                uvbVar.d1(2, true);
            } else if (yc2Var.getMessageObject().O3()) {
                uvbVar.d1(3, true);
            } else {
                uvbVar.d1(1, true);
            }
        }
    }

    @Override // ed
    public final void r(hd hdVar, int i) {
        byte b = this.a;
        uvb uvbVar = this.b;
        switch (b) {
            case 3:
                uvbVar.u0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                uvbVar.P0(false);
                break;
            case 5:
                ctb ctbVar = uvbVar.w;
                if (ctbVar.j == 4294967296L) {
                    ctbVar.j = 0L;
                    ctbVar.k = 0L;
                    ctbVar.l = 0L;
                    ctbVar.m = 0L;
                    uvbVar.r1(false);
                    etb.r1(false, false);
                }
                uvbVar.x = true;
                etb.t1(true);
                uvbVar.d1(2, false);
                break;
            case 6:
                ctb ctbVar2 = uvbVar.w;
                if (etb.a1() && etb.I.j0.d != 0) {
                    zsb zsbVar = ctbVar2.y;
                    ctbVar2.j = zsbVar.d;
                    ctbVar2.k = zsbVar.e;
                    ctbVar2.l = zsbVar.f;
                    ctbVar2.m = zsbVar.g;
                    ctbVar2.n = zsbVar.h;
                    String str = zsbVar.c;
                    ctbVar2.o = str;
                    float f = zsbVar.k;
                    ctbVar2.p = f;
                    uvbVar.n1 = f;
                    if (str == null || "c".equals(str)) {
                        uvbVar.Y0 = null;
                    } else {
                        int size = uvbVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) uvbVar.W0.get(i2);
                                if (tL_wallPaper.pattern && ctbVar2.o.equals(tL_wallPaper.slug)) {
                                    uvbVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    uvbVar.x = true;
                    uvbVar.L0[1].a(uvbVar.Y0 != null, true);
                    uvbVar.r1(false);
                    etb.r1(false, false);
                }
                Drawable background = uvbVar.z0.getBackground();
                if (background instanceof tk7) {
                    tk7 tk7Var = (tk7) background;
                    tk7Var.r(100, null);
                    boolean o = etb.I.o();
                    float f2 = uvbVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            uvbVar.z0.getImageReceiver().W(tk7Var.k);
                        }
                        nz0 nz0Var = uvbVar.V0;
                        if (nz0Var != null) {
                            nz0Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        uvbVar.n1 = -f2;
                    }
                }
                nz0 nz0Var2 = uvbVar.V0;
                if (nz0Var2 != null) {
                    nz0Var2.setProgress(uvbVar.n1);
                }
                etb.t1(true);
                uvbVar.d1(2, false);
                break;
            default:
                ctb ctbVar3 = uvbVar.w;
                if (ctbVar3.j == 4294967296L) {
                    ctbVar3.j = 0L;
                    ctbVar3.k = 0L;
                    ctbVar3.l = 0L;
                    ctbVar3.m = 0L;
                    uvbVar.r1(false);
                    etb.r1(false, false);
                }
                uvbVar.x = true;
                etb.t1(true);
                uvbVar.d1(2, false);
                break;
        }
    }

    @Override // nq5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // nq5
    public final void B0(int i, Drawable drawable) {
    }

    @Override // jb9
    public final void H(View view, float f, float f2) {
    }
}
