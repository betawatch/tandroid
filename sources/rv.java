// default package

import android.text.TextUtils;
import android.util.SparseArray;
import java.util.ArrayList;
import org.telegram.ui.Components.ChatAttachAlertPhotoLayout;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final class rv extends mq {
    public final /* synthetic */ byte c;
    public final /* synthetic */ Object d;

    public /* synthetic */ rv(Object obj, byte b) {
        this.c = b;
        this.d = obj;
    }

    @Override // mq
    public final int i(int i) {
        int i2;
        n57 n57Var;
        i57 D7;
        uzc uzcVar;
        int i3;
        f57 e;
        n57 n57Var2;
        i57 c;
        int i4;
        int i5;
        int i6;
        int i7;
        int i8;
        byte b = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                uv uvVar = (uv) obj;
                ArrayList<oic> arrayList = uvVar.s.items;
                return ((f57) uvVar.w.b.get(arrayList.get((arrayList.size() - i) - 1))).i;
            case 1:
                ((ns0) obj).n.getClass();
                return 1;
            case 2:
                ku1 ku1Var = (ku1) obj;
                et1 et1Var = ku1Var.H0;
                int i9 = et1Var.N;
                if (i < i9 || i >= et1Var.O || (i2 = i - i9) < 0 || i2 >= et1Var.G().size() || (D7 = ku1Var.D7((n57Var = (n57) ku1Var.H0.G().get(i2)))) == null) {
                    return 1000;
                }
                return D7.e(n57Var).i;
            case 3:
                d22 d22Var = (d22) obj;
                int i10 = d22Var.N;
                byte b2 = d22Var.Q;
                return i10 + (i % b2 != b2 - 1 ? pm.M(5.0f) : 0);
            case 4:
                ChatAttachAlertPhotoLayout chatAttachAlertPhotoLayout = (ChatAttachAlertPhotoLayout) obj;
                int d = chatAttachAlertPhotoLayout.V.d(i);
                if (d == 2 || d == 7 || d == 8) {
                    return chatAttachAlertPhotoLayout.U.J;
                }
                return 1;
            case 5:
                ax3 ax3Var = (ax3) obj;
                if (((bx3) ax3Var.Z).c.E(i) == null) {
                    return ax3Var.J;
                }
                ax3Var.z1();
                return ax3Var.R.get(i);
            case 6:
                hx3 hx3Var = (hx3) obj;
                if (hx3Var.c.d(i) != 2) {
                    return hx3Var.h;
                }
                return 1;
            case 7:
                wy3 wy3Var = (wy3) obj;
                z85 z85Var = wy3Var.w1;
                oy3 oy3Var = wy3Var.n1;
                mx mxVar = wy3Var.p1;
                if (mxVar.getAdapter() == null || mxVar.getAdapter().d(i) != 1) {
                    return z85Var.J;
                }
                int i11 = 0;
                while (true) {
                    ArrayList[] arrayListArr = oy3Var.c;
                    if (r3 < arrayListArr.length) {
                        int size = arrayListArr[r3].size();
                        if (oy3Var.c.length > 1) {
                            size = Math.min(z85Var.J << 1, size);
                        }
                        i11 += size + 2;
                        if (i >= i11) {
                            r3++;
                        }
                    }
                }
                ArrayList arrayList2 = oy3Var.b;
                jpd jpdVar = (arrayList2 == null || r3 >= arrayList2.size()) ? null : (jpd) oy3Var.b.get(r3);
                return (jpdVar == null || (uzcVar = jpdVar.set) == null || uzcVar.emojis) ? 5 : 8;
            case 8:
                ax3 ax3Var2 = (ax3) obj;
                d24 d24Var = (d24) ax3Var2.Z;
                if (i == 0) {
                    d24Var.r0.getClass();
                }
                d89 adapter = d24Var.l0.getAdapter();
                m14 m14Var = d24Var.n0;
                if (adapter == m14Var && m14Var.y.isEmpty()) {
                    return ax3Var2.J;
                }
                d24Var.r0.getClass();
                ax3Var2.z1();
                return ax3Var2.R.get(i);
            case 9:
                return (i == 0 || i == 1 || i == ((tu4) obj).f.b() - 1) ? 3 : 1;
            case 10:
                h05 h05Var = (h05) obj;
                p74 p74Var = h05Var.b2;
                jgf jgfVar = h05Var.S1;
                if (jgfVar == null || i == 0) {
                    return p74Var.J;
                }
                zef G = jgfVar.G(i - 1);
                return (G == null || (i3 = G.v) == -1) ? p74Var.J : i3;
            case 11:
                b37 b37Var = (b37) obj;
                u27 u27Var = b37Var.f;
                if (i != 0) {
                    int i12 = i - 1;
                    Object J = u27Var.J(i12);
                    if (!(J instanceof zwb)) {
                        if (J instanceof dsb) {
                            return 20;
                        }
                        if (u27Var.I() != null || u27Var.Y != null) {
                            i = i12;
                        }
                        x27 x27Var = b37Var.d;
                        x27Var.z1();
                        return x27Var.R.get(i);
                    }
                }
                return 100;
            case 12:
                j08 j08Var = (j08) obj;
                int size2 = (j08Var.x0.size() - 1) - i;
                i57 i57Var = j08Var.y0;
                if (i57Var == null || size2 < 0 || size2 >= i57Var.d.size() || (e = i57Var.e((n57) i57Var.d.get(size2))) == null) {
                    return 1000;
                }
                return e.i;
            case 13:
                f67 f67Var = (f67) obj;
                if (i < 0 || i >= f67Var.r.f.size() || (c = f67Var.c((n57Var2 = (n57) f67Var.r.f.get(i)))) == null) {
                    return 1000;
                }
                return c.e(n57Var2).i;
            case 14:
                h77 h77Var = (h77) obj;
                ArrayList arrayList3 = h77Var.Q;
                n57 n57Var3 = (n57) arrayList3.get((arrayList3.size() - 1) - i);
                i57 j = h77Var.j(n57Var3);
                if (j != null) {
                    return j.e(n57Var3).i;
                }
                return 1000;
            case 15:
                v68 v68Var = (v68) obj;
                return ((i < v68Var.f0 || i >= v68Var.g0) && (i < v68Var.h0 || i >= v68Var.i0)) ? 3 : 1;
            case 16:
                wb8 wb8Var = (wb8) obj;
                if (wb8Var.P.d(i) == 1 || wb8Var.c0 || (wb8Var.N == null && TextUtils.isEmpty(wb8Var.w))) {
                    return wb8Var.Q.J;
                }
                int i13 = wb8Var.V;
                byte b3 = wb8Var.k0;
                return i13 + (i % b3 != b3 - 1 ? pm.M(2.0f) : 0);
            case 17:
                f19 f19Var = (f19) obj;
                if (f19Var.e.d(i) == 0) {
                    return f19Var.r;
                }
                return 1;
            case 18:
                zef G2 = ((yd9) obj).g2.G(i - 1);
                if (G2 == null || (i4 = G2.v) == -1) {
                    return 3;
                }
                return i4;
            case 19:
                s1a s1aVar = (s1a) obj;
                p74 p74Var2 = s1aVar.U1;
                jgf jgfVar2 = s1aVar.a2;
                if (jgfVar2 == null) {
                    return p74Var2.J;
                }
                zef G3 = jgfVar2.G(i - 1);
                return (G3 == null || (i5 = G3.v) == -1) ? p74Var2.J : i5;
            case 20:
                v1a v1aVar = (v1a) obj;
                p74 p74Var3 = v1aVar.R1;
                jgf jgfVar3 = v1aVar.X1;
                if (jgfVar3 == null) {
                    return p74Var3.J;
                }
                zef G4 = jgfVar3.G(i - 1);
                return (G4 == null || (i6 = G4.v) == -1) ? p74Var3.J : i6;
            case 21:
                mpa mpaVar = (mpa) obj;
                p74 p74Var4 = mpaVar.b2;
                zb zbVar = mpaVar.e2;
                if (zbVar == null || i == 0) {
                    return p74Var4.J;
                }
                zef G5 = zbVar.G(i - 1);
                return (G5 == null || (i7 = G5.v) == -1) ? p74Var4.J : i7;
            case 22:
                i2b i2bVar = (i2b) obj;
                if ((i2bVar.P1 == null || !(i2bVar.m1.e.get(i) instanceof Integer)) && i != i2bVar.m1.h) {
                    return 1;
                }
                return i2bVar.m1.d;
            case 23:
                ddf ddfVar = (ddf) obj;
                d89 adapter2 = ddfVar.n.getAdapter();
                cdf cdfVar = ddfVar.s;
                if (adapter2 == cdfVar) {
                    if ((cdfVar.d.get(i) instanceof Integer) || i >= cdfVar.x) {
                        return cdfVar.w;
                    }
                    return 1;
                }
                k2b k2bVar = ddfVar.w;
                SparseArray sparseArray = k2bVar.s;
                if (i == k2bVar.H || !(sparseArray.get(i) == null || (sparseArray.get(i) instanceof dsb))) {
                    return k2bVar.e.G();
                }
                return 1;
            default:
                zef G6 = ((tgf) obj).V1.G(i - 1);
                if (G6 == null || (i8 = G6.v) == -1) {
                    return 3;
                }
                return i8;
        }
    }
}
