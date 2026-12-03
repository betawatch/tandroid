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

/* compiled from: r8-map-id-ede014ad377370cd27a81a091cbb58786db49c0fd12431720994f51f7720ea39 */
/* loaded from: classes.dex */
public final /* synthetic */ class ebb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ebb(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        zac zacVar = (zac) this.c;
        long j = this.b;
        uac uacVar = (uac) this.d;
        synchronized (zacVar) {
            ArrayList arrayList = (ArrayList) zacVar.I.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(uacVar);
                if (arrayList.isEmpty()) {
                    zacVar.I.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = zacVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = uacVar.b;
        tL_messages_translateRichMessage.to_lang = zac.D(uacVar.d);
        int sendRequest = zacVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new qc7((Object) zacVar, (Object) uacVar, j, (byte) 21));
        synchronized (zacVar) {
            uacVar.f = sendRequest;
        }
    }

    private final void b() {
        zac zacVar = (zac) this.c;
        long j = this.b;
        tac tacVar = (tac) this.d;
        synchronized (zacVar) {
            ArrayList arrayList = (ArrayList) zacVar.E.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(tacVar);
                if (arrayList.isEmpty()) {
                    zacVar.E.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = tacVar.c;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            wac wacVar = (wac) pair.first;
            wac wacVar2 = (wac) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = wacVar.a;
            if (tL_textWithEntities != null && (wacVar2 == null || wacVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            if (wacVar.b.size() != (wacVar2 == null ? 0 : wacVar2.b.size())) {
                ArrayList arrayList3 = wacVar.b;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = wacVar.c;
            if (tL_textWithEntities2 != null && (wacVar2 == null || wacVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = zac.D(tacVar.e);
        int sendRequest = zacVar.getConnectionsManager().sendRequest(tL_messages_translateText, new qc7((Object) zacVar, (Object) tacVar, j, (byte) 20));
        synchronized (zacVar) {
            tacVar.h = sendRequest;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                xbb xbbVar = (xbb) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = xbbVar.a;
                xbbVar.C.remove(Long.valueOf(j));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    ah7.s1(i).k4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = ah7.s1(i).X1(Long.valueOf(j));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    xbbVar.i.k(vh3.n(peerStories.peer), peerStories);
                    if (X1 != null && (xbbVar.N(X1) || X1.self)) {
                        xbbVar.f(peerStories);
                        icb icbVar = xbbVar.k;
                        icbVar.b.a.b(new hcb(icbVar, peerStories, b));
                    }
                    StringBuilder o = op8.o(j, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    ve4.b(o.toString());
                    es7.f(i).k(es7.y5, new Object[0]);
                    return;
                }
                return;
            case 1:
                wbb wbbVar = (wbb) this.c;
                long j2 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                xbb xbbVar2 = wbbVar.N;
                ct3 ct3Var = xbbVar2.w;
                wbbVar.d = true;
                wdb wdbVar = wbbVar.c;
                if (wdbVar.w) {
                    ct3Var.b(wdbVar);
                }
                wdbVar.w = false;
                wdbVar.x = null;
                if (!wdbVar.b0) {
                    ArrayList arrayList = ct3Var.b;
                    if (!wdbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            wdb wdbVar2 = (wdb) obj;
                            if (wdbVar2.g && wdbVar2.f == storyItem.id) {
                                arrayList2.add(wdbVar2);
                            }
                        }
                        ct3Var.c(arrayList2);
                        ct3Var.e(wdbVar);
                        wdbVar.b = Utilities.b.nextLong();
                        bt3 bt3Var = new bt3(wdbVar);
                        wdbVar.g = true;
                        bt3Var.G = true;
                        wdbVar.e = j2;
                        bt3Var.I = j2;
                        int i3 = storyItem.id;
                        wdbVar.f = i3;
                        bt3Var.H = i3;
                        long j3 = storyItem.expire_date * 1000;
                        wdbVar.J = j3;
                        bt3Var.L = j3;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j4 = document.id;
                            wdbVar.H = j4;
                            bt3Var.J = j4;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j5 = photo.id;
                                wdbVar.I = j5;
                                bt3Var.K = j5;
                            }
                        }
                        arrayList.remove(wdbVar);
                        arrayList.add(0, wdbVar);
                        ct3Var.a(bt3Var);
                    }
                }
                if (wbbVar.b) {
                    return;
                }
                xbbVar2.R = false;
                xbbVar2.S = null;
                return;
            case 2:
                ((icb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                icb icbVar2 = (icb) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                long j6 = this.b;
                pj7 pj7Var = icbVar2.b;
                SQLiteDatabase sQLiteDatabase = pj7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j6 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    pj7Var.p(th, true);
                    return;
                }
            case 4:
                ncb ncbVar = (ncb) this.c;
                View view = (View) this.d;
                long j7 = this.b;
                view.invalidate();
                ah7.s1(ncbVar.a).O1().g0(j7, false);
                return;
            case 5:
                ((nfb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                q4c q4cVar = (q4c) this.c;
                long j8 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                q4cVar.c.put(j8, 0);
                if ((q4cVar.l(j8) != null ? r4.size() : 0L) >= tL_messages_savedDialogsNotModified.count) {
                    q4cVar.d.put(j8, 1);
                    q4cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j8, true).apply();
                }
                q4cVar.getNotificationCenter().k(es7.t5, Long.valueOf(j8), Boolean.FALSE);
                return;
            case 7:
                q4c q4cVar2 = (q4c) this.c;
                long j9 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                q4cVar2.n.delete(j9);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    q4cVar2.f.k(j9, arrayList4);
                    q4cVar2.h.put(j9, System.currentTimeMillis());
                    q4cVar2.getNotificationCenter().k(es7.t5, Long.valueOf(j9), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                q4c q4cVar3 = (q4c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j10 = this.b;
                bm6 bm6Var = q4cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    bm6 bm6Var2 = (bm6) q4cVar3.b.f(j10);
                    if (bm6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) bm6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            bm6Var.l(q4c.p(tL_forumTopic2.top_message, j10));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            bm6Var.k(q4c.p(i5, j10), tL_forumTopic2);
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
                    q4cVar3.y(j10, true);
                }
                if (arrayList6 != null) {
                    q4cVar3.v(j10, arrayList6, null);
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
                qib qibVar = (qib) this.c;
                Object obj2 = this.d;
                long j11 = this.b;
                xlc xlcVar = (xlc) qibVar.c;
                String str = hic.a;
                u84 u84Var = ((p84) xlcVar).a;
                ec3 ec3Var = u84Var.s;
                ck U = ec3Var.U();
                ec3Var.V(U, 26, new f92(U, obj2, j11));
                if (u84Var.T == obj2) {
                    u84Var.m.e(26, new yt3((byte) 19));
                    return;
                }
                return;
            default:
                d5d d5dVar = (d5d) this.c;
                c5d c5dVar = (c5d) this.d;
                long j12 = this.b;
                if (((c5d) d5dVar.c) == c5dVar) {
                    a5d a5dVar = (a5d) d5dVar.e;
                    if (a5dVar != null) {
                        pl.r(a5dVar);
                        d5dVar.e = null;
                    }
                    synchronized (h5d.y) {
                        h5d h5dVar = h5d.A;
                        if (h5dVar != null) {
                            h5dVar.q();
                            h5d.A = null;
                        }
                    }
                    d5dVar.c = null;
                    c5dVar.c.run(j12);
                    d5dVar.L();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ebb(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
