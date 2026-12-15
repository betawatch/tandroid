// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes2.dex */
public final class is1 extends yp {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ is1(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // yp
    public final int i(int i) {
        int i2;
        xa7 xa7Var;
        sa7 r7;
        int i3;
        pa7 d;
        xa7 xa7Var2;
        sa7 c;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                gw1 gw1Var = (gw1) obj;
                pu1 pu1Var = gw1Var.D0;
                int i8 = pu1Var.K;
                if (i < i8 || i >= pu1Var.L || (i2 = i - i8) < 0 || i2 >= pu1Var.G().size() || (r7 = gw1Var.r7((xa7Var = (xa7) gw1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return r7.d(xa7Var).i;
            case 1:
                z32 z32Var = (z32) obj;
                int i9 = z32Var.K;
                byte b2 = z32Var.N;
                return i9 + (i % b2 != b2 - 1 ? bm.M(5.0f) : 0);
            case 2:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                int d2 = chatAttachAlertPhotoLayout.S.d(i);
                if (d2 == 2 || d2 == 7 || d2 == 8) {
                    return chatAttachAlertPhotoLayout.R.J;
                }
                return 1;
            case 3:
                gz3 gz3Var = (gz3) obj;
                if (gz3Var.Y.c.E(i) == null) {
                    return gz3Var.J;
                }
                gz3Var.z1();
                return gz3Var.R.get(i);
            case 4:
                nz3 nz3Var = (nz3) obj;
                if (nz3Var.c.d(i) != 2) {
                    return nz3Var.h;
                }
                return 1;
            case 5:
                s44 s44Var = (s44) obj;
                m54 m54Var = s44Var.Y;
                if (i == 0) {
                    m54Var.o0.getClass();
                }
                fg9 adapter = m54Var.i0.getAdapter();
                r44 r44Var = m54Var.k0;
                if (adapter == r44Var && r44Var.y.isEmpty()) {
                    return s44Var.J;
                }
                m54Var.o0.getClass();
                s44Var.z1();
                return s44Var.R.get(i);
            case 6:
                return (i == 0 || i == 1 || i == ((yx4) obj).f.b() - 1) ? 3 : 1;
            case 7:
                n35 n35Var = (n35) obj;
                ma4 ma4Var = n35Var.Y1;
                kjc kjcVar = n35Var.P1;
                if (kjcVar == null || i == 0) {
                    return ma4Var.J;
                }
                zhc G = kjcVar.G(i - 1);
                return (G == null || (i3 = G.v) == -1) ? ma4Var.J : i3;
            case 8:
                f58 f58Var = (f58) obj;
                int size = (f58Var.u0.size() - 1) - i;
                sa7 sa7Var = f58Var.v0;
                if (sa7Var == null || size < 0 || size >= sa7Var.d.size() || (d = sa7Var.d((xa7) sa7Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 9:
                sb7 sb7Var = (sb7) obj;
                if (i < 0 || i >= sb7Var.r.f.size() || (c = sb7Var.c((xa7Var2 = (xa7) sb7Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(xa7Var2).i;
            case 10:
                yc7 yc7Var = (yc7) obj;
                ArrayList arrayList = yc7Var.N;
                xa7 xa7Var3 = (xa7) arrayList.get((arrayList.size() - 1) - i);
                sa7 j = yc7Var.j(xa7Var3);
                if (j != null) {
                    return j.d(xa7Var3).i;
                }
                return 1000;
            case 11:
                nc8 nc8Var = (nc8) obj;
                return ((i < nc8Var.c0 || i >= nc8Var.d0) && (i < nc8Var.e0 || i >= nc8Var.f0)) ? 3 : 1;
            case 12:
                wh8 wh8Var = (wh8) obj;
                if (wh8Var.M.d(i) == 1 || wh8Var.Z || (wh8Var.K == null && TextUtils.isEmpty(wh8Var.w))) {
                    return wh8Var.N.J;
                }
                int i10 = wh8Var.S;
                byte b3 = wh8Var.h0;
                return i10 + (i % b3 != b3 - 1 ? bm.M(2.0f) : 0);
            case 13:
                q89 q89Var = (q89) obj;
                if (q89Var.e.d(i) == 0) {
                    return q89Var.r;
                }
                return 1;
            case 14:
                zhc G2 = ((dm9) obj).d2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 15:
                cba cbaVar = (cba) obj;
                ma4 ma4Var2 = cbaVar.R1;
                kjc kjcVar2 = cbaVar.X1;
                if (kjcVar2 == null) {
                    return ma4Var2.J;
                }
                zhc G3 = kjcVar2.G(i - 1);
                return (G3 == null || (i5 = G3.v) == -1) ? ma4Var2.J : i5;
            case 16:
                fba fbaVar = (fba) obj;
                ma4 ma4Var3 = fbaVar.O1;
                kjc kjcVar3 = fbaVar.U1;
                if (kjcVar3 == null) {
                    return ma4Var3.J;
                }
                zhc G4 = kjcVar3.G(i - 1);
                return (G4 == null || (i6 = G4.v) == -1) ? ma4Var3.J : i6;
            case 17:
                u0b u0bVar = (u0b) obj;
                ma4 ma4Var4 = u0bVar.Y1;
                p0b p0bVar = u0bVar.b2;
                if (p0bVar == null || i == 0) {
                    return ma4Var4.J;
                }
                zhc G5 = p0bVar.G(i - 1);
                return (G5 == null || (i7 = G5.v) == -1) ? ma4Var4.J : i7;
            default:
                meb mebVar = (meb) obj;
                if ((mebVar.M1 == null || !(mebVar.j1.e.get(i) instanceof Integer)) && i != mebVar.j1.h) {
                    return 1;
                }
                return mebVar.j1.d;
        }
    }
}
