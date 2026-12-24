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

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ti9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ti9(rtb rtbVar, TLRPC.Chat chat, et7 et7Var, long j) {
        this.a = (byte) 15;
        this.d = rtbVar;
        this.e = chat;
        this.b = et7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        final qrb qrbVar = (qrb) this.d;
        final lr lrVar = (lr) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!qrbVar.i) {
            try {
                long g = qrbVar.g(j, 0L);
                if (g < 0) {
                    if (lrVar != null) {
                        cn.g3(new Runnable() { // from class: crb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                lr lrVar2 = lrVar;
                                qrb qrbVar2 = qrbVar;
                                switch (b2) {
                                    case 0:
                                        qrbVar2.k(lrVar2.b, (jrb) lrVar2.c, (b73) lrVar2.d, null);
                                        break;
                                    default:
                                        qrbVar2.k(lrVar2.b, (jrb) lrVar2.c, (b73) lrVar2.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    } else {
                        if (g == -2) {
                            cn.g3(new rpb(qrbVar, runnable, (byte) 14));
                            return;
                        }
                        return;
                    }
                }
                int b2 = qrb.b(g);
                jrb jrbVar = new jrb();
                long j2 = b2 * 30000;
                byte b3 = b;
                lr lrVar2 = lrVar;
                jrbVar.b = Math.max(0L, j2 - 3500);
                jrbVar.c = ((b2 + 1) * 30000) + 3500;
                final byte b4 = 1;
                long[] jArr = new long[1];
                jArr[b3] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] d = qrbVar.d(qrbVar.c, jrbVar.b, jrbVar.c, jArr, qrbVar.p);
                jrbVar.a = d;
                jrbVar.d = jArr[b3];
                if (d == null || qrbVar.i) {
                    return;
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String[] strArr = new String[1];
                boolean[] zArr = new boolean[1];
                b73 C = DictationAsr.C(jrbVar.a, strArr, zArr);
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
                tk4.b(sb.toString());
                if (C != null) {
                    if (zArr[b3]) {
                        cn.g3(new smb((Object) qrbVar, b2, (Object) jrbVar, (Object) C, (Object) strArr, (byte) 1));
                        return;
                    }
                    lrVar = lrVar2 == null ? new lr(b2, jrbVar, C) : lrVar2;
                    i++;
                    if (i >= 3) {
                        cn.g3(new Runnable() { // from class: crb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b4;
                                lr lrVar22 = lrVar;
                                qrb qrbVar2 = qrbVar;
                                switch (b22) {
                                    case 0:
                                        qrbVar2.k(lrVar22.b, (jrb) lrVar22.c, (b73) lrVar22.d, null);
                                        break;
                                    default:
                                        qrbVar2.k(lrVar22.b, (jrb) lrVar22.c, (b73) lrVar22.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    j = jrbVar.c;
                    b = b3;
                } else if (strArr[b3] != null) {
                    cn.g3(new smb((Object) qrbVar, b2, (Object) jrbVar, (Object) C, (Object) strArr, (byte) 1));
                    return;
                } else {
                    lrVar = lrVar2;
                    j = jrbVar.c;
                    b = b3;
                }
            } catch (Throwable th) {
                tk4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        qjc qjcVar = (qjc) this.d;
        TLObject tLObject = (TLObject) this.b;
        ykc ykcVar = (ykc) this.e;
        qjcVar.getClass();
        ArrayList arrayList = new ArrayList();
        pjc pjcVar = null;
        int i = 0;
        if (tLObject instanceof TLRPC.TL_messages_forumTopics) {
            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
            mv6 mv6Var = new mv6();
            for (int i2 = 0; i2 < tL_messages_forumTopics.messages.size(); i2++) {
                mv6Var.k(tL_messages_forumTopics.messages.get(i2).id, tL_messages_forumTopics.messages.get(i2));
            }
            qjcVar.getMessagesController().o4(tL_messages_forumTopics.users, false);
            qjcVar.getMessagesController().h4(tL_messages_forumTopics.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics.topics;
            long j = this.c;
            qjcVar.v(j, arrayList2, mv6Var, false, 2, -1);
            qjcVar.getMessagesStorage().G1(qjcVar.getConnectionsManager().getCurrentTime(), -j, (List) qjcVar.a.f(j), true);
            qjcVar.getMessagesStorage().n1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = tL_messages_forumTopics.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic g = qjcVar.g(j, tL_forumTopic2.id);
                if (g != null) {
                    tL_forumTopic2 = g;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = tL_messages_forumTopics.count;
            if (!tL_messages_forumTopics.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) y50.g(1, tL_messages_forumTopics.topics);
                TLRPC.Message message = (TLRPC.Message) mv6Var.f(tL_forumTopic3.top_message);
                pjcVar = new pjc();
                if (tL_messages_forumTopics.order_by_create_date) {
                    i = tL_forumTopic3.date;
                } else if (message != null) {
                    i = message.date;
                }
                pjcVar.a = i;
                pjcVar.b = tL_forumTopic3.top_message;
                pjcVar.c = tL_forumTopic3.id;
            }
            i = i4;
        }
        ykcVar.a(arrayList, pjcVar, Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:224:0x065e, code lost:
    
        if (r17 != null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0660, code lost:
    
        r17.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0663, code lost:
    
        cn.g3(new nba(r3, r2, r15, r8, r7, r45, 0));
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
        fi7 fi7Var;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        ArrayList arrayList;
        pba pbaVar;
        int i;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor3;
        SQLiteCursor sQLiteCursor4;
        ArrayList arrayList3;
        oba obaVar;
        boolean z;
        SQLiteCursor sQLiteCursor5;
        ArrayList arrayList4;
        pba pbaVar2;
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
                vi9 vi9Var = (vi9) obj3;
                et7 et7Var = (et7) obj2;
                ui9 ui9Var = (ui9) obj;
                try {
                    try {
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sQLiteCursor = et7Var.b.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", Integer.valueOf(ui9Var.a));
                        try {
                            if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                fi7Var = null;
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
                                et7.d(TLdeserialize, arrayList6, arrayList7, null);
                                fi7Var = new fi7(vi9Var.a, TLdeserialize, false, true);
                            }
                            sQLiteCursor.dispose();
                            fi7 fi7Var2 = fi7Var;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            if (!arrayList7.isEmpty()) {
                                et7Var.R(TextUtils.join(",", arrayList7), arrayList9);
                            }
                            if (!arrayList6.isEmpty()) {
                                et7Var.m0(arrayList6, arrayList8, false);
                            }
                            cn.g3(new tz7((Object) vi9Var, (Object) arrayList8, (Object) arrayList9, (Object) ui9Var, (Object) fi7Var2, (byte) 16));
                        } catch (Exception e) {
                            e = e;
                            tk4.g(e, true);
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
                qba qbaVar = (qba) obj3;
                et7 et7Var2 = (et7) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                SQLiteDatabase sQLiteDatabase = et7Var2.b;
                ArrayList arrayList11 = new ArrayList();
                mv6 mv6Var = new mv6();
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
                            pbaVar = (pba) arrayList10.get(i4);
                            i = i4;
                            arrayList = arrayList16;
                            arrayList2 = arrayList10;
                            try {
                                sQLiteCursor2 = sQLiteCursor7;
                            } catch (Exception e3) {
                                e = e3;
                                arrayList16 = arrayList;
                                tk4.g(e, true);
                                if (sQLiteCursor7 != null) {
                                }
                                cn.g3(new nba(qbaVar, arrayList15, arrayList16, arrayList17, arrayList11, mv6Var, (byte) 1));
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            try {
                                sQLiteCursor7 = sQLiteDatabase.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = ? AND topic_id = ? ORDER BY mid DESC LIMIT 1", Long.valueOf(j3), Long.valueOf(pbaVar.a));
                                if (sQLiteCursor7.next()) {
                                    sQLiteCursor7.intValue(0);
                                    NativeByteBuffer byteBufferValue2 = sQLiteCursor7.byteBufferValue(1);
                                    TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(true), true);
                                    et7.d(TLdeserialize2, arrayList12, arrayList13, arrayList14);
                                    mv6Var.k(pbaVar.a, TLdeserialize2);
                                } else {
                                    arrayList11.add(Long.valueOf(pbaVar.a));
                                }
                                sQLiteCursor7.dispose();
                                i4 = i + 1;
                                arrayList10 = arrayList2;
                                arrayList16 = arrayList;
                            } catch (Exception e4) {
                                e = e4;
                                arrayList16 = arrayList;
                                sQLiteCursor7 = sQLiteCursor2;
                                tk4.g(e, true);
                                if (sQLiteCursor7 != null) {
                                }
                                cn.g3(new nba(qbaVar, arrayList15, arrayList16, arrayList17, arrayList11, mv6Var, (byte) 1));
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
                    et7Var2.m0(arrayList12, arrayList15, false);
                }
                if (arrayList13.isEmpty()) {
                    arrayList16 = arrayList;
                } else {
                    arrayList16 = arrayList;
                    try {
                        et7Var2.R(TextUtils.join(",", arrayList13), arrayList16);
                    } catch (Exception e6) {
                        e = e6;
                        sQLiteCursor7 = sQLiteCursor2;
                        tk4.g(e, true);
                        if (sQLiteCursor7 != null) {
                            sQLiteCursor7.dispose();
                        }
                        cn.g3(new nba(qbaVar, arrayList15, arrayList16, arrayList17, arrayList11, mv6Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList14.isEmpty()) {
                    et7Var2.M(TextUtils.join(",", arrayList14), arrayList17);
                }
                if (sQLiteCursor2 != null) {
                    sQLiteCursor2.dispose();
                }
                cn.g3(new nba(qbaVar, arrayList15, arrayList16, arrayList17, arrayList11, mv6Var, (byte) 1));
                return;
            case 2:
                qba qbaVar2 = (qba) obj3;
                et7 et7Var3 = (et7) obj2;
                oba obaVar2 = (oba) obj;
                SQLiteDatabase sQLiteDatabase2 = et7Var3.b;
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = new ArrayList();
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                ArrayList arrayList22 = new ArrayList();
                ArrayList arrayList23 = new ArrayList();
                ArrayList arrayList24 = new ArrayList();
                try {
                    try {
                        obaVar = obaVar2;
                    } catch (Exception e7) {
                        e = e7;
                        arrayList3 = arrayList22;
                        obaVar = obaVar2;
                    }
                    try {
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT did, date, last_mid, pinned, flags, folder_id, last_mid_group, count, unread_count, max_read_id, read_outbox FROM saved_dialogs WHERE forumChatId = ? ORDER BY pinned ASC, date DESC", 0);
                        sQLiteCursor4 = null;
                        while (queryFinalized2.next()) {
                            try {
                                try {
                                    try {
                                        pbaVar2 = new pba();
                                        j = j3;
                                        pbaVar2.a = queryFinalized2.longValue(0);
                                        pbaVar2.j = queryFinalized2.intValue(1);
                                        pbaVar2.c = queryFinalized2.intValue(2);
                                        pbaVar2.k = queryFinalized2.intValue(3);
                                        pbaVar2.i = (queryFinalized2.intValue(4) & 1) != 0;
                                        pbaVar2.b = pbaVar2.k != 999;
                                        pbaVar2.e = queryFinalized2.intValue(7);
                                        pbaVar2.f = queryFinalized2.longValue(8);
                                        pbaVar2.g = queryFinalized2.longValue(9);
                                        pbaVar2.h = queryFinalized2.longValue(10);
                                        long j4 = pbaVar2.a;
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
                                                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_topics WHERE uid = ? AND mid = ? AND topic_id = ?", Long.valueOf(j), Integer.valueOf(pbaVar2.c), Long.valueOf(pbaVar2.a));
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
                                    et7.d(TLdeserialize3, arrayList19, arrayList20, arrayList21);
                                    pbaVar2.d = new fi7(qbaVar2.a, TLdeserialize3, null, null, null, null, null, false, false, 0L, false, false, true, 0);
                                }
                                queryFinalized.dispose();
                                arrayList18.add(pbaVar2);
                                sQLiteCursor4 = queryFinalized;
                                arrayList22 = arrayList4;
                                j3 = j;
                                queryFinalized2 = sQLiteCursor5;
                            } catch (Exception e12) {
                                e = e12;
                                sQLiteCursor4 = queryFinalized;
                                arrayList3 = arrayList4;
                                z = true;
                                tk4.g(e, z);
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
                                et7Var3.m0(arrayList19, arrayList3, false);
                            } catch (Exception e13) {
                                e = e13;
                                z = true;
                                tk4.g(e, z);
                                if (sQLiteCursor5 != null) {
                                    sQLiteCursor5.dispose();
                                    break;
                                }
                            }
                        } else {
                            arrayList3 = arrayList4;
                        }
                        if (!arrayList20.isEmpty()) {
                            et7Var3.R(TextUtils.join(",", arrayList20), arrayList23);
                        }
                        if (!arrayList21.isEmpty()) {
                            et7Var3.M(TextUtils.join(",", arrayList21), arrayList24);
                        }
                        sQLiteCursor5.dispose();
                        break;
                    } catch (Exception e14) {
                        e = e14;
                        arrayList3 = arrayList22;
                        z = true;
                        sQLiteCursor4 = null;
                        sQLiteCursor5 = null;
                        tk4.g(e, z);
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
                meb mebVar = (meb) obj3;
                kyc kycVar = (kyc) obj;
                if (((ygb) obj2).e) {
                    mebVar.j1(j3, kycVar);
                    return;
                }
                w51 Q = mebVar.j().Q(R.raw.error, 36, xo6.a0(null, null, 2131743324, "NO_BALANCE"));
                Q.u = true;
                Q.j();
                return;
            case 4:
                oj2 e15 = oj2.e(((meb) obj3).a);
                s9c s9cVar = new s9c(null, ((TL_stars.TL_starGiftUnique) obj2).slug);
                long j5 = this.c;
                e15.q(j5, s9cVar, null, true);
                ((gq3) obj).presentFragment(yx1.na(j5), true);
                return;
            case 5:
                meb mebVar2 = (meb) obj3;
                ((boolean[]) obj2)[0] = true;
                mebVar2.e2.setLoading(false);
                mebVar2.j1(j3, (kyc) obj);
                return;
            case 6:
                ((ygb) obj2).c0((fi7) obj, ((afb) obj3).a, this.c, true, true, null);
                return;
            case 7:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                d61 b0 = d61.b0((yx1) obj3);
                TLRPC.Document document = ((TL_stars.StarGift) obj2).sticker;
                String M0 = xo6.M0(2131744559, null);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = cn.W2(xo6.G((int) j3, "StarsGiftCompletedText", new Object[0]));
                }
                b0.s(document, M0, spannableStringBuilder).k(true);
                return;
            case 8:
                ((ygb) obj3).g0((LaunchActivity) obj2, j3, (String) obj);
                return;
            case 9:
                ygb ygbVar = (ygb) obj3;
                TLObject tLObject = (TLObject) obj2;
                kyc kycVar2 = (kyc) obj;
                if (!(tLObject instanceof TL_stars.starGiftUpgradePreview)) {
                    kycVar2.a(null);
                    return;
                }
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) tLObject;
                ygbVar.M.put(Long.valueOf(j3), stargiftupgradepreview);
                kycVar2.a(stargiftupgradepreview);
                return;
            case 10:
                upb upbVar = (upb) obj3;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList25 = upbVar.h;
                ArrayList arrayList26 = upbVar.g;
                int i5 = upbVar.a;
                StringBuilder sb = new StringBuilder("StoriesController update stories for dialog ");
                long j6 = this.c;
                sb.append(j6);
                tk4.b(sb.toString());
                upbVar.q0(j6, Collections.singletonList(tL_updateStory.story), false);
                upbVar.o0(j6, Collections.singletonList(tL_updateStory.story), true);
                mv6 mv6Var2 = upbVar.i;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) mv6Var2.f(j6);
                ArrayList arrayList27 = new ArrayList();
                int i6 = upbVar.u;
                TL_stories.StoryItem storyItem3 = tL_updateStory.story;
                if (peerStories != null) {
                    if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                        j2 = j6;
                        h58.o0.b(new y48(h58.n(i5), j6, storyItem3.id, (byte) 0));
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
                                storyItem3 = upb.e(storyItem4, storyItem3);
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
                            tk4.b("StoriesController can't add new story DELETED");
                            return;
                        }
                        if (kqb.w(i5, storyItem3)) {
                            tk4.b("StoriesController can't add new story isExpired");
                            return;
                        }
                        if (j2 > 0 && (user == null || (!user.self && !upbVar.N(user)))) {
                            tk4.b("StoriesController can't add new story user is not contact");
                            return;
                        }
                        arrayList27.add(storyItem3);
                        peerStories.stories.add(storyItem3);
                        tk4.b("StoriesController add new story id=" + storyItem3.id + " total stories count " + peerStories.stories.size());
                        upbVar.Y(j2, storyItem3);
                        upbVar.f(peerStories);
                        z2 = true;
                        z4 = true;
                    }
                    if (z4) {
                        if (!peerStories.stories.isEmpty() || upbVar.L(j2)) {
                            Collections.sort(peerStories.stories, upb.X);
                        } else {
                            arrayList26.remove(peerStories);
                            arrayList25.remove(peerStories);
                            mv6Var2.l(km3.n(peerStories.peer));
                            upbVar.u--;
                        }
                    }
                    if (i6 != upbVar.u) {
                        upbVar.l.edit().putInt("total_stores", upbVar.u).apply();
                    }
                    upbVar.u(arrayList26);
                    upbVar.u(arrayList25);
                    if (z2) {
                        if (tL_updateStory.story instanceof TL_stories.TL_storyItemDeleted) {
                            i2 = 0;
                            j38.f(i5).k(j38.F5, Long.valueOf(j2), Integer.valueOf(tL_updateStory.story.id));
                        } else {
                            i2 = 0;
                        }
                        j38.f(i5).k(j38.E5, new Object[i2]);
                    }
                    pq7.v1(i5).B();
                    return;
                }
                j2 = j6;
                if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                    tk4.b("StoriesController can't add user " + j2 + " with new story DELETED");
                    return;
                }
                if (kqb.w(i5, storyItem3)) {
                    tk4.b("StoriesController can't add user " + j2 + " with new story isExpired");
                    return;
                }
                if (j2 > 0 && (user == null || (!user.self && !upbVar.N(user)))) {
                    tk4.b("StoriesController can't add user cause is not contact");
                    return;
                }
                TL_stories.PeerStories tL_peerStories = new TL_stories.TL_peerStories();
                tL_peerStories.peer = tL_updateStory.peer;
                tL_peerStories.stories.add(tL_updateStory.story);
                y50.q(tL_updateStory.story.id, new StringBuilder("StoriesController add new user with story id="));
                long n = km3.n(tL_peerStories.peer);
                upbVar.d0(n, tL_peerStories);
                if (n != hwc.h(hwc.w0).n) {
                    TLRPC.User a2 = pq7.v1(i5).a2(Long.valueOf(n));
                    upbVar.f(tL_peerStories);
                    if (a2 != null && !a2.stories_hidden) {
                        upbVar.Z(tL_peerStories);
                    }
                }
                tk4.b("StoriesController applyNewStories " + n);
                upbVar.q0(n, tL_peerStories.stories, false);
                upbVar.u = upbVar.u + 1;
                upbVar.Q(j2);
                z2 = true;
                if (i6 != upbVar.u) {
                }
                upbVar.u(arrayList26);
                upbVar.u(arrayList25);
                if (z2) {
                }
                pq7.v1(i5).B();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) obj2;
                se6 se6Var = (se6) obj;
                upb upbVar2 = ((cpb) obj3).c;
                int i8 = upbVar2.a;
                if (tLObject2 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject2;
                    pq7.v1(i8).o4(tL_stories_peerStories.users, false);
                    pq7.v1(i8).h4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories2 = tL_stories_peerStories.stories;
                    if (peerStories2 != null) {
                        while (true) {
                            if (i3 < peerStories2.stories.size()) {
                                if (!(peerStories2.stories.get(i3).media instanceof TLRPC.TL_messageMediaVideoStream) || (peerStories2.stories.get(i3) instanceof TL_stories.TL_storyItemSkipped)) {
                                    i3++;
                                } else {
                                    mv6 mv6Var3 = upbVar2.E;
                                    storyItem2 = peerStories2.stories.get(i3);
                                    mv6Var3.k(j3, storyItem2);
                                }
                            }
                        }
                    }
                }
                se6Var.a(storyItem2);
                return;
            case 12:
                TLObject tLObject3 = (TLObject) obj2;
                kyc kycVar3 = (kyc) obj;
                upb upbVar3 = ((dpb) obj3).c;
                if (tLObject3 != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject3;
                    pq7.v1(upbVar3.a).o4(tL_stories_stories.users, false);
                    pq7.v1(upbVar3.a).h4(tL_stories_stories.chats, false);
                    if (tL_stories_stories.stories.size() > 0) {
                        mv6 mv6Var4 = upbVar3.E;
                        storyItem = tL_stories_stories.stories.get(0);
                        mv6Var4.k(j3, storyItem);
                    }
                }
                kycVar3.a(storyItem);
                return;
            case 13:
                long j7 = this.c;
                cn.h3(new wya(obj3, obj2, j7, (byte) 9), 500L);
                ((hqb) obj).f(j7);
                return;
            case 14:
                a();
                return;
            case 15:
                rtb rtbVar = (rtb) obj3;
                boolean T = hh2.T((TLRPC.Chat) obj);
                long j8 = this.c;
                TLRPC.ChatFull I0 = ((et7) obj2).I0(j8, T, true, true);
                if (I0 == null || (chatParticipants = I0.participants) == null || ((arrayList5 = chatParticipants.participants) != null && arrayList5.size() < I0.participants_count - 1)) {
                    cn.g3(new wt2((f38) rtbVar, T, j8, (byte) 5));
                    return;
                } else {
                    cn.g3(new wya((Object) rtbVar, j8, (Object) I0, (byte) 10));
                    return;
                }
            case 16:
                b();
                return;
            case 17:
                imc imcVar = (imc) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                ((g76) obj2).v();
                TLRPC.User a22 = pq7.v1(imcVar.e).a2(Long.valueOf(j3));
                if (a22 != null) {
                    yx1 yx1Var = imcVar.s;
                    el.q(yx1Var, -1, a22, chat, true, new l32((Object) imcVar, j3, (byte) 16), yx1Var.getResourceProvider());
                    return;
                }
                return;
            case 18:
                imc imcVar2 = (imc) obj3;
                ArrayList arrayList29 = (ArrayList) obj;
                imcVar2.o0.removeAll((HashSet) obj2);
                imcVar2.n();
                int size = arrayList29.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj4 = arrayList29.get(i9);
                    i9++;
                    long intValue = ((Integer) obj4).intValue();
                    if (j3 == intValue) {
                        imcVar2.k(intValue, false);
                        return;
                    }
                }
                return;
            default:
                ((VideoCapturerDevice) obj3).lambda$init$3((CameraEnumerator) obj2, (String) obj, j3);
                return;
        }
    }

    public /* synthetic */ ti9(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ti9(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ ti9(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
