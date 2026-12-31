// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class uo2 implements rjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fp2 b;

    public /* synthetic */ uo2(fp2 fp2Var, byte b) {
        this.a = b;
        this.b = fp2Var;
    }

    @Override // rjf
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        byte b2 = 2;
        int i = 0;
        fp2 fp2Var = this.b;
        switch (b) {
            case 0:
                fp2Var.z0((ArrayList) obj, true);
                break;
            case 1:
                jxb jxbVar = (jxb) obj2;
                if (jxbVar != null) {
                    qp8.v((FrameLayout) fp2Var.b, fp2Var.K0, jxbVar, false);
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                jxb jxbVar2 = (jxb) obj2;
                fp2Var.q1.setLoading(false);
                if (jxbVar2 == null) {
                    if (arrayList != null) {
                        fp2Var.J1 = arrayList;
                        if (!arrayList.isEmpty()) {
                            fp2Var.v1.d.j3.O(false);
                            fp2Var.m1.C(2);
                            break;
                        } else {
                            os2.v(null, 2131751828, new j41((FrameLayout) fp2Var.b, fp2Var.K0), R.raw.info, 36);
                            break;
                        }
                    }
                } else {
                    qp8.v((FrameLayout) fp2Var.b, fp2Var.K0, jxbVar2, false);
                    break;
                }
                break;
            case 3:
                int i2 = fp2.O1;
                fp2Var.z0((ArrayList) obj, false);
                break;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                int i3 = fp2.O1;
                arrayList2.add(aff.G(99, Math.min(pm.M(176.0f) + pm.m, (int) (pm.q.y * 0.25f))));
                arrayList2.add(aff.G(0, pm.M(56.0f)));
                String M0 = rf6.M0(2131751772, null);
                aff affVar = new aff(39);
                affVar.d = 101;
                affVar.m = M0;
                affVar.A = 0;
                affVar.N(fp2Var.p1);
                arrayList2.add(affVar);
                arrayList2.add(aff.D(2, rf6.M0(2131751771, null)));
                np2 np2Var = fp2Var.F1;
                if (np2Var.n && np2Var.l == 1 && np2Var.j.size() == 1) {
                    arrayList2.add(aff.u(3, rf6.M0(2131751827, null)));
                    np2Var.c(arrayList2);
                    arrayList2.add(aff.G(5, pm.M(14.33f)));
                } else {
                    int i4 = np2Var.l;
                    if (i4 > 0) {
                        int i5 = np2Var.p;
                        String M02 = i4 == i5 ? rf6.M0(2131751818, null) : rf6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        String num = i5 > 0 ? Integer.toString(i5) : null;
                        int i6 = so2.b;
                        aff M = aff.M(so2.class);
                        M.d = 100;
                        M.k = R.drawable.filled_requests_24;
                        M.m = M02;
                        M.o = num;
                        M.C = -66560164762966547L;
                        M.r = true;
                        arrayList2.add(M);
                        arrayList2.add(aff.G(5, pm.M(14.33f)));
                    }
                }
                sca v = gg7.w1(fp2Var.a).v(fp2Var.n1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (arrayList6.isEmpty()) {
                    z = false;
                } else {
                    arrayList2.add(aff.u(21, rf6.M0(2131751801, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(jp2.i((lf7) obj3, fp2Var));
                    }
                    z = true;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(aff.G(22, pm.M(12.0f)));
                    }
                    arrayList2.add(aff.u(23, rf6.M0(2131751798, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(jp2.i((lf7) obj4, fp2Var));
                    }
                    z = true;
                }
                if (arrayList4.isEmpty()) {
                    z2 = z;
                } else {
                    if (z) {
                        arrayList2.add(aff.G(24, pm.M(12.0f)));
                    }
                    arrayList2.add(aff.u(25, rf6.M0(2131751799, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(jp2.i((lf7) obj5, fp2Var));
                    }
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(aff.G(26, pm.M(12.0f)));
                    }
                    arrayList2.add(aff.u(27, rf6.M0(2131751796, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(jp2.i((lf7) obj6, fp2Var));
                    }
                    break;
                }
                break;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                int i10 = fp2.O1;
                np2 np2Var2 = fp2Var.F1;
                arrayList7.add(aff.G(99, (int) (pm.q.y * 0.35f)));
                arrayList7.add(aff.G(0, pm.M(48.0f)));
                if (gd2.w(2, fp2Var.o1)) {
                    arrayList7.add(aff.D(1, pm.I2(pm.S2(rf6.M0(2131751817, null), -1, 0, new wo2(fp2Var, b2), null), true)));
                } else {
                    arrayList7.add(aff.D(1, rf6.M0(2131751816, null)));
                }
                arrayList7.add(aff.j(2, fp2Var.E1));
                arrayList7.add(aff.u(3, rf6.G(np2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                np2Var2.c(arrayList7);
                break;
        }
    }
}
