// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class btb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nub b;

    public /* synthetic */ btb(nub nubVar, byte b) {
        this.a = b;
        this.b = nubVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        nub nubVar = this.b;
        switch (b) {
            case 0:
                nubVar.b0 = false;
                int i = nubVar.Y;
                int i2 = nubVar.Z;
                vrb vrbVar = nubVar.w;
                int i3 = nubVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        vrbVar.c = i;
                        xrb.r1(false, false);
                    } else if (i2 == 1) {
                        vrbVar.d = i;
                        xrb.r1(true, true);
                        nubVar.w0.k1();
                        nubVar.X.setHasChanges(nubVar.U0(nubVar.n));
                        nubVar.q1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        vrbVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = xrb.C0(xrb.Fe);
                        if (i != 0 || C0 == 0) {
                            vrbVar.k = i;
                        } else {
                            vrbVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = xrb.C0(xrb.Ge);
                        if (i != 0 || C02 == 0) {
                            vrbVar.l = i;
                        } else {
                            vrbVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = xrb.C0(xrb.He);
                        if (i != 0 || C03 == 0) {
                            vrbVar.m = i;
                        } else {
                            vrbVar.m = 4294967296L;
                        }
                    }
                    xrb.r1(true, false);
                    nubVar.X.setHasChanges(nubVar.U0(nubVar.n));
                    nubVar.q1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        vrbVar.e = i;
                    } else if (i2 == 1) {
                        vrbVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = vrbVar.g;
                        vrbVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                nubVar.x0.s(0);
                            }
                        } else if (i != 0) {
                            nubVar.x0.i(0);
                            nubVar.i1();
                        }
                    } else {
                        vrbVar.h = i;
                    }
                    int i5 = nubVar.Z;
                    if (i5 >= 0) {
                        nubVar.M0[1].b(i5, i);
                    }
                    xrb.r1(true, true);
                    nubVar.w0.k1();
                    nubVar.X.setHasChanges(nubVar.U0(nubVar.n));
                    nubVar.q1(true);
                }
                int size = nubVar.k0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    xsb xsbVar = (xsb) nubVar.k0.get(i6);
                    xsbVar.e(nubVar.getThemedColor(xsbVar.e), false, false);
                }
                nubVar.p0.k1();
                nubVar.w0.k1();
                b81 b81Var = nubVar.c0;
                if (b81Var != null) {
                    b81Var.invalidate();
                }
                nubVar.Z = -1;
                break;
            case 1:
                nubVar.presentFragment(q5b.d0(nubVar.getMessagesController().M0(Long.valueOf(-nubVar.L1)), true));
                break;
            case 2:
                nubVar.r1.w(false);
                boolean a = nubVar.a.a();
                p59 p59Var = nubVar.P1;
                p59Var.K(a ? p59Var.e[0] : 0);
                p59 p59Var2 = nubVar.P1;
                if (p59Var2 != null) {
                    p59Var2.start();
                }
                nubVar.f1(false);
                nubVar.W0();
                nubVar.m1();
                if (nubVar.k0 != null) {
                    for (int i7 = 0; i7 < nubVar.k0.size(); i7++) {
                        ((xsb) nubVar.k0.get(i7)).e(nubVar.getThemedColor(((xsb) nubVar.k0.get(i7)).e), false, false);
                    }
                }
                if (nubVar.O1) {
                    fub fubVar = nubVar.r1;
                    if (fubVar == null || !fubVar.a()) {
                        nubVar.T1.a(0.0f);
                    } else {
                        nubVar.T1.setVisibility(0);
                        nubVar.T1.a(nubVar.p1);
                    }
                    ValueAnimator valueAnimator = nubVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        nubVar.R1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(nubVar.q1, nubVar.r1.a() ? 1.0f : 0.0f);
                    nubVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new opa(nubVar, (byte) 22));
                    nubVar.R1.addListener(new stb(nubVar, (byte) 5));
                    nubVar.R1.setDuration(250L);
                    nubVar.R1.setInterpolator(v43.f);
                    nubVar.R1.start();
                    break;
                }
                break;
            default:
                if (nubVar.getParentActivity() != null && nubVar.getParentActivity() != null) {
                    boolean z = qia.a;
                    SharedPreferences.Editor edit = ef7.e1().edit();
                    int i8 = qia.R + 1;
                    qia.R = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    oi5 oi5Var = new oi5(7, null, nubVar.getParentActivity(), true);
                    oi5Var.setAlpha(0.0f);
                    oi5Var.setVisibility(4);
                    oi5Var.setShowingDuration(4000L);
                    nubVar.m0.addView(oi5Var, rwe.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (nubVar.r1.a()) {
                        oi5Var.setText(xd6.M0(2131746599, null));
                    } else {
                        oi5Var.setText(xd6.M0(2131746598, null));
                    }
                    oi5Var.b();
                    oi5Var.c(nubVar.Q1);
                    oi5Var.setExtraTranslationY(-hl.M(14.0f));
                    break;
                }
                break;
        }
    }
}
