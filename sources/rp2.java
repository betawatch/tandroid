// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class rp2 implements kfc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dq2 b;

    public /* synthetic */ rp2(dq2 dq2Var, byte b) {
        this.a = b;
        this.b = dq2Var;
    }

    @Override // kfc
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        byte b2 = 2;
        int i = 0;
        dq2 dq2Var = this.b;
        switch (b) {
            case 0:
                dq2Var.F0((ArrayList) obj, true);
                break;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    um8.u((FrameLayout) dq2Var.b, dq2Var.J0, tL_error, false);
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                dq2Var.r1.setLoading(false);
                if (tL_error2 == null) {
                    if (arrayList != null) {
                        dq2Var.K1 = arrayList;
                        if (!arrayList.isEmpty()) {
                            dq2Var.w1.d.g3.O(false);
                            dq2Var.n1.F(2);
                            break;
                        } else {
                            ht2.v(null, 2131751838, new d41((FrameLayout) dq2Var.b, dq2Var.J0), R.raw.info, 36);
                            break;
                        }
                    }
                } else {
                    um8.u((FrameLayout) dq2Var.b, dq2Var.J0, tL_error2, false);
                    break;
                }
                break;
            case 3:
                int i2 = dq2.P1;
                dq2Var.F0((ArrayList) obj, false);
                break;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                int i3 = dq2.P1;
                arrayList2.add(ebc.E(99, Math.min(hm.L(176.0f) + hm.m, (int) (hm.q.y * 0.25f))));
                arrayList2.add(ebc.E(0, hm.L(56.0f)));
                String M0 = nd6.M0(2131751782, null);
                ebc ebcVar = new ebc(39);
                ebcVar.d = 101;
                ebcVar.m = M0;
                ebcVar.A = 0;
                ebcVar.L(dq2Var.q1);
                arrayList2.add(ebcVar);
                arrayList2.add(ebc.B(2, nd6.M0(2131751781, null)));
                lq2 lq2Var = dq2Var.G1;
                if (lq2Var.n && lq2Var.l == 1 && lq2Var.j.size() == 1) {
                    arrayList2.add(ebc.t(3, nd6.M0(2131751837, null)));
                    lq2Var.c(arrayList2);
                    arrayList2.add(ebc.E(5, hm.L(14.33f)));
                } else {
                    int i4 = lq2Var.l;
                    if (i4 > 0) {
                        int i5 = lq2Var.p;
                        String M02 = i4 == i5 ? nd6.M0(2131751828, null) : nd6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        String num = i5 > 0 ? Integer.toString(i5) : null;
                        int i6 = pp2.b;
                        ebc K = ebc.K(pp2.class);
                        K.d = 100;
                        K.k = R.drawable.filled_requests_24;
                        K.m = M02;
                        K.o = num;
                        K.C = -66560164762966547L;
                        K.r = true;
                        arrayList2.add(K);
                        arrayList2.add(ebc.E(5, hm.L(14.33f)));
                    }
                }
                t1d v = ye7.t1(dq2Var.a).v(dq2Var.o1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (arrayList6.isEmpty()) {
                    z = false;
                } else {
                    arrayList2.add(ebc.t(21, nd6.M0(2131751811, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(hq2.i((de7) obj3, dq2Var));
                    }
                    z = true;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(ebc.E(22, hm.L(12.0f)));
                    }
                    arrayList2.add(ebc.t(23, nd6.M0(2131751808, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(hq2.i((de7) obj4, dq2Var));
                    }
                    z = true;
                }
                if (arrayList4.isEmpty()) {
                    z2 = z;
                } else {
                    if (z) {
                        arrayList2.add(ebc.E(24, hm.L(12.0f)));
                    }
                    arrayList2.add(ebc.t(25, nd6.M0(2131751809, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(hq2.i((de7) obj5, dq2Var));
                    }
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(ebc.E(26, hm.L(12.0f)));
                    }
                    arrayList2.add(ebc.t(27, nd6.M0(2131751806, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(hq2.i((de7) obj6, dq2Var));
                    }
                    break;
                }
                break;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                int i10 = dq2.P1;
                lq2 lq2Var2 = dq2Var.G1;
                arrayList7.add(ebc.E(99, (int) (hm.q.y * 0.35f)));
                arrayList7.add(ebc.E(0, hm.L(48.0f)));
                if (de2.w(2, dq2Var.p1)) {
                    arrayList7.add(ebc.B(1, hm.D2(hm.N2(nd6.M0(2131751827, null), -1, 0, new tp2(dq2Var, b2), null), true)));
                } else {
                    arrayList7.add(ebc.B(1, nd6.M0(2131751826, null)));
                }
                arrayList7.add(ebc.j(2, dq2Var.F1));
                arrayList7.add(ebc.t(3, nd6.G(lq2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                lq2Var2.c(arrayList7);
                break;
        }
    }
}
