// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mzb implements xt5, sf9, o6d, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w0c b;

    public /* synthetic */ mzb(w0c w0cVar, byte b) {
        this.a = b;
        this.b = w0cVar;
    }

    @Override // sf9
    public final void g(float f, float f2, int i, View view) {
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            boolean E2 = yd2Var.E2(f);
            w0c w0cVar = this.b;
            if (!E2) {
                w0cVar.e1(2, true);
            } else if (yd2Var.getMessageObject().Q3()) {
                w0cVar.e1(3, true);
            } else {
                w0cVar.e1(1, true);
            }
        }
    }

    @Override // o6d
    public final void i(int i, int i2) {
        w0c w0cVar = this.b;
        if (w0cVar.G1) {
            w0cVar.z0.getBackground();
            float scaleX = w0cVar.D0 != null ? (w0cVar.z0.getScaleX() - 1.0f) / (w0cVar.A1 - 1.0f) : 1.0f;
            w0cVar.z0.setTranslationX(i * scaleX);
            w0cVar.z0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        w0c w0cVar = this.b;
        switch (b) {
            case 3:
                w0cVar.u0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                w0cVar.Q0(false);
                break;
            case 5:
                ayb aybVar = w0cVar.w;
                if (aybVar.j == 4294967296L) {
                    aybVar.j = 0L;
                    aybVar.k = 0L;
                    aybVar.l = 0L;
                    aybVar.m = 0L;
                    w0cVar.s1(false);
                    cyb.r1(false, false);
                }
                w0cVar.x = true;
                cyb.t1(true);
                w0cVar.e1(2, false);
                break;
            case 6:
                ayb aybVar2 = w0cVar.w;
                if (cyb.b1() && cyb.I.j0.d != 0) {
                    xxb xxbVar = aybVar2.y;
                    aybVar2.j = xxbVar.d;
                    aybVar2.k = xxbVar.e;
                    aybVar2.l = xxbVar.f;
                    aybVar2.m = xxbVar.g;
                    aybVar2.n = xxbVar.h;
                    String str = xxbVar.c;
                    aybVar2.o = str;
                    float f = xxbVar.k;
                    aybVar2.p = f;
                    w0cVar.n1 = f;
                    if (str == null || "c".equals(str)) {
                        w0cVar.Y0 = null;
                    } else {
                        int size = w0cVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) w0cVar.W0.get(i2);
                                if (tL_wallPaper.pattern && aybVar2.o.equals(tL_wallPaper.slug)) {
                                    w0cVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    w0cVar.x = true;
                    w0cVar.L0[1].a(w0cVar.Y0 != null, true);
                    w0cVar.s1(false);
                    cyb.r1(false, false);
                }
                Drawable background = w0cVar.z0.getBackground();
                if (background instanceof xn7) {
                    xn7 xn7Var = (xn7) background;
                    xn7Var.v(100, null);
                    boolean o = cyb.I.o();
                    float f2 = w0cVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            w0cVar.z0.getImageReceiver().W(xn7Var.h);
                        }
                        k01 k01Var = w0cVar.V0;
                        if (k01Var != null) {
                            k01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        w0cVar.n1 = -f2;
                    }
                }
                k01 k01Var2 = w0cVar.V0;
                if (k01Var2 != null) {
                    k01Var2.setProgress(w0cVar.n1);
                }
                cyb.t1(true);
                w0cVar.e1(2, false);
                break;
            default:
                ayb aybVar3 = w0cVar.w;
                if (aybVar3.j == 4294967296L) {
                    aybVar3.j = 0L;
                    aybVar3.k = 0L;
                    aybVar3.l = 0L;
                    aybVar3.m = 0L;
                    w0cVar.s1(false);
                    cyb.r1(false, false);
                }
                w0cVar.x = true;
                cyb.t1(true);
                w0cVar.e1(2, false);
                break;
        }
    }

    @Override // xt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        w0c w0cVar = this.b;
        if (w0cVar.D1 instanceof z6d) {
            return;
        }
        Drawable t = imageReceiver.t();
        if (!z || t == null) {
            return;
        }
        yzb yzbVar = w0cVar.a;
        bm.q(t);
        yzbVar.l(w0cVar.R0(t), t, Float.valueOf(w0cVar.n1));
        if (!z2 && w0cVar.H1 && w0cVar.y1 == null) {
            w0cVar.z0.getImageReceiver().B0 = false;
            w0cVar.o1();
            w0cVar.z0.getImageReceiver().B0 = true;
        }
        w0cVar.Y0();
    }

    @Override // sf9
    public final boolean z(View view) {
        return false;
    }

    @Override // xt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // xt5
    public final void x(int i, Drawable drawable) {
    }

    @Override // sf9
    public final void l(View view, float f, float f2) {
    }
}
