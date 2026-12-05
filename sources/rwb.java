// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rwb implements qr5, id9, t3d, nd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cyb b;

    public /* synthetic */ rwb(cyb cybVar, byte b) {
        this.a = b;
        this.b = cybVar;
    }

    @Override // qr5
    public final void b0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        cyb cybVar = this.b;
        if (cybVar.D1 instanceof d4d) {
            return;
        }
        Drawable t = imageReceiver.t();
        if (!z || t == null) {
            return;
        }
        dxb dxbVar = cybVar.a;
        pl.q(t);
        dxbVar.a(cybVar.Q0(t), t, Float.valueOf(cybVar.n1));
        if (!z2 && cybVar.H1 && cybVar.y1 == null) {
            cybVar.z0.getImageReceiver().B0 = false;
            cybVar.n1();
            cybVar.z0.getImageReceiver().B0 = true;
        }
        cybVar.X0();
    }

    @Override // t3d
    public final void e(int i, int i2) {
        cyb cybVar = this.b;
        if (cybVar.G1) {
            cybVar.z0.getBackground();
            float scaleX = cybVar.D0 != null ? (cybVar.z0.getScaleX() - 1.0f) / (cybVar.A1 - 1.0f) : 1.0f;
            cybVar.z0.setTranslationX(i * scaleX);
            cybVar.z0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // id9
    public final boolean e0(View view) {
        return false;
    }

    @Override // id9
    public final void f(float f, float f2, int i, View view) {
        if (view instanceof ld2) {
            ld2 ld2Var = (ld2) view;
            boolean E2 = ld2Var.E2(f);
            cyb cybVar = this.b;
            if (!E2) {
                cybVar.d1(2, true);
            } else if (ld2Var.getMessageObject().P3()) {
                cybVar.d1(3, true);
            } else {
                cybVar.d1(1, true);
            }
        }
    }

    @Override // nd
    public final void n(qd qdVar, int i) {
        byte b = this.a;
        cyb cybVar = this.b;
        switch (b) {
            case 3:
                cybVar.u0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                cybVar.P0(false);
                break;
            case 5:
                jvb jvbVar = cybVar.w;
                if (jvbVar.j == 4294967296L) {
                    jvbVar.j = 0L;
                    jvbVar.k = 0L;
                    jvbVar.l = 0L;
                    jvbVar.m = 0L;
                    cybVar.r1(false);
                    lvb.r1(false, false);
                }
                cybVar.x = true;
                lvb.t1(true);
                cybVar.d1(2, false);
                break;
            case 6:
                jvb jvbVar2 = cybVar.w;
                if (lvb.a1() && lvb.I.j0.d != 0) {
                    gvb gvbVar = jvbVar2.y;
                    jvbVar2.j = gvbVar.d;
                    jvbVar2.k = gvbVar.e;
                    jvbVar2.l = gvbVar.f;
                    jvbVar2.m = gvbVar.g;
                    jvbVar2.n = gvbVar.h;
                    String str = gvbVar.c;
                    jvbVar2.o = str;
                    float f = gvbVar.k;
                    jvbVar2.p = f;
                    cybVar.n1 = f;
                    if (str == null || "c".equals(str)) {
                        cybVar.Y0 = null;
                    } else {
                        int size = cybVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) cybVar.W0.get(i2);
                                if (tL_wallPaper.pattern && jvbVar2.o.equals(tL_wallPaper.slug)) {
                                    cybVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    cybVar.x = true;
                    cybVar.L0[1].a(cybVar.Y0 != null, true);
                    cybVar.r1(false);
                    lvb.r1(false, false);
                }
                Drawable background = cybVar.z0.getBackground();
                if (background instanceof yl7) {
                    yl7 yl7Var = (yl7) background;
                    yl7Var.u(100, null);
                    boolean o = lvb.I.o();
                    float f2 = cybVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            cybVar.z0.getImageReceiver().W(yl7Var.h);
                        }
                        a01 a01Var = cybVar.V0;
                        if (a01Var != null) {
                            a01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        cybVar.n1 = -f2;
                    }
                }
                a01 a01Var2 = cybVar.V0;
                if (a01Var2 != null) {
                    a01Var2.setProgress(cybVar.n1);
                }
                lvb.t1(true);
                cybVar.d1(2, false);
                break;
            default:
                jvb jvbVar3 = cybVar.w;
                if (jvbVar3.j == 4294967296L) {
                    jvbVar3.j = 0L;
                    jvbVar3.k = 0L;
                    jvbVar3.l = 0L;
                    jvbVar3.m = 0L;
                    cybVar.r1(false);
                    lvb.r1(false, false);
                }
                cybVar.x = true;
                lvb.t1(true);
                cybVar.d1(2, false);
                break;
        }
    }

    @Override // qr5
    public final void L(ImageReceiver imageReceiver) {
    }

    @Override // qr5
    public final void z0(int i, Drawable drawable) {
    }

    @Override // id9
    public final void H(View view, float f, float f2) {
    }
}
