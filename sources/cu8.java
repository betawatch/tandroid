// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cu8 extends rn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cu8(ProfileActivity profileActivity, byte b) {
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

    @Override // rn
    public final void b(Object obj, float f) {
        n05 n05Var;
        a aVar;
        a aVar2;
        kpa kpaVar;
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
                n05Var = ((e) profileActivity).glassEngine;
                n05Var.g();
                if (z) {
                    profileActivity.G1();
                }
                profileActivity.R3();
                profileActivity.S3();
                yt8 yt8Var = profileActivity.r;
                if (yt8Var != null && !profileActivity.q2) {
                    Object tag = yt8Var.getTag();
                    yt8Var.setTextColor(fn2.f(f, tag instanceof Integer ? profileActivity.z1(xrb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0])) : profileActivity.z1(xrb.v0(xrb.B8, profileActivity.A0), Boolean.TRUE), xrb.v0(xrb.Gj, profileActivity.A0)));
                }
                profileActivity.U3();
                zt8 zt8Var = profileActivity.v0;
                if (zt8Var != null) {
                    zt8Var.setActionBarActionMode(f);
                }
                vx8 vx8Var = profileActivity.w0;
                if (vx8Var != null) {
                    vx8Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int v02 = profileActivity.n6 != null ? -1 : xrb.v0(xrb.mi, profileActivity.A0);
                int i = xrb.Fj;
                int v03 = xrb.v0(i, profileActivity.A0);
                int S0 = hl.S0(f, 1.0f, v02, v03);
                profileActivity.f.setTextColor(S0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.n6 != null) {
                        S0 = -1;
                    }
                    drawable.setColorFilter(S0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(hl.S0(f, 1.0f, xrb.v0(xrb.h8, profileActivity.A0), v03));
                }
                int v04 = profileActivity.n6 != null ? -1 : xrb.v0(xrb.v8, profileActivity.A0);
                int v05 = xrb.v0(xrb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.H(hl.S0(f, 1.0f, v04, v05), false);
                ue7 ue7Var = profileActivity.n6;
                int v06 = ue7Var != null ? 1090519039 : ue7Var != null ? 553648127 : xrb.v0(xrb.f8, profileActivity.A0);
                int v07 = xrb.v0(xrb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.G(hl.S0(f, 1.0f, v06, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    ue7 ue7Var2 = profileActivity.n6;
                    if (ue7Var2 != null) {
                        int g = ue7Var2.g();
                        boolean o = profileActivity.n6.o(xrb.I.o());
                        ue7 ue7Var3 = profileActivity.n6;
                        v0 = xrb.a(0.1f, xrb.I.o() ? -0.1f : -0.08f, fn2.f(0.4f, g, o ? ue7Var3.k() : ue7Var3.i()));
                    } else {
                        v0 = xrb.v0(xrb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(hl.S0(f, 1.0f, v0, xrb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    profileActivity.I.setColorFilter(hl.S0(f, 1.0f, profileActivity.n6 == null ? xrb.v0(xrb.ri, profileActivity.A0) : -1, xrb.v0(xrb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(hl.S0(f, 1.0f, xrb.v0(xrb.qi, profileActivity.A0), xrb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.L3();
                nv8 nv8Var = profileActivity.p0;
                int i2 = nv8.r;
                ProfileActivity profileActivity2 = nv8Var.n;
                if (profileActivity2.M0) {
                    kpaVar = profileActivity2.Q0;
                } else if (profileActivity2.O0) {
                    kpaVar = profileActivity2.S0;
                } else {
                    kpaVar = profileActivity2.U0;
                    if (kpaVar == null) {
                        kpaVar = null;
                    }
                }
                if (kpaVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.O2(0, profileActivity.C1(), true);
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
