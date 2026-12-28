// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ike implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ple b;

    public /* synthetic */ ike(ple pleVar, byte b) {
        this.a = b;
        this.b = pleVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 7;
        ple pleVar = this.b;
        switch (b) {
            case 0:
                pleVar.e0 = false;
                int i = pleVar.b0;
                int i2 = pleVar.c0;
                yie yieVar = pleVar.w;
                int i3 = pleVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        yieVar.c = i;
                        aje.s1(false, false);
                    } else if (i2 == 1) {
                        yieVar.d = i;
                        aje.s1(true, true);
                        pleVar.z0.n1();
                        pleVar.a0.setHasChanges(pleVar.d1(pleVar.n));
                        pleVar.z1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        yieVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = aje.C0(aje.ze);
                        if (i != 0 || C0 == 0) {
                            yieVar.k = i;
                        } else {
                            yieVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = aje.C0(aje.Ae);
                        if (i != 0 || C02 == 0) {
                            yieVar.l = i;
                        } else {
                            yieVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = aje.C0(aje.Be);
                        if (i != 0 || C03 == 0) {
                            yieVar.m = i;
                        } else {
                            yieVar.m = 4294967296L;
                        }
                    }
                    aje.s1(true, false);
                    pleVar.a0.setHasChanges(pleVar.d1(pleVar.n));
                    pleVar.z1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        yieVar.e = i;
                    } else if (i2 == 1) {
                        yieVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = yieVar.g;
                        yieVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                pleVar.A0.s(0);
                            }
                        } else if (i != 0) {
                            pleVar.A0.i(0);
                            pleVar.r1();
                        }
                    } else {
                        yieVar.h = i;
                    }
                    int i5 = pleVar.c0;
                    if (i5 >= 0) {
                        pleVar.P0[1].b(i5, i);
                    }
                    aje.s1(true, true);
                    pleVar.z0.n1();
                    pleVar.a0.setHasChanges(pleVar.d1(pleVar.n));
                    pleVar.z1(true);
                }
                int size = pleVar.n0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    eke ekeVar = (eke) pleVar.n0.get(i6);
                    ekeVar.e(pleVar.getThemedColor(ekeVar.e), false, false);
                }
                pleVar.s0.n1();
                pleVar.z0.n1();
                t91 t91Var = pleVar.f0;
                if (t91Var != null) {
                    t91Var.invalidate();
                }
                pleVar.c0 = -1;
                break;
            case 1:
                pleVar.presentFragment(z9b.m0(pleVar.getMessagesController().O0(Long.valueOf(-pleVar.O1)), true));
                break;
            case 2:
                pleVar.u1.t(false);
                boolean a = pleVar.a.a();
                pa9 pa9Var = pleVar.S1;
                pa9Var.L(a ? pa9Var.e[0] : 0);
                pa9 pa9Var2 = pleVar.S1;
                if (pa9Var2 != null) {
                    pa9Var2.start();
                }
                pleVar.o1(false);
                pleVar.f1();
                pleVar.v1();
                if (pleVar.n0 != null) {
                    for (int i7 = 0; i7 < pleVar.n0.size(); i7++) {
                        ((eke) pleVar.n0.get(i7)).e(pleVar.getThemedColor(((eke) pleVar.n0.get(i7)).e), false, false);
                    }
                }
                if (pleVar.R1) {
                    ile ileVar = pleVar.u1;
                    if (ileVar == null || !ileVar.a()) {
                        pleVar.W1.a(0.0f);
                    } else {
                        pleVar.W1.setVisibility(0);
                        pleVar.W1.a(pleVar.s1);
                    }
                    ValueAnimator valueAnimator = pleVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        pleVar.U1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(pleVar.t1, pleVar.u1.a() ? 1.0f : 0.0f);
                    pleVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new ogb(pleVar, b2));
                    pleVar.U1.addListener(new zke(pleVar, (byte) 7));
                    pleVar.U1.setDuration(250L);
                    pleVar.U1.setInterpolator(h63.f);
                    pleVar.U1.start();
                    break;
                }
                break;
            default:
                if (pleVar.getParentActivity() != null && pleVar.getParentActivity() != null) {
                    boolean z = fna.a;
                    SharedPreferences.Editor edit = gj7.g1().edit();
                    int i8 = fna.Q + 1;
                    fna.Q = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    zm5 zm5Var = new zm5(7, null, pleVar.getParentActivity(), true);
                    zm5Var.setAlpha(0.0f);
                    zm5Var.setVisibility(4);
                    zm5Var.setShowingDuration(4000L);
                    pleVar.p0.addView(zm5Var, nqh.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (pleVar.u1.a()) {
                        zm5Var.setText(ki6.M0(2131746444, null));
                    } else {
                        zm5Var.setText(ki6.M0(2131746443, null));
                    }
                    zm5Var.b();
                    zm5Var.c(pleVar.T1);
                    zm5Var.setExtraTranslationY(-nm.M(14.0f));
                    break;
                }
                break;
        }
    }
}
