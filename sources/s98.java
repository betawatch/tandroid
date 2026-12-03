// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes3.dex */
public final /* synthetic */ class s98 implements nd, v51 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ob8 b;

    public /* synthetic */ s98(ob8 ob8Var, byte b) {
        this.a = b;
        this.b = ob8Var;
    }

    @Override // v51
    public final void h(int i) {
        if (i == 0) {
            this.b.L0();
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
    /* JADX WARN: Type inference failed for: r5v8, types: [pj7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, org.telegram.tgnet.tl.TL_stories$PeerStories] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // nd
    public final void n(qd qdVar, int i) {
        TLRPC.ChatFull chatFull;
        ?? r8;
        ?? r14;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        ob8 ob8Var = this.b;
        switch (b) {
            case 0:
                nb8 nb8Var = ob8Var.I1;
                TLRPC.ChatFull chatFull2 = null;
                if (nb8Var.f && (storyItem = nb8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        yd6 yd6Var = yd6.N;
                        if (yd6Var != null && yd6Var.i(inputGroupCall)) {
                            yd6.N.h();
                            if (yd6.N != null) {
                                yd6.N = null;
                                es7.f(ob8Var.w2).k(es7.F2, Long.valueOf(yd6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = nb8Var.a;
                if (storyItem2 instanceof jbb) {
                    kbb kbbVar = ((jbb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    kbbVar.getClass();
                    kbbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    ob8 ob8Var2 = nb8Var.k;
                    xbb xbbVar = ob8Var2.M1;
                    long j = ob8Var2.v1;
                    bm6 bm6Var = xbbVar.i;
                    int i2 = xbbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                r8 = (TL_stories.PeerStories) bm6Var.f(j);
                                r14 = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = ah7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = ah7.s1(i2).N0(-j);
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
                                                if (!xbbVar.L(j)) {
                                                    bm6Var.l(j);
                                                    xbbVar.g.remove(r8);
                                                    xbbVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = ah7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = ah7.s1(i2).M0(Long.valueOf(-j));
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
                                pj7.a0(i2).Q1(chatFull, false);
                            }
                            if (r14 != 0) {
                                pj7.a0(i2).m2(r14, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = ah7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new bbb(xbbVar, (byte) 3));
                        icb icbVar = xbbVar.k;
                        icbVar.b.a.b(new gcb(icbVar, j, storyItem2.id, (byte) 0));
                        es7.f(i2).k(es7.y5, new Object[0]);
                        ah7.s1(i2).B();
                        xbbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    wbb wbbVar = nb8Var.b;
                    if (wbbVar != null) {
                        wbbVar.a();
                    }
                }
                ob8Var.j1();
                if (!ob8Var.E1 || ob8Var.u1 != 0) {
                    int i5 = ob8Var.D1;
                    int i6 = ob8Var.u1;
                    if (i5 >= i6) {
                        ob8Var.D1 = i6 - 1;
                    } else if (i5 < 0) {
                        ob8Var.D1 = 0;
                    }
                    ob8Var.e1(false);
                    hib hibVar = ob8Var.D0;
                    if (hibVar != null) {
                        hibVar.m();
                        break;
                    }
                } else {
                    ((yhb) ob8Var.K1).j();
                    break;
                }
                break;
            default:
                ga8 ga8Var = ob8Var.V1;
                if (ga8Var != null) {
                    ga8Var.H();
                    break;
                }
                break;
        }
    }
}
