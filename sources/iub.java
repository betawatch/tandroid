// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes2.dex */
public final /* synthetic */ class iub implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uvb b;

    public /* synthetic */ iub(uvb uvbVar, byte b) {
        this.a = b;
        this.b = uvbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        uvb uvbVar = this.b;
        switch (b) {
            case 0:
                uvbVar.b0 = false;
                int i = uvbVar.Y;
                int i2 = uvbVar.Z;
                ctb ctbVar = uvbVar.w;
                int i3 = uvbVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        ctbVar.c = i;
                        etb.r1(false, false);
                    } else if (i2 == 1) {
                        ctbVar.d = i;
                        etb.r1(true, true);
                        uvbVar.w0.l1();
                        uvbVar.X.setHasChanges(uvbVar.V0(uvbVar.n));
                        uvbVar.r1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        ctbVar.j = i;
                    } else if (i2 == 1) {
                        int C0 = etb.C0(etb.Fe);
                        if (i != 0 || C0 == 0) {
                            ctbVar.k = i;
                        } else {
                            ctbVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int C02 = etb.C0(etb.Ge);
                        if (i != 0 || C02 == 0) {
                            ctbVar.l = i;
                        } else {
                            ctbVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int C03 = etb.C0(etb.He);
                        if (i != 0 || C03 == 0) {
                            ctbVar.m = i;
                        } else {
                            ctbVar.m = 4294967296L;
                        }
                    }
                    etb.r1(true, false);
                    uvbVar.X.setHasChanges(uvbVar.V0(uvbVar.n));
                    uvbVar.r1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        ctbVar.e = i;
                    } else if (i2 == 1) {
                        ctbVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = ctbVar.g;
                        ctbVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                uvbVar.x0.s(0);
                            }
                        } else if (i != 0) {
                            uvbVar.x0.i(0);
                            uvbVar.j1();
                        }
                    } else {
                        ctbVar.h = i;
                    }
                    int i5 = uvbVar.Z;
                    if (i5 >= 0) {
                        uvbVar.M0[1].b(i5, i);
                    }
                    etb.r1(true, true);
                    uvbVar.w0.l1();
                    uvbVar.X.setHasChanges(uvbVar.V0(uvbVar.n));
                    uvbVar.r1(true);
                }
                int size = uvbVar.k0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    eub eubVar = (eub) uvbVar.k0.get(i6);
                    eubVar.e(uvbVar.getThemedColor(eubVar.e), false, false);
                }
                uvbVar.p0.l1();
                uvbVar.w0.l1();
                m81 m81Var = uvbVar.c0;
                if (m81Var != null) {
                    m81Var.invalidate();
                }
                uvbVar.Z = -1;
                break;
            case 1:
                uvbVar.presentFragment(w6b.e0(uvbVar.getMessagesController().M0(Long.valueOf(-uvbVar.L1)), true));
                break;
            case 2:
                uvbVar.r1.K(false);
                boolean b2 = uvbVar.a.b();
                t69 t69Var = uvbVar.P1;
                t69Var.K(b2 ? t69Var.e[0] : 0);
                t69 t69Var2 = uvbVar.P1;
                if (t69Var2 != null) {
                    t69Var2.start();
                }
                uvbVar.g1(false);
                uvbVar.X0();
                uvbVar.n1();
                if (uvbVar.k0 != null) {
                    for (int i7 = 0; i7 < uvbVar.k0.size(); i7++) {
                        ((eub) uvbVar.k0.get(i7)).e(uvbVar.getThemedColor(((eub) uvbVar.k0.get(i7)).e), false, false);
                    }
                }
                if (uvbVar.O1) {
                    mvb mvbVar = uvbVar.r1;
                    if (mvbVar == null || !mvbVar.b()) {
                        uvbVar.T1.a(0.0f);
                    } else {
                        uvbVar.T1.setVisibility(0);
                        uvbVar.T1.a(uvbVar.p1);
                    }
                    ValueAnimator valueAnimator = uvbVar.R1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        uvbVar.R1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(uvbVar.q1, uvbVar.r1.b() ? 1.0f : 0.0f);
                    uvbVar.R1 = ofFloat;
                    ofFloat.addUpdateListener(new nia(uvbVar, (byte) 26));
                    uvbVar.R1.addListener(new zub(uvbVar, (byte) 5));
                    uvbVar.R1.setDuration(250L);
                    uvbVar.R1.setInterpolator(q53.f);
                    uvbVar.R1.start();
                    break;
                }
                break;
            default:
                if (uvbVar.getParentActivity() != null && uvbVar.getParentActivity() != null) {
                    boolean z = wja.a;
                    SharedPreferences.Editor edit = fg7.e1().edit();
                    int i8 = wja.R + 1;
                    wja.R = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    lj5 lj5Var = new lj5(7, null, uvbVar.getParentActivity(), true);
                    lj5Var.setAlpha(0.0f);
                    lj5Var.setVisibility(4);
                    lj5Var.setShowingDuration(4000L);
                    uvbVar.m0.addView(lj5Var, vxe.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (uvbVar.r1.b()) {
                        lj5Var.setText(ue6.M0(2131746597, null));
                    } else {
                        lj5Var.setText(ue6.M0(2131746596, null));
                    }
                    lj5Var.b();
                    lj5Var.c(uvbVar.Q1);
                    lj5Var.setExtraTranslationY(-gl.M(14.0f));
                    break;
                }
                break;
        }
    }
}
