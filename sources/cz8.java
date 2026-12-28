// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final class cz8 extends ep {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cz8(ProfileActivity profileActivity, byte b) {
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
        c65 c65Var;
        a aVar;
        a aVar2;
        tta ttaVar;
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
                c65Var = ((e) profileActivity).glassEngine;
                c65Var.g();
                if (z) {
                    profileActivity.U1();
                }
                profileActivity.p4();
                profileActivity.q4();
                zy8 zy8Var = profileActivity.r;
                if (zy8Var != null && !profileActivity.t2) {
                    Object tag = zy8Var.getTag();
                    zy8Var.setTextColor(ro2.f(f, tag instanceof Integer ? profileActivity.N1(aje.u0(((Integer) tag).intValue(), profileActivity.D0), Boolean.valueOf(profileActivity.N0[0])) : profileActivity.N1(aje.u0(aje.v8, profileActivity.D0), Boolean.TRUE), aje.u0(aje.yj, profileActivity.D0)));
                }
                profileActivity.s4();
                az8 az8Var = profileActivity.y0;
                if (az8Var != null) {
                    az8Var.setActionBarActionMode(f);
                }
                w29 w29Var = profileActivity.z0;
                if (w29Var != null) {
                    w29Var.setActionBarActionMode(f);
                }
                profileActivity.g1.invalidate();
                int u02 = profileActivity.B6 != null ? -1 : aje.u0(aje.ei, profileActivity.D0);
                int i = aje.xj;
                int u03 = aje.u0(i, profileActivity.D0);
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
                    profileActivity.O.b(nm.U0(f, 1.0f, aje.u0(aje.b8, profileActivity.D0), u03));
                }
                int u04 = profileActivity.B6 != null ? -1 : aje.u0(aje.p8, profileActivity.D0);
                int u05 = aje.u0(aje.s8, profileActivity.D0);
                aVar = ((e) profileActivity).actionBar;
                aVar.M(nm.U0(f, 1.0f, u04, u05), false);
                xi7 xi7Var = profileActivity.B6;
                int u06 = xi7Var != null ? 1090519039 : xi7Var != null ? 553648127 : aje.u0(aje.Z7, profileActivity.D0);
                int u07 = aje.u0(aje.t8, profileActivity.D0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.L(nm.U0(f, 1.0f, u06, u07), false);
                profileActivity.g1.invalidate();
                if (profileActivity.y != null) {
                    xi7 xi7Var2 = profileActivity.B6;
                    if (xi7Var2 != null) {
                        int g = xi7Var2.g();
                        boolean o = profileActivity.B6.o(aje.I.o());
                        xi7 xi7Var3 = profileActivity.B6;
                        u0 = aje.a(0.1f, aje.I.o() ? -0.1f : -0.08f, ro2.f(0.4f, g, o ? xi7Var3.k() : xi7Var3.i()));
                    } else {
                        u0 = aje.u0(aje.ii, profileActivity.D0);
                    }
                    profileActivity.y.setColorFilter(nm.U0(f, 1.0f, u0, aje.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.setColorFilter(nm.U0(f, 1.0f, profileActivity.B6 == null ? aje.u0(aje.ji, profileActivity.D0) : -1, aje.u0(aje.X5, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.H != null) {
                    profileActivity.H.setColorFilter(nm.U0(f, 1.0f, aje.u0(aje.ii, profileActivity.D0), aje.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.j4();
                k09 k09Var = profileActivity.s0;
                int i2 = k09.r;
                ProfileActivity profileActivity2 = k09Var.n;
                if (profileActivity2.P0) {
                    ttaVar = profileActivity2.T0;
                } else if (profileActivity2.R0) {
                    ttaVar = profileActivity2.V0;
                } else {
                    ttaVar = profileActivity2.X0;
                    if (ttaVar == null) {
                        ttaVar = null;
                    }
                }
                if (ttaVar != null) {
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
