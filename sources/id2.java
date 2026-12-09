// default package

import android.util.SparseIntArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class id2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ id2(long j, int i, pa7 pa7Var) {
        this.a = (byte) 4;
        this.c = j;
        this.b = i;
        this.d = pa7Var;
    }

    private final void a() {
        k5 k5Var = (k5) this.d;
        qfa B = qfa.B(k5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.c);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        cfa cfaVar = (cfa) arrayList.get(0);
        pa7 pa7Var = (pa7) k10.g(1, cfaVar.x);
        cfaVar.G = pa7Var.f1();
        pa7Var.k.params.put("final", "1");
        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
        tL_messages_messages.messages.add(pa7Var.k);
        if (!cfaVar.I && !cfaVar.J) {
            ml7.a0(k5Var.a).j1(-2, 0, this.b != 0 ? 1 : 0, cfaVar.a, 0L, tL_messages_messages, false);
        }
        B.s0(cfaVar, true);
    }

    private final void b() {
        Long l = (Long) this.d;
        e S = LaunchActivity.S();
        if (S != null) {
            kw1 ga = kw1.ga(l.longValue());
            S.presentFragment(ga);
            TLRPC.Chat M0 = xi7.s1(this.b).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                bm.g3(new r66(ga, this.c, M0, (byte) 1), 250L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x044a  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x044f  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x02d5 A[Catch: all -> 0x042b, Exception -> 0x042e, TryCatch #0 {Exception -> 0x042e, blocks: (B:125:0x02cf, B:127:0x02d5, B:128:0x02db, B:131:0x02fc, B:133:0x0302, B:141:0x032f), top: B:124:0x02cf }] */
    /* JADX WARN: Removed duplicated region for block: B:130:0x02e0 A[Catch: Exception -> 0x0431, all -> 0x043f, TRY_ENTER, TRY_LEAVE, TryCatch #11 {Exception -> 0x0431, blocks: (B:83:0x01ca, B:84:0x01e2, B:86:0x01e8, B:92:0x0221, B:123:0x0278, B:130:0x02e0, B:142:0x0335), top: B:82:0x01ca }] */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0333  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x02da  */
    /* JADX WARN: Removed duplicated region for block: B:153:0x0188  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015e A[Catch: Exception -> 0x019f, all -> 0x01b8, TRY_LEAVE, TryCatch #13 {Exception -> 0x019f, blocks: (B:59:0x0158, B:61:0x015e), top: B:58:0x0158 }] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0468  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x046d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01e8 A[Catch: Exception -> 0x0431, all -> 0x043f, TRY_LEAVE, TryCatch #11 {Exception -> 0x0431, blocks: (B:83:0x01ca, B:84:0x01e2, B:86:0x01e8, B:92:0x0221, B:123:0x0278, B:130:0x02e0, B:142:0x0335), top: B:82:0x01ca }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        xi7 xi7Var;
        SQLitePreparedStatement sQLitePreparedStatement;
        ArrayList arrayList;
        SQLitePreparedStatement sQLitePreparedStatement2;
        SQLiteCursor sQLiteCursor2;
        long j;
        ArrayList arrayList2;
        boolean z;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i;
        int intValue;
        long j2;
        int i2;
        int i3;
        boolean z2;
        int i4;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        long j3 = this.c;
        int i5 = 0;
        int i6 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                jj2 jj2Var = ((vd2) obj).lc;
                if (jj2Var != null) {
                    if (i6 > 0) {
                        i6 = ((SparseIntArray) jj2Var.c).get(i6, 0);
                    }
                    if (i6 != 0) {
                        ((fid) jj2Var.b).F(this.c, 0L, i6);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                try {
                    SQLitePreparedStatement executeFast = ((ej6) obj).getMessagesStorage().b.executeFast("UPDATE sharing_locations SET proximity = ? WHERE uid = ?");
                    executeFast.requery();
                    executeFast.bindInteger(1, i6);
                    executeFast.bindLong(2, j3);
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 2:
                MediaController mediaController = (MediaController) obj;
                ConcurrentHashMap concurrentHashMap = MediaController.W1;
                dy6.d0(i6).E1(this.c, mediaController.o1, null);
                mediaController.M1 = null;
                return;
            case 3:
                xi7 xi7Var2 = (xi7) obj;
                long j4 = this.c;
                ml7 messagesStorage = xi7Var2.getMessagesStorage();
                messagesStorage.getClass();
                try {
                    try {
                        ArrayList arrayList5 = new ArrayList();
                        wn6 wn6Var = new wn6();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        long e2 = messagesStorage.getUserConfig().e();
                        SQLiteDatabase sQLiteDatabase = messagesStorage.b;
                        Locale locale = Locale.US;
                        int i7 = 1;
                        long j5 = -j4;
                        SQLiteCursor sQLiteCursor3 = sQLiteDatabase.queryFinalized("SELECT uid, data, read_state, out, mention FROM messages_v2 WHERE uid = " + j5 + " AND mid <= " + i6, new Object[0]);
                        while (sQLiteCursor3.next()) {
                            try {
                                try {
                                    arrayList2 = arrayList5;
                                } catch (Exception e3) {
                                    e = e3;
                                    sQLiteCursor2 = sQLiteCursor3;
                                    j = j5;
                                    arrayList2 = arrayList5;
                                }
                                try {
                                    long longValue = sQLiteCursor3.longValue(i5);
                                    try {
                                        if (longValue != e2) {
                                            i4 = i5;
                                            try {
                                                try {
                                                    int intValue2 = sQLiteCursor3.intValue(2);
                                                    if (sQLiteCursor3.intValue(3) == 0) {
                                                        Integer[] numArr = (Integer[]) wn6Var.f(longValue);
                                                        if (numArr == null) {
                                                            xi7Var = xi7Var2;
                                                            try {
                                                                numArr = new Integer[2];
                                                                numArr[i4] = 0;
                                                                numArr[i7] = 0;
                                                                wn6Var.k(longValue, numArr);
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                                sQLiteCursor2 = sQLiteCursor3;
                                                                j = j5;
                                                                arrayList3 = arrayList8;
                                                                arrayList4 = arrayList7;
                                                                z2 = i7;
                                                                try {
                                                                    messagesStorage.p(e, z2);
                                                                    z = z2;
                                                                    sQLiteCursor2.dispose();
                                                                    messagesStorage.E(arrayList3, z);
                                                                    bm.f3(new z51(messagesStorage, arrayList4, (byte) 7));
                                                                    messagesStorage.getFileLoader().getClass();
                                                                    hf4.q(0, arrayList6);
                                                                    i = 0;
                                                                    while (i < wn6Var.m()) {
                                                                    }
                                                                    ArrayList arrayList9 = arrayList2;
                                                                    SQLiteDatabase sQLiteDatabase2 = messagesStorage.b;
                                                                    Locale locale2 = Locale.US;
                                                                    sQLiteDatabase2.executeFast("UPDATE chat_settings_v2 SET pinned = 0 WHERE uid = " + j4 + " AND pinned <= " + i6).stepThis().dispose();
                                                                    messagesStorage.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j4 + " AND mid <= " + i6).stepThis().dispose();
                                                                    sQLiteCursor3 = messagesStorage.b.queryFinalized("SELECT changes()", new Object[0]);
                                                                    try {
                                                                        if (!sQLiteCursor3.next()) {
                                                                        }
                                                                        sQLiteCursor3.dispose();
                                                                        if (intValue <= 0) {
                                                                        }
                                                                        messagesStorage.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                                                        messagesStorage.b.executeFast("DELETE FROM widget_state WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                                                        messagesStorage.b.executeFast("DELETE FROM widget_heights WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                                                        messagesStorage.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                                                        messagesStorage.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                                                        SQLiteDatabase sQLiteDatabase3 = messagesStorage.b;
                                                                        StringBuilder sb = new StringBuilder();
                                                                        sb.append("UPDATE media_counts_v2 SET old = 1 WHERE uid = ");
                                                                        sb.append(j2);
                                                                        sQLiteDatabase3.executeFast(sb.toString()).stepThis().dispose();
                                                                        messagesStorage.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j2).stepThis().dispose();
                                                                        messagesStorage.o2(arrayList9);
                                                                        arrayList = arrayList9;
                                                                    } catch (Exception e5) {
                                                                        e = e5;
                                                                        sQLitePreparedStatement = null;
                                                                        try {
                                                                            messagesStorage.p(e, true);
                                                                            if (sQLiteCursor3 != null) {
                                                                                sQLiteCursor3.dispose();
                                                                            }
                                                                            if (sQLitePreparedStatement != null) {
                                                                                sQLitePreparedStatement.dispose();
                                                                            }
                                                                            arrayList = null;
                                                                            xi7Var.getMessagesStorage().U1(j4, -j4, new ArrayList(), arrayList);
                                                                            return;
                                                                        } catch (Throwable th) {
                                                                            th = th;
                                                                            sQLiteCursor = sQLiteCursor3;
                                                                            sQLitePreparedStatement2 = sQLitePreparedStatement;
                                                                            if (sQLiteCursor != null) {
                                                                                sQLiteCursor.dispose();
                                                                            }
                                                                            if (sQLitePreparedStatement2 != null) {
                                                                                sQLitePreparedStatement2.dispose();
                                                                            }
                                                                            throw th;
                                                                        }
                                                                    }
                                                                } catch (Exception e6) {
                                                                    e = e6;
                                                                    sQLiteCursor3 = sQLiteCursor2;
                                                                    sQLitePreparedStatement = null;
                                                                    messagesStorage.p(e, true);
                                                                    if (sQLiteCursor3 != null) {
                                                                    }
                                                                    if (sQLitePreparedStatement != null) {
                                                                    }
                                                                    arrayList = null;
                                                                    xi7Var.getMessagesStorage().U1(j4, -j4, new ArrayList(), arrayList);
                                                                    return;
                                                                }
                                                                xi7Var.getMessagesStorage().U1(j4, -j4, new ArrayList(), arrayList);
                                                                return;
                                                            }
                                                        } else {
                                                            xi7Var = xi7Var2;
                                                        }
                                                        if (intValue2 < 2) {
                                                            numArr[i7] = Integer.valueOf(numArr[i7].intValue() + 1);
                                                        }
                                                        if (intValue2 == 0 || intValue2 == 2) {
                                                            numArr[i4] = Integer.valueOf(numArr[i4].intValue() + 1);
                                                        }
                                                        byteBufferValue = sQLiteCursor3.byteBufferValue(i7);
                                                        if (byteBufferValue == null) {
                                                            boolean z3 = i4;
                                                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z3), z3);
                                                            sQLiteCursor2 = sQLiteCursor3;
                                                            j = j5;
                                                            try {
                                                                try {
                                                                    TLdeserialize.readAttachPath(byteBufferValue, messagesStorage.getUserConfig().n);
                                                                    byteBufferValue.reuse();
                                                                    messagesStorage.a(TLdeserialize, arrayList6, arrayList8, arrayList7, false);
                                                                } catch (Throwable th2) {
                                                                    th = th2;
                                                                    sQLiteCursor = sQLiteCursor2;
                                                                    sQLitePreparedStatement2 = null;
                                                                    if (sQLiteCursor != null) {
                                                                    }
                                                                    if (sQLitePreparedStatement2 != null) {
                                                                    }
                                                                    throw th;
                                                                }
                                                            } catch (Exception e7) {
                                                                e = e7;
                                                                arrayList3 = arrayList8;
                                                                arrayList4 = arrayList7;
                                                                z2 = 1;
                                                                messagesStorage.p(e, z2);
                                                                z = z2;
                                                                sQLiteCursor2.dispose();
                                                                messagesStorage.E(arrayList3, z);
                                                                bm.f3(new z51(messagesStorage, arrayList4, (byte) 7));
                                                                messagesStorage.getFileLoader().getClass();
                                                                hf4.q(0, arrayList6);
                                                                i = 0;
                                                                while (i < wn6Var.m()) {
                                                                }
                                                                ArrayList arrayList92 = arrayList2;
                                                                SQLiteDatabase sQLiteDatabase22 = messagesStorage.b;
                                                                Locale locale22 = Locale.US;
                                                                sQLiteDatabase22.executeFast("UPDATE chat_settings_v2 SET pinned = 0 WHERE uid = " + j4 + " AND pinned <= " + i6).stepThis().dispose();
                                                                messagesStorage.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j4 + " AND mid <= " + i6).stepThis().dispose();
                                                                sQLiteCursor3 = messagesStorage.b.queryFinalized("SELECT changes()", new Object[0]);
                                                                if (!sQLiteCursor3.next()) {
                                                                }
                                                                sQLiteCursor3.dispose();
                                                                if (intValue <= 0) {
                                                                }
                                                                messagesStorage.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                                                messagesStorage.b.executeFast("DELETE FROM widget_state WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                                                messagesStorage.b.executeFast("DELETE FROM widget_heights WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                                                messagesStorage.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                                                messagesStorage.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                                                SQLiteDatabase sQLiteDatabase32 = messagesStorage.b;
                                                                StringBuilder sb2 = new StringBuilder();
                                                                sb2.append("UPDATE media_counts_v2 SET old = 1 WHERE uid = ");
                                                                sb2.append(j2);
                                                                sQLiteDatabase32.executeFast(sb2.toString()).stepThis().dispose();
                                                                messagesStorage.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j2).stepThis().dispose();
                                                                messagesStorage.o2(arrayList92);
                                                                arrayList = arrayList92;
                                                                xi7Var.getMessagesStorage().U1(j4, -j4, new ArrayList(), arrayList);
                                                                return;
                                                            }
                                                        } else {
                                                            sQLiteCursor2 = sQLiteCursor3;
                                                            j = j5;
                                                        }
                                                        arrayList5 = arrayList2;
                                                        arrayList7 = arrayList7;
                                                        arrayList8 = arrayList8;
                                                        sQLiteCursor3 = sQLiteCursor2;
                                                        xi7Var2 = xi7Var;
                                                        j5 = j;
                                                        i5 = 0;
                                                        i7 = 1;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    sQLiteCursor = sQLiteCursor3;
                                                    sQLitePreparedStatement2 = null;
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    if (sQLitePreparedStatement2 != null) {
                                                    }
                                                    throw th;
                                                }
                                            } catch (Exception e8) {
                                                e = e8;
                                                xi7Var = xi7Var2;
                                            }
                                        } else {
                                            i4 = i5;
                                        }
                                        byteBufferValue = sQLiteCursor3.byteBufferValue(i7);
                                        if (byteBufferValue == null) {
                                        }
                                        arrayList5 = arrayList2;
                                        arrayList7 = arrayList7;
                                        arrayList8 = arrayList8;
                                        sQLiteCursor3 = sQLiteCursor2;
                                        xi7Var2 = xi7Var;
                                        j5 = j;
                                        i5 = 0;
                                        i7 = 1;
                                    } catch (Exception e9) {
                                        e = e9;
                                        sQLiteCursor2 = sQLiteCursor3;
                                        j = j5;
                                    }
                                    xi7Var = xi7Var2;
                                } catch (Exception e10) {
                                    e = e10;
                                    sQLiteCursor2 = sQLiteCursor3;
                                    j = j5;
                                    xi7Var = xi7Var2;
                                    arrayList3 = arrayList8;
                                    arrayList4 = arrayList7;
                                    z2 = 1;
                                    messagesStorage.p(e, z2);
                                    z = z2;
                                    sQLiteCursor2.dispose();
                                    messagesStorage.E(arrayList3, z);
                                    bm.f3(new z51(messagesStorage, arrayList4, (byte) 7));
                                    messagesStorage.getFileLoader().getClass();
                                    hf4.q(0, arrayList6);
                                    i = 0;
                                    while (i < wn6Var.m()) {
                                    }
                                    ArrayList arrayList922 = arrayList2;
                                    SQLiteDatabase sQLiteDatabase222 = messagesStorage.b;
                                    Locale locale222 = Locale.US;
                                    sQLiteDatabase222.executeFast("UPDATE chat_settings_v2 SET pinned = 0 WHERE uid = " + j4 + " AND pinned <= " + i6).stepThis().dispose();
                                    messagesStorage.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j4 + " AND mid <= " + i6).stepThis().dispose();
                                    sQLiteCursor3 = messagesStorage.b.queryFinalized("SELECT changes()", new Object[0]);
                                    if (!sQLiteCursor3.next()) {
                                    }
                                    sQLiteCursor3.dispose();
                                    if (intValue <= 0) {
                                    }
                                    messagesStorage.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                    messagesStorage.b.executeFast("DELETE FROM widget_state WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                    messagesStorage.b.executeFast("DELETE FROM widget_heights WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                    messagesStorage.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                    messagesStorage.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                    SQLiteDatabase sQLiteDatabase322 = messagesStorage.b;
                                    StringBuilder sb22 = new StringBuilder();
                                    sb22.append("UPDATE media_counts_v2 SET old = 1 WHERE uid = ");
                                    sb22.append(j2);
                                    sQLiteDatabase322.executeFast(sb22.toString()).stepThis().dispose();
                                    messagesStorage.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j2).stepThis().dispose();
                                    messagesStorage.o2(arrayList922);
                                    arrayList = arrayList922;
                                    xi7Var.getMessagesStorage().U1(j4, -j4, new ArrayList(), arrayList);
                                    return;
                                }
                            } catch (Throwable th4) {
                                th = th4;
                                sQLiteCursor2 = sQLiteCursor3;
                                sQLiteCursor = sQLiteCursor2;
                                sQLitePreparedStatement2 = null;
                                if (sQLiteCursor != null) {
                                }
                                if (sQLitePreparedStatement2 != null) {
                                }
                                throw th;
                            }
                        }
                        sQLiteCursor2 = sQLiteCursor3;
                        j = j5;
                        arrayList2 = arrayList5;
                        xi7Var = xi7Var2;
                        arrayList3 = arrayList8;
                        arrayList4 = arrayList7;
                        z = true;
                        sQLiteCursor2.dispose();
                        try {
                            messagesStorage.E(arrayList3, z);
                            bm.f3(new z51(messagesStorage, arrayList4, (byte) 7));
                            messagesStorage.getFileLoader().getClass();
                            hf4.q(0, arrayList6);
                            i = 0;
                            while (i < wn6Var.m()) {
                                long j6 = wn6Var.j(i);
                                Integer[] numArr2 = (Integer[]) wn6Var.n(i);
                                SQLiteCursor queryFinalized = messagesStorage.b.queryFinalized("SELECT unread_count, unread_count_i FROM dialogs WHERE did = " + j6, new Object[0]);
                                try {
                                    if (queryFinalized.next()) {
                                        i2 = queryFinalized.intValue(0);
                                        i3 = queryFinalized.intValue(1);
                                    } else {
                                        i2 = 0;
                                        i3 = 0;
                                    }
                                    queryFinalized.dispose();
                                    ArrayList arrayList10 = arrayList2;
                                    arrayList10.add(Long.valueOf(j6));
                                    sQLitePreparedStatement = messagesStorage.b.executeFast("UPDATE dialogs SET unread_count = ?, unread_count_i = ? WHERE did = ?");
                                    try {
                                        sQLitePreparedStatement.requery();
                                        sQLitePreparedStatement.bindInteger(1, Math.max(0, i2 - numArr2[0].intValue()));
                                        sQLitePreparedStatement.bindInteger(2, Math.max(0, i3 - numArr2[1].intValue()));
                                        sQLitePreparedStatement.bindLong(3, j6);
                                        sQLitePreparedStatement.step();
                                        sQLitePreparedStatement.dispose();
                                        i++;
                                        arrayList2 = arrayList10;
                                    } catch (Exception e11) {
                                        e = e11;
                                        sQLiteCursor3 = null;
                                        messagesStorage.p(e, true);
                                        if (sQLiteCursor3 != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        arrayList = null;
                                        xi7Var.getMessagesStorage().U1(j4, -j4, new ArrayList(), arrayList);
                                        return;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement;
                                        sQLiteCursor = null;
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement2 != null) {
                                        }
                                        throw th;
                                    }
                                } catch (Exception e12) {
                                    e = e12;
                                    sQLiteCursor3 = queryFinalized;
                                    sQLitePreparedStatement = null;
                                    messagesStorage.p(e, true);
                                    if (sQLiteCursor3 != null) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    arrayList = null;
                                    xi7Var.getMessagesStorage().U1(j4, -j4, new ArrayList(), arrayList);
                                    return;
                                } catch (Throwable th6) {
                                    th = th6;
                                    sQLiteCursor = queryFinalized;
                                    sQLitePreparedStatement2 = null;
                                    if (sQLiteCursor != null) {
                                    }
                                    if (sQLitePreparedStatement2 != null) {
                                    }
                                    throw th;
                                }
                            }
                            ArrayList arrayList9222 = arrayList2;
                            SQLiteDatabase sQLiteDatabase2222 = messagesStorage.b;
                            Locale locale2222 = Locale.US;
                            sQLiteDatabase2222.executeFast("UPDATE chat_settings_v2 SET pinned = 0 WHERE uid = " + j4 + " AND pinned <= " + i6).stepThis().dispose();
                            messagesStorage.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j4 + " AND mid <= " + i6).stepThis().dispose();
                            sQLiteCursor3 = messagesStorage.b.queryFinalized("SELECT changes()", new Object[0]);
                            intValue = !sQLiteCursor3.next() ? sQLiteCursor3.intValue(0) : 0;
                            sQLiteCursor3.dispose();
                            if (intValue <= 0) {
                                SQLiteDatabase sQLiteDatabase4 = messagesStorage.b;
                                StringBuilder sb3 = new StringBuilder();
                                sb3.append("SELECT count FROM chat_pinned_count WHERE uid = ");
                                j2 = j;
                                sb3.append(j2);
                                sQLiteCursor3 = sQLiteDatabase4.queryFinalized(sb3.toString(), new Object[0]);
                                if (sQLiteCursor3.next()) {
                                    int intValue3 = sQLiteCursor3.intValue(0);
                                    SQLitePreparedStatement executeFast2 = messagesStorage.b.executeFast("UPDATE chat_pinned_count SET count = ? WHERE uid = ?");
                                    try {
                                        executeFast2.requery();
                                        executeFast2.bindInteger(1, Math.max(0, intValue3 - intValue));
                                        executeFast2.bindLong(2, j2);
                                        executeFast2.step();
                                        executeFast2.dispose();
                                    } catch (Exception e13) {
                                        e = e13;
                                        sQLitePreparedStatement = executeFast2;
                                        messagesStorage.p(e, true);
                                        if (sQLiteCursor3 != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        arrayList = null;
                                        xi7Var.getMessagesStorage().U1(j4, -j4, new ArrayList(), arrayList);
                                        return;
                                    } catch (Throwable th7) {
                                        th = th7;
                                        sQLiteCursor = sQLiteCursor3;
                                        sQLitePreparedStatement2 = executeFast2;
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement2 != null) {
                                        }
                                        throw th;
                                    }
                                }
                                sQLiteCursor3.dispose();
                            } else {
                                j2 = j;
                            }
                            messagesStorage.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                            messagesStorage.b.executeFast("DELETE FROM widget_state WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                            messagesStorage.b.executeFast("DELETE FROM widget_heights WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                            messagesStorage.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                            messagesStorage.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                            SQLiteDatabase sQLiteDatabase3222 = messagesStorage.b;
                            StringBuilder sb222 = new StringBuilder();
                            sb222.append("UPDATE media_counts_v2 SET old = 1 WHERE uid = ");
                            sb222.append(j2);
                            sQLiteDatabase3222.executeFast(sb222.toString()).stepThis().dispose();
                            messagesStorage.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j2).stepThis().dispose();
                            messagesStorage.o2(arrayList9222);
                            arrayList = arrayList9222;
                        } catch (Exception e14) {
                            e = e14;
                            sQLiteCursor3 = null;
                            sQLitePreparedStatement = null;
                            messagesStorage.p(e, true);
                            if (sQLiteCursor3 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            arrayList = null;
                            xi7Var.getMessagesStorage().U1(j4, -j4, new ArrayList(), arrayList);
                            return;
                        }
                    } catch (Exception e15) {
                        e = e15;
                        xi7Var = xi7Var2;
                    }
                    xi7Var.getMessagesStorage().U1(j4, -j4, new ArrayList(), arrayList);
                    return;
                } catch (Throwable th8) {
                    th = th8;
                    sQLiteCursor = null;
                }
                break;
            case 4:
                pa7 pa7Var = (pa7) obj;
                ArrayList arrayList11 = (ArrayList) wm8.d.remove(Long.valueOf(j3));
                if (wm8.e.remove(Long.valueOf(j3))) {
                    if (arrayList11 == null || arrayList11.isEmpty()) {
                        wm8.b(i6, pa7Var, null);
                        return;
                    }
                    int size = arrayList11.size();
                    while (i5 < size) {
                        Object obj2 = arrayList11.get(i5);
                        i5++;
                        wm8.b(i6, pa7Var, (Runnable) obj2);
                    }
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                ((kra) obj).I0(i6, j3);
                return;
            case 7:
                b();
                return;
            default:
                reb rebVar = (reb) obj;
                int max = Math.max(rebVar.f.get(j3, 0), i6);
                rebVar.f.put(j3, max);
                rebVar.k.i(max, j3);
                TL_stories.PeerStories x = rebVar.x(j3);
                if (x == null || i6 <= x.max_read_id) {
                    return;
                }
                x.max_read_id = i6;
                Collections.sort(rebVar.g, rebVar.J);
                dv7.f(rebVar.a).k(dv7.A5, new Object[0]);
                return;
        }
    }

    public /* synthetic */ id2(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = j;
    }

    public /* synthetic */ id2(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = i;
    }
}
