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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class hb9 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ hb9(sjb sjbVar, bxb bxbVar, cn7 cn7Var, long j) {
        this.a = (byte) 15;
        this.d = sjbVar;
        this.e = bxbVar;
        this.b = cn7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        final uhb uhbVar = (uhb) this.d;
        final wq wqVar = (wq) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!uhbVar.i) {
            try {
                long i2 = uhbVar.i(j, 0L);
                if (i2 < 0) {
                    if (wqVar != null) {
                        nm.h3(new Runnable() { // from class: ehb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                wq wqVar2 = wqVar;
                                uhb uhbVar2 = uhbVar;
                                switch (b2) {
                                    case 0:
                                        uhbVar2.m(wqVar2.b, (mhb) wqVar2.c, (cl2) wqVar2.d, null);
                                        break;
                                    default:
                                        uhbVar2.m(wqVar2.b, (mhb) wqVar2.c, (cl2) wqVar2.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    } else {
                        if (i2 == -2) {
                            nm.h3(new ufb(uhbVar, runnable, (byte) 14));
                            return;
                        }
                        return;
                    }
                }
                int c = uhb.c(i2);
                mhb mhbVar = new mhb();
                long j2 = c * 30000;
                byte b2 = b;
                wq wqVar2 = wqVar;
                mhbVar.b = Math.max(0L, j2 - 3500);
                mhbVar.c = ((c + 1) * 30000) + 3500;
                final byte b3 = 1;
                long[] jArr = new long[1];
                jArr[b2] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] e = uhbVar.e(uhbVar.c, mhbVar.b, mhbVar.c, jArr, uhbVar.p);
                mhbVar.a = e;
                mhbVar.d = jArr[b2];
                if (e == null || uhbVar.i) {
                    return;
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String[] strArr = new String[1];
                boolean[] zArr = new boolean[1];
                cl2 C = DictationAsr.C(mhbVar.a, strArr, zArr);
                StringBuilder sb = new StringBuilder();
                sb.append("Dictation: captions: chunk ");
                sb.append(c);
                sb.append(" heard in ");
                sb.append(SystemClock.elapsedRealtime() - elapsedRealtime2);
                sb.append(" ms (decoded in ");
                sb.append(elapsedRealtime2 - elapsedRealtime);
                sb.append(" ms): ");
                if (C != null) {
                    StringBuilder sb2 = new StringBuilder();
                    sb2.append(C);
                    sb2.append(zArr[b2] ? "" : ", unsure");
                    str = sb2.toString();
                } else {
                    str = strArr[b2];
                    if (str == null) {
                        str = "no verdict";
                    }
                }
                sb.append(str);
                ug4.b(sb.toString());
                if (C != null) {
                    if (zArr[b2]) {
                        nm.h3(new wcb((Object) uhbVar, c, (Object) mhbVar, (Object) C, (Object) strArr, (byte) 1));
                        return;
                    }
                    wqVar = wqVar2 == null ? new wq(c, mhbVar, C) : wqVar2;
                    i++;
                    if (i >= 3) {
                        nm.h3(new Runnable() { // from class: ehb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b3;
                                wq wqVar22 = wqVar;
                                uhb uhbVar2 = uhbVar;
                                switch (b22) {
                                    case 0:
                                        uhbVar2.m(wqVar22.b, (mhb) wqVar22.c, (cl2) wqVar22.d, null);
                                        break;
                                    default:
                                        uhbVar2.m(wqVar22.b, (mhb) wqVar22.c, (cl2) wqVar22.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    j = mhbVar.c;
                    b = b2;
                } else if (strArr[b2] != null) {
                    nm.h3(new wcb((Object) uhbVar, c, (Object) mhbVar, (Object) C, (Object) strArr, (byte) 1));
                    return;
                } else {
                    wqVar = wqVar2;
                    j = mhbVar.c;
                    b = b2;
                }
            } catch (Throwable th) {
                ug4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        wwe wweVar = (wwe) this.d;
        TLObject tLObject = (TLObject) this.b;
        gye gyeVar = (gye) this.e;
        wweVar.getClass();
        ArrayList arrayList = new ArrayList();
        vwe vweVar = null;
        int i = 0;
        if (tLObject instanceof ued) {
            ued uedVar = (ued) tLObject;
            sp6 sp6Var = new sp6();
            for (int i2 = 0; i2 < uedVar.messages.size(); i2++) {
                sp6Var.k(uedVar.messages.get(i2).id, uedVar.messages.get(i2));
            }
            wweVar.getMessagesController().o4(uedVar.users, false);
            wweVar.getMessagesController().h4(uedVar.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = uedVar.topics;
            long j = this.c;
            wweVar.v(j, arrayList2, sp6Var, false, 2, -1);
            wweVar.getMessagesStorage().I1(wweVar.getConnectionsManager().getCurrentTime(), -j, (List) wweVar.a.f(j), true);
            wweVar.getMessagesStorage().p1(uedVar.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = uedVar.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic g = wweVar.g(j, tL_forumTopic2.id);
                if (g != null) {
                    tL_forumTopic2 = g;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = uedVar.count;
            if (!uedVar.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) h50.g(1, uedVar.topics);
                TLRPC.Message message = (TLRPC.Message) sp6Var.f(tL_forumTopic3.top_message);
                vweVar = new vwe();
                if (uedVar.order_by_create_date) {
                    i = tL_forumTopic3.date;
                } else if (message != null) {
                    i = message.date;
                }
                vweVar.a = i;
                vweVar.b = tL_forumTopic3.top_message;
                vweVar.c = tL_forumTopic3.id;
            }
            i = i4;
        }
        gyeVar.a(arrayList, vweVar, Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:224:0x065e, code lost:
    
        if (r17 != null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0660, code lost:
    
        r17.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0663, code lost:
    
        nm.h3(new i3a(r3, r2, r15, r8, r7, r45, 0));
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
        dc7 dc7Var;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        ArrayList arrayList;
        m3a m3aVar;
        int i;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor3;
        SQLiteCursor sQLiteCursor4;
        ArrayList arrayList3;
        j3a j3aVar;
        boolean z;
        SQLiteCursor sQLiteCursor5;
        ArrayList arrayList4;
        m3a m3aVar2;
        long j;
        SQLiteCursor queryFinalized;
        long j2;
        boolean z2;
        int i2;
        boolean z3;
        boolean z4;
        tyb tybVar;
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
                jb9 jb9Var = (jb9) obj3;
                cn7 cn7Var = (cn7) obj2;
                ib9 ib9Var = (ib9) obj;
                try {
                    try {
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sQLiteCursor = cn7Var.b.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", Integer.valueOf(ib9Var.a));
                        try {
                            if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                dc7Var = null;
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
                                cn7.d(TLdeserialize, arrayList6, arrayList7, null);
                                dc7Var = new dc7(jb9Var.a, TLdeserialize, false, true);
                            }
                            sQLiteCursor.dispose();
                            dc7 dc7Var2 = dc7Var;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            if (!arrayList7.isEmpty()) {
                                cn7Var.T(TextUtils.join(",", arrayList7), arrayList9);
                            }
                            if (!arrayList6.isEmpty()) {
                                cn7Var.o0(arrayList6, arrayList8, false);
                            }
                            nm.h3(new rm7(jb9Var, arrayList8, arrayList9, ib9Var, dc7Var2, (byte) 17));
                        } catch (Exception e) {
                            e = e;
                            ug4.g(e, true);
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
                n3a n3aVar = (n3a) obj3;
                cn7 cn7Var2 = (cn7) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                SQLiteDatabase sQLiteDatabase = cn7Var2.b;
                ArrayList arrayList11 = new ArrayList();
                sp6 sp6Var = new sp6();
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
                            m3aVar = (m3a) arrayList10.get(i4);
                            i = i4;
                            arrayList = arrayList16;
                            arrayList2 = arrayList10;
                            try {
                                sQLiteCursor2 = sQLiteCursor7;
                            } catch (Exception e3) {
                                e = e3;
                                arrayList16 = arrayList;
                                ug4.g(e, true);
                                if (sQLiteCursor7 != null) {
                                }
                                nm.h3(new i3a(n3aVar, arrayList15, arrayList16, arrayList17, arrayList11, sp6Var, (byte) 1));
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            try {
                                sQLiteCursor7 = sQLiteDatabase.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = ? AND topic_id = ? ORDER BY mid DESC LIMIT 1", Long.valueOf(j3), Long.valueOf(m3aVar.a));
                                if (sQLiteCursor7.next()) {
                                    sQLiteCursor7.intValue(0);
                                    NativeByteBuffer byteBufferValue2 = sQLiteCursor7.byteBufferValue(1);
                                    TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(true), true);
                                    cn7.d(TLdeserialize2, arrayList12, arrayList13, arrayList14);
                                    sp6Var.k(m3aVar.a, TLdeserialize2);
                                } else {
                                    arrayList11.add(Long.valueOf(m3aVar.a));
                                }
                                sQLiteCursor7.dispose();
                                i4 = i + 1;
                                arrayList10 = arrayList2;
                                arrayList16 = arrayList;
                            } catch (Exception e4) {
                                e = e4;
                                arrayList16 = arrayList;
                                sQLiteCursor7 = sQLiteCursor2;
                                ug4.g(e, true);
                                if (sQLiteCursor7 != null) {
                                }
                                nm.h3(new i3a(n3aVar, arrayList15, arrayList16, arrayList17, arrayList11, sp6Var, (byte) 1));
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
                    cn7Var2.o0(arrayList12, arrayList15, false);
                }
                if (arrayList13.isEmpty()) {
                    arrayList16 = arrayList;
                } else {
                    arrayList16 = arrayList;
                    try {
                        cn7Var2.T(TextUtils.join(",", arrayList13), arrayList16);
                    } catch (Exception e6) {
                        e = e6;
                        sQLiteCursor7 = sQLiteCursor2;
                        ug4.g(e, true);
                        if (sQLiteCursor7 != null) {
                            sQLiteCursor7.dispose();
                        }
                        nm.h3(new i3a(n3aVar, arrayList15, arrayList16, arrayList17, arrayList11, sp6Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList14.isEmpty()) {
                    cn7Var2.O(TextUtils.join(",", arrayList14), arrayList17);
                }
                if (sQLiteCursor2 != null) {
                    sQLiteCursor2.dispose();
                }
                nm.h3(new i3a(n3aVar, arrayList15, arrayList16, arrayList17, arrayList11, sp6Var, (byte) 1));
                return;
            case 2:
                n3a n3aVar2 = (n3a) obj3;
                cn7 cn7Var3 = (cn7) obj2;
                j3a j3aVar2 = (j3a) obj;
                SQLiteDatabase sQLiteDatabase2 = cn7Var3.b;
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = new ArrayList();
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                ArrayList arrayList22 = new ArrayList();
                ArrayList arrayList23 = new ArrayList();
                ArrayList arrayList24 = new ArrayList();
                try {
                    try {
                        j3aVar = j3aVar2;
                    } catch (Exception e7) {
                        e = e7;
                        arrayList3 = arrayList22;
                        j3aVar = j3aVar2;
                    }
                    try {
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT did, date, last_mid, pinned, flags, folder_id, last_mid_group, count, unread_count, max_read_id, read_outbox FROM saved_dialogs WHERE forumChatId = ? ORDER BY pinned ASC, date DESC", 0);
                        sQLiteCursor4 = null;
                        while (queryFinalized2.next()) {
                            try {
                                try {
                                    try {
                                        m3aVar2 = new m3a();
                                        j = j3;
                                        m3aVar2.a = queryFinalized2.longValue(0);
                                        m3aVar2.j = queryFinalized2.intValue(1);
                                        m3aVar2.c = queryFinalized2.intValue(2);
                                        m3aVar2.k = queryFinalized2.intValue(3);
                                        m3aVar2.i = (queryFinalized2.intValue(4) & 1) != 0;
                                        m3aVar2.b = m3aVar2.k != 999;
                                        m3aVar2.e = queryFinalized2.intValue(7);
                                        m3aVar2.f = queryFinalized2.longValue(8);
                                        m3aVar2.g = queryFinalized2.longValue(9);
                                        m3aVar2.h = queryFinalized2.longValue(10);
                                        long j4 = m3aVar2.a;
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
                                                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_topics WHERE uid = ? AND mid = ? AND topic_id = ?", Long.valueOf(j), Integer.valueOf(m3aVar2.c), Long.valueOf(m3aVar2.a));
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
                                    cn7.d(TLdeserialize3, arrayList19, arrayList20, arrayList21);
                                    m3aVar2.d = new dc7(n3aVar2.a, TLdeserialize3, null, null, null, null, null, false, false, 0L, false, false, true, 0);
                                }
                                queryFinalized.dispose();
                                arrayList18.add(m3aVar2);
                                sQLiteCursor4 = queryFinalized;
                                arrayList22 = arrayList4;
                                j3 = j;
                                queryFinalized2 = sQLiteCursor5;
                            } catch (Exception e12) {
                                e = e12;
                                sQLiteCursor4 = queryFinalized;
                                arrayList3 = arrayList4;
                                z = true;
                                ug4.g(e, z);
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
                                cn7Var3.o0(arrayList19, arrayList3, false);
                            } catch (Exception e13) {
                                e = e13;
                                z = true;
                                ug4.g(e, z);
                                if (sQLiteCursor5 != null) {
                                    sQLiteCursor5.dispose();
                                    break;
                                }
                            }
                        } else {
                            arrayList3 = arrayList4;
                        }
                        if (!arrayList20.isEmpty()) {
                            cn7Var3.T(TextUtils.join(",", arrayList20), arrayList23);
                        }
                        if (!arrayList21.isEmpty()) {
                            cn7Var3.O(TextUtils.join(",", arrayList21), arrayList24);
                        }
                        sQLiteCursor5.dispose();
                        break;
                    } catch (Exception e14) {
                        e = e14;
                        arrayList3 = arrayList22;
                        z = true;
                        sQLiteCursor4 = null;
                        sQLiteCursor5 = null;
                        ug4.g(e, z);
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
                v4b v4bVar = (v4b) obj3;
                ubf ubfVar = (ubf) obj;
                if (((h7b) obj2).e) {
                    v4bVar.j1(j3, ubfVar);
                    return;
                }
                o41 Q = v4bVar.i().Q(R.raw.error, 36, fj6.a0(null, null, 2131743293, "NO_BALANCE"));
                Q.u = true;
                Q.j();
                return;
            case 4:
                tg2 e15 = tg2.e(((v4b) obj3).a);
                fne fneVar = new fne(null, ((TL_stars.TL_starGiftUnique) obj2).slug);
                long j5 = this.c;
                e15.q(j5, fneVar, null, true);
                ((an3) obj).presentFragment(yv1.ra(j5), true);
                return;
            case 5:
                v4b v4bVar2 = (v4b) obj3;
                ((boolean[]) obj2)[0] = true;
                v4bVar2.e2.setLoading(false);
                v4bVar2.j1(j3, (ubf) obj);
                return;
            case 6:
                ((h7b) obj2).c0((dc7) obj, ((j5b) obj3).a, this.c, true, true, null);
                return;
            case 7:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                v41 b0 = v41.b0((yv1) obj3);
                TLRPC.Document document = ((TL_stars.StarGift) obj2).sticker;
                String M0 = fj6.M0(2131744529, null);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = nm.X2(fj6.G((int) j3, "StarsGiftCompletedText", new Object[0]));
                }
                b0.s(document, M0, spannableStringBuilder).k(true);
                return;
            case 8:
                ((h7b) obj3).g0((LaunchActivity) obj2, j3, (String) obj);
                return;
            case 9:
                h7b h7bVar = (h7b) obj3;
                TLObject tLObject = (TLObject) obj2;
                ubf ubfVar2 = (ubf) obj;
                if (!(tLObject instanceof sid)) {
                    ubfVar2.a(null);
                    return;
                }
                sid sidVar = (sid) tLObject;
                h7bVar.M.put(Long.valueOf(j3), sidVar);
                ubfVar2.a(sidVar);
                return;
            case 10:
                xfb xfbVar = (xfb) obj3;
                e1d e1dVar = (e1d) obj2;
                k2d k2dVar = (k2d) obj;
                ArrayList arrayList25 = xfbVar.h;
                ArrayList arrayList26 = xfbVar.g;
                int i5 = xfbVar.a;
                StringBuilder sb = new StringBuilder("StoriesController update stories for dialog ");
                long j6 = this.c;
                sb.append(j6);
                ug4.b(sb.toString());
                xfbVar.q0(j6, Collections.singletonList(e1dVar.story), false);
                xfbVar.o0(j6, Collections.singletonList(e1dVar.story), true);
                sp6 sp6Var2 = xfbVar.i;
                flc flcVar = (flc) sp6Var2.f(j6);
                ArrayList arrayList27 = new ArrayList();
                int i6 = xfbVar.u;
                TL_stories.StoryItem storyItem3 = e1dVar.story;
                if (flcVar != null) {
                    if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                        j2 = j6;
                        dz7.o0.b(new uy7(dz7.n(i5), j6, storyItem3.id, (byte) 0));
                    } else {
                        j2 = j6;
                    }
                    int i7 = 0;
                    while (true) {
                        if (i7 >= flcVar.stories.size()) {
                            z3 = false;
                        } else if (flcVar.stories.get(i7).id == storyItem3.id) {
                            boolean z5 = storyItem3 instanceof TL_stories.TL_storyItemDeleted;
                            ArrayList<TL_stories.StoryItem> arrayList28 = flcVar.stories;
                            if (z5) {
                                arrayList28.remove(i7);
                                h50.q(storyItem3.id, new StringBuilder("StoriesController remove story id="));
                                z3 = true;
                                z4 = true;
                            } else {
                                TL_stories.StoryItem storyItem4 = arrayList28.get(i7);
                                storyItem3 = xfb.e(storyItem4, storyItem3);
                                arrayList27.add(storyItem3);
                                flcVar.stories.set(i7, storyItem3);
                                if (storyItem3.attachPath == null) {
                                    storyItem3.attachPath = storyItem4.attachPath;
                                }
                                if (storyItem3.firstFramePath == null) {
                                    storyItem3.firstFramePath = storyItem4.firstFramePath;
                                }
                                h50.q(storyItem3.id, new StringBuilder("StoriesController update story id="));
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
                            ug4.b("StoriesController can't add new story DELETED");
                            return;
                        }
                        if (mgb.w(i5, storyItem3)) {
                            ug4.b("StoriesController can't add new story isExpired");
                            return;
                        }
                        if (j2 > 0 && (k2dVar == null || (!k2dVar.self && !xfbVar.N(k2dVar)))) {
                            ug4.b("StoriesController can't add new story user is not contact");
                            return;
                        }
                        arrayList27.add(storyItem3);
                        flcVar.stories.add(storyItem3);
                        ug4.b("StoriesController add new story id=" + storyItem3.id + " total stories count " + flcVar.stories.size());
                        xfbVar.Y(j2, storyItem3);
                        xfbVar.f(flcVar);
                        z2 = true;
                        z4 = true;
                    }
                    if (z4) {
                        if (!flcVar.stories.isEmpty() || xfbVar.L(j2)) {
                            Collections.sort(flcVar.stories, xfb.X);
                        } else {
                            arrayList26.remove(flcVar);
                            arrayList25.remove(flcVar);
                            sp6Var2.l(gj3.n(flcVar.peer));
                            xfbVar.u--;
                        }
                    }
                    if (i6 != xfbVar.u) {
                        xfbVar.l.edit().putInt("total_stores", xfbVar.u).apply();
                    }
                    xfbVar.u(arrayList26);
                    xfbVar.u(arrayList25);
                    if (z2) {
                        if (e1dVar.story instanceof TL_stories.TL_storyItemDeleted) {
                            i2 = 0;
                            ex7.f(i5).k(ex7.F5, Long.valueOf(j2), Integer.valueOf(e1dVar.story.id));
                        } else {
                            i2 = 0;
                        }
                        ex7.f(i5).k(ex7.E5, new Object[i2]);
                    }
                    mk7.w1(i5).B();
                    return;
                }
                j2 = j6;
                if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                    ug4.b("StoriesController can't add user " + j2 + " with new story DELETED");
                    return;
                }
                if (mgb.w(i5, storyItem3)) {
                    ug4.b("StoriesController can't add user " + j2 + " with new story isExpired");
                    return;
                }
                if (j2 > 0 && (k2dVar == null || (!k2dVar.self && !xfbVar.N(k2dVar)))) {
                    ug4.b("StoriesController can't add user cause is not contact");
                    return;
                }
                flc glcVar = new glc();
                glcVar.peer = e1dVar.peer;
                glcVar.stories.add(e1dVar.story);
                h50.q(e1dVar.story.id, new StringBuilder("StoriesController add new user with story id="));
                long n = gj3.n(glcVar.peer);
                xfbVar.d0(n, glcVar);
                if (n != t9f.h(t9f.w0).n) {
                    k2d b2 = mk7.w1(i5).b2(Long.valueOf(n));
                    xfbVar.f(glcVar);
                    if (b2 != null && !b2.stories_hidden) {
                        xfbVar.Z(glcVar);
                    }
                }
                ug4.b("StoriesController applyNewStories " + n);
                xfbVar.q0(n, glcVar.stories, false);
                xfbVar.u = xfbVar.u + 1;
                xfbVar.Q(j2);
                z2 = true;
                if (i6 != xfbVar.u) {
                }
                xfbVar.u(arrayList26);
                xfbVar.u(arrayList25);
                if (z2) {
                }
                mk7.w1(i5).B();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) obj2;
                u66 u66Var = (u66) obj;
                xfb xfbVar2 = ((gfb) obj3).c;
                int i8 = xfbVar2.a;
                if (tLObject2 != null) {
                    nkd nkdVar = (nkd) tLObject2;
                    mk7.w1(i8).o4(nkdVar.users, false);
                    mk7.w1(i8).h4(nkdVar.chats, false);
                    flc flcVar2 = nkdVar.stories;
                    if (flcVar2 != null) {
                        while (true) {
                            if (i3 < flcVar2.stories.size()) {
                                if (!(flcVar2.stories.get(i3).media instanceof TLRPC.TL_messageMediaVideoStream) || (flcVar2.stories.get(i3) instanceof TL_stories.TL_storyItemSkipped)) {
                                    i3++;
                                } else {
                                    sp6 sp6Var3 = xfbVar2.E;
                                    storyItem2 = flcVar2.stories.get(i3);
                                    sp6Var3.k(j3, storyItem2);
                                }
                            }
                        }
                    }
                }
                u66Var.a(storyItem2);
                return;
            case 12:
                TLObject tLObject3 = (TLObject) obj2;
                ubf ubfVar3 = (ubf) obj;
                xfb xfbVar3 = ((hfb) obj3).c;
                if (tLObject3 != null) {
                    okd okdVar = (okd) tLObject3;
                    mk7.w1(xfbVar3.a).o4(okdVar.users, false);
                    mk7.w1(xfbVar3.a).h4(okdVar.chats, false);
                    if (okdVar.stories.size() > 0) {
                        sp6 sp6Var4 = xfbVar3.E;
                        storyItem = okdVar.stories.get(0);
                        sp6Var4.k(j3, storyItem);
                    }
                }
                ubfVar3.a(storyItem);
                return;
            case 13:
                long j7 = this.c;
                nm.i3(new l3a(obj3, obj2, j7, (byte) 10), 500L);
                ((jgb) obj).f(j7);
                return;
            case 14:
                a();
                return;
            case 15:
                sjb sjbVar = (sjb) obj3;
                boolean T = qe2.T((bxb) obj);
                long j8 = this.c;
                dxb K0 = ((cn7) obj2).K0(j8, T, true, true);
                if (K0 == null || (tybVar = K0.participants) == null || ((arrayList5 = tybVar.participants) != null && arrayList5.size() < K0.participants_count - 1)) {
                    nm.h3(new ar2((ax7) sjbVar, T, j8, (byte) 5));
                    return;
                } else {
                    nm.h3(new l3a((Object) sjbVar, j8, (Object) K0, (byte) 11));
                    return;
                }
            case 16:
                b();
                return;
            case 17:
                rze rzeVar = (rze) obj3;
                bxb bxbVar = (bxb) obj;
                ((h16) obj2).v();
                k2d b22 = mk7.w1(rzeVar.e).b2(Long.valueOf(j3));
                if (b22 != null) {
                    yv1 yv1Var = rzeVar.s;
                    qk.q(yv1Var, -1, b22, bxbVar, true, new k12((Object) rzeVar, j3, (byte) 16), yv1Var.getResourceProvider());
                    return;
                }
                return;
            case 18:
                rze rzeVar2 = (rze) obj3;
                ArrayList arrayList29 = (ArrayList) obj;
                rzeVar2.o0.removeAll((HashSet) obj2);
                rzeVar2.n();
                int size = arrayList29.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj4 = arrayList29.get(i9);
                    i9++;
                    long intValue = ((Integer) obj4).intValue();
                    if (j3 == intValue) {
                        rzeVar2.k(intValue, false);
                        return;
                    }
                }
                return;
            default:
                ((VideoCapturerDevice) obj3).lambda$init$3((CameraEnumerator) obj2, (String) obj, j3);
                return;
        }
    }

    public /* synthetic */ hb9(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ hb9(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ hb9(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
