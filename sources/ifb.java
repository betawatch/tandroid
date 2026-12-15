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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class ifb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ifb(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        hfc hfcVar = (hfc) this.c;
        long j = this.b;
        cfc cfcVar = (cfc) this.d;
        synchronized (hfcVar) {
            ArrayList arrayList = (ArrayList) hfcVar.J.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(cfcVar);
                if (arrayList.isEmpty()) {
                    hfcVar.J.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = hfcVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = cfcVar.b;
        tL_messages_translateRichMessage.to_lang = hfc.E(cfcVar.d);
        int sendRequest = hfcVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new df7((Object) hfcVar, (Object) cfcVar, j, (byte) 21));
        synchronized (hfcVar) {
            cfcVar.f = sendRequest;
        }
    }

    private final void b() {
        hfc hfcVar = (hfc) this.c;
        long j = this.b;
        bfc bfcVar = (bfc) this.d;
        synchronized (hfcVar) {
            ArrayList arrayList = (ArrayList) hfcVar.F.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(bfcVar);
                if (arrayList.isEmpty()) {
                    hfcVar.F.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = bfcVar.c;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            efc efcVar = (efc) pair.first;
            efc efcVar2 = (efc) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = efcVar.a;
            if (tL_textWithEntities != null && (efcVar2 == null || efcVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            if (efcVar.b.size() != (efcVar2 == null ? 0 : efcVar2.b.size())) {
                ArrayList arrayList3 = efcVar.b;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = efcVar.c;
            if (tL_textWithEntities2 != null && (efcVar2 == null || efcVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = hfc.E(bfcVar.e);
        int sendRequest = hfcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new df7((Object) hfcVar, (Object) bfcVar, j, (byte) 20));
        synchronized (hfcVar) {
            bfcVar.h = sendRequest;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                bgb bgbVar = (bgb) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = bgbVar.a;
                bgbVar.C.remove(Long.valueOf(j));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    lj7.s1(i).k4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = lj7.s1(i).X1(Long.valueOf(j));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    bgbVar.i.k(si3.n(peerStories.peer), peerStories);
                    if (X1 != null && (bgbVar.N(X1) || X1.self)) {
                        bgbVar.f(peerStories);
                        mgb mgbVar = bgbVar.k;
                        mgbVar.b.a.b(new lgb(mgbVar, peerStories, b));
                    }
                    StringBuilder o = ct8.o(j, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    bg4.b(o.toString());
                    rv7.f(i).k(rv7.A5, new Object[0]);
                    return;
                }
                return;
            case 1:
                agb agbVar = (agb) this.c;
                long j2 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                bgb bgbVar2 = agbVar.N;
                zt3 zt3Var = bgbVar2.w;
                agbVar.d = true;
                dib dibVar = agbVar.c;
                if (dibVar.w) {
                    zt3Var.b(dibVar);
                }
                dibVar.w = false;
                dibVar.x = null;
                if (!dibVar.b0) {
                    ArrayList arrayList = zt3Var.b;
                    if (!dibVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            dib dibVar2 = (dib) obj;
                            if (dibVar2.g && dibVar2.f == storyItem.id) {
                                arrayList2.add(dibVar2);
                            }
                        }
                        zt3Var.c(arrayList2);
                        zt3Var.e(dibVar);
                        dibVar.b = Utilities.b.nextLong();
                        yt3 yt3Var = new yt3(dibVar);
                        dibVar.g = true;
                        yt3Var.G = true;
                        dibVar.e = j2;
                        yt3Var.I = j2;
                        int i3 = storyItem.id;
                        dibVar.f = i3;
                        yt3Var.H = i3;
                        long j3 = storyItem.expire_date * 1000;
                        dibVar.J = j3;
                        yt3Var.L = j3;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j4 = document.id;
                            dibVar.H = j4;
                            yt3Var.J = j4;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j5 = photo.id;
                                dibVar.I = j5;
                                yt3Var.K = j5;
                            }
                        }
                        arrayList.remove(dibVar);
                        arrayList.add(0, dibVar);
                        zt3Var.a(yt3Var);
                    }
                }
                if (agbVar.b) {
                    return;
                }
                bgbVar2.R = false;
                bgbVar2.S = null;
                return;
            case 2:
                ((mgb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                mgb mgbVar2 = (mgb) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                long j6 = this.b;
                zl7 zl7Var = mgbVar2.b;
                SQLiteDatabase sQLiteDatabase = zl7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j6 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    zl7Var.p(th, true);
                    return;
                }
            case 4:
                qgb qgbVar = (qgb) this.c;
                View view = (View) this.d;
                long j7 = this.b;
                view.invalidate();
                lj7.s1(qgbVar.a).O1().g0(j7, false);
                return;
            case 5:
                ((sjb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                z8c z8cVar = (z8c) this.c;
                long j8 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                z8cVar.c.put(j8, 0);
                if ((z8cVar.l(j8) != null ? r4.size() : 0L) >= tL_messages_savedDialogsNotModified.count) {
                    z8cVar.d.put(j8, 1);
                    z8cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j8, true).apply();
                }
                z8cVar.getNotificationCenter().k(rv7.v5, Long.valueOf(j8), Boolean.FALSE);
                return;
            case 7:
                z8c z8cVar2 = (z8c) this.c;
                long j9 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                z8cVar2.n.delete(j9);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    z8cVar2.f.k(j9, arrayList4);
                    z8cVar2.h.put(j9, System.currentTimeMillis());
                    z8cVar2.getNotificationCenter().k(rv7.v5, Long.valueOf(j9), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                z8c z8cVar3 = (z8c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j10 = this.b;
                to6 to6Var = z8cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    to6 to6Var2 = (to6) z8cVar3.b.f(j10);
                    if (to6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) to6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            to6Var.l(z8c.p(tL_forumTopic2.top_message, j10));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            to6Var.k(z8c.p(i5, j10), tL_forumTopic2);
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
                    z8cVar3.y(j10, true);
                }
                if (arrayList6 != null) {
                    z8cVar3.v(j10, arrayList6, null);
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
                qgc qgcVar = (qgc) this.c;
                Object obj2 = this.d;
                long j11 = this.b;
                fqc fqcVar = (fqc) qgcVar.c;
                String str = nmc.a;
                q94 q94Var = ((l94) fqcVar).a;
                zc3 zc3Var = q94Var.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 26, new l92(U, obj2, j11));
                if (q94Var.T == obj2) {
                    q94Var.m.e(26, new vu3((byte) 19));
                    return;
                }
                return;
            default:
                o9d o9dVar = (o9d) this.c;
                n9d n9dVar = (n9d) this.d;
                long j12 = this.b;
                if (((n9d) o9dVar.b) == n9dVar) {
                    l9d l9dVar = (l9d) o9dVar.d;
                    if (l9dVar != null) {
                        bm.r(l9dVar);
                        o9dVar.d = null;
                    }
                    synchronized (s9d.y) {
                        s9d s9dVar = s9d.A;
                        if (s9dVar != null) {
                            s9dVar.q();
                            s9d.A = null;
                        }
                    }
                    o9dVar.b = null;
                    n9dVar.c.run(j12);
                    o9dVar.r();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ifb(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
