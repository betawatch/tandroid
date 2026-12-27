// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class jk8 implements ve, s71 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fm8 b;

    public /* synthetic */ jk8(fm8 fm8Var, byte b) {
        this.a = b;
        this.b = fm8Var;
    }

    @Override // s71
    public final void d(int i) {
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
    /* JADX WARN: Type inference failed for: r5v8, types: [ms7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, org.telegram.tgnet.tl.TL_stories$PeerStories] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // ve
    public final void o(df dfVar, int i) {
        TLRPC.ChatFull chatFull;
        ?? r8;
        ?? r14;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        fm8 fm8Var = this.b;
        switch (b) {
            case 0:
                em8 em8Var = fm8Var.s1;
                TLRPC.ChatFull chatFull2 = null;
                if (em8Var.f && (storyItem = em8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        wm6 wm6Var = wm6.Q;
                        if (wm6Var != null && wm6Var.i(inputGroupCall)) {
                            wm6.Q.h();
                            if (wm6.Q != null) {
                                wm6.Q = null;
                                q28.f(fm8Var.g2).k(q28.H2, Long.valueOf(wm6.Q.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = em8Var.a;
                if (storyItem2 instanceof ynb) {
                    aob aobVar = ((ynb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    aobVar.getClass();
                    aobVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    fm8 fm8Var2 = em8Var.k;
                    nob nobVar = fm8Var2.w1;
                    long j = fm8Var2.f1;
                    dv6 dv6Var = nobVar.i;
                    int i2 = nobVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                r8 = (TL_stories.PeerStories) dv6Var.f(j);
                                r14 = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull c2 = wp7.w1(i2).c2(j);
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
                                TLRPC.ChatFull P0 = wp7.w1(i2).P0(-j);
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
                                                if (!nobVar.L(j)) {
                                                    dv6Var.l(j);
                                                    nobVar.g.remove(r8);
                                                    nobVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User b2 = wp7.w1(i2).b2(Long.valueOf(j));
                                                    if (b2 != null) {
                                                        b2.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat O0 = wp7.w1(i2).O0(Long.valueOf(-j));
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
                                ms7.b0(i2).T1(chatFull, false);
                            }
                            if (r14 != 0) {
                                ms7.b0(i2).q2(r14, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        vgd vgdVar = new vgd();
                        vgdVar.peer = wp7.w1(i2).n1(j);
                        vgdVar.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(vgdVar, new rnb(nobVar, (byte) 3));
                        zob zobVar = nobVar.k;
                        zobVar.b.a.b(new wob(zobVar, j, storyItem2.id, (byte) 0));
                        q28.f(i2).k(q28.E5, new Object[0]);
                        wp7.w1(i2).B();
                        nobVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    mob mobVar = em8Var.b;
                    if (mobVar != null) {
                        mobVar.a();
                    }
                }
                fm8Var.b1();
                if (!fm8Var.o1 || fm8Var.e1 != 0) {
                    int i5 = fm8Var.n1;
                    int i6 = fm8Var.e1;
                    if (i5 >= i6) {
                        fm8Var.n1 = i6 - 1;
                    } else if (i5 < 0) {
                        fm8Var.n1 = 0;
                    }
                    fm8Var.W0(false);
                    gvb gvbVar = fm8Var.n0;
                    if (gvbVar != null) {
                        gvbVar.n();
                        break;
                    }
                } else {
                    ((xub) fm8Var.u1).j();
                    break;
                }
                break;
            default:
                yk8 yk8Var = fm8Var.F1;
                if (yk8Var != null) {
                    yk8Var.H();
                    break;
                }
                break;
        }
    }
}
