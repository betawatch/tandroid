// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes2.dex */
public final /* synthetic */ class avb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mwb b;

    public /* synthetic */ avb(mwb mwbVar, byte b) {
        this.a = b;
        this.b = mwbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        mwb mwbVar = this.b;
        switch (b) {
            case 0:
                mwbVar.b0 = false;
                int i = mwbVar.Y;
                int i2 = mwbVar.Z;
                utb utbVar = mwbVar.w;
                int i3 = mwbVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        utbVar.c = i;
                        wtb.r1(false, false);
                    } else if (i2 == 1) {
                        utbVar.d = i;
                        wtb.r1(true, true);
                        mwbVar.w0.m1();
                        mwbVar.X.setHasChanges(mwbVar.V0(mwbVar.n));
                        mwbVar.r1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        utbVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = wtb.C0(wtb.Fe);
                        if (i != 0 || C0 == 0) {
                            utbVar.k = i;
                        } else {
                            utbVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = wtb.C0(wtb.Ge);
                        if (i != 0 || C02 == 0) {
                            utbVar.l = i;
                        } else {
                            utbVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = wtb.C0(wtb.He);
                        if (i != 0 || C03 == 0) {
                            utbVar.m = i;
                        } else {
                            utbVar.m = 4294967296L;
                        }
                    }
                    wtb.r1(true, false);
                    mwbVar.X.setHasChanges(mwbVar.V0(mwbVar.n));
                    mwbVar.r1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        utbVar.e = i;
                    } else if (i2 == 1) {
                        utbVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = utbVar.g;
                        utbVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                mwbVar.x0.s(0);
                            }
                        } else if (i != 0) {
                            mwbVar.x0.i(0);
                            mwbVar.j1();
                        }
                    } else {
                        utbVar.h = i;
                    }
                    int i5 = mwbVar.Z;
                    if (i5 >= 0) {
                        mwbVar.M0[1].b(i5, i);
                    }
                    wtb.r1(true, true);
                    mwbVar.w0.m1();
                    mwbVar.X.setHasChanges(mwbVar.V0(mwbVar.n));
                    mwbVar.r1(true);
                }
                int size = mwbVar.k0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    wub wubVar = (wub) mwbVar.k0.get(i6);
                    wubVar.e(mwbVar.getThemedColor(wubVar.e), false, false);
                }
                mwbVar.p0.m1();
                mwbVar.w0.m1();
                z81 z81Var = mwbVar.c0;
                if (z81Var != null) {
                    z81Var.invalidate();
                }
                mwbVar.Z = -1;
                break;
            case 1:
                mwbVar.presentFragment(p7b.e0(mwbVar.getMessagesController().M0(Long.valueOf(-mwbVar.L1)), true));
                break;
            case 2:
                mwbVar.r1.E(false);
                boolean b2 = mwbVar.a.b();
                l79 l79Var = mwbVar.P1;
                l79Var.L(b2 ? l79Var.e[0] : 0);
                l79 l79Var2 = mwbVar.P1;
                if (l79Var2 != null) {
                    l79Var2.start();
                }
                mwbVar.g1(false);
                mwbVar.X0();
                mwbVar.n1();
                if (mwbVar.k0 != null) {
                    for (int i7 = 0; i7 < mwbVar.k0.size(); i7++) {
                        ((wub) mwbVar.k0.get(i7)).e(mwbVar.getThemedColor(((wub) mwbVar.k0.get(i7)).e), false, false);
                    }
                }
                if (mwbVar.O1) {
                    ewb ewbVar = mwbVar.r1;
                    if (ewbVar == null || !ewbVar.b()) {
                        mwbVar.T1.a(0.0f);
                    } else {
                        mwbVar.T1.setVisibility(0);
                        mwbVar.T1.a(mwbVar.p1);
                    }
                    ValueAnimator valueAnimator = mwbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        mwbVar.R1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(mwbVar.q1, mwbVar.r1.b() ? 1.0f : 0.0f);
                    mwbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new dja(mwbVar, (byte) 26));
                    mwbVar.R1.addListener(new rvb(mwbVar, (byte) 5));
                    mwbVar.R1.setDuration(250L);
                    mwbVar.R1.setInterpolator(k63.f);
                    mwbVar.R1.start();
                    break;
                }
                break;
            default:
                if (mwbVar.getParentActivity() != null && mwbVar.getParentActivity() != null) {
                    boolean z = mka.a;
                    SharedPreferences.Editor edit = ah7.e1().edit();
                    int i8 = mka.Q + 1;
                    mka.Q = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    hk5 hk5Var = new hk5(7, null, mwbVar.getParentActivity(), true);
                    hk5Var.setAlpha(0.0f);
                    hk5Var.setVisibility(4);
                    hk5Var.setShowingDuration(4000L);
                    mwbVar.m0.addView(hk5Var, sye.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (mwbVar.r1.b()) {
                        hk5Var.setText(qf6.M0(2131746594, null));
                    } else {
                        hk5Var.setText(qf6.M0(2131746593, null));
                    }
                    hk5Var.b();
                    hk5Var.c(mwbVar.Q1);
                    hk5Var.setExtraTranslationY(-pl.M(14.0f));
                    break;
                }
                break;
        }
    }
}
