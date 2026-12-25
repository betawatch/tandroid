// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class dt2 implements vwc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ot2 b;

    public /* synthetic */ dt2(ot2 ot2Var, byte b) {
        this.a = b;
        this.b = ot2Var;
    }

    @Override // vwc
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        byte b2 = 2;
        int i = 0;
        ot2 ot2Var = this.b;
        switch (b) {
            case 0:
                ot2Var.A0((ArrayList) obj, true);
                break;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    k09.v((FrameLayout) ot2Var.b, ot2Var.K0, tL_error, false);
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                ot2Var.q1.setLoading(false);
                if (tL_error2 == null) {
                    if (arrayList != null) {
                        ot2Var.J1 = arrayList;
                        if (!arrayList.isEmpty()) {
                            ot2Var.v1.d.j3.O(false);
                            ot2Var.m1.E(2);
                            break;
                        } else {
                            yw2.v(null, 2131751828, new b61((FrameLayout) ot2Var.b, ot2Var.K0), R.raw.info, 36);
                            break;
                        }
                    }
                } else {
                    k09.v((FrameLayout) ot2Var.b, ot2Var.K0, tL_error2, false);
                    break;
                }
                break;
            case 3:
                int i2 = ot2.O1;
                ot2Var.A0((ArrayList) obj, false);
                break;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                int i3 = ot2.O1;
                arrayList2.add(yrc.G(99, Math.min(cn.M(176.0f) + cn.m, (int) (cn.q.y * 0.25f))));
                arrayList2.add(yrc.G(0, cn.M(56.0f)));
                String M0 = uo6.M0(2131751772, null);
                yrc yrcVar = new yrc(39);
                yrcVar.d = 101;
                yrcVar.m = M0;
                yrcVar.A = 0;
                yrcVar.N(ot2Var.p1);
                arrayList2.add(yrcVar);
                arrayList2.add(yrc.D(2, uo6.M0(2131751771, null)));
                wt2 wt2Var = ot2Var.F1;
                if (wt2Var.n && wt2Var.l == 1 && wt2Var.j.size() == 1) {
                    arrayList2.add(yrc.u(3, uo6.M0(2131751827, null)));
                    wt2Var.c(arrayList2);
                    arrayList2.add(yrc.G(5, cn.M(14.33f)));
                } else {
                    int i4 = wt2Var.l;
                    if (i4 > 0) {
                        int i5 = wt2Var.p;
                        String M02 = i4 == i5 ? uo6.M0(2131751818, null) : uo6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        String num = i5 > 0 ? Integer.toString(i5) : null;
                        int i6 = bt2.b;
                        yrc M = yrc.M(bt2.class);
                        M.d = 100;
                        M.k = R.drawable.filled_requests_24;
                        M.m = M02;
                        M.o = num;
                        M.C = -66560164762966547L;
                        M.r = true;
                        arrayList2.add(M);
                        arrayList2.add(yrc.G(5, cn.M(14.33f)));
                    }
                }
                qqa v = cq7.w1(ot2Var.a).v(ot2Var.n1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (arrayList6.isEmpty()) {
                    z = false;
                } else {
                    arrayList2.add(yrc.u(21, uo6.M0(2131751801, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(st2.i((hp7) obj3, ot2Var));
                    }
                    z = true;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(yrc.G(22, cn.M(12.0f)));
                    }
                    arrayList2.add(yrc.u(23, uo6.M0(2131751798, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(st2.i((hp7) obj4, ot2Var));
                    }
                    z = true;
                }
                if (arrayList4.isEmpty()) {
                    z2 = z;
                } else {
                    if (z) {
                        arrayList2.add(yrc.G(24, cn.M(12.0f)));
                    }
                    arrayList2.add(yrc.u(25, uo6.M0(2131751799, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(st2.i((hp7) obj5, ot2Var));
                    }
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(yrc.G(26, cn.M(12.0f)));
                    }
                    arrayList2.add(yrc.u(27, uo6.M0(2131751796, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(st2.i((hp7) obj6, ot2Var));
                    }
                    break;
                }
                break;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                int i10 = ot2.O1;
                wt2 wt2Var2 = ot2Var.F1;
                arrayList7.add(yrc.G(99, (int) (cn.q.y * 0.35f)));
                arrayList7.add(yrc.G(0, cn.M(48.0f)));
                if (fh2.w(2, ot2Var.o1)) {
                    arrayList7.add(yrc.D(1, cn.H2(cn.R2(uo6.M0(2131751817, null), -1, 0, new ft2(ot2Var, b2), null), true)));
                } else {
                    arrayList7.add(yrc.D(1, uo6.M0(2131751816, null)));
                }
                arrayList7.add(yrc.j(2, ot2Var.E1));
                arrayList7.add(yrc.u(3, uo6.G(wt2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                wt2Var2.c(arrayList7);
                break;
        }
    }
}
