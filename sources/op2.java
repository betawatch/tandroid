// default package

import android.widget.FrameLayout;
import java.util.ArrayList;
import org.telegram.messenger.beta.R;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes3.dex */
public final /* synthetic */ class op2 implements ohc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ aq2 b;

    public /* synthetic */ op2(aq2 aq2Var, byte b) {
        this.a = b;
        this.b = aq2Var;
    }

    @Override // ohc
    public final void a(Object obj, Object obj2) {
        boolean z;
        byte b = this.a;
        boolean z2 = true;
        byte b2 = 2;
        int i = 0;
        aq2 aq2Var = this.b;
        switch (b) {
            case 0:
                aq2Var.z0((ArrayList) obj, true);
                break;
            case 1:
                TLRPC.TL_error tL_error = (TLRPC.TL_error) obj2;
                if (tL_error != null) {
                    zo8.u((FrameLayout) aq2Var.b, aq2Var.H0, tL_error, false);
                    break;
                }
                break;
            case 2:
                ArrayList arrayList = (ArrayList) obj;
                TLRPC.TL_error tL_error2 = (TLRPC.TL_error) obj2;
                aq2Var.n1.setLoading(false);
                if (tL_error2 == null) {
                    if (arrayList != null) {
                        aq2Var.G1 = arrayList;
                        if (!arrayList.isEmpty()) {
                            aq2Var.s1.d.g3.O(false);
                            aq2Var.j1.E(2);
                            break;
                        } else {
                            et2.u(null, 2131751862, new p31((FrameLayout) aq2Var.b, aq2Var.H0), R.raw.info, 36);
                            break;
                        }
                    }
                } else {
                    zo8.u((FrameLayout) aq2Var.b, aq2Var.H0, tL_error2, false);
                    break;
                }
                break;
            case 3:
                int i2 = aq2.L1;
                aq2Var.z0((ArrayList) obj, false);
                break;
            case 4:
                ArrayList arrayList2 = (ArrayList) obj;
                int i3 = aq2.L1;
                arrayList2.add(hdc.F(99, Math.min(gl.M(176.0f) + gl.m, (int) (gl.q.y * 0.25f))));
                arrayList2.add(hdc.F(0, gl.M(56.0f)));
                String M0 = ue6.M0(2131751806, null);
                hdc hdcVar = new hdc(39);
                hdcVar.d = 101;
                hdcVar.m = M0;
                hdcVar.A = 0;
                hdcVar.M(aq2Var.m1);
                arrayList2.add(hdcVar);
                arrayList2.add(hdc.C(2, ue6.M0(2131751805, null)));
                iq2 iq2Var = aq2Var.C1;
                if (iq2Var.n && iq2Var.l == 1 && iq2Var.j.size() == 1) {
                    arrayList2.add(hdc.u(3, ue6.M0(2131751861, null)));
                    iq2Var.c(arrayList2);
                    arrayList2.add(hdc.F(5, gl.M(14.33f)));
                } else {
                    int i4 = iq2Var.l;
                    if (i4 > 0) {
                        int i5 = iq2Var.p;
                        String M02 = i4 == i5 ? ue6.M0(2131751852, null) : ue6.G(i4, "CommunityPendingRequestsRow", new Object[0]);
                        String num = i5 > 0 ? Integer.toString(i5) : null;
                        int i6 = mp2.b;
                        hdc L = hdc.L(mp2.class);
                        L.d = 100;
                        L.k = R.drawable.filled_requests_24;
                        L.m = M02;
                        L.o = num;
                        L.C = -66560164762966547L;
                        L.r = true;
                        arrayList2.add(L);
                        arrayList2.add(hdc.F(5, gl.M(14.33f)));
                    }
                }
                e4d v = fg7.s1(aq2Var.a).v(aq2Var.k1);
                ArrayList arrayList3 = (ArrayList) v.e;
                ArrayList arrayList4 = (ArrayList) v.d;
                ArrayList arrayList5 = (ArrayList) v.c;
                ArrayList arrayList6 = (ArrayList) v.b;
                if (arrayList6.isEmpty()) {
                    z = false;
                } else {
                    arrayList2.add(hdc.u(21, ue6.M0(2131751835, null)));
                    int size = arrayList6.size();
                    int i7 = 0;
                    while (i7 < size) {
                        Object obj3 = arrayList6.get(i7);
                        i7++;
                        arrayList2.add(eq2.i((kf7) obj3, aq2Var));
                    }
                    z = true;
                }
                if (!arrayList5.isEmpty()) {
                    if (z) {
                        arrayList2.add(hdc.F(22, gl.M(12.0f)));
                    }
                    arrayList2.add(hdc.u(23, ue6.M0(2131751832, null)));
                    int size2 = arrayList5.size();
                    int i8 = 0;
                    while (i8 < size2) {
                        Object obj4 = arrayList5.get(i8);
                        i8++;
                        arrayList2.add(eq2.i((kf7) obj4, aq2Var));
                    }
                    z = true;
                }
                if (arrayList4.isEmpty()) {
                    z2 = z;
                } else {
                    if (z) {
                        arrayList2.add(hdc.F(24, gl.M(12.0f)));
                    }
                    arrayList2.add(hdc.u(25, ue6.M0(2131751833, null)));
                    int size3 = arrayList4.size();
                    int i9 = 0;
                    while (i9 < size3) {
                        Object obj5 = arrayList4.get(i9);
                        i9++;
                        arrayList2.add(eq2.i((kf7) obj5, aq2Var));
                    }
                }
                if (!arrayList3.isEmpty()) {
                    if (z2) {
                        arrayList2.add(hdc.F(26, gl.M(12.0f)));
                    }
                    arrayList2.add(hdc.u(27, ue6.M0(2131751830, null)));
                    int size4 = arrayList3.size();
                    while (i < size4) {
                        Object obj6 = arrayList3.get(i);
                        i++;
                        arrayList2.add(eq2.i((kf7) obj6, aq2Var));
                    }
                    break;
                }
                break;
            default:
                ArrayList arrayList7 = (ArrayList) obj;
                int i10 = aq2.L1;
                iq2 iq2Var2 = aq2Var.C1;
                arrayList7.add(hdc.F(99, (int) (gl.q.y * 0.35f)));
                arrayList7.add(hdc.F(0, gl.M(48.0f)));
                if (ae2.w(2, aq2Var.l1)) {
                    arrayList7.add(hdc.C(1, gl.E2(gl.O2(ue6.M0(2131751851, null), -1, 0, new qp2(aq2Var, b2), null), true)));
                } else {
                    arrayList7.add(hdc.C(1, ue6.M0(2131751850, null)));
                }
                arrayList7.add(hdc.j(2, aq2Var.B1));
                arrayList7.add(hdc.u(3, ue6.G(iq2Var2.l, "CommunityPendingRequestsSuggestedHeader", new Object[0])));
                iq2Var2.c(arrayList7);
                break;
        }
    }
}
