// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class rxb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dzb b;

    public /* synthetic */ rxb(dzb dzbVar, byte b) {
        this.a = b;
        this.b = dzbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        dzb dzbVar = this.b;
        switch (b) {
            case 0:
                dzbVar.b0 = false;
                int i = dzbVar.Y;
                int i2 = dzbVar.Z;
                lwb lwbVar = dzbVar.w;
                int i3 = dzbVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        lwbVar.c = i;
                        nwb.t1(false, false);
                    } else if (i2 == 1) {
                        lwbVar.d = i;
                        nwb.t1(true, true);
                        dzbVar.w0.m1();
                        dzbVar.X.setHasChanges(dzbVar.V0(dzbVar.n));
                        dzbVar.r1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        lwbVar.j = i;
                    } else if (i2 == 1) {
                        int D0 = nwb.D0(nwb.Fe);
                        if (i != 0 || D0 == 0) {
                            lwbVar.k = i;
                        } else {
                            lwbVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int D02 = nwb.D0(nwb.Ge);
                        if (i != 0 || D02 == 0) {
                            lwbVar.l = i;
                        } else {
                            lwbVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int D03 = nwb.D0(nwb.He);
                        if (i != 0 || D03 == 0) {
                            lwbVar.m = i;
                        } else {
                            lwbVar.m = 4294967296L;
                        }
                    }
                    nwb.t1(true, false);
                    dzbVar.X.setHasChanges(dzbVar.V0(dzbVar.n));
                    dzbVar.r1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        lwbVar.e = i;
                    } else if (i2 == 1) {
                        lwbVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = lwbVar.g;
                        lwbVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                dzbVar.x0.s(0);
                            }
                        } else if (i != 0) {
                            dzbVar.x0.i(0);
                            dzbVar.j1();
                        }
                    } else {
                        lwbVar.h = i;
                    }
                    int i5 = dzbVar.Z;
                    if (i5 >= 0) {
                        dzbVar.M0[1].b(i5, i);
                    }
                    nwb.t1(true, true);
                    dzbVar.w0.m1();
                    dzbVar.X.setHasChanges(dzbVar.V0(dzbVar.n));
                    dzbVar.r1(true);
                }
                int size = dzbVar.k0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    nxb nxbVar = (nxb) dzbVar.k0.get(i6);
                    nxbVar.e(dzbVar.getThemedColor(nxbVar.e), false, false);
                }
                dzbVar.p0.m1();
                dzbVar.w0.m1();
                k91 k91Var = dzbVar.c0;
                if (k91Var != null) {
                    k91Var.invalidate();
                }
                dzbVar.Z = -1;
                break;
            case 1:
                dzbVar.presentFragment(hab.e0(dzbVar.getMessagesController().M0(Long.valueOf(-dzbVar.L1)), true));
                break;
            case 2:
                dzbVar.r1.C(false);
                boolean b3 = dzbVar.a.b();
                ia9 ia9Var = dzbVar.P1;
                ia9Var.L(b3 ? ia9Var.e[0] : 0);
                ia9 ia9Var2 = dzbVar.P1;
                if (ia9Var2 != null) {
                    ia9Var2.start();
                }
                dzbVar.g1(false);
                dzbVar.X0();
                dzbVar.n1();
                if (dzbVar.k0 != null) {
                    for (int i7 = 0; i7 < dzbVar.k0.size(); i7++) {
                        ((nxb) dzbVar.k0.get(i7)).e(dzbVar.getThemedColor(((nxb) dzbVar.k0.get(i7)).e), false, false);
                    }
                }
                if (dzbVar.O1) {
                    vyb vybVar = dzbVar.r1;
                    if (vybVar == null || !vybVar.b()) {
                        dzbVar.T1.a(0.0f);
                    } else {
                        dzbVar.T1.setVisibility(0);
                        dzbVar.T1.a(dzbVar.p1);
                    }
                    ValueAnimator valueAnimator = dzbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        dzbVar.R1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(dzbVar.q1, dzbVar.r1.b() ? 1.0f : 0.0f);
                    dzbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new whb(dzbVar, b2));
                    dzbVar.R1.addListener(new iyb(dzbVar, (byte) 5));
                    dzbVar.R1.setDuration(250L);
                    dzbVar.R1.setInterpolator(t63.f);
                    dzbVar.R1.start();
                    break;
                }
                break;
            default:
                if (dzbVar.getParentActivity() != null && dzbVar.getParentActivity() != null) {
                    boolean z = bna.a;
                    SharedPreferences.Editor edit = xi7.e1().edit();
                    int i8 = bna.R + 1;
                    bna.R = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    zl5 zl5Var = new zl5(7, null, dzbVar.getParentActivity(), true);
                    zl5Var.setAlpha(0.0f);
                    zl5Var.setVisibility(4);
                    zl5Var.setShowingDuration(4000L);
                    dzbVar.m0.addView(zl5Var, k1f.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (dzbVar.r1.b()) {
                        zl5Var.setText(kh6.M0(2131746546, null));
                    } else {
                        zl5Var.setText(kh6.M0(2131746545, null));
                    }
                    zl5Var.b();
                    zl5Var.c(dzbVar.Q1);
                    zl5Var.setExtraTranslationY(-bm.M(14.0f));
                    break;
                }
                break;
        }
    }
}
