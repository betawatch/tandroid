// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class hwe implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kxe b;

    public /* synthetic */ hwe(kxe kxeVar, byte b) {
        this.a = b;
        this.b = kxeVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 7;
        kxe kxeVar = this.b;
        switch (b) {
            case 0:
                kxeVar.e0 = false;
                int i = kxeVar.b0;
                int i2 = kxeVar.c0;
                yue yueVar = kxeVar.w;
                int i3 = kxeVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        yueVar.c = i;
                        ave.s1(false, false);
                    } else if (i2 == 1) {
                        yueVar.d = i;
                        ave.s1(true, true);
                        kxeVar.z0.n1();
                        kxeVar.a0.setHasChanges(kxeVar.d1(kxeVar.n));
                        kxeVar.A1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        yueVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = ave.C0(ave.ze);
                        if (i != 0 || C0 == 0) {
                            yueVar.k = i;
                        } else {
                            yueVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = ave.C0(ave.Ae);
                        if (i != 0 || C02 == 0) {
                            yueVar.l = i;
                        } else {
                            yueVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = ave.C0(ave.Be);
                        if (i != 0 || C03 == 0) {
                            yueVar.m = i;
                        } else {
                            yueVar.m = 4294967296L;
                        }
                    }
                    ave.s1(true, false);
                    kxeVar.a0.setHasChanges(kxeVar.d1(kxeVar.n));
                    kxeVar.A1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        yueVar.e = i;
                    } else if (i2 == 1) {
                        yueVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = yueVar.g;
                        yueVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                kxeVar.A0.s(0);
                            }
                        } else if (i != 0) {
                            kxeVar.A0.i(0);
                            kxeVar.s1();
                        }
                    } else {
                        yueVar.h = i;
                    }
                    int i5 = kxeVar.c0;
                    if (i5 >= 0) {
                        kxeVar.P0[1].b(i5, i);
                    }
                    ave.s1(true, true);
                    kxeVar.z0.n1();
                    kxeVar.a0.setHasChanges(kxeVar.d1(kxeVar.n));
                    kxeVar.A1(true);
                }
                int size = kxeVar.n0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    dwe dweVar = (dwe) kxeVar.n0.get(i6);
                    dweVar.e(kxeVar.getThemedColor(dweVar.e), false, false);
                }
                kxeVar.s0.n1();
                kxeVar.z0.n1();
                i91 i91Var = kxeVar.f0;
                if (i91Var != null) {
                    i91Var.invalidate();
                }
                kxeVar.c0 = -1;
                break;
            case 1:
                kxeVar.presentFragment(t4b.l0(true, kxeVar.getMessagesController().O0(Long.valueOf(-kxeVar.O1))));
                break;
            case 2:
                kxeVar.u1.i(false);
                boolean a = kxeVar.a.a();
                a79 a79Var = kxeVar.S1;
                a79Var.L(a ? a79Var.e[0] : 0);
                a79 a79Var2 = kxeVar.S1;
                if (a79Var2 != null) {
                    a79Var2.start();
                }
                kxeVar.o1(false);
                kxeVar.f1();
                kxeVar.w1();
                if (kxeVar.n0 != null) {
                    for (int i7 = 0; i7 < kxeVar.n0.size(); i7++) {
                        ((dwe) kxeVar.n0.get(i7)).e(kxeVar.getThemedColor(((dwe) kxeVar.n0.get(i7)).e), false, false);
                    }
                }
                if (kxeVar.R1) {
                    gxe gxeVar = kxeVar.u1;
                    if (gxeVar == null || !gxeVar.a()) {
                        kxeVar.W1.a(0.0f);
                    } else {
                        kxeVar.W1.setVisibility(0);
                        kxeVar.W1.a(kxeVar.s1);
                    }
                    ValueAnimator valueAnimator = kxeVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        kxeVar.U1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(kxeVar.t1, kxeVar.u1.a() ? 1.0f : 0.0f);
                    kxeVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new fbb(kxeVar, b2));
                    kxeVar.U1.addListener(new ywe(kxeVar, (byte) 7));
                    kxeVar.U1.setDuration(250L);
                    kxeVar.U1.setInterpolator(t43.f);
                    kxeVar.U1.start();
                    break;
                }
                break;
            default:
                if (kxeVar.getParentActivity() != null && kxeVar.getParentActivity() != null) {
                    boolean z = oia.a;
                    SharedPreferences.Editor edit = gg7.g1().edit();
                    int i8 = oia.Q + 1;
                    oia.Q = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    xj5 xj5Var = new xj5(7, null, kxeVar.getParentActivity(), true);
                    xj5Var.setAlpha(0.0f);
                    xj5Var.setVisibility(4);
                    xj5Var.setShowingDuration(4000L);
                    kxeVar.p0.addView(xj5Var, g2i.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (kxeVar.u1.a()) {
                        xj5Var.setText(rf6.M0(2131746411, null));
                    } else {
                        xj5Var.setText(rf6.M0(2131746410, null));
                    }
                    xj5Var.b();
                    xj5Var.c(kxeVar.T1);
                    xj5Var.setExtraTranslationY(-pm.M(14.0f));
                    break;
                }
                break;
        }
    }
}
