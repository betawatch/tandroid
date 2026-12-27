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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class oxa implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oxa(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    private final void a() {
        z7e z7eVar = (z7e) this.c;
        long j = this.b;
        u7e u7eVar = (u7e) this.d;
        synchronized (z7eVar) {
            ArrayList arrayList = (ArrayList) z7eVar.N.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(u7eVar);
                if (arrayList.isEmpty()) {
                    z7eVar.N.remove(Long.valueOf(j));
                }
            }
        }
        tad tadVar = new tad();
        tadVar.flags |= 1;
        tadVar.peer = z7eVar.getMessagesController().n1(j);
        tadVar.id = u7eVar.b;
        if (z7eVar.x.contains(Long.valueOf(j))) {
            tadVar.ref = "news";
        }
        tadVar.to_lang = z7e.F(u7eVar.d);
        int sendRequest = z7eVar.getConnectionsManager().sendRequest(tadVar, new kl7((Object) z7eVar, (Object) u7eVar, j, (byte) 21));
        synchronized (z7eVar) {
            u7eVar.f = sendRequest;
        }
    }

    private final void b() {
        z7e z7eVar = (z7e) this.c;
        long j = this.b;
        t7e t7eVar = (t7e) this.d;
        synchronized (z7eVar) {
            ArrayList arrayList = (ArrayList) z7eVar.J.get(Long.valueOf(j));
            if (arrayList != null) {
                arrayList.remove(t7eVar);
                if (arrayList.isEmpty()) {
                    z7eVar.J.remove(Long.valueOf(j));
                }
            }
        }
        uad uadVar = new uad();
        uadVar.flags |= 2;
        ArrayList arrayList2 = t7eVar.c;
        int size = arrayList2.size();
        int i = 0;
        while (i < size) {
            Object obj = arrayList2.get(i);
            i++;
            Pair pair = (Pair) obj;
            w7e w7eVar = (w7e) pair.first;
            w7e w7eVar2 = (w7e) pair.second;
            TLRPC.TL_textWithEntities tL_textWithEntities = w7eVar.a;
            if (tL_textWithEntities != null && (w7eVar2 == null || w7eVar2.a == null)) {
                uadVar.text.add(tL_textWithEntities);
            }
            if (w7eVar.b.size() != (w7eVar2 == null ? 0 : w7eVar2.b.size())) {
                ArrayList arrayList3 = w7eVar.b;
                int size2 = arrayList3.size();
                int i2 = 0;
                while (i2 < size2) {
                    Object obj2 = arrayList3.get(i2);
                    i2++;
                    uadVar.text.add(((TLRPC.PollAnswer) obj2).text);
                }
            }
            TLRPC.TL_textWithEntities tL_textWithEntities2 = w7eVar.c;
            if (tL_textWithEntities2 != null && (w7eVar2 == null || w7eVar2.c == null)) {
                uadVar.text.add(tL_textWithEntities2);
            }
        }
        if (z7eVar.x.contains(Long.valueOf(j))) {
            uadVar.ref = "news";
        }
        uadVar.to_lang = z7e.F(t7eVar.e);
        int sendRequest = z7eVar.getConnectionsManager().sendRequest(uadVar, new kl7((Object) z7eVar, (Object) t7eVar, j, (byte) 20));
        synchronized (z7eVar) {
            t7eVar.h = sendRequest;
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = 1;
        switch (this.a) {
            case 0:
                ((t0b) this.c).k1.presentFragment(qx1.qa(((hh7) this.d).i1(), this.b));
                return;
            case 1:
                hdb hdbVar = (hdb) this.c;
                e31 e31Var = (e31) this.d;
                long j = this.b;
                e31Var.c(false);
                hdbVar.z2((int) j, hdbVar.getContext(), true);
                return;
            case 2:
                hdb hdbVar2 = (hdb) this.c;
                long j2 = this.b;
                Runnable runnable = (Runnable) this.d;
                hdbVar2.z2((int) j2, hdbVar2.getContext(), true);
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 3:
                d01[] d01VarArr = (d01[]) this.c;
                long j3 = this.b;
                TL_stories.Boost boost = (TL_stories.Boost) this.d;
                d01 d01Var = d01VarArr[0];
                if (d01Var != null) {
                    d01Var.dismiss();
                }
                e T = LaunchActivity.T();
                if (T != null) {
                    T.presentFragment(qx1.qa(boost.giveaway_msg_id, j3));
                    return;
                }
                return;
            case 4:
                ((clb) this.c).L1((TLRPC.TL_messages_emojiGroups) this.d, this.b);
                return;
            case 5:
                nob nobVar = (nob) this.c;
                long j4 = this.b;
                TLObject tLObject = (TLObject) this.d;
                int i = nobVar.a;
                nobVar.C.remove(Long.valueOf(j4));
                if (tLObject != null) {
                    soc socVar = (soc) tLObject;
                    wp7.w1(i).q4(socVar.users, false);
                    TLRPC.User b2 = wp7.w1(i).b2(Long.valueOf(j4));
                    TL_stories.PeerStories peerStories = socVar.stories;
                    nobVar.i.k(cm3.n(peerStories.peer), peerStories);
                    if (b2 != null && (nobVar.N(b2) || b2.self)) {
                        nobVar.f(peerStories);
                        zob zobVar = nobVar.k;
                        zobVar.b.a.b(new xob(zobVar, peerStories, b));
                    }
                    StringBuilder o = g09.o(j4, "StoriesController processAllStoriesResponse dialogId=", " overwrite stories ");
                    o.append(socVar.stories.stories.size());
                    lk4.b(o.toString());
                    q28.f(i).k(q28.E5, new Object[0]);
                    return;
                }
                return;
            case 6:
                mob mobVar = (mob) this.c;
                long j5 = this.b;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.d;
                nob nobVar2 = mobVar.Q;
                qx3 qx3Var = nobVar2.w;
                mobVar.d = true;
                vqb vqbVar = mobVar.c;
                if (vqbVar.w) {
                    qx3Var.b(vqbVar);
                }
                vqbVar.w = false;
                vqbVar.x = null;
                if (!vqbVar.b0) {
                    ArrayList arrayList = qx3Var.b;
                    if (!vqbVar.u && storyItem.media != null) {
                        ArrayList arrayList2 = new ArrayList();
                        int size = arrayList.size();
                        int i2 = 0;
                        while (i2 < size) {
                            Object obj = arrayList.get(i2);
                            i2++;
                            vqb vqbVar2 = (vqb) obj;
                            if (vqbVar2.g && vqbVar2.f == storyItem.id) {
                                arrayList2.add(vqbVar2);
                            }
                        }
                        qx3Var.c(arrayList2);
                        qx3Var.e(vqbVar);
                        vqbVar.b = Utilities.b.nextLong();
                        px3 px3Var = new px3(vqbVar);
                        vqbVar.g = true;
                        px3Var.G = true;
                        vqbVar.e = j5;
                        px3Var.I = j5;
                        int i3 = storyItem.id;
                        vqbVar.f = i3;
                        px3Var.H = i3;
                        long j6 = storyItem.expire_date * 1000;
                        vqbVar.J = j6;
                        px3Var.L = j6;
                        TLRPC.MessageMedia messageMedia = storyItem.media;
                        TLRPC.Document document = messageMedia.document;
                        if (document != null) {
                            long j7 = document.id;
                            vqbVar.H = j7;
                            px3Var.J = j7;
                        } else {
                            TLRPC.Photo photo = messageMedia.photo;
                            if (photo != null) {
                                long j8 = photo.id;
                                vqbVar.I = j8;
                                px3Var.K = j8;
                            }
                        }
                        arrayList.remove(vqbVar);
                        arrayList.add(0, vqbVar);
                        qx3Var.a(px3Var);
                    }
                }
                if (mobVar.b) {
                    return;
                }
                nobVar2.R = false;
                nobVar2.S = null;
                return;
            case 7:
                ((zob) this.c).l(this.b, (TL_stories.StoryItem) this.d);
                return;
            case 8:
                zob zobVar2 = (zob) this.c;
                ArrayList arrayList3 = (ArrayList) this.d;
                long j9 = this.b;
                ms7 ms7Var = zobVar2.b;
                SQLiteDatabase sQLiteDatabase = ms7Var.b;
                try {
                    String join = TextUtils.join(", ", arrayList3);
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j9 + " AND story_id IN (" + join + ")").stepThis().dispose();
                    return;
                } catch (Throwable th) {
                    ms7Var.p(th, true);
                    return;
                }
            case 9:
                dpb dpbVar = (dpb) this.c;
                View view = (View) this.d;
                long j10 = this.b;
                view.invalidate();
                wp7.w1(dpbVar.a).S1().g0(j10, false);
                return;
            case 10:
                ((lsb) this.c).e(this.b, ((TLRPC.ChatFull) this.d).participants);
                return;
            case 11:
                h1e h1eVar = (h1e) this.c;
                long j11 = this.b;
                tlc tlcVar = (tlc) this.d;
                h1eVar.c.put(j11, 0);
                if ((h1eVar.m(j11) != null ? r4.size() : 0L) >= tlcVar.count) {
                    h1eVar.d.put(j11, 1);
                    h1eVar.getUserConfig().j().edit().putBoolean("topics_end_reached_" + j11, true).apply();
                }
                h1eVar.getNotificationCenter().k(q28.z5, Long.valueOf(j11), Boolean.FALSE);
                return;
            case 12:
                h1e h1eVar2 = (h1e) this.c;
                long j12 = this.b;
                TLObject tLObject2 = (TLObject) this.d;
                h1eVar2.n.delete(j12);
                if (tLObject2 instanceof TLRPC.TL_messages_forumTopics) {
                    ArrayList<Long> arrayList4 = ((TLRPC.TL_messages_forumTopics) tLObject2).top_icons;
                    if (arrayList4 == null) {
                        arrayList4 = new ArrayList<>();
                    }
                    h1eVar2.f.k(j12, arrayList4);
                    h1eVar2.h.put(j12, System.currentTimeMillis());
                    h1eVar2.getNotificationCenter().k(q28.z5, Long.valueOf(j12), Boolean.FALSE);
                    return;
                }
                return;
            case 13:
                h1e h1eVar3 = (h1e) this.c;
                ArrayList arrayList5 = (ArrayList) this.d;
                long j13 = this.b;
                dv6 dv6Var = h1eVar3.e;
                ArrayList arrayList6 = null;
                boolean z = false;
                for (int i4 = 0; i4 < arrayList5.size(); i4++) {
                    TLRPC.TL_forumTopic tL_forumTopic = (TLRPC.TL_forumTopic) arrayList5.get(i4);
                    dv6 dv6Var2 = (dv6) h1eVar3.b.f(j13);
                    if (dv6Var2 != null) {
                        TLRPC.TL_forumTopic tL_forumTopic2 = (TLRPC.TL_forumTopic) dv6Var2.f(tL_forumTopic.id);
                        if (tL_forumTopic2 != null && tL_forumTopic.top_message != -1 && tL_forumTopic.topMessage != null) {
                            dv6Var.l(h1e.q(tL_forumTopic2.top_message, j13));
                            TLRPC.Message message = tL_forumTopic.topMessage;
                            int i5 = message.id;
                            tL_forumTopic2.top_message = i5;
                            tL_forumTopic2.topMessage = message;
                            tL_forumTopic2.groupedMessages = tL_forumTopic.groupedMessages;
                            dv6Var.k(h1e.q(i5, j13), tL_forumTopic2);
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
                    h1eVar3.z(j13, true);
                }
                if (arrayList6 != null) {
                    h1eVar3.w(j13, arrayList6, null);
                    return;
                }
                return;
            case 14:
                a();
                return;
            case 15:
                b();
                return;
            case 16:
                ((VideoCapturerDevice) this.c).lambda$init$5(this.b, (String) this.d);
                return;
            case 17:
                ((VideoCapturerDevice) this.c).lambda$init$2(this.b, (Point) this.d);
                return;
            case 18:
                ((VideoFramesRewinder) this.c).lambda$new$1((ArrayList) this.d, this.b);
                return;
            case 19:
                m7b m7bVar = (m7b) this.c;
                Object obj2 = this.d;
                long j14 = this.b;
                oke okeVar = (oke) m7bVar.c;
                String str = ufe.a;
                sd4 sd4Var = ((md4) okeVar).a;
                ef3 ef3Var = sd4Var.s;
                nl U = ef3Var.U();
                ef3Var.V(U, 26, new db2(U, obj2, j14));
                if (sd4Var.T == obj2) {
                    sd4Var.m.e(26, new av3((byte) 24));
                    return;
                }
                return;
            default:
                e4f e4fVar = (e4f) this.c;
                d4f d4fVar = (d4f) this.d;
                long j15 = this.b;
                if (((d4f) e4fVar.c) == d4fVar) {
                    b4f b4fVar = (b4f) e4fVar.e;
                    if (b4fVar != null) {
                        an.r(b4fVar);
                        e4fVar.e = null;
                    }
                    synchronized (i4f.y) {
                        i4f i4fVar = i4f.A;
                        if (i4fVar != null) {
                            i4fVar.q();
                            i4f.A = null;
                        }
                    }
                    e4fVar.c = null;
                    d4fVar.c.run(j15);
                    e4fVar.L();
                    return;
                }
                return;
        }
    }

    public /* synthetic */ oxa(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
