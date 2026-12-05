// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final /* synthetic */ class pwb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cyb b;

    public /* synthetic */ pwb(cyb cybVar, byte b) {
        this.a = b;
        this.b = cybVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 0;
        cyb cybVar = this.b;
        switch (b) {
            case 0:
                cybVar.b0 = false;
                int i = cybVar.Y;
                int i2 = cybVar.Z;
                jvb jvbVar = cybVar.w;
                int i3 = cybVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        jvbVar.c = i;
                        lvb.r1(false, false);
                    } else if (i2 == 1) {
                        jvbVar.d = i;
                        lvb.r1(true, true);
                        cybVar.w0.l1();
                        cybVar.X.setHasChanges(cybVar.V0(cybVar.n));
                        cybVar.r1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        jvbVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = lvb.C0(lvb.Fe);
                        if (i != 0 || C0 == 0) {
                            jvbVar.k = i;
                        } else {
                            jvbVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = lvb.C0(lvb.Ge);
                        if (i != 0 || C02 == 0) {
                            jvbVar.l = i;
                        } else {
                            jvbVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = lvb.C0(lvb.He);
                        if (i != 0 || C03 == 0) {
                            jvbVar.m = i;
                        } else {
                            jvbVar.m = 4294967296L;
                        }
                    }
                    lvb.r1(true, false);
                    cybVar.X.setHasChanges(cybVar.V0(cybVar.n));
                    cybVar.r1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        jvbVar.e = i;
                    } else if (i2 == 1) {
                        jvbVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = jvbVar.g;
                        jvbVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                cybVar.x0.s(0);
                            }
                        } else if (i != 0) {
                            cybVar.x0.i(0);
                            cybVar.j1();
                        }
                    } else {
                        jvbVar.h = i;
                    }
                    int i5 = cybVar.Z;
                    if (i5 >= 0) {
                        cybVar.M0[1].b(i5, i);
                    }
                    lvb.r1(true, true);
                    cybVar.w0.l1();
                    cybVar.X.setHasChanges(cybVar.V0(cybVar.n));
                    cybVar.r1(true);
                }
                int size = cybVar.k0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    lwb lwbVar = (lwb) cybVar.k0.get(i6);
                    lwbVar.e(cybVar.getThemedColor(lwbVar.e), false, false);
                }
                cybVar.p0.l1();
                cybVar.w0.l1();
                z81 z81Var = cybVar.c0;
                if (z81Var != null) {
                    z81Var.invalidate();
                }
                cybVar.Z = -1;
                break;
            case 1:
                cybVar.presentFragment(c9b.e0(cybVar.getMessagesController().M0(Long.valueOf(-cybVar.L1)), true));
                break;
            case 2:
                cybVar.r1.K(false);
                boolean b3 = cybVar.a.b();
                u89 u89Var = cybVar.P1;
                u89Var.L(b3 ? u89Var.e[0] : 0);
                u89 u89Var2 = cybVar.P1;
                if (u89Var2 != null) {
                    u89Var2.start();
                }
                cybVar.g1(false);
                cybVar.X0();
                cybVar.n1();
                if (cybVar.k0 != null) {
                    for (int i7 = 0; i7 < cybVar.k0.size(); i7++) {
                        ((lwb) cybVar.k0.get(i7)).e(cybVar.getThemedColor(((lwb) cybVar.k0.get(i7)).e), false, false);
                    }
                }
                if (cybVar.O1) {
                    uxb uxbVar = cybVar.r1;
                    if (uxbVar == null || !uxbVar.b()) {
                        cybVar.T1.a(0.0f);
                    } else {
                        cybVar.T1.setVisibility(0);
                        cybVar.T1.a(cybVar.p1);
                    }
                    ValueAnimator valueAnimator = cybVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        cybVar.R1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(cybVar.q1, cybVar.r1.b() ? 1.0f : 0.0f);
                    cybVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new wwb(cybVar, b2));
                    cybVar.R1.addListener(new hxb(cybVar, (byte) 5));
                    cybVar.R1.setDuration(250L);
                    cybVar.R1.setInterpolator(j63.f);
                    cybVar.R1.start();
                    break;
                }
                break;
            default:
                if (cybVar.getParentActivity() != null && cybVar.getParentActivity() != null) {
                    boolean z = tla.a;
                    SharedPreferences.Editor edit = kh7.e1().edit();
                    int i8 = tla.Q + 1;
                    tla.Q = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    pk5 pk5Var = new pk5(7, null, cybVar.getParentActivity(), true);
                    pk5Var.setAlpha(0.0f);
                    pk5Var.setVisibility(4);
                    pk5Var.setShowingDuration(4000L);
                    cybVar.m0.addView(pk5Var, j0f.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (cybVar.r1.b()) {
                        pk5Var.setText(ag6.M0(2131746554, null));
                    } else {
                        pk5Var.setText(ag6.M0(2131746553, null));
                    }
                    pk5Var.b();
                    pk5Var.c(cybVar.Q1);
                    pk5Var.setExtraTranslationY(-pl.M(14.0f));
                    break;
                }
                break;
        }
    }
}
