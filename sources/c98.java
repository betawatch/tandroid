// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-f62e236920763c998eb624a0ee24bec0d616b5d14d253ce5ce80e1d3a8d76c43 */
/* loaded from: classes3.dex */
public final /* synthetic */ class c98 implements ed, i51 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ya8 b;

    public /* synthetic */ c98(ya8 ya8Var, byte b) {
        this.a = b;
        this.b = ya8Var;
    }

    @Override // i51
    public final void h(int i) {
        if (i == 0) {
            this.b.J0();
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
    /* JADX WARN: Type inference failed for: r5v8, types: [vi7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, org.telegram.tgnet.tl.TL_stories$PeerStories] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // ed
    public final void r(hd hdVar, int i) {
        TLRPC.ChatFull chatFull;
        ?? r8;
        ?? r14;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        ya8 ya8Var = this.b;
        switch (b) {
            case 0:
                xa8 xa8Var = ya8Var.E1;
                TLRPC.ChatFull chatFull2 = null;
                if (xa8Var.f && (storyItem = xa8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        cd6 cd6Var = cd6.N;
                        if (cd6Var != null && cd6Var.i(inputGroupCall)) {
                            cd6.N.h();
                            if (cd6.N != null) {
                                cd6.N = null;
                                or7.f(ya8Var.s2).k(or7.F2, Long.valueOf(cd6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = xa8Var.a;
                if (storyItem2 instanceof qab) {
                    rab rabVar = ((qab) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    rabVar.getClass();
                    rabVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    ya8 ya8Var2 = xa8Var.k;
                    ebb ebbVar = ya8Var2.I1;
                    long j = ya8Var2.r1;
                    fl6 fl6Var = ebbVar.i;
                    int i2 = ebbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                r8 = (TL_stories.PeerStories) fl6Var.f(j);
                                r14 = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = fg7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = fg7.s1(i2).N0(-j);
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
                                                if (!ebbVar.L(j)) {
                                                    fl6Var.l(j);
                                                    ebbVar.g.remove(r8);
                                                    ebbVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = fg7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = fg7.s1(i2).M0(Long.valueOf(-j));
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
                                vi7.a0(i2).P1(chatFull, false);
                            }
                            if (r14 != 0) {
                                vi7.a0(i2).l2(r14, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = fg7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new iab(ebbVar, (byte) 3));
                        qbb qbbVar = ebbVar.k;
                        qbbVar.b.a.c(new nbb(qbbVar, j, storyItem2.id, (byte) 0));
                        or7.f(i2).k(or7.y5, new Object[0]);
                        fg7.s1(i2).B();
                        ebbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    dbb dbbVar = xa8Var.b;
                    if (dbbVar != null) {
                        dbbVar.a();
                    }
                }
                ya8Var.h1();
                if (!ya8Var.A1 || ya8Var.q1 != 0) {
                    int i5 = ya8Var.z1;
                    int i6 = ya8Var.q1;
                    if (i5 >= i6) {
                        ya8Var.z1 = i6 - 1;
                    } else if (i5 < 0) {
                        ya8Var.z1 = 0;
                    }
                    ya8Var.c1(false);
                    ohb ohbVar = ya8Var.z0;
                    if (ohbVar != null) {
                        ohbVar.m();
                        break;
                    }
                } else {
                    ((fhb) ya8Var.G1).j();
                    break;
                }
                break;
            default:
                q98 q98Var = ya8Var.R1;
                if (q98Var != null) {
                    q98Var.H();
                    break;
                }
                break;
        }
    }
}
