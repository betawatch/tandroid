// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes3.dex */
public final /* synthetic */ class p78 implements te, y51 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ f98 b;

    public /* synthetic */ p78(f98 f98Var, byte b) {
        this.a = b;
        this.b = f98Var;
    }

    @Override // y51
    public final void i(int i) {
        if (i == 0) {
            this.b.D0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [x8d] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v8, types: [hg7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, nmc] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // te
    public final void r(bf bfVar, int i) {
        nlb nlbVar;
        ?? r8;
        ?? r14;
        i0d i0dVar;
        byte b = this.a;
        f98 f98Var = this.b;
        switch (b) {
            case 0:
                e98 e98Var = f98Var.s1;
                nlb nlbVar2 = null;
                if (e98Var.f && (i0dVar = e98Var.a) != null && (kdi.a(i0dVar) instanceof hfc)) {
                    j0c j0cVar = ((hfc) kdi.a(e98Var.a)).call;
                    gb6 gb6Var = gb6.Q;
                    if (gb6Var != null && gb6Var.i(j0cVar)) {
                        gb6.Q.h();
                        if (gb6.Q != null) {
                            gb6.Q = null;
                            jq7.f(f98Var.g2).k(jq7.H2, Long.valueOf(gb6.Q.j()));
                        }
                    }
                }
                i0d i0dVar2 = e98Var.a;
                if (i0dVar2 instanceof z2b) {
                    a3b a3bVar = ((z2b) i0dVar2).a;
                    fec a = kdi.a(i0dVar2);
                    a3bVar.getClass();
                    a3bVar.F(new ArrayList(Arrays.asList(a)));
                } else if (i0dVar2 != null) {
                    f98 f98Var2 = e98Var.k;
                    o3b o3bVar = f98Var2.w1;
                    long j = f98Var2.f1;
                    xj6 xj6Var = o3bVar.i;
                    int i2 = o3bVar.a;
                    if (!(i0dVar2 instanceof l0d)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                nlb nlbVar3 = nlbVar2;
                                nlbVar = nlbVar3;
                                r8 = (nmc) xj6Var.f(j);
                                r14 = nlbVar3;
                            } else if (j >= 0) {
                                x8d c2 = rd7.w1(i2).c2(j);
                                if (c2 != null) {
                                    r14 = c2;
                                    r8 = c2.stories;
                                    nlbVar = nlbVar2;
                                } else {
                                    nlbVar = nlbVar2;
                                    r14 = c2;
                                    r8 = nlbVar;
                                }
                            } else {
                                nlb P0 = rd7.w1(i2).P0(-j);
                                if (P0 != null) {
                                    nlbVar = P0;
                                    r8 = P0.stories;
                                    r14 = nlbVar2;
                                } else {
                                    nlb nlbVar4 = nlbVar2;
                                    nlbVar = P0;
                                    r8 = nlbVar4;
                                    r14 = nlbVar4;
                                }
                            }
                            if (r8 != 0) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < r8.stories.size()) {
                                        if (r8.stories.get(i4).id == i0dVar2.id) {
                                            r8.stories.remove(i4);
                                            if (r8.stories.size() == 0) {
                                                if (!o3bVar.L(j)) {
                                                    xj6Var.l(j);
                                                    o3bVar.g.remove(r8);
                                                    o3bVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    w8d b2 = rd7.w1(i2).b2(Long.valueOf(j));
                                                    if (b2 != null) {
                                                        b2.stories_unavailable = true;
                                                    }
                                                } else {
                                                    jlb O0 = rd7.w1(i2).O0(Long.valueOf(-j));
                                                    if (O0 != null) {
                                                        O0.stories_unavailable = true;
                                                    }
                                                }
                                            }
                                        } else {
                                            i4++;
                                        }
                                    }
                                }
                            }
                            if (nlbVar != null) {
                                hg7.c0(i2).U1(nlbVar, false);
                            }
                            if (r14 != 0) {
                                hg7.c0(i2).r2(r14, false);
                            }
                            i3++;
                            nlbVar2 = null;
                        }
                        jme jmeVar = new jme();
                        jmeVar.peer = rd7.w1(i2).n1(j);
                        jmeVar.id.add(Integer.valueOf(i0dVar2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(jmeVar, new t2b(o3bVar, (byte) 3));
                        z3b z3bVar = o3bVar.k;
                        z3bVar.b.a.b(new x3b(z3bVar, j, i0dVar2.id, (byte) 0));
                        jq7.f(i2).k(jq7.E5, new Object[0]);
                        rd7.w1(i2).B();
                        o3bVar.n0(j, Arrays.asList(i0dVar2));
                    }
                } else {
                    n3b n3bVar = e98Var.b;
                    if (n3bVar != null) {
                        n3bVar.a();
                    }
                }
                f98Var.b1();
                if (!f98Var.o1 || f98Var.e1 != 0) {
                    int i5 = f98Var.n1;
                    int i6 = f98Var.e1;
                    if (i5 >= i6) {
                        f98Var.n1 = i6 - 1;
                    } else if (i5 < 0) {
                        f98Var.n1 = 0;
                    }
                    f98Var.W0(false);
                    v9b v9bVar = f98Var.n0;
                    if (v9bVar != null) {
                        v9bVar.n();
                        break;
                    }
                } else {
                    ((n9b) f98Var.u1).j();
                    break;
                }
                break;
            default:
                d88 d88Var = f98Var.F1;
                if (d88Var != null) {
                    d88Var.H();
                    break;
                }
                break;
        }
    }
}
