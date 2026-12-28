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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class o99 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ o99(xhb xhbVar, tub tubVar, xl7 xl7Var, long j) {
        this.a = (byte) 15;
        this.d = xhbVar;
        this.e = tubVar;
        this.b = xl7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        final zfb zfbVar = (zfb) this.d;
        final wq wqVar = (wq) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!zfbVar.i) {
            try {
                long g = zfbVar.g(j, 0L);
                if (g < 0) {
                    if (wqVar != null) {
                        nm.h3(new Runnable() { // from class: lfb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                wq wqVar2 = wqVar;
                                zfb zfbVar2 = zfbVar;
                                switch (b2) {
                                    case 0:
                                        zfbVar2.k(wqVar2.b, (sfb) wqVar2.c, (bl2) wqVar2.d, null);
                                        break;
                                    default:
                                        zfbVar2.k(wqVar2.b, (sfb) wqVar2.c, (bl2) wqVar2.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    } else {
                        if (g == -2) {
                            nm.h3(new oeb(zfbVar, runnable, (byte) 9));
                            return;
                        }
                        return;
                    }
                }
                int b2 = zfb.b(g);
                sfb sfbVar = new sfb();
                long j2 = b2 * 30000;
                byte b3 = b;
                wq wqVar2 = wqVar;
                sfbVar.b = Math.max(0L, j2 - 3500);
                sfbVar.c = ((b2 + 1) * 30000) + 3500;
                final byte b4 = 1;
                long[] jArr = new long[1];
                jArr[b3] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] d = zfbVar.d(zfbVar.c, sfbVar.b, sfbVar.c, jArr, zfbVar.p);
                sfbVar.a = d;
                sfbVar.d = jArr[b3];
                if (d == null || zfbVar.i) {
                    return;
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String[] strArr = new String[1];
                boolean[] zArr = new boolean[1];
                bl2 C = DictationAsr.C(sfbVar.a, strArr, zArr);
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
                tg4.b(sb.toString());
                if (C != null) {
                    if (zArr[b3]) {
                        nm.h3(new dbb((Object) zfbVar, b2, (Object) sfbVar, (Object) C, (Object) strArr, (byte) 1));
                        return;
                    }
                    wqVar = wqVar2 == null ? new wq(b2, sfbVar, C) : wqVar2;
                    i++;
                    if (i >= 3) {
                        nm.h3(new Runnable() { // from class: lfb
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b4;
                                wq wqVar22 = wqVar;
                                zfb zfbVar2 = zfbVar;
                                switch (b22) {
                                    case 0:
                                        zfbVar2.k(wqVar22.b, (sfb) wqVar22.c, (bl2) wqVar22.d, null);
                                        break;
                                    default:
                                        zfbVar2.k(wqVar22.b, (sfb) wqVar22.c, (bl2) wqVar22.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    j = sfbVar.c;
                    b = b3;
                } else if (strArr[b3] != null) {
                    nm.h3(new dbb((Object) zfbVar, b2, (Object) sfbVar, (Object) C, (Object) strArr, (byte) 1));
                    return;
                } else {
                    wqVar = wqVar2;
                    j = sfbVar.c;
                    b = b3;
                }
            } catch (Throwable th) {
                tg4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        tte tteVar = (tte) this.d;
        TLObject tLObject = (TLObject) this.b;
        cve cveVar = (cve) this.e;
        tteVar.getClass();
        ArrayList arrayList = new ArrayList();
        ste steVar = null;
        int i = 0;
        if (tLObject instanceof acd) {
            acd acdVar = (acd) tLObject;
            xo6 xo6Var = new xo6();
            for (int i2 = 0; i2 < acdVar.messages.size(); i2++) {
                xo6Var.k(acdVar.messages.get(i2).id, acdVar.messages.get(i2));
            }
            tteVar.getMessagesController().q4(acdVar.users, false);
            tteVar.getMessagesController().j4(acdVar.chats, false);
            ArrayList<TLRPC.TL_forumTopic> arrayList2 = acdVar.topics;
            long j = this.c;
            tteVar.v(j, arrayList2, xo6Var, false, 2, -1);
            tteVar.getMessagesStorage().H1(tteVar.getConnectionsManager().getCurrentTime(), -j, (List) tteVar.a.f(j), true);
            tteVar.getMessagesStorage().o1(acdVar.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<TLRPC.TL_forumTopic> arrayList3 = acdVar.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                TLRPC.TL_forumTopic tL_forumTopic = arrayList3.get(i3);
                i3++;
                TLRPC.TL_forumTopic tL_forumTopic2 = tL_forumTopic;
                TLRPC.TL_forumTopic g = tteVar.g(j, tL_forumTopic2.id);
                if (g != null) {
                    tL_forumTopic2 = g;
                }
                arrayList.add(tL_forumTopic2);
            }
            int i4 = acdVar.count;
            if (!acdVar.topics.isEmpty()) {
                TLRPC.TL_forumTopic tL_forumTopic3 = (TLRPC.TL_forumTopic) h50.g(1, acdVar.topics);
                TLRPC.Message message = (TLRPC.Message) xo6Var.f(tL_forumTopic3.top_message);
                steVar = new ste();
                if (acdVar.order_by_create_date) {
                    i = tL_forumTopic3.date;
                } else if (message != null) {
                    i = message.date;
                }
                steVar.a = i;
                steVar.b = tL_forumTopic3.top_message;
                steVar.c = tL_forumTopic3.id;
            }
            i = i4;
        }
        cveVar.a(arrayList, steVar, Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:224:0x065e, code lost:
    
        if (r17 != null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0660, code lost:
    
        r17.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0663, code lost:
    
        nm.h3(new p1a(r3, r2, r15, r8, r7, r45, 0));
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
        xa7 xa7Var;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        ArrayList arrayList;
        r1a r1aVar;
        int i;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor3;
        SQLiteCursor sQLiteCursor4;
        ArrayList arrayList3;
        q1a q1aVar;
        boolean z;
        SQLiteCursor sQLiteCursor5;
        ArrayList arrayList4;
        r1a r1aVar2;
        long j;
        SQLiteCursor queryFinalized;
        long j2;
        boolean z2;
        int i2;
        boolean z3;
        boolean z4;
        lwb lwbVar;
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
                q99 q99Var = (q99) obj3;
                xl7 xl7Var = (xl7) obj2;
                p99 p99Var = (p99) obj;
                try {
                    try {
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sQLiteCursor = xl7Var.b.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", Integer.valueOf(p99Var.a));
                        try {
                            if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                xa7Var = null;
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
                                xl7.d(TLdeserialize, arrayList6, arrayList7, null);
                                xa7Var = new xa7(q99Var.a, TLdeserialize, false, true);
                            }
                            sQLiteCursor.dispose();
                            xa7 xa7Var2 = xa7Var;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            if (!arrayList7.isEmpty()) {
                                xl7Var.S(TextUtils.join(",", arrayList7), arrayList9);
                            }
                            if (!arrayList6.isEmpty()) {
                                xl7Var.n0(arrayList6, arrayList8, false);
                            }
                            nm.h3(new ml7(q99Var, arrayList8, arrayList9, p99Var, xa7Var2, (byte) 17));
                        } catch (Exception e) {
                            e = e;
                            tg4.g(e, true);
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
                s1a s1aVar = (s1a) obj3;
                xl7 xl7Var2 = (xl7) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                SQLiteDatabase sQLiteDatabase = xl7Var2.b;
                ArrayList arrayList11 = new ArrayList();
                xo6 xo6Var = new xo6();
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
                            r1aVar = (r1a) arrayList10.get(i4);
                            i = i4;
                            arrayList = arrayList16;
                            arrayList2 = arrayList10;
                            try {
                                sQLiteCursor2 = sQLiteCursor7;
                            } catch (Exception e3) {
                                e = e3;
                                arrayList16 = arrayList;
                                tg4.g(e, true);
                                if (sQLiteCursor7 != null) {
                                }
                                nm.h3(new p1a(s1aVar, arrayList15, arrayList16, arrayList17, arrayList11, xo6Var, (byte) 1));
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            try {
                                sQLiteCursor7 = sQLiteDatabase.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = ? AND topic_id = ? ORDER BY mid DESC LIMIT 1", Long.valueOf(j3), Long.valueOf(r1aVar.a));
                                if (sQLiteCursor7.next()) {
                                    sQLiteCursor7.intValue(0);
                                    NativeByteBuffer byteBufferValue2 = sQLiteCursor7.byteBufferValue(1);
                                    TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(true), true);
                                    xl7.d(TLdeserialize2, arrayList12, arrayList13, arrayList14);
                                    xo6Var.k(r1aVar.a, TLdeserialize2);
                                } else {
                                    arrayList11.add(Long.valueOf(r1aVar.a));
                                }
                                sQLiteCursor7.dispose();
                                i4 = i + 1;
                                arrayList10 = arrayList2;
                                arrayList16 = arrayList;
                            } catch (Exception e4) {
                                e = e4;
                                arrayList16 = arrayList;
                                sQLiteCursor7 = sQLiteCursor2;
                                tg4.g(e, true);
                                if (sQLiteCursor7 != null) {
                                }
                                nm.h3(new p1a(s1aVar, arrayList15, arrayList16, arrayList17, arrayList11, xo6Var, (byte) 1));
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
                    xl7Var2.n0(arrayList12, arrayList15, false);
                }
                if (arrayList13.isEmpty()) {
                    arrayList16 = arrayList;
                } else {
                    arrayList16 = arrayList;
                    try {
                        xl7Var2.S(TextUtils.join(",", arrayList13), arrayList16);
                    } catch (Exception e6) {
                        e = e6;
                        sQLiteCursor7 = sQLiteCursor2;
                        tg4.g(e, true);
                        if (sQLiteCursor7 != null) {
                            sQLiteCursor7.dispose();
                        }
                        nm.h3(new p1a(s1aVar, arrayList15, arrayList16, arrayList17, arrayList11, xo6Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList14.isEmpty()) {
                    xl7Var2.N(TextUtils.join(",", arrayList14), arrayList17);
                }
                if (sQLiteCursor2 != null) {
                    sQLiteCursor2.dispose();
                }
                nm.h3(new p1a(s1aVar, arrayList15, arrayList16, arrayList17, arrayList11, xo6Var, (byte) 1));
                return;
            case 2:
                s1a s1aVar2 = (s1a) obj3;
                xl7 xl7Var3 = (xl7) obj2;
                q1a q1aVar2 = (q1a) obj;
                SQLiteDatabase sQLiteDatabase2 = xl7Var3.b;
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = new ArrayList();
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                ArrayList arrayList22 = new ArrayList();
                ArrayList arrayList23 = new ArrayList();
                ArrayList arrayList24 = new ArrayList();
                try {
                    try {
                        q1aVar = q1aVar2;
                    } catch (Exception e7) {
                        e = e7;
                        arrayList3 = arrayList22;
                        q1aVar = q1aVar2;
                    }
                    try {
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT did, date, last_mid, pinned, flags, folder_id, last_mid_group, count, unread_count, max_read_id, read_outbox FROM saved_dialogs WHERE forumChatId = ? ORDER BY pinned ASC, date DESC", 0);
                        sQLiteCursor4 = null;
                        while (queryFinalized2.next()) {
                            try {
                                try {
                                    try {
                                        r1aVar2 = new r1a();
                                        j = j3;
                                        r1aVar2.a = queryFinalized2.longValue(0);
                                        r1aVar2.j = queryFinalized2.intValue(1);
                                        r1aVar2.c = queryFinalized2.intValue(2);
                                        r1aVar2.k = queryFinalized2.intValue(3);
                                        r1aVar2.i = (queryFinalized2.intValue(4) & 1) != 0;
                                        r1aVar2.b = r1aVar2.k != 999;
                                        r1aVar2.e = queryFinalized2.intValue(7);
                                        r1aVar2.f = queryFinalized2.longValue(8);
                                        r1aVar2.g = queryFinalized2.longValue(9);
                                        r1aVar2.h = queryFinalized2.longValue(10);
                                        long j4 = r1aVar2.a;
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
                                                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_topics WHERE uid = ? AND mid = ? AND topic_id = ?", Long.valueOf(j), Integer.valueOf(r1aVar2.c), Long.valueOf(r1aVar2.a));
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
                                    xl7.d(TLdeserialize3, arrayList19, arrayList20, arrayList21);
                                    r1aVar2.d = new xa7(s1aVar2.a, TLdeserialize3, null, null, null, null, null, false, false, 0L, false, false, true, 0);
                                }
                                queryFinalized.dispose();
                                arrayList18.add(r1aVar2);
                                sQLiteCursor4 = queryFinalized;
                                arrayList22 = arrayList4;
                                j3 = j;
                                queryFinalized2 = sQLiteCursor5;
                            } catch (Exception e12) {
                                e = e12;
                                sQLiteCursor4 = queryFinalized;
                                arrayList3 = arrayList4;
                                z = true;
                                tg4.g(e, z);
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
                                xl7Var3.n0(arrayList19, arrayList3, false);
                            } catch (Exception e13) {
                                e = e13;
                                z = true;
                                tg4.g(e, z);
                                if (sQLiteCursor5 != null) {
                                    sQLiteCursor5.dispose();
                                    break;
                                }
                            }
                        } else {
                            arrayList3 = arrayList4;
                        }
                        if (!arrayList20.isEmpty()) {
                            xl7Var3.S(TextUtils.join(",", arrayList20), arrayList23);
                        }
                        if (!arrayList21.isEmpty()) {
                            xl7Var3.N(TextUtils.join(",", arrayList21), arrayList24);
                        }
                        sQLiteCursor5.dispose();
                        break;
                    } catch (Exception e14) {
                        e = e14;
                        arrayList3 = arrayList22;
                        z = true;
                        sQLiteCursor4 = null;
                        sQLiteCursor5 = null;
                        tg4.g(e, z);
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
                c3b c3bVar = (c3b) obj3;
                d8f d8fVar = (d8f) obj;
                if (((o5b) obj2).e) {
                    c3bVar.j1(j3, d8fVar);
                    return;
                }
                n41 Q = c3bVar.i().Q(R.raw.error, 36, ki6.a0(null, null, 2131743327, "NO_BALANCE"));
                Q.u = true;
                Q.j();
                return;
            case 4:
                sg2 e15 = sg2.e(((c3b) obj3).a);
                hke hkeVar = new hke(null, ((TL_stars.TL_starGiftUnique) obj2).slug);
                long j5 = this.c;
                e15.q(j5, hkeVar, null, true);
                ((zm3) obj).presentFragment(yv1.ra(j5), true);
                return;
            case 5:
                c3b c3bVar2 = (c3b) obj3;
                ((boolean[]) obj2)[0] = true;
                c3bVar2.e2.setLoading(false);
                c3bVar2.j1(j3, (d8f) obj);
                return;
            case 6:
                ((o5b) obj2).c0((xa7) obj, ((q3b) obj3).a, this.c, true, true, null);
                return;
            case 7:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                u41 b0 = u41.b0((yv1) obj3);
                TLRPC.Document document = ((TL_stars.StarGift) obj2).sticker;
                String M0 = ki6.M0(2131744562, null);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = nm.X2(ki6.G((int) j3, "StarsGiftCompletedText", new Object[0]));
                }
                b0.s(document, M0, spannableStringBuilder).k(true);
                return;
            case 8:
                ((o5b) obj3).g0((LaunchActivity) obj2, j3, (String) obj);
                return;
            case 9:
                o5b o5bVar = (o5b) obj3;
                TLObject tLObject = (TLObject) obj2;
                d8f d8fVar2 = (d8f) obj;
                if (!(tLObject instanceof yfd)) {
                    d8fVar2.a(null);
                    return;
                }
                yfd yfdVar = (yfd) tLObject;
                o5bVar.M.put(Long.valueOf(j3), yfdVar);
                d8fVar2.a(yfdVar);
                return;
            case 10:
                deb debVar = (deb) obj3;
                lyc lycVar = (lyc) obj2;
                qzc qzcVar = (qzc) obj;
                ArrayList arrayList25 = debVar.h;
                ArrayList arrayList26 = debVar.g;
                int i5 = debVar.a;
                StringBuilder sb = new StringBuilder("StoriesController update stories for dialog ");
                long j6 = this.c;
                sb.append(j6);
                tg4.b(sb.toString());
                debVar.q0(j6, Collections.singletonList(lycVar.story), false);
                debVar.o0(j6, Collections.singletonList(lycVar.story), true);
                xo6 xo6Var2 = debVar.i;
                nic nicVar = (nic) xo6Var2.f(j6);
                ArrayList arrayList27 = new ArrayList();
                int i6 = debVar.u;
                TL_stories.StoryItem storyItem3 = lycVar.story;
                if (nicVar != null) {
                    if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                        j2 = j6;
                        xx7.o0.b(new ox7(xx7.n(i5), j6, storyItem3.id, (byte) 0));
                    } else {
                        j2 = j6;
                    }
                    int i7 = 0;
                    while (true) {
                        if (i7 >= nicVar.stories.size()) {
                            z3 = false;
                        } else if (nicVar.stories.get(i7).id == storyItem3.id) {
                            boolean z5 = storyItem3 instanceof TL_stories.TL_storyItemDeleted;
                            ArrayList<TL_stories.StoryItem> arrayList28 = nicVar.stories;
                            if (z5) {
                                arrayList28.remove(i7);
                                h50.q(storyItem3.id, new StringBuilder("StoriesController remove story id="));
                                z3 = true;
                                z4 = true;
                            } else {
                                TL_stories.StoryItem storyItem4 = arrayList28.get(i7);
                                storyItem3 = deb.e(storyItem4, storyItem3);
                                arrayList27.add(storyItem3);
                                nicVar.stories.set(i7, storyItem3);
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
                            tg4.b("StoriesController can't add new story DELETED");
                            return;
                        }
                        if (teb.w(i5, storyItem3)) {
                            tg4.b("StoriesController can't add new story isExpired");
                            return;
                        }
                        if (j2 > 0 && (qzcVar == null || (!qzcVar.self && !debVar.N(qzcVar)))) {
                            tg4.b("StoriesController can't add new story user is not contact");
                            return;
                        }
                        arrayList27.add(storyItem3);
                        nicVar.stories.add(storyItem3);
                        tg4.b("StoriesController add new story id=" + storyItem3.id + " total stories count " + nicVar.stories.size());
                        debVar.Y(j2, storyItem3);
                        debVar.f(nicVar);
                        z2 = true;
                        z4 = true;
                    }
                    if (z4) {
                        if (!nicVar.stories.isEmpty() || debVar.L(j2)) {
                            Collections.sort(nicVar.stories, deb.X);
                        } else {
                            arrayList26.remove(nicVar);
                            arrayList25.remove(nicVar);
                            xo6Var2.l(fj3.n(nicVar.peer));
                            debVar.u--;
                        }
                    }
                    if (i6 != debVar.u) {
                        debVar.l.edit().putInt("total_stores", debVar.u).apply();
                    }
                    debVar.u(arrayList26);
                    debVar.u(arrayList25);
                    if (z2) {
                        if (lycVar.story instanceof TL_stories.TL_storyItemDeleted) {
                            i2 = 0;
                            yv7.f(i5).k(yv7.F5, Long.valueOf(j2), Integer.valueOf(lycVar.story.id));
                        } else {
                            i2 = 0;
                        }
                        yv7.f(i5).k(yv7.E5, new Object[i2]);
                    }
                    gj7.w1(i5).B();
                    return;
                }
                j2 = j6;
                if (storyItem3 instanceof TL_stories.TL_storyItemDeleted) {
                    tg4.b("StoriesController can't add user " + j2 + " with new story DELETED");
                    return;
                }
                if (teb.w(i5, storyItem3)) {
                    tg4.b("StoriesController can't add user " + j2 + " with new story isExpired");
                    return;
                }
                if (j2 > 0 && (qzcVar == null || (!qzcVar.self && !debVar.N(qzcVar)))) {
                    tg4.b("StoriesController can't add user cause is not contact");
                    return;
                }
                nic oicVar = new oic();
                oicVar.peer = lycVar.peer;
                oicVar.stories.add(lycVar.story);
                h50.q(lycVar.story.id, new StringBuilder("StoriesController add new user with story id="));
                long n = fj3.n(oicVar.peer);
                debVar.d0(n, oicVar);
                if (n != b6f.h(b6f.w0).n) {
                    qzc b2 = gj7.w1(i5).b2(Long.valueOf(n));
                    debVar.f(oicVar);
                    if (b2 != null && !b2.stories_hidden) {
                        debVar.Z(oicVar);
                    }
                }
                tg4.b("StoriesController applyNewStories " + n);
                debVar.q0(n, oicVar.stories, false);
                debVar.u = debVar.u + 1;
                debVar.Q(j2);
                z2 = true;
                if (i6 != debVar.u) {
                }
                debVar.u(arrayList26);
                debVar.u(arrayList25);
                if (z2) {
                }
                gj7.w1(i5).B();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) obj2;
                r66 r66Var = (r66) obj;
                deb debVar2 = ((mdb) obj3).c;
                int i8 = debVar2.a;
                if (tLObject2 != null) {
                    thd thdVar = (thd) tLObject2;
                    gj7.w1(i8).q4(thdVar.users, false);
                    gj7.w1(i8).j4(thdVar.chats, false);
                    nic nicVar2 = thdVar.stories;
                    if (nicVar2 != null) {
                        while (true) {
                            if (i3 < nicVar2.stories.size()) {
                                if (!(nicVar2.stories.get(i3).media instanceof TLRPC.TL_messageMediaVideoStream) || (nicVar2.stories.get(i3) instanceof TL_stories.TL_storyItemSkipped)) {
                                    i3++;
                                } else {
                                    xo6 xo6Var3 = debVar2.E;
                                    storyItem2 = nicVar2.stories.get(i3);
                                    xo6Var3.k(j3, storyItem2);
                                }
                            }
                        }
                    }
                }
                r66Var.a(storyItem2);
                return;
            case 12:
                TLObject tLObject3 = (TLObject) obj2;
                d8f d8fVar3 = (d8f) obj;
                deb debVar3 = ((ndb) obj3).c;
                if (tLObject3 != null) {
                    uhd uhdVar = (uhd) tLObject3;
                    gj7.w1(debVar3.a).q4(uhdVar.users, false);
                    gj7.w1(debVar3.a).j4(uhdVar.chats, false);
                    if (uhdVar.stories.size() > 0) {
                        xo6 xo6Var4 = debVar3.E;
                        storyItem = uhdVar.stories.get(0);
                        xo6Var4.k(j3, storyItem);
                    }
                }
                d8fVar3.a(storyItem);
                return;
            case 13:
                long j7 = this.c;
                nm.i3(new eoa(obj3, obj2, j7, (byte) 9), 500L);
                ((qeb) obj).f(j7);
                return;
            case 14:
                a();
                return;
            case 15:
                xhb xhbVar = (xhb) obj3;
                boolean T = pe2.T((tub) obj);
                long j8 = this.c;
                vub J0 = ((xl7) obj2).J0(j8, T, true, true);
                if (J0 == null || (lwbVar = J0.participants) == null || ((arrayList5 = lwbVar.participants) != null && arrayList5.size() < J0.participants_count - 1)) {
                    nm.h3(new zq2((uv7) xhbVar, T, j8, (byte) 5));
                    return;
                } else {
                    nm.h3(new eoa((Object) xhbVar, j8, (Object) J0, (byte) 10));
                    return;
                }
            case 16:
                b();
                return;
            case 17:
                nwe nweVar = (nwe) obj3;
                tub tubVar = (tub) obj;
                ((g16) obj2).v();
                qzc b22 = gj7.w1(nweVar.e).b2(Long.valueOf(j3));
                if (b22 != null) {
                    yv1 yv1Var = nweVar.s;
                    qk.q(yv1Var, -1, b22, tubVar, true, new j12((Object) nweVar, j3, (byte) 15), yv1Var.getResourceProvider());
                    return;
                }
                return;
            case 18:
                nwe nweVar2 = (nwe) obj3;
                ArrayList arrayList29 = (ArrayList) obj;
                nweVar2.o0.removeAll((HashSet) obj2);
                nweVar2.n();
                int size = arrayList29.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj4 = arrayList29.get(i9);
                    i9++;
                    long intValue = ((Integer) obj4).intValue();
                    if (j3 == intValue) {
                        nweVar2.k(intValue, false);
                        return;
                    }
                }
                return;
            default:
                ((VideoCapturerDevice) obj3).lambda$init$3((CameraEnumerator) obj2, (String) obj, j3);
                return;
        }
    }

    public /* synthetic */ o99(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ o99(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ o99(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
