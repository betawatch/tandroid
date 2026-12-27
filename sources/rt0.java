// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final class rt0 extends xq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rt0(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // xq
    public final int i(int i) {
        int i2;
        vh7 vh7Var;
        qh7 D7;
        int i3;
        nh7 e;
        vh7 vh7Var2;
        qh7 c;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                ((yt0) obj).n.getClass();
                return 1;
            case 1:
                rx1 rx1Var = (rx1) obj;
                zv1 zv1Var = rx1Var.H0;
                int i9 = zv1Var.N;
                if (i < i9 || i >= zv1Var.O || (i2 = i - i9) < 0 || i2 >= zv1Var.G().size() || (D7 = rx1Var.D7((vh7Var = (vh7) rx1Var.H0.G().get(i2)))) == null) {
                    return 1000;
                }
                return D7.e(vh7Var).i;
            case 2:
                r52 r52Var = (r52) obj;
                int i10 = r52Var.N;
                byte b2 = r52Var.Q;
                return i10 + (i % b2 != b2 - 1 ? an.M(5.0f) : 0);
            case 3:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                int d = chatAttachAlertPhotoLayout.V.d(i);
                if (d == 2 || d == 7 || d == 8) {
                    return chatAttachAlertPhotoLayout.U.J;
                }
                return 1;
            case 4:
                g34 g34Var = (g34) obj;
                if (g34Var.Y.c.E(i) == null) {
                    return g34Var.J;
                }
                g34Var.z1();
                return g34Var.R.get(i);
            case 5:
                n34 n34Var = (n34) obj;
                if (n34Var.c.d(i) != 2) {
                    return n34Var.h;
                }
                return 1;
            case 6:
                p84 p84Var = (p84) obj;
                j94 j94Var = p84Var.Y;
                if (i == 0) {
                    j94Var.r0.getClass();
                }
                to9 adapter = j94Var.l0.getAdapter();
                o84 o84Var = j94Var.n0;
                if (adapter == o84Var && o84Var.y.isEmpty()) {
                    return p84Var.J;
                }
                j94Var.r0.getClass();
                p84Var.z1();
                return p84Var.R.get(i);
            case 7:
                return (i == 0 || i == 1 || i == ((c35) obj).f.b() - 1) ? 3 : 1;
            case 8:
                x85 x85Var = (x85) obj;
                we4 we4Var = x85Var.b2;
                wde wdeVar = x85Var.S1;
                if (wdeVar == null || i == 0) {
                    return we4Var.J;
                }
                lce G = wdeVar.G(i - 1);
                return (G == null || (i3 = G.v) == -1) ? we4Var.J : i3;
            case 9:
                kd8 kd8Var = (kd8) obj;
                int size = (kd8Var.x0.size() - 1) - i;
                qh7 qh7Var = kd8Var.y0;
                if (qh7Var == null || size < 0 || size >= qh7Var.d.size() || (e = qh7Var.e((vh7) qh7Var.d.get(size))) == null) {
                    return 1000;
                }
                return e.i;
            case 10:
                ri7 ri7Var = (ri7) obj;
                if (i < 0 || i >= ri7Var.r.f.size() || (c = ri7Var.c((vh7Var2 = (vh7) ri7Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.e(vh7Var2).i;
            case 11:
                vj7 vj7Var = (vj7) obj;
                ArrayList arrayList = vj7Var.Q;
                vh7 vh7Var3 = (vh7) arrayList.get((arrayList.size() - 1) - i);
                qh7 j = vj7Var.j(vh7Var3);
                if (j != null) {
                    return j.e(vh7Var3).i;
                }
                return 1000;
            case 12:
                rk8 rk8Var = (rk8) obj;
                return ((i < rk8Var.f0 || i >= rk8Var.g0) && (i < rk8Var.h0 || i >= rk8Var.i0)) ? 3 : 1;
            case 13:
                bq8 bq8Var = (bq8) obj;
                if (bq8Var.P.d(i) == 1 || bq8Var.c0 || (bq8Var.N == null && TextUtils.isEmpty(bq8Var.w))) {
                    return bq8Var.Q.J;
                }
                int i11 = bq8Var.V;
                byte b3 = bq8Var.k0;
                return i11 + (i % b3 != b3 - 1 ? an.M(2.0f) : 0);
            case 14:
                fh9 fh9Var = (fh9) obj;
                if (fh9Var.e.d(i) == 0) {
                    return fh9Var.r;
                }
                return 1;
            case 15:
                lce G2 = ((tu9) obj).g2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 16:
                mka mkaVar = (mka) obj;
                we4 we4Var2 = mkaVar.U1;
                wde wdeVar2 = mkaVar.a2;
                if (wdeVar2 == null) {
                    return we4Var2.J;
                }
                lce G3 = wdeVar2.G(i - 1);
                return (G3 == null || (i5 = G3.v) == -1) ? we4Var2.J : i5;
            case 17:
                pka pkaVar = (pka) obj;
                we4 we4Var3 = pkaVar.R1;
                wde wdeVar3 = pkaVar.X1;
                if (wdeVar3 == null) {
                    return we4Var3.J;
                }
                lce G4 = wdeVar3.G(i - 1);
                return (G4 == null || (i6 = G4.v) == -1) ? we4Var3.J : i6;
            case 18:
                iab iabVar = (iab) obj;
                we4 we4Var4 = iabVar.b2;
                dab dabVar = iabVar.e2;
                if (dabVar == null || i == 0) {
                    return we4Var4.J;
                }
                lce G5 = dabVar.G(i - 1);
                return (G5 == null || (i7 = G5.v) == -1) ? we4Var4.J : i7;
            case 19:
                bob bobVar = (bob) obj;
                if ((bobVar.P1 == null || !(bobVar.m1.e.get(i) instanceof Integer)) && i != bobVar.m1.h) {
                    return 1;
                }
                return bobVar.m1.d;
            default:
                lce G6 = ((iee) obj).V1.G(i - 1);
                if (G6 == null || (i8 = G6.v) == -1) {
                    return 3;
                }
                return i8;
        }
    }
}
