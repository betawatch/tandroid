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

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class cdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ cdb(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        tcc tccVar = (tcc) this.c;
        long j = this.b;
        occ occVar = (occ) this.d;
        synchronized (tccVar) {
            ArrayList arrayList = (ArrayList) tccVar.J.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(occVar);
                if (arrayList.isEmpty()) {
                    tccVar.J.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = tccVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = occVar.b;
        tL_messages_translateRichMessage.to_lang = tcc.E(occVar.d);
        int sendRequest = tccVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new jd7((Object) tccVar, (Object) occVar, j, (byte) 21));
        synchronized (tccVar) {
            occVar.f = sendRequest;
        }
    }

    private final void b() {
        tcc tccVar = (tcc) this.c;
        long j = this.b;
        ncc nccVar = (ncc) this.d;
        synchronized (tccVar) {
            ArrayList arrayList = (ArrayList) tccVar.F.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(nccVar);
                if (arrayList.isEmpty()) {
                    tccVar.F.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = nccVar.c;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            qcc qccVar = (qcc) pair.first;
            qcc qccVar2 = (qcc) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = qccVar.a;
            if (tL_textWithEntities != null && (qccVar2 == null || qccVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            if (qccVar.b.size() != (qccVar2 == null ? 0 : qccVar2.b.size())) {
                ArrayList arrayList3 = qccVar.b;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = qccVar.c;
            if (tL_textWithEntities2 != null && (qccVar2 == null || qccVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = tcc.E(nccVar.e);
        int sendRequest = tccVar.getConnectionsManager().sendRequest(tL_messages_translateText, new jd7((Object) tccVar, (Object) nccVar, j, (byte) 20));
        synchronized (tccVar) {
            nccVar.h = sendRequest;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                vdb vdbVar = (vdb) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = vdbVar.a;
                vdbVar.C.remove(Long.valueOf(j));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    qh7.s1(i).k4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = qh7.s1(i).X1(Long.valueOf(j));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    vdbVar.i.k(ai3.n(peerStories.peer), peerStories);
                    if (X1 != null && (vdbVar.N(X1) || X1.self)) {
                        vdbVar.f(peerStories);
                        heb hebVar = vdbVar.k;
                        hebVar.b.a.b(new feb(hebVar, peerStories, b));
                    }
                    StringBuilder o = er8.o(j, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    if4.b(o.toString());
                    yt7.f(i).k(yt7.A5, new Object[0]);
                    return;
                }
                return;
            case 1:
                udb udbVar = (udb) this.c;
                long j2 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                vdb vdbVar2 = udbVar.N;
                ht3 ht3Var = vdbVar2.w;
                udbVar.d = true;
                ufb ufbVar = udbVar.c;
                if (ufbVar.w) {
                    ht3Var.b(ufbVar);
                }
                ufbVar.w = false;
                ufbVar.x = null;
                if (!ufbVar.b0) {
                    ArrayList arrayList = ht3Var.b;
                    if (!ufbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            ufb ufbVar2 = (ufb) obj;
                            if (ufbVar2.g && ufbVar2.f == storyItem.id) {
                                arrayList2.add(ufbVar2);
                            }
                        }
                        ht3Var.c(arrayList2);
                        ht3Var.e(ufbVar);
                        ufbVar.b = Utilities.b.nextLong();
                        gt3 gt3Var = new gt3(ufbVar);
                        ufbVar.g = true;
                        gt3Var.G = true;
                        ufbVar.e = j2;
                        gt3Var.I = j2;
                        int i3 = storyItem.id;
                        ufbVar.f = i3;
                        gt3Var.H = i3;
                        long j3 = storyItem.expire_date * 1000;
                        ufbVar.J = j3;
                        gt3Var.L = j3;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j4 = document.id;
                            ufbVar.H = j4;
                            gt3Var.J = j4;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j5 = photo.id;
                                ufbVar.I = j5;
                                gt3Var.K = j5;
                            }
                        }
                        arrayList.remove(ufbVar);
                        arrayList.add(0, ufbVar);
                        ht3Var.a(gt3Var);
                    }
                }
                if (udbVar.b) {
                    return;
                }
                vdbVar2.R = false;
                vdbVar2.S = null;
                return;
            case 2:
                ((heb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                heb hebVar2 = (heb) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                long j6 = this.b;
                gk7 gk7Var = hebVar2.b;
                SQLiteDatabase sQLiteDatabase = gk7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j6 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    gk7Var.p(th, true);
                    return;
                }
            case 4:
                leb lebVar = (leb) this.c;
                View view = (View) this.d;
                long j7 = this.b;
                view.invalidate();
                qh7.s1(lebVar.a).O1().g0(j7, false);
                return;
            case 5:
                ((jhb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                l6c l6cVar = (l6c) this.c;
                long j8 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                l6cVar.c.put(j8, 0);
                if ((l6cVar.l(j8) != null ? r4.size() : 0L) >= tL_messages_savedDialogsNotModified.count) {
                    l6cVar.d.put(j8, 1);
                    l6cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j8, true).apply();
                }
                l6cVar.getNotificationCenter().k(yt7.v5, Long.valueOf(j8), Boolean.FALSE);
                return;
            case 7:
                l6c l6cVar2 = (l6c) this.c;
                long j9 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                l6cVar2.n.delete(j9);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    l6cVar2.f.k(j9, arrayList4);
                    l6cVar2.h.put(j9, System.currentTimeMillis());
                    l6cVar2.getNotificationCenter().k(yt7.v5, Long.valueOf(j9), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                l6c l6cVar3 = (l6c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j10 = this.b;
                qm6 qm6Var = l6cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    qm6 qm6Var2 = (qm6) l6cVar3.b.f(j10);
                    if (qm6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) qm6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            qm6Var.l(l6c.p(tL_forumTopic2.top_message, j10));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            qm6Var.k(l6c.p(i5, j10), tL_forumTopic2);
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
                    l6cVar3.y(j10, true);
                }
                if (arrayList6 != null) {
                    l6cVar3.v(j10, arrayList6, null);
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
                bec becVar = (bec) this.c;
                Object obj2 = this.d;
                long j11 = this.b;
                tnc tncVar = (tnc) becVar.c;
                String str = dkc.a;
                x84 x84Var = ((s84) tncVar).a;
                ic3 ic3Var = x84Var.s;
                ik U = ic3Var.U();
                ic3Var.V(U, 26, new j92(U, obj2, j11));
                if (x84Var.T == obj2) {
                    x84Var.m.e(26, new du3((byte) 19));
                    return;
                }
                return;
            default:
                z6d z6dVar = (z6d) this.c;
                y6d y6dVar = (y6d) this.d;
                long j12 = this.b;
                if (((y6d) z6dVar.c) == y6dVar) {
                    w6d w6dVar = (w6d) z6dVar.e;
                    if (w6dVar != null) {
                        ul.r(w6dVar);
                        z6dVar.e = null;
                    }
                    synchronized (d7d.y) {
                        d7d d7dVar = d7d.A;
                        if (d7dVar != null) {
                            d7dVar.q();
                            d7d.A = null;
                        }
                    }
                    z6dVar.c = null;
                    y6dVar.c.run(j12);
                    z6dVar.L();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ cdb(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
