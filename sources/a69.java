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
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;
import org.webrtc.CameraEnumerator;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class a69 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ a69(ncb ncbVar, iqb iqbVar, wi7 wi7Var, long j) {
        this.a = (byte) 15;
        this.d = ncbVar;
        this.e = iqbVar;
        this.b = wi7Var;
        this.c = j;
    }

    private final void a() {
        String str;
        final qab qabVar = (qab) this.d;
        final yq yqVar = (yq) this.b;
        Runnable runnable = (Runnable) this.e;
        long j = this.c;
        final byte b = 0;
        int i = 0;
        while (!qabVar.i) {
            try {
                long i2 = qabVar.i(j, 0L);
                if (i2 < 0) {
                    if (yqVar != null) {
                        pm.h3(new Runnable() { // from class: aab
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b2 = b;
                                yq yqVar2 = yqVar;
                                qab qabVar2 = qabVar;
                                switch (b2) {
                                    case 0:
                                        qabVar2.m(yqVar2.b, (iab) yqVar2.c, (oh2) yqVar2.d, null);
                                        break;
                                    default:
                                        qabVar2.m(yqVar2.b, (iab) yqVar2.c, (oh2) yqVar2.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    } else {
                        if (i2 == -2) {
                            pm.h3(new q8b(qabVar, runnable, (byte) 14));
                            return;
                        }
                        return;
                    }
                }
                int c = qab.c(i2);
                iab iabVar = new iab();
                long j2 = c * 30000;
                byte b2 = b;
                yq yqVar2 = yqVar;
                iabVar.b = Math.max(0L, j2 - 3500);
                iabVar.c = ((c + 1) * 30000) + 3500;
                final byte b3 = 1;
                long[] jArr = new long[1];
                jArr[b2] = j2;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                float[] e = qabVar.e(qabVar.c, iabVar.b, iabVar.c, jArr, qabVar.p);
                iabVar.a = e;
                iabVar.d = jArr[b2];
                if (e == null || qabVar.i) {
                    return;
                }
                long elapsedRealtime2 = SystemClock.elapsedRealtime();
                String[] strArr = new String[1];
                boolean[] zArr = new boolean[1];
                oh2 C = DictationAsr.C(iabVar.a, strArr, zArr);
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
                qe4.b(sb.toString());
                if (C != null) {
                    if (zArr[b2]) {
                        pm.h3(new v5b((Object) qabVar, c, (Object) iabVar, (Object) C, (Object) strArr, (byte) 1));
                        return;
                    }
                    yqVar = yqVar2 == null ? new yq(c, iabVar, C) : yqVar2;
                    i++;
                    if (i >= 3) {
                        pm.h3(new Runnable() { // from class: aab
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b22 = b3;
                                yq yqVar22 = yqVar;
                                qab qabVar2 = qabVar;
                                switch (b22) {
                                    case 0:
                                        qabVar2.m(yqVar22.b, (iab) yqVar22.c, (oh2) yqVar22.d, null);
                                        break;
                                    default:
                                        qabVar2.m(yqVar22.b, (iab) yqVar22.c, (oh2) yqVar22.d, null);
                                        break;
                                }
                            }
                        });
                        return;
                    }
                    j = iabVar.c;
                    b = b2;
                } else if (strArr[b2] != null) {
                    pm.h3(new v5b((Object) qabVar, c, (Object) iabVar, (Object) C, (Object) strArr, (byte) 1));
                    return;
                } else {
                    yqVar = yqVar2;
                    j = iabVar.c;
                    b = b2;
                }
            } catch (Throwable th) {
                qe4.e("Dictation: captions: can't look for speech", th);
                return;
            }
        }
    }

    private final void b() {
        r5f r5fVar = (r5f) this.d;
        TLObject tLObject = (TLObject) this.b;
        r6f r6fVar = (r6f) this.e;
        r5fVar.getClass();
        ArrayList arrayList = new ArrayList();
        q5f q5fVar = null;
        int i = 0;
        if (tLObject instanceof bnd) {
            bnd bndVar = (bnd) tLObject;
            bm6 bm6Var = new bm6();
            for (int i2 = 0; i2 < bndVar.messages.size(); i2++) {
                bm6Var.k(bndVar.messages.get(i2).id, bndVar.messages.get(i2));
            }
            r5fVar.getMessagesController().o4(bndVar.users, false);
            r5fVar.getMessagesController().h4(bndVar.chats, false);
            ArrayList<fyb> arrayList2 = bndVar.topics;
            long j = this.c;
            r5fVar.v(j, arrayList2, bm6Var, false, 2, -1);
            r5fVar.getMessagesStorage().I1(r5fVar.getConnectionsManager().getCurrentTime(), -j, (List) r5fVar.a.f(j), true);
            r5fVar.getMessagesStorage().p1(bndVar.messages, false, true, false, 0, false, 0, 0L);
            ArrayList<fyb> arrayList3 = bndVar.topics;
            int size = arrayList3.size();
            int i3 = 0;
            while (i3 < size) {
                fyb fybVar = arrayList3.get(i3);
                i3++;
                fyb fybVar2 = fybVar;
                fyb g = r5fVar.g(j, fybVar2.id);
                if (g != null) {
                    fybVar2 = g;
                }
                arrayList.add(fybVar2);
            }
            int i4 = bndVar.count;
            if (!bndVar.topics.isEmpty()) {
                fyb fybVar3 = (fyb) c50.g(1, bndVar.topics);
                fac facVar = (fac) bm6Var.f(fybVar3.top_message);
                q5fVar = new q5f();
                if (bndVar.order_by_create_date) {
                    i = fybVar3.date;
                } else if (facVar != null) {
                    i = facVar.date;
                }
                q5fVar.a = i;
                q5fVar.b = fybVar3.top_message;
                q5fVar.c = fybVar3.id;
            }
            i = i4;
        }
        r6fVar.a(arrayList, q5fVar, Integer.valueOf(i));
    }

    /* JADX WARN: Code restructure failed: missing block: B:224:0x065e, code lost:
    
        if (r17 != null) goto L240;
     */
    /* JADX WARN: Code restructure failed: missing block: B:225:0x0660, code lost:
    
        r17.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:226:0x0663, code lost:
    
        pm.h3(new kx9(r3, r2, r15, r8, r7, r45, 0));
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
        z77 z77Var;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        ArrayList arrayList;
        ox9 ox9Var;
        int i;
        ArrayList arrayList2;
        SQLiteCursor sQLiteCursor3;
        SQLiteCursor sQLiteCursor4;
        ArrayList arrayList3;
        lx9 lx9Var;
        boolean z;
        SQLiteCursor sQLiteCursor5;
        ArrayList arrayList4;
        ox9 ox9Var2;
        long j;
        SQLiteCursor queryFinalized;
        long j2;
        boolean z2;
        int i2;
        boolean z3;
        boolean z4;
        rsb rsbVar;
        ArrayList<ksb> arrayList5;
        byte b = this.a;
        SQLiteCursor sQLiteCursor6 = null;
        r8 = null;
        e0d e0dVar = null;
        r8 = null;
        r8 = null;
        e0d e0dVar2 = null;
        long j3 = this.c;
        int i3 = 0;
        Object obj = this.e;
        Object obj2 = this.b;
        Object obj3 = this.d;
        switch (b) {
            case 0:
                c69 c69Var = (c69) obj3;
                wi7 wi7Var = (wi7) obj2;
                b69 b69Var = (b69) obj;
                try {
                    try {
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        sQLiteCursor = wi7Var.b.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", Integer.valueOf(b69Var.a));
                        try {
                            if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                z77Var = null;
                            } else {
                                fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                TLdeserialize.send_state = sQLiteCursor.intValue(1);
                                kvd.b(TLdeserialize, byteBufferValue, j3);
                                byteBufferValue.reuse();
                                TLdeserialize.id = sQLiteCursor.intValue(2);
                                TLdeserialize.date = sQLiteCursor.intValue(3);
                                TLdeserialize.flags |= TLObject.FLAG_30;
                                TLdeserialize.quick_reply_shortcut_id = sQLiteCursor.intValue(4);
                                TLdeserialize.ttl = sQLiteCursor.intValue(5);
                                wi7.d(TLdeserialize, arrayList6, arrayList7, null);
                                z77Var = new z77(c69Var.a, TLdeserialize, false, true);
                            }
                            sQLiteCursor.dispose();
                            z77 z77Var2 = z77Var;
                            ArrayList arrayList8 = new ArrayList();
                            ArrayList arrayList9 = new ArrayList();
                            if (!arrayList7.isEmpty()) {
                                wi7Var.T(TextUtils.join(",", arrayList7), arrayList9);
                            }
                            if (!arrayList6.isEmpty()) {
                                wi7Var.o0(arrayList6, arrayList8, false);
                            }
                            pm.h3(new li7(c69Var, arrayList8, arrayList9, b69Var, z77Var2, (byte) 17));
                        } catch (Exception e) {
                            e = e;
                            qe4.g(e, true);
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
                px9 px9Var = (px9) obj3;
                wi7 wi7Var2 = (wi7) obj2;
                ArrayList arrayList10 = (ArrayList) obj;
                SQLiteDatabase sQLiteDatabase = wi7Var2.b;
                ArrayList arrayList11 = new ArrayList();
                bm6 bm6Var = new bm6();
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
                            ox9Var = (ox9) arrayList10.get(i4);
                            i = i4;
                            arrayList = arrayList16;
                            arrayList2 = arrayList10;
                            try {
                                sQLiteCursor2 = sQLiteCursor7;
                            } catch (Exception e3) {
                                e = e3;
                                arrayList16 = arrayList;
                                qe4.g(e, true);
                                if (sQLiteCursor7 != null) {
                                }
                                pm.h3(new kx9(px9Var, arrayList15, arrayList16, arrayList17, arrayList11, bm6Var, (byte) 1));
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                        }
                        try {
                            try {
                                sQLiteCursor7 = sQLiteDatabase.queryFinalized("SELECT mid, data FROM messages_topics WHERE uid = ? AND topic_id = ? ORDER BY mid DESC LIMIT 1", Long.valueOf(j3), Long.valueOf(ox9Var.a));
                                if (sQLiteCursor7.next()) {
                                    sQLiteCursor7.intValue(0);
                                    NativeByteBuffer byteBufferValue2 = sQLiteCursor7.byteBufferValue(1);
                                    fac TLdeserialize2 = fac.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(true), true);
                                    wi7.d(TLdeserialize2, arrayList12, arrayList13, arrayList14);
                                    bm6Var.k(ox9Var.a, TLdeserialize2);
                                } else {
                                    arrayList11.add(Long.valueOf(ox9Var.a));
                                }
                                sQLiteCursor7.dispose();
                                i4 = i + 1;
                                arrayList10 = arrayList2;
                                arrayList16 = arrayList;
                            } catch (Exception e4) {
                                e = e4;
                                arrayList16 = arrayList;
                                sQLiteCursor7 = sQLiteCursor2;
                                qe4.g(e, true);
                                if (sQLiteCursor7 != null) {
                                }
                                pm.h3(new kx9(px9Var, arrayList15, arrayList16, arrayList17, arrayList11, bm6Var, (byte) 1));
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
                    wi7Var2.o0(arrayList12, arrayList15, false);
                }
                if (arrayList13.isEmpty()) {
                    arrayList16 = arrayList;
                } else {
                    arrayList16 = arrayList;
                    try {
                        wi7Var2.T(TextUtils.join(",", arrayList13), arrayList16);
                    } catch (Exception e6) {
                        e = e6;
                        sQLiteCursor7 = sQLiteCursor2;
                        qe4.g(e, true);
                        if (sQLiteCursor7 != null) {
                            sQLiteCursor7.dispose();
                        }
                        pm.h3(new kx9(px9Var, arrayList15, arrayList16, arrayList17, arrayList11, bm6Var, (byte) 1));
                        return;
                    }
                }
                if (!arrayList14.isEmpty()) {
                    wi7Var2.O(TextUtils.join(",", arrayList14), arrayList17);
                }
                if (sQLiteCursor2 != null) {
                    sQLiteCursor2.dispose();
                }
                pm.h3(new kx9(px9Var, arrayList15, arrayList16, arrayList17, arrayList11, bm6Var, (byte) 1));
                return;
            case 2:
                px9 px9Var2 = (px9) obj3;
                wi7 wi7Var3 = (wi7) obj2;
                lx9 lx9Var2 = (lx9) obj;
                SQLiteDatabase sQLiteDatabase2 = wi7Var3.b;
                ArrayList arrayList18 = new ArrayList();
                ArrayList arrayList19 = new ArrayList();
                ArrayList arrayList20 = new ArrayList();
                ArrayList arrayList21 = new ArrayList();
                ArrayList arrayList22 = new ArrayList();
                ArrayList arrayList23 = new ArrayList();
                ArrayList arrayList24 = new ArrayList();
                try {
                    try {
                        lx9Var = lx9Var2;
                    } catch (Exception e7) {
                        e = e7;
                        arrayList3 = arrayList22;
                        lx9Var = lx9Var2;
                    }
                    try {
                        SQLiteCursor queryFinalized2 = sQLiteDatabase2.queryFinalized("SELECT did, date, last_mid, pinned, flags, folder_id, last_mid_group, count, unread_count, max_read_id, read_outbox FROM saved_dialogs WHERE forumChatId = ? ORDER BY pinned ASC, date DESC", 0);
                        sQLiteCursor4 = null;
                        while (queryFinalized2.next()) {
                            try {
                                try {
                                    try {
                                        ox9Var2 = new ox9();
                                        j = j3;
                                        ox9Var2.a = queryFinalized2.longValue(0);
                                        ox9Var2.j = queryFinalized2.intValue(1);
                                        ox9Var2.c = queryFinalized2.intValue(2);
                                        ox9Var2.k = queryFinalized2.intValue(3);
                                        ox9Var2.i = (queryFinalized2.intValue(4) & 1) != 0;
                                        ox9Var2.b = ox9Var2.k != 999;
                                        ox9Var2.e = queryFinalized2.intValue(7);
                                        ox9Var2.f = queryFinalized2.longValue(8);
                                        ox9Var2.g = queryFinalized2.longValue(9);
                                        ox9Var2.h = queryFinalized2.longValue(10);
                                        long j4 = ox9Var2.a;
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
                                                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_topics WHERE uid = ? AND mid = ? AND topic_id = ?", Long.valueOf(j), Integer.valueOf(ox9Var2.c), Long.valueOf(ox9Var2.a));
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
                                    fac TLdeserialize3 = fac.TLdeserialize(byteBufferValue3, byteBufferValue3.readInt32(true), true);
                                    wi7.d(TLdeserialize3, arrayList19, arrayList20, arrayList21);
                                    ox9Var2.d = new z77(px9Var2.a, TLdeserialize3, null, null, null, null, null, false, false, 0L, false, false, true, 0);
                                }
                                queryFinalized.dispose();
                                arrayList18.add(ox9Var2);
                                sQLiteCursor4 = queryFinalized;
                                arrayList22 = arrayList4;
                                j3 = j;
                                queryFinalized2 = sQLiteCursor5;
                            } catch (Exception e12) {
                                e = e12;
                                sQLiteCursor4 = queryFinalized;
                                arrayList3 = arrayList4;
                                z = true;
                                qe4.g(e, z);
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
                                wi7Var3.o0(arrayList19, arrayList3, false);
                            } catch (Exception e13) {
                                e = e13;
                                z = true;
                                qe4.g(e, z);
                                if (sQLiteCursor5 != null) {
                                    sQLiteCursor5.dispose();
                                    break;
                                }
                            }
                        } else {
                            arrayList3 = arrayList4;
                        }
                        if (!arrayList20.isEmpty()) {
                            wi7Var3.T(TextUtils.join(",", arrayList20), arrayList23);
                        }
                        if (!arrayList21.isEmpty()) {
                            wi7Var3.O(TextUtils.join(",", arrayList21), arrayList24);
                        }
                        sQLiteCursor5.dispose();
                        break;
                    } catch (Exception e14) {
                        e = e14;
                        arrayList3 = arrayList22;
                        z = true;
                        sQLiteCursor4 = null;
                        sQLiteCursor5 = null;
                        qe4.g(e, z);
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
                zxa zxaVar = (zxa) obj3;
                yjf yjfVar = (yjf) obj;
                if (((l0b) obj2).e) {
                    zxaVar.j1(j3, yjfVar);
                    return;
                }
                c41 Q = zxaVar.j().Q(R.raw.error, 36, rf6.a0(null, null, 2131743291, "NO_BALANCE"));
                Q.u = true;
                Q.j();
                return;
            case 4:
                gf2 e15 = gf2.e(((zxa) obj3).a);
                gwe gweVar = new gwe(null, ((nxc) obj2).slug);
                long j5 = this.c;
                e15.q(j5, gweVar, null, true);
                ((jl3) obj).presentFragment(wu1.ra(j5), true);
                return;
            case 5:
                zxa zxaVar2 = (zxa) obj3;
                ((boolean[]) obj2)[0] = true;
                zxaVar2.e2.setLoading(false);
                zxaVar2.j1(j3, (yjf) obj);
                return;
            case 6:
                ((l0b) obj2).c0((z77) obj, ((nya) obj3).a, this.c, true, true, null);
                return;
            case 7:
                SpannableStringBuilder spannableStringBuilder = (SpannableStringBuilder) obj;
                j41 b0 = j41.b0((wu1) obj3);
                TLRPC.Document document = ((fwc) obj2).sticker;
                String M0 = rf6.M0(2131744527, null);
                if (spannableStringBuilder == null) {
                    spannableStringBuilder = pm.X2(rf6.G((int) j3, "StarsGiftCompletedText", new Object[0]));
                }
                b0.s(document, M0, spannableStringBuilder).k(true);
                return;
            case 8:
                ((l0b) obj3).g0((LaunchActivity) obj2, j3, (String) obj);
                return;
            case 9:
                l0b l0bVar = (l0b) obj3;
                TLObject tLObject = (TLObject) obj2;
                yjf yjfVar2 = (yjf) obj;
                if (!(tLObject instanceof lrd)) {
                    yjfVar2.a(null);
                    return;
                }
                lrd lrdVar = (lrd) tLObject;
                l0bVar.M.put(Long.valueOf(j3), lrdVar);
                yjfVar2.a(lrdVar);
                return;
            case 10:
                t8b t8bVar = (t8b) obj3;
                m7d m7dVar = (m7d) obj2;
                s8d s8dVar = (s8d) obj;
                ArrayList arrayList25 = t8bVar.h;
                ArrayList arrayList26 = t8bVar.g;
                int i5 = t8bVar.a;
                StringBuilder sb = new StringBuilder("StoriesController update stories for dialog ");
                long j6 = this.c;
                sb.append(j6);
                qe4.b(sb.toString());
                t8bVar.q0(j6, Collections.singletonList(m7dVar.story), false);
                t8bVar.o0(j6, Collections.singletonList(m7dVar.story), true);
                bm6 bm6Var2 = t8bVar.i;
                qnc qncVar = (qnc) bm6Var2.f(j6);
                ArrayList arrayList27 = new ArrayList();
                int i6 = t8bVar.u;
                e0d e0dVar3 = m7dVar.story;
                if (qncVar != null) {
                    if (e0dVar3 instanceof g0d) {
                        j2 = j6;
                        vu7.o0.b(new mu7(vu7.o(i5), j6, e0dVar3.id, (byte) 0));
                    } else {
                        j2 = j6;
                    }
                    int i7 = 0;
                    while (true) {
                        if (i7 >= qncVar.stories.size()) {
                            z3 = false;
                        } else if (qncVar.stories.get(i7).id == e0dVar3.id) {
                            boolean z5 = e0dVar3 instanceof g0d;
                            ArrayList<e0d> arrayList28 = qncVar.stories;
                            if (z5) {
                                arrayList28.remove(i7);
                                c50.q(e0dVar3.id, new StringBuilder("StoriesController remove story id="));
                                z3 = true;
                                z4 = true;
                            } else {
                                e0d e0dVar4 = arrayList28.get(i7);
                                e0dVar3 = t8b.e(e0dVar4, e0dVar3);
                                arrayList27.add(e0dVar3);
                                qncVar.stories.set(i7, e0dVar3);
                                if (e0dVar3.attachPath == null) {
                                    e0dVar3.attachPath = e0dVar4.attachPath;
                                }
                                if (e0dVar3.firstFramePath == null) {
                                    e0dVar3.firstFramePath = e0dVar4.firstFramePath;
                                }
                                c50.q(e0dVar3.id, new StringBuilder("StoriesController update story id="));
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
                        if (e0dVar3 instanceof g0d) {
                            qe4.b("StoriesController can't add new story DELETED");
                            return;
                        }
                        if (h9b.w(i5, e0dVar3)) {
                            qe4.b("StoriesController can't add new story isExpired");
                            return;
                        }
                        if (j2 > 0 && (s8dVar == null || (!s8dVar.self && !t8bVar.N(s8dVar)))) {
                            qe4.b("StoriesController can't add new story user is not contact");
                            return;
                        }
                        arrayList27.add(e0dVar3);
                        qncVar.stories.add(e0dVar3);
                        qe4.b("StoriesController add new story id=" + e0dVar3.id + " total stories count " + qncVar.stories.size());
                        t8bVar.Y(j2, e0dVar3);
                        t8bVar.f(qncVar);
                        z2 = true;
                        z4 = true;
                    }
                    if (z4) {
                        if (!qncVar.stories.isEmpty() || t8bVar.L(j2)) {
                            Collections.sort(qncVar.stories, t8b.X);
                        } else {
                            arrayList26.remove(qncVar);
                            arrayList25.remove(qncVar);
                            bm6Var2.l(nth.n(qncVar.peer));
                            t8bVar.u--;
                        }
                    }
                    if (i6 != t8bVar.u) {
                        t8bVar.l.edit().putInt("total_stores", t8bVar.u).apply();
                    }
                    t8bVar.u(arrayList26);
                    t8bVar.u(arrayList25);
                    if (z2) {
                        if (m7dVar.story instanceof g0d) {
                            i2 = 0;
                            ws7.f(i5).k(ws7.F5, Long.valueOf(j2), Integer.valueOf(m7dVar.story.id));
                        } else {
                            i2 = 0;
                        }
                        ws7.f(i5).k(ws7.E5, new Object[i2]);
                    }
                    gg7.w1(i5).B();
                    return;
                }
                j2 = j6;
                if (e0dVar3 instanceof g0d) {
                    qe4.b("StoriesController can't add user " + j2 + " with new story DELETED");
                    return;
                }
                if (h9b.w(i5, e0dVar3)) {
                    qe4.b("StoriesController can't add user " + j2 + " with new story isExpired");
                    return;
                }
                if (j2 > 0 && (s8dVar == null || (!s8dVar.self && !t8bVar.N(s8dVar)))) {
                    qe4.b("StoriesController can't add user cause is not contact");
                    return;
                }
                qnc rncVar = new rnc();
                rncVar.peer = m7dVar.peer;
                rncVar.stories.add(m7dVar.story);
                c50.q(m7dVar.story.id, new StringBuilder("StoriesController add new user with story id="));
                long n = nth.n(rncVar.peer);
                t8bVar.d0(n, rncVar);
                if (n != zhf.h(zhf.w0).n) {
                    s8d b2 = gg7.w1(i5).b2(Long.valueOf(n));
                    t8bVar.f(rncVar);
                    if (b2 != null && !b2.stories_hidden) {
                        t8bVar.Z(rncVar);
                    }
                }
                qe4.b("StoriesController applyNewStories " + n);
                t8bVar.q0(n, rncVar.stories, false);
                t8bVar.u = t8bVar.u + 1;
                t8bVar.Q(j2);
                z2 = true;
                if (i6 != t8bVar.u) {
                }
                t8bVar.u(arrayList26);
                t8bVar.u(arrayList25);
                if (z2) {
                }
                gg7.w1(i5).B();
                return;
            case 11:
                TLObject tLObject2 = (TLObject) obj2;
                l36 l36Var = (l36) obj;
                t8b t8bVar2 = ((d8b) obj3).c;
                int i8 = t8bVar2.a;
                if (tLObject2 != null) {
                    htd htdVar = (htd) tLObject2;
                    gg7.w1(i8).o4(htdVar.users, false);
                    gg7.w1(i8).h4(htdVar.chats, false);
                    qnc qncVar2 = htdVar.stories;
                    if (qncVar2 != null) {
                        while (true) {
                            if (i3 < qncVar2.stories.size()) {
                                if (!(qncVar2.stories.get(i3).media instanceof ngc) || (qncVar2.stories.get(i3) instanceof h0d)) {
                                    i3++;
                                } else {
                                    bm6 bm6Var3 = t8bVar2.E;
                                    e0dVar2 = qncVar2.stories.get(i3);
                                    bm6Var3.k(j3, e0dVar2);
                                }
                            }
                        }
                    }
                }
                l36Var.a(e0dVar2);
                return;
            case 12:
                TLObject tLObject3 = (TLObject) obj2;
                yjf yjfVar3 = (yjf) obj;
                t8b t8bVar3 = ((d8b) obj3).c;
                if (tLObject3 != null) {
                    itd itdVar = (itd) tLObject3;
                    gg7.w1(t8bVar3.a).o4(itdVar.users, false);
                    gg7.w1(t8bVar3.a).h4(itdVar.chats, false);
                    if (itdVar.stories.size() > 0) {
                        bm6 bm6Var4 = t8bVar3.E;
                        e0dVar = itdVar.stories.get(0);
                        bm6Var4.k(j3, e0dVar);
                    }
                }
                yjfVar3.a(e0dVar);
                return;
            case 13:
                long j7 = this.c;
                pm.i3(new nx9(obj3, obj2, j7, (byte) 10), 500L);
                ((f9b) obj).f(j7);
                return;
            case 14:
                a();
                return;
            case 15:
                ncb ncbVar = (ncb) obj3;
                boolean T = gd2.T((iqb) obj);
                long j8 = this.c;
                lqb K0 = ((wi7) obj2).K0(j8, T, true, true);
                if (K0 == null || (rsbVar = K0.participants) == null || ((arrayList5 = rsbVar.participants) != null && arrayList5.size() < K0.participants_count - 1)) {
                    pm.h3(new lp2((ss7) ncbVar, T, j8, (byte) 5));
                    return;
                } else {
                    pm.h3(new nx9((Object) ncbVar, j8, (Object) K0, (byte) 11));
                    return;
                }
            case 16:
                b();
                return;
            case 17:
                z7f z7fVar = (z7f) obj3;
                iqb iqbVar = (iqb) obj;
                ((wx5) obj2).v();
                s8d b22 = gg7.w1(z7fVar.e).b2(Long.valueOf(j3));
                if (b22 != null) {
                    wu1 wu1Var = z7fVar.s;
                    sk.q(wu1Var, -1, b22, iqbVar, true, new g02((Object) z7fVar, j3, (byte) 16), wu1Var.getResourceProvider());
                    return;
                }
                return;
            case 18:
                z7f z7fVar2 = (z7f) obj3;
                ArrayList arrayList29 = (ArrayList) obj;
                z7fVar2.o0.removeAll((HashSet) obj2);
                z7fVar2.n();
                int size = arrayList29.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj4 = arrayList29.get(i9);
                    i9++;
                    long intValue = ((Integer) obj4).intValue();
                    if (j3 == intValue) {
                        z7fVar2.k(intValue, false);
                        return;
                    }
                }
                return;
            default:
                ((VideoCapturerDevice) obj3).lambda$init$3((CameraEnumerator) obj2, (String) obj, j3);
                return;
        }
    }

    public /* synthetic */ a69(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = obj2;
        this.e = obj3;
    }

    public /* synthetic */ a69(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ a69(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = obj2;
        this.e = obj3;
        this.c = j;
    }
}
