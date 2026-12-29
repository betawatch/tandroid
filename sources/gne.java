// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class gne implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ooe b;

    public /* synthetic */ gne(ooe ooeVar, byte b) {
        this.a = b;
        this.b = ooeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 7;
        ooe ooeVar = this.b;
        switch (b) {
            case 0:
                ooeVar.e0 = false;
                int i = ooeVar.b0;
                int i2 = ooeVar.c0;
                wle wleVar = ooeVar.w;
                int i3 = ooeVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        wleVar.c = i;
                        yle.s1(false, false);
                    } else if (i2 == 1) {
                        wleVar.d = i;
                        yle.s1(true, true);
                        ooeVar.z0.n1();
                        ooeVar.a0.setHasChanges(ooeVar.d1(ooeVar.n));
                        ooeVar.A1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        wleVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = yle.C0(yle.ze);
                        if (i != 0 || C0 == 0) {
                            wleVar.k = i;
                        } else {
                            wleVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = yle.C0(yle.Ae);
                        if (i != 0 || C02 == 0) {
                            wleVar.l = i;
                        } else {
                            wleVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = yle.C0(yle.Be);
                        if (i != 0 || C03 == 0) {
                            wleVar.m = i;
                        } else {
                            wleVar.m = 4294967296L;
                        }
                    }
                    yle.s1(true, false);
                    ooeVar.a0.setHasChanges(ooeVar.d1(ooeVar.n));
                    ooeVar.A1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        wleVar.e = i;
                    } else if (i2 == 1) {
                        wleVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = wleVar.g;
                        wleVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                ooeVar.A0.s(0);
                            }
                        } else if (i != 0) {
                            ooeVar.A0.i(0);
                            ooeVar.s1();
                        }
                    } else {
                        wleVar.h = i;
                    }
                    int i5 = ooeVar.c0;
                    if (i5 >= 0) {
                        ooeVar.P0[1].b(i5, i);
                    }
                    yle.s1(true, true);
                    ooeVar.z0.n1();
                    ooeVar.a0.setHasChanges(ooeVar.d1(ooeVar.n));
                    ooeVar.A1(true);
                }
                int size = ooeVar.n0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    cne cneVar = (cne) ooeVar.n0.get(i6);
                    cneVar.e(ooeVar.getThemedColor(cneVar.e), false, false);
                }
                ooeVar.s0.n1();
                ooeVar.z0.n1();
                u91 u91Var = ooeVar.f0;
                if (u91Var != null) {
                    u91Var.invalidate();
                }
                ooeVar.c0 = -1;
                break;
            case 1:
                ooeVar.presentFragment(sbb.m0(ooeVar.getMessagesController().O0(Long.valueOf(-ooeVar.O1)), true));
                break;
            case 2:
                ooeVar.u1.t(false);
                boolean a = ooeVar.a.a();
                ic9 ic9Var = ooeVar.S1;
                ic9Var.L(a ? ic9Var.e[0] : 0);
                ic9 ic9Var2 = ooeVar.S1;
                if (ic9Var2 != null) {
                    ic9Var2.start();
                }
                ooeVar.o1(false);
                ooeVar.f1();
                ooeVar.w1();
                if (ooeVar.n0 != null) {
                    for (int i7 = 0; i7 < ooeVar.n0.size(); i7++) {
                        ((cne) ooeVar.n0.get(i7)).e(ooeVar.getThemedColor(((cne) ooeVar.n0.get(i7)).e), false, false);
                    }
                }
                if (ooeVar.R1) {
                    hoe hoeVar = ooeVar.u1;
                    if (hoeVar == null || !hoeVar.a()) {
                        ooeVar.W1.a(0.0f);
                    } else {
                        ooeVar.W1.setVisibility(0);
                        ooeVar.W1.a(ooeVar.s1);
                    }
                    ValueAnimator valueAnimator = ooeVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ooeVar.U1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(ooeVar.t1, ooeVar.u1.a() ? 1.0f : 0.0f);
                    ooeVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new jib(ooeVar, b2));
                    ooeVar.U1.addListener(new yne(ooeVar, (byte) 7));
                    ooeVar.U1.setDuration(250L);
                    ooeVar.U1.setInterpolator(i63.f);
                    ooeVar.U1.start();
                    break;
                }
                break;
            default:
                if (ooeVar.getParentActivity() != null && ooeVar.getParentActivity() != null) {
                    boolean z = apa.a;
                    SharedPreferences.Editor edit = mk7.g1().edit();
                    int i8 = apa.Q + 1;
                    apa.Q = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    bn5 bn5Var = new bn5(7, null, ooeVar.getParentActivity(), true);
                    bn5Var.setAlpha(0.0f);
                    bn5Var.setVisibility(4);
                    bn5Var.setShowingDuration(4000L);
                    ooeVar.p0.addView(bn5Var, euh.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (ooeVar.u1.a()) {
                        bn5Var.setText(fj6.M0(2131746411, null));
                    } else {
                        bn5Var.setText(fj6.M0(2131746410, null));
                    }
                    bn5Var.b();
                    bn5Var.c(ooeVar.T1);
                    bn5Var.setExtraTranslationY(-nm.M(14.0f));
                    break;
                }
                break;
        }
    }
}
