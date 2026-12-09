// default package

import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.voip.VideoCapturerDevice;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.LaunchActivity;
import org.webrtc.CameraEnumerator;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes2.dex */
public final /* synthetic */ class g99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ g99(fib fibVar, TLRPC.Chat chat, ml7 ml7Var, long j) {
        this.a = (byte) 14;
        this.d = fibVar;
        this.e = chat;
        this.b = ml7Var;
        this.c = j;
    }

    private final void a() {
        f7c f7cVar = (f7c) this.d;
        TLObject tLObject = (TLObject) this.b;
        p8c p8cVar = (p8c) this.e;
        f7cVar.getClass();
        ArrayList arrayList = new ArrayList();
        e7c e7cVar = null;
        int i = 0;
        if (tLObject instanceof TLRPC.TL_messages_forumTopics) {
            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
            wn6 wn6Var = new wn6();
            for (int i2 = 0; i2 < tL_messages_forumTopics.messages.size(); i2++) {
                wn6Var.k(tL_messages_forumTopics.messages.get(i2).id, tL_messages_forumTopics.messages.get(i2));
            }
            f7cVar.getMessagesController().k4(tL_messages_forumTopics.users, false);
            f7cVar.getMessagesController().d4(tL_messages_forumTopics.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics.topics;
            long j = this.c;
            f7cVar.u(j, arrayList2, wn6Var, false, 2, -1);
            f7cVar.getMessagesStorage().E1(f7cVar.getConnectionsManager().getCurrentTime(), -j, (List) f7cVar.a.f(j), true);
            f7cVar.getMessagesStorage().l1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = tL_messages_forumTopics.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic f = f7cVar.f(j, tL_forumTopic2.id);
                if (f != null) {
                    tL_forumTopic2 = f;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = tL_messages_forumTopics.count;
            if (!tL_messages_forumTopics.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) k10.g(1, tL_messages_forumTopics.topics);
                TLRPC.Message message = (TLRPC.Message) wn6Var.f(tL_forumTopic3.top_message);
                e7cVar = new e7c();
                if (tL_messages_forumTopics.order_by_create_date) {
                    i = tL_forumTopic3.date;
                } else if (message != null) {
                    i = message.date;
                }
                e7cVar.a = i;
                e7cVar.b = tL_forumTopic3.top_message;
                e7cVar.c = tL_forumTopic3.id;
            }
            i = i4;
        }
        p8cVar.a(arrayList, e7cVar, Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:222:0x0656, code lost:
    
        if (r17 != null) goto L239;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x0658, code lost:
    
        r17.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x065b, code lost:
    
        bm.f3(new lf7((java.lang.Object) r15, (java.lang.Object) r11, (java.lang.Object) r2, (java.lang.Object) r8, (java.lang.Object) r1, (java.lang.Object) r45, (byte) 28));
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0671, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:265:0x062b, code lost:
    
        if (r17 != null) goto L239;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0653  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0677  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:306:0x0761  */
    /* JADX WARN: Removed duplicated region for block: B:369:0x0840  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        pa7 pa7Var;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        ArrayList arrayList;
        j1a j1aVar;
        int i;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor3;
        SQLiteCursor sQLiteCursor4;
        ArrayList arrayList3;
        i1a i1aVar;
        boolean z;
        SQLiteCursor sQLiteCursor5;
        ArrayList arrayList4;
        j1a j1aVar2;
        long j;
        SQLiteCursor queryFinalized;
        long j2;
        boolean z2;
        int i2;
        boolean z3;
        boolean z4;
        TLRPC.ChatParticipants chatParticipants;
        ArrayList<TLRPC.ChatParticipant> arrayList5;
        byte b = this.a;
        TL_stories.StoryItem storyItem = null;
        long j3 = this.c;
        int i3 = 0;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                i99 i99Var = (i99) obj3;
                ml7 ml7Var = (ml7) obj2;
                h99 h99Var = (h99) obj;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    sQLiteCursor = ml7Var.b.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", Integer.valueOf(h99Var.a));
                    try {
                        try {
                            if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                pa7Var = null;
                            } else {
                                TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                TLdeserialize.send_state = sQLiteCursor.intValue(1);
                                TLdeserialize.readAttachPath(byteBufferValue, j3);
                                byteBufferValue.reuse();
                                TLdeserialize.id = sQLiteCursor.intValue(2);
                                TLdeserialize.date = sQLiteCursor.intValue(3);
                                TLdeserialize.flags |= TLObject.FLAG_30;
                                TLdeserialize.quick_reply_shortcut_id = sQLiteCursor.intValue(4);
                                TLdeserialize.ttl = sQLiteCursor.intValue(5);
                                ml7.d(TLdeserialize, arrayList6, arrayList7, null);
                                pa7Var = new pa7(i99Var.a, TLdeserialize, false, true);
                            }
                            sQLiteCursor.dispose();
                            pa7 pa7Var2 = pa7Var;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            if (!arrayList7.isEmpty()) {
                                ml7Var.R(TextUtils.join(",", arrayList7), arrayList9);
                            }
                            if (!arrayList6.isEmpty()) {
                                ml7Var.m0(arrayList6, arrayList8, false);
                            }
                            bm.f3(new ww7(i99Var, arrayList8, arrayList9, h99Var, pa7Var2, (byte) 15));
                        } catch (Exception e) {
                            e = e;
                            mf4.g(e, true);
                            if (sQLiteCursor == null) {
                                return;
                            }
                            sQLiteCursor.dispose();
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (sQLiteCursor != null) {
                            sQLiteCursor.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteCursor = null;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                sQLiteCursor.dispose();
                return;
            case 1:
                k1a k1aVar = (k1a) obj3;
                ml7 ml7Var2 = (ml7) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                SQLiteDatabase sQLiteDatabase = ml7Var2.b;
                ArrayList arrayList11 = new ArrayList();
                wn6 wn6Var = new wn6();
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList13 = new ArrayList();
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                ArrayList arrayList17 = new ArrayList();
                int i4 = 0;
                SQLiteCursor sQLiteCursor6 = null;
                while (i4 < arrayList10.size()) {
                    try {
                        try {
                            j1aVar = (j1a) arrayList10.get(i4);
                            i = i4;
                            arrayList = arrayList16;
                            arrayList2 = arrayList10;
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            sQLiteCursor2 = sQLiteCursor6;
                            try {
                                try {
                                    sQLiteCursor6 = sQLiteDatabase.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = ? AND topic_id = ? ORDER BY mid DESC LIMIT 1", Long.valueOf(j3), Long.valueOf(j1aVar.a));
                                    if (sQLiteCursor6.next()) {
                                        sQLiteCursor6.intValue(0);
                                        NativeByteBuffer byteBufferValue2 = sQLiteCursor6.byteBufferValue(1);
                                        TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(true), true);
                                        ml7.d(TLdeserialize2, arrayList12, arrayList13, arrayList14);
                                        wn6Var.k(j1aVar.a, TLdeserialize2);
                                    } else {
                                        arrayList11.add(Long.valueOf(j1aVar.a));
                                    }
                                    sQLiteCursor6.dispose();
                                    i4 = i + 1;
                                    arrayList10 = arrayList2;
                                    arrayList16 = arrayList;
                                } catch (Exception e3) {
                                    e = e3;
                                    arrayList16 = arrayList;
                                    sQLiteCursor6 = sQLiteCursor2;
                                    mf4.g(e, true);
                                    if (sQLiteCursor6 != null) {
                                        sQLiteCursor6.dispose();
                                    }
                                    bm.f3(new lf7((Object) k1aVar, (Object) arrayList15, (Object) arrayList16, (Object) arrayList17, (Object) arrayList11, (Object) wn6Var, (byte) 29));
                                    return;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                sQLiteCursor6 = sQLiteCursor2;
                                if (sQLiteCursor6 != null) {
                                    sQLiteCursor6.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            arrayList16 = arrayList;
                            mf4.g(e, true);
                            if (sQLiteCursor6 != null) {
                            }
                            bm.f3(new lf7((Object) k1aVar, (Object) arrayList15, (Object) arrayList16, (Object) arrayList17, (Object) arrayList11, (Object) wn6Var, (byte) 29));
                            return;
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                }
                sQLiteCursor2 = sQLiteCursor6;
                arrayList = arrayList16;
                if (!arrayList12.isEmpty()) {
                    ml7Var2.m0(arrayList12, arrayList15, false);
                }
                if (arrayList13.isEmpty()) {
                    arrayList16 = arrayList;
                } else {
                    arrayList16 = arrayList;
                    try {
                        ml7Var2.R(TextUtils.join(",", arrayList13), arrayList16);
                    } catch (Exception e6) {
                        e = e6;
                        sQLiteCursor6 = sQLiteCursor2;
                        mf4.g(e, true);
                        if (sQLiteCursor6 != null) {
                        }
                        bm.f3(new lf7((Object) k1aVar, (Object) arrayList15, (Object) arrayList16, (Object) arrayList17, (Object) arrayList11, (Object) wn6Var, (byte) 29));
                        return;
                    }
                }
                if (!arrayList14.isEmpty()) {
                    ml7Var2.M(TextUtils.join(",", arrayList14), arrayList17);
                }
                if (sQLiteCursor2 != null) {
                    sQLiteCursor2.dispose();
                }
                bm.f3(new lf7((Object) k1aVar, (Object) arrayList15, (Object) arrayList16, (Object) arrayList17, (Object) arrayList11, (Object) wn6Var, (byte) 29));
                return;
            case 2:
                k1a k1aVar2 = (k1a) obj3;
                ml7 ml7Var3 = (ml7) obj2;
                i1a i1aVar2 = (i1a) obj;
                SQLiteDatabase sQLiteDatabase2 = ml7Var3.b;
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = new ArrayList();
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                ArrayList arrayList22 = new ArrayList();
                ArrayList arrayList23 = new ArrayList();
                ArrayList arrayList24 = new ArrayList();
                try {
                    try {
                        i1aVar = i1aVar2;
                    } catch (Exception e7) {
                        e = e7;
                        arrayList3 = arrayList23;
                        i1aVar = i1aVar2;
                    }
                    try {
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT did, date, last_mid, pinned, flags, folder_id, last_mid_group, count, unread_count, max_read_id, read_outbox FROM saved_dialogs WHERE forumChatId = ? ORDER BY pinned ASC, date DESC", 0);
                        sQLiteCursor4 = null;
                        while (queryFinalized2.next()) {
                            try {
                                try {
                                    try {
                                        j1aVar2 = new j1a();
                                        j = j3;
                                        j1aVar2.a = queryFinalized2.longValue(0);
                                        j1aVar2.j = queryFinalized2.intValue(1);
                                        j1aVar2.c = queryFinalized2.intValue(2);
                                        j1aVar2.k = queryFinalized2.intValue(3);
                                        j1aVar2.i = (queryFinalized2.intValue(4) & 1) != 0;
                                        j1aVar2.b = j1aVar2.k != 999;
                                        j1aVar2.e = queryFinalized2.intValue(7);
                                        j1aVar2.f = queryFinalized2.longValue(8);
                                        j1aVar2.g = queryFinalized2.longValue(9);
                                        j1aVar2.h = queryFinalized2.longValue(10);
                                        long j4 = j1aVar2.a;
                                        if (j4 < 0) {
                                            try {
                                                arrayList20.add(Long.valueOf(-j4));
                                            } catch (Throwable th5) {
                                                th = th5;
                                                sQLiteCursor3 = queryFinalized2;
                                                if (sQLiteCursor3 != null) {
                                                    sQLiteCursor3.dispose();
                                                }
                                                if (sQLiteCursor4 != null) {
                                                    sQLiteCursor4.dispose();
                                                }
                                                throw th;
                                            }
                                        } else {
                                            arrayList19.add(Long.valueOf(j4));
                                        }
                                        arrayList4 = arrayList23;
                                        try {
                                            sQLiteCursor5 = queryFinalized2;
                                            try {
                                                try {
                                                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_topics WHERE uid = ? AND mid = ? AND topic_id = ?", Long.valueOf(j), Integer.valueOf(j1aVar2.c), Long.valueOf(j1aVar2.a));
                                                } catch (Exception e8) {
                                                    e = e8;
                                                }
                                            } catch (Throwable th6) {
                                                th = th6;
                                            }
                                        } catch (Exception e9) {
                                            e = e9;
                                            sQLiteCursor5 = queryFinalized2;
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        sQLiteCursor5 = queryFinalized2;
                                        arrayList4 = arrayList23;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    sQLiteCursor5 = queryFinalized2;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                sQLiteCursor5 = queryFinalized2;
                                arrayList3 = arrayList23;
                            }
                            try {
                                if (queryFinalized.next()) {
                                    NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(0);
                                    TLRPC.Message TLdeserialize3 = TLRPC.Message.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(true), true);
                                    ml7.d(TLdeserialize3, arrayList19, arrayList20, arrayList21);
                                    j1aVar2.d = new pa7(k1aVar2.a, TLdeserialize3, null, null, null, null, null, false, false, 0L, false, false, true, 0);
                                }
                                queryFinalized.dispose();
                                arrayList18.add(j1aVar2);
                                sQLiteCursor4 = queryFinalized;
                                arrayList23 = arrayList4;
                                j3 = j;
                                queryFinalized2 = sQLiteCursor5;
                            } catch (Exception e12) {
                                e = e12;
                                sQLiteCursor4 = queryFinalized;
                                arrayList3 = arrayList4;
                                z = true;
                                mf4.g(e, z);
                                if (sQLiteCursor5 != null) {
                                }
                            } catch (Throwable th8) {
                                th = th8;
                                sQLiteCursor4 = queryFinalized;
                                sQLiteCursor3 = sQLiteCursor5;
                                if (sQLiteCursor3 != null) {
                                }
                                if (sQLiteCursor4 != null) {
                                }
                                throw th;
                            }
                        }
                        sQLiteCursor5 = queryFinalized2;
                        arrayList4 = arrayList23;
                        if (!arrayList19.isEmpty()) {
                            ml7Var3.m0(arrayList19, arrayList22, false);
                        }
                        if (!arrayList20.isEmpty()) {
                            arrayList3 = arrayList4;
                            try {
                                ml7Var3.R(TextUtils.join(",", arrayList20), arrayList3);
                            } catch (Exception e13) {
                                e = e13;
                                z = true;
                                mf4.g(e, z);
                                if (sQLiteCursor5 != null) {
                                    sQLiteCursor5.dispose();
                                    break;
                                }
                            }
                        } else {
                            arrayList3 = arrayList4;
                        }
                        if (!arrayList21.isEmpty()) {
                            ml7Var3.M(TextUtils.join(",", arrayList21), arrayList24);
                        }
                        sQLiteCursor5.dispose();
                        break;
                    } catch (Exception e14) {
                        e = e14;
                        arrayList3 = arrayList23;
                        z = true;
                        sQLiteCursor4 = null;
                        sQLiteCursor5 = null;
                        mf4.g(e, z);
                        if (sQLiteCursor5 != null) {
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    sQLiteCursor3 = null;
                    sQLiteCursor4 = null;
                }
                break;
            case 3:
                h3b h3bVar = (h3b) obj3;
                ((boolean[]) obj2)[0] = true;
                h3bVar.b2.setLoading(false);
                h3bVar.f1(j3, (glc) obj);
                return;
            case 4:
                h3b h3bVar2 = (h3b) obj3;
                glc glcVar = (glc) obj;
                if (((s5b) obj2).e) {
                    h3bVar2.f1(j3, glcVar);
                    return;
                }
                e41 Q = h3bVar2.j().Q(R.raw.error, 36, kh6.a0(null, null, 2131743466, "NO_BALANCE"));
                Q.u = true;
                Q.j();
                return;
            case 5:
                zg2 e15 = zg2.e(((h3b) obj3).a);
                qxb qxbVar = new qxb(null, ((TL_stars.TL_starGiftUnique) obj2).slug);
                long j5 = this.c;
                e15.q(j5, qxbVar, null, true);
                ((bm3) obj).presentFragment(kw1.ga(j5), true);
                return;
            case 6:
                ((s5b) obj2).c0((pa7) obj, ((v3b) obj3).a, this.c, true, true, null);
                return;
            case 7:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                m41 b0 = m41.b0((kw1) obj3);
                TLRPC.Document document = ((TL_stars.StarGift) obj2).sticker;
                String M0 = kh6.M0(2131744699, null);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = bm.V2(kh6.G((int) j3, "StarsGiftCompletedText", new Object[0]));
                }
                b0.s(document, M0, spannableStringBuilder).k(true);
                return;
            case 8:
                ((s5b) obj3).g0((LaunchActivity) obj2, j3, (String) obj);
                return;
            case 9:
                s5b s5bVar = (s5b) obj3;
                TLObject tLObject = (TLObject) obj2;
                glc glcVar2 = (glc) obj;
                if (!(tLObject instanceof TL_stars.starGiftUpgradePreview)) {
                    glcVar2.a(null);
                    return;
                }
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) tLObject;
                s5bVar.M.put(Long.valueOf(j3), stargiftupgradepreview);
                glcVar2.a(stargiftupgradepreview);
                return;
            case 10:
                reb rebVar = (reb) obj3;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList25 = rebVar.h;
                ArrayList arrayList26 = rebVar.g;
                int i5 = rebVar.a;
                StringBuilder sb = new StringBuilder("StoriesController update stories for dialog ");
                long j6 = this.c;
                sb.append(j6);
                mf4.b(sb.toString());
                rebVar.q0(j6, Collections.singletonList(tL_updateStory.story), false);
                rebVar.o0(j6, Collections.singletonList(tL_updateStory.story), true);
                wn6 wn6Var2 = rebVar.i;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) wn6Var2.f(j6);
                ArrayList arrayList27 = new ArrayList();
                int i6 = rebVar.u;
                TL_stories.StoryItem storyItem2 = tL_updateStory.story;
                if (peerStories != null) {
                    if (storyItem2 instanceof TL_stories.TL_storyItemDeleted) {
                        j2 = j6;
                        cx7.l0.b(new sw7(cx7.n(i5), j6, storyItem2.id, (byte) 0));
                    } else {
                        j2 = j6;
                    }
                    int i7 = 0;
                    while (true) {
                        if (i7 >= peerStories.stories.size()) {
                            z3 = false;
                        } else if (peerStories.stories.get(i7).id == storyItem2.id) {
                            boolean z5 = storyItem2 instanceof TL_stories.TL_storyItemDeleted;
                            ArrayList<TL_stories.StoryItem> arrayList28 = peerStories.stories;
                            if (z5) {
                                arrayList28.remove(i7);
                                k10.q(storyItem2.id, new StringBuilder("StoriesController remove story id="));
                                z3 = true;
                                z4 = true;
                            } else {
                                TL_stories.StoryItem storyItem3 = arrayList28.get(i7);
                                storyItem2 = reb.e(storyItem3, storyItem2);
                                arrayList27.add(storyItem2);
                                peerStories.stories.set(i7, storyItem2);
                                if (storyItem2.attachPath == null) {
                                    storyItem2.attachPath = storyItem3.attachPath;
                                }
                                if (storyItem2.firstFramePath == null) {
                                    storyItem2.firstFramePath = storyItem3.firstFramePath;
                                }
                                k10.q(storyItem2.id, new StringBuilder("StoriesController update story id="));
                                z3 = true;
                            }
                        } else {
                            i7++;
                        }
                    }
                    z4 = false;
                    if (z3) {
                        z2 = false;
                    } else {
                        if (storyItem2 instanceof TL_stories.TL_storyItemDeleted) {
                            mf4.b("StoriesController can't add new story DELETED");
                            return;
                        }
                        if (hfb.w(i5, storyItem2)) {
                            mf4.b("StoriesController can't add new story isExpired");
                            return;
                        }
                        if (j2 > 0 && (user == null || (!user.self && !rebVar.N(user)))) {
                            mf4.b("StoriesController can't add new story user is not contact");
                            return;
                        }
                        arrayList27.add(storyItem2);
                        peerStories.stories.add(storyItem2);
                        mf4.b("StoriesController add new story id=" + storyItem2.id + " total stories count " + peerStories.stories.size());
                        rebVar.Y(j2, storyItem2);
                        rebVar.f(peerStories);
                        z2 = true;
                        z4 = true;
                    }
                    if (z4) {
                        if (!peerStories.stories.isEmpty() || rebVar.L(j2)) {
                            Collections.sort(peerStories.stories, reb.X);
                        } else {
                            arrayList26.remove(peerStories);
                            arrayList25.remove(peerStories);
                            wn6Var2.l(gi3.n(peerStories.peer));
                            rebVar.u--;
                        }
                    }
                    if (i6 != rebVar.u) {
                        rebVar.l.edit().putInt("total_stores", rebVar.u).apply();
                    }
                    rebVar.u(arrayList26);
                    rebVar.u(arrayList25);
                    if (z2) {
                        if (tL_updateStory.story instanceof TL_stories.TL_storyItemDeleted) {
                            i2 = 0;
                            dv7.f(i5).k(dv7.B5, Long.valueOf(j2), Integer.valueOf(tL_updateStory.story.id));
                        } else {
                            i2 = 0;
                        }
                        dv7.f(i5).k(dv7.A5, new Object[i2]);
                    }
                    xi7.s1(i5).B();
                    return;
                }
                j2 = j6;
                if (storyItem2 instanceof TL_stories.TL_storyItemDeleted) {
                    mf4.b("StoriesController can't add user " + j2 + " with new story DELETED");
                    return;
                }
                if (hfb.w(i5, storyItem2)) {
                    mf4.b("StoriesController can't add user " + j2 + " with new story isExpired");
                    return;
                }
                if (j2 > 0 && (user == null || (!user.self && !rebVar.N(user)))) {
                    mf4.b("StoriesController can't add user cause is not contact");
                    return;
                }
                TL_stories.TL_peerStories tL_peerStories = new TL_stories.TL_peerStories();
                tL_peerStories.peer = tL_updateStory.peer;
                tL_peerStories.stories.add(tL_updateStory.story);
                k10.q(tL_updateStory.story.id, new StringBuilder("StoriesController add new user with story id="));
                long n = gi3.n(tL_peerStories.peer);
                rebVar.d0(n, tL_peerStories);
                if (n != njc.h(njc.t0).n) {
                    TLRPC.User X1 = xi7.s1(i5).X1(Long.valueOf(n));
                    rebVar.f(tL_peerStories);
                    if (X1 != null && !X1.stories_hidden) {
                        rebVar.Z(tL_peerStories);
                    }
                }
                mf4.b("StoriesController applyNewStories " + n);
                rebVar.q0(n, tL_peerStories.stories, false);
                rebVar.u = rebVar.u + 1;
                rebVar.Q(j2);
                z2 = true;
                if (i6 != rebVar.u) {
                }
                rebVar.u(arrayList26);
                rebVar.u(arrayList25);
                if (z2) {
                }
                xi7.s1(i5).B();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) obj2;
                o56 o56Var = (o56) obj;
                reb rebVar2 = ((beb) obj3).c;
                int i8 = rebVar2.a;
                if (tLObject2 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject2;
                    xi7.s1(i8).k4(tL_stories_peerStories.users, false);
                    xi7.s1(i8).d4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories2 = tL_stories_peerStories.stories;
                    if (peerStories2 != null) {
                        while (true) {
                            if (i3 < peerStories2.stories.size()) {
                                if (!(peerStories2.stories.get(i3).media instanceof TLRPC.TL_messageMediaVideoStream) || (peerStories2.stories.get(i3) instanceof TL_stories.TL_storyItemSkipped)) {
                                    i3++;
                                } else {
                                    wn6 wn6Var3 = rebVar2.E;
                                    storyItem = peerStories2.stories.get(i3);
                                    wn6Var3.k(j3, storyItem);
                                }
                            }
                        }
                    }
                }
                o56Var.a(storyItem);
                return;
            case 12:
                TLObject tLObject3 = (TLObject) obj2;
                glc glcVar3 = (glc) obj;
                reb rebVar3 = ((ceb) obj3).c;
                if (tLObject3 != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject3;
                    xi7.s1(rebVar3.a).k4(tL_stories_stories.users, false);
                    xi7.s1(rebVar3.a).d4(tL_stories_stories.chats, false);
                    if (tL_stories_stories.stories.size() > 0) {
                        wn6 wn6Var4 = rebVar3.E;
                        storyItem = tL_stories_stories.stories.get(0);
                        wn6Var4.k(j3, storyItem);
                    }
                }
                glcVar3.a(storyItem);
                return;
            case 13:
                long j7 = this.c;
                bm.g3(new ydb((gfb) obj3, (View) obj2, j7, (byte) 4), 500L);
                ((efb) obj).f(j7);
                return;
            case 14:
                fib fibVar = (fib) obj3;
                boolean T = we2.T((TLRPC.Chat) obj);
                long j8 = this.c;
                TLRPC.ChatFull G0 = ((ml7) obj2).G0(j8, T, true, true);
                if (G0 == null || (chatParticipants = G0.participants) == null || ((arrayList5 = chatParticipants.participants) != null && arrayList5.size() < G0.participants_count - 1)) {
                    bm.f3(new dr2((zu7) fibVar, T, j8, (byte) 3));
                    return;
                } else {
                    bm.f3(new ydb(fibVar, j8, G0, (byte) 5));
                    return;
                }
            case 15:
                a();
                return;
            case 16:
                x9c x9cVar = (x9c) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                ((wz5) obj2).v();
                TLRPC.User X12 = xi7.s1(x9cVar.e).X1(Long.valueOf(j3));
                if (X12 != null) {
                    kw1 kw1Var = x9cVar.s;
                    dk.q(kw1Var, -1, X12, chat, true, new q12((Object) x9cVar, j3, (byte) 14), kw1Var.getResourceProvider());
                    return;
                }
                return;
            case 17:
                x9c x9cVar2 = (x9c) obj3;
                ArrayList arrayList29 = (ArrayList) obj;
                x9cVar2.l0.removeAll((HashSet) obj2);
                x9cVar2.n();
                int size = arrayList29.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj4 = arrayList29.get(i9);
                    i9++;
                    long intValue = ((Integer) obj4).intValue();
                    if (j3 == intValue) {
                        x9cVar2.k(intValue, false);
                        return;
                    }
                }
                return;
            default:
                ((VideoCapturerDevice) obj3).lambda$init$3((CameraEnumerator) obj2, (String) obj, j3);
                return;
        }
    }

    public /* synthetic */ g99(Object obj, long j, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = tLObject;
        this.e = obj2;
    }

    public /* synthetic */ g99(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ g99(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
