// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class hz8 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hz8(ProfileActivity profileActivity, byte b) {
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
        j45 j45Var;
        a aVar;
        a aVar2;
        fva fvaVar;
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
                j45Var = ((e) profileActivity).glassEngine;
                j45Var.g();
                if (z) {
                    profileActivity.N1();
                }
                profileActivity.d4();
                profileActivity.e4();
                fz8 fz8Var = profileActivity.r;
                if (fz8Var != null && !profileActivity.q2) {
                    Object tag = fz8Var.getTag();
                    fz8Var.setTextColor(hp2.f(f, tag instanceof Integer ? profileActivity.G1(vxb.u0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0])) : profileActivity.G1(vxb.u0(vxb.v8, profileActivity.A0), Boolean.TRUE), vxb.u0(vxb.yj, profileActivity.A0)));
                }
                profileActivity.g4();
                gz8 gz8Var = profileActivity.v0;
                if (gz8Var != null) {
                    gz8Var.setActionBarActionMode(f);
                }
                i39 i39Var = profileActivity.w0;
                if (i39Var != null) {
                    i39Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int u02 = profileActivity.F6 != null ? -1 : vxb.u0(vxb.ei, profileActivity.A0);
                int i = vxb.xj;
                int u03 = vxb.u0(i, profileActivity.A0);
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
                    profileActivity.L.b(bm.T0(f, 1.0f, vxb.u0(vxb.b8, profileActivity.A0), u03));
                }
                int u04 = profileActivity.F6 != null ? -1 : vxb.u0(vxb.p8, profileActivity.A0);
                int u05 = vxb.u0(vxb.s8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(bm.T0(f, 1.0f, u04, u05), false);
                xi7 xi7Var = profileActivity.F6;
                int u06 = xi7Var != null ? 1090519039 : xi7Var != null ? 553648127 : vxb.u0(vxb.Z7, profileActivity.A0);
                int u07 = vxb.u0(vxb.t8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(bm.T0(f, 1.0f, u06, u07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    xi7 xi7Var2 = profileActivity.F6;
                    if (xi7Var2 != null) {
                        int g = xi7Var2.g();
                        boolean o = profileActivity.F6.o(vxb.I.o());
                        xi7 xi7Var3 = profileActivity.F6;
                        u0 = vxb.a(0.1f, vxb.I.o() ? -0.1f : -0.08f, hp2.f(0.4f, g, o ? xi7Var3.k() : xi7Var3.i()));
                    } else {
                        u0 = vxb.u0(vxb.ii, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(bm.T0(f, 1.0f, u0, vxb.u0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    profileActivity.I.setColorFilter(bm.T0(f, 1.0f, profileActivity.F6 == null ? vxb.u0(vxb.ji, profileActivity.A0) : -1, vxb.u0(vxb.X5, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(bm.T0(f, 1.0f, vxb.u0(vxb.ii, profileActivity.A0), vxb.u0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.X3();
                y09 y09Var = profileActivity.p0;
                int i2 = y09.r;
                ProfileActivity profileActivity2 = y09Var.n;
                if (profileActivity2.M0) {
                    fvaVar = profileActivity2.Q0;
                } else if (profileActivity2.O0) {
                    fvaVar = profileActivity2.S0;
                } else {
                    fvaVar = profileActivity2.U0;
                    if (fvaVar == null) {
                        fvaVar = null;
                    }
                }
                if (fvaVar != null) {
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
