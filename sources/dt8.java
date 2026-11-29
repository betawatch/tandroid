// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes2.dex */
public final class dt8 extends so {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public dt8(ProfileActivity profileActivity, byte b) {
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
        o05 o05Var;
        a aVar;
        a aVar2;
        moa moaVar;
        int v0;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                profileActivity.b1 = f;
                break;
            default:
                boolean z = ((profileActivity.b6 > 0.0f ? 1 : (profileActivity.b6 == 0.0f ? 0 : -1)) > 0) != ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0);
                profileActivity.b6 = f;
                o05Var = ((e) profileActivity).glassEngine;
                o05Var.g();
                if (z) {
                    profileActivity.I1();
                }
                profileActivity.V3();
                profileActivity.W3();
                zs8 zs8Var = profileActivity.r;
                if (zs8Var != null && !profileActivity.q2) {
                    Object tag = zs8Var.getTag();
                    zs8Var.setTextColor(co2.f(f, tag instanceof Integer ? profileActivity.B1(brb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0])) : profileActivity.B1(brb.v0(brb.B8, profileActivity.A0), Boolean.TRUE), brb.v0(brb.Gj, profileActivity.A0)));
                }
                profileActivity.Y3();
                at8 at8Var = profileActivity.v0;
                if (at8Var != null) {
                    at8Var.setActionBarActionMode(f);
                }
                ww8 ww8Var = profileActivity.w0;
                if (ww8Var != null) {
                    ww8Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int v02 = profileActivity.s6 != null ? -1 : brb.v0(brb.mi, profileActivity.A0);
                int i = brb.Fj;
                int v03 = brb.v0(i, profileActivity.A0);
                int R0 = hm.R0(f, 1.0f, v02, v03);
                profileActivity.f.setTextColor(R0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.s6 != null) {
                        R0 = -1;
                    }
                    drawable.setColorFilter(R0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(hm.R0(f, 1.0f, brb.v0(brb.h8, profileActivity.A0), v03));
                }
                int v04 = profileActivity.s6 != null ? -1 : brb.v0(brb.v8, profileActivity.A0);
                int v05 = brb.v0(brb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.I(hm.R0(f, 1.0f, v04, v05), false);
                oe7 oe7Var = profileActivity.s6;
                int v06 = oe7Var != null ? 1090519039 : oe7Var != null ? 553648127 : brb.v0(brb.f8, profileActivity.A0);
                int v07 = brb.v0(brb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.H(hm.R0(f, 1.0f, v06, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    oe7 oe7Var2 = profileActivity.s6;
                    if (oe7Var2 != null) {
                        int g = oe7Var2.g();
                        boolean o = profileActivity.s6.o(brb.I.o());
                        oe7 oe7Var3 = profileActivity.s6;
                        v0 = brb.a(0.1f, brb.I.o() ? -0.1f : -0.08f, co2.f(0.4f, g, o ? oe7Var3.k() : oe7Var3.i()));
                    } else {
                        v0 = brb.v0(brb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(hm.R0(f, 1.0f, v0, brb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    profileActivity.I.setColorFilter(hm.R0(f, 1.0f, profileActivity.s6 == null ? brb.v0(brb.ri, profileActivity.A0) : -1, brb.v0(brb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(hm.R0(f, 1.0f, brb.v0(brb.qi, profileActivity.A0), brb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.P3();
                nu8 nu8Var = profileActivity.p0;
                int i2 = nu8.r;
                ProfileActivity profileActivity2 = nu8Var.n;
                if (profileActivity2.M0) {
                    moaVar = profileActivity2.Q0;
                } else if (profileActivity2.O0) {
                    moaVar = profileActivity2.S0;
                } else {
                    moaVar = profileActivity2.U0;
                    if (moaVar == null) {
                        moaVar = null;
                    }
                }
                if (moaVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.R2(0, profileActivity.E1(), true);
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
                return Float.valueOf(profileActivity.b6);
        }
    }
}
