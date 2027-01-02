// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements xjf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1 b;

    public /* synthetic */ g(a1 a1Var, byte b) {
        this.a = b;
        this.b = a1Var;
    }

    @Override // xjf
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        a1 a1Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                afb afbVar = (afb) obj;
                z0 z0Var = a1Var.t2;
                yh5 yh5Var = a1Var.x2;
                if (yh5Var != null) {
                    yh5Var.f(true);
                }
                if (!(afbVar instanceof t0)) {
                    if (afbVar != null) {
                        if (z0Var.getSelectedTone() != afbVar) {
                            z0Var.d(afbVar, true);
                            a1Var.h1();
                            a1Var.P2.O(true);
                            break;
                        } else {
                            if (a1Var.W2 || a1Var.W1) {
                                a1Var.W0();
                            }
                            z0Var.c(-1, true);
                            a1Var.W1 = false;
                            a1Var.X1 = null;
                            a1Var.Y1 = null;
                            a1Var.X2[1] = null;
                            if (a1Var.d1() && qd.b(a1Var.a, a1Var.f2) != null) {
                                qd.e(a1Var.a, a1Var.f2, null);
                                tv1 tv1Var = a1Var.S2;
                                if (tv1Var != null) {
                                    tv1Var.run();
                                }
                            }
                            a1Var.p1(true);
                            a1Var.h1();
                            a1Var.P2.O(true);
                            break;
                        }
                    } else {
                        ArrayList arrayList = a1Var.q2.b;
                        int i2 = 0;
                        while (i < arrayList.size()) {
                            if (arrayList.get(i) instanceof cfb) {
                                i2++;
                            }
                            i++;
                        }
                        int i3 = i2 + 1;
                        boolean p = yhf.h(a1Var.a).p();
                        int i4 = a1Var.a;
                        if (i3 <= (p ? rd7.w1(i4).r4.l0.f() : rd7.w1(i4).r4.k0.f())) {
                            r0 r0Var = new r0(a1Var.getContext(), a1Var.K0);
                            r0Var.e2 = new g(a1Var, b2);
                            r0Var.show();
                            break;
                        } else {
                            a1.n1(new d41(a1Var.C2, a1Var.K0), a1Var.a);
                            break;
                        }
                    }
                } else {
                    z0Var.d(afbVar, true);
                    a1Var.P2.O(true);
                    pm.i3(new a(a1Var, (byte) 3), 150L);
                    break;
                }
                break;
            case 1:
                afb afbVar2 = (afb) obj;
                a1Var.q2.b.add(0, afbVar2);
                a1Var.r1();
                new d41(a1Var.C2, a1Var.K0).p(afbVar2.emoji_id, md6.a0(null, null, 2131754953, afbVar2.title), md6.M0(2131754954, null)).j();
                break;
            case 2:
                afb afbVar3 = (afb) obj;
                if (afbVar3 instanceof cfb) {
                    td tdVar = a1Var.q2;
                    cfb cfbVar = (cfb) afbVar3;
                    ArrayList arrayList2 = tdVar.b;
                    while (true) {
                        if (i < arrayList2.size()) {
                            if ((arrayList2.get(i) instanceof cfb) && ((cfb) arrayList2.get(i)).id == cfbVar.id) {
                                arrayList2.set(i, cfbVar);
                                tdVar.c();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                a1Var.r1();
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                z0 z0Var2 = a1Var.s2;
                if (z0Var2.getSelectedTab() != intValue) {
                    yh5 yh5Var2 = a1Var.x2;
                    if (yh5Var2 != null) {
                        yh5Var2.f(true);
                    }
                    z0Var2.c(intValue, true);
                    a1Var.h1();
                    a1Var.P2.O(true);
                    break;
                }
                break;
        }
    }
}
