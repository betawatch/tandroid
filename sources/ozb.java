// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ozb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1c b;

    public /* synthetic */ ozb(a1c a1cVar, byte b) {
        this.a = b;
        this.b = a1cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        a1c a1cVar = this.b;
        switch (b) {
            case 0:
                a1cVar.b0 = false;
                int i = a1cVar.Y;
                int i2 = a1cVar.Z;
                eyb eybVar = a1cVar.w;
                int i3 = a1cVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        eybVar.c = i;
                        gyb.r1(false, false);
                    } else if (i2 == 1) {
                        eybVar.d = i;
                        gyb.r1(true, true);
                        a1cVar.w0.m1();
                        a1cVar.X.setHasChanges(a1cVar.W0(a1cVar.n));
                        a1cVar.s1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        eybVar.j = i;
                    } else if (i2 == 1) {
                        int B0 = gyb.B0(gyb.ze);
                        if (i != 0 || B0 == 0) {
                            eybVar.k = i;
                        } else {
                            eybVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int B02 = gyb.B0(gyb.Ae);
                        if (i != 0 || B02 == 0) {
                            eybVar.l = i;
                        } else {
                            eybVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int B03 = gyb.B0(gyb.Be);
                        if (i != 0 || B03 == 0) {
                            eybVar.m = i;
                        } else {
                            eybVar.m = 4294967296L;
                        }
                    }
                    gyb.r1(true, false);
                    a1cVar.X.setHasChanges(a1cVar.W0(a1cVar.n));
                    a1cVar.s1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        eybVar.e = i;
                    } else if (i2 == 1) {
                        eybVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = eybVar.g;
                        eybVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                a1cVar.x0.s(0);
                            }
                        } else if (i != 0) {
                            a1cVar.x0.i(0);
                            a1cVar.k1();
                        }
                    } else {
                        eybVar.h = i;
                    }
                    int i5 = a1cVar.Z;
                    if (i5 >= 0) {
                        a1cVar.M0[1].b(i5, i);
                    }
                    gyb.r1(true, true);
                    a1cVar.w0.m1();
                    a1cVar.X.setHasChanges(a1cVar.W0(a1cVar.n));
                    a1cVar.s1(true);
                }
                int size = a1cVar.k0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    kzb kzbVar = (kzb) a1cVar.k0.get(i6);
                    kzbVar.e(a1cVar.getThemedColor(kzbVar.e), false, false);
                }
                a1cVar.p0.m1();
                a1cVar.w0.m1();
                n91 n91Var = a1cVar.c0;
                if (n91Var != null) {
                    n91Var.invalidate();
                }
                a1cVar.Z = -1;
                break;
            case 1:
                a1cVar.presentFragment(vbb.f0(a1cVar.getMessagesController().M0(Long.valueOf(-a1cVar.L1)), true));
                break;
            case 2:
                a1cVar.r1.N(false);
                boolean a = a1cVar.a.a();
                gb9 gb9Var = a1cVar.P1;
                gb9Var.L(a ? gb9Var.e[0] : 0);
                gb9 gb9Var2 = a1cVar.P1;
                if (gb9Var2 != null) {
                    gb9Var2.start();
                }
                a1cVar.h1(false);
                a1cVar.Y0();
                a1cVar.o1();
                if (a1cVar.k0 != null) {
                    for (int i7 = 0; i7 < a1cVar.k0.size(); i7++) {
                        ((kzb) a1cVar.k0.get(i7)).e(a1cVar.getThemedColor(((kzb) a1cVar.k0.get(i7)).e), false, false);
                    }
                }
                if (a1cVar.O1) {
                    s0c s0cVar = a1cVar.r1;
                    if (s0cVar == null || !s0cVar.a()) {
                        a1cVar.T1.a(0.0f);
                    } else {
                        a1cVar.T1.setVisibility(0);
                        a1cVar.T1.a(a1cVar.p1);
                    }
                    ValueAnimator valueAnimator = a1cVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        a1cVar.R1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(a1cVar.q1, a1cVar.r1.a() ? 1.0f : 0.0f);
                    a1cVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new yjb(a1cVar, b2));
                    a1cVar.R1.addListener(new f0c(a1cVar, (byte) 5));
                    a1cVar.R1.setDuration(250L);
                    a1cVar.R1.setInterpolator(f73.f);
                    a1cVar.R1.start();
                    break;
                }
                break;
            default:
                if (a1cVar.getParentActivity() != null && a1cVar.getParentActivity() != null) {
                    boolean z = joa.a;
                    SharedPreferences.Editor edit = oj7.e1().edit();
                    int i8 = joa.R + 1;
                    joa.R = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    ym5 ym5Var = new ym5(7, null, a1cVar.getParentActivity(), true);
                    ym5Var.setAlpha(0.0f);
                    ym5Var.setVisibility(4);
                    ym5Var.setShowingDuration(4000L);
                    a1cVar.m0.addView(ym5Var, l3f.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (a1cVar.r1.a()) {
                        ym5Var.setText(ki6.M0(2131746522, null));
                    } else {
                        ym5Var.setText(ki6.M0(2131746521, null));
                    }
                    ym5Var.b();
                    ym5Var.c(a1cVar.Q1);
                    ym5Var.setExtraTranslationY(-bm.M(14.0f));
                    break;
                }
                break;
        }
    }
}
