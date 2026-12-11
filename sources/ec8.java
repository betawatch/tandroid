// default package

import java.util.ArrayList;
import java.util.Arrays;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes3.dex */
public final /* synthetic */ class ec8 implements ud, f61 {
    public final /* synthetic */ byte a;
    public final /* synthetic */ zd8 b;

    public /* synthetic */ ec8(zd8 zd8Var, byte b) {
        this.a = b;
        this.b = zd8Var;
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
    /* JADX WARN: Type inference failed for: r5v8, types: [zk7] */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11 */
    /* JADX WARN: Type inference failed for: r8v12, types: [java.lang.Object, org.telegram.tgnet.tl.TL_stories$PeerStories] */
    /* JADX WARN: Type inference failed for: r8v17 */
    /* JADX WARN: Type inference failed for: r8v6 */
    /* JADX WARN: Type inference failed for: r8v7 */
    @Override // ud
    public final void p(ce ceVar, int i) {
        TLRPC.ChatFull chatFull;
        ?? r8;
        ?? r14;
        TL_stories.StoryItem storyItem;
        byte b = this.a;
        zd8 zd8Var = this.b;
        switch (b) {
            case 0:
                yd8 yd8Var = zd8Var.o1;
                TLRPC.ChatFull chatFull2 = null;
                if (yd8Var.f && (storyItem = yd8Var.a) != null) {
                    TLRPC.MessageMedia messageMedia = storyItem.media;
                    if (messageMedia instanceof TLRPC.TL_messageMediaVideoStream) {
                        TLRPC.InputGroupCall inputGroupCall = ((TLRPC.TL_messageMediaVideoStream) messageMedia).call;
                        rf6 rf6Var = rf6.N;
                        if (rf6Var != null && rf6Var.i(inputGroupCall)) {
                            rf6.N.h();
                            if (rf6.N != null) {
                                rf6.N = null;
                                ru7.f(zd8Var.c2).k(ru7.H2, Long.valueOf(rf6.N.j()));
                            }
                        }
                    }
                }
                TL_stories.StoryItem storyItem2 = yd8Var.a;
                if (storyItem2 instanceof ydb) {
                    zdb zdbVar = ((ydb) storyItem2).a;
                    TLRPC.MessageMedia messageMedia2 = storyItem2.media;
                    zdbVar.getClass();
                    zdbVar.F(new ArrayList(Arrays.asList(messageMedia2)));
                } else if (storyItem2 != null) {
                    zd8 zd8Var2 = yd8Var.k;
                    meb mebVar = zd8Var2.s1;
                    long j = zd8Var2.b1;
                    vn6 vn6Var = mebVar.i;
                    int i2 = mebVar.a;
                    if (!(storyItem2 instanceof TL_stories.TL_storyItemDeleted)) {
                        int i3 = 0;
                        while (i3 < 2) {
                            if (i3 == 0) {
                                TLRPC.ChatFull chatFull3 = chatFull2;
                                chatFull = chatFull3;
                                r8 = (TL_stories.PeerStories) vn6Var.f(j);
                                r14 = chatFull3;
                            } else if (j >= 0) {
                                TLRPC.UserFull Y1 = li7.s1(i2).Y1(j);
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
                                TLRPC.ChatFull N0 = li7.s1(i2).N0(-j);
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
                                                if (!mebVar.L(j)) {
                                                    vn6Var.l(j);
                                                    mebVar.g.remove(r8);
                                                    mebVar.h.remove(r8);
                                                }
                                                if (j > 0) {
                                                    TLRPC.User X1 = li7.s1(i2).X1(Long.valueOf(j));
                                                    if (X1 != null) {
                                                        X1.stories_unavailable = true;
                                                    }
                                                } else {
                                                    TLRPC.Chat M0 = li7.s1(i2).M0(Long.valueOf(-j));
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
                                zk7.a0(i2).Q1(chatFull, false);
                            }
                            if (r14 != 0) {
                                zk7.a0(i2).m2(r14, false);
                            }
                            i3++;
                            chatFull2 = null;
                        }
                        TL_stories.TL_stories_deleteStories tL_stories_deleteStories = new TL_stories.TL_stories_deleteStories();
                        tL_stories_deleteStories.peer = li7.s1(i2).j1(j);
                        tL_stories_deleteStories.id.add(Integer.valueOf(storyItem2.id));
                        ConnectionsManager.getInstance(i2).sendRequest(tL_stories_deleteStories, new pdb(mebVar, (byte) 3));
                        xeb xebVar = mebVar.k;
                        xebVar.b.a.b(new veb(xebVar, j, storyItem2.id, (byte) 0));
                        ru7.f(i2).k(ru7.A5, new Object[0]);
                        li7.s1(i2).B();
                        mebVar.n0(j, Arrays.asList(storyItem2));
                    }
                } else {
                    leb lebVar = yd8Var.b;
                    if (lebVar != null) {
                        lebVar.a();
                    }
                }
                zd8Var.b1();
                if (!zd8Var.k1 || zd8Var.a1 != 0) {
                    int i5 = zd8Var.j1;
                    int i6 = zd8Var.a1;
                    if (i5 >= i6) {
                        zd8Var.j1 = i6 - 1;
                    } else if (i5 < 0) {
                        zd8Var.j1 = 0;
                    }
                    zd8Var.W0(false);
                    ukb ukbVar = zd8Var.j0;
                    if (ukbVar != null) {
                        ukbVar.m();
                        break;
                    }
                } else {
                    ((lkb) zd8Var.q1).j();
                    break;
                }
                break;
            default:
                sc8 sc8Var = zd8Var.B1;
                if (sc8Var != null) {
                    sc8Var.G();
                    break;
                }
                break;
        }
    }
}
