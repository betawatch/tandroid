// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes2.dex */
public final class cr1 extends yo {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cr1(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // yo
    public final int i(int i) {
        int i2;
        a77 a77Var;
        v67 t7;
        int i3;
        s67 d;
        a77 a77Var2;
        v67 c;
        int i4;
        int i5;
        int i6;
        int i7;
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                cv1 cv1Var = (cv1) obj;
                lt1 lt1Var = cv1Var.D0;
                int i8 = lt1Var.K;
                if (i < i8 || i >= lt1Var.L || (i2 = i - i8) < 0 || i2 >= lt1Var.G().size() || (t7 = cv1Var.t7((a77Var = (a77) cv1Var.D0.G().get(i2)))) == null) {
                    return 1000;
                }
                return t7.d(a77Var).i;
            case 1:
                r22 r22Var = (r22) obj;
                int i9 = r22Var.r;
                byte b2 = r22Var.x;
                return i9 + (i % b2 != b2 - 1 ? hl.M(5.0f) : 0);
            case 2:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                if (i == chatAttachAlertPhotoLayout.H.n - 1 || ((chatAttachAlertPhotoLayout.Q0 || chatAttachAlertPhotoLayout.P0) && i == 0)) {
                    return chatAttachAlertPhotoLayout.G.J;
                }
                if (chatAttachAlertPhotoLayout.P0) {
                    i--;
                }
                int i10 = chatAttachAlertPhotoLayout.L0;
                byte b3 = chatAttachAlertPhotoLayout.N0;
                return i10 + (i % b3 != b3 - 1 ? hl.M(2.0f) : 0);
            case 3:
                sw3 sw3Var = (sw3) obj;
                if (sw3Var.Y.c.E(i) == null) {
                    return sw3Var.J;
                }
                sw3Var.z1();
                return sw3Var.R.get(i);
            case 4:
                ax3 ax3Var = (ax3) obj;
                if (ax3Var.c.d(i) != 2) {
                    return ax3Var.h;
                }
                return 1;
            case 5:
                g24 g24Var = (g24) obj;
                a34 a34Var = g24Var.Y;
                if (i == 0) {
                    a34Var.o0.getClass();
                }
                xa9 adapter = a34Var.i0.getAdapter();
                f24 f24Var = a34Var.k0;
                if (adapter == f24Var && f24Var.y.isEmpty()) {
                    return g24Var.J;
                }
                a34Var.o0.getClass();
                g24Var.z1();
                return g24Var.R.get(i);
            case 6:
                return (i == 0 || i == 1 || i == ((cv4) obj).f.b() - 1) ? 3 : 1;
            case 7:
                qz4 qz4Var = (qz4) obj;
                b84 b84Var = qz4Var.c2;
                jdc jdcVar = qz4Var.T1;
                if (jdcVar == null || i == 0) {
                    return b84Var.J;
                }
                acc G = jdcVar.G(i - 1);
                return (G == null || (i3 = G.v) == -1) ? b84Var.J : i3;
            case 8:
                yz7 yz7Var = (yz7) obj;
                int size = (yz7Var.u0.size() - 1) - i;
                v67 v67Var = yz7Var.v0;
                if (v67Var == null || size < 0 || size >= v67Var.d.size() || (d = v67Var.d((a77) v67Var.d.get(size))) == null) {
                    return 1000;
                }
                return d.i;
            case 9:
                v77 v77Var = (v77) obj;
                if (i < 0 || i >= v77Var.r.f.size() || (c = v77Var.c((a77Var2 = (a77) v77Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.d(a77Var2).i;
            case 10:
                z87 z87Var = (z87) obj;
                ArrayList arrayList = z87Var.N;
                a77 a77Var3 = (a77) arrayList.get((arrayList.size() - 1) - i);
                v67 j = z87Var.j(a77Var3);
                if (j != null) {
                    return j.d(a77Var3).i;
                }
                return 1000;
            case 11:
                g78 g78Var = (g78) obj;
                return ((i < g78Var.c0 || i >= g78Var.d0) && (i < g78Var.e0 || i >= g78Var.f0)) ? 3 : 1;
            case 12:
                qc8 qc8Var = (qc8) obj;
                if (qc8Var.M.d(i) == 1 || qc8Var.Z || (qc8Var.K == null && TextUtils.isEmpty(qc8Var.w))) {
                    return qc8Var.N.J;
                }
                int i11 = qc8Var.S;
                byte b4 = qc8Var.h0;
                return i11 + (i % b4 != b4 - 1 ? hl.M(2.0f) : 0);
            case 13:
                f39 f39Var = (f39) obj;
                if (f39Var.e.d(i) == 0) {
                    return f39Var.r;
                }
                return 1;
            case 14:
                acc G2 = ((dh9) obj).d2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 15:
                z5a z5aVar = (z5a) obj;
                b84 b84Var2 = z5aVar.V1;
                jdc jdcVar2 = z5aVar.b2;
                if (jdcVar2 == null) {
                    return b84Var2.J;
                }
                acc G3 = jdcVar2.G(i - 1);
                return (G3 == null || (i5 = G3.v) == -1) ? b84Var2.J : i5;
            case 16:
                c6a c6aVar = (c6a) obj;
                b84 b84Var3 = c6aVar.S1;
                jdc jdcVar3 = c6aVar.Y1;
                if (jdcVar3 == null) {
                    return b84Var3.J;
                }
                acc G4 = jdcVar3.G(i - 1);
                return (G4 == null || (i6 = G4.v) == -1) ? b84Var3.J : i6;
            case 17:
                ava avaVar = (ava) obj;
                b84 b84Var4 = avaVar.c2;
                vua vuaVar = avaVar.f2;
                if (vuaVar == null || i == 0) {
                    return b84Var4.J;
                }
                acc G5 = vuaVar.G(i - 1);
                return (G5 == null || (i7 = G5.v) == -1) ? b84Var4.J : i7;
            default:
                p8b p8bVar = (p8b) obj;
                if ((p8bVar.Q1 == null || !(p8bVar.n1.e.get(i) instanceof Integer)) && i != p8bVar.n1.h) {
                    return 1;
                }
                return p8bVar.n1.d;
        }
    }
}
