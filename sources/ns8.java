// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class ns8 extends gp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ns8(ProfileActivity profileActivity, byte b) {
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
        n15 n15Var;
        a aVar;
        a aVar2;
        zja zjaVar;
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
                n15Var = ((e) profileActivity).glassEngine;
                n15Var.g();
                if (z) {
                    profileActivity.U1();
                }
                profileActivity.p4();
                profileActivity.q4();
                ks8 ks8Var = profileActivity.r;
                if (ks8Var != null && !profileActivity.t2) {
                    Object tag = ks8Var.getTag();
                    ks8Var.setTextColor(im2.f(f, tag instanceof Integer ? profileActivity.N1(eve.u0(((Integer) tag).intValue(), profileActivity.D0), Boolean.valueOf(profileActivity.N0[0])) : profileActivity.N1(eve.u0(eve.v8, profileActivity.D0), Boolean.TRUE), eve.u0(eve.yj, profileActivity.D0)));
                }
                profileActivity.s4();
                ls8 ls8Var = profileActivity.y0;
                if (ls8Var != null) {
                    ls8Var.setActionBarActionMode(f);
                }
                aw8 aw8Var = profileActivity.z0;
                if (aw8Var != null) {
                    aw8Var.setActionBarActionMode(f);
                }
                profileActivity.g1.invalidate();
                int u02 = profileActivity.B6 != null ? -1 : eve.u0(eve.ei, profileActivity.D0);
                int i = eve.xj;
                int u03 = eve.u0(i, profileActivity.D0);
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
                    profileActivity.O.b(pm.U0(f, 1.0f, eve.u0(eve.b8, profileActivity.D0), u03));
                }
                int u04 = profileActivity.B6 != null ? -1 : eve.u0(eve.p8, profileActivity.D0);
                int u05 = eve.u0(eve.s8, profileActivity.D0);
                aVar = ((e) profileActivity).actionBar;
                aVar.M(pm.U0(f, 1.0f, u04, u05), false);
                hd7 hd7Var = profileActivity.B6;
                int u06 = hd7Var != null ? 1090519039 : hd7Var != null ? 553648127 : eve.u0(eve.Z7, profileActivity.D0);
                int u07 = eve.u0(eve.t8, profileActivity.D0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.L(pm.U0(f, 1.0f, u06, u07), false);
                profileActivity.g1.invalidate();
                if (profileActivity.y != null) {
                    hd7 hd7Var2 = profileActivity.B6;
                    if (hd7Var2 != null) {
                        int g = hd7Var2.g();
                        boolean o = profileActivity.B6.o(eve.I.o());
                        hd7 hd7Var3 = profileActivity.B6;
                        u0 = eve.a(0.1f, eve.I.o() ? -0.1f : -0.08f, im2.f(0.4f, g, o ? hd7Var3.k() : hd7Var3.i()));
                    } else {
                        u0 = eve.u0(eve.ii, profileActivity.D0);
                    }
                    profileActivity.y.setColorFilter(pm.U0(f, 1.0f, u0, eve.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.setColorFilter(pm.U0(f, 1.0f, profileActivity.B6 == null ? eve.u0(eve.ji, profileActivity.D0) : -1, eve.u0(eve.X5, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.H != null) {
                    profileActivity.H.setColorFilter(pm.U0(f, 1.0f, eve.u0(eve.ii, profileActivity.D0), eve.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.j4();
                st8 st8Var = profileActivity.s0;
                int i2 = st8.r;
                ProfileActivity profileActivity2 = st8Var.n;
                if (profileActivity2.P0) {
                    zjaVar = profileActivity2.T0;
                } else if (profileActivity2.R0) {
                    zjaVar = profileActivity2.V0;
                } else {
                    zjaVar = profileActivity2.X0;
                    if (zjaVar == null) {
                        zjaVar = null;
                    }
                }
                if (zjaVar != null) {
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
