// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes3.dex */
public final /* synthetic */ class a78 implements fe, w51 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x88 b;

    public /* synthetic */ a78(x88 x88Var, byte b) {
        this.a = b;
        this.b = x88Var;
    }

    @Override // w51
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
    /* JADX WARN: Type inference failed for: r5v8, types: [nh7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, org.telegram.tgnet.tl.TL_stories$PeerStories] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // fe
    public final void v(ie ieVar, int i) {
        TLRPC.ChatFull chatFull;
        ?? r8;
        ?? r14;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        x88 x88Var = this.b;
        switch (b) {
            case 0:
                w88 w88Var = x88Var.E1;
                TLRPC.ChatFull chatFull2 = null;
                if (w88Var.f && (storyItem = w88Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        wb6 wb6Var = wb6.N;
                        if (wb6Var != null && wb6Var.i(inputGroupCall)) {
                            wb6.N.h();
                            if (wb6.N != null) {
                                wb6.N = null;
                                op7.f(x88Var.s2).k(op7.F2, Long.valueOf(wb6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = w88Var.a;
                if (storyItem2 instanceof l8b) {
                    m8b m8bVar = ((l8b) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    m8bVar.getClass();
                    m8bVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    x88 x88Var2 = w88Var.k;
                    z8b z8bVar = x88Var2.I1;
                    long j = x88Var2.r1;
                    zj6 zj6Var = z8bVar.i;
                    int i2 = z8bVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                r8 = (TL_stories.PeerStories) zj6Var.f(j);
                                r14 = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Z1 = ye7.t1(i2).Z1(j);
                                if (Z1 != null) {
                                    r14 = Z1;
                                    r8 = Z1.stories;
                                    chatFull = chatFull2;
                                } else {
                                    chatFull = chatFull2;
                                    r14 = Z1;
                                    r8 = chatFull;
                                }
                            } else {
                                TLRPC.ChatFull O0 = ye7.t1(i2).O0(-j);
                                if (O0 != null) {
                                    chatFull = O0;
                                    r8 = O0.stories;
                                    r14 = chatFull2;
                                } else {
                                    TLRPC.ChatFull chatFull4 = chatFull2;
                                    chatFull = O0;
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
                                                if (!z8bVar.L(j)) {
                                                    zj6Var.l(j);
                                                    z8bVar.g.remove(r8);
                                                    z8bVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User Y1 = ye7.t1(i2).Y1(Long.valueOf(j));
                                                    if (Y1 != null) {
                                                        Y1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat N0 = ye7.t1(i2).N0(Long.valueOf(-j));
                                                    if (N0 != null) {
                                                        N0.stories_unavailable = true;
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
                                nh7.a0(i2).P1(chatFull, false);
                            }
                            if (r14 != 0) {
                                nh7.a0(i2).l2(r14, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = ye7.t1(i2).k1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new d8b(z8bVar, (byte) 3));
                        l9b l9bVar = z8bVar.k;
                        l9bVar.b.a.c(new j9b(l9bVar, j, storyItem2.id, (byte) 0));
                        op7.f(i2).k(op7.y5, new Object[0]);
                        ye7.t1(i2).B();
                        z8bVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    y8b y8bVar = w88Var.b;
                    if (y8bVar != null) {
                        y8bVar.a();
                    }
                }
                x88Var.h1();
                if (!x88Var.A1 || x88Var.q1 != 0) {
                    int i5 = x88Var.z1;
                    int i6 = x88Var.q1;
                    if (i5 >= i6) {
                        x88Var.z1 = i6 - 1;
                    } else if (i5 < 0) {
                        x88Var.z1 = 0;
                    }
                    x88Var.c1(false);
                    lfb lfbVar = x88Var.z0;
                    if (lfbVar != null) {
                        lfbVar.m();
                        break;
                    }
                } else {
                    ((cfb) x88Var.G1).j();
                    break;
                }
                break;
            default:
                p78 p78Var = x88Var.R1;
                if (p78Var != null) {
                    p78Var.G();
                    break;
                }
                break;
        }
    }
}
