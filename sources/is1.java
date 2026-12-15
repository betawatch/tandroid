// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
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
        db7 db7Var;
        ya7 r7;
        int i3;
        va7 d;
        db7 db7Var2;
        ya7 c;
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
                if (i < i8 || i >= pu1Var.L || (i2 = i - i8) < 0 || i2 >= pu1Var.G().size() || (r7 = gw1Var.r7((db7Var = (db7) gw1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return r7.d(db7Var).i;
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
                jz3 jz3Var = (jz3) obj;
                if (jz3Var.Y.c.E(i) == null) {
                    return jz3Var.J;
                }
                jz3Var.z1();
                return jz3Var.R.get(i);
            case 4:
                qz3 qz3Var = (qz3) obj;
                if (qz3Var.c.d(i) != 2) {
                    return qz3Var.h;
                }
                return 1;
            case 5:
                v44 v44Var = (v44) obj;
                p54 p54Var = v44Var.Y;
                if (i == 0) {
                    p54Var.o0.getClass();
                }
                lg9 adapter = p54Var.i0.getAdapter();
                u44 u44Var = p54Var.k0;
                if (adapter == u44Var && u44Var.y.isEmpty()) {
                    return v44Var.J;
                }
                p54Var.o0.getClass();
                v44Var.z1();
                return v44Var.R.get(i);
            case 6:
                return (i == 0 || i == 1 || i == ((dy4) obj).f.b() - 1) ? 3 : 1;
            case 7:
                s35 s35Var = (s35) obj;
                pa4 pa4Var = s35Var.Y1;
                vjc vjcVar = s35Var.P1;
                if (vjcVar == null || i == 0) {
                    return pa4Var.J;
                }
                kic G = vjcVar.G(i - 1);
                return (G == null || (i3 = G.v) == -1) ? pa4Var.J : i3;
            case 8:
                l58 l58Var = (l58) obj;
                int size = (l58Var.u0.size() - 1) - i;
                ya7 ya7Var = l58Var.v0;
                if (ya7Var == null || size < 0 || size >= ya7Var.d.size() || (d = ya7Var.d((db7) ya7Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 9:
                zb7 zb7Var = (zb7) obj;
                if (i < 0 || i >= zb7Var.r.f.size() || (c = zb7Var.c((db7Var2 = (db7) zb7Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(db7Var2).i;
            case 10:
                ed7 ed7Var = (ed7) obj;
                ArrayList arrayList = ed7Var.N;
                db7 db7Var3 = (db7) arrayList.get((arrayList.size() - 1) - i);
                ya7 j = ed7Var.j(db7Var3);
                if (j != null) {
                    return j.d(db7Var3).i;
                }
                return 1000;
            case 11:
                tc8 tc8Var = (tc8) obj;
                return ((i < tc8Var.c0 || i >= tc8Var.d0) && (i < tc8Var.e0 || i >= tc8Var.f0)) ? 3 : 1;
            case 12:
                ci8 ci8Var = (ci8) obj;
                if (ci8Var.M.d(i) == 1 || ci8Var.Z || (ci8Var.K == null && TextUtils.isEmpty(ci8Var.w))) {
                    return ci8Var.N.J;
                }
                int i10 = ci8Var.S;
                byte b3 = ci8Var.h0;
                return i10 + (i % b3 != b3 - 1 ? bm.M(2.0f) : 0);
            case 13:
                w89 w89Var = (w89) obj;
                if (w89Var.e.d(i) == 0) {
                    return w89Var.r;
                }
                return 1;
            case 14:
                kic G2 = ((jm9) obj).d2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 15:
                iba ibaVar = (iba) obj;
                pa4 pa4Var2 = ibaVar.R1;
                vjc vjcVar2 = ibaVar.X1;
                if (vjcVar2 == null) {
                    return pa4Var2.J;
                }
                kic G3 = vjcVar2.G(i - 1);
                return (G3 == null || (i5 = G3.v) == -1) ? pa4Var2.J : i5;
            case 16:
                lba lbaVar = (lba) obj;
                pa4 pa4Var3 = lbaVar.O1;
                vjc vjcVar3 = lbaVar.U1;
                if (vjcVar3 == null) {
                    return pa4Var3.J;
                }
                kic G4 = vjcVar3.G(i - 1);
                return (G4 == null || (i6 = G4.v) == -1) ? pa4Var3.J : i6;
            case 17:
                a1b a1bVar = (a1b) obj;
                pa4 pa4Var4 = a1bVar.Y1;
                v0b v0bVar = a1bVar.b2;
                if (v0bVar == null || i == 0) {
                    return pa4Var4.J;
                }
                kic G5 = v0bVar.G(i - 1);
                return (G5 == null || (i7 = G5.v) == -1) ? pa4Var4.J : i7;
            default:
                seb sebVar = (seb) obj;
                if ((sebVar.M1 == null || !(sebVar.j1.e.get(i) instanceof Integer)) && i != sebVar.j1.h) {
                    return 1;
                }
                return sebVar.j1.d;
        }
    }
}
