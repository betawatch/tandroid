// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final class t69 extends rp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t69(ProfileActivity profileActivity, byte b) {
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

    @Override // rp
    public final void c(Object obj, float f) {
        da5 da5Var;
        a aVar;
        a aVar2;
        v3b v3bVar;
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
                da5Var = ((e) profileActivity).glassEngine;
                da5Var.g();
                if (z) {
                    profileActivity.U1();
                }
                profileActivity.p4();
                profileActivity.q4();
                q69 q69Var = profileActivity.r;
                if (q69Var != null && !profileActivity.t2) {
                    Object tag = q69Var.getTag();
                    q69Var.setTextColor(fr2.f(f, tag instanceof Integer ? profileActivity.N1(fqd.u0(((Integer) tag).intValue(), profileActivity.D0), Boolean.valueOf(profileActivity.N0[0])) : profileActivity.N1(fqd.u0(fqd.v8, profileActivity.D0), Boolean.TRUE), fqd.u0(fqd.yj, profileActivity.D0)));
                }
                profileActivity.s4();
                r69 r69Var = profileActivity.y0;
                if (r69Var != null) {
                    r69Var.setActionBarActionMode(f);
                }
                sa9 sa9Var = profileActivity.z0;
                if (sa9Var != null) {
                    sa9Var.setActionBarActionMode(f);
                }
                profileActivity.g1.invalidate();
                int u02 = profileActivity.B6 != null ? -1 : fqd.u0(fqd.ei, profileActivity.D0);
                int i = fqd.xj;
                int u03 = fqd.u0(i, profileActivity.D0);
                int U0 = an.U0(f, 1.0f, u02, u03);
                profileActivity.f.setTextColor(U0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.B6 != null) {
                        U0 = -1;
                    }
                    drawable.setColorFilter(U0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.O != null) {
                    profileActivity.O.b(an.U0(f, 1.0f, fqd.u0(fqd.b8, profileActivity.D0), u03));
                }
                int u04 = profileActivity.B6 != null ? -1 : fqd.u0(fqd.p8, profileActivity.D0);
                int u05 = fqd.u0(fqd.s8, profileActivity.D0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(an.U0(f, 1.0f, u04, u05), false);
                mp7 mp7Var = profileActivity.B6;
                int u06 = mp7Var != null ? 1090519039 : mp7Var != null ? 553648127 : fqd.u0(fqd.Z7, profileActivity.D0);
                int u07 = fqd.u0(fqd.t8, profileActivity.D0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(an.U0(f, 1.0f, u06, u07), false);
                profileActivity.g1.invalidate();
                if (profileActivity.y != null) {
                    mp7 mp7Var2 = profileActivity.B6;
                    if (mp7Var2 != null) {
                        int g = mp7Var2.g();
                        boolean o = profileActivity.B6.o(fqd.I.o());
                        mp7 mp7Var3 = profileActivity.B6;
                        u0 = fqd.a(0.1f, fqd.I.o() ? -0.1f : -0.08f, fr2.f(0.4f, g, o ? mp7Var3.k() : mp7Var3.i()));
                    } else {
                        u0 = fqd.u0(fqd.ii, profileActivity.D0);
                    }
                    profileActivity.y.setColorFilter(an.U0(f, 1.0f, u0, fqd.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.setColorFilter(an.U0(f, 1.0f, profileActivity.B6 == null ? fqd.u0(fqd.ji, profileActivity.D0) : -1, fqd.u0(fqd.X5, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.H != null) {
                    profileActivity.H.setColorFilter(an.U0(f, 1.0f, fqd.u0(fqd.ii, profileActivity.D0), fqd.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.j4();
                f89 f89Var = profileActivity.s0;
                int i2 = f89.r;
                ProfileActivity profileActivity2 = f89Var.n;
                if (profileActivity2.P0) {
                    v3bVar = profileActivity2.T0;
                } else if (profileActivity2.R0) {
                    v3bVar = profileActivity2.V0;
                } else {
                    v3bVar = profileActivity2.X0;
                    if (v3bVar == null) {
                        v3bVar = null;
                    }
                }
                if (v3bVar != null) {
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
