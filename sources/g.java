// default package

import java.util.ArrayList;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements ubf {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1 b;

    public /* synthetic */ g(a1 a1Var, byte b) {
        this.a = b;
        this.b = a1Var;
    }

    @Override // ubf
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        a1 a1Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                srb srbVar = (srb) obj;
                z0 z0Var = a1Var.t2;
                an5 an5Var = a1Var.x2;
                if (an5Var != null) {
                    an5Var.f(true);
                }
                if (!(srbVar instanceof t0)) {
                    if (srbVar != null) {
                        if (z0Var.getSelectedTone() != srbVar) {
                            z0Var.d(srbVar, true);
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
                            if (a1Var.d1() && od.b(a1Var.a, a1Var.f2) != null) {
                                od.e(a1Var.a, a1Var.f2, null);
                                hx1 hx1Var = a1Var.S2;
                                if (hx1Var != null) {
                                    hx1Var.run();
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
                            if (arrayList.get(i) instanceof urb) {
                                i2++;
                            }
                            i++;
                        }
                        int i3 = i2 + 1;
                        boolean p = t9f.h(a1Var.a).p();
                        int i4 = a1Var.a;
                        if (i3 <= (p ? mk7.w1(i4).r4.l0.f() : mk7.w1(i4).r4.k0.f())) {
                            r0 r0Var = new r0(a1Var.getContext(), a1Var.K0);
                            r0Var.e2 = new g(a1Var, b2);
                            r0Var.show();
                            break;
                        } else {
                            a1.n1(new v41(a1Var.C2, a1Var.K0), a1Var.a);
                            break;
                        }
                    }
                } else {
                    z0Var.d(srbVar, true);
                    a1Var.P2.O(true);
                    nm.i3(new a(a1Var, (byte) 3), 150L);
                    break;
                }
                break;
            case 1:
                srb srbVar2 = (srb) obj;
                a1Var.q2.b.add(0, srbVar2);
                a1Var.r1();
                new v41(a1Var.C2, a1Var.K0).p(srbVar2.emoji_id, fj6.a0(null, null, 2131754953, srbVar2.title), fj6.M0(2131754954, null)).j();
                break;
            case 2:
                srb srbVar3 = (srb) obj;
                if (srbVar3 instanceof urb) {
                    rd rdVar = a1Var.q2;
                    urb urbVar = (urb) srbVar3;
                    ArrayList arrayList2 = rdVar.b;
                    while (true) {
                        if (i < arrayList2.size()) {
                            if ((arrayList2.get(i) instanceof urb) && ((urb) arrayList2.get(i)).id == urbVar.id) {
                                arrayList2.set(i, urbVar);
                                rdVar.c();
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
                    an5 an5Var2 = a1Var.x2;
                    if (an5Var2 != null) {
                        an5Var2.f(true);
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
