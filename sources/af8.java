// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_stories_deleteStories;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes3.dex */
public final /* synthetic */ class af8 implements vd, f61 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ vg8 b;

    public /* synthetic */ af8(vg8 vg8Var, byte b) {
        this.a = b;
        this.b = vg8Var;
    }

    @Override // f61
    public final void f(int i) {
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
    /* JADX WARN: Type inference failed for: r5v8, types: [en7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, org.telegram.tgnet.tl.TL_stories$PeerStories] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // vd
    public final void u(de deVar, int i) {
        TLRPC.ChatFull chatFull;
        ?? r8;
        ?? r14;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        vg8 vg8Var = this.b;
        switch (b) {
            case 0:
                ug8 ug8Var = vg8Var.p1;
                TLRPC.ChatFull chatFull2 = null;
                if (ug8Var.f && (storyItem = ug8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        eh6 eh6Var = eh6.N;
                        if (eh6Var != null && eh6Var.i(inputGroupCall)) {
                            eh6.N.h();
                            if (eh6.N != null) {
                                eh6.N = null;
                                xw7.f(vg8Var.d2).k(xw7.H2, Long.valueOf(eh6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = ug8Var.a;
                if (storyItem2 instanceof khb) {
                    lhb lhbVar = ((khb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    lhbVar.getClass();
                    lhbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    vg8 vg8Var2 = ug8Var.k;
                    yhb yhbVar = vg8Var2.t1;
                    long j = vg8Var2.c1;
                    kp6 kp6Var = yhbVar.i;
                    int i2 = yhbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                r8 = (TL_stories.PeerStories) kp6Var.f(j);
                                r14 = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull a2 = pk7.u1(i2).a2(j);
                                if (a2 != null) {
                                    r14 = a2;
                                    r8 = a2.stories;
                                    chatFull = chatFull2;
                                } else {
                                    chatFull = chatFull2;
                                    r14 = a2;
                                    r8 = chatFull;
                                }
                            } else {
                                TLRPC.ChatFull N0 = pk7.u1(i2).N0(-j);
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
                                                if (!yhbVar.L(j)) {
                                                    kp6Var.l(j);
                                                    yhbVar.g.remove(r8);
                                                    yhbVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User Z1 = pk7.u1(i2).Z1(Long.valueOf(j));
                                                    if (Z1 != null) {
                                                        Z1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = pk7.u1(i2).M0(Long.valueOf(-j));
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
                                en7.a0(i2).S1(chatFull, false);
                            }
                            if (r14 != 0) {
                                en7.a0(i2).p2(r14, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TLMethod_stories_deleteStories tLMethod_stories_deleteStories = new TLMethod_stories_deleteStories();
                        tLMethod_stories_deleteStories.peer = pk7.u1(i2).l1(j);
                        tLMethod_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_stories_deleteStories, new chb(yhbVar, (byte) 3));
                        jib jibVar = yhbVar.k;
                        jibVar.b.a.b(new hib(jibVar, j, storyItem2.id, (byte) 0));
                        xw7.f(i2).k(xw7.D5, new Object[0]);
                        pk7.u1(i2).B();
                        yhbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    xhb xhbVar = ug8Var.b;
                    if (xhbVar != null) {
                        xhbVar.a();
                    }
                }
                vg8Var.b1();
                if (!vg8Var.l1 || vg8Var.b1 != 0) {
                    int i5 = vg8Var.k1;
                    int i6 = vg8Var.b1;
                    if (i5 >= i6) {
                        vg8Var.k1 = i6 - 1;
                    } else if (i5 < 0) {
                        vg8Var.k1 = 0;
                    }
                    vg8Var.W0(false);
                    qob qobVar = vg8Var.k0;
                    if (qobVar != null) {
                        qobVar.m();
                        break;
                    }
                } else {
                    ((hob) vg8Var.r1).j();
                    break;
                }
                break;
            default:
                pf8 pf8Var = vg8Var.C1;
                if (pf8Var != null) {
                    pf8Var.H();
                    break;
                }
                break;
        }
    }
}
