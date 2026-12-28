// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class gd8 implements re, p61 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ bf8 b;

    public /* synthetic */ gd8(bf8 bf8Var, byte b) {
        this.a = b;
        this.b = bf8Var;
    }

    @Override // p61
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
    /* JADX WARN: Type inference failed for: r14v7, types: [rzc] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v8, types: [xl7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, nic] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // re
    public final void u(ze zeVar, int i) {
        vub vubVar;
        ?? r8;
        ?? r14;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        bf8 bf8Var = this.b;
        switch (b) {
            case 0:
                af8 af8Var = bf8Var.s1;
                vub vubVar2 = null;
                if (af8Var.f && (storyItem = af8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        h4c h4cVar = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        sg6 sg6Var = sg6.Q;
                        if (sg6Var != null && sg6Var.i(h4cVar)) {
                            sg6.Q.h();
                            if (sg6.Q != null) {
                                sg6.Q = null;
                                yv7.f(bf8Var.g2).k(yv7.H2, Long.valueOf(sg6.Q.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = af8Var.a;
                if (storyItem2 instanceof odb) {
                    qdb qdbVar = ((odb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    qdbVar.getClass();
                    qdbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    bf8 bf8Var2 = af8Var.k;
                    deb debVar = bf8Var2.w1;
                    long j = bf8Var2.f1;
                    xo6 xo6Var = debVar.i;
                    int i2 = debVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                vub vubVar3 = vubVar2;
                                vubVar = vubVar3;
                                r8 = (nic) xo6Var.f(j);
                                r14 = vubVar3;
                            } else if (j >= 0) {
                                rzc c2 = gj7.w1(i2).c2(j);
                                if (c2 != null) {
                                    r14 = c2;
                                    r8 = c2.stories;
                                    vubVar = vubVar2;
                                } else {
                                    vubVar = vubVar2;
                                    r14 = c2;
                                    r8 = vubVar;
                                }
                            } else {
                                vub P0 = gj7.w1(i2).P0(-j);
                                if (P0 != null) {
                                    vubVar = P0;
                                    r8 = P0.stories;
                                    r14 = vubVar2;
                                } else {
                                    vub vubVar4 = vubVar2;
                                    vubVar = P0;
                                    r8 = vubVar4;
                                    r14 = vubVar4;
                                }
                            }
                            if (r8 != 0) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < r8.stories.size()) {
                                        if (r8.stories.get(i4).id == storyItem2.id) {
                                            r8.stories.remove(i4);
                                            if (r8.stories.size() == 0) {
                                                if (!debVar.L(j)) {
                                                    xo6Var.l(j);
                                                    debVar.g.remove(r8);
                                                    debVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    qzc b2 = gj7.w1(i2).b2(Long.valueOf(j));
                                                    if (b2 != null) {
                                                        b2.stories_unavailable = true;
                                                    }
                                                } else {
                                                    tub O0 = gj7.w1(i2).O0(Long.valueOf(-j));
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
                            if (vubVar != null) {
                                xl7.b0(i2).T1(vubVar, false);
                            }
                            if (r14 != 0) {
                                xl7.b0(i2).q2(r14, false);
                            }
                            i3++;
                            vubVar2 = null;
                        }
                        dae daeVar = new dae();
                        daeVar.peer = gj7.w1(i2).n1(j);
                        daeVar.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(daeVar, new hdb(debVar, (byte) 3));
                        peb pebVar = debVar.k;
                        pebVar.b.a.b(new meb(pebVar, j, storyItem2.id, (byte) 0));
                        yv7.f(i2).k(yv7.E5, new Object[0]);
                        gj7.w1(i2).B();
                        debVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    ceb cebVar = af8Var.b;
                    if (cebVar != null) {
                        cebVar.a();
                    }
                }
                bf8Var.b1();
                if (!bf8Var.o1 || bf8Var.e1 != 0) {
                    int i5 = bf8Var.n1;
                    int i6 = bf8Var.e1;
                    if (i5 >= i6) {
                        bf8Var.n1 = i6 - 1;
                    } else if (i5 < 0) {
                        bf8Var.n1 = 0;
                    }
                    bf8Var.W0(false);
                    qkb qkbVar = bf8Var.n0;
                    if (qkbVar != null) {
                        qkbVar.n();
                        break;
                    }
                } else {
                    ((hkb) bf8Var.u1).j();
                    break;
                }
                break;
            default:
                vd8 vd8Var = bf8Var.F1;
                if (vd8Var != null) {
                    vd8Var.I();
                    break;
                }
                break;
        }
    }
}
