// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes2.dex */
public final class e19 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e19(ProfileActivity profileActivity, byte b) {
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
        x45 x45Var;
        a aVar;
        a aVar2;
        kxa kxaVar;
        int u0;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                profileActivity.b1 = f;
                break;
            default:
                boolean z = ((profileActivity.a6 > 0.0f ? 1 : (profileActivity.a6 == 0.0f ? 0 : -1)) > 0) != ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0);
                profileActivity.a6 = f;
                x45Var = ((e) profileActivity).glassEngine;
                x45Var.g();
                if (z) {
                    profileActivity.M1();
                }
                profileActivity.f4();
                profileActivity.g4();
                b19 b19Var = profileActivity.r;
                if (b19Var != null && !profileActivity.q2) {
                    Object tag = b19Var.getTag();
                    b19Var.setTextColor(fp2.f(f, tag instanceof Integer ? profileActivity.F1(p0c.u0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0])) : profileActivity.F1(p0c.u0(p0c.v8, profileActivity.A0), Boolean.TRUE), p0c.u0(p0c.yj, profileActivity.A0)));
                }
                profileActivity.i4();
                c19 c19Var = profileActivity.v0;
                if (c19Var != null) {
                    c19Var.setActionBarActionMode(f);
                }
                e59 e59Var = profileActivity.w0;
                if (e59Var != null) {
                    e59Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int u02 = profileActivity.t6 != null ? -1 : p0c.u0(p0c.ei, profileActivity.A0);
                int i = p0c.xj;
                int u03 = p0c.u0(i, profileActivity.A0);
                int U0 = bm.U0(f, 1.0f, u02, u03);
                profileActivity.f.setTextColor(U0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.t6 != null) {
                        U0 = -1;
                    }
                    drawable.setColorFilter(U0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(bm.U0(f, 1.0f, p0c.u0(p0c.b8, profileActivity.A0), u03));
                }
                int u04 = profileActivity.t6 != null ? -1 : p0c.u0(p0c.p8, profileActivity.A0);
                int u05 = p0c.u0(p0c.s8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.K(bm.U0(f, 1.0f, u04, u05), false);
                fk7 fk7Var = profileActivity.t6;
                int u06 = fk7Var != null ? 1090519039 : fk7Var != null ? 553648127 : p0c.u0(p0c.Z7, profileActivity.A0);
                int u07 = p0c.u0(p0c.t8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.J(bm.U0(f, 1.0f, u06, u07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    fk7 fk7Var2 = profileActivity.t6;
                    if (fk7Var2 != null) {
                        int g = fk7Var2.g();
                        boolean o = profileActivity.t6.o(p0c.I.o());
                        fk7 fk7Var3 = profileActivity.t6;
                        u0 = p0c.a(0.1f, p0c.I.o() ? -0.1f : -0.08f, fp2.f(0.4f, g, o ? fk7Var3.k() : fk7Var3.i()));
                    } else {
                        u0 = p0c.u0(p0c.ii, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(bm.U0(f, 1.0f, u0, p0c.u0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    profileActivity.I.setColorFilter(bm.U0(f, 1.0f, profileActivity.t6 == null ? p0c.u0(p0c.ji, profileActivity.A0) : -1, p0c.u0(p0c.X5, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(bm.U0(f, 1.0f, p0c.u0(p0c.ii, profileActivity.A0), p0c.u0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.Z3();
                q29 q29Var = profileActivity.p0;
                int i2 = q29.r;
                ProfileActivity profileActivity2 = q29Var.n;
                if (profileActivity2.M0) {
                    kxaVar = profileActivity2.Q0;
                } else if (profileActivity2.O0) {
                    kxaVar = profileActivity2.S0;
                } else {
                    kxaVar = profileActivity2.U0;
                    if (kxaVar == null) {
                        kxaVar = null;
                    }
                }
                if (kxaVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.c3(0, profileActivity.I1(), true);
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
                return Float.valueOf(profileActivity.a6);
        }
    }
}
