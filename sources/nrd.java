// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nrd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ atd b;

    public /* synthetic */ nrd(atd atdVar, byte b) {
        this.a = b;
        this.b = atdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        byte b2 = 7;
        atd atdVar = this.b;
        switch (b) {
            case 0:
                atdVar.e0 = false;
                int i = atdVar.b0;
                int i2 = atdVar.c0;
                dqd dqdVar = atdVar.w;
                int i3 = atdVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        dqdVar.c = i;
                        fqd.s1(false, false);
                    } else if (i2 == 1) {
                        dqdVar.d = i;
                        fqd.s1(true, true);
                        atdVar.z0.n1();
                        atdVar.a0.setHasChanges(atdVar.d1(atdVar.n));
                        atdVar.z1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        dqdVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = fqd.C0(fqd.ze);
                        if (i != 0 || C0 == 0) {
                            dqdVar.k = i;
                        } else {
                            dqdVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = fqd.C0(fqd.Ae);
                        if (i != 0 || C02 == 0) {
                            dqdVar.l = i;
                        } else {
                            dqdVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = fqd.C0(fqd.Be);
                        if (i != 0 || C03 == 0) {
                            dqdVar.m = i;
                        } else {
                            dqdVar.m = 4294967296L;
                        }
                    }
                    fqd.s1(true, false);
                    atdVar.a0.setHasChanges(atdVar.d1(atdVar.n));
                    atdVar.z1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        dqdVar.e = i;
                    } else if (i2 == 1) {
                        dqdVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = dqdVar.g;
                        dqdVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                atdVar.A0.s(0);
                            }
                        } else if (i != 0) {
                            atdVar.A0.i(0);
                            atdVar.r1();
                        }
                    } else {
                        dqdVar.h = i;
                    }
                    int i5 = atdVar.c0;
                    if (i5 >= 0) {
                        atdVar.P0[1].b(i5, i);
                    }
                    fqd.s1(true, true);
                    atdVar.z0.n1();
                    atdVar.a0.setHasChanges(atdVar.d1(atdVar.n));
                    atdVar.z1(true);
                }
                int size = atdVar.n0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    jrd jrdVar = (jrd) atdVar.n0.get(i6);
                    jrdVar.e(atdVar.getThemedColor(jrdVar.e), false, false);
                }
                atdVar.s0.n1();
                atdVar.z0.n1();
                xa1 xa1Var = atdVar.f0;
                if (xa1Var != null) {
                    xa1Var.invalidate();
                }
                atdVar.c0 = -1;
                break;
            case 1:
                atdVar.presentFragment(fkb.m0(atdVar.getMessagesController().O0(Long.valueOf(-atdVar.O1)), true));
                break;
            case 2:
                atdVar.u1.M0(false);
                boolean a = atdVar.a.a();
                qi9 qi9Var = atdVar.S1;
                qi9Var.L(a ? qi9Var.e[0] : 0);
                qi9 qi9Var2 = atdVar.S1;
                if (qi9Var2 != null) {
                    qi9Var2.start();
                }
                atdVar.o1(false);
                atdVar.f1();
                atdVar.v1();
                if (atdVar.n0 != null) {
                    for (int i7 = 0; i7 < atdVar.n0.size(); i7++) {
                        ((jrd) atdVar.n0.get(i7)).e(atdVar.getThemedColor(((jrd) atdVar.n0.get(i7)).e), false, false);
                    }
                }
                if (atdVar.R1) {
                    ssd ssdVar = atdVar.u1;
                    if (ssdVar == null || !ssdVar.a()) {
                        atdVar.W1.a(0.0f);
                    } else {
                        atdVar.W1.setVisibility(0);
                        atdVar.W1.a(atdVar.s1);
                    }
                    ValueAnimator valueAnimator = atdVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        atdVar.U1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(atdVar.t1, atdVar.u1.a() ? 1.0f : 0.0f);
                    atdVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new zqb(atdVar, b2));
                    atdVar.U1.addListener(new fsd(atdVar, (byte) 5));
                    atdVar.U1.setDuration(250L);
                    atdVar.U1.setInterpolator(c93.f);
                    atdVar.U1.start();
                    break;
                }
                break;
            default:
                if (atdVar.getParentActivity() != null && atdVar.getParentActivity() != null) {
                    boolean z = pwa.a;
                    SharedPreferences.Editor edit = wp7.g1().edit();
                    int i8 = pwa.Q + 1;
                    pwa.Q = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    ms5 ms5Var = new ms5(7, null, atdVar.getParentActivity(), true);
                    ms5Var.setAlpha(0.0f);
                    ms5Var.setVisibility(4);
                    ms5Var.setShowingDuration(4000L);
                    atdVar.p0.addView(ms5Var, hyg.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (atdVar.u1.a()) {
                        ms5Var.setText(oo6.M0(2131746444, null));
                    } else {
                        ms5Var.setText(oo6.M0(2131746443, null));
                    }
                    ms5Var.b();
                    ms5Var.c(atdVar.T1);
                    ms5Var.setExtraTranslationY(-an.M(14.0f));
                    break;
                }
                break;
        }
    }
}
