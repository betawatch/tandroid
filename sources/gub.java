// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ svb b;

    public /* synthetic */ gub(svb svbVar, byte b) {
        this.a = b;
        this.b = svbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        svb svbVar = this.b;
        switch (b) {
            case 0:
                svbVar.b0 = false;
                int i = svbVar.Y;
                int i2 = svbVar.Z;
                atb atbVar = svbVar.w;
                int i3 = svbVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        atbVar.c = i;
                        ctb.r1(false, false);
                    } else if (i2 == 1) {
                        atbVar.d = i;
                        ctb.r1(true, true);
                        svbVar.w0.l1();
                        svbVar.X.setHasChanges(svbVar.U0(svbVar.n));
                        svbVar.q1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        atbVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = ctb.C0(ctb.Fe);
                        if (i != 0 || C0 == 0) {
                            atbVar.k = i;
                        } else {
                            atbVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = ctb.C0(ctb.Ge);
                        if (i != 0 || C02 == 0) {
                            atbVar.l = i;
                        } else {
                            atbVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = ctb.C0(ctb.He);
                        if (i != 0 || C03 == 0) {
                            atbVar.m = i;
                        } else {
                            atbVar.m = 4294967296L;
                        }
                    }
                    ctb.r1(true, false);
                    svbVar.X.setHasChanges(svbVar.U0(svbVar.n));
                    svbVar.q1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        atbVar.e = i;
                    } else if (i2 == 1) {
                        atbVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = atbVar.g;
                        atbVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                svbVar.x0.s(0);
                            }
                        } else if (i != 0) {
                            svbVar.x0.i(0);
                            svbVar.i1();
                        }
                    } else {
                        atbVar.h = i;
                    }
                    int i5 = svbVar.Z;
                    if (i5 >= 0) {
                        svbVar.M0[1].b(i5, i);
                    }
                    ctb.r1(true, true);
                    svbVar.w0.l1();
                    svbVar.X.setHasChanges(svbVar.U0(svbVar.n));
                    svbVar.q1(true);
                }
                int size = svbVar.k0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    cub cubVar = (cub) svbVar.k0.get(i6);
                    cubVar.e(svbVar.getThemedColor(cubVar.e), false, false);
                }
                svbVar.p0.l1();
                svbVar.w0.l1();
                m81 m81Var = svbVar.c0;
                if (m81Var != null) {
                    m81Var.invalidate();
                }
                svbVar.Z = -1;
                break;
            case 1:
                svbVar.presentFragment(v6b.d0(svbVar.getMessagesController().M0(Long.valueOf(-svbVar.L1)), true));
                break;
            case 2:
                svbVar.r1.K(false);
                boolean b2 = svbVar.a.b();
                r69 r69Var = svbVar.P1;
                r69Var.K(b2 ? r69Var.e[0] : 0);
                r69 r69Var2 = svbVar.P1;
                if (r69Var2 != null) {
                    r69Var2.start();
                }
                svbVar.f1(false);
                svbVar.W0();
                svbVar.m1();
                if (svbVar.k0 != null) {
                    for (int i7 = 0; i7 < svbVar.k0.size(); i7++) {
                        ((cub) svbVar.k0.get(i7)).e(svbVar.getThemedColor(((cub) svbVar.k0.get(i7)).e), false, false);
                    }
                }
                if (svbVar.O1) {
                    kvb kvbVar = svbVar.r1;
                    if (kvbVar == null || !kvbVar.b()) {
                        svbVar.T1.a(0.0f);
                    } else {
                        svbVar.T1.setVisibility(0);
                        svbVar.T1.a(svbVar.p1);
                    }
                    ValueAnimator valueAnimator = svbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        svbVar.R1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(svbVar.q1, svbVar.r1.b() ? 1.0f : 0.0f);
                    svbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new mia(svbVar, (byte) 26));
                    svbVar.R1.addListener(new xub(svbVar, (byte) 5));
                    svbVar.R1.setDuration(250L);
                    svbVar.R1.setInterpolator(q53.f);
                    svbVar.R1.start();
                    break;
                }
                break;
            default:
                if (svbVar.getParentActivity() != null && svbVar.getParentActivity() != null) {
                    boolean z = vja.a;
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    int i8 = vja.R + 1;
                    vja.R = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    mj5 mj5Var = new mj5(7, null, svbVar.getParentActivity(), true);
                    mj5Var.setAlpha(0.0f);
                    mj5Var.setVisibility(4);
                    mj5Var.setShowingDuration(4000L);
                    svbVar.m0.addView(mj5Var, uxe.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (svbVar.r1.b()) {
                        mj5Var.setText(ve6.M0(2131746599, null));
                    } else {
                        mj5Var.setText(ve6.M0(2131746598, null));
                    }
                    mj5Var.b();
                    mj5Var.c(svbVar.Q1);
                    mj5Var.setExtraTranslationY(-gl.M(14.0f));
                    break;
                }
                break;
        }
    }
}
