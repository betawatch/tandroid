// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gsb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ stb b;

    public /* synthetic */ gsb(stb stbVar, byte b) {
        this.a = b;
        this.b = stbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        stb stbVar = this.b;
        switch (b) {
            case 0:
                stbVar.b0 = false;
                int i = stbVar.Y;
                int i2 = stbVar.Z;
                zqb zqbVar = stbVar.w;
                int i3 = stbVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        zqbVar.c = i;
                        brb.r1(false, false);
                    } else if (i2 == 1) {
                        zqbVar.d = i;
                        brb.r1(true, true);
                        stbVar.w0.j1();
                        stbVar.X.setHasChanges(stbVar.V0(stbVar.n));
                        stbVar.r1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        zqbVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = brb.C0(brb.Fe);
                        if (i != 0 || C0 == 0) {
                            zqbVar.k = i;
                        } else {
                            zqbVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = brb.C0(brb.Ge);
                        if (i != 0 || C02 == 0) {
                            zqbVar.l = i;
                        } else {
                            zqbVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = brb.C0(brb.He);
                        if (i != 0 || C03 == 0) {
                            zqbVar.m = i;
                        } else {
                            zqbVar.m = 4294967296L;
                        }
                    }
                    brb.r1(true, false);
                    stbVar.X.setHasChanges(stbVar.V0(stbVar.n));
                    stbVar.r1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        zqbVar.e = i;
                    } else if (i2 == 1) {
                        zqbVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = zqbVar.g;
                        zqbVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                stbVar.x0.s(0);
                            }
                        } else if (i != 0) {
                            stbVar.x0.i(0);
                            stbVar.j1();
                        }
                    } else {
                        zqbVar.h = i;
                    }
                    int i5 = stbVar.Z;
                    if (i5 >= 0) {
                        stbVar.M0[1].b(i5, i);
                    }
                    brb.r1(true, true);
                    stbVar.w0.j1();
                    stbVar.X.setHasChanges(stbVar.V0(stbVar.n));
                    stbVar.r1(true);
                }
                int size = stbVar.k0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    csb csbVar = (csb) stbVar.k0.get(i6);
                    csbVar.e(stbVar.getThemedColor(csbVar.e), false, false);
                }
                stbVar.p0.j1();
                stbVar.w0.j1();
                b91 b91Var = stbVar.c0;
                if (b91Var != null) {
                    b91Var.invalidate();
                }
                stbVar.Z = -1;
                break;
            case 1:
                stbVar.presentFragment(q4b.e0(stbVar.getMessagesController().N0(Long.valueOf(-stbVar.L1)), true));
                break;
            case 2:
                stbVar.r1.w(false);
                boolean a = stbVar.a.a();
                q49 q49Var = stbVar.P1;
                q49Var.K(a ? q49Var.e[0] : 0);
                q49 q49Var2 = stbVar.P1;
                if (q49Var2 != null) {
                    q49Var2.start();
                }
                stbVar.g1(false);
                stbVar.X0();
                stbVar.n1();
                if (stbVar.k0 != null) {
                    for (int i7 = 0; i7 < stbVar.k0.size(); i7++) {
                        ((csb) stbVar.k0.get(i7)).e(stbVar.getThemedColor(((csb) stbVar.k0.get(i7)).e), false, false);
                    }
                }
                if (stbVar.O1) {
                    ktb ktbVar = stbVar.r1;
                    if (ktbVar == null || !ktbVar.a()) {
                        stbVar.T1.a(0.0f);
                    } else {
                        stbVar.T1.setVisibility(0);
                        stbVar.T1.a(stbVar.p1);
                    }
                    ValueAnimator valueAnimator = stbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        stbVar.R1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(stbVar.q1, stbVar.r1.a() ? 1.0f : 0.0f);
                    stbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new pia(stbVar, (byte) 24));
                    stbVar.R1.addListener(new xsb(stbVar, (byte) 5));
                    stbVar.R1.setDuration(250L);
                    stbVar.R1.setInterpolator(r53.f);
                    stbVar.R1.start();
                    break;
                }
                break;
            default:
                if (stbVar.getParentActivity() != null && stbVar.getParentActivity() != null) {
                    boolean z = rha.a;
                    SharedPreferences.Editor edit = ye7.f1().edit();
                    int i8 = rha.R + 1;
                    rha.R = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    fi5 fi5Var = new fi5(7, null, stbVar.getParentActivity(), true);
                    fi5Var.setAlpha(0.0f);
                    fi5Var.setVisibility(4);
                    fi5Var.setShowingDuration(4000L);
                    stbVar.m0.addView(fi5Var, dve.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (stbVar.r1.a()) {
                        fi5Var.setText(nd6.M0(2131746575, null));
                    } else {
                        fi5Var.setText(nd6.M0(2131746574, null));
                    }
                    fi5Var.b();
                    fi5Var.c(stbVar.Q1);
                    fi5Var.setExtraTranslationY(-hm.L(14.0f));
                    break;
                }
                break;
        }
    }
}
