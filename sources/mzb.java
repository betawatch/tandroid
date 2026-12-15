// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class mzb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ y0c b;

    public /* synthetic */ mzb(y0c y0cVar, byte b) {
        this.a = b;
        this.b = y0cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 4;
        y0c y0cVar = this.b;
        switch (b) {
            case 0:
                y0cVar.b0 = false;
                int i = y0cVar.Y;
                int i2 = y0cVar.Z;
                cyb cybVar = y0cVar.w;
                int i3 = y0cVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        cybVar.c = i;
                        eyb.r1(false, false);
                    } else if (i2 == 1) {
                        cybVar.d = i;
                        eyb.r1(true, true);
                        y0cVar.w0.m1();
                        y0cVar.X.setHasChanges(y0cVar.W0(y0cVar.n));
                        y0cVar.s1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        cybVar.j = i;
                    } else if (i2 == 1) {
                        int B0 = eyb.B0(eyb.ze);
                        if (i != 0 || B0 == 0) {
                            cybVar.k = i;
                        } else {
                            cybVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int B02 = eyb.B0(eyb.Ae);
                        if (i != 0 || B02 == 0) {
                            cybVar.l = i;
                        } else {
                            cybVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int B03 = eyb.B0(eyb.Be);
                        if (i != 0 || B03 == 0) {
                            cybVar.m = i;
                        } else {
                            cybVar.m = 4294967296L;
                        }
                    }
                    eyb.r1(true, false);
                    y0cVar.X.setHasChanges(y0cVar.W0(y0cVar.n));
                    y0cVar.s1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        cybVar.e = i;
                    } else if (i2 == 1) {
                        cybVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = cybVar.g;
                        cybVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                y0cVar.x0.s(0);
                            }
                        } else if (i != 0) {
                            y0cVar.x0.i(0);
                            y0cVar.k1();
                        }
                    } else {
                        cybVar.h = i;
                    }
                    int i5 = y0cVar.Z;
                    if (i5 >= 0) {
                        y0cVar.M0[1].b(i5, i);
                    }
                    eyb.r1(true, true);
                    y0cVar.w0.m1();
                    y0cVar.X.setHasChanges(y0cVar.W0(y0cVar.n));
                    y0cVar.s1(true);
                }
                int size = y0cVar.k0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    izb izbVar = (izb) y0cVar.k0.get(i6);
                    izbVar.e(y0cVar.getThemedColor(izbVar.e), false, false);
                }
                y0cVar.p0.m1();
                y0cVar.w0.m1();
                n91 n91Var = y0cVar.c0;
                if (n91Var != null) {
                    n91Var.invalidate();
                }
                y0cVar.Z = -1;
                break;
            case 1:
                y0cVar.presentFragment(tbb.f0(y0cVar.getMessagesController().M0(Long.valueOf(-y0cVar.L1)), true));
                break;
            case 2:
                y0cVar.r1.N(false);
                boolean a = y0cVar.a.a();
                eb9 eb9Var = y0cVar.P1;
                eb9Var.L(a ? eb9Var.e[0] : 0);
                eb9 eb9Var2 = y0cVar.P1;
                if (eb9Var2 != null) {
                    eb9Var2.start();
                }
                y0cVar.h1(false);
                y0cVar.Y0();
                y0cVar.o1();
                if (y0cVar.k0 != null) {
                    for (int i7 = 0; i7 < y0cVar.k0.size(); i7++) {
                        ((izb) y0cVar.k0.get(i7)).e(y0cVar.getThemedColor(((izb) y0cVar.k0.get(i7)).e), false, false);
                    }
                }
                if (y0cVar.O1) {
                    q0c q0cVar = y0cVar.r1;
                    if (q0cVar == null || !q0cVar.a()) {
                        y0cVar.T1.a(0.0f);
                    } else {
                        y0cVar.T1.setVisibility(0);
                        y0cVar.T1.a(y0cVar.p1);
                    }
                    ValueAnimator valueAnimator = y0cVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        y0cVar.R1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(y0cVar.q1, y0cVar.r1.a() ? 1.0f : 0.0f);
                    y0cVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new wjb(y0cVar, b2));
                    y0cVar.R1.addListener(new d0c(y0cVar, (byte) 5));
                    y0cVar.R1.setDuration(250L);
                    y0cVar.R1.setInterpolator(f73.f);
                    y0cVar.R1.start();
                    break;
                }
                break;
            default:
                if (y0cVar.getParentActivity() != null && y0cVar.getParentActivity() != null) {
                    boolean z = hoa.a;
                    SharedPreferences.Editor edit = mj7.e1().edit();
                    int i8 = hoa.R + 1;
                    hoa.R = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    wm5 wm5Var = new wm5(7, null, y0cVar.getParentActivity(), true);
                    wm5Var.setAlpha(0.0f);
                    wm5Var.setVisibility(4);
                    wm5Var.setShowingDuration(4000L);
                    y0cVar.m0.addView(wm5Var, j3f.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (y0cVar.r1.a()) {
                        wm5Var.setText(ii6.M0(2131746522, null));
                    } else {
                        wm5Var.setText(ii6.M0(2131746521, null));
                    }
                    wm5Var.b();
                    wm5Var.c(y0cVar.Q1);
                    wm5Var.setExtraTranslationY(-bm.M(14.0f));
                    break;
                }
                break;
        }
    }
}
