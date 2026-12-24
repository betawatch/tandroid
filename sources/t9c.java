// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class t9c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hbc b;

    public /* synthetic */ t9c(hbc hbcVar, byte b) {
        this.a = b;
        this.b = hbcVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        hbc hbcVar = this.b;
        switch (b) {
            case 0:
                hbcVar.e0 = false;
                int i = hbcVar.b0;
                int i2 = hbcVar.c0;
                j8c j8cVar = hbcVar.w;
                int i3 = hbcVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        j8cVar.c = i;
                        l8c.s1(false, false);
                    } else if (i2 == 1) {
                        j8cVar.d = i;
                        l8c.s1(true, true);
                        hbcVar.z0.n1();
                        hbcVar.a0.setHasChanges(hbcVar.d1(hbcVar.n));
                        hbcVar.z1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        j8cVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = l8c.C0(l8c.ze);
                        if (i != 0 || C0 == 0) {
                            j8cVar.k = i;
                        } else {
                            j8cVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = l8c.C0(l8c.Ae);
                        if (i != 0 || C02 == 0) {
                            j8cVar.l = i;
                        } else {
                            j8cVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = l8c.C0(l8c.Be);
                        if (i != 0 || C03 == 0) {
                            j8cVar.m = i;
                        } else {
                            j8cVar.m = 4294967296L;
                        }
                    }
                    l8c.s1(true, false);
                    hbcVar.a0.setHasChanges(hbcVar.d1(hbcVar.n));
                    hbcVar.z1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        j8cVar.e = i;
                    } else if (i2 == 1) {
                        j8cVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = j8cVar.g;
                        j8cVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                hbcVar.A0.s(0);
                            }
                        } else if (i != 0) {
                            hbcVar.A0.i(0);
                            hbcVar.r1();
                        }
                    } else {
                        j8cVar.h = i;
                    }
                    int i5 = hbcVar.c0;
                    if (i5 >= 0) {
                        hbcVar.P0[1].b(i5, i);
                    }
                    l8c.s1(true, true);
                    hbcVar.z0.n1();
                    hbcVar.a0.setHasChanges(hbcVar.d1(hbcVar.n));
                    hbcVar.z1(true);
                }
                int size = hbcVar.n0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    p9c p9cVar = (p9c) hbcVar.n0.get(i6);
                    p9cVar.e(hbcVar.getThemedColor(p9cVar.e), false, false);
                }
                hbcVar.s0.n1();
                hbcVar.z0.n1();
                eb1 eb1Var = hbcVar.f0;
                if (eb1Var != null) {
                    eb1Var.invalidate();
                }
                hbcVar.c0 = -1;
                break;
            case 1:
                hbcVar.presentFragment(llb.l0(hbcVar.getMessagesController().N0(Long.valueOf(-hbcVar.O1)), true));
                break;
            case 2:
                hbcVar.u1.u(false);
                boolean a = hbcVar.a.a();
                vj9 vj9Var = hbcVar.S1;
                vj9Var.L(a ? vj9Var.e[0] : 0);
                vj9 vj9Var2 = hbcVar.S1;
                if (vj9Var2 != null) {
                    vj9Var2.start();
                }
                hbcVar.o1(false);
                hbcVar.f1();
                hbcVar.v1();
                if (hbcVar.n0 != null) {
                    for (int i7 = 0; i7 < hbcVar.n0.size(); i7++) {
                        ((p9c) hbcVar.n0.get(i7)).e(hbcVar.getThemedColor(((p9c) hbcVar.n0.get(i7)).e), false, false);
                    }
                }
                if (hbcVar.R1) {
                    zac zacVar = hbcVar.u1;
                    if (zacVar == null || !zacVar.a()) {
                        hbcVar.W1.a(0.0f);
                    } else {
                        hbcVar.W1.setVisibility(0);
                        hbcVar.W1.a(hbcVar.s1);
                    }
                    ValueAnimator valueAnimator = hbcVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        hbcVar.U1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(hbcVar.t1, hbcVar.u1.a() ? 1.0f : 0.0f);
                    hbcVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new usb(hbcVar, (byte) 6));
                    hbcVar.U1.addListener(new mac(hbcVar, (byte) 5));
                    hbcVar.U1.setDuration(250L);
                    hbcVar.U1.setInterpolator(m93.f);
                    hbcVar.U1.start();
                    break;
                }
                break;
            default:
                if (hbcVar.getParentActivity() != null && hbcVar.getParentActivity() != null) {
                    boolean z = yxa.a;
                    SharedPreferences.Editor edit = pq7.f1().edit();
                    int i8 = yxa.Q + 1;
                    yxa.Q = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    xs5 xs5Var = new xs5(7, null, hbcVar.getParentActivity(), true);
                    xs5Var.setAlpha(0.0f);
                    xs5Var.setVisibility(4);
                    xs5Var.setShowingDuration(4000L);
                    hbcVar.p0.addView(xs5Var, mgf.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (hbcVar.u1.a()) {
                        xs5Var.setText(xo6.M0(2131746441, null));
                    } else {
                        xs5Var.setText(xo6.M0(2131746440, null));
                    }
                    xs5Var.b();
                    xs5Var.c(hbcVar.T1);
                    xs5Var.setExtraTranslationY(-cn.M(14.0f));
                    break;
                }
                break;
        }
    }
}
