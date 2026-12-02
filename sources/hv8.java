// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes2.dex */
public final class hv8 extends qn {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hv8(ProfileActivity profileActivity, byte b) {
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
        j15 j15Var;
        a aVar;
        a aVar2;
        sqa sqaVar;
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
                j15Var = ((e) profileActivity).glassEngine;
                j15Var.g();
                if (z) {
                    profileActivity.H1();
                }
                profileActivity.S3();
                profileActivity.T3();
                dv8 dv8Var = profileActivity.r;
                if (dv8Var != null && !profileActivity.q2) {
                    Object tag = dv8Var.getTag();
                    dv8Var.setTextColor(yn2.f(f, tag instanceof Integer ? profileActivity.A1(etb.v0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0])) : profileActivity.A1(etb.v0(etb.B8, profileActivity.A0), Boolean.TRUE), etb.v0(etb.Gj, profileActivity.A0)));
                }
                profileActivity.V3();
                ev8 ev8Var = profileActivity.v0;
                if (ev8Var != null) {
                    ev8Var.setActionBarActionMode(f);
                }
                zy8 zy8Var = profileActivity.w0;
                if (zy8Var != null) {
                    zy8Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int v02 = profileActivity.n6 != null ? -1 : etb.v0(etb.mi, profileActivity.A0);
                int i = etb.Fj;
                int v03 = etb.v0(i, profileActivity.A0);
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
                    profileActivity.L.b(gl.S0(f, 1.0f, etb.v0(etb.h8, profileActivity.A0), v03));
                }
                int v04 = profileActivity.n6 != null ? -1 : etb.v0(etb.v8, profileActivity.A0);
                int v05 = etb.v0(etb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(gl.S0(f, 1.0f, v04, v05), false);
                vf7 vf7Var = profileActivity.n6;
                int v06 = vf7Var != null ? 1090519039 : vf7Var != null ? 553648127 : etb.v0(etb.f8, profileActivity.A0);
                int v07 = etb.v0(etb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(gl.S0(f, 1.0f, v06, v07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    vf7 vf7Var2 = profileActivity.n6;
                    if (vf7Var2 != null) {
                        int g = vf7Var2.g();
                        boolean o = profileActivity.n6.o(etb.I.o());
                        vf7 vf7Var3 = profileActivity.n6;
                        v0 = etb.a(0.1f, etb.I.o() ? -0.1f : -0.08f, yn2.f(0.4f, g, o ? vf7Var3.k() : vf7Var3.i()));
                    } else {
                        v0 = etb.v0(etb.qi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(gl.S0(f, 1.0f, v0, etb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    profileActivity.I.setColorFilter(gl.S0(f, 1.0f, profileActivity.n6 == null ? etb.v0(etb.ri, profileActivity.A0) : -1, etb.v0(etb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(gl.S0(f, 1.0f, etb.v0(etb.qi, profileActivity.A0), etb.v0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.M3();
                rw8 rw8Var = profileActivity.p0;
                int i2 = rw8.r;
                ProfileActivity profileActivity2 = rw8Var.n;
                if (profileActivity2.M0) {
                    sqaVar = profileActivity2.Q0;
                } else if (profileActivity2.O0) {
                    sqaVar = profileActivity2.S0;
                } else {
                    sqaVar = profileActivity2.U0;
                    if (sqaVar == null) {
                        sqaVar = null;
                    }
                }
                if (sqaVar != null) {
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
