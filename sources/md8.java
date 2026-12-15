// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class md8 implements vd, i61 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hf8 b;

    public /* synthetic */ md8(hf8 hf8Var, byte b) {
        this.a = b;
        this.b = hf8Var;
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
    /* JADX WARN: Type inference failed for: r5v8, types: [cm7] */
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
        hf8 hf8Var = this.b;
        switch (b) {
            case 0:
                gf8 gf8Var = hf8Var.p1;
                TLRPC.ChatFull chatFull2 = null;
                if (gf8Var.f && (storyItem = gf8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        sg6 sg6Var = sg6.N;
                        if (sg6Var != null && sg6Var.i(inputGroupCall)) {
                            sg6.N.h();
                            if (sg6.N != null) {
                                sg6.N = null;
                                uv7.f(hf8Var.d2).k(uv7.H2, Long.valueOf(sg6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = gf8Var.a;
                if (storyItem2 instanceof qfb) {
                    rfb rfbVar = ((qfb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    rfbVar.getClass();
                    rfbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    hf8 hf8Var2 = gf8Var.k;
                    egb egbVar = hf8Var2.t1;
                    long j = hf8Var2.c1;
                    wo6 wo6Var = egbVar.i;
                    int i2 = egbVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                r8 = (TL_stories.PeerStories) wo6Var.f(j);
                                r14 = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = oj7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = oj7.s1(i2).N0(-j);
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
                                                if (!egbVar.L(j)) {
                                                    wo6Var.l(j);
                                                    egbVar.g.remove(r8);
                                                    egbVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = oj7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = oj7.s1(i2).M0(Long.valueOf(-j));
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
                                cm7.a0(i2).S1(chatFull, false);
                            }
                            if (r14 != 0) {
                                cm7.a0(i2).p2(r14, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = oj7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new ifb(egbVar, (byte) 3));
                        pgb pgbVar = egbVar.k;
                        pgbVar.b.a.b(new ngb(pgbVar, j, storyItem2.id, (byte) 0));
                        uv7.f(i2).k(uv7.A5, new Object[0]);
                        oj7.s1(i2).B();
                        egbVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    dgb dgbVar = gf8Var.b;
                    if (dgbVar != null) {
                        dgbVar.a();
                    }
                }
                hf8Var.b1();
                if (!hf8Var.l1 || hf8Var.b1 != 0) {
                    int i5 = hf8Var.k1;
                    int i6 = hf8Var.b1;
                    if (i5 >= i6) {
                        hf8Var.k1 = i6 - 1;
                    } else if (i5 < 0) {
                        hf8Var.k1 = 0;
                    }
                    hf8Var.W0(false);
                    smb smbVar = hf8Var.k0;
                    if (smbVar != null) {
                        smbVar.m();
                        break;
                    }
                } else {
                    ((jmb) hf8Var.r1).j();
                    break;
                }
                break;
            default:
                ae8 ae8Var = hf8Var.C1;
                if (ae8Var != null) {
                    ae8Var.H();
                    break;
                }
                break;
        }
    }
}
