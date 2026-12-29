// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes3.dex */
public final /* synthetic */ class jq2 implements nbf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ uq2 b;

    public /* synthetic */ jq2(uq2 uq2Var, byte b) {
        this.a = b;
        this.b = uq2Var;
    }

    @Override // nbf
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        byte b2 = 2;
        int i = 0;
        uq2 uq2Var = this.b;
        switch (b) {
            case 0:
                uq2Var.A0((ArrayList) obj, true);
                break;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    nu8.v((FrameLayout) uq2Var.b, uq2Var.K0, tL_error, false);
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                uq2Var.q1.setLoading(false);
                if (tL_error2 == null) {
                    if (arrayList != null) {
                        uq2Var.J1 = arrayList;
                        if (!arrayList.isEmpty()) {
                            uq2Var.v1.d.j3.O(false);
                            uq2Var.m1.E(2);
                            break;
                        } else {
                            eu2.v(null, 2131751828, new v41((FrameLayout) uq2Var.b, uq2Var.K0), R.raw.info, 36);
                            break;
                        }
                    }
                } else {
                    nu8.v((FrameLayout) uq2Var.b, uq2Var.K0, tL_error2, false);
                    break;
                }
                break;
            case 3:
                int i2 = uq2.O1;
                uq2Var.A0((ArrayList) obj, false);
                break;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                int i3 = uq2.O1;
                arrayList2.add(v6f.G(99, Math.min(nm.M(176.0f) + nm.m, (int) (nm.q.y * 0.25f))));
                arrayList2.add(v6f.G(0, nm.M(56.0f)));
                String M0 = fj6.M0(2131751772, null);
                v6f v6fVar = new v6f(39);
                v6fVar.d = 101;
                v6fVar.m = M0;
                v6fVar.A = 0;
                v6fVar.N(uq2Var.p1);
                arrayList2.add(v6fVar);
                arrayList2.add(v6f.D(2, fj6.M0(2131751771, null)));
                cr2 cr2Var = uq2Var.F1;
                if (cr2Var.n && cr2Var.l == 1 && cr2Var.j.size() == 1) {
                    arrayList2.add(v6f.u(3, fj6.M0(2131751827, null)));
                    cr2Var.c(arrayList2);
                    arrayList2.add(v6f.G(5, nm.M(14.33f)));
                } else {
                    int i4 = cr2Var.l;
                    if (i4 > 0) {
                        int i5 = cr2Var.p;
                        String M02 = i4 == i5 ? fj6.M0(2131751818, null) : fj6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        String num = i5 > 0 ? Integer.toString(i5) : null;
                        int i6 = hq2.b;
                        v6f M = v6f.M(hq2.class);
                        M.d = 100;
                        M.k = R.drawable.filled_requests_24;
                        M.m = M02;
                        M.o = num;
                        M.C = -66560164762966547L;
                        M.r = true;
                        arrayList2.add(M);
                        arrayList2.add(v6f.G(5, nm.M(14.33f)));
                    }
                }
                zia v = mk7.w1(uq2Var.a).v(uq2Var.n1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (arrayList6.isEmpty()) {
                    z = false;
                } else {
                    arrayList2.add(v6f.u(21, fj6.M0(2131751801, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(yq2.i((rj7) obj3, uq2Var));
                    }
                    z = true;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(v6f.G(22, nm.M(12.0f)));
                    }
                    arrayList2.add(v6f.u(23, fj6.M0(2131751798, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(yq2.i((rj7) obj4, uq2Var));
                    }
                    z = true;
                }
                if (arrayList4.isEmpty()) {
                    z2 = z;
                } else {
                    if (z) {
                        arrayList2.add(v6f.G(24, nm.M(12.0f)));
                    }
                    arrayList2.add(v6f.u(25, fj6.M0(2131751799, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(yq2.i((rj7) obj5, uq2Var));
                    }
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(v6f.G(26, nm.M(12.0f)));
                    }
                    arrayList2.add(v6f.u(27, fj6.M0(2131751796, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(yq2.i((rj7) obj6, uq2Var));
                    }
                    break;
                }
                break;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                int i10 = uq2.O1;
                cr2 cr2Var2 = uq2Var.F1;
                arrayList7.add(v6f.G(99, (int) (nm.q.y * 0.35f)));
                arrayList7.add(v6f.G(0, nm.M(48.0f)));
                if (qe2.w(2, uq2Var.o1)) {
                    arrayList7.add(v6f.D(1, nm.I2(nm.S2(fj6.M0(2131751817, null), -1, 0, new lq2(uq2Var, b2), null), true)));
                } else {
                    arrayList7.add(v6f.D(1, fj6.M0(2131751816, null)));
                }
                arrayList7.add(v6f.j(2, uq2Var.E1));
                arrayList7.add(v6f.u(3, fj6.G(cr2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                cr2Var2.c(arrayList7);
                break;
        }
    }
}
