// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final class lz8 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public lz8(ProfileActivity profileActivity, byte b) {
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
        l45 l45Var;
        a aVar;
        a aVar2;
        iva ivaVar;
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
                l45Var = ((e) profileActivity).glassEngine;
                l45Var.g();
                if (z) {
                    profileActivity.N1();
                }
                profileActivity.d4();
                profileActivity.e4();
                jz8 jz8Var = profileActivity.r;
                if (jz8Var != null && !profileActivity.q2) {
                    Object tag = jz8Var.getTag();
                    jz8Var.setTextColor(hp2.f(f, tag instanceof Integer ? profileActivity.G1(cyb.u0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0])) : profileActivity.G1(cyb.u0(cyb.v8, profileActivity.A0), Boolean.TRUE), cyb.u0(cyb.yj, profileActivity.A0)));
                }
                profileActivity.g4();
                kz8 kz8Var = profileActivity.v0;
                if (kz8Var != null) {
                    kz8Var.setActionBarActionMode(f);
                }
                l39 l39Var = profileActivity.w0;
                if (l39Var != null) {
                    l39Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int u02 = profileActivity.F6 != null ? -1 : cyb.u0(cyb.ei, profileActivity.A0);
                int i = cyb.xj;
                int u03 = cyb.u0(i, profileActivity.A0);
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
                    profileActivity.L.b(bm.T0(f, 1.0f, cyb.u0(cyb.b8, profileActivity.A0), u03));
                }
                int u04 = profileActivity.F6 != null ? -1 : cyb.u0(cyb.p8, profileActivity.A0);
                int u05 = cyb.u0(cyb.s8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(bm.T0(f, 1.0f, u04, u05), false);
                aj7 aj7Var = profileActivity.F6;
                int u06 = aj7Var != null ? 1090519039 : aj7Var != null ? 553648127 : cyb.u0(cyb.Z7, profileActivity.A0);
                int u07 = cyb.u0(cyb.t8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(bm.T0(f, 1.0f, u06, u07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    aj7 aj7Var2 = profileActivity.F6;
                    if (aj7Var2 != null) {
                        int g = aj7Var2.g();
                        boolean o = profileActivity.F6.o(cyb.I.o());
                        aj7 aj7Var3 = profileActivity.F6;
                        u0 = cyb.a(0.1f, cyb.I.o() ? -0.1f : -0.08f, hp2.f(0.4f, g, o ? aj7Var3.k() : aj7Var3.i()));
                    } else {
                        u0 = cyb.u0(cyb.ii, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(bm.T0(f, 1.0f, u0, cyb.u0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    profileActivity.I.setColorFilter(bm.T0(f, 1.0f, profileActivity.F6 == null ? cyb.u0(cyb.ji, profileActivity.A0) : -1, cyb.u0(cyb.X5, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(bm.T0(f, 1.0f, cyb.u0(cyb.ii, profileActivity.A0), cyb.u0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.X3();
                b19 b19Var = profileActivity.p0;
                int i2 = b19.r;
                ProfileActivity profileActivity2 = b19Var.n;
                if (profileActivity2.M0) {
                    ivaVar = profileActivity2.Q0;
                } else if (profileActivity2.O0) {
                    ivaVar = profileActivity2.S0;
                } else {
                    ivaVar = profileActivity2.U0;
                    if (ivaVar == null) {
                        ivaVar = null;
                    }
                }
                if (ivaVar != null) {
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
