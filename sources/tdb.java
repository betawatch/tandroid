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

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class tdb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tdb(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        hdc hdcVar = (hdc) this.c;
        long j = this.b;
        cdc cdcVar = (cdc) this.d;
        synchronized (hdcVar) {
            ArrayList arrayList = (ArrayList) hdcVar.J.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(cdcVar);
                if (arrayList.isEmpty()) {
                    hdcVar.J.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = hdcVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = cdcVar.b;
        tL_messages_translateRichMessage.to_lang = hdc.E(cdcVar.d);
        int sendRequest = hdcVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new de7((Object) hdcVar, (Object) cdcVar, j, (byte) 21));
        synchronized (hdcVar) {
            cdcVar.f = sendRequest;
        }
    }

    private final void b() {
        hdc hdcVar = (hdc) this.c;
        long j = this.b;
        bdc bdcVar = (bdc) this.d;
        synchronized (hdcVar) {
            ArrayList arrayList = (ArrayList) hdcVar.F.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(bdcVar);
                if (arrayList.isEmpty()) {
                    hdcVar.F.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = bdcVar.c;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            edc edcVar = (edc) pair.first;
            edc edcVar2 = (edc) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = edcVar.a;
            if (tL_textWithEntities != null && (edcVar2 == null || edcVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            if (edcVar.b.size() != (edcVar2 == null ? 0 : edcVar2.b.size())) {
                ArrayList arrayList3 = edcVar.b;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = edcVar.c;
            if (tL_textWithEntities2 != null && (edcVar2 == null || edcVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = hdc.E(bdcVar.e);
        int sendRequest = hdcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new de7((Object) hdcVar, (Object) bdcVar, j, (byte) 20));
        synchronized (hdcVar) {
            bdcVar.h = sendRequest;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                meb mebVar = (meb) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = mebVar.a;
                mebVar.C.remove(Long.valueOf(j));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    li7.s1(i).k4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = li7.s1(i).X1(Long.valueOf(j));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    mebVar.i.k(fi3.n(peerStories.peer), peerStories);
                    if (X1 != null && (mebVar.N(X1) || X1.self)) {
                        mebVar.f(peerStories);
                        xeb xebVar = mebVar.k;
                        xebVar.b.a.b(new web(xebVar, peerStories, b));
                    }
                    StringBuilder o = zr8.o(j, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    lf4.b(o.toString());
                    ru7.f(i).k(ru7.A5, new Object[0]);
                    return;
                }
                return;
            case 1:
                leb lebVar = (leb) this.c;
                long j2 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                meb mebVar2 = lebVar.N;
                jt3 jt3Var = mebVar2.w;
                lebVar.d = true;
                kgb kgbVar = lebVar.c;
                if (kgbVar.w) {
                    jt3Var.b(kgbVar);
                }
                kgbVar.w = false;
                kgbVar.x = null;
                if (!kgbVar.b0) {
                    ArrayList arrayList = jt3Var.b;
                    if (!kgbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            kgb kgbVar2 = (kgb) obj;
                            if (kgbVar2.g && kgbVar2.f == storyItem.id) {
                                arrayList2.add(kgbVar2);
                            }
                        }
                        jt3Var.c(arrayList2);
                        jt3Var.e(kgbVar);
                        kgbVar.b = Utilities.b.nextLong();
                        it3 it3Var = new it3(kgbVar);
                        kgbVar.g = true;
                        it3Var.G = true;
                        kgbVar.e = j2;
                        it3Var.I = j2;
                        int i3 = storyItem.id;
                        kgbVar.f = i3;
                        it3Var.H = i3;
                        long j3 = storyItem.expire_date * 1000;
                        kgbVar.J = j3;
                        it3Var.L = j3;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j4 = document.id;
                            kgbVar.H = j4;
                            it3Var.J = j4;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j5 = photo.id;
                                kgbVar.I = j5;
                                it3Var.K = j5;
                            }
                        }
                        arrayList.remove(kgbVar);
                        arrayList.add(0, kgbVar);
                        jt3Var.a(it3Var);
                    }
                }
                if (lebVar.b) {
                    return;
                }
                mebVar2.R = false;
                mebVar2.S = null;
                return;
            case 2:
                ((xeb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                xeb xebVar2 = (xeb) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                long j6 = this.b;
                zk7 zk7Var = xebVar2.b;
                SQLiteDatabase sQLiteDatabase = zk7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j6 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    zk7Var.p(th, true);
                    return;
                }
            case 4:
                bfb bfbVar = (bfb) this.c;
                View view = (View) this.d;
                long j7 = this.b;
                view.invalidate();
                li7.s1(bfbVar.a).O1().g0(j7, false);
                return;
            case 5:
                ((zhb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                z6c z6cVar = (z6c) this.c;
                long j8 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                z6cVar.c.put(j8, 0);
                if ((z6cVar.l(j8) != null ? r4.size() : 0L) >= tL_messages_savedDialogsNotModified.count) {
                    z6cVar.d.put(j8, 1);
                    z6cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j8, true).apply();
                }
                z6cVar.getNotificationCenter().k(ru7.v5, Long.valueOf(j8), Boolean.FALSE);
                return;
            case 7:
                z6c z6cVar2 = (z6c) this.c;
                long j9 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                z6cVar2.n.delete(j9);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    z6cVar2.f.k(j9, arrayList4);
                    z6cVar2.h.put(j9, System.currentTimeMillis());
                    z6cVar2.getNotificationCenter().k(ru7.v5, Long.valueOf(j9), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                z6c z6cVar3 = (z6c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j10 = this.b;
                vn6 vn6Var = z6cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    vn6 vn6Var2 = (vn6) z6cVar3.b.f(j10);
                    if (vn6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) vn6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            vn6Var.l(z6c.p(tL_forumTopic2.top_message, j10));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            vn6Var.k(z6c.p(i5, j10), tL_forumTopic2);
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
                    z6cVar3.y(j10, true);
                }
                if (arrayList6 != null) {
                    z6cVar3.v(j10, arrayList6, null);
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
                qec qecVar = (qec) this.c;
                Object obj2 = this.d;
                long j11 = this.b;
                eoc eocVar = (eoc) qecVar.c;
                String str = nkc.a;
                a94 a94Var = ((v84) eocVar).a;
                lc3 lc3Var = a94Var.s;
                nk U = lc3Var.U();
                lc3Var.V(U, 26, new l92(U, obj2, j11));
                if (a94Var.T == obj2) {
                    a94Var.m.e(26, new fu3((byte) 19));
                    return;
                }
                return;
            default:
                k7d k7dVar = (k7d) this.c;
                j7d j7dVar = (j7d) this.d;
                long j12 = this.b;
                if (((j7d) k7dVar.b) == j7dVar) {
                    h7d h7dVar = (h7d) k7dVar.d;
                    if (h7dVar != null) {
                        am.r(h7dVar);
                        k7dVar.d = null;
                    }
                    synchronized (o7d.y) {
                        o7d o7dVar = o7d.A;
                        if (o7dVar != null) {
                            o7dVar.q();
                            o7d.A = null;
                        }
                    }
                    k7dVar.b = null;
                    j7dVar.c.run(j12);
                    k7dVar.p();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ tdb(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
