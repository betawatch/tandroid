// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class lwe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oxe b;

    public /* synthetic */ lwe(oxe oxeVar, byte b) {
        this.a = b;
        this.b = oxeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 7;
        oxe oxeVar = this.b;
        switch (b) {
            case 0:
                oxeVar.e0 = false;
                int i = oxeVar.b0;
                int i2 = oxeVar.c0;
                cve cveVar = oxeVar.w;
                int i3 = oxeVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        cveVar.c = i;
                        eve.s1(false, false);
                    } else if (i2 == 1) {
                        cveVar.d = i;
                        eve.s1(true, true);
                        oxeVar.z0.n1();
                        oxeVar.a0.setHasChanges(oxeVar.d1(oxeVar.n));
                        oxeVar.A1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        cveVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = eve.C0(eve.ze);
                        if (i != 0 || C0 == 0) {
                            cveVar.k = i;
                        } else {
                            cveVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = eve.C0(eve.Ae);
                        if (i != 0 || C02 == 0) {
                            cveVar.l = i;
                        } else {
                            cveVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = eve.C0(eve.Be);
                        if (i != 0 || C03 == 0) {
                            cveVar.m = i;
                        } else {
                            cveVar.m = 4294967296L;
                        }
                    }
                    eve.s1(true, false);
                    oxeVar.a0.setHasChanges(oxeVar.d1(oxeVar.n));
                    oxeVar.A1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        cveVar.e = i;
                    } else if (i2 == 1) {
                        cveVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = cveVar.g;
                        cveVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                oxeVar.A0.s(0);
                            }
                        } else if (i != 0) {
                            oxeVar.A0.i(0);
                            oxeVar.s1();
                        }
                    } else {
                        cveVar.h = i;
                    }
                    int i5 = oxeVar.c0;
                    if (i5 >= 0) {
                        oxeVar.P0[1].b(i5, i);
                    }
                    eve.s1(true, true);
                    oxeVar.z0.n1();
                    oxeVar.a0.setHasChanges(oxeVar.d1(oxeVar.n));
                    oxeVar.A1(true);
                }
                int size = oxeVar.n0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    hwe hweVar = (hwe) oxeVar.n0.get(i6);
                    hweVar.e(oxeVar.getThemedColor(hweVar.e), false, false);
                }
                oxeVar.s0.n1();
                oxeVar.z0.n1();
                c91 c91Var = oxeVar.f0;
                if (c91Var != null) {
                    c91Var.invalidate();
                }
                oxeVar.c0 = -1;
                break;
            case 1:
                oxeVar.presentFragment(tza.k0(true, oxeVar.getMessagesController().O0(Long.valueOf(-oxeVar.O1))));
                break;
            case 2:
                oxeVar.u1.k(false);
                boolean a = oxeVar.a.a();
                n39 n39Var = oxeVar.S1;
                n39Var.L(a ? n39Var.e[0] : 0);
                n39 n39Var2 = oxeVar.S1;
                if (n39Var2 != null) {
                    n39Var2.start();
                }
                oxeVar.o1(false);
                oxeVar.f1();
                oxeVar.w1();
                if (oxeVar.n0 != null) {
                    for (int i7 = 0; i7 < oxeVar.n0.size(); i7++) {
                        ((hwe) oxeVar.n0.get(i7)).e(oxeVar.getThemedColor(((hwe) oxeVar.n0.get(i7)).e), false, false);
                    }
                }
                if (oxeVar.R1) {
                    kxe kxeVar = oxeVar.u1;
                    if (kxeVar == null || !kxeVar.a()) {
                        oxeVar.W1.a(0.0f);
                    } else {
                        oxeVar.W1.setVisibility(0);
                        oxeVar.W1.a(oxeVar.s1);
                    }
                    ValueAnimator valueAnimator = oxeVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        oxeVar.U1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(oxeVar.t1, oxeVar.u1.a() ? 1.0f : 0.0f);
                    oxeVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new w5b(oxeVar, b2));
                    oxeVar.U1.addListener(new cxe(oxeVar, (byte) 7));
                    oxeVar.U1.setDuration(250L);
                    oxeVar.U1.setInterpolator(q33.f);
                    oxeVar.U1.start();
                    break;
                }
                break;
            default:
                if (oxeVar.getParentActivity() != null && oxeVar.getParentActivity() != null) {
                    boolean z = yda.a;
                    SharedPreferences.Editor edit = rd7.g1().edit();
                    int i8 = yda.Q + 1;
                    yda.Q = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    zh5 zh5Var = new zh5(7, null, oxeVar.getParentActivity(), true);
                    zh5Var.setAlpha(0.0f);
                    zh5Var.setVisibility(4);
                    zh5Var.setShowingDuration(4000L);
                    oxeVar.p0.addView(zh5Var, f2i.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (oxeVar.u1.a()) {
                        zh5Var.setText(md6.M0(2131746411, null));
                    } else {
                        zh5Var.setText(md6.M0(2131746410, null));
                    }
                    zh5Var.b();
                    zh5Var.c(oxeVar.T1);
                    zh5Var.setExtraTranslationY(-pm.M(14.0f));
                    break;
                }
                break;
        }
    }
}
