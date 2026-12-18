// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes2.dex */
public final class h69 extends to {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h69(ProfileActivity profileActivity, byte b) {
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

    @Override // to
    public final void b(Object obj, float f) {
        b95 b95Var;
        a aVar;
        a aVar2;
        g3b g3bVar;
        int u0;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                profileActivity.e1 = f;
                break;
            default:
                boolean z = ((profileActivity.q6 > 0.0f ? 1 : (profileActivity.q6 == 0.0f ? 0 : -1)) > 0) != ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0);
                profileActivity.q6 = f;
                b95Var = ((e) profileActivity).glassEngine;
                b95Var.g();
                if (z) {
                    profileActivity.U1();
                }
                profileActivity.k4();
                profileActivity.l4();
                f69 f69Var = profileActivity.r;
                if (f69Var != null && !profileActivity.t2) {
                    Object tag = f69Var.getTag();
                    f69Var.setTextColor(lq2.f(f, tag instanceof Integer ? profileActivity.N1(j6c.u0(((Integer) tag).intValue(), profileActivity.D0), Boolean.valueOf(profileActivity.N0[0])) : profileActivity.N1(j6c.u0(j6c.v8, profileActivity.D0), Boolean.TRUE), j6c.u0(j6c.yj, profileActivity.D0)));
                }
                profileActivity.n4();
                g69 g69Var = profileActivity.y0;
                if (g69Var != null) {
                    g69Var.setActionBarActionMode(f);
                }
                ga9 ga9Var = profileActivity.z0;
                if (ga9Var != null) {
                    ga9Var.setActionBarActionMode(f);
                }
                profileActivity.g1.invalidate();
                int u02 = profileActivity.I6 != null ? -1 : j6c.u0(j6c.ei, profileActivity.D0);
                int i = j6c.xj;
                int u03 = j6c.u0(i, profileActivity.D0);
                int T0 = cm.T0(f, 1.0f, u02, u03);
                profileActivity.f.setTextColor(T0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.I6 != null) {
                        T0 = -1;
                    }
                    drawable.setColorFilter(T0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.O != null) {
                    profileActivity.O.b(cm.T0(f, 1.0f, j6c.u0(j6c.b8, profileActivity.D0), u03));
                }
                int u04 = profileActivity.I6 != null ? -1 : j6c.u0(j6c.p8, profileActivity.D0);
                int u05 = j6c.u0(j6c.s8, profileActivity.D0);
                aVar = ((e) profileActivity).actionBar;
                aVar.J(cm.T0(f, 1.0f, u04, u05), false);
                uo7 uo7Var = profileActivity.I6;
                int u06 = uo7Var != null ? 1090519039 : uo7Var != null ? 553648127 : j6c.u0(j6c.Z7, profileActivity.D0);
                int u07 = j6c.u0(j6c.t8, profileActivity.D0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.I(cm.T0(f, 1.0f, u06, u07), false);
                profileActivity.g1.invalidate();
                if (profileActivity.y != null) {
                    uo7 uo7Var2 = profileActivity.I6;
                    if (uo7Var2 != null) {
                        int g = uo7Var2.g();
                        boolean o = profileActivity.I6.o(j6c.I.o());
                        uo7 uo7Var3 = profileActivity.I6;
                        u0 = j6c.a(0.1f, j6c.I.o() ? -0.1f : -0.08f, lq2.f(0.4f, g, o ? uo7Var3.k() : uo7Var3.i()));
                    } else {
                        u0 = j6c.u0(j6c.ii, profileActivity.D0);
                    }
                    profileActivity.y.setColorFilter(cm.T0(f, 1.0f, u0, j6c.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.setColorFilter(cm.T0(f, 1.0f, profileActivity.I6 == null ? j6c.u0(j6c.ji, profileActivity.D0) : -1, j6c.u0(j6c.X5, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.H != null) {
                    profileActivity.H.setColorFilter(cm.T0(f, 1.0f, j6c.u0(j6c.ii, profileActivity.D0), j6c.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.e4();
                w79 w79Var = profileActivity.s0;
                int i2 = w79.r;
                ProfileActivity profileActivity2 = w79Var.n;
                if (profileActivity2.P0) {
                    g3bVar = profileActivity2.T0;
                } else if (profileActivity2.R0) {
                    g3bVar = profileActivity2.V0;
                } else {
                    g3bVar = profileActivity2.X0;
                    if (g3bVar == null) {
                        g3bVar = null;
                    }
                }
                if (g3bVar != null) {
                    if (profileActivity.Q0 || profileActivity.R0 || profileActivity.P0) {
                        profileActivity.h3(0, profileActivity.Q1(), true);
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
                return Float.valueOf(profileActivity.q6);
        }
    }
}
