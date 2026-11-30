// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final /* synthetic */ class trb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ftb b;

    public /* synthetic */ trb(ftb ftbVar, byte b) {
        this.a = b;
        this.b = ftbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        ftb ftbVar = this.b;
        switch (b) {
            case 0:
                ftbVar.b0 = false;
                int i = ftbVar.Y;
                int i2 = ftbVar.Z;
                nqb nqbVar = ftbVar.w;
                int i3 = ftbVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        nqbVar.c = i;
                        pqb.r1(false, false);
                    } else if (i2 == 1) {
                        nqbVar.d = i;
                        pqb.r1(true, true);
                        ftbVar.w0.k1();
                        ftbVar.X.setHasChanges(ftbVar.U0(ftbVar.n));
                        ftbVar.q1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        nqbVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = pqb.C0(pqb.Fe);
                        if (i != 0 || C0 == 0) {
                            nqbVar.k = i;
                        } else {
                            nqbVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = pqb.C0(pqb.Ge);
                        if (i != 0 || C02 == 0) {
                            nqbVar.l = i;
                        } else {
                            nqbVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = pqb.C0(pqb.He);
                        if (i != 0 || C03 == 0) {
                            nqbVar.m = i;
                        } else {
                            nqbVar.m = 4294967296L;
                        }
                    }
                    pqb.r1(true, false);
                    ftbVar.X.setHasChanges(ftbVar.U0(ftbVar.n));
                    ftbVar.q1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        nqbVar.e = i;
                    } else if (i2 == 1) {
                        nqbVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = nqbVar.g;
                        nqbVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                ftbVar.x0.s(0);
                            }
                        } else if (i != 0) {
                            ftbVar.x0.i(0);
                            ftbVar.i1();
                        }
                    } else {
                        nqbVar.h = i;
                    }
                    int i5 = ftbVar.Z;
                    if (i5 >= 0) {
                        ftbVar.M0[1].b(i5, i);
                    }
                    pqb.r1(true, true);
                    ftbVar.w0.k1();
                    ftbVar.X.setHasChanges(ftbVar.U0(ftbVar.n));
                    ftbVar.q1(true);
                }
                int size = ftbVar.k0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    prb prbVar = (prb) ftbVar.k0.get(i6);
                    prbVar.e(ftbVar.getThemedColor(prbVar.e), false, false);
                }
                ftbVar.p0.k1();
                ftbVar.w0.k1();
                b81 b81Var = ftbVar.c0;
                if (b81Var != null) {
                    b81Var.invalidate();
                }
                ftbVar.Z = -1;
                break;
            case 1:
                ftbVar.presentFragment(k4b.c0(ftbVar.getMessagesController().M0(Long.valueOf(-ftbVar.L1)), true));
                break;
            case 2:
                ftbVar.r1.w(false);
                boolean a = ftbVar.a.a();
                j49 j49Var = ftbVar.P1;
                j49Var.K(a ? j49Var.e[0] : 0);
                j49 j49Var2 = ftbVar.P1;
                if (j49Var2 != null) {
                    j49Var2.start();
                }
                ftbVar.f1(false);
                ftbVar.W0();
                ftbVar.m1();
                if (ftbVar.k0 != null) {
                    for (int i7 = 0; i7 < ftbVar.k0.size(); i7++) {
                        ((prb) ftbVar.k0.get(i7)).e(ftbVar.getThemedColor(((prb) ftbVar.k0.get(i7)).e), false, false);
                    }
                }
                if (ftbVar.O1) {
                    xsb xsbVar = ftbVar.r1;
                    if (xsbVar == null || !xsbVar.a()) {
                        ftbVar.T1.a(0.0f);
                    } else {
                        ftbVar.T1.setVisibility(0);
                        ftbVar.T1.a(ftbVar.p1);
                    }
                    ValueAnimator valueAnimator = ftbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        ftbVar.R1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(ftbVar.q1, ftbVar.r1.a() ? 1.0f : 0.0f);
                    ftbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new hoa(ftbVar, (byte) 22));
                    ftbVar.R1.addListener(new ksb(ftbVar, (byte) 5));
                    ftbVar.R1.setDuration(250L);
                    ftbVar.R1.setInterpolator(t43.f);
                    ftbVar.R1.start();
                    break;
                }
                break;
            default:
                if (ftbVar.getParentActivity() != null && ftbVar.getParentActivity() != null) {
                    boolean z = kha.a;
                    SharedPreferences.Editor edit = ce7.e1().edit();
                    int i8 = kha.R + 1;
                    kha.R = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    kh5 kh5Var = new kh5(7, null, ftbVar.getParentActivity(), true);
                    kh5Var.setAlpha(0.0f);
                    kh5Var.setVisibility(4);
                    kh5Var.setShowingDuration(4000L);
                    ftbVar.m0.addView(kh5Var, que.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (ftbVar.r1.a()) {
                        kh5Var.setText(sc6.M0(2131746599, null));
                    } else {
                        kh5Var.setText(sc6.M0(2131746598, null));
                    }
                    kh5Var.b();
                    kh5Var.c(ftbVar.Q1);
                    kh5Var.setExtraTranslationY(-gl.M(14.0f));
                    break;
                }
                break;
        }
    }
}
