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

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ffb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ffb(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        afc afcVar = (afc) this.c;
        long j = this.b;
        vec vecVar = (vec) this.d;
        synchronized (afcVar) {
            ArrayList arrayList = (ArrayList) afcVar.J.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(vecVar);
                if (arrayList.isEmpty()) {
                    afcVar.J.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = afcVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = vecVar.b;
        tL_messages_translateRichMessage.to_lang = afc.E(vecVar.d);
        int sendRequest = afcVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new af7((Object) afcVar, (Object) vecVar, j, (byte) 21));
        synchronized (afcVar) {
            vecVar.f = sendRequest;
        }
    }

    private final void b() {
        afc afcVar = (afc) this.c;
        long j = this.b;
        uec uecVar = (uec) this.d;
        synchronized (afcVar) {
            ArrayList arrayList = (ArrayList) afcVar.F.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(uecVar);
                if (arrayList.isEmpty()) {
                    afcVar.F.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = uecVar.c;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            xec xecVar = (xec) pair.first;
            xec xecVar2 = (xec) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = xecVar.a;
            if (tL_textWithEntities != null && (xecVar2 == null || xecVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            if (xecVar.b.size() != (xecVar2 == null ? 0 : xecVar2.b.size())) {
                ArrayList arrayList3 = xecVar.b;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = xecVar.c;
            if (tL_textWithEntities2 != null && (xecVar2 == null || xecVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = afc.E(uecVar.e);
        int sendRequest = afcVar.getConnectionsManager().sendRequest(tL_messages_translateText, new af7((Object) afcVar, (Object) uecVar, j, (byte) 20));
        synchronized (afcVar) {
            uecVar.h = sendRequest;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                yfb yfbVar = (yfb) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = yfbVar.a;
                yfbVar.C.remove(Long.valueOf(j));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    ij7.s1(i).k4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = ij7.s1(i).X1(Long.valueOf(j));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    yfbVar.i.k(ri3.n(peerStories.peer), peerStories);
                    if (X1 != null && (yfbVar.N(X1) || X1.self)) {
                        yfbVar.f(peerStories);
                        jgb jgbVar = yfbVar.k;
                        jgbVar.b.a.b(new igb(jgbVar, peerStories, b));
                    }
                    StringBuilder o = zs8.o(j, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    zf4.b(o.toString());
                    ov7.f(i).k(ov7.A5, new Object[0]);
                    return;
                }
                return;
            case 1:
                xfb xfbVar = (xfb) this.c;
                long j2 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                yfb yfbVar2 = xfbVar.N;
                xt3 xt3Var = yfbVar2.w;
                xfbVar.d = true;
                whb whbVar = xfbVar.c;
                if (whbVar.w) {
                    xt3Var.b(whbVar);
                }
                whbVar.w = false;
                whbVar.x = null;
                if (!whbVar.b0) {
                    ArrayList arrayList = xt3Var.b;
                    if (!whbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            whb whbVar2 = (whb) obj;
                            if (whbVar2.g && whbVar2.f == storyItem.id) {
                                arrayList2.add(whbVar2);
                            }
                        }
                        xt3Var.c(arrayList2);
                        xt3Var.e(whbVar);
                        whbVar.b = Utilities.b.nextLong();
                        wt3 wt3Var = new wt3(whbVar);
                        whbVar.g = true;
                        wt3Var.G = true;
                        whbVar.e = j2;
                        wt3Var.I = j2;
                        int i3 = storyItem.id;
                        whbVar.f = i3;
                        wt3Var.H = i3;
                        long j3 = storyItem.expire_date * 1000;
                        whbVar.J = j3;
                        wt3Var.L = j3;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j4 = document.id;
                            whbVar.H = j4;
                            wt3Var.J = j4;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j5 = photo.id;
                                whbVar.I = j5;
                                wt3Var.K = j5;
                            }
                        }
                        arrayList.remove(whbVar);
                        arrayList.add(0, whbVar);
                        xt3Var.a(wt3Var);
                    }
                }
                if (xfbVar.b) {
                    return;
                }
                yfbVar2.R = false;
                yfbVar2.S = null;
                return;
            case 2:
                ((jgb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                jgb jgbVar2 = (jgb) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                long j6 = this.b;
                wl7 wl7Var = jgbVar2.b;
                SQLiteDatabase sQLiteDatabase = wl7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j6 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    wl7Var.p(th, true);
                    return;
                }
            case 4:
                ngb ngbVar = (ngb) this.c;
                View view = (View) this.d;
                long j7 = this.b;
                view.invalidate();
                ij7.s1(ngbVar.a).O1().g0(j7, false);
                return;
            case 5:
                ((ljb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                s8c s8cVar = (s8c) this.c;
                long j8 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                s8cVar.c.put(j8, 0);
                if ((s8cVar.l(j8) != null ? r4.size() : 0L) >= tL_messages_savedDialogsNotModified.count) {
                    s8cVar.d.put(j8, 1);
                    s8cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j8, true).apply();
                }
                s8cVar.getNotificationCenter().k(ov7.v5, Long.valueOf(j8), Boolean.FALSE);
                return;
            case 7:
                s8c s8cVar2 = (s8c) this.c;
                long j9 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                s8cVar2.n.delete(j9);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    s8cVar2.f.k(j9, arrayList4);
                    s8cVar2.h.put(j9, System.currentTimeMillis());
                    s8cVar2.getNotificationCenter().k(ov7.v5, Long.valueOf(j9), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                s8c s8cVar3 = (s8c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j10 = this.b;
                ro6 ro6Var = s8cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    ro6 ro6Var2 = (ro6) s8cVar3.b.f(j10);
                    if (ro6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) ro6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            ro6Var.l(s8c.p(tL_forumTopic2.top_message, j10));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            ro6Var.k(s8c.p(i5, j10), tL_forumTopic2);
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
                    s8cVar3.y(j10, true);
                }
                if (arrayList6 != null) {
                    s8cVar3.v(j10, arrayList6, null);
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
                jgc jgcVar = (jgc) this.c;
                Object obj2 = this.d;
                long j11 = this.b;
                xpc xpcVar = (xpc) jgcVar.c;
                String str = gmc.a;
                o94 o94Var = ((j94) xpcVar).a;
                zc3 zc3Var = o94Var.s;
                ok U = zc3Var.U();
                zc3Var.V(U, 26, new l92(U, obj2, j11));
                if (o94Var.T == obj2) {
                    o94Var.m.e(26, new tu3((byte) 19));
                    return;
                }
                return;
            default:
                f9d f9dVar = (f9d) this.c;
                e9d e9dVar = (e9d) this.d;
                long j12 = this.b;
                if (((e9d) f9dVar.b) == e9dVar) {
                    c9d c9dVar = (c9d) f9dVar.d;
                    if (c9dVar != null) {
                        bm.r(c9dVar);
                        f9dVar.d = null;
                    }
                    synchronized (j9d.y) {
                        j9d j9dVar = j9d.A;
                        if (j9dVar != null) {
                            j9dVar.q();
                            j9d.A = null;
                        }
                    }
                    f9dVar.b = null;
                    e9dVar.c.run(j12);
                    f9dVar.r();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ffb(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
