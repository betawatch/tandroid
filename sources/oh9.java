// default package

import android.os.SystemClock;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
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
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.webrtc.CameraEnumerator;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes2.dex */
public final /* synthetic */ class oh9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ oh9(lsb lsbVar, TLRPC.Chat chat, ms7 ms7Var, long j) {
        this.a = (byte) 15;
        this.d = lsbVar;
        this.e = chat;
        this.b = ms7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        final kqb kqbVar = (kqb) this.d;
        final jr jrVar = (jr) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!kqbVar.i) {
            try {
                long g = kqbVar.g(j, 0L);
                if (g < 0) {
                    if (jrVar != null) {
                        an.h3(new Runnable() { // from class: wpb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                jr jrVar2 = jrVar;
                                kqb kqbVar2 = kqbVar;
                                switch (b2) {
                                    case 0:
                                        kqbVar2.k(jrVar2.b, (dqb) jrVar2.c, (s63) jrVar2.d, null);
                                        break;
                                    default:
                                        kqbVar2.k(jrVar2.b, (dqb) jrVar2.c, (s63) jrVar2.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    } else {
                        if (g == -2) {
                            an.h3(new yob(kqbVar, runnable, (byte) 9));
                            return;
                        }
                        return;
                    }
                }
                int b2 = kqb.b(g);
                dqb dqbVar = new dqb();
                long j2 = b2 * 30000;
                byte b3 = b;
                jr jrVar2 = jrVar;
                dqbVar.b = Math.max(0L, j2 - 3500);
                dqbVar.c = ((b2 + 1) * 30000) + 3500;
                final byte b4 = 1;
                long[] jArr = new long[1];
                jArr[b3] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] d = kqbVar.d(kqbVar.c, dqbVar.b, dqbVar.c, jArr, kqbVar.p);
                dqbVar.a = d;
                dqbVar.d = jArr[b3];
                if (d == null || kqbVar.i) {
                    return;
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String[] strArr = new String[1];
                boolean[] zArr = new boolean[1];
                s63 C = DictationAsr.C(dqbVar.a, strArr, zArr);
                StringBuilder sb = new StringBuilder();
                sb.append("Dictation: captions: chunk ");
                sb.append(b2);
                sb.append(" heard in ");
                sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                sb.append(" ms (decoded in ");
                sb.append(elapsedRealtime2 - elapsedRealtime);
                sb.append(" ms): ");
                if (C != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(C);
                    sb2.append(zArr[b3] ? "" : ", unsure");
                    str = sb2.toString();
                } else {
                    str = strArr[b3];
                    if (str == null) {
                        str = "no verdict";
                    }
                }
                sb.append(str);
                lk4.b(sb.toString());
                if (C != null) {
                    if (zArr[b3]) {
                        an.h3(new mlb((Object) kqbVar, b2, (Object) dqbVar, (Object) C, (Object) strArr, (byte) 1));
                        return;
                    }
                    jrVar = jrVar2 == null ? new jr(b2, dqbVar, C) : jrVar2;
                    i++;
                    if (i >= 3) {
                        an.h3(new Runnable() { // from class: wpb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b4;
                                jr jrVar22 = jrVar;
                                kqb kqbVar2 = kqbVar;
                                switch (b22) {
                                    case 0:
                                        kqbVar2.k(jrVar22.b, (dqb) jrVar22.c, (s63) jrVar22.d, null);
                                        break;
                                    default:
                                        kqbVar2.k(jrVar22.b, (dqb) jrVar22.c, (s63) jrVar22.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    j = dqbVar.c;
                    b = b3;
                } else if (strArr[b3] != null) {
                    an.h3(new mlb((Object) kqbVar, b2, (Object) dqbVar, (Object) C, (Object) strArr, (byte) 1));
                    return;
                } else {
                    jrVar = jrVar2;
                    j = dqbVar.c;
                    b = b3;
                }
            } catch (Throwable th) {
                lk4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        h1e h1eVar = (h1e) this.d;
        TLObject tLObject = (TLObject) this.b;
        p2e p2eVar = (p2e) this.e;
        h1eVar.getClass();
        ArrayList arrayList = new ArrayList();
        g1e g1eVar = null;
        int i = 0;
        if (tLObject instanceof TLRPC.TL_messages_forumTopics) {
            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
            dv6 dv6Var = new dv6();
            for (int i2 = 0; i2 < tL_messages_forumTopics.messages.size(); i2++) {
                dv6Var.k(tL_messages_forumTopics.messages.get(i2).id, tL_messages_forumTopics.messages.get(i2));
            }
            h1eVar.getMessagesController().q4(tL_messages_forumTopics.users, false);
            h1eVar.getMessagesController().j4(tL_messages_forumTopics.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics.topics;
            long j = this.c;
            h1eVar.v(j, arrayList2, dv6Var, false, 2, -1);
            h1eVar.getMessagesStorage().H1(h1eVar.getConnectionsManager().getCurrentTime(), -j, (List) h1eVar.a.f(j), true);
            h1eVar.getMessagesStorage().o1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = tL_messages_forumTopics.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic g = h1eVar.g(j, tL_forumTopic2.id);
                if (g != null) {
                    tL_forumTopic2 = g;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = tL_messages_forumTopics.count;
            if (!tL_messages_forumTopics.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) w50.g(1, tL_messages_forumTopics.topics);
                TLRPC.Message message = (TLRPC.Message) dv6Var.f(tL_forumTopic3.top_message);
                g1eVar = new g1e();
                if (tL_messages_forumTopics.order_by_create_date) {
                    i = tL_forumTopic3.date;
                } else if (message != null) {
                    i = message.date;
                }
                g1eVar.a = i;
                g1eVar.b = tL_forumTopic3.top_message;
                g1eVar.c = tL_forumTopic3.id;
            }
            i = i4;
        }
        p2eVar.a(arrayList, g1eVar, Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:224:0x065e, code lost:
    
        if (r17 != null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0660, code lost:
    
        r17.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0663, code lost:
    
        an.h3(new gaa(r3, r2, r15, r8, r7, r45, 0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0674, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0633, code lost:
    
        if (r17 != null) goto L240;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0393  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03ac  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x065b  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x067a  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x067f  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0764  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0843  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        hh7 hh7Var;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        ArrayList arrayList;
        iaa iaaVar;
        int i;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor3;
        SQLiteCursor sQLiteCursor4;
        ArrayList arrayList3;
        haa haaVar;
        boolean z;
        SQLiteCursor sQLiteCursor5;
        ArrayList arrayList4;
        iaa iaaVar2;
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
                qh9 qh9Var = (qh9) obj3;
                ms7 ms7Var = (ms7) obj2;
                ph9 ph9Var = (ph9) obj;
                try {
                    try {
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sQLiteCursor = ms7Var.b.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", Integer.valueOf(ph9Var.a));
                        try {
                            if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                hh7Var = null;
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
                                ms7.d(TLdeserialize, arrayList6, arrayList7, null);
                                hh7Var = new hh7(qh9Var.a, TLdeserialize, false, true);
                            }
                            sQLiteCursor.dispose();
                            hh7 hh7Var2 = hh7Var;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            if (!arrayList7.isEmpty()) {
                                ms7Var.S(TextUtils.join(",", arrayList7), arrayList9);
                            }
                            if (!arrayList6.isEmpty()) {
                                ms7Var.n0(arrayList6, arrayList8, false);
                            }
                            an.h3(new cs7(qh9Var, arrayList8, arrayList9, ph9Var, hh7Var2, (byte) 17));
                        } catch (Exception e) {
                            e = e;
                            lk4.g(e, true);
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
                jaa jaaVar = (jaa) obj3;
                ms7 ms7Var2 = (ms7) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                SQLiteDatabase sQLiteDatabase = ms7Var2.b;
                ArrayList arrayList11 = new ArrayList();
                dv6 dv6Var = new dv6();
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
                            iaaVar = (iaa) arrayList10.get(i4);
                            i = i4;
                            arrayList = arrayList16;
                            arrayList2 = arrayList10;
                            try {
                                sQLiteCursor2 = sQLiteCursor7;
                            } catch (Exception e3) {
                                e = e3;
                                arrayList16 = arrayList;
                                lk4.g(e, true);
                                if (sQLiteCursor7 != null) {
                                }
                                an.h3(new gaa(jaaVar, arrayList15, arrayList16, arrayList17, arrayList11, dv6Var, (byte) 1));
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            try {
                                sQLiteCursor7 = sQLiteDatabase.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = ? AND topic_id = ? ORDER BY mid DESC LIMIT 1", Long.valueOf(j3), Long.valueOf(iaaVar.a));
                                if (sQLiteCursor7.next()) {
                                    sQLiteCursor7.intValue(0);
                                    NativeByteBuffer byteBufferValue2 = sQLiteCursor7.byteBufferValue(1);
                                    TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(true), true);
                                    ms7.d(TLdeserialize2, arrayList12, arrayList13, arrayList14);
                                    dv6Var.k(iaaVar.a, TLdeserialize2);
                                } else {
                                    arrayList11.add(Long.valueOf(iaaVar.a));
                                }
                                sQLiteCursor7.dispose();
                                i4 = i + 1;
                                arrayList10 = arrayList2;
                                arrayList16 = arrayList;
                            } catch (Exception e4) {
                                e = e4;
                                arrayList16 = arrayList;
                                sQLiteCursor7 = sQLiteCursor2;
                                lk4.g(e, true);
                                if (sQLiteCursor7 != null) {
                                }
                                an.h3(new gaa(jaaVar, arrayList15, arrayList16, arrayList17, arrayList11, dv6Var, (byte) 1));
                                return;
                            }
                        } catch (Throwable th4) {
                            th = th4;
                            sQLiteCursor7 = sQLiteCursor2;
                            if (sQLiteCursor7 != null) {
                                sQLiteCursor7.dispose();
                            }
                            throw th;
                        }
                    } catch (Exception e5) {
                        e = e5;
                    }
                }
                sQLiteCursor2 = sQLiteCursor7;
                arrayList = arrayList16;
                if (!arrayList12.isEmpty()) {
                    ms7Var2.n0(arrayList12, arrayList15, false);
                }
                if (arrayList13.isEmpty()) {
                    arrayList16 = arrayList;
                } else {
                    arrayList16 = arrayList;
                    try {
                        ms7Var2.S(TextUtils.join(",", arrayList13), arrayList16);
                    } catch (Exception e6) {
                        e = e6;
                        sQLiteCursor7 = sQLiteCursor2;
                        lk4.g(e, true);
                        if (sQLiteCursor7 != null) {
                            sQLiteCursor7.dispose();
                        }
                        an.h3(new gaa(jaaVar, arrayList15, arrayList16, arrayList17, arrayList11, dv6Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList14.isEmpty()) {
                    ms7Var2.N(TextUtils.join(",", arrayList14), arrayList17);
                }
                if (sQLiteCursor2 != null) {
                    sQLiteCursor2.dispose();
                }
                an.h3(new gaa(jaaVar, arrayList15, arrayList16, arrayList17, arrayList11, dv6Var, (byte) 1));
                return;
            case 2:
                jaa jaaVar2 = (jaa) obj3;
                ms7 ms7Var3 = (ms7) obj2;
                haa haaVar2 = (haa) obj;
                SQLiteDatabase sQLiteDatabase2 = ms7Var3.b;
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = new ArrayList();
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                ArrayList arrayList22 = new ArrayList();
                ArrayList arrayList23 = new ArrayList();
                ArrayList arrayList24 = new ArrayList();
                try {
                    try {
                        haaVar = haaVar2;
                    } catch (Exception e7) {
                        e = e7;
                        arrayList3 = arrayList22;
                        haaVar = haaVar2;
                    }
                    try {
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT did, date, last_mid, pinned, flags, folder_id, last_mid_group, count, unread_count, max_read_id, read_outbox FROM saved_dialogs WHERE forumChatId = ? ORDER BY pinned ASC, date DESC", 0);
                        sQLiteCursor4 = null;
                        while (queryFinalized2.next()) {
                            try {
                                try {
                                    try {
                                        iaaVar2 = new iaa();
                                        j = j3;
                                        iaaVar2.a = queryFinalized2.longValue(0);
                                        iaaVar2.j = queryFinalized2.intValue(1);
                                        iaaVar2.c = queryFinalized2.intValue(2);
                                        iaaVar2.k = queryFinalized2.intValue(3);
                                        iaaVar2.i = (queryFinalized2.intValue(4) & 1) != 0;
                                        iaaVar2.b = iaaVar2.k != 999;
                                        iaaVar2.e = queryFinalized2.intValue(7);
                                        iaaVar2.f = queryFinalized2.longValue(8);
                                        iaaVar2.g = queryFinalized2.longValue(9);
                                        iaaVar2.h = queryFinalized2.longValue(10);
                                        long j4 = iaaVar2.a;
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
                                                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_topics WHERE uid = ? AND mid = ? AND topic_id = ?", Long.valueOf(j), Integer.valueOf(iaaVar2.c), Long.valueOf(iaaVar2.a));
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
                                    ms7.d(TLdeserialize3, arrayList19, arrayList20, arrayList21);
                                    iaaVar2.d = new hh7(jaaVar2.a, TLdeserialize3, null, null, null, null, null, false, false, 0L, false, false, true, 0);
                                }
                                queryFinalized.dispose();
                                arrayList18.add(iaaVar2);
                                sQLiteCursor4 = queryFinalized;
                                arrayList22 = arrayList4;
                                j3 = j;
                                queryFinalized2 = sQLiteCursor5;
                            } catch (Exception e12) {
                                e = e12;
                                sQLiteCursor4 = queryFinalized;
                                arrayList3 = arrayList4;
                                z = true;
                                lk4.g(e, z);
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
                                ms7Var3.n0(arrayList19, arrayList3, false);
                            } catch (Exception e13) {
                                e = e13;
                                z = true;
                                lk4.g(e, z);
                                if (sQLiteCursor5 != null) {
                                    sQLiteCursor5.dispose();
                                    break;
                                }
                            }
                        } else {
                            arrayList3 = arrayList4;
                        }
                        if (!arrayList20.isEmpty()) {
                            ms7Var3.S(TextUtils.join(",", arrayList20), arrayList23);
                        }
                        if (!arrayList21.isEmpty()) {
                            ms7Var3.N(TextUtils.join(",", arrayList21), arrayList24);
                        }
                        sQLiteCursor5.dispose();
                        break;
                    } catch (Exception e14) {
                        e = e14;
                        arrayList3 = arrayList22;
                        z = true;
                        sQLiteCursor4 = null;
                        sQLiteCursor5 = null;
                        lk4.g(e, z);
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
                hdb hdbVar = (hdb) obj3;
                ege egeVar = (ege) obj;
                if (((tfb) obj2).e) {
                    hdbVar.j1(j3, egeVar);
                    return;
                }
                p51 Q = hdbVar.j().Q(R.raw.error, 36, oo6.a0(null, null, 2131743327, "NO_BALANCE"));
                Q.u = true;
                Q.j();
                return;
            case 4:
                ej2 e15 = ej2.e(((hdb) obj3).a);
                mrd mrdVar = new mrd(null, ((TL_stars.TL_starGiftUnique) obj2).slug);
                long j5 = this.c;
                e15.q(j5, mrdVar, null, true);
                ((yp3) obj).presentFragment(qx1.ra(j5), true);
                return;
            case 5:
                hdb hdbVar2 = (hdb) obj3;
                ((boolean[]) obj2)[0] = true;
                hdbVar2.e2.setLoading(false);
                hdbVar2.j1(j3, (ege) obj);
                return;
            case 6:
                ((tfb) obj2).c0((hh7) obj, ((vdb) obj3).a, this.c, true, true, null);
                return;
            case 7:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                w51 b0 = w51.b0((qx1) obj3);
                TLRPC.Document document = ((TL_stars.StarGift) obj2).sticker;
                String M0 = oo6.M0(2131744562, null);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = an.X2(oo6.G((int) j3, "StarsGiftCompletedText", new Object[0]));
                }
                b0.s(document, M0, spannableStringBuilder).k(true);
                return;
            case 8:
                ((tfb) obj3).g0((LaunchActivity) obj2, j3, (String) obj);
                return;
            case 9:
                tfb tfbVar = (tfb) obj3;
                TLObject tLObject = (TLObject) obj2;
                ege egeVar2 = (ege) obj;
                if (!(tLObject instanceof TL_stars.starGiftUpgradePreview)) {
                    egeVar2.a(null);
                    return;
                }
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) tLObject;
                tfbVar.M.put(Long.valueOf(j3), stargiftupgradepreview);
                egeVar2.a(stargiftupgradepreview);
                return;
            case 10:
                nob nobVar = (nob) obj3;
                bec becVar = (bec) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList25 = nobVar.h;
                ArrayList arrayList26 = nobVar.g;
                int i5 = nobVar.a;
                StringBuilder sb = new StringBuilder("StoriesController update stories for dialog ");
                long j6 = this.c;
                sb.append(j6);
                lk4.b(sb.toString());
                nobVar.q0(j6, Collections.singletonList(becVar.story), false);
                nobVar.o0(j6, Collections.singletonList(becVar.story), true);
                dv6 dv6Var2 = nobVar.i;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) dv6Var2.f(j6);
                ArrayList arrayList27 = new ArrayList();
                int i6 = nobVar.u;
                TL_stories.StoryItem storyItem3 = becVar.story;
                if (peerStories != null) {
                    if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                        j2 = j6;
                        o48.o0.b(new f48(o48.n(i5), j6, storyItem3.id, (byte) 0));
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
                                w50.q(storyItem3.id, new StringBuilder("StoriesController remove story id="));
                                z3 = true;
                                z4 = true;
                            } else {
                                TL_stories.StoryItem storyItem4 = arrayList28.get(i7);
                                storyItem3 = nob.e(storyItem4, storyItem3);
                                arrayList27.add(storyItem3);
                                peerStories.stories.set(i7, storyItem3);
                                if (storyItem3.attachPath == null) {
                                    storyItem3.attachPath = storyItem4.attachPath;
                                }
                                if (storyItem3.firstFramePath == null) {
                                    storyItem3.firstFramePath = storyItem4.firstFramePath;
                                }
                                w50.q(storyItem3.id, new StringBuilder("StoriesController update story id="));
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
                            lk4.b("StoriesController can't add new story DELETED");
                            return;
                        }
                        if (epb.w(i5, storyItem3)) {
                            lk4.b("StoriesController can't add new story isExpired");
                            return;
                        }
                        if (j2 > 0 && (user == null || (!user.self && !nobVar.N(user)))) {
                            lk4.b("StoriesController can't add new story user is not contact");
                            return;
                        }
                        arrayList27.add(storyItem3);
                        peerStories.stories.add(storyItem3);
                        lk4.b("StoriesController add new story id=" + storyItem3.id + " total stories count " + peerStories.stories.size());
                        nobVar.Y(j2, storyItem3);
                        nobVar.f(peerStories);
                        z2 = true;
                        z4 = true;
                    }
                    if (z4) {
                        if (!peerStories.stories.isEmpty() || nobVar.L(j2)) {
                            Collections.sort(peerStories.stories, nob.X);
                        } else {
                            arrayList26.remove(peerStories);
                            arrayList25.remove(peerStories);
                            dv6Var2.l(cm3.n(peerStories.peer));
                            nobVar.u--;
                        }
                    }
                    if (i6 != nobVar.u) {
                        nobVar.l.edit().putInt("total_stores", nobVar.u).apply();
                    }
                    nobVar.u(arrayList26);
                    nobVar.u(arrayList25);
                    if (z2) {
                        if (becVar.story instanceof TL_stories.TL_storyItemDeleted) {
                            i2 = 0;
                            q28.f(i5).k(q28.F5, Long.valueOf(j2), Integer.valueOf(becVar.story.id));
                        } else {
                            i2 = 0;
                        }
                        q28.f(i5).k(q28.E5, new Object[i2]);
                    }
                    wp7.w1(i5).B();
                    return;
                }
                j2 = j6;
                if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                    lk4.b("StoriesController can't add user " + j2 + " with new story DELETED");
                    return;
                }
                if (epb.w(i5, storyItem3)) {
                    lk4.b("StoriesController can't add user " + j2 + " with new story isExpired");
                    return;
                }
                if (j2 > 0 && (user == null || (!user.self && !nobVar.N(user)))) {
                    lk4.b("StoriesController can't add user cause is not contact");
                    return;
                }
                TL_stories.PeerStories tL_peerStories = new TL_stories.TL_peerStories();
                tL_peerStories.peer = becVar.peer;
                tL_peerStories.stories.add(becVar.story);
                w50.q(becVar.story.id, new StringBuilder("StoriesController add new user with story id="));
                long n = cm3.n(tL_peerStories.peer);
                nobVar.d0(n, tL_peerStories);
                if (n != aee.h(aee.w0).n) {
                    TLRPC.User b2 = wp7.w1(i5).b2(Long.valueOf(n));
                    nobVar.f(tL_peerStories);
                    if (b2 != null && !b2.stories_hidden) {
                        nobVar.Z(tL_peerStories);
                    }
                }
                lk4.b("StoriesController applyNewStories " + n);
                nobVar.q0(n, tL_peerStories.stories, false);
                nobVar.u = nobVar.u + 1;
                nobVar.Q(j2);
                z2 = true;
                if (i6 != nobVar.u) {
                }
                nobVar.u(arrayList26);
                nobVar.u(arrayList25);
                if (z2) {
                }
                wp7.w1(i5).B();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) obj2;
                mc6 mc6Var = (mc6) obj;
                nob nobVar2 = ((wnb) obj3).c;
                int i8 = nobVar2.a;
                if (tLObject2 != null) {
                    soc socVar = (soc) tLObject2;
                    wp7.w1(i8).q4(socVar.users, false);
                    wp7.w1(i8).j4(socVar.chats, false);
                    TL_stories.PeerStories peerStories2 = socVar.stories;
                    if (peerStories2 != null) {
                        while (true) {
                            if (i3 < peerStories2.stories.size()) {
                                if (!(peerStories2.stories.get(i3).media instanceof TLRPC.TL_messageMediaVideoStream) || (peerStories2.stories.get(i3) instanceof TL_stories.TL_storyItemSkipped)) {
                                    i3++;
                                } else {
                                    dv6 dv6Var3 = nobVar2.E;
                                    storyItem2 = peerStories2.stories.get(i3);
                                    dv6Var3.k(j3, storyItem2);
                                }
                            }
                        }
                    }
                }
                mc6Var.a(storyItem2);
                return;
            case 12:
                TLObject tLObject3 = (TLObject) obj2;
                ege egeVar3 = (ege) obj;
                nob nobVar3 = ((xnb) obj3).c;
                if (tLObject3 != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject3;
                    wp7.w1(nobVar3.a).q4(tL_stories_stories.users, false);
                    wp7.w1(nobVar3.a).j4(tL_stories_stories.chats, false);
                    if (tL_stories_stories.stories.size() > 0) {
                        dv6 dv6Var4 = nobVar3.E;
                        storyItem = tL_stories_stories.stories.get(0);
                        dv6Var4.k(j3, storyItem);
                    }
                }
                egeVar3.a(storyItem);
                return;
            case 13:
                long j7 = this.c;
                an.i3(new oxa(obj3, obj2, j7, (byte) 9), 500L);
                ((bpb) obj).f(j7);
                return;
            case 14:
                a();
                return;
            case 15:
                lsb lsbVar = (lsb) obj3;
                boolean T = xg2.T((TLRPC.Chat) obj);
                long j8 = this.c;
                TLRPC.ChatFull J0 = ((ms7) obj2).J0(j8, T, true, true);
                if (J0 == null || (chatParticipants = J0.participants) == null || ((arrayList5 = chatParticipants.participants) != null && arrayList5.size() < J0.participants_count - 1)) {
                    an.h3(new nt2((m28) lsbVar, T, j8, (byte) 5));
                    return;
                } else {
                    an.h3(new oxa((Object) lsbVar, j8, (Object) J0, (byte) 10));
                    return;
                }
            case 16:
                b();
                return;
            case 17:
                z3e z3eVar = (z3e) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                ((w66) obj2).v();
                TLRPC.User b22 = wp7.w1(z3eVar.e).b2(Long.valueOf(j3));
                if (b22 != null) {
                    qx1 qx1Var = z3eVar.s;
                    dl.q(qx1Var, -1, b22, chat, true, new d32((Object) z3eVar, j3, (byte) 15), qx1Var.getResourceProvider());
                    return;
                }
                return;
            case 18:
                z3e z3eVar2 = (z3e) obj3;
                ArrayList arrayList29 = (ArrayList) obj;
                z3eVar2.o0.removeAll((HashSet) obj2);
                z3eVar2.n();
                int size = arrayList29.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj4 = arrayList29.get(i9);
                    i9++;
                    long intValue = ((Integer) obj4).intValue();
                    if (j3 == intValue) {
                        z3eVar2.k(intValue, false);
                        return;
                    }
                }
                return;
            default:
                ((VideoCapturerDevice) obj3).lambda$init$3((CameraEnumerator) obj2, (String) obj, j3);
                return;
        }
    }

    public /* synthetic */ oh9(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ oh9(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ oh9(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
