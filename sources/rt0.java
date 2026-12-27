// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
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
        hh7 hh7Var;
        ch7 D7;
        int i3;
        zg7 e;
        hh7 hh7Var2;
        ch7 c;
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
                qx1 qx1Var = (qx1) obj;
                yv1 yv1Var = qx1Var.H0;
                int i9 = yv1Var.N;
                if (i < i9 || i >= yv1Var.O || (i2 = i - i9) < 0 || i2 >= yv1Var.G().size() || (D7 = qx1Var.D7((hh7Var = (hh7) qx1Var.H0.G().get(i2)))) == null) {
                    return 1000;
                }
                return D7.e(hh7Var).i;
            case 2:
                q52 q52Var = (q52) obj;
                int i10 = q52Var.N;
                byte b2 = q52Var.Q;
                return i10 + (i % b2 != b2 - 1 ? an.M(5.0f) : 0);
            case 3:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                int d = chatAttachAlertPhotoLayout.V.d(i);
                if (d == 2 || d == 7 || d == 8) {
                    return chatAttachAlertPhotoLayout.U.J;
                }
                return 1;
            case 4:
                f34 f34Var = (f34) obj;
                if (f34Var.Y.c.E(i) == null) {
                    return f34Var.J;
                }
                f34Var.z1();
                return f34Var.R.get(i);
            case 5:
                m34 m34Var = (m34) obj;
                if (m34Var.c.d(i) != 2) {
                    return m34Var.h;
                }
                return 1;
            case 6:
                o84 o84Var = (o84) obj;
                i94 i94Var = o84Var.Y;
                if (i == 0) {
                    i94Var.r0.getClass();
                }
                un9 adapter = i94Var.l0.getAdapter();
                n84 n84Var = i94Var.n0;
                if (adapter == n84Var && n84Var.y.isEmpty()) {
                    return o84Var.J;
                }
                i94Var.r0.getClass();
                o84Var.z1();
                return o84Var.R.get(i);
            case 7:
                return (i == 0 || i == 1 || i == ((b35) obj).f.b() - 1) ? 3 : 1;
            case 8:
                w85 w85Var = (w85) obj;
                ve4 ve4Var = w85Var.b2;
                kce kceVar = w85Var.S1;
                if (kceVar == null || i == 0) {
                    return ve4Var.J;
                }
                zae G = kceVar.G(i - 1);
                return (G == null || (i3 = G.v) == -1) ? ve4Var.J : i3;
            case 9:
                kc8 kc8Var = (kc8) obj;
                int size = (kc8Var.x0.size() - 1) - i;
                ch7 ch7Var = kc8Var.y0;
                if (ch7Var == null || size < 0 || size >= ch7Var.d.size() || (e = ch7Var.e((hh7) ch7Var.d.get(size))) == null) {
                    return 1000;
                }
                return e.i;
            case 10:
                di7 di7Var = (di7) obj;
                if (i < 0 || i >= di7Var.r.f.size() || (c = di7Var.c((hh7Var2 = (hh7) di7Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.e(hh7Var2).i;
            case 11:
                hj7 hj7Var = (hj7) obj;
                ArrayList arrayList = hj7Var.Q;
                hh7 hh7Var3 = (hh7) arrayList.get((arrayList.size() - 1) - i);
                ch7 j = hj7Var.j(hh7Var3);
                if (j != null) {
                    return j.e(hh7Var3).i;
                }
                return 1000;
            case 12:
                qj8 qj8Var = (qj8) obj;
                return ((i < qj8Var.f0 || i >= qj8Var.g0) && (i < qj8Var.h0 || i >= qj8Var.i0)) ? 3 : 1;
            case 13:
                bp8 bp8Var = (bp8) obj;
                if (bp8Var.P.d(i) == 1 || bp8Var.c0 || (bp8Var.N == null && TextUtils.isEmpty(bp8Var.w))) {
                    return bp8Var.Q.J;
                }
                int i11 = bp8Var.V;
                byte b3 = bp8Var.k0;
                return i11 + (i % b3 != b3 - 1 ? an.M(2.0f) : 0);
            case 14:
                gg9 gg9Var = (gg9) obj;
                if (gg9Var.e.d(i) == 0) {
                    return gg9Var.r;
                }
                return 1;
            case 15:
                zae G2 = ((ut9) obj).g2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 16:
                lja ljaVar = (lja) obj;
                ve4 ve4Var2 = ljaVar.U1;
                kce kceVar2 = ljaVar.a2;
                if (kceVar2 == null) {
                    return ve4Var2.J;
                }
                zae G3 = kceVar2.G(i - 1);
                return (G3 == null || (i5 = G3.v) == -1) ? ve4Var2.J : i5;
            case 17:
                oja ojaVar = (oja) obj;
                ve4 ve4Var3 = ojaVar.R1;
                kce kceVar3 = ojaVar.X1;
                if (kceVar3 == null) {
                    return ve4Var3.J;
                }
                zae G4 = kceVar3.G(i - 1);
                return (G4 == null || (i6 = G4.v) == -1) ? ve4Var3.J : i6;
            case 18:
                j9b j9bVar = (j9b) obj;
                ve4 ve4Var4 = j9bVar.b2;
                e9b e9bVar = j9bVar.e2;
                if (e9bVar == null || i == 0) {
                    return ve4Var4.J;
                }
                zae G5 = e9bVar.G(i - 1);
                return (G5 == null || (i7 = G5.v) == -1) ? ve4Var4.J : i7;
            case 19:
                cnb cnbVar = (cnb) obj;
                if ((cnbVar.P1 == null || !(cnbVar.m1.e.get(i) instanceof Integer)) && i != cnbVar.m1.h) {
                    return 1;
                }
                return cnbVar.m1.d;
            default:
                zae G6 = ((wce) obj).V1.G(i - 1);
                if (G6 == null || (i8 = G6.v) == -1) {
                    return 3;
                }
                return i8;
        }
    }
}
