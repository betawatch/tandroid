// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ozb implements yt5, tf9, q6d, vd {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y0c b;

    public /* synthetic */ ozb(y0c y0cVar, byte b) {
        this.a = b;
        this.b = y0cVar;
    }

    @Override // tf9
    public final void g(float f, float f2, int i, View view) {
        if (view instanceof yd2) {
            yd2 yd2Var = (yd2) view;
            boolean E2 = yd2Var.E2(f);
            y0c y0cVar = this.b;
            if (!E2) {
                y0cVar.e1(2, true);
            } else if (yd2Var.getMessageObject().Q3()) {
                y0cVar.e1(3, true);
            } else {
                y0cVar.e1(1, true);
            }
        }
    }

    @Override // q6d
    public final void i(int i, int i2) {
        y0c y0cVar = this.b;
        if (y0cVar.G1) {
            y0cVar.z0.getBackground();
            float scaleX = y0cVar.D0 != null ? (y0cVar.z0.getScaleX() - 1.0f) / (y0cVar.A1 - 1.0f) : 1.0f;
            y0cVar.z0.setTranslationX(i * scaleX);
            y0cVar.z0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // vd
    public final void o(de deVar, int i) {
        byte b = this.a;
        y0c y0cVar = this.b;
        switch (b) {
            case 3:
                y0cVar.u0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                y0cVar.Q0(false);
                break;
            case 5:
                cyb cybVar = y0cVar.w;
                if (cybVar.j == 4294967296L) {
                    cybVar.j = 0L;
                    cybVar.k = 0L;
                    cybVar.l = 0L;
                    cybVar.m = 0L;
                    y0cVar.s1(false);
                    eyb.r1(false, false);
                }
                y0cVar.x = true;
                eyb.t1(true);
                y0cVar.e1(2, false);
                break;
            case 6:
                cyb cybVar2 = y0cVar.w;
                if (eyb.b1() && eyb.I.j0.d != 0) {
                    zxb zxbVar = cybVar2.y;
                    cybVar2.j = zxbVar.d;
                    cybVar2.k = zxbVar.e;
                    cybVar2.l = zxbVar.f;
                    cybVar2.m = zxbVar.g;
                    cybVar2.n = zxbVar.h;
                    String str = zxbVar.c;
                    cybVar2.o = str;
                    float f = zxbVar.k;
                    cybVar2.p = f;
                    y0cVar.n1 = f;
                    if (str == null || "c".equals(str)) {
                        y0cVar.Y0 = null;
                    } else {
                        int size = y0cVar.W0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) y0cVar.W0.get(i2);
                                if (tL_wallPaper.pattern && cybVar2.o.equals(tL_wallPaper.slug)) {
                                    y0cVar.Y0 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    y0cVar.x = true;
                    y0cVar.L0[1].a(y0cVar.Y0 != null, true);
                    y0cVar.s1(false);
                    eyb.r1(false, false);
                }
                Drawable background = y0cVar.z0.getBackground();
                if (background instanceof yn7) {
                    yn7 yn7Var = (yn7) background;
                    yn7Var.v(100, null);
                    boolean o = eyb.I.o();
                    float f2 = y0cVar.n1;
                    if (o) {
                        if (f2 < 0.0f) {
                            y0cVar.z0.getImageReceiver().W(yn7Var.h);
                        }
                        k01 k01Var = y0cVar.V0;
                        if (k01Var != null) {
                            k01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        y0cVar.n1 = -f2;
                    }
                }
                k01 k01Var2 = y0cVar.V0;
                if (k01Var2 != null) {
                    k01Var2.setProgress(y0cVar.n1);
                }
                eyb.t1(true);
                y0cVar.e1(2, false);
                break;
            default:
                cyb cybVar3 = y0cVar.w;
                if (cybVar3.j == 4294967296L) {
                    cybVar3.j = 0L;
                    cybVar3.k = 0L;
                    cybVar3.l = 0L;
                    cybVar3.m = 0L;
                    y0cVar.s1(false);
                    eyb.r1(false, false);
                }
                y0cVar.x = true;
                eyb.t1(true);
                y0cVar.e1(2, false);
                break;
        }
    }

    @Override // yt5
    public final void t(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        y0c y0cVar = this.b;
        if (y0cVar.D1 instanceof b7d) {
            return;
        }
        Drawable t = imageReceiver.t();
        if (!z || t == null) {
            return;
        }
        a0c a0cVar = y0cVar.a;
        bm.q(t);
        a0cVar.l(y0cVar.R0(t), t, Float.valueOf(y0cVar.n1));
        if (!z2 && y0cVar.H1 && y0cVar.y1 == null) {
            y0cVar.z0.getImageReceiver().B0 = false;
            y0cVar.o1();
            y0cVar.z0.getImageReceiver().B0 = true;
        }
        y0cVar.Y0();
    }

    @Override // tf9
    public final boolean z(View view) {
        return false;
    }

    @Override // yt5
    public final void q(ImageReceiver imageReceiver) {
    }

    @Override // yt5
    public final void x(int i, Drawable drawable) {
    }

    @Override // tf9
    public final void l(View view, float f, float f2) {
    }
}
