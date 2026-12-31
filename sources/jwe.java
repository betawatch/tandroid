// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class jwe implements xq5, gb9, v4g, te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxe b;

    public /* synthetic */ jwe(kxe kxeVar, byte b) {
        this.a = b;
        this.b = kxeVar;
    }

    @Override // xq5
    public final void T(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        kxe kxeVar = this.b;
        if (kxeVar.G1 instanceof g5g) {
            return;
        }
        Drawable s = imageReceiver.s();
        if (!z || s == null) {
            return;
        }
        wwe wweVar = kxeVar.a;
        pm.q(s);
        wweVar.k(kxeVar.Y0(s), s, Float.valueOf(kxeVar.q1));
        if (!z2 && kxeVar.K1 && kxeVar.B1 == null) {
            kxeVar.C0.getImageReceiver().E0 = false;
            kxeVar.w1();
            kxeVar.C0.getImageReceiver().E0 = true;
        }
        kxeVar.f1();
    }

    @Override // gb9
    public final void e(float f, float f2, int i, View view) {
        if (view instanceof hc2) {
            hc2 hc2Var = (hc2) view;
            boolean Q2 = hc2Var.Q2(f);
            kxe kxeVar = this.b;
            if (!Q2) {
                kxeVar.l1(2, true);
            } else if (hc2Var.getMessageObject().c4()) {
                kxeVar.l1(3, true);
            } else {
                kxeVar.l1(1, true);
            }
        }
    }

    @Override // v4g
    public final void i(int i, int i2) {
        kxe kxeVar = this.b;
        if (kxeVar.J1) {
            kxeVar.C0.getBackground();
            float scaleX = kxeVar.G0 != null ? (kxeVar.C0.getScaleX() - 1.0f) / (kxeVar.D1 - 1.0f) : 1.0f;
            kxeVar.C0.setTranslationX(i * scaleX);
            kxeVar.C0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // te
    public final void q(bf bfVar, int i) {
        byte b = this.a;
        kxe kxeVar = this.b;
        switch (b) {
            case 3:
                kxeVar.x0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                kxeVar.X0(false);
                break;
            case 5:
                yue yueVar = kxeVar.w;
                if (yueVar.j == 4294967296L) {
                    yueVar.j = 0L;
                    yueVar.k = 0L;
                    yueVar.l = 0L;
                    yueVar.m = 0L;
                    kxeVar.A1(false);
                    ave.s1(false, false);
                }
                kxeVar.x = true;
                ave.u1(true);
                kxeVar.l1(2, false);
                break;
            case 6:
                yue yueVar2 = kxeVar.w;
                if (ave.c1() && ave.I.m0.d != 0) {
                    vue vueVar = yueVar2.y;
                    yueVar2.j = vueVar.d;
                    yueVar2.k = vueVar.e;
                    yueVar2.l = vueVar.f;
                    yueVar2.m = vueVar.g;
                    yueVar2.n = vueVar.h;
                    String str = vueVar.c;
                    yueVar2.o = str;
                    float f = vueVar.k;
                    yueVar2.p = f;
                    kxeVar.q1 = f;
                    if (str == null || "c".equals(str)) {
                        kxeVar.b1 = null;
                    } else {
                        int size = kxeVar.Z0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                mbd mbdVar = (mbd) kxeVar.Z0.get(i2);
                                if (mbdVar.pattern && yueVar2.o.equals(mbdVar.slug)) {
                                    kxeVar.b1 = mbdVar;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    kxeVar.x = true;
                    kxeVar.O0[1].a(kxeVar.b1 != null, true);
                    kxeVar.A1(false);
                    ave.s1(false, false);
                }
                Drawable background = kxeVar.C0.getBackground();
                if (background instanceof vk7) {
                    vk7 vk7Var = (vk7) background;
                    vk7Var.v(100, null);
                    boolean o = ave.I.o();
                    float f2 = kxeVar.q1;
                    if (o) {
                        if (f2 < 0.0f) {
                            kxeVar.C0.getImageReceiver().U(vk7Var.h);
                        }
                        i01 i01Var = kxeVar.Y0;
                        if (i01Var != null) {
                            i01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        kxeVar.q1 = -f2;
                    }
                }
                i01 i01Var2 = kxeVar.Y0;
                if (i01Var2 != null) {
                    i01Var2.setProgress(kxeVar.q1);
                }
                ave.u1(true);
                kxeVar.l1(2, false);
                break;
            default:
                yue yueVar3 = kxeVar.w;
                if (yueVar3.j == 4294967296L) {
                    yueVar3.j = 0L;
                    yueVar3.k = 0L;
                    yueVar3.l = 0L;
                    yueVar3.m = 0L;
                    kxeVar.A1(false);
                    ave.s1(false, false);
                }
                kxeVar.x = true;
                ave.u1(true);
                kxeVar.l1(2, false);
                break;
        }
    }

    @Override // gb9
    public final boolean u(View view) {
        return false;
    }

    @Override // xq5
    public final void I(ImageReceiver imageReceiver) {
    }

    @Override // xq5
    public final void t0(int i, Drawable drawable) {
    }

    @Override // gb9
    public final void o(View view, float f, float f2) {
    }
}
