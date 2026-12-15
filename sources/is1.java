// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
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
        ab7 ab7Var;
        va7 r7;
        int i3;
        sa7 d;
        ab7 ab7Var2;
        va7 c;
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
                if (i < i8 || i >= pu1Var.L || (i2 = i - i8) < 0 || i2 >= pu1Var.G().size() || (r7 = gw1Var.r7((ab7Var = (ab7) gw1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return r7.d(ab7Var).i;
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
                iz3 iz3Var = (iz3) obj;
                if (iz3Var.Y.c.E(i) == null) {
                    return iz3Var.J;
                }
                iz3Var.z1();
                return iz3Var.R.get(i);
            case 4:
                pz3 pz3Var = (pz3) obj;
                if (pz3Var.c.d(i) != 2) {
                    return pz3Var.h;
                }
                return 1;
            case 5:
                u44 u44Var = (u44) obj;
                o54 o54Var = u44Var.Y;
                if (i == 0) {
                    o54Var.o0.getClass();
                }
                ig9 adapter = o54Var.i0.getAdapter();
                t44 t44Var = o54Var.k0;
                if (adapter == t44Var && t44Var.y.isEmpty()) {
                    return u44Var.J;
                }
                o54Var.o0.getClass();
                u44Var.z1();
                return u44Var.R.get(i);
            case 6:
                return (i == 0 || i == 1 || i == ((ay4) obj).f.b() - 1) ? 3 : 1;
            case 7:
                p35 p35Var = (p35) obj;
                oa4 oa4Var = p35Var.Y1;
                rjc rjcVar = p35Var.P1;
                if (rjcVar == null || i == 0) {
                    return oa4Var.J;
                }
                gic G = rjcVar.G(i - 1);
                return (G == null || (i3 = G.v) == -1) ? oa4Var.J : i3;
            case 8:
                i58 i58Var = (i58) obj;
                int size = (i58Var.u0.size() - 1) - i;
                va7 va7Var = i58Var.v0;
                if (va7Var == null || size < 0 || size >= va7Var.d.size() || (d = va7Var.d((ab7) va7Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 9:
                wb7 wb7Var = (wb7) obj;
                if (i < 0 || i >= wb7Var.r.f.size() || (c = wb7Var.c((ab7Var2 = (ab7) wb7Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(ab7Var2).i;
            case 10:
                bd7 bd7Var = (bd7) obj;
                ArrayList arrayList = bd7Var.N;
                ab7 ab7Var3 = (ab7) arrayList.get((arrayList.size() - 1) - i);
                va7 j = bd7Var.j(ab7Var3);
                if (j != null) {
                    return j.d(ab7Var3).i;
                }
                return 1000;
            case 11:
                qc8 qc8Var = (qc8) obj;
                return ((i < qc8Var.c0 || i >= qc8Var.d0) && (i < qc8Var.e0 || i >= qc8Var.f0)) ? 3 : 1;
            case 12:
                zh8 zh8Var = (zh8) obj;
                if (zh8Var.M.d(i) == 1 || zh8Var.Z || (zh8Var.K == null && TextUtils.isEmpty(zh8Var.w))) {
                    return zh8Var.N.J;
                }
                int i10 = zh8Var.S;
                byte b3 = zh8Var.h0;
                return i10 + (i % b3 != b3 - 1 ? bm.M(2.0f) : 0);
            case 13:
                t89 t89Var = (t89) obj;
                if (t89Var.e.d(i) == 0) {
                    return t89Var.r;
                }
                return 1;
            case 14:
                gic G2 = ((gm9) obj).d2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 15:
                fba fbaVar = (fba) obj;
                oa4 oa4Var2 = fbaVar.R1;
                rjc rjcVar2 = fbaVar.X1;
                if (rjcVar2 == null) {
                    return oa4Var2.J;
                }
                gic G3 = rjcVar2.G(i - 1);
                return (G3 == null || (i5 = G3.v) == -1) ? oa4Var2.J : i5;
            case 16:
                iba ibaVar = (iba) obj;
                oa4 oa4Var3 = ibaVar.O1;
                rjc rjcVar3 = ibaVar.U1;
                if (rjcVar3 == null) {
                    return oa4Var3.J;
                }
                gic G4 = rjcVar3.G(i - 1);
                return (G4 == null || (i6 = G4.v) == -1) ? oa4Var3.J : i6;
            case 17:
                x0b x0bVar = (x0b) obj;
                oa4 oa4Var4 = x0bVar.Y1;
                s0b s0bVar = x0bVar.b2;
                if (s0bVar == null || i == 0) {
                    return oa4Var4.J;
                }
                gic G5 = s0bVar.G(i - 1);
                return (G5 == null || (i7 = G5.v) == -1) ? oa4Var4.J : i7;
            default:
                peb pebVar = (peb) obj;
                if ((pebVar.M1 == null || !(pebVar.j1.e.get(i) instanceof Integer)) && i != pebVar.j1.h) {
                    return 1;
                }
                return pebVar.j1.d;
        }
    }
}
