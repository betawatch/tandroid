// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jd8 implements vd, i61 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ef8 b;

    public /* synthetic */ jd8(ef8 ef8Var, byte b) {
        this.a = b;
        this.b = ef8Var;
    }

    @Override // i61
    public final void g(int i) {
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
    /* JADX WARN: Type inference failed for: r5v8, types: [zl7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, org.telegram.tgnet.tl.TL_stories$PeerStories] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // vd
    public final void o(de deVar, int i) {
        TLRPC.ChatFull chatFull;
        ?? r8;
        ?? r14;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        ef8 ef8Var = this.b;
        switch (b) {
            case 0:
                df8 df8Var = ef8Var.p1;
                TLRPC.ChatFull chatFull2 = null;
                if (df8Var.f && (storyItem = df8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        pg6 pg6Var = pg6.N;
                        if (pg6Var != null && pg6Var.i(inputGroupCall)) {
                            pg6.N.h();
                            if (pg6.N != null) {
                                pg6.N = null;
                                rv7.f(ef8Var.d2).k(rv7.H2, Long.valueOf(pg6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = df8Var.a;
                if (storyItem2 instanceof nfb) {
                    ofb ofbVar = ((nfb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    ofbVar.getClass();
                    ofbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    ef8 ef8Var2 = df8Var.k;
                    bgb bgbVar = ef8Var2.t1;
                    long j = ef8Var2.c1;
                    to6 to6Var = bgbVar.i;
                    int i2 = bgbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                r8 = (TL_stories.PeerStories) to6Var.f(j);
                                r14 = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = lj7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = lj7.s1(i2).N0(-j);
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
                                                if (!bgbVar.L(j)) {
                                                    to6Var.l(j);
                                                    bgbVar.g.remove(r8);
                                                    bgbVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = lj7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = lj7.s1(i2).M0(Long.valueOf(-j));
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
                                zl7.a0(i2).S1(chatFull, false);
                            }
                            if (r14 != 0) {
                                zl7.a0(i2).p2(r14, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = lj7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new ffb(bgbVar, (byte) 3));
                        mgb mgbVar = bgbVar.k;
                        mgbVar.b.a.b(new kgb(mgbVar, j, storyItem2.id, (byte) 0));
                        rv7.f(i2).k(rv7.A5, new Object[0]);
                        lj7.s1(i2).B();
                        bgbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    agb agbVar = df8Var.b;
                    if (agbVar != null) {
                        agbVar.a();
                    }
                }
                ef8Var.b1();
                if (!ef8Var.l1 || ef8Var.b1 != 0) {
                    int i5 = ef8Var.k1;
                    int i6 = ef8Var.b1;
                    if (i5 >= i6) {
                        ef8Var.k1 = i6 - 1;
                    } else if (i5 < 0) {
                        ef8Var.k1 = 0;
                    }
                    ef8Var.W0(false);
                    nmb nmbVar = ef8Var.k0;
                    if (nmbVar != null) {
                        nmbVar.m();
                        break;
                    }
                } else {
                    ((emb) ef8Var.r1).j();
                    break;
                }
                break;
            default:
                xd8 xd8Var = ef8Var.C1;
                if (xd8Var != null) {
                    xd8Var.H();
                    break;
                }
                break;
        }
    }
}
