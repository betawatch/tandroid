// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_stories_deleteStories;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class ok8 implements we, x71 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jm8 b;

    public /* synthetic */ ok8(jm8 jm8Var, byte b) {
        this.a = b;
        this.b = jm8Var;
    }

    @Override // x71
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
    /* JADX WARN: Type inference failed for: r14v7, types: [org.telegram.tgnet.TLRPC$UserFull] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r5v20, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v21, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r5v8, types: [qs7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, org.telegram.tgnet.tl.TL_stories$PeerStories] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // we
    public final void y(ef efVar, int i) {
        TLRPC.ChatFull chatFull;
        ?? r8;
        ?? r14;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        jm8 jm8Var = this.b;
        switch (b) {
            case 0:
                im8 im8Var = jm8Var.s1;
                TLRPC.ChatFull chatFull2 = null;
                if (im8Var.f && (storyItem = im8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        cn6 cn6Var = cn6.Q;
                        if (cn6Var != null && cn6Var.i(inputGroupCall)) {
                            cn6.Q.h();
                            if (cn6.Q != null) {
                                cn6.Q = null;
                                v28.f(jm8Var.g2).k(v28.H2, Long.valueOf(cn6.Q.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = im8Var.a;
                if (storyItem2 instanceof fob) {
                    hob hobVar = ((fob) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    hobVar.getClass();
                    hobVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    jm8 jm8Var2 = im8Var.k;
                    uob uobVar = jm8Var2.w1;
                    long j = jm8Var2.f1;
                    jv6 jv6Var = uobVar.i;
                    int i2 = uobVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                r8 = (TL_stories.PeerStories) jv6Var.f(j);
                                r14 = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull c2 = cq7.w1(i2).c2(j);
                                if (c2 != null) {
                                    r14 = c2;
                                    r8 = c2.stories;
                                    chatFull = chatFull2;
                                } else {
                                    chatFull = chatFull2;
                                    r14 = c2;
                                    r8 = chatFull;
                                }
                            } else {
                                TLRPC.ChatFull P0 = cq7.w1(i2).P0(-j);
                                if (P0 != null) {
                                    chatFull = P0;
                                    r8 = P0.stories;
                                    r14 = chatFull2;
                                } else {
                                    TLRPC.ChatFull chatFull4 = chatFull2;
                                    chatFull = P0;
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
                                                if (!uobVar.L(j)) {
                                                    jv6Var.l(j);
                                                    uobVar.g.remove(r8);
                                                    uobVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User b2 = cq7.w1(i2).b2(Long.valueOf(j));
                                                    if (b2 != null) {
                                                        b2.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat O0 = cq7.w1(i2).O0(Long.valueOf(-j));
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
                            if (chatFull != null) {
                                qs7.a0(i2).S1(chatFull, false);
                            }
                            if (r14 != 0) {
                                qs7.a0(i2).p2(r14, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TLMethod_stories_deleteStories tLMethod_stories_deleteStories = new TLMethod_stories_deleteStories();
                        tLMethod_stories_deleteStories.peer = cq7.w1(i2).n1(j);
                        tLMethod_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_stories_deleteStories, new ynb(uobVar, (byte) 3));
                        gpb gpbVar = uobVar.k;
                        gpbVar.b.a.b(new dpb(gpbVar, j, storyItem2.id, (byte) 0));
                        v28.f(i2).k(v28.E5, new Object[0]);
                        cq7.w1(i2).B();
                        uobVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    tob tobVar = im8Var.b;
                    if (tobVar != null) {
                        tobVar.a();
                    }
                }
                jm8Var.b1();
                if (!jm8Var.o1 || jm8Var.e1 != 0) {
                    int i5 = jm8Var.n1;
                    int i6 = jm8Var.e1;
                    if (i5 >= i6) {
                        jm8Var.n1 = i6 - 1;
                    } else if (i5 < 0) {
                        jm8Var.n1 = 0;
                    }
                    jm8Var.W0(false);
                    nvb nvbVar = jm8Var.n0;
                    if (nvbVar != null) {
                        nvbVar.n();
                        break;
                    }
                } else {
                    ((evb) jm8Var.u1).j();
                    break;
                }
                break;
            default:
                dl8 dl8Var = jm8Var.F1;
                if (dl8Var != null) {
                    dl8Var.I();
                    break;
                }
                break;
        }
    }
}
