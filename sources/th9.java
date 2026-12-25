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

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes2.dex */
public final /* synthetic */ class th9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ th9(ssb ssbVar, TLRPC.Chat chat, qs7 qs7Var, long j) {
        this.a = (byte) 15;
        this.d = ssbVar;
        this.e = chat;
        this.b = qs7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        final rqb rqbVar = (rqb) this.d;
        final lr lrVar = (lr) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!rqbVar.i) {
            try {
                long g = rqbVar.g(j, 0L);
                if (g < 0) {
                    if (lrVar != null) {
                        cn.g3(new Runnable() { // from class: dqb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                lr lrVar2 = lrVar;
                                rqb rqbVar2 = rqbVar;
                                switch (b2) {
                                    case 0:
                                        rqbVar2.k(lrVar2.b, (kqb) lrVar2.c, (z63) lrVar2.d, null);
                                        break;
                                    default:
                                        rqbVar2.k(lrVar2.b, (kqb) lrVar2.c, (z63) lrVar2.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    } else {
                        if (g == -2) {
                            cn.g3(new epb(rqbVar, runnable, (byte) 10));
                            return;
                        }
                        return;
                    }
                }
                int b2 = rqb.b(g);
                kqb kqbVar = new kqb();
                long j2 = b2 * 30000;
                byte b3 = b;
                lr lrVar2 = lrVar;
                kqbVar.b = Math.max(0L, j2 - 3500);
                kqbVar.c = ((b2 + 1) * 30000) + 3500;
                final byte b4 = 1;
                long[] jArr = new long[1];
                jArr[b3] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] d = rqbVar.d(rqbVar.c, kqbVar.b, kqbVar.c, jArr, rqbVar.p);
                kqbVar.a = d;
                kqbVar.d = jArr[b3];
                if (d == null || rqbVar.i) {
                    return;
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String[] strArr = new String[1];
                boolean[] zArr = new boolean[1];
                z63 C = DictationAsr.C(kqbVar.a, strArr, zArr);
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
                rk4.b(sb.toString());
                if (C != null) {
                    if (zArr[b3]) {
                        cn.g3(new tlb((Object) rqbVar, b2, (Object) kqbVar, (Object) C, (Object) strArr, (byte) 1));
                        return;
                    }
                    lrVar = lrVar2 == null ? new lr(b2, kqbVar, C) : lrVar2;
                    i++;
                    if (i >= 3) {
                        cn.g3(new Runnable() { // from class: dqb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b4;
                                lr lrVar22 = lrVar;
                                rqb rqbVar2 = rqbVar;
                                switch (b22) {
                                    case 0:
                                        rqbVar2.k(lrVar22.b, (kqb) lrVar22.c, (z63) lrVar22.d, null);
                                        break;
                                    default:
                                        rqbVar2.k(lrVar22.b, (kqb) lrVar22.c, (z63) lrVar22.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    j = kqbVar.c;
                    b = b3;
                } else if (strArr[b3] != null) {
                    cn.g3(new tlb((Object) rqbVar, b2, (Object) kqbVar, (Object) C, (Object) strArr, (byte) 1));
                    return;
                } else {
                    lrVar = lrVar2;
                    j = kqbVar.c;
                    b = b3;
                }
            } catch (Throwable th) {
                rk4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        gic gicVar = (gic) this.d;
        TLObject tLObject = (TLObject) this.b;
        ojc ojcVar = (ojc) this.e;
        gicVar.getClass();
        ArrayList arrayList = new ArrayList();
        fic ficVar = null;
        int i = 0;
        if (tLObject instanceof TLRPC.TL_messages_forumTopics) {
            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
            jv6 jv6Var = new jv6();
            for (int i2 = 0; i2 < tL_messages_forumTopics.messages.size(); i2++) {
                jv6Var.k(tL_messages_forumTopics.messages.get(i2).id, tL_messages_forumTopics.messages.get(i2));
            }
            gicVar.getMessagesController().p4(tL_messages_forumTopics.users, false);
            gicVar.getMessagesController().i4(tL_messages_forumTopics.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics.topics;
            long j = this.c;
            gicVar.v(j, arrayList2, jv6Var, false, 2, -1);
            gicVar.getMessagesStorage().G1(gicVar.getConnectionsManager().getCurrentTime(), -j, (List) gicVar.a.f(j), true);
            gicVar.getMessagesStorage().n1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = tL_messages_forumTopics.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic g = gicVar.g(j, tL_forumTopic2.id);
                if (g != null) {
                    tL_forumTopic2 = g;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = tL_messages_forumTopics.count;
            if (!tL_messages_forumTopics.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) y50.g(1, tL_messages_forumTopics.topics);
                TLRPC.Message message = (TLRPC.Message) jv6Var.f(tL_forumTopic3.top_message);
                ficVar = new fic();
                if (tL_messages_forumTopics.order_by_create_date) {
                    i = tL_forumTopic3.date;
                } else if (message != null) {
                    i = message.date;
                }
                ficVar.a = i;
                ficVar.b = tL_forumTopic3.top_message;
                ficVar.c = tL_forumTopic3.id;
            }
            i = i4;
        }
        ojcVar.a(arrayList, ficVar, Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:224:0x065e, code lost:
    
        if (r17 != null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0660, code lost:
    
        r17.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0663, code lost:
    
        cn.g3(new naa(r3, r2, r15, r8, r7, r45, 0));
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
        qh7 qh7Var;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        ArrayList arrayList;
        paa paaVar;
        int i;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor3;
        SQLiteCursor sQLiteCursor4;
        ArrayList arrayList3;
        oaa oaaVar;
        boolean z;
        SQLiteCursor sQLiteCursor5;
        ArrayList arrayList4;
        paa paaVar2;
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
                vh9 vh9Var = (vh9) obj3;
                qs7 qs7Var = (qs7) obj2;
                uh9 uh9Var = (uh9) obj;
                try {
                    try {
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sQLiteCursor = qs7Var.b.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", Integer.valueOf(uh9Var.a));
                        try {
                            if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                qh7Var = null;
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
                                qs7.d(TLdeserialize, arrayList6, arrayList7, null);
                                qh7Var = new qh7(vh9Var.a, TLdeserialize, false, true);
                            }
                            sQLiteCursor.dispose();
                            qh7 qh7Var2 = qh7Var;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            if (!arrayList7.isEmpty()) {
                                qs7Var.R(TextUtils.join(",", arrayList7), arrayList9);
                            }
                            if (!arrayList6.isEmpty()) {
                                qs7Var.m0(arrayList6, arrayList8, false);
                            }
                            cn.g3(new fz7((Object) vh9Var, (Object) arrayList8, (Object) arrayList9, (Object) uh9Var, (Object) qh7Var2, (byte) 16));
                        } catch (Exception e) {
                            e = e;
                            rk4.g(e, true);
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
                qaa qaaVar = (qaa) obj3;
                qs7 qs7Var2 = (qs7) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                SQLiteDatabase sQLiteDatabase = qs7Var2.b;
                ArrayList arrayList11 = new ArrayList();
                jv6 jv6Var = new jv6();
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
                            paaVar = (paa) arrayList10.get(i4);
                            i = i4;
                            arrayList = arrayList16;
                            arrayList2 = arrayList10;
                            try {
                                sQLiteCursor2 = sQLiteCursor7;
                            } catch (Exception e3) {
                                e = e3;
                                arrayList16 = arrayList;
                                rk4.g(e, true);
                                if (sQLiteCursor7 != null) {
                                }
                                cn.g3(new naa(qaaVar, arrayList15, arrayList16, arrayList17, arrayList11, jv6Var, (byte) 1));
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            try {
                                sQLiteCursor7 = sQLiteDatabase.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = ? AND topic_id = ? ORDER BY mid DESC LIMIT 1", Long.valueOf(j3), Long.valueOf(paaVar.a));
                                if (sQLiteCursor7.next()) {
                                    sQLiteCursor7.intValue(0);
                                    NativeByteBuffer byteBufferValue2 = sQLiteCursor7.byteBufferValue(1);
                                    TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(true), true);
                                    qs7.d(TLdeserialize2, arrayList12, arrayList13, arrayList14);
                                    jv6Var.k(paaVar.a, TLdeserialize2);
                                } else {
                                    arrayList11.add(Long.valueOf(paaVar.a));
                                }
                                sQLiteCursor7.dispose();
                                i4 = i + 1;
                                arrayList10 = arrayList2;
                                arrayList16 = arrayList;
                            } catch (Exception e4) {
                                e = e4;
                                arrayList16 = arrayList;
                                sQLiteCursor7 = sQLiteCursor2;
                                rk4.g(e, true);
                                if (sQLiteCursor7 != null) {
                                }
                                cn.g3(new naa(qaaVar, arrayList15, arrayList16, arrayList17, arrayList11, jv6Var, (byte) 1));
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
                    qs7Var2.m0(arrayList12, arrayList15, false);
                }
                if (arrayList13.isEmpty()) {
                    arrayList16 = arrayList;
                } else {
                    arrayList16 = arrayList;
                    try {
                        qs7Var2.R(TextUtils.join(",", arrayList13), arrayList16);
                    } catch (Exception e6) {
                        e = e6;
                        sQLiteCursor7 = sQLiteCursor2;
                        rk4.g(e, true);
                        if (sQLiteCursor7 != null) {
                            sQLiteCursor7.dispose();
                        }
                        cn.g3(new naa(qaaVar, arrayList15, arrayList16, arrayList17, arrayList11, jv6Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList14.isEmpty()) {
                    qs7Var2.M(TextUtils.join(",", arrayList14), arrayList17);
                }
                if (sQLiteCursor2 != null) {
                    sQLiteCursor2.dispose();
                }
                cn.g3(new naa(qaaVar, arrayList15, arrayList16, arrayList17, arrayList11, jv6Var, (byte) 1));
                return;
            case 2:
                qaa qaaVar2 = (qaa) obj3;
                qs7 qs7Var3 = (qs7) obj2;
                oaa oaaVar2 = (oaa) obj;
                SQLiteDatabase sQLiteDatabase2 = qs7Var3.b;
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = new ArrayList();
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                ArrayList arrayList22 = new ArrayList();
                ArrayList arrayList23 = new ArrayList();
                ArrayList arrayList24 = new ArrayList();
                try {
                    try {
                        oaaVar = oaaVar2;
                    } catch (Exception e7) {
                        e = e7;
                        arrayList3 = arrayList22;
                        oaaVar = oaaVar2;
                    }
                    try {
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT did, date, last_mid, pinned, flags, folder_id, last_mid_group, count, unread_count, max_read_id, read_outbox FROM saved_dialogs WHERE forumChatId = ? ORDER BY pinned ASC, date DESC", 0);
                        sQLiteCursor4 = null;
                        while (queryFinalized2.next()) {
                            try {
                                try {
                                    try {
                                        paaVar2 = new paa();
                                        j = j3;
                                        paaVar2.a = queryFinalized2.longValue(0);
                                        paaVar2.j = queryFinalized2.intValue(1);
                                        paaVar2.c = queryFinalized2.intValue(2);
                                        paaVar2.k = queryFinalized2.intValue(3);
                                        paaVar2.i = (queryFinalized2.intValue(4) & 1) != 0;
                                        paaVar2.b = paaVar2.k != 999;
                                        paaVar2.e = queryFinalized2.intValue(7);
                                        paaVar2.f = queryFinalized2.longValue(8);
                                        paaVar2.g = queryFinalized2.longValue(9);
                                        paaVar2.h = queryFinalized2.longValue(10);
                                        long j4 = paaVar2.a;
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
                                                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_topics WHERE uid = ? AND mid = ? AND topic_id = ?", Long.valueOf(j), Integer.valueOf(paaVar2.c), Long.valueOf(paaVar2.a));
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
                                    qs7.d(TLdeserialize3, arrayList19, arrayList20, arrayList21);
                                    paaVar2.d = new qh7(qaaVar2.a, TLdeserialize3, null, null, null, null, null, false, false, 0L, false, false, true, 0);
                                }
                                queryFinalized.dispose();
                                arrayList18.add(paaVar2);
                                sQLiteCursor4 = queryFinalized;
                                arrayList22 = arrayList4;
                                j3 = j;
                                queryFinalized2 = sQLiteCursor5;
                            } catch (Exception e12) {
                                e = e12;
                                sQLiteCursor4 = queryFinalized;
                                arrayList3 = arrayList4;
                                z = true;
                                rk4.g(e, z);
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
                                qs7Var3.m0(arrayList19, arrayList3, false);
                            } catch (Exception e13) {
                                e = e13;
                                z = true;
                                rk4.g(e, z);
                                if (sQLiteCursor5 != null) {
                                    sQLiteCursor5.dispose();
                                    break;
                                }
                            }
                        } else {
                            arrayList3 = arrayList4;
                        }
                        if (!arrayList20.isEmpty()) {
                            qs7Var3.R(TextUtils.join(",", arrayList20), arrayList23);
                        }
                        if (!arrayList21.isEmpty()) {
                            qs7Var3.M(TextUtils.join(",", arrayList21), arrayList24);
                        }
                        sQLiteCursor5.dispose();
                        break;
                    } catch (Exception e14) {
                        e = e14;
                        arrayList3 = arrayList22;
                        z = true;
                        sQLiteCursor4 = null;
                        sQLiteCursor5 = null;
                        rk4.g(e, z);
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
                ndb ndbVar = (ndb) obj3;
                cxc cxcVar = (cxc) obj;
                if (((zfb) obj2).e) {
                    ndbVar.j1(j3, cxcVar);
                    return;
                }
                u51 Q = ndbVar.j().Q(R.raw.error, 36, uo6.a0(null, null, 2131743327, "NO_BALANCE"));
                Q.u = true;
                Q.j();
                return;
            case 4:
                mj2 e15 = mj2.e(((ndb) obj3).a);
                k8c k8cVar = new k8c(null, ((TL_stars.TL_starGiftUnique) obj2).slug);
                long j5 = this.c;
                e15.q(j5, k8cVar, null, true);
                ((eq3) obj).presentFragment(wx1.oa(j5), true);
                return;
            case 5:
                ndb ndbVar2 = (ndb) obj3;
                ((boolean[]) obj2)[0] = true;
                ndbVar2.e2.setLoading(false);
                ndbVar2.j1(j3, (cxc) obj);
                return;
            case 6:
                ((zfb) obj2).c0((qh7) obj, ((beb) obj3).a, this.c, true, true, null);
                return;
            case 7:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                b61 b0 = b61.b0((wx1) obj3);
                TLRPC.Document document = ((TL_stars.StarGift) obj2).sticker;
                String M0 = uo6.M0(2131744562, null);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = cn.W2(uo6.G((int) j3, "StarsGiftCompletedText", new Object[0]));
                }
                b0.s(document, M0, spannableStringBuilder).k(true);
                return;
            case 8:
                ((zfb) obj3).g0((LaunchActivity) obj2, j3, (String) obj);
                return;
            case 9:
                zfb zfbVar = (zfb) obj3;
                TLObject tLObject = (TLObject) obj2;
                cxc cxcVar2 = (cxc) obj;
                if (!(tLObject instanceof TL_stars.starGiftUpgradePreview)) {
                    cxcVar2.a(null);
                    return;
                }
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) tLObject;
                zfbVar.M.put(Long.valueOf(j3), stargiftupgradepreview);
                cxcVar2.a(stargiftupgradepreview);
                return;
            case 10:
                uob uobVar = (uob) obj3;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList25 = uobVar.h;
                ArrayList arrayList26 = uobVar.g;
                int i5 = uobVar.a;
                StringBuilder sb = new StringBuilder("StoriesController update stories for dialog ");
                long j6 = this.c;
                sb.append(j6);
                rk4.b(sb.toString());
                uobVar.q0(j6, Collections.singletonList(tL_updateStory.story), false);
                uobVar.o0(j6, Collections.singletonList(tL_updateStory.story), true);
                jv6 jv6Var2 = uobVar.i;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) jv6Var2.f(j6);
                ArrayList arrayList27 = new ArrayList();
                int i6 = uobVar.u;
                TL_stories.StoryItem storyItem3 = tL_updateStory.story;
                if (peerStories != null) {
                    if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                        j2 = j6;
                        t48.o0.b(new k48(t48.n(i5), j6, storyItem3.id, (byte) 0));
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
                                y50.q(storyItem3.id, new StringBuilder("StoriesController remove story id="));
                                z3 = true;
                                z4 = true;
                            } else {
                                TL_stories.StoryItem storyItem4 = arrayList28.get(i7);
                                storyItem3 = uob.e(storyItem4, storyItem3);
                                arrayList27.add(storyItem3);
                                peerStories.stories.set(i7, storyItem3);
                                if (storyItem3.attachPath == null) {
                                    storyItem3.attachPath = storyItem4.attachPath;
                                }
                                if (storyItem3.firstFramePath == null) {
                                    storyItem3.firstFramePath = storyItem4.firstFramePath;
                                }
                                y50.q(storyItem3.id, new StringBuilder("StoriesController update story id="));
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
                            rk4.b("StoriesController can't add new story DELETED");
                            return;
                        }
                        if (lpb.w(i5, storyItem3)) {
                            rk4.b("StoriesController can't add new story isExpired");
                            return;
                        }
                        if (j2 > 0 && (user == null || (!user.self && !uobVar.N(user)))) {
                            rk4.b("StoriesController can't add new story user is not contact");
                            return;
                        }
                        arrayList27.add(storyItem3);
                        peerStories.stories.add(storyItem3);
                        rk4.b("StoriesController add new story id=" + storyItem3.id + " total stories count " + peerStories.stories.size());
                        uobVar.Y(j2, storyItem3);
                        uobVar.f(peerStories);
                        z2 = true;
                        z4 = true;
                    }
                    if (z4) {
                        if (!peerStories.stories.isEmpty() || uobVar.L(j2)) {
                            Collections.sort(peerStories.stories, uob.X);
                        } else {
                            arrayList26.remove(peerStories);
                            arrayList25.remove(peerStories);
                            jv6Var2.l(im3.n(peerStories.peer));
                            uobVar.u--;
                        }
                    }
                    if (i6 != uobVar.u) {
                        uobVar.l.edit().putInt("total_stores", uobVar.u).apply();
                    }
                    uobVar.u(arrayList26);
                    uobVar.u(arrayList25);
                    if (z2) {
                        if (tL_updateStory.story instanceof TL_stories.TL_storyItemDeleted) {
                            i2 = 0;
                            v28.f(i5).k(v28.F5, Long.valueOf(j2), Integer.valueOf(tL_updateStory.story.id));
                        } else {
                            i2 = 0;
                        }
                        v28.f(i5).k(v28.E5, new Object[i2]);
                    }
                    cq7.w1(i5).B();
                    return;
                }
                j2 = j6;
                if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                    rk4.b("StoriesController can't add user " + j2 + " with new story DELETED");
                    return;
                }
                if (lpb.w(i5, storyItem3)) {
                    rk4.b("StoriesController can't add user " + j2 + " with new story isExpired");
                    return;
                }
                if (j2 > 0 && (user == null || (!user.self && !uobVar.N(user)))) {
                    rk4.b("StoriesController can't add user cause is not contact");
                    return;
                }
                TL_stories.PeerStories tL_peerStories = new TL_stories.TL_peerStories();
                tL_peerStories.peer = tL_updateStory.peer;
                tL_peerStories.stories.add(tL_updateStory.story);
                y50.q(tL_updateStory.story.id, new StringBuilder("StoriesController add new user with story id="));
                long n = im3.n(tL_peerStories.peer);
                uobVar.d0(n, tL_peerStories);
                if (n != yuc.h(yuc.w0).n) {
                    TLRPC.User b2 = cq7.w1(i5).b2(Long.valueOf(n));
                    uobVar.f(tL_peerStories);
                    if (b2 != null && !b2.stories_hidden) {
                        uobVar.Z(tL_peerStories);
                    }
                }
                rk4.b("StoriesController applyNewStories " + n);
                uobVar.q0(n, tL_peerStories.stories, false);
                uobVar.u = uobVar.u + 1;
                uobVar.Q(j2);
                z2 = true;
                if (i6 != uobVar.u) {
                }
                uobVar.u(arrayList26);
                uobVar.u(arrayList25);
                if (z2) {
                }
                cq7.w1(i5).B();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) obj2;
                tc6 tc6Var = (tc6) obj;
                uob uobVar2 = ((dob) obj3).c;
                int i8 = uobVar2.a;
                if (tLObject2 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject2;
                    cq7.w1(i8).p4(tL_stories_peerStories.users, false);
                    cq7.w1(i8).i4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories2 = tL_stories_peerStories.stories;
                    if (peerStories2 != null) {
                        while (true) {
                            if (i3 < peerStories2.stories.size()) {
                                if (!(peerStories2.stories.get(i3).media instanceof TLRPC.TL_messageMediaVideoStream) || (peerStories2.stories.get(i3) instanceof TL_stories.TL_storyItemSkipped)) {
                                    i3++;
                                } else {
                                    jv6 jv6Var3 = uobVar2.E;
                                    storyItem2 = peerStories2.stories.get(i3);
                                    jv6Var3.k(j3, storyItem2);
                                }
                            }
                        }
                    }
                }
                tc6Var.a(storyItem2);
                return;
            case 12:
                TLObject tLObject3 = (TLObject) obj2;
                cxc cxcVar3 = (cxc) obj;
                uob uobVar3 = ((eob) obj3).c;
                if (tLObject3 != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject3;
                    cq7.w1(uobVar3.a).p4(tL_stories_stories.users, false);
                    cq7.w1(uobVar3.a).i4(tL_stories_stories.chats, false);
                    if (tL_stories_stories.stories.size() > 0) {
                        jv6 jv6Var4 = uobVar3.E;
                        storyItem = tL_stories_stories.stories.get(0);
                        jv6Var4.k(j3, storyItem);
                    }
                }
                cxcVar3.a(storyItem);
                return;
            case 13:
                long j7 = this.c;
                cn.h3(new wxa(obj3, obj2, j7, (byte) 9), 500L);
                ((ipb) obj).f(j7);
                return;
            case 14:
                a();
                return;
            case 15:
                ssb ssbVar = (ssb) obj3;
                boolean T = fh2.T((TLRPC.Chat) obj);
                long j8 = this.c;
                TLRPC.ChatFull I0 = ((qs7) obj2).I0(j8, T, true, true);
                if (I0 == null || (chatParticipants = I0.participants) == null || ((arrayList5 = chatParticipants.participants) != null && arrayList5.size() < I0.participants_count - 1)) {
                    cn.g3(new ut2((r28) ssbVar, T, j8, (byte) 5));
                    return;
                } else {
                    cn.g3(new wxa((Object) ssbVar, j8, (Object) I0, (byte) 10));
                    return;
                }
            case 16:
                b();
                return;
            case 17:
                ykc ykcVar = (ykc) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                ((d76) obj2).v();
                TLRPC.User b22 = cq7.w1(ykcVar.e).b2(Long.valueOf(j3));
                if (b22 != null) {
                    wx1 wx1Var = ykcVar.s;
                    el.q(wx1Var, -1, b22, chat, true, new j32((Object) ykcVar, j3, (byte) 15), wx1Var.getResourceProvider());
                    return;
                }
                return;
            case 18:
                ykc ykcVar2 = (ykc) obj3;
                ArrayList arrayList29 = (ArrayList) obj;
                ykcVar2.o0.removeAll((HashSet) obj2);
                ykcVar2.n();
                int size = arrayList29.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj4 = arrayList29.get(i9);
                    i9++;
                    long intValue = ((Integer) obj4).intValue();
                    if (j3 == intValue) {
                        ykcVar2.k(intValue, false);
                        return;
                    }
                }
                return;
            default:
                ((VideoCapturerDevice) obj3).lambda$init$3((CameraEnumerator) obj2, (String) obj, j3);
                return;
        }
    }

    public /* synthetic */ th9(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ th9(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ th9(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
