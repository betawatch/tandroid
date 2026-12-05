// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bb8 implements nd, v51 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wc8 b;

    public /* synthetic */ bb8(wc8 wc8Var, byte b) {
        this.a = b;
        this.b = wc8Var;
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
    /* JADX WARN: Type inference failed for: r5v8, types: [ak7] */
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
        wc8 wc8Var = this.b;
        switch (b) {
            case 0:
                vc8 vc8Var = wc8Var.I1;
                TLRPC.ChatFull chatFull2 = null;
                if (vc8Var.f && (storyItem = vc8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        ie6 ie6Var = ie6.N;
                        if (ie6Var != null && ie6Var.i(inputGroupCall)) {
                            ie6.N.h();
                            if (ie6.N != null) {
                                ie6.N = null;
                                rt7.f(wc8Var.w2).k(rt7.H2, Long.valueOf(ie6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = vc8Var.a;
                if (storyItem2 instanceof ycb) {
                    zcb zcbVar = ((ycb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    zcbVar.getClass();
                    zcbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    wc8 wc8Var2 = vc8Var.k;
                    mdb mdbVar = wc8Var2.M1;
                    long j = wc8Var2.v1;
                    lm6 lm6Var = mdbVar.i;
                    int i2 = mdbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                r8 = (TL_stories.PeerStories) lm6Var.f(j);
                                r14 = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = kh7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = kh7.s1(i2).N0(-j);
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
                                                if (!mdbVar.L(j)) {
                                                    lm6Var.l(j);
                                                    mdbVar.g.remove(r8);
                                                    mdbVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = kh7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = kh7.s1(i2).M0(Long.valueOf(-j));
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
                                ak7.a0(i2).Q1(chatFull, false);
                            }
                            if (r14 != 0) {
                                ak7.a0(i2).m2(r14, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = kh7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new qcb(mdbVar, (byte) 3));
                        ydb ydbVar = mdbVar.k;
                        ydbVar.b.a.b(new vdb(ydbVar, j, storyItem2.id, (byte) 0));
                        rt7.f(i2).k(rt7.A5, new Object[0]);
                        kh7.s1(i2).B();
                        mdbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    ldb ldbVar = vc8Var.b;
                    if (ldbVar != null) {
                        ldbVar.a();
                    }
                }
                wc8Var.j1();
                if (!wc8Var.E1 || wc8Var.u1 != 0) {
                    int i5 = wc8Var.D1;
                    int i6 = wc8Var.u1;
                    if (i5 >= i6) {
                        wc8Var.D1 = i6 - 1;
                    } else if (i5 < 0) {
                        wc8Var.D1 = 0;
                    }
                    wc8Var.e1(false);
                    ujb ujbVar = wc8Var.D0;
                    if (ujbVar != null) {
                        ujbVar.m();
                        break;
                    }
                } else {
                    ((ljb) wc8Var.K1).j();
                    break;
                }
                break;
            default:
                pb8 pb8Var = wc8Var.V1;
                if (pb8Var != null) {
                    pb8Var.G();
                    break;
                }
                break;
        }
    }
}
