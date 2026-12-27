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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ni9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ni9(ktb ktbVar, TLRPC.Chat chat, at7 at7Var, long j) {
        this.a = (byte) 15;
        this.d = ktbVar;
        this.e = chat;
        this.b = at7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        final jrb jrbVar = (jrb) this.d;
        final jr jrVar = (jr) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!jrbVar.i) {
            try {
                long g = jrbVar.g(j, 0L);
                if (g < 0) {
                    if (jrVar != null) {
                        an.h3(new Runnable() { // from class: vqb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                jr jrVar2 = jrVar;
                                jrb jrbVar2 = jrbVar;
                                switch (b2) {
                                    case 0:
                                        jrbVar2.k(jrVar2.b, (crb) jrVar2.c, (t63) jrVar2.d, null);
                                        break;
                                    default:
                                        jrbVar2.k(jrVar2.b, (crb) jrVar2.c, (t63) jrVar2.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    } else {
                        if (g == -2) {
                            an.h3(new lpb(jrbVar, runnable, (byte) 12));
                            return;
                        }
                        return;
                    }
                }
                int b2 = jrb.b(g);
                crb crbVar = new crb();
                long j2 = b2 * 30000;
                byte b3 = b;
                jr jrVar2 = jrVar;
                crbVar.b = Math.max(0L, j2 - 3500);
                crbVar.c = ((b2 + 1) * 30000) + 3500;
                final byte b4 = 1;
                long[] jArr = new long[1];
                jArr[b3] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] d = jrbVar.d(jrbVar.c, crbVar.b, crbVar.c, jArr, jrbVar.p);
                crbVar.a = d;
                crbVar.d = jArr[b3];
                if (d == null || jrbVar.i) {
                    return;
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String[] strArr = new String[1];
                boolean[] zArr = new boolean[1];
                t63 C = DictationAsr.C(crbVar.a, strArr, zArr);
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
                mk4.b(sb.toString());
                if (C != null) {
                    if (zArr[b3]) {
                        an.h3(new lmb((Object) jrbVar, b2, (Object) crbVar, (Object) C, (Object) strArr, (byte) 1));
                        return;
                    }
                    jrVar = jrVar2 == null ? new jr(b2, crbVar, C) : jrVar2;
                    i++;
                    if (i >= 3) {
                        an.h3(new Runnable() { // from class: vqb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b4;
                                jr jrVar22 = jrVar;
                                jrb jrbVar2 = jrbVar;
                                switch (b22) {
                                    case 0:
                                        jrbVar2.k(jrVar22.b, (crb) jrVar22.c, (t63) jrVar22.d, null);
                                        break;
                                    default:
                                        jrbVar2.k(jrVar22.b, (crb) jrVar22.c, (t63) jrVar22.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    j = crbVar.c;
                    b = b3;
                } else if (strArr[b3] != null) {
                    an.h3(new lmb((Object) jrbVar, b2, (Object) crbVar, (Object) C, (Object) strArr, (byte) 1));
                    return;
                } else {
                    jrVar = jrVar2;
                    j = crbVar.c;
                    b = b3;
                }
            } catch (Throwable th) {
                mk4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        u2e u2eVar = (u2e) this.d;
        TLObject tLObject = (TLObject) this.b;
        c4e c4eVar = (c4e) this.e;
        u2eVar.getClass();
        ArrayList arrayList = new ArrayList();
        t2e t2eVar = null;
        int i = 0;
        if (tLObject instanceof TLRPC.TL_messages_forumTopics) {
            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
            fv6 fv6Var = new fv6();
            for (int i2 = 0; i2 < tL_messages_forumTopics.messages.size(); i2++) {
                fv6Var.k(tL_messages_forumTopics.messages.get(i2).id, tL_messages_forumTopics.messages.get(i2));
            }
            u2eVar.getMessagesController().q4(tL_messages_forumTopics.users, false);
            u2eVar.getMessagesController().j4(tL_messages_forumTopics.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics.topics;
            long j = this.c;
            u2eVar.v(j, arrayList2, fv6Var, false, 2, -1);
            u2eVar.getMessagesStorage().H1(u2eVar.getConnectionsManager().getCurrentTime(), -j, (List) u2eVar.a.f(j), true);
            u2eVar.getMessagesStorage().o1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = tL_messages_forumTopics.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic g = u2eVar.g(j, tL_forumTopic2.id);
                if (g != null) {
                    tL_forumTopic2 = g;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = tL_messages_forumTopics.count;
            if (!tL_messages_forumTopics.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) w50.g(1, tL_messages_forumTopics.topics);
                TLRPC.Message message = (TLRPC.Message) fv6Var.f(tL_forumTopic3.top_message);
                t2eVar = new t2e();
                if (tL_messages_forumTopics.order_by_create_date) {
                    i = tL_forumTopic3.date;
                } else if (message != null) {
                    i = message.date;
                }
                t2eVar.a = i;
                t2eVar.b = tL_forumTopic3.top_message;
                t2eVar.c = tL_forumTopic3.id;
            }
            i = i4;
        }
        c4eVar.a(arrayList, t2eVar, Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:224:0x065e, code lost:
    
        if (r17 != null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0660, code lost:
    
        r17.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0663, code lost:
    
        an.h3(new fba(r3, r2, r15, r8, r7, r45, 0));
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
        vh7 vh7Var;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        ArrayList arrayList;
        hba hbaVar;
        int i;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor3;
        SQLiteCursor sQLiteCursor4;
        ArrayList arrayList3;
        gba gbaVar;
        boolean z;
        SQLiteCursor sQLiteCursor5;
        ArrayList arrayList4;
        hba hbaVar2;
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
                pi9 pi9Var = (pi9) obj3;
                at7 at7Var = (at7) obj2;
                oi9 oi9Var = (oi9) obj;
                try {
                    try {
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sQLiteCursor = at7Var.b.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", Integer.valueOf(oi9Var.a));
                        try {
                            if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                vh7Var = null;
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
                                at7.d(TLdeserialize, arrayList6, arrayList7, null);
                                vh7Var = new vh7(pi9Var.a, TLdeserialize, false, true);
                            }
                            sQLiteCursor.dispose();
                            vh7 vh7Var2 = vh7Var;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            if (!arrayList7.isEmpty()) {
                                at7Var.S(TextUtils.join(",", arrayList7), arrayList9);
                            }
                            if (!arrayList6.isEmpty()) {
                                at7Var.n0(arrayList6, arrayList8, false);
                            }
                            an.h3(new qs7(pi9Var, arrayList8, arrayList9, oi9Var, vh7Var2, (byte) 17));
                        } catch (Exception e) {
                            e = e;
                            mk4.g(e, true);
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
                iba ibaVar = (iba) obj3;
                at7 at7Var2 = (at7) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                SQLiteDatabase sQLiteDatabase = at7Var2.b;
                ArrayList arrayList11 = new ArrayList();
                fv6 fv6Var = new fv6();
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
                            hbaVar = (hba) arrayList10.get(i4);
                            i = i4;
                            arrayList = arrayList16;
                            arrayList2 = arrayList10;
                            try {
                                sQLiteCursor2 = sQLiteCursor7;
                            } catch (Exception e3) {
                                e = e3;
                                arrayList16 = arrayList;
                                mk4.g(e, true);
                                if (sQLiteCursor7 != null) {
                                }
                                an.h3(new fba(ibaVar, arrayList15, arrayList16, arrayList17, arrayList11, fv6Var, (byte) 1));
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            try {
                                sQLiteCursor7 = sQLiteDatabase.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = ? AND topic_id = ? ORDER BY mid DESC LIMIT 1", Long.valueOf(j3), Long.valueOf(hbaVar.a));
                                if (sQLiteCursor7.next()) {
                                    sQLiteCursor7.intValue(0);
                                    NativeByteBuffer byteBufferValue2 = sQLiteCursor7.byteBufferValue(1);
                                    TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(true), true);
                                    at7.d(TLdeserialize2, arrayList12, arrayList13, arrayList14);
                                    fv6Var.k(hbaVar.a, TLdeserialize2);
                                } else {
                                    arrayList11.add(Long.valueOf(hbaVar.a));
                                }
                                sQLiteCursor7.dispose();
                                i4 = i + 1;
                                arrayList10 = arrayList2;
                                arrayList16 = arrayList;
                            } catch (Exception e4) {
                                e = e4;
                                arrayList16 = arrayList;
                                sQLiteCursor7 = sQLiteCursor2;
                                mk4.g(e, true);
                                if (sQLiteCursor7 != null) {
                                }
                                an.h3(new fba(ibaVar, arrayList15, arrayList16, arrayList17, arrayList11, fv6Var, (byte) 1));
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
                    at7Var2.n0(arrayList12, arrayList15, false);
                }
                if (arrayList13.isEmpty()) {
                    arrayList16 = arrayList;
                } else {
                    arrayList16 = arrayList;
                    try {
                        at7Var2.S(TextUtils.join(",", arrayList13), arrayList16);
                    } catch (Exception e6) {
                        e = e6;
                        sQLiteCursor7 = sQLiteCursor2;
                        mk4.g(e, true);
                        if (sQLiteCursor7 != null) {
                            sQLiteCursor7.dispose();
                        }
                        an.h3(new fba(ibaVar, arrayList15, arrayList16, arrayList17, arrayList11, fv6Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList14.isEmpty()) {
                    at7Var2.N(TextUtils.join(",", arrayList14), arrayList17);
                }
                if (sQLiteCursor2 != null) {
                    sQLiteCursor2.dispose();
                }
                an.h3(new fba(ibaVar, arrayList15, arrayList16, arrayList17, arrayList11, fv6Var, (byte) 1));
                return;
            case 2:
                iba ibaVar2 = (iba) obj3;
                at7 at7Var3 = (at7) obj2;
                gba gbaVar2 = (gba) obj;
                SQLiteDatabase sQLiteDatabase2 = at7Var3.b;
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = new ArrayList();
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                ArrayList arrayList22 = new ArrayList();
                ArrayList arrayList23 = new ArrayList();
                ArrayList arrayList24 = new ArrayList();
                try {
                    try {
                        gbaVar = gbaVar2;
                    } catch (Exception e7) {
                        e = e7;
                        arrayList3 = arrayList22;
                        gbaVar = gbaVar2;
                    }
                    try {
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT did, date, last_mid, pinned, flags, folder_id, last_mid_group, count, unread_count, max_read_id, read_outbox FROM saved_dialogs WHERE forumChatId = ? ORDER BY pinned ASC, date DESC", 0);
                        sQLiteCursor4 = null;
                        while (queryFinalized2.next()) {
                            try {
                                try {
                                    try {
                                        hbaVar2 = new hba();
                                        j = j3;
                                        hbaVar2.a = queryFinalized2.longValue(0);
                                        hbaVar2.j = queryFinalized2.intValue(1);
                                        hbaVar2.c = queryFinalized2.intValue(2);
                                        hbaVar2.k = queryFinalized2.intValue(3);
                                        hbaVar2.i = (queryFinalized2.intValue(4) & 1) != 0;
                                        hbaVar2.b = hbaVar2.k != 999;
                                        hbaVar2.e = queryFinalized2.intValue(7);
                                        hbaVar2.f = queryFinalized2.longValue(8);
                                        hbaVar2.g = queryFinalized2.longValue(9);
                                        hbaVar2.h = queryFinalized2.longValue(10);
                                        long j4 = hbaVar2.a;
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
                                                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_topics WHERE uid = ? AND mid = ? AND topic_id = ?", Long.valueOf(j), Integer.valueOf(hbaVar2.c), Long.valueOf(hbaVar2.a));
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
                                    at7.d(TLdeserialize3, arrayList19, arrayList20, arrayList21);
                                    hbaVar2.d = new vh7(ibaVar2.a, TLdeserialize3, null, null, null, null, null, false, false, 0L, false, false, true, 0);
                                }
                                queryFinalized.dispose();
                                arrayList18.add(hbaVar2);
                                sQLiteCursor4 = queryFinalized;
                                arrayList22 = arrayList4;
                                j3 = j;
                                queryFinalized2 = sQLiteCursor5;
                            } catch (Exception e12) {
                                e = e12;
                                sQLiteCursor4 = queryFinalized;
                                arrayList3 = arrayList4;
                                z = true;
                                mk4.g(e, z);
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
                                at7Var3.n0(arrayList19, arrayList3, false);
                            } catch (Exception e13) {
                                e = e13;
                                z = true;
                                mk4.g(e, z);
                                if (sQLiteCursor5 != null) {
                                    sQLiteCursor5.dispose();
                                    break;
                                }
                            }
                        } else {
                            arrayList3 = arrayList4;
                        }
                        if (!arrayList20.isEmpty()) {
                            at7Var3.S(TextUtils.join(",", arrayList20), arrayList23);
                        }
                        if (!arrayList21.isEmpty()) {
                            at7Var3.N(TextUtils.join(",", arrayList21), arrayList24);
                        }
                        sQLiteCursor5.dispose();
                        break;
                    } catch (Exception e14) {
                        e = e14;
                        arrayList3 = arrayList22;
                        z = true;
                        sQLiteCursor4 = null;
                        sQLiteCursor5 = null;
                        mk4.g(e, z);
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
                geb gebVar = (geb) obj3;
                qhe qheVar = (qhe) obj;
                if (((sgb) obj2).e) {
                    gebVar.j1(j3, qheVar);
                    return;
                }
                q51 Q = gebVar.j().Q(R.raw.error, 36, qo6.a0(null, null, 2131743327, "NO_BALANCE"));
                Q.u = true;
                Q.j();
                return;
            case 4:
                fj2 e15 = fj2.e(((geb) obj3).a);
                vsd vsdVar = new vsd(null, ((TL_stars.TL_starGiftUnique) obj2).slug);
                long j5 = this.c;
                e15.q(j5, vsdVar, null, true);
                ((zp3) obj).presentFragment(rx1.ra(j5), true);
                return;
            case 5:
                geb gebVar2 = (geb) obj3;
                ((boolean[]) obj2)[0] = true;
                gebVar2.e2.setLoading(false);
                gebVar2.j1(j3, (qhe) obj);
                return;
            case 6:
                ((sgb) obj2).c0((vh7) obj, ((ueb) obj3).a, this.c, true, true, null);
                return;
            case 7:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                x51 b0 = x51.b0((rx1) obj3);
                TLRPC.Document document = ((TL_stars.StarGift) obj2).sticker;
                String M0 = qo6.M0(2131744562, null);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = an.X2(qo6.G((int) j3, "StarsGiftCompletedText", new Object[0]));
                }
                b0.s(document, M0, spannableStringBuilder).k(true);
                return;
            case 8:
                ((sgb) obj3).g0((LaunchActivity) obj2, j3, (String) obj);
                return;
            case 9:
                sgb sgbVar = (sgb) obj3;
                TLObject tLObject = (TLObject) obj2;
                qhe qheVar2 = (qhe) obj;
                if (!(tLObject instanceof TL_stars.starGiftUpgradePreview)) {
                    qheVar2.a(null);
                    return;
                }
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) tLObject;
                sgbVar.M.put(Long.valueOf(j3), stargiftupgradepreview);
                qheVar2.a(stargiftupgradepreview);
                return;
            case 10:
                npb npbVar = (npb) obj3;
                jfc jfcVar = (jfc) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList25 = npbVar.h;
                ArrayList arrayList26 = npbVar.g;
                int i5 = npbVar.a;
                StringBuilder sb = new StringBuilder("StoriesController update stories for dialog ");
                long j6 = this.c;
                sb.append(j6);
                mk4.b(sb.toString());
                npbVar.q0(j6, Collections.singletonList(jfcVar.story), false);
                npbVar.o0(j6, Collections.singletonList(jfcVar.story), true);
                fv6 fv6Var2 = npbVar.i;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) fv6Var2.f(j6);
                ArrayList arrayList27 = new ArrayList();
                int i6 = npbVar.u;
                TL_stories.StoryItem storyItem3 = jfcVar.story;
                if (peerStories != null) {
                    if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                        j2 = j6;
                        c58.o0.b(new t48(c58.n(i5), j6, storyItem3.id, (byte) 0));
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
                                storyItem3 = npb.e(storyItem4, storyItem3);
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
                            mk4.b("StoriesController can't add new story DELETED");
                            return;
                        }
                        if (dqb.w(i5, storyItem3)) {
                            mk4.b("StoriesController can't add new story isExpired");
                            return;
                        }
                        if (j2 > 0 && (user == null || (!user.self && !npbVar.N(user)))) {
                            mk4.b("StoriesController can't add new story user is not contact");
                            return;
                        }
                        arrayList27.add(storyItem3);
                        peerStories.stories.add(storyItem3);
                        mk4.b("StoriesController add new story id=" + storyItem3.id + " total stories count " + peerStories.stories.size());
                        npbVar.Y(j2, storyItem3);
                        npbVar.f(peerStories);
                        z2 = true;
                        z4 = true;
                    }
                    if (z4) {
                        if (!peerStories.stories.isEmpty() || npbVar.L(j2)) {
                            Collections.sort(peerStories.stories, npb.X);
                        } else {
                            arrayList26.remove(peerStories);
                            arrayList25.remove(peerStories);
                            fv6Var2.l(dm3.n(peerStories.peer));
                            npbVar.u--;
                        }
                    }
                    if (i6 != npbVar.u) {
                        npbVar.l.edit().putInt("total_stores", npbVar.u).apply();
                    }
                    npbVar.u(arrayList26);
                    npbVar.u(arrayList25);
                    if (z2) {
                        if (jfcVar.story instanceof TL_stories.TL_storyItemDeleted) {
                            i2 = 0;
                            e38.f(i5).k(e38.F5, Long.valueOf(j2), Integer.valueOf(jfcVar.story.id));
                        } else {
                            i2 = 0;
                        }
                        e38.f(i5).k(e38.E5, new Object[i2]);
                    }
                    kq7.w1(i5).B();
                    return;
                }
                j2 = j6;
                if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                    mk4.b("StoriesController can't add user " + j2 + " with new story DELETED");
                    return;
                }
                if (dqb.w(i5, storyItem3)) {
                    mk4.b("StoriesController can't add user " + j2 + " with new story isExpired");
                    return;
                }
                if (j2 > 0 && (user == null || (!user.self && !npbVar.N(user)))) {
                    mk4.b("StoriesController can't add user cause is not contact");
                    return;
                }
                TL_stories.PeerStories tL_peerStories = new TL_stories.TL_peerStories();
                tL_peerStories.peer = jfcVar.peer;
                tL_peerStories.stories.add(jfcVar.story);
                w50.q(jfcVar.story.id, new StringBuilder("StoriesController add new user with story id="));
                long n = dm3.n(tL_peerStories.peer);
                npbVar.d0(n, tL_peerStories);
                if (n != mfe.h(mfe.w0).n) {
                    TLRPC.User b2 = kq7.w1(i5).b2(Long.valueOf(n));
                    npbVar.f(tL_peerStories);
                    if (b2 != null && !b2.stories_hidden) {
                        npbVar.Z(tL_peerStories);
                    }
                }
                mk4.b("StoriesController applyNewStories " + n);
                npbVar.q0(n, tL_peerStories.stories, false);
                npbVar.u = npbVar.u + 1;
                npbVar.Q(j2);
                z2 = true;
                if (i6 != npbVar.u) {
                }
                npbVar.u(arrayList26);
                npbVar.u(arrayList25);
                if (z2) {
                }
                kq7.w1(i5).B();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) obj2;
                oc6 oc6Var = (oc6) obj;
                npb npbVar2 = ((vob) obj3).c;
                int i8 = npbVar2.a;
                if (tLObject2 != null) {
                    aqc aqcVar = (aqc) tLObject2;
                    kq7.w1(i8).q4(aqcVar.users, false);
                    kq7.w1(i8).j4(aqcVar.chats, false);
                    TL_stories.PeerStories peerStories2 = aqcVar.stories;
                    if (peerStories2 != null) {
                        while (true) {
                            if (i3 < peerStories2.stories.size()) {
                                if (!(peerStories2.stories.get(i3).media instanceof TLRPC.TL_messageMediaVideoStream) || (peerStories2.stories.get(i3) instanceof TL_stories.TL_storyItemSkipped)) {
                                    i3++;
                                } else {
                                    fv6 fv6Var3 = npbVar2.E;
                                    storyItem2 = peerStories2.stories.get(i3);
                                    fv6Var3.k(j3, storyItem2);
                                }
                            }
                        }
                    }
                }
                oc6Var.a(storyItem2);
                return;
            case 12:
                TLObject tLObject3 = (TLObject) obj2;
                qhe qheVar3 = (qhe) obj;
                npb npbVar3 = ((wob) obj3).c;
                if (tLObject3 != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject3;
                    kq7.w1(npbVar3.a).q4(tL_stories_stories.users, false);
                    kq7.w1(npbVar3.a).j4(tL_stories_stories.chats, false);
                    if (tL_stories_stories.stories.size() > 0) {
                        fv6 fv6Var4 = npbVar3.E;
                        storyItem = tL_stories_stories.stories.get(0);
                        fv6Var4.k(j3, storyItem);
                    }
                }
                qheVar3.a(storyItem);
                return;
            case 13:
                long j7 = this.c;
                an.i3(new nya(obj3, obj2, j7, (byte) 9), 500L);
                ((aqb) obj).f(j7);
                return;
            case 14:
                a();
                return;
            case 15:
                ktb ktbVar = (ktb) obj3;
                boolean T = yg2.T((TLRPC.Chat) obj);
                long j8 = this.c;
                TLRPC.ChatFull J0 = ((at7) obj2).J0(j8, T, true, true);
                if (J0 == null || (chatParticipants = J0.participants) == null || ((arrayList5 = chatParticipants.participants) != null && arrayList5.size() < J0.participants_count - 1)) {
                    an.h3(new ot2((a38) ktbVar, T, j8, (byte) 5));
                    return;
                } else {
                    an.h3(new nya((Object) ktbVar, j8, (Object) J0, (byte) 10));
                    return;
                }
            case 16:
                b();
                return;
            case 17:
                m5e m5eVar = (m5e) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                ((y66) obj2).v();
                TLRPC.User b22 = kq7.w1(m5eVar.e).b2(Long.valueOf(j3));
                if (b22 != null) {
                    rx1 rx1Var = m5eVar.s;
                    dl.q(rx1Var, -1, b22, chat, true, new e32((Object) m5eVar, j3, (byte) 16), rx1Var.getResourceProvider());
                    return;
                }
                return;
            case 18:
                m5e m5eVar2 = (m5e) obj3;
                ArrayList arrayList29 = (ArrayList) obj;
                m5eVar2.o0.removeAll((HashSet) obj2);
                m5eVar2.n();
                int size = arrayList29.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj4 = arrayList29.get(i9);
                    i9++;
                    long intValue = ((Integer) obj4).intValue();
                    if (j3 == intValue) {
                        m5eVar2.k(intValue, false);
                        return;
                    }
                }
                return;
            default:
                ((VideoCapturerDevice) obj3).lambda$init$3((CameraEnumerator) obj2, (String) obj, j3);
                return;
        }
    }

    public /* synthetic */ ni9(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ni9(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ ni9(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
