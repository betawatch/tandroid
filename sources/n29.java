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
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.webrtc.CameraEnumerator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class n29 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ n29(e7b e7bVar, jlb jlbVar, hg7 hg7Var, long j) {
        this.a = (byte) 15;
        this.d = e7bVar;
        this.e = jlbVar;
        this.b = hg7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        final j5b j5bVar = (j5b) this.d;
        final yq yqVar = (yq) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!j5bVar.i) {
            try {
                long i2 = j5bVar.i(j, 0L);
                if (i2 < 0) {
                    if (yqVar != null) {
                        pm.h3(new Runnable() { // from class: u4b
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                yq yqVar2 = yqVar;
                                j5b j5bVar2 = j5bVar;
                                switch (b2) {
                                    case 0:
                                        j5bVar2.m(yqVar2.b, (b5b) yqVar2.c, (qg2) yqVar2.d, null);
                                        break;
                                    default:
                                        j5bVar2.m(yqVar2.b, (b5b) yqVar2.c, (qg2) yqVar2.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    } else {
                        if (i2 == -2) {
                            pm.h3(new l3b(j5bVar, runnable, (byte) 14));
                            return;
                        }
                        return;
                    }
                }
                int c = j5b.c(i2);
                b5b b5bVar = new b5b();
                long j2 = c * 30000;
                byte b2 = b;
                yq yqVar2 = yqVar;
                b5bVar.b = Math.max(0L, j2 - 3500);
                b5bVar.c = ((c + 1) * 30000) + 3500;
                final byte b3 = 1;
                long[] jArr = new long[1];
                jArr[b2] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] e = j5bVar.e(j5bVar.c, b5bVar.b, b5bVar.c, jArr, j5bVar.p);
                b5bVar.a = e;
                b5bVar.d = jArr[b2];
                if (e == null || j5bVar.i) {
                    return;
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String[] strArr = new String[1];
                boolean[] zArr = new boolean[1];
                qg2 C = DictationAsr.C(b5bVar.a, strArr, zArr);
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
                xc4.b(sb.toString());
                if (C != null) {
                    if (zArr[b2]) {
                        pm.h3(new v0b((Object) j5bVar, c, (Object) b5bVar, (Object) C, (Object) strArr, (byte) 1));
                        return;
                    }
                    yqVar = yqVar2 == null ? new yq(c, b5bVar, C) : yqVar2;
                    i++;
                    if (i >= 3) {
                        pm.h3(new Runnable() { // from class: u4b
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b3;
                                yq yqVar22 = yqVar;
                                j5b j5bVar2 = j5bVar;
                                switch (b22) {
                                    case 0:
                                        j5bVar2.m(yqVar22.b, (b5b) yqVar22.c, (qg2) yqVar22.d, null);
                                        break;
                                    default:
                                        j5bVar2.m(yqVar22.b, (b5b) yqVar22.c, (qg2) yqVar22.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    j = b5bVar.c;
                    b = b2;
                } else if (strArr[b2] != null) {
                    pm.h3(new v0b((Object) j5bVar, c, (Object) b5bVar, (Object) C, (Object) strArr, (byte) 1));
                    return;
                } else {
                    yqVar = yqVar2;
                    j = b5bVar.c;
                    b = b2;
                }
            } catch (Throwable th) {
                xc4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        t5f t5fVar = (t5f) this.d;
        TLObject tLObject = (TLObject) this.b;
        t6f t6fVar = (t6f) this.e;
        t5fVar.getClass();
        ArrayList arrayList = new ArrayList();
        s5f s5fVar = null;
        int i = 0;
        if (tLObject instanceof gnd) {
            gnd gndVar = (gnd) tLObject;
            xj6 xj6Var = new xj6();
            for (int i2 = 0; i2 < gndVar.messages.size(); i2++) {
                xj6Var.k(gndVar.messages.get(i2).id, gndVar.messages.get(i2));
            }
            t5fVar.getMessagesController().o4(gndVar.users, false);
            t5fVar.getMessagesController().h4(gndVar.chats, false);
            ArrayList<xvb> arrayList2 = gndVar.topics;
            long j = this.c;
            t5fVar.v(j, arrayList2, xj6Var, false, 2, -1);
            t5fVar.getMessagesStorage().I1(t5fVar.getConnectionsManager().getCurrentTime(), -j, (List) t5fVar.a.f(j), true);
            t5fVar.getMessagesStorage().p1(gndVar.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<xvb> arrayList3 = gndVar.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                xvb xvbVar = arrayList3.get(i3);
                i3++;
                xvb xvbVar2 = xvbVar;
                xvb g = t5fVar.g(j, xvbVar2.id);
                if (g != null) {
                    xvbVar2 = g;
                }
                arrayList.add(xvbVar2);
            }
            int i4 = gndVar.count;
            if (!gndVar.topics.isEmpty()) {
                xvb xvbVar3 = (xvb) b50.g(1, gndVar.topics);
                a9c a9cVar = (a9c) xj6Var.f(xvbVar3.top_message);
                s5fVar = new s5f();
                if (gndVar.order_by_create_date) {
                    i = xvbVar3.date;
                } else if (a9cVar != null) {
                    i = a9cVar.date;
                }
                s5fVar.a = i;
                s5fVar.b = xvbVar3.top_message;
                s5fVar.c = xvbVar3.id;
            }
            i = i4;
        }
        t6fVar.a(arrayList, s5fVar, Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:224:0x0660, code lost:
    
        if (r17 != null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0662, code lost:
    
        r17.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0665, code lost:
    
        pm.h3(new ct9(r3, r2, r15, r8, r7, r45, 0));
     */
    /* JADX WARN: Code restructure failed: missing block: B:227:0x0676, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x0635, code lost:
    
        if (r17 != null) goto L240;
     */
    /* JADX WARN: Removed duplicated region for block: B:108:0x0395  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:223:0x065d  */
    /* JADX WARN: Removed duplicated region for block: B:233:0x067c  */
    /* JADX WARN: Removed duplicated region for block: B:235:0x0681  */
    /* JADX WARN: Removed duplicated region for block: B:307:0x0766  */
    /* JADX WARN: Removed duplicated region for block: B:370:0x0845  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        n57 n57Var;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        ArrayList arrayList;
        gt9 gt9Var;
        int i;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor3;
        SQLiteCursor sQLiteCursor4;
        ArrayList arrayList3;
        dt9 dt9Var;
        boolean z;
        SQLiteCursor sQLiteCursor5;
        ArrayList arrayList4;
        gt9 gt9Var2;
        long j;
        SQLiteCursor queryFinalized;
        long j2;
        boolean z2;
        int i2;
        boolean z3;
        boolean z4;
        xnb xnbVar;
        ArrayList<qnb> arrayList5;
        byte b = this.a;
        SQLiteCursor sQLiteCursor6 = null;
        r8 = null;
        i0d i0dVar = null;
        r8 = null;
        r8 = null;
        i0d i0dVar2 = null;
        long j3 = this.c;
        int i3 = 0;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                p29 p29Var = (p29) obj3;
                hg7 hg7Var = (hg7) obj2;
                o29 o29Var = (o29) obj;
                try {
                    try {
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sQLiteCursor = hg7Var.b.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", Integer.valueOf(o29Var.a));
                        try {
                            if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                n57Var = null;
                            } else {
                                a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                TLdeserialize.send_state = sQLiteCursor.intValue(1);
                                pvd.b(TLdeserialize, byteBufferValue, j3);
                                byteBufferValue.reuse();
                                TLdeserialize.id = sQLiteCursor.intValue(2);
                                TLdeserialize.date = sQLiteCursor.intValue(3);
                                TLdeserialize.flags |= TLObject.FLAG_30;
                                TLdeserialize.quick_reply_shortcut_id = sQLiteCursor.intValue(4);
                                TLdeserialize.ttl = sQLiteCursor.intValue(5);
                                hg7.d(TLdeserialize, arrayList6, arrayList7, null);
                                n57Var = new n57(p29Var.a, TLdeserialize, false, true);
                            }
                            sQLiteCursor.dispose();
                            n57 n57Var2 = n57Var;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            if (!arrayList7.isEmpty()) {
                                hg7Var.T(TextUtils.join(",", arrayList7), arrayList9);
                            }
                            if (!arrayList6.isEmpty()) {
                                hg7Var.o0(arrayList6, arrayList8, false);
                            }
                            pm.h3(new wf7(p29Var, arrayList8, arrayList9, o29Var, n57Var2, (byte) 17));
                        } catch (Exception e) {
                            e = e;
                            xc4.g(e, true);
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
                ht9 ht9Var = (ht9) obj3;
                hg7 hg7Var2 = (hg7) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                SQLiteDatabase sQLiteDatabase = hg7Var2.b;
                ArrayList arrayList11 = new ArrayList();
                xj6 xj6Var = new xj6();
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
                            gt9Var = (gt9) arrayList10.get(i4);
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
                                    sQLiteCursor7 = sQLiteDatabase.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = ? AND topic_id = ? ORDER BY mid DESC LIMIT 1", Long.valueOf(j3), Long.valueOf(gt9Var.a));
                                    if (sQLiteCursor7.next()) {
                                        sQLiteCursor7.intValue(0);
                                        NativeByteBuffer byteBufferValue2 = sQLiteCursor7.byteBufferValue(1);
                                        a9c TLdeserialize2 = a9c.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(true), true);
                                        hg7.d(TLdeserialize2, arrayList12, arrayList13, arrayList14);
                                        xj6Var.k(gt9Var.a, TLdeserialize2);
                                    } else {
                                        arrayList11.add(Long.valueOf(gt9Var.a));
                                    }
                                    sQLiteCursor7.dispose();
                                    i4 = i + 1;
                                    arrayList10 = arrayList2;
                                    arrayList16 = arrayList;
                                } catch (Exception e4) {
                                    e = e4;
                                    arrayList16 = arrayList;
                                    sQLiteCursor7 = sQLiteCursor2;
                                    xc4.g(e, true);
                                    if (sQLiteCursor7 != null) {
                                        sQLiteCursor7.dispose();
                                    }
                                    pm.h3(new ct9(ht9Var, arrayList15, arrayList16, arrayList17, arrayList11, xj6Var, (byte) 1));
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
                            xc4.g(e, true);
                            if (sQLiteCursor7 != null) {
                            }
                            pm.h3(new ct9(ht9Var, arrayList15, arrayList16, arrayList17, arrayList11, xj6Var, (byte) 1));
                            return;
                        }
                    } catch (Throwable th4) {
                        th = th4;
                    }
                }
                sQLiteCursor2 = sQLiteCursor7;
                arrayList = arrayList16;
                if (!arrayList12.isEmpty()) {
                    hg7Var2.o0(arrayList12, arrayList15, false);
                }
                if (arrayList13.isEmpty()) {
                    arrayList16 = arrayList;
                } else {
                    arrayList16 = arrayList;
                    try {
                        hg7Var2.T(TextUtils.join(",", arrayList13), arrayList16);
                    } catch (Exception e6) {
                        e = e6;
                        sQLiteCursor7 = sQLiteCursor2;
                        xc4.g(e, true);
                        if (sQLiteCursor7 != null) {
                        }
                        pm.h3(new ct9(ht9Var, arrayList15, arrayList16, arrayList17, arrayList11, xj6Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList14.isEmpty()) {
                    hg7Var2.O(TextUtils.join(",", arrayList14), arrayList17);
                }
                if (sQLiteCursor2 != null) {
                    sQLiteCursor2.dispose();
                }
                pm.h3(new ct9(ht9Var, arrayList15, arrayList16, arrayList17, arrayList11, xj6Var, (byte) 1));
                return;
            case 2:
                ht9 ht9Var2 = (ht9) obj3;
                hg7 hg7Var3 = (hg7) obj2;
                dt9 dt9Var2 = (dt9) obj;
                SQLiteDatabase sQLiteDatabase2 = hg7Var3.b;
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = new ArrayList();
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                ArrayList arrayList22 = new ArrayList();
                ArrayList arrayList23 = new ArrayList();
                ArrayList arrayList24 = new ArrayList();
                try {
                    try {
                        dt9Var = dt9Var2;
                    } catch (Exception e7) {
                        e = e7;
                        arrayList3 = arrayList22;
                        dt9Var = dt9Var2;
                    }
                    try {
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT did, date, last_mid, pinned, flags, folder_id, last_mid_group, count, unread_count, max_read_id, read_outbox FROM saved_dialogs WHERE forumChatId = ? ORDER BY pinned ASC, date DESC", 0);
                        sQLiteCursor4 = null;
                        while (queryFinalized2.next()) {
                            try {
                                try {
                                    try {
                                        gt9Var2 = new gt9();
                                        j = j3;
                                        gt9Var2.a = queryFinalized2.longValue(0);
                                        gt9Var2.j = queryFinalized2.intValue(1);
                                        gt9Var2.c = queryFinalized2.intValue(2);
                                        gt9Var2.k = queryFinalized2.intValue(3);
                                        gt9Var2.i = (queryFinalized2.intValue(4) & 1) != 0;
                                        gt9Var2.b = gt9Var2.k != 999;
                                        gt9Var2.e = queryFinalized2.intValue(7);
                                        gt9Var2.f = queryFinalized2.longValue(8);
                                        gt9Var2.g = queryFinalized2.longValue(9);
                                        gt9Var2.h = queryFinalized2.longValue(10);
                                        long j4 = gt9Var2.a;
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
                                                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_topics WHERE uid = ? AND mid = ? AND topic_id = ?", Long.valueOf(j), Integer.valueOf(gt9Var2.c), Long.valueOf(gt9Var2.a));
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
                                    a9c TLdeserialize3 = a9c.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(true), true);
                                    hg7.d(TLdeserialize3, arrayList19, arrayList20, arrayList21);
                                    gt9Var2.d = new n57(ht9Var2.a, TLdeserialize3, null, null, null, null, null, false, false, 0L, false, false, true, 0);
                                }
                                queryFinalized.dispose();
                                arrayList18.add(gt9Var2);
                                sQLiteCursor4 = queryFinalized;
                                arrayList22 = arrayList4;
                                j3 = j;
                                queryFinalized2 = sQLiteCursor5;
                            } catch (Exception e12) {
                                e = e12;
                                sQLiteCursor4 = queryFinalized;
                                arrayList3 = arrayList4;
                                z = true;
                                xc4.g(e, z);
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
                                hg7Var3.o0(arrayList19, arrayList3, false);
                            } catch (Exception e13) {
                                e = e13;
                                z = true;
                                xc4.g(e, z);
                                if (sQLiteCursor5 != null) {
                                    sQLiteCursor5.dispose();
                                    break;
                                }
                            }
                        } else {
                            arrayList3 = arrayList4;
                        }
                        if (!arrayList20.isEmpty()) {
                            hg7Var3.T(TextUtils.join(",", arrayList20), arrayList23);
                        }
                        if (!arrayList21.isEmpty()) {
                            hg7Var3.O(TextUtils.join(",", arrayList21), arrayList24);
                        }
                        sQLiteCursor5.dispose();
                        break;
                    } catch (Exception e14) {
                        e = e14;
                        arrayList3 = arrayList22;
                        z = true;
                        sQLiteCursor4 = null;
                        sQLiteCursor5 = null;
                        xc4.g(e, z);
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
                bta btaVar = (bta) obj3;
                xjf xjfVar = (xjf) obj;
                if (((nva) obj2).e) {
                    btaVar.j1(j3, xjfVar);
                    return;
                }
                w31 Q = btaVar.j().Q(R.raw.error, 36, md6.a0(null, null, 2131743229, "NO_BALANCE"));
                Q.u = true;
                Q.j();
                return;
            case 4:
                le2 e15 = le2.e(((bta) obj3).a);
                kwe kweVar = new kwe(null, ((kxc) obj2).slug);
                long j5 = this.c;
                e15.q(j5, kweVar, null, true);
                ((dk3) obj).presentFragment(ku1.ra(j5), true);
                return;
            case 5:
                bta btaVar2 = (bta) obj3;
                ((boolean[]) obj2)[0] = true;
                btaVar2.e2.setLoading(false);
                btaVar2.j1(j3, (xjf) obj);
                return;
            case 6:
                ((nva) obj2).c0((n57) obj, ((pta) obj3).a, this.c, true, true, null);
                return;
            case 7:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                d41 b0 = d41.b0((ku1) obj3);
                dsb dsbVar = ((cwc) obj2).sticker;
                String M0 = md6.M0(2131744526, null);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = pm.X2(md6.G((int) j3, "StarsGiftCompletedText", new Object[0]));
                }
                b0.s(dsbVar, M0, spannableStringBuilder).k(true);
                return;
            case 8:
                ((nva) obj3).g0((LaunchActivity) obj2, j3, (String) obj);
                return;
            case 9:
                nva nvaVar = (nva) obj3;
                TLObject tLObject = (TLObject) obj2;
                xjf xjfVar2 = (xjf) obj;
                if (!(tLObject instanceof qrd)) {
                    xjfVar2.a(null);
                    return;
                }
                qrd qrdVar = (qrd) tLObject;
                nvaVar.M.put(Long.valueOf(j3), qrdVar);
                xjfVar2.a(qrdVar);
                return;
            case 10:
                o3b o3bVar = (o3b) obj3;
                q7d q7dVar = (q7d) obj2;
                w8d w8dVar = (w8d) obj;
                ArrayList arrayList25 = o3bVar.h;
                ArrayList arrayList26 = o3bVar.g;
                int i5 = o3bVar.a;
                StringBuilder sb = new StringBuilder("StoriesController update stories for dialog ");
                long j6 = this.c;
                sb.append(j6);
                xc4.b(sb.toString());
                o3bVar.q0(j6, Collections.singletonList(q7dVar.story), false);
                o3bVar.o0(j6, Collections.singletonList(q7dVar.story), true);
                xj6 xj6Var2 = o3bVar.i;
                nmc nmcVar = (nmc) xj6Var2.f(j6);
                ArrayList arrayList27 = new ArrayList();
                int i6 = o3bVar.u;
                i0d i0dVar3 = q7dVar.story;
                if (nmcVar != null) {
                    if (i0dVar3 instanceof l0d) {
                        j2 = j6;
                        is7.o0.b(new zr7(is7.o(i5), j6, i0dVar3.id, (byte) 0));
                    } else {
                        j2 = j6;
                    }
                    int i7 = 0;
                    while (true) {
                        if (i7 >= nmcVar.stories.size()) {
                            z3 = false;
                        } else if (nmcVar.stories.get(i7).id == i0dVar3.id) {
                            boolean z5 = i0dVar3 instanceof l0d;
                            ArrayList<i0d> arrayList28 = nmcVar.stories;
                            if (z5) {
                                arrayList28.remove(i7);
                                b50.q(i0dVar3.id, new StringBuilder("StoriesController remove story id="));
                                z3 = true;
                                z4 = true;
                            } else {
                                i0d i0dVar4 = arrayList28.get(i7);
                                i0dVar3 = o3b.e(i0dVar4, i0dVar3);
                                arrayList27.add(i0dVar3);
                                nmcVar.stories.set(i7, i0dVar3);
                                if (i0dVar3.attachPath == null) {
                                    i0dVar3.attachPath = i0dVar4.attachPath;
                                }
                                if (i0dVar3.firstFramePath == null) {
                                    i0dVar3.firstFramePath = i0dVar4.firstFramePath;
                                }
                                b50.q(i0dVar3.id, new StringBuilder("StoriesController update story id="));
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
                        if (i0dVar3 instanceof l0d) {
                            xc4.b("StoriesController can't add new story DELETED");
                            return;
                        }
                        if (c4b.w(i5, i0dVar3)) {
                            xc4.b("StoriesController can't add new story isExpired");
                            return;
                        }
                        if (j2 > 0 && (w8dVar == null || (!w8dVar.self && !o3bVar.N(w8dVar)))) {
                            xc4.b("StoriesController can't add new story user is not contact");
                            return;
                        }
                        arrayList27.add(i0dVar3);
                        nmcVar.stories.add(i0dVar3);
                        xc4.b("StoriesController add new story id=" + i0dVar3.id + " total stories count " + nmcVar.stories.size());
                        o3bVar.Y(j2, i0dVar3);
                        o3bVar.f(nmcVar);
                        z2 = true;
                        z4 = true;
                    }
                    if (z4) {
                        if (!nmcVar.stories.isEmpty() || o3bVar.L(j2)) {
                            Collections.sort(nmcVar.stories, o3b.X);
                        } else {
                            arrayList26.remove(nmcVar);
                            arrayList25.remove(nmcVar);
                            xj6Var2.l(pth.n(nmcVar.peer));
                            o3bVar.u--;
                        }
                    }
                    if (i6 != o3bVar.u) {
                        o3bVar.l.edit().putInt("total_stores", o3bVar.u).apply();
                    }
                    o3bVar.u(arrayList26);
                    o3bVar.u(arrayList25);
                    if (z2) {
                        if (q7dVar.story instanceof l0d) {
                            i2 = 0;
                            jq7.f(i5).k(jq7.F5, Long.valueOf(j2), Integer.valueOf(q7dVar.story.id));
                        } else {
                            i2 = 0;
                        }
                        jq7.f(i5).k(jq7.E5, new Object[i2]);
                    }
                    rd7.w1(i5).B();
                    return;
                }
                j2 = j6;
                if (i0dVar3 instanceof l0d) {
                    xc4.b("StoriesController can't add user " + j2 + " with new story DELETED");
                    return;
                }
                if (c4b.w(i5, i0dVar3)) {
                    xc4.b("StoriesController can't add user " + j2 + " with new story isExpired");
                    return;
                }
                if (j2 > 0 && (w8dVar == null || (!w8dVar.self && !o3bVar.N(w8dVar)))) {
                    xc4.b("StoriesController can't add user cause is not contact");
                    return;
                }
                nmc omcVar = new omc();
                omcVar.peer = q7dVar.peer;
                omcVar.stories.add(q7dVar.story);
                b50.q(q7dVar.story.id, new StringBuilder("StoriesController add new user with story id="));
                long n = pth.n(omcVar.peer);
                o3bVar.d0(n, omcVar);
                if (n != yhf.h(yhf.w0).n) {
                    w8d b2 = rd7.w1(i5).b2(Long.valueOf(n));
                    o3bVar.f(omcVar);
                    if (b2 != null && !b2.stories_hidden) {
                        o3bVar.Z(omcVar);
                    }
                }
                xc4.b("StoriesController applyNewStories " + n);
                o3bVar.q0(n, omcVar.stories, false);
                o3bVar.u = o3bVar.u + 1;
                o3bVar.Q(j2);
                z2 = true;
                if (i6 != o3bVar.u) {
                }
                o3bVar.u(arrayList26);
                o3bVar.u(arrayList25);
                if (z2) {
                }
                rd7.w1(i5).B();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) obj2;
                h16 h16Var = (h16) obj;
                o3b o3bVar2 = ((y2b) obj3).c;
                int i8 = o3bVar2.a;
                if (tLObject2 != null) {
                    mtd mtdVar = (mtd) tLObject2;
                    rd7.w1(i8).o4(mtdVar.users, false);
                    rd7.w1(i8).h4(mtdVar.chats, false);
                    nmc nmcVar2 = mtdVar.stories;
                    if (nmcVar2 != null) {
                        while (true) {
                            if (i3 < nmcVar2.stories.size()) {
                                if (!(kdi.a(nmcVar2.stories.get(i3)) instanceof hfc) || (nmcVar2.stories.get(i3) instanceof m0d)) {
                                    i3++;
                                } else {
                                    xj6 xj6Var3 = o3bVar2.E;
                                    i0dVar2 = nmcVar2.stories.get(i3);
                                    xj6Var3.k(j3, i0dVar2);
                                }
                            }
                        }
                    }
                }
                h16Var.a(i0dVar2);
                return;
            case 12:
                TLObject tLObject3 = (TLObject) obj2;
                xjf xjfVar3 = (xjf) obj;
                o3b o3bVar3 = ((y2b) obj3).c;
                if (tLObject3 != null) {
                    ntd ntdVar = (ntd) tLObject3;
                    rd7.w1(o3bVar3.a).o4(ntdVar.users, false);
                    rd7.w1(o3bVar3.a).h4(ntdVar.chats, false);
                    if (ntdVar.stories.size() > 0) {
                        xj6 xj6Var4 = o3bVar3.E;
                        i0dVar = ntdVar.stories.get(0);
                        xj6Var4.k(j3, i0dVar);
                    }
                }
                xjfVar3.a(i0dVar);
                return;
            case 13:
                long j7 = this.c;
                pm.i3(new ft9(obj3, obj2, j7, (byte) 10), 500L);
                ((a4b) obj).f(j7);
                return;
            case 14:
                a();
                return;
            case 15:
                e7b e7bVar = (e7b) obj3;
                boolean T = lc2.T((jlb) obj);
                long j8 = this.c;
                nlb K0 = ((hg7) obj2).K0(j8, T, true, true);
                if (K0 == null || (xnbVar = K0.participants) == null || ((arrayList5 = xnbVar.participants) != null && arrayList5.size() < K0.participants_count - 1)) {
                    pm.h3(new po2((fq7) e7bVar, T, j8, (byte) 5));
                    return;
                } else {
                    pm.h3(new ft9((Object) e7bVar, j8, (Object) K0, (byte) 11));
                    return;
                }
            case 16:
                b();
                return;
            case 17:
                c8f c8fVar = (c8f) obj3;
                jlb jlbVar = (jlb) obj;
                ((uv5) obj2).v();
                w8d b22 = rd7.w1(c8fVar.e).b2(Long.valueOf(j3));
                if (b22 != null) {
                    ku1 ku1Var = c8fVar.s;
                    sk.q(ku1Var, -1, b22, jlbVar, true, new tz1((Object) c8fVar, j3, (byte) 16), ku1Var.getResourceProvider());
                    return;
                }
                return;
            case 18:
                c8f c8fVar2 = (c8f) obj3;
                ArrayList arrayList29 = (ArrayList) obj;
                c8fVar2.o0.removeAll((HashSet) obj2);
                c8fVar2.n();
                int size = arrayList29.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj4 = arrayList29.get(i9);
                    i9++;
                    long intValue = ((Integer) obj4).intValue();
                    if (j3 == intValue) {
                        c8fVar2.k(intValue, false);
                        return;
                    }
                }
                return;
            default:
                ((VideoCapturerDevice) obj3).lambda$init$3((CameraEnumerator) obj2, (String) obj, j3);
                return;
        }
    }

    public /* synthetic */ n29(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ n29(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ n29(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
