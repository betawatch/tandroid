// default package

import android.graphics.Point;
import android.text.TextUtils;
import android.util.Pair;
import android.view.View;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.video.VideoFramesRewinder;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class dbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ dbb(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        yac yacVar = (yac) this.c;
        long j = this.b;
        tac tacVar = (tac) this.d;
        synchronized (yacVar) {
            ArrayList arrayList = (ArrayList) yacVar.I.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(tacVar);
                if (arrayList.isEmpty()) {
                    yacVar.I.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = yacVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = tacVar.b;
        tL_messages_translateRichMessage.to_lang = yac.D(tacVar.d);
        int sendRequest = yacVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new rc7((Object) yacVar, (Object) tacVar, j, (byte) 21));
        synchronized (yacVar) {
            tacVar.f = sendRequest;
        }
    }

    private final void b() {
        yac yacVar = (yac) this.c;
        long j = this.b;
        sac sacVar = (sac) this.d;
        synchronized (yacVar) {
            ArrayList arrayList = (ArrayList) yacVar.E.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(sacVar);
                if (arrayList.isEmpty()) {
                    yacVar.E.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = sacVar.c;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            vac vacVar = (vac) pair.first;
            vac vacVar2 = (vac) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = vacVar.a;
            if (tL_textWithEntities != null && (vacVar2 == null || vacVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            if (vacVar.b.size() != (vacVar2 == null ? 0 : vacVar2.b.size())) {
                ArrayList arrayList3 = vacVar.b;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = vacVar.c;
            if (tL_textWithEntities2 != null && (vacVar2 == null || vacVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = yac.D(sacVar.e);
        int sendRequest = yacVar.getConnectionsManager().sendRequest(tL_messages_translateText, new rc7((Object) yacVar, (Object) sacVar, j, (byte) 20));
        synchronized (yacVar) {
            sacVar.h = sendRequest;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                wbb wbbVar = (wbb) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = wbbVar.a;
                wbbVar.C.remove(Long.valueOf(j));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    yg7.s1(i).i4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = yg7.s1(i).X1(Long.valueOf(j));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    wbbVar.i.k(uh3.n(peerStories.peer), peerStories);
                    if (X1 != null && (wbbVar.N(X1) || X1.self)) {
                        wbbVar.f(peerStories);
                        hcb hcbVar = wbbVar.k;
                        hcbVar.b.a.c(new gcb(hcbVar, peerStories, b));
                    }
                    StringBuilder o = np8.o(j, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    ue4.b(o.toString());
                    ds7.f(i).k(ds7.y5, new Object[0]);
                    return;
                }
                return;
            case 1:
                vbb vbbVar = (vbb) this.c;
                long j2 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                wbb wbbVar2 = vbbVar.N;
                bt3 bt3Var = wbbVar2.w;
                vbbVar.d = true;
                vdb vdbVar = vbbVar.c;
                if (vdbVar.w) {
                    bt3Var.b(vdbVar);
                }
                vdbVar.w = false;
                vdbVar.x = null;
                if (!vdbVar.b0) {
                    ArrayList arrayList = bt3Var.b;
                    if (!vdbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            vdb vdbVar2 = (vdb) obj;
                            if (vdbVar2.g && vdbVar2.f == storyItem.id) {
                                arrayList2.add(vdbVar2);
                            }
                        }
                        bt3Var.c(arrayList2);
                        bt3Var.e(vdbVar);
                        vdbVar.b = Utilities.b.nextLong();
                        at3 at3Var = new at3(vdbVar);
                        vdbVar.g = true;
                        at3Var.G = true;
                        vdbVar.e = j2;
                        at3Var.I = j2;
                        int i3 = storyItem.id;
                        vdbVar.f = i3;
                        at3Var.H = i3;
                        long j3 = storyItem.expire_date * 1000;
                        vdbVar.J = j3;
                        at3Var.L = j3;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j4 = document.id;
                            vdbVar.H = j4;
                            at3Var.J = j4;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j5 = photo.id;
                                vdbVar.I = j5;
                                at3Var.K = j5;
                            }
                        }
                        arrayList.remove(vdbVar);
                        arrayList.add(0, vdbVar);
                        bt3Var.a(at3Var);
                    }
                }
                if (vbbVar.b) {
                    return;
                }
                wbbVar2.R = false;
                wbbVar2.S = null;
                return;
            case 2:
                ((hcb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                hcb hcbVar2 = (hcb) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                long j6 = this.b;
                oj7 oj7Var = hcbVar2.b;
                SQLiteDatabase sQLiteDatabase = oj7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j6 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    oj7Var.p(th, true);
                    return;
                }
            case 4:
                lcb lcbVar = (lcb) this.c;
                View view = (View) this.d;
                long j7 = this.b;
                view.invalidate();
                yg7.s1(lcbVar.a).O1().g0(j7, false);
                return;
            case 5:
                ((mfb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                p4c p4cVar = (p4c) this.c;
                long j8 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                p4cVar.c.put(j8, 0);
                if ((p4cVar.l(j8) != null ? r4.size() : 0L) >= tL_messages_savedDialogsNotModified.count) {
                    p4cVar.d.put(j8, 1);
                    p4cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j8, true).apply();
                }
                p4cVar.getNotificationCenter().k(ds7.t5, Long.valueOf(j8), Boolean.FALSE);
                return;
            case 7:
                p4c p4cVar2 = (p4c) this.c;
                long j9 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                p4cVar2.n.delete(j9);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    p4cVar2.f.k(j9, arrayList4);
                    p4cVar2.h.put(j9, System.currentTimeMillis());
                    p4cVar2.getNotificationCenter().k(ds7.t5, Long.valueOf(j9), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                p4c p4cVar3 = (p4c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j10 = this.b;
                zl6 zl6Var = p4cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    zl6 zl6Var2 = (zl6) p4cVar3.b.f(j10);
                    if (zl6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) zl6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            zl6Var.l(p4c.p(tL_forumTopic2.top_message, j10));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            zl6Var.k(p4c.p(i5, j10), tL_forumTopic2);
                            z = true;
                        } else if (tL_forumTopic.top_message == -1 || tL_forumTopic.topMessage == null) {
                            if (arrayList6 == null) {
                                arrayList6 = new ArrayList();
                            }
                            arrayList6.add(tL_forumTopic);
                        }
                    }
                }
                if (z) {
                    p4cVar3.y(j10, true);
                }
                if (arrayList6 != null) {
                    p4cVar3.v(j10, arrayList6, null);
                    return;
                }
                return;
            case 9:
                a();
                return;
            case 10:
                b();
                return;
            case 11:
                ((VideoCapturerDevice) this.c).lambda$init$5(this.b, (String) this.d);
                return;
            case 12:
                ((VideoCapturerDevice) this.c).lambda$init$2(this.b, (Point) this.d);
                return;
            case 13:
                ((VideoFramesRewinder) this.c).lambda$new$1((ArrayList) this.d, this.b);
                return;
            case 14:
                pib pibVar = (pib) this.c;
                Object obj2 = this.d;
                long j11 = this.b;
                wlc wlcVar = (wlc) pibVar.c;
                String str = gic.a;
                t84 t84Var = ((o84) wlcVar).a;
                dc3 dc3Var = t84Var.s;
                bk U = dc3Var.U();
                dc3Var.V(U, 26, new e92(U, obj2, j11));
                if (t84Var.T == obj2) {
                    t84Var.m.e(26, new xt3((byte) 19));
                    return;
                }
                return;
            default:
                c5d c5dVar = (c5d) this.c;
                b5d b5dVar = (b5d) this.d;
                long j12 = this.b;
                if (((b5d) c5dVar.c) == b5dVar) {
                    z4d z4dVar = (z4d) c5dVar.e;
                    if (z4dVar != null) {
                        ol.r(z4dVar);
                        c5dVar.e = null;
                    }
                    synchronized (g5d.y) {
                        g5d g5dVar = g5d.A;
                        if (g5dVar != null) {
                            g5dVar.q();
                            g5d.A = null;
                        }
                    }
                    c5dVar.c = null;
                    b5dVar.c.run(j12);
                    c5dVar.L();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ dbb(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
