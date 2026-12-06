// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes3.dex */
public final /* synthetic */ class ib8 implements td, a61 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dd8 b;

    public /* synthetic */ ib8(dd8 dd8Var, byte b) {
        this.a = b;
        this.b = dd8Var;
    }

    @Override // a61
    public final void c(int i) {
        if (i == 0) {
            this.b.D0();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r14v10 */
    /* JADX WARN: Type inference failed for: r14v3 */
    /* JADX WARN: Type inference failed for: r14v4 */
    /* JADX WARN: Type inference failed for: r14v6 */
    /* JADX WARN: Type inference failed for: r14v7, types: [org.telegram.tgnet.TLRPC$UserFull] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v8, types: [gk7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, org.telegram.tgnet.tl.TL_stories$PeerStories] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // td
    public final void r(wd wdVar, int i) {
        TLRPC.ChatFull chatFull;
        ?? r8;
        ?? r14;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        dd8 dd8Var = this.b;
        switch (b) {
            case 0:
                cd8 cd8Var = dd8Var.o1;
                TLRPC.ChatFull chatFull2 = null;
                if (cd8Var.f && (storyItem = cd8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        ne6 ne6Var = ne6.N;
                        if (ne6Var != null && ne6Var.i(inputGroupCall)) {
                            ne6.N.h();
                            if (ne6.N != null) {
                                ne6.N = null;
                                yt7.f(dd8Var.c2).k(yt7.H2, Long.valueOf(ne6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = cd8Var.a;
                if (storyItem2 instanceof hdb) {
                    idb idbVar = ((hdb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    idbVar.getClass();
                    idbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    dd8 dd8Var2 = cd8Var.k;
                    vdb vdbVar = dd8Var2.s1;
                    long j = dd8Var2.b1;
                    qm6 qm6Var = vdbVar.i;
                    int i2 = vdbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                r8 = (TL_stories.PeerStories) qm6Var.f(j);
                                r14 = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = qh7.s1(i2).Y1(j);
                                if (Y1 != null) {
                                    r14 = Y1;
                                    r8 = Y1.stories;
                                    chatFull = chatFull2;
                                } else {
                                    chatFull = chatFull2;
                                    r14 = Y1;
                                    r8 = chatFull;
                                }
                            } else {
                                TLRPC.ChatFull N0 = qh7.s1(i2).N0(-j);
                                if (N0 != null) {
                                    chatFull = N0;
                                    r8 = N0.stories;
                                    r14 = chatFull2;
                                } else {
                                    TLRPC.ChatFull chatFull4 = chatFull2;
                                    chatFull = N0;
                                    r8 = chatFull4;
                                    r14 = chatFull4;
                                }
                            }
                            if (r8 != 0) {
                                int i4 = 0;
                                while (true) {
                                    if (i4 < r8.stories.size()) {
                                        if (r8.stories.get(i4).id == storyItem2.id) {
                                            r8.stories.remove(i4);
                                            if (r8.stories.size() == 0) {
                                                if (!vdbVar.L(j)) {
                                                    qm6Var.l(j);
                                                    vdbVar.g.remove(r8);
                                                    vdbVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = qh7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = qh7.s1(i2).M0(Long.valueOf(-j));
                                                    if (M0 != null) {
                                                        M0.stories_unavailable = true;
                                                    }
                                                }
                                            }
                                        } else {
                                            i4++;
                                        }
                                    }
                                }
                            }
                            if (chatFull != null) {
                                gk7.a0(i2).Q1(chatFull, false);
                            }
                            if (r14 != 0) {
                                gk7.a0(i2).m2(r14, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = qh7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new zcb(vdbVar, (byte) 3));
                        heb hebVar = vdbVar.k;
                        hebVar.b.a.b(new eeb(hebVar, j, storyItem2.id, (byte) 0));
                        yt7.f(i2).k(yt7.A5, new Object[0]);
                        qh7.s1(i2).B();
                        vdbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    udb udbVar = cd8Var.b;
                    if (udbVar != null) {
                        udbVar.a();
                    }
                }
                dd8Var.b1();
                if (!dd8Var.k1 || dd8Var.a1 != 0) {
                    int i5 = dd8Var.j1;
                    int i6 = dd8Var.a1;
                    if (i5 >= i6) {
                        dd8Var.j1 = i6 - 1;
                    } else if (i5 < 0) {
                        dd8Var.j1 = 0;
                    }
                    dd8Var.W0(false);
                    dkb dkbVar = dd8Var.j0;
                    if (dkbVar != null) {
                        dkbVar.m();
                        break;
                    }
                } else {
                    ((ujb) dd8Var.q1).j();
                    break;
                }
                break;
            default:
                wb8 wb8Var = dd8Var.B1;
                if (wb8Var != null) {
                    wb8Var.G();
                    break;
                }
                break;
        }
    }
}
