// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final /* synthetic */ class nxb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zyb b;

    public /* synthetic */ nxb(zyb zybVar, byte b) {
        this.a = b;
        this.b = zybVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 2;
        zyb zybVar = this.b;
        switch (b) {
            case 0:
                zybVar.b0 = false;
                int i = zybVar.Y;
                int i2 = zybVar.Z;
                hwb hwbVar = zybVar.w;
                int i3 = zybVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        hwbVar.c = i;
                        jwb.t1(false, false);
                    } else if (i2 == 1) {
                        hwbVar.d = i;
                        jwb.t1(true, true);
                        zybVar.w0.m1();
                        zybVar.X.setHasChanges(zybVar.W0(zybVar.n));
                        zybVar.s1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        hwbVar.j = i;
                    } else if (i2 == 1) {
                        int D0 = jwb.D0(jwb.Fe);
                        if (i != 0 || D0 == 0) {
                            hwbVar.k = i;
                        } else {
                            hwbVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int D02 = jwb.D0(jwb.Ge);
                        if (i != 0 || D02 == 0) {
                            hwbVar.l = i;
                        } else {
                            hwbVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int D03 = jwb.D0(jwb.He);
                        if (i != 0 || D03 == 0) {
                            hwbVar.m = i;
                        } else {
                            hwbVar.m = 4294967296L;
                        }
                    }
                    jwb.t1(true, false);
                    zybVar.X.setHasChanges(zybVar.W0(zybVar.n));
                    zybVar.s1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        hwbVar.e = i;
                    } else if (i2 == 1) {
                        hwbVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = hwbVar.g;
                        hwbVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                zybVar.x0.r(0);
                            }
                        } else if (i != 0) {
                            zybVar.x0.i(0);
                            zybVar.k1();
                        }
                    } else {
                        hwbVar.h = i;
                    }
                    int i5 = zybVar.Z;
                    if (i5 >= 0) {
                        zybVar.M0[1].b(i5, i);
                    }
                    jwb.t1(true, true);
                    zybVar.w0.m1();
                    zybVar.X.setHasChanges(zybVar.W0(zybVar.n));
                    zybVar.s1(true);
                }
                int size = zybVar.k0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    jxb jxbVar = (jxb) zybVar.k0.get(i6);
                    jxbVar.e(zybVar.getThemedColor(jxbVar.e), false, false);
                }
                zybVar.p0.m1();
                zybVar.w0.m1();
                k91 k91Var = zybVar.c0;
                if (k91Var != null) {
                    k91Var.invalidate();
                }
                zybVar.Z = -1;
                break;
            case 1:
                zybVar.presentFragment(cab.f0(zybVar.getMessagesController().M0(Long.valueOf(-zybVar.L1)), true));
                break;
            case 2:
                zybVar.r1.y(false);
                boolean b3 = zybVar.a.b();
                z99 z99Var = zybVar.P1;
                z99Var.L(b3 ? z99Var.e[0] : 0);
                z99 z99Var2 = zybVar.P1;
                if (z99Var2 != null) {
                    z99Var2.start();
                }
                zybVar.h1(false);
                zybVar.Y0();
                zybVar.o1();
                if (zybVar.k0 != null) {
                    for (int i7 = 0; i7 < zybVar.k0.size(); i7++) {
                        ((jxb) zybVar.k0.get(i7)).e(zybVar.getThemedColor(((jxb) zybVar.k0.get(i7)).e), false, false);
                    }
                }
                if (zybVar.O1) {
                    ryb rybVar = zybVar.r1;
                    if (rybVar == null || !rybVar.b()) {
                        zybVar.T1.a(0.0f);
                    } else {
                        zybVar.T1.setVisibility(0);
                        zybVar.T1.a(zybVar.p1);
                    }
                    ValueAnimator valueAnimator = zybVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        zybVar.R1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(zybVar.q1, zybVar.r1.b() ? 1.0f : 0.0f);
                    zybVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new pmb(zybVar, b2));
                    zybVar.R1.addListener(new eyb(zybVar, (byte) 5));
                    zybVar.R1.setDuration(250L);
                    zybVar.R1.setInterpolator(r63.f);
                    zybVar.R1.start();
                    break;
                }
                break;
            default:
                if (zybVar.getParentActivity() != null && zybVar.getParentActivity() != null) {
                    boolean z = uma.a;
                    SharedPreferences.Editor edit = li7.e1().edit();
                    int i8 = uma.R + 1;
                    uma.R = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    yl5 yl5Var = new yl5(7, null, zybVar.getParentActivity(), true);
                    yl5Var.setAlpha(0.0f);
                    yl5Var.setVisibility(4);
                    yl5Var.setShowingDuration(4000L);
                    zybVar.m0.addView(yl5Var, b1f.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (zybVar.r1.b()) {
                        yl5Var.setText(jh6.M0(2131746538, null));
                    } else {
                        yl5Var.setText(jh6.M0(2131746537, null));
                    }
                    yl5Var.b();
                    yl5Var.c(zybVar.Q1);
                    yl5Var.setExtraTranslationY(-am.M(14.0f));
                    break;
                }
                break;
        }
    }
}
