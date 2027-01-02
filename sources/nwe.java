// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nwe implements zo5, p79, t4g, te {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oxe b;

    public /* synthetic */ nwe(oxe oxeVar, byte b) {
        this.a = b;
        this.b = oxeVar;
    }

    @Override // p79
    public final boolean H(View view) {
        return false;
    }

    @Override // t4g
    public final void e(int i, int i2) {
        oxe oxeVar = this.b;
        if (oxeVar.J1) {
            oxeVar.C0.getBackground();
            float scaleX = oxeVar.G0 != null ? (oxeVar.C0.getScaleX() - 1.0f) / (oxeVar.D1 - 1.0f) : 1.0f;
            oxeVar.C0.setTranslationX(i * scaleX);
            oxeVar.C0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // p79
    public final void g(float f, float f2, int i, View view) {
        if (view instanceof nb2) {
            nb2 nb2Var = (nb2) view;
            boolean Q2 = nb2Var.Q2(f);
            oxe oxeVar = this.b;
            if (!Q2) {
                oxeVar.l1(2, true);
            } else if (nb2Var.getMessageObject().c4()) {
                oxeVar.l1(3, true);
            } else {
                oxeVar.l1(1, true);
            }
        }
    }

    @Override // te
    public final void r(bf bfVar, int i) {
        byte b = this.a;
        oxe oxeVar = this.b;
        switch (b) {
            case 3:
                oxeVar.x0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                oxeVar.X0(false);
                break;
            case 5:
                cve cveVar = oxeVar.w;
                if (cveVar.j == 4294967296L) {
                    cveVar.j = 0L;
                    cveVar.k = 0L;
                    cveVar.l = 0L;
                    cveVar.m = 0L;
                    oxeVar.A1(false);
                    eve.s1(false, false);
                }
                oxeVar.x = true;
                eve.u1(true);
                oxeVar.l1(2, false);
                break;
            case 6:
                cve cveVar2 = oxeVar.w;
                if (eve.c1() && eve.I.m0.d != 0) {
                    zue zueVar = cveVar2.y;
                    cveVar2.j = zueVar.d;
                    cveVar2.k = zueVar.e;
                    cveVar2.l = zueVar.f;
                    cveVar2.m = zueVar.g;
                    cveVar2.n = zueVar.h;
                    String str = zueVar.c;
                    cveVar2.o = str;
                    float f = zueVar.k;
                    cveVar2.p = f;
                    oxeVar.q1 = f;
                    if (str == null || "c".equals(str)) {
                        oxeVar.b1 = null;
                    } else {
                        int size = oxeVar.Z0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                qbd qbdVar = (qbd) oxeVar.Z0.get(i2);
                                if (qbdVar.pattern && cveVar2.o.equals(qbdVar.slug)) {
                                    oxeVar.b1 = qbdVar;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    oxeVar.x = true;
                    oxeVar.O0[1].a(oxeVar.b1 != null, true);
                    oxeVar.A1(false);
                    eve.s1(false, false);
                }
                Drawable background = oxeVar.C0.getBackground();
                if (background instanceof gi7) {
                    gi7 gi7Var = (gi7) background;
                    gi7Var.v(100, null);
                    boolean o = eve.I.o();
                    float f2 = oxeVar.q1;
                    if (o) {
                        if (f2 < 0.0f) {
                            oxeVar.C0.getImageReceiver().U(gi7Var.h);
                        }
                        d01 d01Var = oxeVar.Y0;
                        if (d01Var != null) {
                            d01Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        oxeVar.q1 = -f2;
                    }
                }
                d01 d01Var2 = oxeVar.Y0;
                if (d01Var2 != null) {
                    d01Var2.setProgress(oxeVar.q1);
                }
                eve.u1(true);
                oxeVar.l1(2, false);
                break;
            default:
                cve cveVar3 = oxeVar.w;
                if (cveVar3.j == 4294967296L) {
                    cveVar3.j = 0L;
                    cveVar3.k = 0L;
                    cveVar3.l = 0L;
                    cveVar3.m = 0L;
                    oxeVar.A1(false);
                    eve.s1(false, false);
                }
                oxeVar.x = true;
                eve.u1(true);
                oxeVar.l1(2, false);
                break;
        }
    }

    @Override // zo5
    public final void y0(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        oxe oxeVar = this.b;
        if (oxeVar.G1 instanceof b5g) {
            return;
        }
        Drawable s = imageReceiver.s();
        if (!z || s == null) {
            return;
        }
        axe axeVar = oxeVar.a;
        pm.q(s);
        axeVar.k(oxeVar.Y0(s), s, Float.valueOf(oxeVar.q1));
        if (!z2 && oxeVar.K1 && oxeVar.B1 == null) {
            oxeVar.C0.getImageReceiver().E0 = false;
            oxeVar.w1();
            oxeVar.C0.getImageReceiver().E0 = true;
        }
        oxeVar.f1();
    }

    @Override // zo5
    public final void b0(ImageReceiver imageReceiver) {
    }

    @Override // zo5
    public final void P0(int i, Drawable drawable) {
    }

    @Override // p79
    public final void q(View view, float f, float f2) {
    }
}
