// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r68 implements ed, x41 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ m88 b;

    public /* synthetic */ r68(m88 m88Var, byte b) {
        this.a = b;
        this.b = m88Var;
    }

    @Override // x41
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
    /* JADX WARN: Type inference failed for: r5v8, types: [rg7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, org.telegram.tgnet.tl.TL_stories$PeerStories] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // ed
    public final void w(hd hdVar, int i) {
        TLRPC.ChatFull chatFull;
        ?? r8;
        ?? r14;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        m88 m88Var = this.b;
        switch (b) {
            case 0:
                l88 l88Var = m88Var.y1;
                TLRPC.ChatFull chatFull2 = null;
                if (l88Var.f && (storyItem = l88Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        ab6 ab6Var = ab6.N;
                        if (ab6Var != null && ab6Var.i(inputGroupCall)) {
                            ab6.N.h();
                            if (ab6.N != null) {
                                ab6.N = null;
                                ep7.f(m88Var.m2).k(ep7.G2, Long.valueOf(ab6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = l88Var.a;
                if (storyItem2 instanceof e8b) {
                    f8b f8bVar = ((e8b) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    f8bVar.getClass();
                    f8bVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    m88 m88Var2 = l88Var.k;
                    s8b s8bVar = m88Var2.C1;
                    long j = m88Var2.l1;
                    ej6 ej6Var = s8bVar.i;
                    int i2 = s8bVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                r8 = (TL_stories.PeerStories) ej6Var.f(j);
                                r14 = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = ce7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = ce7.s1(i2).N0(-j);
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
                                                if (!s8bVar.L(j)) {
                                                    ej6Var.l(j);
                                                    s8bVar.g.remove(r8);
                                                    s8bVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = ce7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = ce7.s1(i2).M0(Long.valueOf(-j));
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
                                rg7.a0(i2).P1(chatFull, false);
                            }
                            if (r14 != 0) {
                                rg7.a0(i2).l2(r14, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = ce7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new w7b(s8bVar, (byte) 3));
                        d9b d9bVar = s8bVar.k;
                        d9bVar.b.a.c(new b9b(d9bVar, j, storyItem2.id, (byte) 0));
                        ep7.f(i2).k(ep7.y5, new Object[0]);
                        ce7.s1(i2).B();
                        s8bVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    r8b r8bVar = l88Var.b;
                    if (r8bVar != null) {
                        r8bVar.a();
                    }
                }
                m88Var.h1();
                if (!m88Var.u1 || m88Var.k1 != 0) {
                    int i5 = m88Var.t1;
                    int i6 = m88Var.k1;
                    if (i5 >= i6) {
                        m88Var.t1 = i6 - 1;
                    } else if (i5 < 0) {
                        m88Var.t1 = 0;
                    }
                    m88Var.c1(false);
                    cfb cfbVar = m88Var.t0;
                    if (cfbVar != null) {
                        cfbVar.m();
                        break;
                    }
                } else {
                    ((teb) m88Var.A1).j();
                    break;
                }
                break;
            default:
                f78 f78Var = m88Var.L1;
                if (f78Var != null) {
                    f78Var.G();
                    break;
                }
                break;
        }
    }
}
