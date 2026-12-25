// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class l8c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y9c b;

    public /* synthetic */ l8c(y9c y9cVar, byte b) {
        this.a = b;
        this.b = y9cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 7;
        y9c y9cVar = this.b;
        switch (b) {
            case 0:
                y9cVar.e0 = false;
                int i = y9cVar.b0;
                int i2 = y9cVar.c0;
                b7c b7cVar = y9cVar.w;
                int i3 = y9cVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        b7cVar.c = i;
                        d7c.s1(false, false);
                    } else if (i2 == 1) {
                        b7cVar.d = i;
                        d7c.s1(true, true);
                        y9cVar.z0.n1();
                        y9cVar.a0.setHasChanges(y9cVar.d1(y9cVar.n));
                        y9cVar.z1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        b7cVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = d7c.C0(d7c.ze);
                        if (i != 0 || C0 == 0) {
                            b7cVar.k = i;
                        } else {
                            b7cVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = d7c.C0(d7c.Ae);
                        if (i != 0 || C02 == 0) {
                            b7cVar.l = i;
                        } else {
                            b7cVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = d7c.C0(d7c.Be);
                        if (i != 0 || C03 == 0) {
                            b7cVar.m = i;
                        } else {
                            b7cVar.m = 4294967296L;
                        }
                    }
                    d7c.s1(true, false);
                    y9cVar.a0.setHasChanges(y9cVar.d1(y9cVar.n));
                    y9cVar.z1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        b7cVar.e = i;
                    } else if (i2 == 1) {
                        b7cVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = b7cVar.g;
                        b7cVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                y9cVar.A0.s(0);
                            }
                        } else if (i != 0) {
                            y9cVar.A0.i(0);
                            y9cVar.r1();
                        }
                    } else {
                        b7cVar.h = i;
                    }
                    int i5 = y9cVar.c0;
                    if (i5 >= 0) {
                        y9cVar.P0[1].b(i5, i);
                    }
                    d7c.s1(true, true);
                    y9cVar.z0.n1();
                    y9cVar.a0.setHasChanges(y9cVar.d1(y9cVar.n));
                    y9cVar.z1(true);
                }
                int size = y9cVar.n0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    h8c h8cVar = (h8c) y9cVar.n0.get(i6);
                    h8cVar.e(y9cVar.getThemedColor(h8cVar.e), false, false);
                }
                y9cVar.s0.n1();
                y9cVar.z0.n1();
                cb1 cb1Var = y9cVar.f0;
                if (cb1Var != null) {
                    cb1Var.invalidate();
                }
                y9cVar.c0 = -1;
                break;
            case 1:
                y9cVar.presentFragment(mkb.l0(y9cVar.getMessagesController().O0(Long.valueOf(-y9cVar.O1)), true));
                break;
            case 2:
                y9cVar.u1.u(false);
                boolean a = y9cVar.a.a();
                vi9 vi9Var = y9cVar.S1;
                vi9Var.L(a ? vi9Var.e[0] : 0);
                vi9 vi9Var2 = y9cVar.S1;
                if (vi9Var2 != null) {
                    vi9Var2.start();
                }
                y9cVar.o1(false);
                y9cVar.f1();
                y9cVar.v1();
                if (y9cVar.n0 != null) {
                    for (int i7 = 0; i7 < y9cVar.n0.size(); i7++) {
                        ((h8c) y9cVar.n0.get(i7)).e(y9cVar.getThemedColor(((h8c) y9cVar.n0.get(i7)).e), false, false);
                    }
                }
                if (y9cVar.R1) {
                    q9c q9cVar = y9cVar.u1;
                    if (q9cVar == null || !q9cVar.a()) {
                        y9cVar.W1.a(0.0f);
                    } else {
                        y9cVar.W1.setVisibility(0);
                        y9cVar.W1.a(y9cVar.s1);
                    }
                    ValueAnimator valueAnimator = y9cVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        y9cVar.U1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(y9cVar.t1, y9cVar.u1.a() ? 1.0f : 0.0f);
                    y9cVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new grb(y9cVar, b2));
                    y9cVar.U1.addListener(new d9c(y9cVar, (byte) 5));
                    y9cVar.U1.setDuration(250L);
                    y9cVar.U1.setInterpolator(k93.f);
                    y9cVar.U1.start();
                    break;
                }
                break;
            default:
                if (y9cVar.getParentActivity() != null && y9cVar.getParentActivity() != null) {
                    boolean z = xwa.a;
                    SharedPreferences.Editor edit = cq7.g1().edit();
                    int i8 = xwa.Q + 1;
                    xwa.Q = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    ts5 ts5Var = new ts5(7, null, y9cVar.getParentActivity(), true);
                    ts5Var.setAlpha(0.0f);
                    ts5Var.setVisibility(4);
                    ts5Var.setShowingDuration(4000L);
                    y9cVar.p0.addView(ts5Var, eff.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (y9cVar.u1.a()) {
                        ts5Var.setText(uo6.M0(2131746444, null));
                    } else {
                        ts5Var.setText(uo6.M0(2131746443, null));
                    }
                    ts5Var.b();
                    ts5Var.c(y9cVar.T1);
                    ts5Var.setExtraTranslationY(-cn.M(14.0f));
                    break;
                }
                break;
        }
    }
}
