// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class bvb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nwb b;

    public /* synthetic */ bvb(nwb nwbVar, byte b) {
        this.a = b;
        this.b = nwbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nwb nwbVar = this.b;
        switch (b) {
            case 0:
                nwbVar.b0 = false;
                int i = nwbVar.Y;
                int i2 = nwbVar.Z;
                vtb vtbVar = nwbVar.w;
                int i3 = nwbVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        vtbVar.c = i;
                        xtb.r1(false, false);
                    } else if (i2 == 1) {
                        vtbVar.d = i;
                        xtb.r1(true, true);
                        nwbVar.w0.m1();
                        nwbVar.X.setHasChanges(nwbVar.V0(nwbVar.n));
                        nwbVar.r1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        vtbVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = xtb.C0(xtb.Fe);
                        if (i != 0 || C0 == 0) {
                            vtbVar.k = i;
                        } else {
                            vtbVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = xtb.C0(xtb.Ge);
                        if (i != 0 || C02 == 0) {
                            vtbVar.l = i;
                        } else {
                            vtbVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = xtb.C0(xtb.He);
                        if (i != 0 || C03 == 0) {
                            vtbVar.m = i;
                        } else {
                            vtbVar.m = 4294967296L;
                        }
                    }
                    xtb.r1(true, false);
                    nwbVar.X.setHasChanges(nwbVar.V0(nwbVar.n));
                    nwbVar.r1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        vtbVar.e = i;
                    } else if (i2 == 1) {
                        vtbVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = vtbVar.g;
                        vtbVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                nwbVar.x0.s(0);
                            }
                        } else if (i != 0) {
                            nwbVar.x0.i(0);
                            nwbVar.j1();
                        }
                    } else {
                        vtbVar.h = i;
                    }
                    int i5 = nwbVar.Z;
                    if (i5 >= 0) {
                        nwbVar.M0[1].b(i5, i);
                    }
                    xtb.r1(true, true);
                    nwbVar.w0.m1();
                    nwbVar.X.setHasChanges(nwbVar.V0(nwbVar.n));
                    nwbVar.r1(true);
                }
                int size = nwbVar.k0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    xub xubVar = (xub) nwbVar.k0.get(i6);
                    xubVar.e(nwbVar.getThemedColor(xubVar.e), false, false);
                }
                nwbVar.p0.m1();
                nwbVar.w0.m1();
                y81 y81Var = nwbVar.c0;
                if (y81Var != null) {
                    y81Var.invalidate();
                }
                nwbVar.Z = -1;
                break;
            case 1:
                nwbVar.presentFragment(p7b.e0(nwbVar.getMessagesController().M0(Long.valueOf(-nwbVar.L1)), true));
                break;
            case 2:
                nwbVar.r1.E(false);
                boolean b2 = nwbVar.a.b();
                l79 l79Var = nwbVar.P1;
                l79Var.K(b2 ? l79Var.e[0] : 0);
                l79 l79Var2 = nwbVar.P1;
                if (l79Var2 != null) {
                    l79Var2.start();
                }
                nwbVar.g1(false);
                nwbVar.X0();
                nwbVar.n1();
                if (nwbVar.k0 != null) {
                    for (int i7 = 0; i7 < nwbVar.k0.size(); i7++) {
                        ((xub) nwbVar.k0.get(i7)).e(nwbVar.getThemedColor(((xub) nwbVar.k0.get(i7)).e), false, false);
                    }
                }
                if (nwbVar.O1) {
                    fwb fwbVar = nwbVar.r1;
                    if (fwbVar == null || !fwbVar.b()) {
                        nwbVar.T1.a(0.0f);
                    } else {
                        nwbVar.T1.setVisibility(0);
                        nwbVar.T1.a(nwbVar.p1);
                    }
                    ValueAnimator valueAnimator = nwbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        nwbVar.R1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(nwbVar.q1, nwbVar.r1.b() ? 1.0f : 0.0f);
                    nwbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new dja(nwbVar, (byte) 26));
                    nwbVar.R1.addListener(new svb(nwbVar, (byte) 5));
                    nwbVar.R1.setDuration(250L);
                    nwbVar.R1.setInterpolator(j63.f);
                    nwbVar.R1.start();
                    break;
                }
                break;
            default:
                if (nwbVar.getParentActivity() != null && nwbVar.getParentActivity() != null) {
                    boolean z = mka.a;
                    SharedPreferences.Editor edit = zg7.e1().edit();
                    int i8 = mka.Q + 1;
                    mka.Q = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    gk5 gk5Var = new gk5(7, null, nwbVar.getParentActivity(), true);
                    gk5Var.setAlpha(0.0f);
                    gk5Var.setVisibility(4);
                    gk5Var.setShowingDuration(4000L);
                    nwbVar.m0.addView(gk5Var, tye.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (nwbVar.r1.b()) {
                        gk5Var.setText(pf6.M0(2131746594, null));
                    } else {
                        gk5Var.setText(pf6.M0(2131746593, null));
                    }
                    gk5Var.b();
                    gk5Var.c(nwbVar.Q1);
                    gk5Var.setExtraTranslationY(-ol.M(14.0f));
                    break;
                }
                break;
        }
    }
}
