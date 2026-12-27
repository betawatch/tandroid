// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class s79 extends rp {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s79(ProfileActivity profileActivity, byte b) {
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

    @Override // rp
    public final void c(Object obj, float f) {
        ea5 ea5Var;
        a aVar;
        a aVar2;
        u4b u4bVar;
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
                ea5Var = ((e) profileActivity).glassEngine;
                ea5Var.g();
                if (z) {
                    profileActivity.U1();
                }
                profileActivity.p4();
                profileActivity.q4();
                p79 p79Var = profileActivity.r;
                if (p79Var != null && !profileActivity.t2) {
                    Object tag = p79Var.getTag();
                    p79Var.setTextColor(gr2.f(f, tag instanceof Integer ? profileActivity.N1(ord.u0(((Integer) tag).intValue(), profileActivity.D0), Boolean.valueOf(profileActivity.N0[0])) : profileActivity.N1(ord.u0(ord.v8, profileActivity.D0), Boolean.TRUE), ord.u0(ord.yj, profileActivity.D0)));
                }
                profileActivity.s4();
                q79 q79Var = profileActivity.y0;
                if (q79Var != null) {
                    q79Var.setActionBarActionMode(f);
                }
                rb9 rb9Var = profileActivity.z0;
                if (rb9Var != null) {
                    rb9Var.setActionBarActionMode(f);
                }
                profileActivity.g1.invalidate();
                int u02 = profileActivity.B6 != null ? -1 : ord.u0(ord.ei, profileActivity.D0);
                int i = ord.xj;
                int u03 = ord.u0(i, profileActivity.D0);
                int U0 = an.U0(f, 1.0f, u02, u03);
                profileActivity.f.setTextColor(U0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.B6 != null) {
                        U0 = -1;
                    }
                    drawable.setColorFilter(U0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.O != null) {
                    profileActivity.O.b(an.U0(f, 1.0f, ord.u0(ord.b8, profileActivity.D0), u03));
                }
                int u04 = profileActivity.B6 != null ? -1 : ord.u0(ord.p8, profileActivity.D0);
                int u05 = ord.u0(ord.s8, profileActivity.D0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(an.U0(f, 1.0f, u04, u05), false);
                aq7 aq7Var = profileActivity.B6;
                int u06 = aq7Var != null ? 1090519039 : aq7Var != null ? 553648127 : ord.u0(ord.Z7, profileActivity.D0);
                int u07 = ord.u0(ord.t8, profileActivity.D0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(an.U0(f, 1.0f, u06, u07), false);
                profileActivity.g1.invalidate();
                if (profileActivity.y != null) {
                    aq7 aq7Var2 = profileActivity.B6;
                    if (aq7Var2 != null) {
                        int g = aq7Var2.g();
                        boolean o = profileActivity.B6.o(ord.I.o());
                        aq7 aq7Var3 = profileActivity.B6;
                        u0 = ord.a(0.1f, ord.I.o() ? -0.1f : -0.08f, gr2.f(0.4f, g, o ? aq7Var3.k() : aq7Var3.i()));
                    } else {
                        u0 = ord.u0(ord.ii, profileActivity.D0);
                    }
                    profileActivity.y.setColorFilter(an.U0(f, 1.0f, u0, ord.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.setColorFilter(an.U0(f, 1.0f, profileActivity.B6 == null ? ord.u0(ord.ji, profileActivity.D0) : -1, ord.u0(ord.X5, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.H != null) {
                    profileActivity.H.setColorFilter(an.U0(f, 1.0f, ord.u0(ord.ii, profileActivity.D0), ord.u0(i, profileActivity.D0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.j4();
                e99 e99Var = profileActivity.s0;
                int i2 = e99.r;
                ProfileActivity profileActivity2 = e99Var.n;
                if (profileActivity2.P0) {
                    u4bVar = profileActivity2.T0;
                } else if (profileActivity2.R0) {
                    u4bVar = profileActivity2.V0;
                } else {
                    u4bVar = profileActivity2.X0;
                    if (u4bVar == null) {
                        u4bVar = null;
                    }
                }
                if (u4bVar != null) {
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
