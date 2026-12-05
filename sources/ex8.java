// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes2.dex */
public final class ex8 extends fo {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ex8(ProfileActivity profileActivity, byte b) {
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

    @Override // fo
    public final void c(Object obj, float f) {
        n25 n25Var;
        a aVar;
        a aVar2;
        usa usaVar;
        int v0;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                profileActivity.b1 = f;
                break;
            default:
                boolean z = ((profileActivity.W5 > 0.0f ? 1 : (profileActivity.W5 == 0.0f ? 0 : -1)) > 0) != ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0);
                profileActivity.W5 = f;
                n25Var = ((e) profileActivity).glassEngine;
                n25Var.g();
                if (z) {
                    profileActivity.H1();
                }
                profileActivity.S3();
                profileActivity.T3();
                ax8 ax8Var = profileActivity.r;
                if (ax8Var != null && !profileActivity.q2) {
                    Object tag = ax8Var.getTag();
                    ax8Var.setTextColor(mo2.f(f, tag instanceof Integer ? profileActivity.A1(lvb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0])) : profileActivity.A1(lvb.v0(lvb.B8, profileActivity.A0), Boolean.TRUE), lvb.v0(lvb.Gj, profileActivity.A0)));
                }
                profileActivity.V3();
                bx8 bx8Var = profileActivity.v0;
                if (bx8Var != null) {
                    bx8Var.setActionBarActionMode(f);
                }
                y09 y09Var = profileActivity.w0;
                if (y09Var != null) {
                    y09Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int v02 = profileActivity.n6 != null ? -1 : lvb.v0(lvb.mi, profileActivity.A0);
                int i = lvb.Fj;
                int v03 = lvb.v0(i, profileActivity.A0);
                int S0 = pl.S0(f, 1.0f, v02, v03);
                profileActivity.f.setTextColor(S0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.n6 != null) {
                        S0 = -1;
                    }
                    drawable.setColorFilter(S0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(pl.S0(f, 1.0f, lvb.v0(lvb.h8, profileActivity.A0), v03));
                }
                int v04 = profileActivity.n6 != null ? -1 : lvb.v0(lvb.v8, profileActivity.A0);
                int v05 = lvb.v0(lvb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(pl.S0(f, 1.0f, v04, v05), false);
                ah7 ah7Var = profileActivity.n6;
                int v06 = ah7Var != null ? 1090519039 : ah7Var != null ? 553648127 : lvb.v0(lvb.f8, profileActivity.A0);
                int v07 = lvb.v0(lvb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(pl.S0(f, 1.0f, v06, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    ah7 ah7Var2 = profileActivity.n6;
                    if (ah7Var2 != null) {
                        int g = ah7Var2.g();
                        boolean o = profileActivity.n6.o(lvb.I.o());
                        ah7 ah7Var3 = profileActivity.n6;
                        v0 = lvb.a(0.1f, lvb.I.o() ? -0.1f : -0.08f, mo2.f(0.4f, g, o ? ah7Var3.k() : ah7Var3.i()));
                    } else {
                        v0 = lvb.v0(lvb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(pl.S0(f, 1.0f, v0, lvb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    profileActivity.I.setColorFilter(pl.S0(f, 1.0f, profileActivity.n6 == null ? lvb.v0(lvb.ri, profileActivity.A0) : -1, lvb.v0(lvb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(pl.S0(f, 1.0f, lvb.v0(lvb.qi, profileActivity.A0), lvb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.M3();
                oy8 oy8Var = profileActivity.p0;
                int i2 = oy8.r;
                ProfileActivity profileActivity2 = oy8Var.n;
                if (profileActivity2.M0) {
                    usaVar = profileActivity2.Q0;
                } else if (profileActivity2.O0) {
                    usaVar = profileActivity2.S0;
                } else {
                    usaVar = profileActivity2.U0;
                    if (usaVar == null) {
                        usaVar = null;
                    }
                }
                if (usaVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.P2(0, profileActivity.D1(), true);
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
                return Float.valueOf(profileActivity.W5);
        }
    }
}
