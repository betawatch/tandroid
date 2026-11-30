// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes2.dex */
public final class ts8 extends qn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ts8(ProfileActivity profileActivity, byte b) {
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

    @Override // qn
    public final void c(Object obj, float f) {
        sz4 sz4Var;
        a aVar;
        a aVar2;
        doa doaVar;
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
                sz4Var = ((e) profileActivity).glassEngine;
                sz4Var.g();
                if (z) {
                    profileActivity.G1();
                }
                profileActivity.R3();
                profileActivity.S3();
                ps8 ps8Var = profileActivity.r;
                if (ps8Var != null && !profileActivity.q2) {
                    Object tag = ps8Var.getTag();
                    ps8Var.setTextColor(en2.f(f, tag instanceof Integer ? profileActivity.z1(pqb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0])) : profileActivity.z1(pqb.v0(pqb.B8, profileActivity.A0), Boolean.TRUE), pqb.v0(pqb.Gj, profileActivity.A0)));
                }
                profileActivity.U3();
                qs8 qs8Var = profileActivity.v0;
                if (qs8Var != null) {
                    qs8Var.setActionBarActionMode(f);
                }
                mw8 mw8Var = profileActivity.w0;
                if (mw8Var != null) {
                    mw8Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int v02 = profileActivity.n6 != null ? -1 : pqb.v0(pqb.mi, profileActivity.A0);
                int i = pqb.Fj;
                int v03 = pqb.v0(i, profileActivity.A0);
                int S0 = gl.S0(f, 1.0f, v02, v03);
                profileActivity.f.setTextColor(S0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.n6 != null) {
                        S0 = -1;
                    }
                    drawable.setColorFilter(S0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(gl.S0(f, 1.0f, pqb.v0(pqb.h8, profileActivity.A0), v03));
                }
                int v04 = profileActivity.n6 != null ? -1 : pqb.v0(pqb.v8, profileActivity.A0);
                int v05 = pqb.v0(pqb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.H(gl.S0(f, 1.0f, v04, v05), false);
                sd7 sd7Var = profileActivity.n6;
                int v06 = sd7Var != null ? 1090519039 : sd7Var != null ? 553648127 : pqb.v0(pqb.f8, profileActivity.A0);
                int v07 = pqb.v0(pqb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.G(gl.S0(f, 1.0f, v06, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    sd7 sd7Var2 = profileActivity.n6;
                    if (sd7Var2 != null) {
                        int g = sd7Var2.g();
                        boolean o = profileActivity.n6.o(pqb.I.o());
                        sd7 sd7Var3 = profileActivity.n6;
                        v0 = pqb.a(0.1f, pqb.I.o() ? -0.1f : -0.08f, en2.f(0.4f, g, o ? sd7Var3.k() : sd7Var3.i()));
                    } else {
                        v0 = pqb.v0(pqb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(gl.S0(f, 1.0f, v0, pqb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    profileActivity.I.setColorFilter(gl.S0(f, 1.0f, profileActivity.n6 == null ? pqb.v0(pqb.ri, profileActivity.A0) : -1, pqb.v0(pqb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(gl.S0(f, 1.0f, pqb.v0(pqb.qi, profileActivity.A0), pqb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.L3();
                eu8 eu8Var = profileActivity.p0;
                int i2 = eu8.r;
                ProfileActivity profileActivity2 = eu8Var.n;
                if (profileActivity2.M0) {
                    doaVar = profileActivity2.Q0;
                } else if (profileActivity2.O0) {
                    doaVar = profileActivity2.S0;
                } else {
                    doaVar = profileActivity2.U0;
                    if (doaVar == null) {
                        doaVar = null;
                    }
                }
                if (doaVar != null) {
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
