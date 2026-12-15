// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final class mz8 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public mz8(ProfileActivity profileActivity, byte b) {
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

    @Override // so
    public final void c(Object obj, float f) {
        m45 m45Var;
        a aVar;
        a aVar2;
        jva jvaVar;
        int u0;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                profileActivity.b1 = f;
                break;
            default:
                boolean z = ((profileActivity.n6 > 0.0f ? 1 : (profileActivity.n6 == 0.0f ? 0 : -1)) > 0) != ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0);
                profileActivity.n6 = f;
                m45Var = ((e) profileActivity).glassEngine;
                m45Var.g();
                if (z) {
                    profileActivity.N1();
                }
                profileActivity.d4();
                profileActivity.e4();
                kz8 kz8Var = profileActivity.r;
                if (kz8Var != null && !profileActivity.q2) {
                    Object tag = kz8Var.getTag();
                    kz8Var.setTextColor(hp2.f(f, tag instanceof Integer ? profileActivity.G1(eyb.u0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0])) : profileActivity.G1(eyb.u0(eyb.v8, profileActivity.A0), Boolean.TRUE), eyb.u0(eyb.yj, profileActivity.A0)));
                }
                profileActivity.g4();
                lz8 lz8Var = profileActivity.v0;
                if (lz8Var != null) {
                    lz8Var.setActionBarActionMode(f);
                }
                m39 m39Var = profileActivity.w0;
                if (m39Var != null) {
                    m39Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int u02 = profileActivity.F6 != null ? -1 : eyb.u0(eyb.ei, profileActivity.A0);
                int i = eyb.xj;
                int u03 = eyb.u0(i, profileActivity.A0);
                int T0 = bm.T0(f, 1.0f, u02, u03);
                profileActivity.f.setTextColor(T0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.F6 != null) {
                        T0 = -1;
                    }
                    drawable.setColorFilter(T0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(bm.T0(f, 1.0f, eyb.u0(eyb.b8, profileActivity.A0), u03));
                }
                int u04 = profileActivity.F6 != null ? -1 : eyb.u0(eyb.p8, profileActivity.A0);
                int u05 = eyb.u0(eyb.s8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(bm.T0(f, 1.0f, u04, u05), false);
                bj7 bj7Var = profileActivity.F6;
                int u06 = bj7Var != null ? 1090519039 : bj7Var != null ? 553648127 : eyb.u0(eyb.Z7, profileActivity.A0);
                int u07 = eyb.u0(eyb.t8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(bm.T0(f, 1.0f, u06, u07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    bj7 bj7Var2 = profileActivity.F6;
                    if (bj7Var2 != null) {
                        int g = bj7Var2.g();
                        boolean o = profileActivity.F6.o(eyb.I.o());
                        bj7 bj7Var3 = profileActivity.F6;
                        u0 = eyb.a(0.1f, eyb.I.o() ? -0.1f : -0.08f, hp2.f(0.4f, g, o ? bj7Var3.k() : bj7Var3.i()));
                    } else {
                        u0 = eyb.u0(eyb.ii, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(bm.T0(f, 1.0f, u0, eyb.u0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    profileActivity.I.setColorFilter(bm.T0(f, 1.0f, profileActivity.F6 == null ? eyb.u0(eyb.ji, profileActivity.A0) : -1, eyb.u0(eyb.X5, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(bm.T0(f, 1.0f, eyb.u0(eyb.ii, profileActivity.A0), eyb.u0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.X3();
                c19 c19Var = profileActivity.p0;
                int i2 = c19.r;
                ProfileActivity profileActivity2 = c19Var.n;
                if (profileActivity2.M0) {
                    jvaVar = profileActivity2.Q0;
                } else if (profileActivity2.O0) {
                    jvaVar = profileActivity2.S0;
                } else {
                    jvaVar = profileActivity2.U0;
                    if (jvaVar == null) {
                        jvaVar = null;
                    }
                }
                if (jvaVar != null) {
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
