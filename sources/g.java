// default package

import java.util.ArrayList;
import org.telegram.tgnet.tl.TL_aicompose;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class g implements cxc {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1 b;

    public /* synthetic */ g(a1 a1Var, byte b) {
        this.a = b;
        this.b = a1Var;
    }

    @Override // cxc
    public final void a(Object obj) {
        byte b = this.a;
        int i = 0;
        a1 a1Var = this.b;
        byte b2 = 1;
        switch (b) {
            case 0:
                TL_aicompose.AiComposeTone aiComposeTone = (TL_aicompose.AiComposeTone) obj;
                z0 z0Var = a1Var.t2;
                ss5 ss5Var = a1Var.x2;
                if (ss5Var != null) {
                    ss5Var.f(true);
                }
                if (!(aiComposeTone instanceof t0)) {
                    if (aiComposeTone != null) {
                        if (z0Var.getSelectedTone() != aiComposeTone) {
                            z0Var.d(aiComposeTone, true);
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
                            if (a1Var.d1() && sd.b(a1Var.a, a1Var.f2) != null) {
                                sd.e(a1Var.a, a1Var.f2, null);
                                gz1 gz1Var = a1Var.S2;
                                if (gz1Var != null) {
                                    gz1Var.run();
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
                            if (arrayList.get(i) instanceof TL_aicompose.TL_aiComposeTone) {
                                i2++;
                            }
                            i++;
                        }
                        int i3 = i2 + 1;
                        boolean p = yuc.h(a1Var.a).p();
                        int i4 = a1Var.a;
                        if (i3 <= (p ? cq7.w1(i4).r4.l0.f() : cq7.w1(i4).r4.k0.f())) {
                            r0 r0Var = new r0(a1Var.getContext(), a1Var.K0);
                            r0Var.e2 = new g(a1Var, b2);
                            r0Var.show();
                            break;
                        } else {
                            a1.n1(new b61(a1Var.C2, a1Var.K0), a1Var.a);
                            break;
                        }
                    }
                } else {
                    z0Var.d(aiComposeTone, true);
                    a1Var.P2.O(true);
                    cn.h3(new a(a1Var, (byte) 3), 150L);
                    break;
                }
                break;
            case 1:
                TL_aicompose.AiComposeTone aiComposeTone2 = (TL_aicompose.AiComposeTone) obj;
                a1Var.q2.b.add(0, aiComposeTone2);
                a1Var.r1();
                new b61(a1Var.C2, a1Var.K0).p(aiComposeTone2.emoji_id, uo6.a0(null, null, 2131754953, aiComposeTone2.title), uo6.M0(2131754954, null)).j();
                break;
            case 2:
                TL_aicompose.AiComposeTone aiComposeTone3 = (TL_aicompose.AiComposeTone) obj;
                if (aiComposeTone3 instanceof TL_aicompose.TL_aiComposeTone) {
                    vd vdVar = a1Var.q2;
                    TL_aicompose.TL_aiComposeTone tL_aiComposeTone = (TL_aicompose.TL_aiComposeTone) aiComposeTone3;
                    ArrayList arrayList2 = vdVar.b;
                    while (true) {
                        if (i < arrayList2.size()) {
                            if ((arrayList2.get(i) instanceof TL_aicompose.TL_aiComposeTone) && ((TL_aicompose.TL_aiComposeTone) arrayList2.get(i)).id == tL_aiComposeTone.id) {
                                arrayList2.set(i, tL_aiComposeTone);
                                vdVar.c();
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
                    ss5 ss5Var2 = a1Var.x2;
                    if (ss5Var2 != null) {
                        ss5Var2.f(true);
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
