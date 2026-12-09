// default package

import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import org.telegram.ui.ActionBar.a;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final class qy8 extends ro {
    public final /* synthetic */ byte b;
    public final /* synthetic */ ProfileActivity c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public qy8(ProfileActivity profileActivity, byte b) {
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

    @Override // ro
    public final void c(Object obj, float f) {
        y35 y35Var;
        a aVar;
        a aVar2;
        eua euaVar;
        int w0;
        byte b = this.b;
        ProfileActivity profileActivity = this.c;
        switch (b) {
            case 0:
                profileActivity.b1 = f;
                break;
            default:
                boolean z = ((profileActivity.n6 > 0.0f ? 1 : (profileActivity.n6 == 0.0f ? 0 : -1)) > 0) != ((f > 0.0f ? 1 : (f == 0.0f ? 0 : -1)) > 0);
                profileActivity.n6 = f;
                y35Var = ((e) profileActivity).glassEngine;
                y35Var.g();
                if (z) {
                    profileActivity.M1();
                }
                profileActivity.c4();
                profileActivity.d4();
                oy8 oy8Var = profileActivity.r;
                if (oy8Var != null && !profileActivity.q2) {
                    Object tag = oy8Var.getTag();
                    oy8Var.setTextColor(vo2.f(f, tag instanceof Integer ? profileActivity.F1(nwb.w0(((Integer) tag).intValue(), profileActivity.A0), Boolean.valueOf(profileActivity.K0[0])) : profileActivity.F1(nwb.w0(nwb.B8, profileActivity.A0), Boolean.TRUE), nwb.w0(nwb.Ej, profileActivity.A0)));
                }
                profileActivity.f4();
                py8 py8Var = profileActivity.v0;
                if (py8Var != null) {
                    py8Var.setActionBarActionMode(f);
                }
                q29 q29Var = profileActivity.w0;
                if (q29Var != null) {
                    q29Var.setActionBarActionMode(f);
                }
                profileActivity.d1.invalidate();
                int w02 = profileActivity.F6 != null ? -1 : nwb.w0(nwb.ki, profileActivity.A0);
                int i = nwb.Dj;
                int w03 = nwb.w0(i, profileActivity.A0);
                int T0 = bm.T0(f, 1.0f, w02, w03);
                profileActivity.f.setTextColor(T0);
                Drawable drawable = profileActivity.x;
                if (drawable != null) {
                    if (profileActivity.F6 != null) {
                        T0 = -1;
                    }
                    drawable.setColorFilter(T0, PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.L != null) {
                    profileActivity.L.b(bm.T0(f, 1.0f, nwb.w0(nwb.h8, profileActivity.A0), w03));
                }
                int w04 = profileActivity.F6 != null ? -1 : nwb.w0(nwb.v8, profileActivity.A0);
                int w05 = nwb.w0(nwb.y8, profileActivity.A0);
                aVar = ((e) profileActivity).actionBar;
                aVar.L(bm.T0(f, 1.0f, w04, w05), false);
                ni7 ni7Var = profileActivity.F6;
                int w06 = ni7Var != null ? 1090519039 : ni7Var != null ? 553648127 : nwb.w0(nwb.f8, profileActivity.A0);
                int w07 = nwb.w0(nwb.z8, profileActivity.A0);
                aVar2 = ((e) profileActivity).actionBar;
                aVar2.K(bm.T0(f, 1.0f, w06, w07), false);
                profileActivity.d1.invalidate();
                if (profileActivity.y != null) {
                    ni7 ni7Var2 = profileActivity.F6;
                    if (ni7Var2 != null) {
                        int g = ni7Var2.g();
                        boolean o = profileActivity.F6.o(nwb.I.o());
                        ni7 ni7Var3 = profileActivity.F6;
                        w0 = nwb.a(0.1f, nwb.I.o() ? -0.1f : -0.08f, vo2.f(0.4f, g, o ? ni7Var3.k() : ni7Var3.i()));
                    } else {
                        w0 = nwb.w0(nwb.oi, profileActivity.A0);
                    }
                    profileActivity.y.setColorFilter(bm.T0(f, 1.0f, w0, nwb.w0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.I != null) {
                    profileActivity.I.setColorFilter(bm.T0(f, 1.0f, profileActivity.F6 == null ? nwb.w0(nwb.pi, profileActivity.A0) : -1, nwb.w0(nwb.d6, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                if (profileActivity.E != null) {
                    profileActivity.E.setColorFilter(bm.T0(f, 1.0f, nwb.w0(nwb.oi, profileActivity.A0), nwb.w0(i, profileActivity.A0)), PorterDuff.Mode.MULTIPLY);
                }
                profileActivity.W3();
                g09 g09Var = profileActivity.p0;
                int i2 = g09.r;
                ProfileActivity profileActivity2 = g09Var.n;
                if (profileActivity2.M0) {
                    euaVar = profileActivity2.Q0;
                } else if (profileActivity2.O0) {
                    euaVar = profileActivity2.S0;
                } else {
                    euaVar = profileActivity2.U0;
                    if (euaVar == null) {
                        euaVar = null;
                    }
                }
                if (euaVar != null) {
                    if (profileActivity.N0 || profileActivity.O0 || profileActivity.M0) {
                        profileActivity.Z2(0, profileActivity.I1(), true);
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
