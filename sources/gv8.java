// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes2.dex */
public final class gv8 extends qn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public gv8(ProfileActivity profileActivity, byte b) {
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
        k15 k15Var;
        a aVar;
        a aVar2;
        rqa rqaVar;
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
                k15Var = ((e) profileActivity).glassEngine;
                k15Var.g();
                if (z) {
                    profileActivity.G1();
                }
                profileActivity.R3();
                profileActivity.S3();
                cv8 cv8Var = profileActivity.r;
                if (cv8Var != null && !profileActivity.q2) {
                    Object tag = cv8Var.getTag();
                    cv8Var.setTextColor(yn2.f(f, tag instanceof Integer ? profileActivity.z1(ctb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0])) : profileActivity.z1(ctb.v0(ctb.B8, profileActivity.A0), Boolean.TRUE), ctb.v0(ctb.Gj, profileActivity.A0)));
                }
                profileActivity.U3();
                dv8 dv8Var = profileActivity.v0;
                if (dv8Var != null) {
                    dv8Var.setActionBarActionMode(f);
                }
                yy8 yy8Var = profileActivity.w0;
                if (yy8Var != null) {
                    yy8Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int v02 = profileActivity.n6 != null ? -1 : ctb.v0(ctb.mi, profileActivity.A0);
                int i = ctb.Fj;
                int v03 = ctb.v0(i, profileActivity.A0);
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
                    profileActivity.L.b(gl.S0(f, 1.0f, ctb.v0(ctb.h8, profileActivity.A0), v03));
                }
                int v04 = profileActivity.n6 != null ? -1 : ctb.v0(ctb.v8, profileActivity.A0);
                int v05 = ctb.v0(ctb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(gl.S0(f, 1.0f, v04, v05), false);
                vf7 vf7Var = profileActivity.n6;
                int v06 = vf7Var != null ? 1090519039 : vf7Var != null ? 553648127 : ctb.v0(ctb.f8, profileActivity.A0);
                int v07 = ctb.v0(ctb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(gl.S0(f, 1.0f, v06, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    vf7 vf7Var2 = profileActivity.n6;
                    if (vf7Var2 != null) {
                        int g = vf7Var2.g();
                        boolean o = profileActivity.n6.o(ctb.I.o());
                        vf7 vf7Var3 = profileActivity.n6;
                        v0 = ctb.a(0.1f, ctb.I.o() ? -0.1f : -0.08f, yn2.f(0.4f, g, o ? vf7Var3.k() : vf7Var3.i()));
                    } else {
                        v0 = ctb.v0(ctb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(gl.S0(f, 1.0f, v0, ctb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    profileActivity.I.setColorFilter(gl.S0(f, 1.0f, profileActivity.n6 == null ? ctb.v0(ctb.ri, profileActivity.A0) : -1, ctb.v0(ctb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(gl.S0(f, 1.0f, ctb.v0(ctb.qi, profileActivity.A0), ctb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.L3();
                qw8 qw8Var = profileActivity.p0;
                int i2 = qw8.r;
                ProfileActivity profileActivity2 = qw8Var.n;
                if (profileActivity2.M0) {
                    rqaVar = profileActivity2.Q0;
                } else if (profileActivity2.O0) {
                    rqaVar = profileActivity2.S0;
                } else {
                    rqaVar = profileActivity2.U0;
                    if (rqaVar == null) {
                        rqaVar = null;
                    }
                }
                if (rqaVar != null) {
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
