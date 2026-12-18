// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class bk8 implements wd, z61 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl8 b;

    public /* synthetic */ bk8(xl8 xl8Var, byte b) {
        this.a = b;
        this.b = xl8Var;
    }

    @Override // z61
    public final void e(int i) {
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
    /* JADX WARN: Type inference failed for: r5v8, types: [sr7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, org.telegram.tgnet.tl.TL_stories$PeerStories] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // wd
    public final void p(ee eeVar, int i) {
        TLRPC.ChatFull chatFull;
        ?? r8;
        ?? r14;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        xl8 xl8Var = this.b;
        switch (b) {
            case 0:
                wl8 wl8Var = xl8Var.s1;
                TLRPC.ChatFull chatFull2 = null;
                if (wl8Var.f && (storyItem = wl8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        wl6 wl6Var = wl6.Q;
                        if (wl6Var != null && wl6Var.i(inputGroupCall)) {
                            wl6.Q.h();
                            if (wl6.Q != null) {
                                wl6.Q = null;
                                v18.f(xl8Var.g2).k(v18.H2, Long.valueOf(wl6.Q.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = wl8Var.a;
                if (storyItem2 instanceof hnb) {
                    inb inbVar = ((hnb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    inbVar.getClass();
                    inbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    xl8 xl8Var2 = wl8Var.k;
                    vnb vnbVar = xl8Var2.w1;
                    long j = xl8Var2.f1;
                    cu6 cu6Var = vnbVar.i;
                    int i2 = vnbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                r8 = (TL_stories.PeerStories) cu6Var.f(j);
                                r14 = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = ep7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = ep7.s1(i2).N0(-j);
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
                                                if (!vnbVar.L(j)) {
                                                    cu6Var.l(j);
                                                    vnbVar.g.remove(r8);
                                                    vnbVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = ep7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = ep7.s1(i2).M0(Long.valueOf(-j));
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
                                sr7.a0(i2).S1(chatFull, false);
                            }
                            if (r14 != 0) {
                                sr7.a0(i2).p2(r14, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = ep7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new anb(vnbVar, (byte) 3));
                        gob gobVar = vnbVar.k;
                        gobVar.b.a.b(new eob(gobVar, j, storyItem2.id, (byte) 0));
                        v18.f(i2).k(v18.A5, new Object[0]);
                        ep7.s1(i2).B();
                        vnbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    unb unbVar = wl8Var.b;
                    if (unbVar != null) {
                        unbVar.a();
                    }
                }
                xl8Var.b1();
                if (!xl8Var.o1 || xl8Var.e1 != 0) {
                    int i5 = xl8Var.n1;
                    int i6 = xl8Var.e1;
                    if (i5 >= i6) {
                        xl8Var.n1 = i6 - 1;
                    } else if (i5 < 0) {
                        xl8Var.n1 = 0;
                    }
                    xl8Var.W0(false);
                    kub kubVar = xl8Var.n0;
                    if (kubVar != null) {
                        kubVar.n();
                        break;
                    }
                } else {
                    ((bub) xl8Var.u1).j();
                    break;
                }
                break;
            default:
                rk8 rk8Var = xl8Var.F1;
                if (rk8Var != null) {
                    rk8Var.G();
                    break;
                }
                break;
        }
    }
}
