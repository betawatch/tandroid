// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes2.dex */
public final class hy8 extends ro {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hy8(ProfileActivity profileActivity, byte b) {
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

    @Override // ro
    public final void c(Object obj, float f) {
        y35 y35Var;
        a aVar;
        a aVar2;
        xta xtaVar;
        int w0;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                profileActivity.b1 = f;
                break;
            default:
                boolean z = ((profileActivity.n6 > 0.0f ? 1 : (profileActivity.n6 == 0.0f ? 0 : -1)) > 0) != ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0);
                profileActivity.n6 = f;
                y35Var = ((e) profileActivity).glassEngine;
                y35Var.g();
                if (z) {
                    profileActivity.N1();
                }
                profileActivity.d4();
                profileActivity.e4();
                fy8 fy8Var = profileActivity.r;
                if (fy8Var != null && !profileActivity.q2) {
                    Object tag = fy8Var.getTag();
                    fy8Var.setTextColor(vo2.f(f, tag instanceof Integer ? profileActivity.G1(jwb.w0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0])) : profileActivity.G1(jwb.w0(jwb.B8, profileActivity.A0), Boolean.TRUE), jwb.w0(jwb.Ej, profileActivity.A0)));
                }
                profileActivity.g4();
                gy8 gy8Var = profileActivity.v0;
                if (gy8Var != null) {
                    gy8Var.setActionBarActionMode(f);
                }
                f29 f29Var = profileActivity.w0;
                if (f29Var != null) {
                    f29Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int w02 = profileActivity.F6 != null ? -1 : jwb.w0(jwb.ki, profileActivity.A0);
                int i = jwb.Dj;
                int w03 = jwb.w0(i, profileActivity.A0);
                int T0 = am.T0(f, 1.0f, w02, w03);
                profileActivity.f.setTextColor(T0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.F6 != null) {
                        T0 = -1;
                    }
                    drawable.setColorFilter(T0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(am.T0(f, 1.0f, jwb.w0(jwb.h8, profileActivity.A0), w03));
                }
                int w04 = profileActivity.F6 != null ? -1 : jwb.w0(jwb.v8, profileActivity.A0);
                int w05 = jwb.w0(jwb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(am.T0(f, 1.0f, w04, w05), false);
                ai7 ai7Var = profileActivity.F6;
                int w06 = ai7Var != null ? 1090519039 : ai7Var != null ? 553648127 : jwb.w0(jwb.f8, profileActivity.A0);
                int w07 = jwb.w0(jwb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(am.T0(f, 1.0f, w06, w07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    ai7 ai7Var2 = profileActivity.F6;
                    if (ai7Var2 != null) {
                        int g = ai7Var2.g();
                        boolean o = profileActivity.F6.o(jwb.I.o());
                        ai7 ai7Var3 = profileActivity.F6;
                        w0 = jwb.a(0.1f, jwb.I.o() ? -0.1f : -0.08f, vo2.f(0.4f, g, o ? ai7Var3.k() : ai7Var3.i()));
                    } else {
                        w0 = jwb.w0(jwb.oi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(am.T0(f, 1.0f, w0, jwb.w0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    profileActivity.I.setColorFilter(am.T0(f, 1.0f, profileActivity.F6 == null ? jwb.w0(jwb.pi, profileActivity.A0) : -1, jwb.w0(jwb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(am.T0(f, 1.0f, jwb.w0(jwb.oi, profileActivity.A0), jwb.w0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.X3();
                wz8 wz8Var = profileActivity.p0;
                int i2 = wz8.r;
                ProfileActivity profileActivity2 = wz8Var.n;
                if (profileActivity2.M0) {
                    xtaVar = profileActivity2.Q0;
                } else if (profileActivity2.O0) {
                    xtaVar = profileActivity2.S0;
                } else {
                    xtaVar = profileActivity2.U0;
                    if (xtaVar == null) {
                        xtaVar = null;
                    }
                }
                if (xtaVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.a3(0, profileActivity.J1(), true);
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
                return Float.valueOf(profileActivity.b1);
            default:
                return Float.valueOf(profileActivity.n6);
        }
    }
}
