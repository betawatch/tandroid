// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final class t09 extends ep {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t09(ProfileActivity profileActivity, byte b) {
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

    @Override // ep
    public final void c(Object obj, float f) {
        d65 d65Var;
        a aVar;
        a aVar2;
        nva nvaVar;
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
                d65Var = ((e) profileActivity).glassEngine;
                d65Var.g();
                if (z) {
                    profileActivity.U1();
                }
                profileActivity.p4();
                profileActivity.q4();
                q09 q09Var = profileActivity.r;
                if (q09Var != null && !profileActivity.t2) {
                    Object tag = q09Var.getTag();
                    q09Var.setTextColor(so2.f(f, tag instanceof Integer ? profileActivity.N1(yle.u0(((Integer) tag).intValue(), profileActivity.D0), Boolean.valueOf(profileActivity.N0[0])) : profileActivity.N1(yle.u0(yle.v8, profileActivity.D0), Boolean.TRUE), yle.u0(yle.yj, profileActivity.D0)));
                }
                profileActivity.s4();
                r09 r09Var = profileActivity.y0;
                if (r09Var != null) {
                    r09Var.setActionBarActionMode(f);
                }
                o49 o49Var = profileActivity.z0;
                if (o49Var != null) {
                    o49Var.setActionBarActionMode(f);
                }
                profileActivity.g1.invalidate();
                int u02 = profileActivity.B6 != null ? -1 : yle.u0(yle.ei, profileActivity.D0);
                int i = yle.xj;
                int u03 = yle.u0(i, profileActivity.D0);
                int U0 = nm.U0(f, 1.0f, u02, u03);
                profileActivity.f.setTextColor(U0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.B6 != null) {
                        U0 = -1;
                    }
                    drawable.setColorFilter(U0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.O != null) {
                    profileActivity.O.b(nm.U0(f, 1.0f, yle.u0(yle.b8, profileActivity.D0), u03));
                }
                int u04 = profileActivity.B6 != null ? -1 : yle.u0(yle.p8, profileActivity.D0);
                int u05 = yle.u0(yle.s8, profileActivity.D0);
                aVar = ((e) profileActivity).actionBar;
                aVar.M(nm.U0(f, 1.0f, u04, u05), false);
                ck7 ck7Var = profileActivity.B6;
                int u06 = ck7Var != null ? 1090519039 : ck7Var != null ? 553648127 : yle.u0(yle.Z7, profileActivity.D0);
                int u07 = yle.u0(yle.t8, profileActivity.D0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.L(nm.U0(f, 1.0f, u06, u07), false);
                profileActivity.g1.invalidate();
                if (profileActivity.y != null) {
                    ck7 ck7Var2 = profileActivity.B6;
                    if (ck7Var2 != null) {
                        int g = ck7Var2.g();
                        boolean o = profileActivity.B6.o(yle.I.o());
                        ck7 ck7Var3 = profileActivity.B6;
                        u0 = yle.a(0.1f, yle.I.o() ? -0.1f : -0.08f, so2.f(0.4f, g, o ? ck7Var3.k() : ck7Var3.i()));
                    } else {
                        u0 = yle.u0(yle.ii, profileActivity.D0);
                    }
                    profileActivity.y.setColorFilter(nm.U0(f, 1.0f, u0, yle.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.setColorFilter(nm.U0(f, 1.0f, profileActivity.B6 == null ? yle.u0(yle.ji, profileActivity.D0) : -1, yle.u0(yle.X5, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.H != null) {
                    profileActivity.H.setColorFilter(nm.U0(f, 1.0f, yle.u0(yle.ii, profileActivity.D0), yle.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.j4();
                b29 b29Var = profileActivity.s0;
                int i2 = b29.r;
                ProfileActivity profileActivity2 = b29Var.n;
                if (profileActivity2.P0) {
                    nvaVar = profileActivity2.T0;
                } else if (profileActivity2.R0) {
                    nvaVar = profileActivity2.V0;
                } else {
                    nvaVar = profileActivity2.X0;
                    if (nvaVar == null) {
                        nvaVar = null;
                    }
                }
                if (nvaVar != null) {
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
