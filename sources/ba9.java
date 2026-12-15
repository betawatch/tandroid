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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ba9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ba9(sjb sjbVar, TLRPC.Chat chat, zl7 zl7Var, long j) {
        this.a = (byte) 14;
        this.d = sjbVar;
        this.e = chat;
        this.b = zl7Var;
        this.c = j;
    }

    private final void a() {
        z8c z8cVar = (z8c) this.d;
        TLObject tLObject = (TLObject) this.b;
        hac hacVar = (hac) this.e;
        z8cVar.getClass();
        ArrayList arrayList = new ArrayList();
        y8c y8cVar = null;
        int i = 0;
        if (tLObject instanceof TLRPC.TL_messages_forumTopics) {
            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
            to6 to6Var = new to6();
            for (int i2 = 0; i2 < tL_messages_forumTopics.messages.size(); i2++) {
                to6Var.k(tL_messages_forumTopics.messages.get(i2).id, tL_messages_forumTopics.messages.get(i2));
            }
            z8cVar.getMessagesController().k4(tL_messages_forumTopics.users, false);
            z8cVar.getMessagesController().d4(tL_messages_forumTopics.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics.topics;
            long j = this.c;
            z8cVar.u(j, arrayList2, to6Var, false, 2, -1);
            z8cVar.getMessagesStorage().G1(z8cVar.getConnectionsManager().getCurrentTime(), -j, (List) z8cVar.a.f(j), true);
            z8cVar.getMessagesStorage().n1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = tL_messages_forumTopics.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic f = z8cVar.f(j, tL_forumTopic2.id);
                if (f != null) {
                    tL_forumTopic2 = f;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = tL_messages_forumTopics.count;
            if (!tL_messages_forumTopics.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) o40.h(1, tL_messages_forumTopics.topics);
                TLRPC.Message message = (TLRPC.Message) to6Var.f(tL_forumTopic3.top_message);
                y8cVar = new y8c();
                if (tL_messages_forumTopics.order_by_create_date) {
                    i = tL_forumTopic3.date;
                } else if (message != null) {
                    i = message.date;
                }
                y8cVar.a = i;
                y8cVar.b = tL_forumTopic3.top_message;
                y8cVar.c = tL_forumTopic3.id;
            }
            i = i4;
        }
        hacVar.a(arrayList, y8cVar, Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:222:0x0658, code lost:
    
        if (r17 != null) goto L238;
     */
    /* JADX WARN: Code restructure failed: missing block: B:223:0x065a, code lost:
    
        r17.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:224:0x065d, code lost:
    
        bm.f3(new zf7((java.lang.Object) r3, (java.lang.Object) r2, (java.lang.Object) r15, (java.lang.Object) r8, (java.lang.Object) r7, (java.lang.Object) r45, (byte) 28));
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x066f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:264:0x062d, code lost:
    
        if (r17 != null) goto L238;
     */
    /* JADX WARN: Removed duplicated region for block: B:106:0x038d  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x03a6  */
    /* JADX WARN: Removed duplicated region for block: B:221:0x0655  */
    /* JADX WARN: Removed duplicated region for block: B:231:0x0675  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:305:0x075f  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x083e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        ab7 ab7Var;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        ArrayList arrayList;
        j2a j2aVar;
        int i;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor3;
        SQLiteCursor sQLiteCursor4;
        ArrayList arrayList3;
        i2a i2aVar;
        boolean z;
        SQLiteCursor sQLiteCursor5;
        ArrayList arrayList4;
        j2a j2aVar2;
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
        SQLiteCursor sQLiteCursor6 = null;
        r8 = null;
        TL_stories.StoryItem storyItem = null;
        r8 = null;
        r8 = null;
        TL_stories.StoryItem storyItem2 = null;
        long j3 = this.c;
        int i3 = 0;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                da9 da9Var = (da9) obj3;
                zl7 zl7Var = (zl7) obj2;
                ca9 ca9Var = (ca9) obj;
                try {
                    try {
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sQLiteCursor = zl7Var.b.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", Integer.valueOf(ca9Var.a));
                        try {
                            if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                ab7Var = null;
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
                                zl7.d(TLdeserialize, arrayList6, arrayList7, null);
                                ab7Var = new ab7(da9Var.a, TLdeserialize, false, true);
                            }
                            sQLiteCursor.dispose();
                            ab7 ab7Var2 = ab7Var;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            if (!arrayList7.isEmpty()) {
                                zl7Var.R(TextUtils.join(",", arrayList7), arrayList9);
                            }
                            if (!arrayList6.isEmpty()) {
                                zl7Var.m0(arrayList6, arrayList8, false);
                            }
                            bm.f3(new b98((Object) da9Var, (Object) arrayList8, (Object) arrayList9, (Object) ca9Var, (Object) ab7Var2, (byte) 14));
                        } catch (Exception e) {
                            e = e;
                            bg4.g(e, true);
                            if (sQLiteCursor == null) {
                                return;
                            }
                            sQLiteCursor.dispose();
                            return;
                        }
                    } catch (Throwable th) {
                        th = th;
                        if (sQLiteCursor6 != null) {
                            sQLiteCursor6.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    sQLiteCursor6 = null;
                    if (sQLiteCursor6 != null) {
                    }
                    throw th;
                }
                sQLiteCursor.dispose();
                return;
            case 1:
                k2a k2aVar = (k2a) obj3;
                zl7 zl7Var2 = (zl7) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                SQLiteDatabase sQLiteDatabase = zl7Var2.b;
                ArrayList arrayList11 = new ArrayList();
                to6 to6Var = new to6();
                ArrayList arrayList12 = new ArrayList();
                ArrayList arrayList13 = new ArrayList();
                ArrayList arrayList14 = new ArrayList();
                ArrayList arrayList15 = new ArrayList();
                ArrayList arrayList16 = new ArrayList();
                ArrayList arrayList17 = new ArrayList();
                int i4 = 0;
                SQLiteCursor sQLiteCursor7 = null;
                while (i4 < arrayList10.size()) {
                    try {
                        try {
                            j2aVar = (j2a) arrayList10.get(i4);
                            i = i4;
                            arrayList = arrayList16;
                            arrayList2 = arrayList10;
                        } catch (Exception e3) {
                            e = e3;
                        }
                        try {
                            sQLiteCursor2 = sQLiteCursor7;
                            try {
                                try {
                                    sQLiteCursor7 = sQLiteDatabase.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = ? AND topic_id = ? ORDER BY mid DESC LIMIT 1", Long.valueOf(j3), Long.valueOf(j2aVar.a));
                                    if (sQLiteCursor7.next()) {
                                        sQLiteCursor7.intValue(0);
                                        NativeByteBuffer byteBufferValue2 = sQLiteCursor7.byteBufferValue(1);
                                        TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(true), true);
                                        zl7.d(TLdeserialize2, arrayList12, arrayList13, arrayList14);
                                        to6Var.k(j2aVar.a, TLdeserialize2);
                                    } else {
                                        arrayList11.add(Long.valueOf(j2aVar.a));
                                    }
                                    sQLiteCursor7.dispose();
                                    i4 = i + 1;
                                    arrayList10 = arrayList2;
                                    arrayList16 = arrayList;
                                } catch (Exception e4) {
                                    e = e4;
                                    arrayList16 = arrayList;
                                    sQLiteCursor7 = sQLiteCursor2;
                                    bg4.g(e, true);
                                    if (sQLiteCursor7 != null) {
                                        sQLiteCursor7.dispose();
                                    }
                                    bm.f3(new zf7((Object) k2aVar, (Object) arrayList15, (Object) arrayList16, (Object) arrayList17, (Object) arrayList11, (Object) to6Var, (byte) 29));
                                    return;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                sQLiteCursor7 = sQLiteCursor2;
                                if (sQLiteCursor7 != null) {
                                    sQLiteCursor7.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e5) {
                            e = e5;
                            arrayList16 = arrayList;
                            bg4.g(e, true);
                            if (sQLiteCursor7 != null) {
                            }
                            bm.f3(new zf7((Object) k2aVar, (Object) arrayList15, (Object) arrayList16, (Object) arrayList17, (Object) arrayList11, (Object) to6Var, (byte) 29));
                            return;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                sQLiteCursor2 = sQLiteCursor7;
                arrayList = arrayList16;
                if (!arrayList12.isEmpty()) {
                    zl7Var2.m0(arrayList12, arrayList15, false);
                }
                if (arrayList13.isEmpty()) {
                    arrayList16 = arrayList;
                } else {
                    arrayList16 = arrayList;
                    try {
                        zl7Var2.R(TextUtils.join(",", arrayList13), arrayList16);
                    } catch (Exception e6) {
                        e = e6;
                        sQLiteCursor7 = sQLiteCursor2;
                        bg4.g(e, true);
                        if (sQLiteCursor7 != null) {
                        }
                        bm.f3(new zf7((Object) k2aVar, (Object) arrayList15, (Object) arrayList16, (Object) arrayList17, (Object) arrayList11, (Object) to6Var, (byte) 29));
                        return;
                    }
                }
                if (!arrayList14.isEmpty()) {
                    zl7Var2.M(TextUtils.join(",", arrayList14), arrayList17);
                }
                if (sQLiteCursor2 != null) {
                    sQLiteCursor2.dispose();
                }
                bm.f3(new zf7((Object) k2aVar, (Object) arrayList15, (Object) arrayList16, (Object) arrayList17, (Object) arrayList11, (Object) to6Var, (byte) 29));
                return;
            case 2:
                k2a k2aVar2 = (k2a) obj3;
                zl7 zl7Var3 = (zl7) obj2;
                i2a i2aVar2 = (i2a) obj;
                SQLiteDatabase sQLiteDatabase2 = zl7Var3.b;
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = new ArrayList();
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                ArrayList arrayList22 = new ArrayList();
                ArrayList arrayList23 = new ArrayList();
                ArrayList arrayList24 = new ArrayList();
                try {
                    try {
                        i2aVar = i2aVar2;
                    } catch (Exception e7) {
                        e = e7;
                        arrayList3 = arrayList22;
                        i2aVar = i2aVar2;
                    }
                    try {
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT did, date, last_mid, pinned, flags, folder_id, last_mid_group, count, unread_count, max_read_id, read_outbox FROM saved_dialogs WHERE forumChatId = ? ORDER BY pinned ASC, date DESC", 0);
                        sQLiteCursor4 = null;
                        while (queryFinalized2.next()) {
                            try {
                                try {
                                    try {
                                        j2aVar2 = new j2a();
                                        j = j3;
                                        j2aVar2.a = queryFinalized2.longValue(0);
                                        j2aVar2.j = queryFinalized2.intValue(1);
                                        j2aVar2.c = queryFinalized2.intValue(2);
                                        j2aVar2.k = queryFinalized2.intValue(3);
                                        j2aVar2.i = (queryFinalized2.intValue(4) & 1) != 0;
                                        j2aVar2.b = j2aVar2.k != 999;
                                        j2aVar2.e = queryFinalized2.intValue(7);
                                        j2aVar2.f = queryFinalized2.longValue(8);
                                        j2aVar2.g = queryFinalized2.longValue(9);
                                        j2aVar2.h = queryFinalized2.longValue(10);
                                        long j4 = j2aVar2.a;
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
                                        arrayList4 = arrayList22;
                                        try {
                                            sQLiteCursor5 = queryFinalized2;
                                            try {
                                                try {
                                                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_topics WHERE uid = ? AND mid = ? AND topic_id = ?", Long.valueOf(j), Integer.valueOf(j2aVar2.c), Long.valueOf(j2aVar2.a));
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
                                        arrayList4 = arrayList22;
                                    }
                                } catch (Throwable th7) {
                                    th = th7;
                                    sQLiteCursor5 = queryFinalized2;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                sQLiteCursor5 = queryFinalized2;
                                arrayList3 = arrayList22;
                            }
                            try {
                                if (queryFinalized.next()) {
                                    NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(0);
                                    TLRPC.Message TLdeserialize3 = TLRPC.Message.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(true), true);
                                    zl7.d(TLdeserialize3, arrayList19, arrayList20, arrayList21);
                                    j2aVar2.d = new ab7(k2aVar2.a, TLdeserialize3, null, null, null, null, null, false, false, 0L, false, false, true, 0);
                                }
                                queryFinalized.dispose();
                                arrayList18.add(j2aVar2);
                                sQLiteCursor4 = queryFinalized;
                                arrayList22 = arrayList4;
                                j3 = j;
                                queryFinalized2 = sQLiteCursor5;
                            } catch (Exception e12) {
                                e = e12;
                                sQLiteCursor4 = queryFinalized;
                                arrayList3 = arrayList4;
                                z = true;
                                bg4.g(e, z);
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
                        arrayList4 = arrayList22;
                        if (!arrayList19.isEmpty()) {
                            arrayList3 = arrayList4;
                            try {
                                zl7Var3.m0(arrayList19, arrayList3, false);
                            } catch (Exception e13) {
                                e = e13;
                                z = true;
                                bg4.g(e, z);
                                if (sQLiteCursor5 != null) {
                                    sQLiteCursor5.dispose();
                                    break;
                                }
                            }
                        } else {
                            arrayList3 = arrayList4;
                        }
                        if (!arrayList20.isEmpty()) {
                            zl7Var3.R(TextUtils.join(",", arrayList20), arrayList23);
                        }
                        if (!arrayList21.isEmpty()) {
                            zl7Var3.M(TextUtils.join(",", arrayList21), arrayList24);
                        }
                        sQLiteCursor5.dispose();
                        break;
                    } catch (Exception e14) {
                        e = e14;
                        arrayList3 = arrayList22;
                        z = true;
                        sQLiteCursor4 = null;
                        sQLiteCursor5 = null;
                        bg4.g(e, z);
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
                s4b s4bVar = (s4b) obj3;
                xmc xmcVar = (xmc) obj;
                if (((d7b) obj2).e) {
                    s4bVar.g1(j3, xmcVar);
                    return;
                }
                e41 Q = s4bVar.j().Q(R.raw.error, 36, hi6.a0(null, null, 2131743436, "NO_BALANCE"));
                Q.u = true;
                Q.j();
                return;
            case 4:
                hh2 e15 = hh2.e(((s4b) obj3).a);
                jzb jzbVar = new jzb(null, ((TL_stars.TL_starGiftUnique) obj2).slug);
                long j5 = this.c;
                e15.q(j5, jzbVar, null, true);
                ((om3) obj).presentFragment(gw1.da(j5), true);
                return;
            case 5:
                s4b s4bVar2 = (s4b) obj3;
                ((boolean[]) obj2)[0] = true;
                s4bVar2.b2.setLoading(false);
                s4bVar2.g1(j3, (xmc) obj);
                return;
            case 6:
                ((d7b) obj2).c0((ab7) obj, ((g5b) obj3).a, this.c, true, true, null);
                return;
            case 7:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                m41 b0 = m41.b0((gw1) obj3);
                TLRPC.Document document = ((TL_stars.StarGift) obj2).sticker;
                String M0 = hi6.M0(2131744669, null);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = bm.V2(hi6.G((int) j3, "StarsGiftCompletedText", new Object[0]));
                }
                b0.s(document, M0, spannableStringBuilder).k(true);
                return;
            case 8:
                ((d7b) obj3).g0((LaunchActivity) obj2, j3, (String) obj);
                return;
            case 9:
                d7b d7bVar = (d7b) obj3;
                TLObject tLObject = (TLObject) obj2;
                xmc xmcVar2 = (xmc) obj;
                if (!(tLObject instanceof TL_stars.starGiftUpgradePreview)) {
                    xmcVar2.a(null);
                    return;
                }
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) tLObject;
                d7bVar.M.put(Long.valueOf(j3), stargiftupgradepreview);
                xmcVar2.a(stargiftupgradepreview);
                return;
            case 10:
                bgb bgbVar = (bgb) obj3;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList25 = bgbVar.h;
                ArrayList arrayList26 = bgbVar.g;
                int i5 = bgbVar.a;
                StringBuilder sb = new StringBuilder("StoriesController update stories for dialog ");
                long j6 = this.c;
                sb.append(j6);
                bg4.b(sb.toString());
                bgbVar.q0(j6, Collections.singletonList(tL_updateStory.story), false);
                bgbVar.o0(j6, Collections.singletonList(tL_updateStory.story), true);
                to6 to6Var2 = bgbVar.i;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) to6Var2.f(j6);
                ArrayList arrayList27 = new ArrayList();
                int i6 = bgbVar.u;
                TL_stories.StoryItem storyItem3 = tL_updateStory.story;
                if (peerStories != null) {
                    if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                        j2 = j6;
                        px7.l0.b(new gx7(px7.n(i5), j6, storyItem3.id, (byte) 0));
                    } else {
                        j2 = j6;
                    }
                    int i7 = 0;
                    while (true) {
                        if (i7 >= peerStories.stories.size()) {
                            z3 = false;
                        } else if (peerStories.stories.get(i7).id == storyItem3.id) {
                            boolean z5 = storyItem3 instanceof TL_stories.TL_storyItemDeleted;
                            ArrayList<TL_stories.StoryItem> arrayList28 = peerStories.stories;
                            if (z5) {
                                arrayList28.remove(i7);
                                o40.q(storyItem3.id, new StringBuilder("StoriesController remove story id="));
                                z3 = true;
                                z4 = true;
                            } else {
                                TL_stories.StoryItem storyItem4 = arrayList28.get(i7);
                                storyItem3 = bgb.e(storyItem4, storyItem3);
                                arrayList27.add(storyItem3);
                                peerStories.stories.set(i7, storyItem3);
                                if (storyItem3.attachPath == null) {
                                    storyItem3.attachPath = storyItem4.attachPath;
                                }
                                if (storyItem3.firstFramePath == null) {
                                    storyItem3.firstFramePath = storyItem4.firstFramePath;
                                }
                                o40.q(storyItem3.id, new StringBuilder("StoriesController update story id="));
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
                        if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                            bg4.b("StoriesController can't add new story DELETED");
                            return;
                        }
                        if (rgb.w(i5, storyItem3)) {
                            bg4.b("StoriesController can't add new story isExpired");
                            return;
                        }
                        if (j2 > 0 && (user == null || (!user.self && !bgbVar.N(user)))) {
                            bg4.b("StoriesController can't add new story user is not contact");
                            return;
                        }
                        arrayList27.add(storyItem3);
                        peerStories.stories.add(storyItem3);
                        bg4.b("StoriesController add new story id=" + storyItem3.id + " total stories count " + peerStories.stories.size());
                        bgbVar.Y(j2, storyItem3);
                        bgbVar.f(peerStories);
                        z2 = true;
                        z4 = true;
                    }
                    if (z4) {
                        if (!peerStories.stories.isEmpty() || bgbVar.L(j2)) {
                            Collections.sort(peerStories.stories, bgb.X);
                        } else {
                            arrayList26.remove(peerStories);
                            arrayList25.remove(peerStories);
                            to6Var2.l(si3.n(peerStories.peer));
                            bgbVar.u--;
                        }
                    }
                    if (i6 != bgbVar.u) {
                        bgbVar.l.edit().putInt("total_stores", bgbVar.u).apply();
                    }
                    bgbVar.u(arrayList26);
                    bgbVar.u(arrayList25);
                    if (z2) {
                        if (tL_updateStory.story instanceof TL_stories.TL_storyItemDeleted) {
                            i2 = 0;
                            rv7.f(i5).k(rv7.B5, Long.valueOf(j2), Integer.valueOf(tL_updateStory.story.id));
                        } else {
                            i2 = 0;
                        }
                        rv7.f(i5).k(rv7.A5, new Object[i2]);
                    }
                    lj7.s1(i5).B();
                    return;
                }
                j2 = j6;
                if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                    bg4.b("StoriesController can't add user " + j2 + " with new story DELETED");
                    return;
                }
                if (rgb.w(i5, storyItem3)) {
                    bg4.b("StoriesController can't add user " + j2 + " with new story isExpired");
                    return;
                }
                if (j2 > 0 && (user == null || (!user.self && !bgbVar.N(user)))) {
                    bg4.b("StoriesController can't add user cause is not contact");
                    return;
                }
                TL_stories.PeerStories tL_peerStories = new TL_stories.TL_peerStories();
                tL_peerStories.peer = tL_updateStory.peer;
                tL_peerStories.stories.add(tL_updateStory.story);
                o40.q(tL_updateStory.story.id, new StringBuilder("StoriesController add new user with story id="));
                long n = si3.n(tL_peerStories.peer);
                bgbVar.d0(n, tL_peerStories);
                if (n != dlc.h(dlc.t0).n) {
                    TLRPC.User X1 = lj7.s1(i5).X1(Long.valueOf(n));
                    bgbVar.f(tL_peerStories);
                    if (X1 != null && !X1.stories_hidden) {
                        bgbVar.Z(tL_peerStories);
                    }
                }
                bg4.b("StoriesController applyNewStories " + n);
                bgbVar.q0(n, tL_peerStories.stories, false);
                bgbVar.u = bgbVar.u + 1;
                bgbVar.Q(j2);
                z2 = true;
                if (i6 != bgbVar.u) {
                }
                bgbVar.u(arrayList26);
                bgbVar.u(arrayList25);
                if (z2) {
                }
                lj7.s1(i5).B();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) obj2;
                e86 e86Var = (e86) obj;
                bgb bgbVar2 = ((lfb) obj3).c;
                int i8 = bgbVar2.a;
                if (tLObject2 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject2;
                    lj7.s1(i8).k4(tL_stories_peerStories.users, false);
                    lj7.s1(i8).d4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories2 = tL_stories_peerStories.stories;
                    if (peerStories2 != null) {
                        while (true) {
                            if (i3 < peerStories2.stories.size()) {
                                if (!(peerStories2.stories.get(i3).media instanceof TLRPC.TL_messageMediaVideoStream) || (peerStories2.stories.get(i3) instanceof TL_stories.TL_storyItemSkipped)) {
                                    i3++;
                                } else {
                                    to6 to6Var3 = bgbVar2.E;
                                    storyItem2 = peerStories2.stories.get(i3);
                                    to6Var3.k(j3, storyItem2);
                                }
                            }
                        }
                    }
                }
                e86Var.a(storyItem2);
                return;
            case 12:
                TLObject tLObject3 = (TLObject) obj2;
                xmc xmcVar3 = (xmc) obj;
                bgb bgbVar3 = ((mfb) obj3).c;
                if (tLObject3 != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject3;
                    lj7.s1(bgbVar3.a).k4(tL_stories_stories.users, false);
                    lj7.s1(bgbVar3.a).d4(tL_stories_stories.chats, false);
                    if (tL_stories_stories.stories.size() > 0) {
                        to6 to6Var4 = bgbVar3.E;
                        storyItem = tL_stories_stories.stories.get(0);
                        to6Var4.k(j3, storyItem);
                    }
                }
                xmcVar3.a(storyItem);
                return;
            case 13:
                long j7 = this.c;
                bm.g3(new ifb((qgb) obj3, (View) obj2, j7, (byte) 4), 500L);
                ((ogb) obj).f(j7);
                return;
            case 14:
                sjb sjbVar = (sjb) obj3;
                boolean T = bf2.T((TLRPC.Chat) obj);
                long j8 = this.c;
                TLRPC.ChatFull I0 = ((zl7) obj2).I0(j8, T, true, true);
                if (I0 == null || (chatParticipants = I0.participants) == null || ((arrayList5 = chatParticipants.participants) != null && arrayList5.size() < I0.participants_count - 1)) {
                    bm.f3(new or2((nv7) sjbVar, T, j8, (byte) 3));
                    return;
                } else {
                    bm.f3(new ifb(sjbVar, j8, I0, (byte) 5));
                    return;
                }
            case 15:
                a();
                return;
            case 16:
                rbc rbcVar = (rbc) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                ((s06) obj2).v();
                TLRPC.User X12 = lj7.s1(rbcVar.e).X1(Long.valueOf(j3));
                if (X12 != null) {
                    gw1 gw1Var = rbcVar.s;
                    dk.q(gw1Var, -1, X12, chat, true, new m12((Object) rbcVar, j3, (byte) 14), gw1Var.getResourceProvider());
                    return;
                }
                return;
            case 17:
                rbc rbcVar2 = (rbc) obj3;
                ArrayList arrayList29 = (ArrayList) obj;
                rbcVar2.l0.removeAll((HashSet) obj2);
                rbcVar2.n();
                int size = arrayList29.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj4 = arrayList29.get(i9);
                    i9++;
                    long intValue = ((Integer) obj4).intValue();
                    if (j3 == intValue) {
                        rbcVar2.k(intValue, false);
                        return;
                    }
                }
                return;
            default:
                ((VideoCapturerDevice) obj3).lambda$init$3((CameraEnumerator) obj2, (String) obj, j3);
                return;
        }
    }

    public /* synthetic */ ba9(Object obj, long j, TLObject tLObject, Object obj2, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = tLObject;
        this.e = obj2;
    }

    public /* synthetic */ ba9(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ ba9(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
