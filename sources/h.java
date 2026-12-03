// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes2.dex */
public final /* synthetic */ class h implements pic {
    public final /* synthetic */ byte a;
    public final /* synthetic */ b1 b;

    public /* synthetic */ h(b1 b1Var, byte b) {
        this.a = b;
        this.b = b1Var;
    }

    @Override // pic
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        b1 b1Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj;
                a1 a1Var = b1Var.q2;
                ek5 ek5Var = b1Var.u2;
                if (ek5Var != null) {
                    ek5Var.f(true);
                }
                if (!(aiComposeTone instanceof u0)) {
                    if (aiComposeTone != null) {
                        if (a1Var.getSelectedTone() != aiComposeTone) {
                            a1Var.d(aiComposeTone, true);
                            b1Var.g1();
                            b1Var.M2.O(true);
                            break;
                        } else {
                            if (b1Var.T2 || b1Var.T1) {
                                b1Var.V0();
                            }
                            a1Var.c(-1, true);
                            b1Var.T1 = false;
                            b1Var.U1 = null;
                            b1Var.V1 = null;
                            b1Var.U2[1] = null;
                            if (b1Var.c1() && mc.b(b1Var.a, b1Var.c2) != null) {
                                mc.e(b1Var.a, b1Var.c2, null);
                                hx1 hx1Var = b1Var.P2;
                                if (hx1Var != null) {
                                    hx1Var.run();
                                }
                            }
                            b1Var.o1(true);
                            b1Var.g1();
                            b1Var.M2.O(true);
                            break;
                        }
                    } else {
                        ArrayList arrayList = b1Var.n2.b;
                        int i2 = 0;
                        while (i < arrayList.size()) {
                            if (arrayList.get(i) instanceof TL_aicompose.TL_aiComposeTone) {
                                i2++;
                            }
                            i++;
                        }
                        int i3 = i2 + 1;
                        boolean p = xgc.h(b1Var.a).p();
                        int i4 = b1Var.a;
                        if (i3 <= (p ? yg7.s1(i4).l4.f0.f() : yg7.s1(i4).l4.e0.f())) {
                            s0 s0Var = new s0(b1Var.getContext(), b1Var.H0);
                            s0Var.b2 = new h(b1Var, b2);
                            s0Var.show();
                            break;
                        } else {
                            b1.m1(new b41(b1Var.z2, b1Var.H0), b1Var.a);
                            break;
                        }
                    }
                } else {
                    a1Var.d(aiComposeTone, true);
                    b1Var.M2.O(true);
                    ol.e3(new a(b1Var, (byte) 3), 150L);
                    break;
                }
                break;
            case 1:
                TL_aicompose.AiComposeTone aiComposeTone2 = (TL_aicompose.AiComposeTone) obj;
                b1Var.n2.b.add(0, aiComposeTone2);
                b1Var.q1();
                new b41(b1Var.z2, b1Var.H0).p(aiComposeTone2.emoji_id, of6.a0(null, null, 2131754953, aiComposeTone2.title), of6.M0(2131754954, null)).j();
                break;
            case 2:
                TL_aicompose.AiComposeTone aiComposeTone3 = (TL_aicompose.AiComposeTone) obj;
                if (aiComposeTone3 instanceof TL_aicompose.TL_aiComposeTone) {
                    qc qcVar = b1Var.n2;
                    TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone3;
                    ArrayList arrayList2 = qcVar.b;
                    while (true) {
                        if (i < arrayList2.size()) {
                            if ((arrayList2.get(i) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList2.get(i)).id == tL_aiComposeTone.id) {
                                arrayList2.set(i, tL_aiComposeTone);
                                qcVar.c();
                            } else {
                                i++;
                            }
                        }
                    }
                }
                b1Var.q1();
                break;
            default:
                int intValue = ((Integer) obj).intValue();
                a1 a1Var2 = b1Var.p2;
                if (a1Var2.getSelectedTab() != intValue) {
                    ek5 ek5Var2 = b1Var.u2;
                    if (ek5Var2 != null) {
                        ek5Var2.f(true);
                    }
                    a1Var2.c(intValue, true);
                    b1Var.g1();
                    b1Var.M2.O(true);
                    break;
                }
                break;
        }
    }
}
