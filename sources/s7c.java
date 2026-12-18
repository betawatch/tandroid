// default package

import android.animation.ValueAnimator;
import android.content.SharedPreferences;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class s7c implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f9c b;

    public /* synthetic */ s7c(f9c f9cVar, byte b) {
        this.a = b;
        this.b = f9cVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        f9c f9cVar = this.b;
        switch (b) {
            case 0:
                f9cVar.e0 = false;
                int i = f9cVar.b0;
                int i2 = f9cVar.c0;
                h6c h6cVar = f9cVar.w;
                int i3 = f9cVar.n;
                if (i3 == 1) {
                    if (i2 == 0) {
                        h6cVar.c = i;
                        j6c.r1(false, false);
                    } else if (i2 == 1) {
                        h6cVar.d = i;
                        j6c.r1(true, true);
                        f9cVar.z0.m1();
                        f9cVar.a0.setHasChanges(f9cVar.d1(f9cVar.n));
                        f9cVar.z1(true);
                    }
                } else if (i3 == 2) {
                    if (i2 == 0) {
                        h6cVar.j = i;
                    } else if (i2 == 1) {
                        int B0 = j6c.B0(j6c.ze);
                        if (i != 0 || B0 == 0) {
                            h6cVar.k = i;
                        } else {
                            h6cVar.k = 4294967296L;
                        }
                    } else if (i2 == 2) {
                        int B02 = j6c.B0(j6c.Ae);
                        if (i != 0 || B02 == 0) {
                            h6cVar.l = i;
                        } else {
                            h6cVar.l = 4294967296L;
                        }
                    } else if (i2 == 3) {
                        int B03 = j6c.B0(j6c.Be);
                        if (i != 0 || B03 == 0) {
                            h6cVar.m = i;
                        } else {
                            h6cVar.m = 4294967296L;
                        }
                    }
                    j6c.r1(true, false);
                    f9cVar.a0.setHasChanges(f9cVar.d1(f9cVar.n));
                    f9cVar.z1(true);
                } else if (i3 == 3) {
                    if (i2 == 0) {
                        h6cVar.e = i;
                    } else if (i2 == 1) {
                        h6cVar.f = i;
                    } else if (i2 == 2) {
                        int i4 = h6cVar.g;
                        h6cVar.g = i;
                        if (i4 != 0) {
                            if (i == 0) {
                                f9cVar.A0.s(0);
                            }
                        } else if (i != 0) {
                            f9cVar.A0.i(0);
                            f9cVar.r1();
                        }
                    } else {
                        h6cVar.h = i;
                    }
                    int i5 = f9cVar.c0;
                    if (i5 >= 0) {
                        f9cVar.P0[1].b(i5, i);
                    }
                    j6c.r1(true, true);
                    f9cVar.z0.m1();
                    f9cVar.a0.setHasChanges(f9cVar.d1(f9cVar.n));
                    f9cVar.z1(true);
                }
                int size = f9cVar.n0.size();
                for (int i6 = 0; i6 < size; i6++) {
                    o7c o7cVar = (o7c) f9cVar.n0.get(i6);
                    o7cVar.e(f9cVar.getThemedColor(o7cVar.e), false, false);
                }
                f9cVar.s0.m1();
                f9cVar.z0.m1();
                ea1 ea1Var = f9cVar.f0;
                if (ea1Var != null) {
                    ea1Var.invalidate();
                }
                f9cVar.c0 = -1;
                break;
            case 1:
                f9cVar.presentFragment(njb.l0(f9cVar.getMessagesController().M0(Long.valueOf(-f9cVar.O1)), true));
                break;
            case 2:
                f9cVar.u1.m(false);
                boolean a = f9cVar.a.a();
                bi9 bi9Var = f9cVar.S1;
                bi9Var.L(a ? bi9Var.e[0] : 0);
                bi9 bi9Var2 = f9cVar.S1;
                if (bi9Var2 != null) {
                    bi9Var2.start();
                }
                f9cVar.o1(false);
                f9cVar.f1();
                f9cVar.v1();
                if (f9cVar.n0 != null) {
                    for (int i7 = 0; i7 < f9cVar.n0.size(); i7++) {
                        ((o7c) f9cVar.n0.get(i7)).e(f9cVar.getThemedColor(((o7c) f9cVar.n0.get(i7)).e), false, false);
                    }
                }
                if (f9cVar.R1) {
                    x8c x8cVar = f9cVar.u1;
                    if (x8cVar == null || !x8cVar.a()) {
                        f9cVar.W1.a(0.0f);
                    } else {
                        f9cVar.W1.setVisibility(0);
                        f9cVar.W1.a(f9cVar.s1);
                    }
                    ValueAnimator valueAnimator = f9cVar.U1;
                    if (valueAnimator != null) {
                        valueAnimator.removeAllListeners();
                        f9cVar.U1.cancel();
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f9cVar.t1, f9cVar.u1.a() ? 1.0f : 0.0f);
                    f9cVar.U1 = ofFloat;
                    ofFloat.addUpdateListener(new grb(f9cVar, (byte) 5));
                    f9cVar.U1.addListener(new k8c(f9cVar, (byte) 5));
                    f9cVar.U1.setDuration(250L);
                    f9cVar.U1.setInterpolator(i83.f);
                    f9cVar.U1.start();
                    break;
                }
                break;
            default:
                if (f9cVar.getParentActivity() != null && f9cVar.getParentActivity() != null) {
                    boolean z = hwa.a;
                    SharedPreferences.Editor edit = ep7.e1().edit();
                    int i8 = hwa.R + 1;
                    hwa.R = i8;
                    edit.putInt("dayNightWallpaperSwitchHint", i8);
                    edit.apply();
                    qr5 qr5Var = new qr5(7, null, f9cVar.getParentActivity(), true);
                    qr5Var.setAlpha(0.0f);
                    qr5Var.setVisibility(4);
                    qr5Var.setShowingDuration(4000L);
                    f9cVar.p0.addView(qr5Var, zdf.d(-2, -2.0f, 51, 4.0f, 0.0f, 4.0f, 0.0f));
                    if (f9cVar.u1.a()) {
                        qr5Var.setText(on6.M0(2131746486, null));
                    } else {
                        qr5Var.setText(on6.M0(2131746485, null));
                    }
                    qr5Var.b();
                    qr5Var.c(f9cVar.T1);
                    qr5Var.setExtraTranslationY(-cm.M(14.0f));
                    break;
                }
                break;
        }
    }
}
