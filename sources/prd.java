// default package

import android.graphics.drawable.Drawable;
import android.view.View;
import org.telegram.messenger.ImageReceiver;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class prd implements rz5, en9, h1f, ve {
    public final /* synthetic */ byte a;
    public final /* synthetic */ atd b;

    public /* synthetic */ prd(atd atdVar, byte b) {
        this.a = b;
        this.b = atdVar;
    }

    @Override // en9
    public final void d(float f, float f2, int i, View view) {
        if (view instanceof vf2) {
            vf2 vf2Var = (vf2) view;
            boolean O2 = vf2Var.O2(f);
            atd atdVar = this.b;
            if (!O2) {
                atdVar.l1(2, true);
            } else if (vf2Var.getMessageObject().a4()) {
                atdVar.l1(3, true);
            } else {
                atdVar.l1(1, true);
            }
        }
    }

    @Override // h1f
    public final void e(int i, int i2) {
        atd atdVar = this.b;
        if (atdVar.J1) {
            atdVar.C0.getBackground();
            float scaleX = atdVar.G0 != null ? (atdVar.C0.getScaleX() - 1.0f) / (atdVar.D1 - 1.0f) : 1.0f;
            atdVar.C0.setTranslationX(i * scaleX);
            atdVar.C0.setTranslationY(i2 * scaleX);
        }
    }

    @Override // ve
    public final void o(df dfVar, int i) {
        byte b = this.a;
        atd atdVar = this.b;
        switch (b) {
            case 3:
                atdVar.x0.getActionBarMenuOnItemClick().b(4);
                break;
            case 4:
                atdVar.X0(false);
                break;
            case 5:
                dqd dqdVar = atdVar.w;
                if (dqdVar.j == 4294967296L) {
                    dqdVar.j = 0L;
                    dqdVar.k = 0L;
                    dqdVar.l = 0L;
                    dqdVar.m = 0L;
                    atdVar.z1(false);
                    fqd.s1(false, false);
                }
                atdVar.x = true;
                fqd.u1(true);
                atdVar.l1(2, false);
                break;
            case 6:
                dqd dqdVar2 = atdVar.w;
                if (fqd.c1() && fqd.I.m0.d != 0) {
                    aqd aqdVar = dqdVar2.y;
                    dqdVar2.j = aqdVar.d;
                    dqdVar2.k = aqdVar.e;
                    dqdVar2.l = aqdVar.f;
                    dqdVar2.m = aqdVar.g;
                    dqdVar2.n = aqdVar.h;
                    String str = aqdVar.c;
                    dqdVar2.o = str;
                    float f = aqdVar.k;
                    dqdVar2.p = f;
                    atdVar.q1 = f;
                    if (str == null || "c".equals(str)) {
                        atdVar.b1 = null;
                    } else {
                        int size = atdVar.Z0.size();
                        int i2 = 0;
                        while (true) {
                            if (i2 < size) {
                                TLRPC.TL_wallPaper tL_wallPaper = (TLRPC.TL_wallPaper) atdVar.Z0.get(i2);
                                if (tL_wallPaper.pattern && dqdVar2.o.equals(tL_wallPaper.slug)) {
                                    atdVar.b1 = tL_wallPaper;
                                } else {
                                    i2++;
                                }
                            }
                        }
                    }
                    atdVar.x = true;
                    atdVar.O0[1].a(atdVar.b1 != null, true);
                    atdVar.z1(false);
                    fqd.s1(false, false);
                }
                Drawable background = atdVar.C0.getBackground();
                if (background instanceof lu7) {
                    lu7 lu7Var = (lu7) background;
                    lu7Var.v(100, null);
                    boolean o = fqd.I.o();
                    float f2 = atdVar.q1;
                    if (o) {
                        if (f2 < 0.0f) {
                            atdVar.C0.getImageReceiver().V(lu7Var.h);
                        }
                        t11 t11Var = atdVar.Y0;
                        if (t11Var != null) {
                            t11Var.setTwoSided(true);
                        }
                    } else if (f2 < 0.0f) {
                        atdVar.q1 = -f2;
                    }
                }
                t11 t11Var2 = atdVar.Y0;
                if (t11Var2 != null) {
                    t11Var2.setProgress(atdVar.q1);
                }
                fqd.u1(true);
                atdVar.l1(2, false);
                break;
            default:
                dqd dqdVar3 = atdVar.w;
                if (dqdVar3.j == 4294967296L) {
                    dqdVar3.j = 0L;
                    dqdVar3.k = 0L;
                    dqdVar3.l = 0L;
                    dqdVar3.m = 0L;
                    atdVar.z1(false);
                    fqd.s1(false, false);
                }
                atdVar.x = true;
                fqd.u1(true);
                atdVar.l1(2, false);
                break;
        }
    }

    @Override // en9
    public final boolean u(View view) {
        return false;
    }

    @Override // rz5
    public final void y(ImageReceiver imageReceiver, boolean z, boolean z2, boolean z3) {
        atd atdVar = this.b;
        if (atdVar.G1 instanceof r1f) {
            return;
        }
        Drawable s = imageReceiver.s();
        if (!z || s == null) {
            return;
        }
        bsd bsdVar = atdVar.a;
        an.q(s);
        bsdVar.k(atdVar.Y0(s), s, Float.valueOf(atdVar.q1));
        if (!z2 && atdVar.K1 && atdVar.B1 == null) {
            atdVar.C0.getImageReceiver().E0 = false;
            atdVar.v1();
            atdVar.C0.getImageReceiver().E0 = true;
        }
        atdVar.f1();
    }

    @Override // rz5
    public final void v(ImageReceiver imageReceiver) {
    }

    @Override // rz5
    public final void N(int i, Drawable drawable) {
    }

    @Override // en9
    public final void q(View view, float f, float f2) {
    }
}
