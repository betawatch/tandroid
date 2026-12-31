// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final class sv8 extends gp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sv8(ProfileActivity profileActivity, byte b) {
        super("headerShadow", (byte) 0);
        this.b = b;
        switch (b) {
            case 1:
                this.c = profileActivity;
                super("avatarAnimationProgress", (byte) 0);
                break;
            default:
                this.c = profileActivity;
                break;
        }
    }

    @Override // gp
    public final void c(Object obj, float f) {
        j35 j35Var;
        a aVar;
        a aVar2;
        woa woaVar;
        int u0;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                profileActivity.e1 = f;
                break;
            default:
                boolean z = ((profileActivity.i6 > 0.0f ? 1 : (profileActivity.i6 == 0.0f ? 0 : -1)) > 0) != ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0);
                profileActivity.i6 = f;
                j35Var = ((e) profileActivity).glassEngine;
                j35Var.g();
                if (z) {
                    profileActivity.U1();
                }
                profileActivity.p4();
                profileActivity.q4();
                pv8 pv8Var = profileActivity.r;
                if (pv8Var != null && !profileActivity.t2) {
                    Object tag = pv8Var.getTag();
                    pv8Var.setTextColor(en2.f(f, tag instanceof Integer ? profileActivity.N1(ave.u0(((Integer) tag).intValue(), profileActivity.D0), Boolean.valueOf(profileActivity.N0[0])) : profileActivity.N1(ave.u0(ave.v8, profileActivity.D0), Boolean.TRUE), ave.u0(ave.yj, profileActivity.D0)));
                }
                profileActivity.s4();
                qv8 qv8Var = profileActivity.y0;
                if (qv8Var != null) {
                    qv8Var.setActionBarActionMode(f);
                }
                iz8 iz8Var = profileActivity.z0;
                if (iz8Var != null) {
                    iz8Var.setActionBarActionMode(f);
                }
                profileActivity.g1.invalidate();
                int u02 = profileActivity.B6 != null ? -1 : ave.u0(ave.ei, profileActivity.D0);
                int i = ave.xj;
                int u03 = ave.u0(i, profileActivity.D0);
                int U0 = pm.U0(f, 1.0f, u02, u03);
                profileActivity.f.setTextColor(U0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.B6 != null) {
                        U0 = -1;
                    }
                    drawable.setColorFilter(U0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.O != null) {
                    profileActivity.O.b(pm.U0(f, 1.0f, ave.u0(ave.b8, profileActivity.D0), u03));
                }
                int u04 = profileActivity.B6 != null ? -1 : ave.u0(ave.p8, profileActivity.D0);
                int u05 = ave.u0(ave.s8, profileActivity.D0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(pm.U0(f, 1.0f, u04, u05), false);
                wf7 wf7Var = profileActivity.B6;
                int u06 = wf7Var != null ? 1090519039 : wf7Var != null ? 553648127 : ave.u0(ave.Z7, profileActivity.D0);
                int u07 = ave.u0(ave.t8, profileActivity.D0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(pm.U0(f, 1.0f, u06, u07), false);
                profileActivity.g1.invalidate();
                if (profileActivity.y != null) {
                    wf7 wf7Var2 = profileActivity.B6;
                    if (wf7Var2 != null) {
                        int g = wf7Var2.g();
                        boolean o = profileActivity.B6.o(ave.I.o());
                        wf7 wf7Var3 = profileActivity.B6;
                        u0 = ave.a(0.1f, ave.I.o() ? -0.1f : -0.08f, en2.f(0.4f, g, o ? wf7Var3.k() : wf7Var3.i()));
                    } else {
                        u0 = ave.u0(ave.ii, profileActivity.D0);
                    }
                    profileActivity.y.setColorFilter(pm.U0(f, 1.0f, u0, ave.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.setColorFilter(pm.U0(f, 1.0f, profileActivity.B6 == null ? ave.u0(ave.ji, profileActivity.D0) : -1, ave.u0(ave.X5, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.H != null) {
                    profileActivity.H.setColorFilter(pm.U0(f, 1.0f, ave.u0(ave.ii, profileActivity.D0), ave.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.j4();
                yw8 yw8Var = profileActivity.s0;
                int i2 = yw8.r;
                ProfileActivity profileActivity2 = yw8Var.n;
                if (profileActivity2.P0) {
                    woaVar = profileActivity2.T0;
                } else if (profileActivity2.R0) {
                    woaVar = profileActivity2.V0;
                } else {
                    woaVar = profileActivity2.X0;
                    if (woaVar == null) {
                        woaVar = null;
                    }
                }
                if (woaVar != null) {
                    if (profileActivity.Q0 || profileActivity.R0 || profileActivity.P0) {
                        profileActivity.l3(0, profileActivity.Q1(), true);
                        break;
                    }
                }
                break;
        }
    }

    @Override // android.util.Property
    public final Object get(Object obj) {
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                return Float.valueOf(profileActivity.e1);
            default:
                return Float.valueOf(profileActivity.i6);
        }
    }
}
