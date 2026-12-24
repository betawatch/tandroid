// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tlgen.TLMethod_stories_deleteStories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class pl8 implements we, z71 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jn8 b;

    public /* synthetic */ pl8(jn8 jn8Var, byte b) {
        this.a = b;
        this.b = jn8Var;
    }

    @Override // z71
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
    /* JADX WARN: Type inference failed for: r5v8, types: [et7] */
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
        jn8 jn8Var = this.b;
        switch (b) {
            case 0:
                in8 in8Var = jn8Var.s1;
                TLRPC.ChatFull chatFull2 = null;
                if (in8Var.f && (storyItem = in8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        fn6 fn6Var = fn6.Q;
                        if (fn6Var != null && fn6Var.i(inputGroupCall)) {
                            fn6.Q.h();
                            if (fn6.Q != null) {
                                fn6.Q = null;
                                j38.f(jn8Var.g2).k(j38.H2, Long.valueOf(fn6.Q.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = in8Var.a;
                if (storyItem2 instanceof epb) {
                    gpb gpbVar = ((epb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    gpbVar.getClass();
                    gpbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    jn8 jn8Var2 = in8Var.k;
                    upb upbVar = jn8Var2.w1;
                    long j = jn8Var2.f1;
                    mv6 mv6Var = upbVar.i;
                    int i2 = upbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                r8 = (TL_stories.PeerStories) mv6Var.f(j);
                                r14 = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull b2 = pq7.v1(i2).b2(j);
                                if (b2 != null) {
                                    r14 = b2;
                                    r8 = b2.stories;
                                    chatFull = chatFull2;
                                } else {
                                    chatFull = chatFull2;
                                    r14 = b2;
                                    r8 = chatFull;
                                }
                            } else {
                                TLRPC.ChatFull O0 = pq7.v1(i2).O0(-j);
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
                                                if (!upbVar.L(j)) {
                                                    mv6Var.l(j);
                                                    upbVar.g.remove(r8);
                                                    upbVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User a2 = pq7.v1(i2).a2(Long.valueOf(j));
                                                    if (a2 != null) {
                                                        a2.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat N0 = pq7.v1(i2).N0(Long.valueOf(-j));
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
                                et7.a0(i2).S1(chatFull, false);
                            }
                            if (r14 != 0) {
                                et7.a0(i2).p2(r14, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TLMethod_stories_deleteStories tLMethod_stories_deleteStories = new TLMethod_stories_deleteStories();
                        tLMethod_stories_deleteStories.peer = pq7.v1(i2).m1(j);
                        tLMethod_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tLMethod_stories_deleteStories, new xob(upbVar, (byte) 3));
                        fqb fqbVar = upbVar.k;
                        fqbVar.b.a.b(new dqb(fqbVar, j, storyItem2.id, (byte) 0));
                        j38.f(i2).k(j38.E5, new Object[0]);
                        pq7.v1(i2).B();
                        upbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    tpb tpbVar = in8Var.b;
                    if (tpbVar != null) {
                        tpbVar.a();
                    }
                }
                jn8Var.b1();
                if (!jn8Var.o1 || jn8Var.e1 != 0) {
                    int i5 = jn8Var.n1;
                    int i6 = jn8Var.e1;
                    if (i5 >= i6) {
                        jn8Var.n1 = i6 - 1;
                    } else if (i5 < 0) {
                        jn8Var.n1 = 0;
                    }
                    jn8Var.W0(false);
                    lwb lwbVar = jn8Var.n0;
                    if (lwbVar != null) {
                        lwbVar.n();
                        break;
                    }
                } else {
                    ((cwb) jn8Var.u1).j();
                    break;
                }
                break;
            default:
                dm8 dm8Var = jn8Var.F1;
                if (dm8Var != null) {
                    dm8Var.I();
                    break;
                }
                break;
        }
    }
}
