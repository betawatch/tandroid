// default package

import android.os.SystemClock;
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
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.webrtc.CameraEnumerator;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ca9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ ca9(vjb vjbVar, TLRPC.Chat chat, am7 am7Var, long j) {
        this.a = (byte) 15;
        this.d = vjbVar;
        this.e = chat;
        this.b = am7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        final vhb vhbVar = (vhb) this.d;
        final kq kqVar = (kq) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!vhbVar.h) {
            try {
                long h = vhbVar.h(j, 0L);
                if (h < 0) {
                    if (kqVar != null) {
                        bm.f3(new Runnable() { // from class: ihb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                kq kqVar2 = kqVar;
                                vhb vhbVar2 = vhbVar;
                                switch (b2) {
                                    case 0:
                                        vhbVar2.j(kqVar2.b, (nhb) kqVar2.c, (lp3) kqVar2.d, null);
                                        break;
                                    default:
                                        vhbVar2.j(kqVar2.b, (nhb) kqVar2.c, (lp3) kqVar2.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    } else {
                        if (h == -2) {
                            bm.f3(new teb((Object) vhbVar, (Object) runnable, (byte) 19));
                            return;
                        }
                        return;
                    }
                }
                int b2 = vhb.b(h);
                nhb nhbVar = new nhb();
                long j2 = b2 * 30000;
                byte b3 = b;
                kq kqVar2 = kqVar;
                nhbVar.b = Math.max(0L, j2 - 3500);
                nhbVar.c = ((b2 + 1) * 30000) + 3500;
                final byte b4 = 1;
                long[] jArr = new long[1];
                jArr[b3] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] e = vhbVar.e(vhbVar.c, nhbVar.b, nhbVar.c, jArr, vhbVar.o);
                nhbVar.a = e;
                nhbVar.d = jArr[b3];
                if (e == null || vhbVar.h) {
                    return;
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String[] strArr = new String[1];
                boolean[] zArr = new boolean[1];
                lp3 t = DictationAsr.t(nhbVar.a, strArr, zArr);
                StringBuilder sb = new StringBuilder();
                sb.append("Dictation: captions: chunk ");
                sb.append(b2);
                sb.append(" heard in ");
                sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                sb.append(" ms (decoded in ");
                sb.append(elapsedRealtime2 - elapsedRealtime);
                sb.append(" ms): ");
                if (t != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(t);
                    sb2.append(zArr[b3] ? "" : ", unsure");
                    str = sb2.toString();
                } else {
                    str = strArr[b3];
                    if (str == null) {
                        str = "no verdict";
                    }
                }
                sb.append(str);
                cg4.b(sb.toString());
                if (t != null) {
                    if (zArr[b3]) {
                        bm.f3(new jhb(vhbVar, b2, nhbVar, t, strArr, (byte) 0));
                        return;
                    }
                    kqVar = kqVar2 == null ? new kq(b2, nhbVar, t) : kqVar2;
                    i++;
                    if (i >= 3) {
                        bm.f3(new Runnable() { // from class: ihb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b4;
                                kq kqVar22 = kqVar;
                                vhb vhbVar2 = vhbVar;
                                switch (b22) {
                                    case 0:
                                        vhbVar2.j(kqVar22.b, (nhb) kqVar22.c, (lp3) kqVar22.d, null);
                                        break;
                                    default:
                                        vhbVar2.j(kqVar22.b, (nhb) kqVar22.c, (lp3) kqVar22.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    j = nhbVar.c;
                    b = b3;
                } else if (strArr[b3] != null) {
                    bm.f3(new jhb(vhbVar, b2, nhbVar, t, strArr, (byte) 0));
                    return;
                } else {
                    kqVar = kqVar2;
                    j = nhbVar.c;
                    b = b3;
                }
            } catch (Throwable th) {
                cg4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        b9c b9cVar = (b9c) this.d;
        TLObject tLObject = (TLObject) this.b;
        jac jacVar = (jac) this.e;
        b9cVar.getClass();
        ArrayList arrayList = new ArrayList();
        a9c a9cVar = null;
        int i = 0;
        if (tLObject instanceof TLRPC.TL_messages_forumTopics) {
            TLRPC.TL_messages_forumTopics tL_messages_forumTopics = (TLRPC.TL_messages_forumTopics) tLObject;
            uo6 uo6Var = new uo6();
            for (int i2 = 0; i2 < tL_messages_forumTopics.messages.size(); i2++) {
                uo6Var.k(tL_messages_forumTopics.messages.get(i2).id, tL_messages_forumTopics.messages.get(i2));
            }
            b9cVar.getMessagesController().k4(tL_messages_forumTopics.users, false);
            b9cVar.getMessagesController().d4(tL_messages_forumTopics.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = tL_messages_forumTopics.topics;
            long j = this.c;
            b9cVar.u(j, arrayList2, uo6Var, false, 2, -1);
            b9cVar.getMessagesStorage().G1(b9cVar.getConnectionsManager().getCurrentTime(), -j, (List) b9cVar.a.f(j), true);
            b9cVar.getMessagesStorage().n1(tL_messages_forumTopics.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = tL_messages_forumTopics.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic f = b9cVar.f(j, tL_forumTopic2.id);
                if (f != null) {
                    tL_forumTopic2 = f;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = tL_messages_forumTopics.count;
            if (!tL_messages_forumTopics.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) o40.h(1, tL_messages_forumTopics.topics);
                TLRPC.Message message = (TLRPC.Message) uo6Var.f(tL_forumTopic3.top_message);
                a9cVar = new a9c();
                if (tL_messages_forumTopics.order_by_create_date) {
                    i = tL_forumTopic3.date;
                } else if (message != null) {
                    i = message.date;
                }
                a9cVar.a = i;
                a9cVar.b = tL_forumTopic3.top_message;
                a9cVar.c = tL_forumTopic3.id;
            }
            i = i4;
        }
        jacVar.a(arrayList, a9cVar, Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:224:0x065c, code lost:
    
        if (r17 != null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x065e, code lost:
    
        r17.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0661, code lost:
    
        bm.f3(new ag7((java.lang.Object) r3, (java.lang.Object) r2, (java.lang.Object) r15, (java.lang.Object) r8, (java.lang.Object) r7, (java.lang.Object) r45, (byte) 28));
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0673, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0631, code lost:
    
        if (r17 != null) goto L240;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0391  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03aa  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x0659  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x067e  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0763  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0842  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        bb7 bb7Var;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        ArrayList arrayList;
        k2a k2aVar;
        int i;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor3;
        SQLiteCursor sQLiteCursor4;
        ArrayList arrayList3;
        j2a j2aVar;
        boolean z;
        SQLiteCursor sQLiteCursor5;
        ArrayList arrayList4;
        k2a k2aVar2;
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
                ea9 ea9Var = (ea9) obj3;
                am7 am7Var = (am7) obj2;
                da9 da9Var = (da9) obj;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    sQLiteCursor = am7Var.b.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", Integer.valueOf(da9Var.a));
                    try {
                        try {
                            if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                bb7Var = null;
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
                                am7.d(TLdeserialize, arrayList6, arrayList7, null);
                                bb7Var = new bb7(ea9Var.a, TLdeserialize, false, true);
                            }
                            sQLiteCursor.dispose();
                            bb7 bb7Var2 = bb7Var;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            if (!arrayList7.isEmpty()) {
                                am7Var.R(TextUtils.join(",", arrayList7), arrayList9);
                            }
                            if (!arrayList6.isEmpty()) {
                                am7Var.m0(arrayList6, arrayList8, false);
                            }
                            bm.f3(new c98((Object) ea9Var, (Object) arrayList8, (Object) arrayList9, (Object) da9Var, (Object) bb7Var2, (byte) 14));
                        } catch (Exception e) {
                            e = e;
                            cg4.g(e, true);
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
                l2a l2aVar = (l2a) obj3;
                am7 am7Var2 = (am7) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                SQLiteDatabase sQLiteDatabase = am7Var2.b;
                ArrayList arrayList11 = new ArrayList();
                uo6 uo6Var = new uo6();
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
                            k2aVar = (k2a) arrayList10.get(i4);
                            i = i4;
                            arrayList = arrayList16;
                            arrayList2 = arrayList10;
                            try {
                                sQLiteCursor2 = sQLiteCursor6;
                            } catch (Exception e3) {
                                e = e3;
                                arrayList16 = arrayList;
                                cg4.g(e, true);
                                if (sQLiteCursor6 != null) {
                                }
                                bm.f3(new ag7((Object) l2aVar, (Object) arrayList15, (Object) arrayList16, (Object) arrayList17, (Object) arrayList11, (Object) uo6Var, (byte) 29));
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            try {
                                sQLiteCursor6 = sQLiteDatabase.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = ? AND topic_id = ? ORDER BY mid DESC LIMIT 1", Long.valueOf(j3), Long.valueOf(k2aVar.a));
                                if (sQLiteCursor6.next()) {
                                    sQLiteCursor6.intValue(0);
                                    NativeByteBuffer byteBufferValue2 = sQLiteCursor6.byteBufferValue(1);
                                    TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(true), true);
                                    am7.d(TLdeserialize2, arrayList12, arrayList13, arrayList14);
                                    uo6Var.k(k2aVar.a, TLdeserialize2);
                                } else {
                                    arrayList11.add(Long.valueOf(k2aVar.a));
                                }
                                sQLiteCursor6.dispose();
                                i4 = i + 1;
                                arrayList10 = arrayList2;
                                arrayList16 = arrayList;
                            } catch (Exception e4) {
                                e = e4;
                                arrayList16 = arrayList;
                                sQLiteCursor6 = sQLiteCursor2;
                                cg4.g(e, true);
                                if (sQLiteCursor6 != null) {
                                }
                                bm.f3(new ag7((Object) l2aVar, (Object) arrayList15, (Object) arrayList16, (Object) arrayList17, (Object) arrayList11, (Object) uo6Var, (byte) 29));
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
                    } catch (Exception e5) {
                        e = e5;
                    }
                }
                sQLiteCursor2 = sQLiteCursor6;
                arrayList = arrayList16;
                if (!arrayList12.isEmpty()) {
                    am7Var2.m0(arrayList12, arrayList15, false);
                }
                if (arrayList13.isEmpty()) {
                    arrayList16 = arrayList;
                } else {
                    arrayList16 = arrayList;
                    try {
                        am7Var2.R(TextUtils.join(",", arrayList13), arrayList16);
                    } catch (Exception e6) {
                        e = e6;
                        sQLiteCursor6 = sQLiteCursor2;
                        cg4.g(e, true);
                        if (sQLiteCursor6 != null) {
                            sQLiteCursor6.dispose();
                        }
                        bm.f3(new ag7((Object) l2aVar, (Object) arrayList15, (Object) arrayList16, (Object) arrayList17, (Object) arrayList11, (Object) uo6Var, (byte) 29));
                        return;
                    }
                }
                if (!arrayList14.isEmpty()) {
                    am7Var2.M(TextUtils.join(",", arrayList14), arrayList17);
                }
                if (sQLiteCursor2 != null) {
                    sQLiteCursor2.dispose();
                }
                bm.f3(new ag7((Object) l2aVar, (Object) arrayList15, (Object) arrayList16, (Object) arrayList17, (Object) arrayList11, (Object) uo6Var, (byte) 29));
                return;
            case 2:
                l2a l2aVar2 = (l2a) obj3;
                am7 am7Var3 = (am7) obj2;
                j2a j2aVar2 = (j2a) obj;
                SQLiteDatabase sQLiteDatabase2 = am7Var3.b;
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = new ArrayList();
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                ArrayList arrayList22 = new ArrayList();
                ArrayList arrayList23 = new ArrayList();
                ArrayList arrayList24 = new ArrayList();
                try {
                    try {
                        j2aVar = j2aVar2;
                    } catch (Exception e7) {
                        e = e7;
                        arrayList3 = arrayList22;
                        j2aVar = j2aVar2;
                    }
                    try {
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT did, date, last_mid, pinned, flags, folder_id, last_mid_group, count, unread_count, max_read_id, read_outbox FROM saved_dialogs WHERE forumChatId = ? ORDER BY pinned ASC, date DESC", 0);
                        sQLiteCursor4 = null;
                        while (queryFinalized2.next()) {
                            try {
                                try {
                                    try {
                                        k2aVar2 = new k2a();
                                        j = j3;
                                        k2aVar2.a = queryFinalized2.longValue(0);
                                        k2aVar2.j = queryFinalized2.intValue(1);
                                        k2aVar2.c = queryFinalized2.intValue(2);
                                        k2aVar2.k = queryFinalized2.intValue(3);
                                        k2aVar2.i = (queryFinalized2.intValue(4) & 1) != 0;
                                        k2aVar2.b = k2aVar2.k != 999;
                                        k2aVar2.e = queryFinalized2.intValue(7);
                                        k2aVar2.f = queryFinalized2.longValue(8);
                                        k2aVar2.g = queryFinalized2.longValue(9);
                                        k2aVar2.h = queryFinalized2.longValue(10);
                                        long j4 = k2aVar2.a;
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
                                                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_topics WHERE uid = ? AND mid = ? AND topic_id = ?", Long.valueOf(j), Integer.valueOf(k2aVar2.c), Long.valueOf(k2aVar2.a));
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
                                    am7.d(TLdeserialize3, arrayList19, arrayList20, arrayList21);
                                    k2aVar2.d = new bb7(l2aVar2.a, TLdeserialize3, null, null, null, null, null, false, false, 0L, false, false, true, 0);
                                }
                                queryFinalized.dispose();
                                arrayList18.add(k2aVar2);
                                sQLiteCursor4 = queryFinalized;
                                arrayList22 = arrayList4;
                                j3 = j;
                                queryFinalized2 = sQLiteCursor5;
                            } catch (Exception e12) {
                                e = e12;
                                sQLiteCursor4 = queryFinalized;
                                arrayList3 = arrayList4;
                                z = true;
                                cg4.g(e, z);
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
                                am7Var3.m0(arrayList19, arrayList3, false);
                            } catch (Exception e13) {
                                e = e13;
                                z = true;
                                cg4.g(e, z);
                                if (sQLiteCursor5 != null) {
                                    sQLiteCursor5.dispose();
                                    break;
                                }
                            }
                        } else {
                            arrayList3 = arrayList4;
                        }
                        if (!arrayList20.isEmpty()) {
                            am7Var3.R(TextUtils.join(",", arrayList20), arrayList23);
                        }
                        if (!arrayList21.isEmpty()) {
                            am7Var3.M(TextUtils.join(",", arrayList21), arrayList24);
                        }
                        sQLiteCursor5.dispose();
                        break;
                    } catch (Exception e14) {
                        e = e14;
                        arrayList3 = arrayList22;
                        z = true;
                        sQLiteCursor4 = null;
                        sQLiteCursor5 = null;
                        cg4.g(e, z);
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
                t4b t4bVar = (t4b) obj3;
                zmc zmcVar = (zmc) obj;
                if (((e7b) obj2).e) {
                    t4bVar.g1(j3, zmcVar);
                    return;
                }
                e41 Q = t4bVar.j().Q(R.raw.error, 36, ii6.a0(null, null, 2131743436, "NO_BALANCE"));
                Q.u = true;
                Q.j();
                return;
            case 4:
                hh2 e15 = hh2.e(((t4b) obj3).a);
                lzb lzbVar = new lzb(null, ((TL_stars.TL_starGiftUnique) obj2).slug);
                long j5 = this.c;
                e15.q(j5, lzbVar, null, true);
                ((om3) obj).presentFragment(gw1.da(j5), true);
                return;
            case 5:
                t4b t4bVar2 = (t4b) obj3;
                ((boolean[]) obj2)[0] = true;
                t4bVar2.b2.setLoading(false);
                t4bVar2.g1(j3, (zmc) obj);
                return;
            case 6:
                ((e7b) obj2).c0((bb7) obj, ((h5b) obj3).a, this.c, true, true, null);
                return;
            case 7:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                m41 b0 = m41.b0((gw1) obj3);
                TLRPC.Document document = ((TL_stars.StarGift) obj2).sticker;
                String M0 = ii6.M0(2131744669, null);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = bm.V2(ii6.G((int) j3, "StarsGiftCompletedText", new Object[0]));
                }
                b0.s(document, M0, spannableStringBuilder).k(true);
                return;
            case 8:
                ((e7b) obj3).g0((LaunchActivity) obj2, j3, (String) obj);
                return;
            case 9:
                e7b e7bVar = (e7b) obj3;
                TLObject tLObject = (TLObject) obj2;
                zmc zmcVar2 = (zmc) obj;
                if (!(tLObject instanceof TL_stars.starGiftUpgradePreview)) {
                    zmcVar2.a(null);
                    return;
                }
                TL_stars.starGiftUpgradePreview stargiftupgradepreview = (TL_stars.starGiftUpgradePreview) tLObject;
                e7bVar.M.put(Long.valueOf(j3), stargiftupgradepreview);
                zmcVar2.a(stargiftupgradepreview);
                return;
            case 10:
                cgb cgbVar = (cgb) obj3;
                TL_stories.TL_updateStory tL_updateStory = (TL_stories.TL_updateStory) obj2;
                TLRPC.User user = (TLRPC.User) obj;
                ArrayList arrayList25 = cgbVar.h;
                ArrayList arrayList26 = cgbVar.g;
                int i5 = cgbVar.a;
                StringBuilder sb = new StringBuilder("StoriesController update stories for dialog ");
                long j6 = this.c;
                sb.append(j6);
                cg4.b(sb.toString());
                cgbVar.q0(j6, Collections.singletonList(tL_updateStory.story), false);
                cgbVar.o0(j6, Collections.singletonList(tL_updateStory.story), true);
                uo6 uo6Var2 = cgbVar.i;
                TL_stories.PeerStories peerStories = (TL_stories.PeerStories) uo6Var2.f(j6);
                ArrayList arrayList27 = new ArrayList();
                int i6 = cgbVar.u;
                TL_stories.StoryItem storyItem2 = tL_updateStory.story;
                if (peerStories != null) {
                    if (storyItem2 instanceof TL_stories.TL_storyItemDeleted) {
                        j2 = j6;
                        qx7.l0.b(new hx7(qx7.n(i5), j6, storyItem2.id, (byte) 0));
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
                                o40.q(storyItem2.id, new StringBuilder("StoriesController remove story id="));
                                z3 = true;
                                z4 = true;
                            } else {
                                TL_stories.StoryItem storyItem3 = arrayList28.get(i7);
                                storyItem2 = cgb.e(storyItem3, storyItem2);
                                arrayList27.add(storyItem2);
                                peerStories.stories.set(i7, storyItem2);
                                if (storyItem2.attachPath == null) {
                                    storyItem2.attachPath = storyItem3.attachPath;
                                }
                                if (storyItem2.firstFramePath == null) {
                                    storyItem2.firstFramePath = storyItem3.firstFramePath;
                                }
                                o40.q(storyItem2.id, new StringBuilder("StoriesController update story id="));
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
                            cg4.b("StoriesController can't add new story DELETED");
                            return;
                        }
                        if (sgb.w(i5, storyItem2)) {
                            cg4.b("StoriesController can't add new story isExpired");
                            return;
                        }
                        if (j2 > 0 && (user == null || (!user.self && !cgbVar.N(user)))) {
                            cg4.b("StoriesController can't add new story user is not contact");
                            return;
                        }
                        arrayList27.add(storyItem2);
                        peerStories.stories.add(storyItem2);
                        cg4.b("StoriesController add new story id=" + storyItem2.id + " total stories count " + peerStories.stories.size());
                        cgbVar.Y(j2, storyItem2);
                        cgbVar.f(peerStories);
                        z2 = true;
                        z4 = true;
                    }
                    if (z4) {
                        if (!peerStories.stories.isEmpty() || cgbVar.L(j2)) {
                            Collections.sort(peerStories.stories, cgb.X);
                        } else {
                            arrayList26.remove(peerStories);
                            arrayList25.remove(peerStories);
                            uo6Var2.l(si3.n(peerStories.peer));
                            cgbVar.u--;
                        }
                    }
                    if (i6 != cgbVar.u) {
                        cgbVar.l.edit().putInt("total_stores", cgbVar.u).apply();
                    }
                    cgbVar.u(arrayList26);
                    cgbVar.u(arrayList25);
                    if (z2) {
                        if (tL_updateStory.story instanceof TL_stories.TL_storyItemDeleted) {
                            i2 = 0;
                            sv7.f(i5).k(sv7.B5, Long.valueOf(j2), Integer.valueOf(tL_updateStory.story.id));
                        } else {
                            i2 = 0;
                        }
                        sv7.f(i5).k(sv7.A5, new Object[i2]);
                    }
                    mj7.s1(i5).B();
                    return;
                }
                j2 = j6;
                if (storyItem2 instanceof TL_stories.TL_storyItemDeleted) {
                    cg4.b("StoriesController can't add user " + j2 + " with new story DELETED");
                    return;
                }
                if (sgb.w(i5, storyItem2)) {
                    cg4.b("StoriesController can't add user " + j2 + " with new story isExpired");
                    return;
                }
                if (j2 > 0 && (user == null || (!user.self && !cgbVar.N(user)))) {
                    cg4.b("StoriesController can't add user cause is not contact");
                    return;
                }
                TL_stories.TL_peerStories tL_peerStories = new TL_stories.TL_peerStories();
                tL_peerStories.peer = tL_updateStory.peer;
                tL_peerStories.stories.add(tL_updateStory.story);
                o40.q(tL_updateStory.story.id, new StringBuilder("StoriesController add new user with story id="));
                long n = si3.n(tL_peerStories.peer);
                cgbVar.d0(n, tL_peerStories);
                if (n != glc.h(glc.t0).n) {
                    TLRPC.User X1 = mj7.s1(i5).X1(Long.valueOf(n));
                    cgbVar.f(tL_peerStories);
                    if (X1 != null && !X1.stories_hidden) {
                        cgbVar.Z(tL_peerStories);
                    }
                }
                cg4.b("StoriesController applyNewStories " + n);
                cgbVar.q0(n, tL_peerStories.stories, false);
                cgbVar.u = cgbVar.u + 1;
                cgbVar.Q(j2);
                z2 = true;
                if (i6 != cgbVar.u) {
                }
                cgbVar.u(arrayList26);
                cgbVar.u(arrayList25);
                if (z2) {
                }
                mj7.s1(i5).B();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) obj2;
                f86 f86Var = (f86) obj;
                cgb cgbVar2 = ((mfb) obj3).c;
                int i8 = cgbVar2.a;
                if (tLObject2 != null) {
                    TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject2;
                    mj7.s1(i8).k4(tL_stories_peerStories.users, false);
                    mj7.s1(i8).d4(tL_stories_peerStories.chats, false);
                    TL_stories.PeerStories peerStories2 = tL_stories_peerStories.stories;
                    if (peerStories2 != null) {
                        while (true) {
                            if (i3 < peerStories2.stories.size()) {
                                if (!(peerStories2.stories.get(i3).media instanceof TLRPC.TL_messageMediaVideoStream) || (peerStories2.stories.get(i3) instanceof TL_stories.TL_storyItemSkipped)) {
                                    i3++;
                                } else {
                                    uo6 uo6Var3 = cgbVar2.E;
                                    storyItem = peerStories2.stories.get(i3);
                                    uo6Var3.k(j3, storyItem);
                                }
                            }
                        }
                    }
                }
                f86Var.a(storyItem);
                return;
            case 12:
                TLObject tLObject3 = (TLObject) obj2;
                zmc zmcVar3 = (zmc) obj;
                cgb cgbVar3 = ((nfb) obj3).c;
                if (tLObject3 != null) {
                    TL_stories.TL_stories_stories tL_stories_stories = (TL_stories.TL_stories_stories) tLObject3;
                    mj7.s1(cgbVar3.a).k4(tL_stories_stories.users, false);
                    mj7.s1(cgbVar3.a).d4(tL_stories_stories.chats, false);
                    if (tL_stories_stories.stories.size() > 0) {
                        uo6 uo6Var4 = cgbVar3.E;
                        storyItem = tL_stories_stories.stories.get(0);
                        uo6Var4.k(j3, storyItem);
                    }
                }
                zmcVar3.a(storyItem);
                return;
            case 13:
                long j7 = this.c;
                bm.g3(new jfb((rgb) obj3, (View) obj2, j7, (byte) 4), 500L);
                ((pgb) obj).f(j7);
                return;
            case 14:
                a();
                return;
            case 15:
                vjb vjbVar = (vjb) obj3;
                boolean T = bf2.T((TLRPC.Chat) obj);
                long j8 = this.c;
                TLRPC.ChatFull I0 = ((am7) obj2).I0(j8, T, true, true);
                if (I0 == null || (chatParticipants = I0.participants) == null || ((arrayList5 = chatParticipants.participants) != null && arrayList5.size() < I0.participants_count - 1)) {
                    bm.f3(new or2((ov7) vjbVar, T, j8, (byte) 3));
                    return;
                } else {
                    bm.f3(new jfb(vjbVar, j8, I0, (byte) 5));
                    return;
                }
            case 16:
                b();
                return;
            case 17:
                tbc tbcVar = (tbc) obj3;
                TLRPC.Chat chat = (TLRPC.Chat) obj;
                ((t06) obj2).v();
                TLRPC.User X12 = mj7.s1(tbcVar.e).X1(Long.valueOf(j3));
                if (X12 != null) {
                    gw1 gw1Var = tbcVar.s;
                    dk.q(gw1Var, -1, X12, chat, true, new m12((Object) tbcVar, j3, (byte) 14), gw1Var.getResourceProvider());
                    return;
                }
                return;
            case 18:
                tbc tbcVar2 = (tbc) obj3;
                ArrayList arrayList29 = (ArrayList) obj;
                tbcVar2.l0.removeAll((HashSet) obj2);
                tbcVar2.n();
                int size = arrayList29.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj4 = arrayList29.get(i9);
                    i9++;
                    long intValue = ((Integer) obj4).intValue();
                    if (j3 == intValue) {
                        tbcVar2.k(intValue, false);
                        return;
                    }
                }
                return;
            default:
                ((VideoCapturerDevice) obj3).lambda$init$3((CameraEnumerator) obj2, (String) obj, j3);
                return;
        }
    }

    public /* synthetic */ ca9(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ ca9(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ ca9(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
