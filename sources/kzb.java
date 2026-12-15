// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kzb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w0c b;

    public /* synthetic */ kzb(w0c w0cVar, byte b) {
        this.a = b;
        this.b = w0cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        w0c w0cVar = this.b;
        switch (b) {
            case 0:
                w0cVar.b0 = false;
                int i = w0cVar.Y;
                int i2 = w0cVar.Z;
                ayb aybVar = w0cVar.w;
                int i3 = w0cVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        aybVar.c = i;
                        cyb.r1(false, false);
                    } else if (i2 == 1) {
                        aybVar.d = i;
                        cyb.r1(true, true);
                        w0cVar.w0.m1();
                        w0cVar.X.setHasChanges(w0cVar.W0(w0cVar.n));
                        w0cVar.s1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        aybVar.j = i;
                    } else if (i2 == 1) {
                        int B0 = cyb.B0(cyb.ze);
                        if (i != 0 || B0 == 0) {
                            aybVar.k = i;
                        } else {
                            aybVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int B02 = cyb.B0(cyb.Ae);
                        if (i != 0 || B02 == 0) {
                            aybVar.l = i;
                        } else {
                            aybVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int B03 = cyb.B0(cyb.Be);
                        if (i != 0 || B03 == 0) {
                            aybVar.m = i;
                        } else {
                            aybVar.m = 4294967296L;
                        }
                    }
                    cyb.r1(true, false);
                    w0cVar.X.setHasChanges(w0cVar.W0(w0cVar.n));
                    w0cVar.s1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        aybVar.e = i;
                    } else if (i2 == 1) {
                        aybVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = aybVar.g;
                        aybVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                w0cVar.x0.s(0);
                            }
                        } else if (i != 0) {
                            w0cVar.x0.i(0);
                            w0cVar.k1();
                        }
                    } else {
                        aybVar.h = i;
                    }
                    int i5 = w0cVar.Z;
                    if (i5 >= 0) {
                        w0cVar.M0[1].b(i5, i);
                    }
                    cyb.r1(true, true);
                    w0cVar.w0.m1();
                    w0cVar.X.setHasChanges(w0cVar.W0(w0cVar.n));
                    w0cVar.s1(true);
                }
                int size = w0cVar.k0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    gzb gzbVar = (gzb) w0cVar.k0.get(i6);
                    gzbVar.e(w0cVar.getThemedColor(gzbVar.e), false, false);
                }
                w0cVar.p0.m1();
                w0cVar.w0.m1();
                n91 n91Var = w0cVar.c0;
                if (n91Var != null) {
                    n91Var.invalidate();
                }
                w0cVar.Z = -1;
                break;
            case 1:
                w0cVar.presentFragment(sbb.f0(w0cVar.getMessagesController().M0(Long.valueOf(-w0cVar.L1)), true));
                break;
            case 2:
                w0cVar.r1.N(false);
                boolean a = w0cVar.a.a();
                db9 db9Var = w0cVar.P1;
                db9Var.L(a ? db9Var.e[0] : 0);
                db9 db9Var2 = w0cVar.P1;
                if (db9Var2 != null) {
                    db9Var2.start();
                }
                w0cVar.h1(false);
                w0cVar.Y0();
                w0cVar.o1();
                if (w0cVar.k0 != null) {
                    for (int i7 = 0; i7 < w0cVar.k0.size(); i7++) {
                        ((gzb) w0cVar.k0.get(i7)).e(w0cVar.getThemedColor(((gzb) w0cVar.k0.get(i7)).e), false, false);
                    }
                }
                if (w0cVar.O1) {
                    o0c o0cVar = w0cVar.r1;
                    if (o0cVar == null || !o0cVar.a()) {
                        w0cVar.T1.a(0.0f);
                    } else {
                        w0cVar.T1.setVisibility(0);
                        w0cVar.T1.a(w0cVar.p1);
                    }
                    ValueAnimator valueAnimator = w0cVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        w0cVar.R1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(w0cVar.q1, w0cVar.r1.a() ? 1.0f : 0.0f);
                    w0cVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new tjb(w0cVar, b2));
                    w0cVar.R1.addListener(new b0c(w0cVar, (byte) 5));
                    w0cVar.R1.setDuration(250L);
                    w0cVar.R1.setInterpolator(f73.f);
                    w0cVar.R1.start();
                    break;
                }
                break;
            default:
                if (w0cVar.getParentActivity() != null && w0cVar.getParentActivity() != null) {
                    boolean z = goa.a;
                    SharedPreferences.Editor edit = lj7.e1().edit();
                    int i8 = goa.R + 1;
                    goa.R = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    vm5 vm5Var = new vm5(7, null, w0cVar.getParentActivity(), true);
                    vm5Var.setAlpha(0.0f);
                    vm5Var.setVisibility(4);
                    vm5Var.setShowingDuration(4000L);
                    w0cVar.m0.addView(vm5Var, h3f.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (w0cVar.r1.a()) {
                        vm5Var.setText(hi6.M0(2131746522, null));
                    } else {
                        vm5Var.setText(hi6.M0(2131746521, null));
                    }
                    vm5Var.b();
                    vm5Var.c(w0cVar.Q1);
                    vm5Var.setExtraTranslationY(-bm.M(14.0f));
                    break;
                }
                break;
        }
    }
}
