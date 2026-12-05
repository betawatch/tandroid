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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class tcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ tcb(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        ncc nccVar = (ncc) this.c;
        long j = this.b;
        icc iccVar = (icc) this.d;
        synchronized (nccVar) {
            ArrayList arrayList = (ArrayList) nccVar.J.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(iccVar);
                if (arrayList.isEmpty()) {
                    nccVar.J.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateRichMessage tL_messages_translateRichMessage = new TLRPC.TL_messages_translateRichMessage();
        tL_messages_translateRichMessage.flags |= 1;
        tL_messages_translateRichMessage.peer = nccVar.getMessagesController().j1(j);
        tL_messages_translateRichMessage.id = iccVar.b;
        tL_messages_translateRichMessage.to_lang = ncc.E(iccVar.d);
        int sendRequest = nccVar.getConnectionsManager().sendRequest(tL_messages_translateRichMessage, new gd7((Object) nccVar, (Object) iccVar, j, (byte) 21));
        synchronized (nccVar) {
            iccVar.f = sendRequest;
        }
    }

    private final void b() {
        ncc nccVar = (ncc) this.c;
        long j = this.b;
        hcc hccVar = (hcc) this.d;
        synchronized (nccVar) {
            ArrayList arrayList = (ArrayList) nccVar.F.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(hccVar);
                if (arrayList.isEmpty()) {
                    nccVar.F.remove(Long.valueOf(j));
                }
            }
        }
        TLRPC.TL_messages_translateText tL_messages_translateText = new TLRPC.TL_messages_translateText();
        tL_messages_translateText.flags |= 2;
        ArrayList arrayList2 = hccVar.c;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            kcc kccVar = (kcc) pair.first;
            kcc kccVar2 = (kcc) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = kccVar.a;
            if (tL_textWithEntities != null && (kccVar2 == null || kccVar2.a == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities);
            }
            if (kccVar.b.size() != (kccVar2 == null ? 0 : kccVar2.b.size())) {
                ArrayList arrayList3 = kccVar.b;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    tL_messages_translateText.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = kccVar.c;
            if (tL_textWithEntities2 != null && (kccVar2 == null || kccVar2.c == null)) {
                tL_messages_translateText.text.add(tL_textWithEntities2);
            }
        }
        tL_messages_translateText.to_lang = ncc.E(hccVar.e);
        int sendRequest = nccVar.getConnectionsManager().sendRequest(tL_messages_translateText, new gd7((Object) nccVar, (Object) hccVar, j, (byte) 20));
        synchronized (nccVar) {
            hccVar.h = sendRequest;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                mdb mdbVar = (mdb) this.c;
                long j = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = mdbVar.a;
                mdbVar.C.remove(Long.valueOf(j));
                if (tLObject != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                    kh7.s1(i).k4(tL_stories_peerStories.users, false);
                    TLRPC.User X1 = kh7.s1(i).X1(Long.valueOf(j));
                    TL_stories.PeerStories peerStories = tL_stories_peerStories.stories;
                    mdbVar.i.k(uh3.n(peerStories.peer), peerStories);
                    if (X1 != null && (mdbVar.N(X1) || X1.self)) {
                        mdbVar.f(peerStories);
                        ydb ydbVar = mdbVar.k;
                        ydbVar.b.a.b(new wdb(ydbVar, peerStories, b));
                    }
                    StringBuilder o = xq8.o(j, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(tL_stories_peerStories.stories.stories.size());
                    ef4.b(o.toString());
                    rt7.f(i).k(rt7.A5, new Object[0]);
                    return;
                }
                return;
            case 1:
                ldb ldbVar = (ldb) this.c;
                long j2 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                mdb mdbVar2 = ldbVar.N;
                dt3 dt3Var = mdbVar2.w;
                ldbVar.d = true;
                lfb lfbVar = ldbVar.c;
                if (lfbVar.w) {
                    dt3Var.b(lfbVar);
                }
                lfbVar.w = false;
                lfbVar.x = null;
                if (!lfbVar.b0) {
                    ArrayList arrayList = dt3Var.b;
                    if (!lfbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            lfb lfbVar2 = (lfb) obj;
                            if (lfbVar2.g && lfbVar2.f == storyItem.id) {
                                arrayList2.add(lfbVar2);
                            }
                        }
                        dt3Var.c(arrayList2);
                        dt3Var.e(lfbVar);
                        lfbVar.b = Utilities.b.nextLong();
                        ct3 ct3Var = new ct3(lfbVar);
                        lfbVar.g = true;
                        ct3Var.G = true;
                        lfbVar.e = j2;
                        ct3Var.I = j2;
                        int i3 = storyItem.id;
                        lfbVar.f = i3;
                        ct3Var.H = i3;
                        long j3 = storyItem.expire_date * 1000;
                        lfbVar.J = j3;
                        ct3Var.L = j3;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j4 = document.id;
                            lfbVar.H = j4;
                            ct3Var.J = j4;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j5 = photo.id;
                                lfbVar.I = j5;
                                ct3Var.K = j5;
                            }
                        }
                        arrayList.remove(lfbVar);
                        arrayList.add(0, lfbVar);
                        dt3Var.a(ct3Var);
                    }
                }
                if (ldbVar.b) {
                    return;
                }
                mdbVar2.R = false;
                mdbVar2.S = null;
                return;
            case 2:
                ((ydb) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 3:
                ydb ydbVar2 = (ydb) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                long j6 = this.b;
                ak7 ak7Var = ydbVar2.b;
                SQLiteDatabase sQLiteDatabase = ak7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j6 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    ak7Var.p(th, true);
                    return;
                }
            case 4:
                ceb cebVar = (ceb) this.c;
                View view = (View) this.d;
                long j7 = this.b;
                view.invalidate();
                kh7.s1(cebVar.a).O1().g0(j7, false);
                return;
            case 5:
                ((ahb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 6:
                e6c e6cVar = (e6c) this.c;
                long j8 = this.b;
                TLRPC.TL_messages_savedDialogsNotModified tL_messages_savedDialogsNotModified = (TLRPC.TL_messages_savedDialogsNotModified) this.d;
                e6cVar.c.put(j8, 0);
                if ((e6cVar.l(j8) != null ? r4.size() : 0L) >= tL_messages_savedDialogsNotModified.count) {
                    e6cVar.d.put(j8, 1);
                    e6cVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j8, true).apply();
                }
                e6cVar.getNotificationCenter().k(rt7.v5, Long.valueOf(j8), Boolean.FALSE);
                return;
            case 7:
                e6c e6cVar2 = (e6c) this.c;
                long j9 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                e6cVar2.n.delete(j9);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    e6cVar2.f.k(j9, arrayList4);
                    e6cVar2.h.put(j9, System.currentTimeMillis());
                    e6cVar2.getNotificationCenter().k(rt7.v5, Long.valueOf(j9), Boolean.FALSE);
                    return;
                }
                return;
            case 8:
                e6c e6cVar3 = (e6c) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j10 = this.b;
                lm6 lm6Var = e6cVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    lm6 lm6Var2 = (lm6) e6cVar3.b.f(j10);
                    if (lm6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) lm6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            lm6Var.l(e6c.p(tL_forumTopic2.top_message, j10));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            lm6Var.k(e6c.p(i5, j10), tL_forumTopic2);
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
                    e6cVar3.y(j10, true);
                }
                if (arrayList6 != null) {
                    e6cVar3.v(j10, arrayList6, null);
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
                dkb dkbVar = (dkb) this.c;
                Object obj2 = this.d;
                long j11 = this.b;
                mnc mncVar = (mnc) dkbVar.c;
                String str = wjc.a;
                t84 t84Var = ((o84) mncVar).a;
                dc3 dc3Var = t84Var.s;
                ck U = dc3Var.U();
                dc3Var.V(U, 26, new e92(U, obj2, j11));
                if (t84Var.T == obj2) {
                    t84Var.m.e(26, new zt3((byte) 19));
                    return;
                }
                return;
            default:
                s6d s6dVar = (s6d) this.c;
                r6d r6dVar = (r6d) this.d;
                long j12 = this.b;
                if (((r6d) s6dVar.c) == r6dVar) {
                    p6d p6dVar = (p6d) s6dVar.e;
                    if (p6dVar != null) {
                        pl.r(p6dVar);
                        s6dVar.e = null;
                    }
                    synchronized (w6d.y) {
                        w6d w6dVar = w6d.A;
                        if (w6dVar != null) {
                            w6dVar.q();
                            w6d.A = null;
                        }
                    }
                    s6dVar.c = null;
                    r6dVar.c.run(j12);
                    s6dVar.L();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ tcb(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
