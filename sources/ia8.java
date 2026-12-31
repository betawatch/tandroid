// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes3.dex */
public final /* synthetic */ class ia8 implements te, e61 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xb8 b;

    public /* synthetic */ ia8(xb8 xb8Var, byte b) {
        this.a = b;
        this.b = xb8Var;
    }

    @Override // e61
    public final void h(int i) {
        if (i == 0) {
            this.b.D0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [t8d] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v8, types: [wi7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, qnc] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // te
    public final void q(bf bfVar, int i) {
        lqb lqbVar;
        ?? r8;
        ?? r14;
        e0d e0dVar;
        byte b = this.a;
        xb8 xb8Var = this.b;
        switch (b) {
            case 0:
                wb8 wb8Var = xb8Var.s1;
                lqb lqbVar2 = null;
                if (wb8Var.f && (e0dVar = wb8Var.a) != null) {
                    mfc mfcVar = e0dVar.media;
                    if (mfcVar instanceof ngc) {
                        c2c c2cVar = ((ngc) mfcVar).call;
                        id6 id6Var = id6.Q;
                        if (id6Var != null && id6Var.i(c2cVar)) {
                            id6.Q.h();
                            if (id6.Q != null) {
                                id6.Q = null;
                                ws7.f(xb8Var.g2).k(ws7.H2, Long.valueOf(id6.Q.j()));
                            }
                        }
                    }
                }
                e0d e0dVar2 = wb8Var.a;
                if (e0dVar2 instanceof e8b) {
                    f8b f8bVar = ((e8b) e0dVar2).a;
                    mfc mfcVar2 = e0dVar2.media;
                    f8bVar.getClass();
                    f8bVar.F(new ArrayList(Arrays.asList(mfcVar2)));
                } else if (e0dVar2 != null) {
                    xb8 xb8Var2 = wb8Var.k;
                    t8b t8bVar = xb8Var2.w1;
                    long j = xb8Var2.f1;
                    bm6 bm6Var = t8bVar.i;
                    int i2 = t8bVar.a;
                    if (!(e0dVar2 instanceof g0d)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                lqb lqbVar3 = lqbVar2;
                                lqbVar = lqbVar3;
                                r8 = (qnc) bm6Var.f(j);
                                r14 = lqbVar3;
                            } else if (j >= 0) {
                                t8d c2 = gg7.w1(i2).c2(j);
                                if (c2 != null) {
                                    r14 = c2;
                                    r8 = c2.stories;
                                    lqbVar = lqbVar2;
                                } else {
                                    lqbVar = lqbVar2;
                                    r14 = c2;
                                    r8 = lqbVar;
                                }
                            } else {
                                lqb P0 = gg7.w1(i2).P0(-j);
                                if (P0 != null) {
                                    lqbVar = P0;
                                    r8 = P0.stories;
                                    r14 = lqbVar2;
                                } else {
                                    lqb lqbVar4 = lqbVar2;
                                    lqbVar = P0;
                                    r8 = lqbVar4;
                                    r14 = lqbVar4;
                                }
                            }
                            if (r8 != 0) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < r8.stories.size()) {
                                        if (r8.stories.get(i4).id == e0dVar2.id) {
                                            r8.stories.remove(i4);
                                            if (r8.stories.size() == 0) {
                                                if (!t8bVar.L(j)) {
                                                    bm6Var.l(j);
                                                    t8bVar.g.remove(r8);
                                                    t8bVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    s8d b2 = gg7.w1(i2).b2(Long.valueOf(j));
                                                    if (b2 != null) {
                                                        b2.stories_unavailable = true;
                                                    }
                                                } else {
                                                    iqb O0 = gg7.w1(i2).O0(Long.valueOf(-j));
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
                            if (lqbVar != null) {
                                wi7.c0(i2).U1(lqbVar, false);
                            }
                            if (r14 != 0) {
                                wi7.c0(i2).r2(r14, false);
                            }
                            i3++;
                            lqbVar2 = null;
                        }
                        bme bmeVar = new bme();
                        bmeVar.peer = gg7.w1(i2).n1(j);
                        bmeVar.id.add(Integer.valueOf(e0dVar2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(bmeVar, new y7b(t8bVar, (byte) 3));
                        e9b e9bVar = t8bVar.k;
                        e9bVar.b.a.b(new c9b(e9bVar, j, e0dVar2.id, (byte) 0));
                        ws7.f(i2).k(ws7.E5, new Object[0]);
                        gg7.w1(i2).B();
                        t8bVar.n0(j, Arrays.asList(e0dVar2));
                    }
                } else {
                    s8b s8bVar = wb8Var.b;
                    if (s8bVar != null) {
                        s8bVar.a();
                    }
                }
                xb8Var.b1();
                if (!xb8Var.o1 || xb8Var.e1 != 0) {
                    int i5 = xb8Var.n1;
                    int i6 = xb8Var.e1;
                    if (i5 >= i6) {
                        xb8Var.n1 = i6 - 1;
                    } else if (i5 < 0) {
                        xb8Var.n1 = 0;
                    }
                    xb8Var.W0(false);
                    efb efbVar = xb8Var.n0;
                    if (efbVar != null) {
                        efbVar.m();
                        break;
                    }
                } else {
                    ((web) xb8Var.u1).j();
                    break;
                }
                break;
            default:
                wa8 wa8Var = xb8Var.F1;
                if (wa8Var != null) {
                    wa8Var.H();
                    break;
                }
                break;
        }
    }
}
