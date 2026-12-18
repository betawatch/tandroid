// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class u7c implements uy5, qm9, ahd, wd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f9c b;

    public /* synthetic */ u7c(f9c f9cVar, byte b) {
        this.a = b;
        this.b = f9cVar;
    }

    @Override // qm9
    public final boolean J(View view) {
        return false;
    }

    @Override // ahd
    public final void d(int i, int i2) {
        f9c f9cVar = this.b;
        if (f9cVar.J1) {
            f9cVar.C0.getBackground();
            float scaleX = f9cVar.G0 != null ? (f9cVar.C0.getScaleX() - 1.0f) / (f9cVar.D1 - 1.0f) : 1.0f;
            f9cVar.C0.setTranslationX(i * scaleX);
            f9cVar.C0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // qm9
    public final void f(float f, float f2, int i, View view) {
        if (view instanceof bf2) {
            bf2 bf2Var = (bf2) view;
            boolean F2 = bf2Var.F2(f);
            f9c f9cVar = this.b;
            if (!F2) {
                f9cVar.l1(2, true);
            } else if (bf2Var.getMessageObject().T3()) {
                f9cVar.l1(3, true);
            } else {
                f9cVar.l1(1, true);
            }
        }
    }

    @Override // wd
    public final void p(ee eeVar, int i) {
        byte b = this.a;
        f9c f9cVar = this.b;
        switch (b) {
            case 3:
                f9cVar.x0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                f9cVar.X0(false);
                break;
            case 5:
                h6c h6cVar = f9cVar.w;
                if (h6cVar.j == 4294967296L) {
                    h6cVar.j = 0L;
                    h6cVar.k = 0L;
                    h6cVar.l = 0L;
                    h6cVar.m = 0L;
                    f9cVar.z1(false);
                    j6c.r1(false, false);
                }
                f9cVar.x = true;
                j6c.t1(true);
                f9cVar.l1(2, false);
                break;
            case 6:
                h6c h6cVar2 = f9cVar.w;
                if (j6c.b1() && j6c.I.m0.d != 0) {
                    e6c e6cVar = h6cVar2.y;
                    h6cVar2.j = e6cVar.d;
                    h6cVar2.k = e6cVar.e;
                    h6cVar2.l = e6cVar.f;
                    h6cVar2.m = e6cVar.g;
                    h6cVar2.n = e6cVar.h;
                    String str = e6cVar.c;
                    h6cVar2.o = str;
                    float f = e6cVar.k;
                    h6cVar2.p = f;
                    f9cVar.q1 = f;
                    if (str == null || "c".equals(str)) {
                        f9cVar.b1 = null;
                    } else {
                        int size = f9cVar.Z0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) f9cVar.Z0.get(i2);
                                if (tL_wallPaper.pattern && h6cVar2.o.equals(tL_wallPaper.slug)) {
                                    f9cVar.b1 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    f9cVar.x = true;
                    f9cVar.O0[1].a(f9cVar.b1 != null, true);
                    f9cVar.z1(false);
                    j6c.r1(false, false);
                }
                Drawable background = f9cVar.C0.getBackground();
                if (background instanceof rt7) {
                    rt7 rt7Var = (rt7) background;
                    rt7Var.v(100, null);
                    boolean o = j6c.I.o();
                    float f2 = f9cVar.q1;
                    if (o) {
                        if (f2 < 0.0f) {
                            f9cVar.C0.getImageReceiver().V(rt7Var.h);
                        }
                        a11 a11Var = f9cVar.Y0;
                        if (a11Var != null) {
                            a11Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        f9cVar.q1 = -f2;
                    }
                }
                a11 a11Var2 = f9cVar.Y0;
                if (a11Var2 != null) {
                    a11Var2.setProgress(f9cVar.q1);
                }
                j6c.t1(true);
                f9cVar.l1(2, false);
                break;
            default:
                h6c h6cVar3 = f9cVar.w;
                if (h6cVar3.j == 4294967296L) {
                    h6cVar3.j = 0L;
                    h6cVar3.k = 0L;
                    h6cVar3.l = 0L;
                    h6cVar3.m = 0L;
                    f9cVar.z1(false);
                    j6c.r1(false, false);
                }
                f9cVar.x = true;
                j6c.t1(true);
                f9cVar.l1(2, false);
                break;
        }
    }

    @Override // uy5
    public final void u(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        f9c f9cVar = this.b;
        if (f9cVar.G1 instanceof lhd) {
            return;
        }
        Drawable s = imageReceiver.s();
        if (!z || s == null) {
            return;
        }
        g8c g8cVar = f9cVar.a;
        cm.q(s);
        g8cVar.l(f9cVar.Y0(s), s, Float.valueOf(f9cVar.q1));
        if (!z2 && f9cVar.K1 && f9cVar.B1 == null) {
            f9cVar.C0.getImageReceiver().E0 = false;
            f9cVar.v1();
            f9cVar.C0.getImageReceiver().E0 = true;
        }
        f9cVar.f1();
    }

    @Override // uy5
    public final void l(ImageReceiver imageReceiver) {
    }

    @Override // uy5
    public final void E(int i, Drawable drawable) {
    }

    @Override // qm9
    public final void y(View view, float f, float f2) {
    }
}
