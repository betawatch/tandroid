// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes2.dex */
public final class oz8 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public oz8(ProfileActivity profileActivity, byte b) {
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
        o45 o45Var;
        a aVar;
        a aVar2;
        lva lvaVar;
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
                o45Var = ((e) profileActivity).glassEngine;
                o45Var.g();
                if (z) {
                    profileActivity.N1();
                }
                profileActivity.d4();
                profileActivity.e4();
                mz8 mz8Var = profileActivity.r;
                if (mz8Var != null && !profileActivity.q2) {
                    Object tag = mz8Var.getTag();
                    mz8Var.setTextColor(hp2.f(f, tag instanceof Integer ? profileActivity.G1(gyb.u0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0])) : profileActivity.G1(gyb.u0(gyb.v8, profileActivity.A0), Boolean.TRUE), gyb.u0(gyb.yj, profileActivity.A0)));
                }
                profileActivity.g4();
                nz8 nz8Var = profileActivity.v0;
                if (nz8Var != null) {
                    nz8Var.setActionBarActionMode(f);
                }
                o39 o39Var = profileActivity.w0;
                if (o39Var != null) {
                    o39Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int u02 = profileActivity.F6 != null ? -1 : gyb.u0(gyb.ei, profileActivity.A0);
                int i = gyb.xj;
                int u03 = gyb.u0(i, profileActivity.A0);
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
                    profileActivity.L.b(bm.T0(f, 1.0f, gyb.u0(gyb.b8, profileActivity.A0), u03));
                }
                int u04 = profileActivity.F6 != null ? -1 : gyb.u0(gyb.p8, profileActivity.A0);
                int u05 = gyb.u0(gyb.s8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(bm.T0(f, 1.0f, u04, u05), false);
                dj7 dj7Var = profileActivity.F6;
                int u06 = dj7Var != null ? 1090519039 : dj7Var != null ? 553648127 : gyb.u0(gyb.Z7, profileActivity.A0);
                int u07 = gyb.u0(gyb.t8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(bm.T0(f, 1.0f, u06, u07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    dj7 dj7Var2 = profileActivity.F6;
                    if (dj7Var2 != null) {
                        int g = dj7Var2.g();
                        boolean o = profileActivity.F6.o(gyb.I.o());
                        dj7 dj7Var3 = profileActivity.F6;
                        u0 = gyb.a(0.1f, gyb.I.o() ? -0.1f : -0.08f, hp2.f(0.4f, g, o ? dj7Var3.k() : dj7Var3.i()));
                    } else {
                        u0 = gyb.u0(gyb.ii, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(bm.T0(f, 1.0f, u0, gyb.u0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    profileActivity.I.setColorFilter(bm.T0(f, 1.0f, profileActivity.F6 == null ? gyb.u0(gyb.ji, profileActivity.A0) : -1, gyb.u0(gyb.X5, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(bm.T0(f, 1.0f, gyb.u0(gyb.ii, profileActivity.A0), gyb.u0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.X3();
                e19 e19Var = profileActivity.p0;
                int i2 = e19.r;
                ProfileActivity profileActivity2 = e19Var.n;
                if (profileActivity2.M0) {
                    lvaVar = profileActivity2.Q0;
                } else if (profileActivity2.O0) {
                    lvaVar = profileActivity2.S0;
                } else {
                    lvaVar = profileActivity2.U0;
                    if (lvaVar == null) {
                        lvaVar = null;
                    }
                }
                if (lvaVar != null) {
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
