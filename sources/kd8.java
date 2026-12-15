// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class kd8 implements vd, i61 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ff8 b;

    public /* synthetic */ kd8(ff8 ff8Var, byte b) {
        this.a = b;
        this.b = ff8Var;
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
    /* JADX WARN: Type inference failed for: r5v8, types: [am7] */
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
        ff8 ff8Var = this.b;
        switch (b) {
            case 0:
                ef8 ef8Var = ff8Var.p1;
                TLRPC.ChatFull chatFull2 = null;
                if (ef8Var.f && (storyItem = ef8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        qg6 qg6Var = qg6.N;
                        if (qg6Var != null && qg6Var.i(inputGroupCall)) {
                            qg6.N.h();
                            if (qg6.N != null) {
                                qg6.N = null;
                                sv7.f(ff8Var.d2).k(sv7.H2, Long.valueOf(qg6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = ef8Var.a;
                if (storyItem2 instanceof ofb) {
                    pfb pfbVar = ((ofb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    pfbVar.getClass();
                    pfbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    ff8 ff8Var2 = ef8Var.k;
                    cgb cgbVar = ff8Var2.t1;
                    long j = ff8Var2.c1;
                    uo6 uo6Var = cgbVar.i;
                    int i2 = cgbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                r8 = (TL_stories.PeerStories) uo6Var.f(j);
                                r14 = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = mj7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = mj7.s1(i2).N0(-j);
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
                                                if (!cgbVar.L(j)) {
                                                    uo6Var.l(j);
                                                    cgbVar.g.remove(r8);
                                                    cgbVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = mj7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = mj7.s1(i2).M0(Long.valueOf(-j));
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
                                am7.a0(i2).S1(chatFull, false);
                            }
                            if (r14 != 0) {
                                am7.a0(i2).p2(r14, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = mj7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new gfb(cgbVar, (byte) 3));
                        ngb ngbVar = cgbVar.k;
                        ngbVar.b.a.b(new lgb(ngbVar, j, storyItem2.id, (byte) 0));
                        sv7.f(i2).k(sv7.A5, new Object[0]);
                        mj7.s1(i2).B();
                        cgbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    bgb bgbVar = ef8Var.b;
                    if (bgbVar != null) {
                        bgbVar.a();
                    }
                }
                ff8Var.b1();
                if (!ff8Var.l1 || ff8Var.b1 != 0) {
                    int i5 = ff8Var.k1;
                    int i6 = ff8Var.b1;
                    if (i5 >= i6) {
                        ff8Var.k1 = i6 - 1;
                    } else if (i5 < 0) {
                        ff8Var.k1 = 0;
                    }
                    ff8Var.W0(false);
                    qmb qmbVar = ff8Var.k0;
                    if (qmbVar != null) {
                        qmbVar.m();
                        break;
                    }
                } else {
                    ((hmb) ff8Var.r1).j();
                    break;
                }
                break;
            default:
                yd8 yd8Var = ff8Var.C1;
                if (yd8Var != null) {
                    yd8Var.H();
                    break;
                }
                break;
        }
    }
}
