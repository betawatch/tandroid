// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class nc8 implements vd, f61 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ie8 b;

    public /* synthetic */ nc8(ie8 ie8Var, byte b) {
        this.a = b;
        this.b = ie8Var;
    }

    @Override // f61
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
    /* JADX WARN: Type inference failed for: r5v8, types: [ml7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, org.telegram.tgnet.tl.TL_stories$PeerStories] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // vd
    public final void m(de deVar, int i) {
        TLRPC.ChatFull chatFull;
        ?? r8;
        ?? r14;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        ie8 ie8Var = this.b;
        switch (b) {
            case 0:
                he8 he8Var = ie8Var.o1;
                TLRPC.ChatFull chatFull2 = null;
                if (he8Var.f && (storyItem = he8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        sf6 sf6Var = sf6.N;
                        if (sf6Var != null && sf6Var.i(inputGroupCall)) {
                            sf6.N.h();
                            if (sf6.N != null) {
                                sf6.N = null;
                                dv7.f(ie8Var.c2).k(dv7.H2, Long.valueOf(sf6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = he8Var.a;
                if (storyItem2 instanceof deb) {
                    eeb eebVar = ((deb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    eebVar.getClass();
                    eebVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    ie8 ie8Var2 = he8Var.k;
                    reb rebVar = ie8Var2.s1;
                    long j = ie8Var2.b1;
                    wn6 wn6Var = rebVar.i;
                    int i2 = rebVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                r8 = (TL_stories.PeerStories) wn6Var.f(j);
                                r14 = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = xi7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = xi7.s1(i2).N0(-j);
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
                                                if (!rebVar.L(j)) {
                                                    wn6Var.l(j);
                                                    rebVar.g.remove(r8);
                                                    rebVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = xi7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = xi7.s1(i2).M0(Long.valueOf(-j));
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
                                ml7.a0(i2).Q1(chatFull, false);
                            }
                            if (r14 != 0) {
                                ml7.a0(i2).m2(r14, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = xi7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new udb(rebVar, (byte) 3));
                        cfb cfbVar = rebVar.k;
                        cfbVar.b.a.b(new afb(cfbVar, j, storyItem2.id, (byte) 0));
                        dv7.f(i2).k(dv7.A5, new Object[0]);
                        xi7.s1(i2).B();
                        rebVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    qeb qebVar = he8Var.b;
                    if (qebVar != null) {
                        qebVar.a();
                    }
                }
                ie8Var.b1();
                if (!ie8Var.k1 || ie8Var.a1 != 0) {
                    int i5 = ie8Var.j1;
                    int i6 = ie8Var.a1;
                    if (i5 >= i6) {
                        ie8Var.j1 = i6 - 1;
                    } else if (i5 < 0) {
                        ie8Var.j1 = 0;
                    }
                    ie8Var.W0(false);
                    zkb zkbVar = ie8Var.j0;
                    if (zkbVar != null) {
                        zkbVar.m();
                        break;
                    }
                } else {
                    ((qkb) ie8Var.q1).j();
                    break;
                }
                break;
            default:
                bd8 bd8Var = ie8Var.B1;
                if (bd8Var != null) {
                    bd8Var.H();
                    break;
                }
                break;
        }
    }
}
