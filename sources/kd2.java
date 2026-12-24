// default package

import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class kd2 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kd2(int i, long j, fc7 fc7Var) {
        this.a = (byte) 3;
        this.c = j;
        this.b = i;
        this.d = fc7Var;
    }

    private final void a() {
        k5 k5Var = (k5) this.d;
        pia B = pia.B(k5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.c);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        bia biaVar = (bia) arrayList.get(0);
        fc7 fc7Var = (fc7) o40.h(1, biaVar.x);
        biaVar.G = fc7Var.i1();
        fc7Var.k.params.put("final", "1");
        TLRPC.TL_messages_messages tL_messages_messages = new TLRPC.TL_messages_messages();
        tL_messages_messages.messages.add(fc7Var.k);
        if (!biaVar.I && !biaVar.J) {
            en7.a0(k5Var.a).l1(-2, 0, this.b != 0 ? 1 : 0, biaVar.a, 0L, tL_messages_messages, false);
        }
        B.s0(biaVar, true);
    }

    private final void b() {
        Long l = (Long) this.d;
        e T = LaunchActivity.T();
        if (T != null) {
            zv1 fa = zv1.fa(l.longValue());
            T.presentFragment(fa);
            TLRPC.Chat M0 = pk7.u1(this.b).M0(Long.valueOf(-l.longValue()));
            if (M0 != null) {
                bm.h3(new u76(fa, this.c, M0, (byte) 1), 250L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x0448  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x02c2 A[Catch: all -> 0x040c, Exception -> 0x040f, TryCatch #1 {Exception -> 0x040f, blocks: (B:114:0x02bc, B:116:0x02c2, B:117:0x02c8, B:120:0x02e7, B:122:0x02ed, B:127:0x0313), top: B:113:0x02bc }] */
    /* JADX WARN: Removed duplicated region for block: B:119:0x02cd A[Catch: Exception -> 0x0413, all -> 0x041f, TRY_ENTER, TRY_LEAVE, TryCatch #9 {Exception -> 0x0413, blocks: (B:74:0x01ba, B:75:0x01d2, B:77:0x01d8, B:82:0x0211, B:112:0x0265, B:119:0x02cd, B:129:0x0316), top: B:73:0x01ba }] */
    /* JADX WARN: Removed duplicated region for block: B:132:0x02c7  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x015c A[Catch: Exception -> 0x0197, all -> 0x01aa, TRY_LEAVE, TryCatch #6 {Exception -> 0x0197, blocks: (B:59:0x0156, B:61:0x015c), top: B:58:0x0156 }] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d8 A[Catch: Exception -> 0x0413, all -> 0x041f, TRY_LEAVE, TryCatch #9 {Exception -> 0x0413, blocks: (B:74:0x01ba, B:75:0x01d2, B:77:0x01d8, B:82:0x0211, B:112:0x0265, B:119:0x02cd, B:129:0x0316), top: B:73:0x01ba }] */
    /* JADX WARN: Removed duplicated region for block: B:92:0x042a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x042f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        pk7 pk7Var;
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z;
        SQLitePreparedStatement sQLitePreparedStatement2;
        ArrayList arrayList;
        SQLiteCursor sQLiteCursor2;
        ArrayList arrayList2;
        boolean z2;
        ArrayList arrayList3;
        ArrayList arrayList4;
        int i;
        int intValue;
        int i2;
        int i3;
        boolean z3;
        int i4;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        long j = this.c;
        int i5 = 0;
        int i6 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                vj2 vj2Var = ((yd2) obj).oc;
                if (vj2Var != null) {
                    if (i6 > 0) {
                        i6 = ((SparseIntArray) vj2Var.c).get(i6, 0);
                    }
                    if (i6 != 0) {
                        ((vx9) vj2Var.b).h0(this.c, 0L, i6);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                try {
                    SQLitePreparedStatement executeFast = ((qk6) obj).getMessagesStorage().b.executeFast("UPDATE sharing_locations SET proximity = ? WHERE uid = ?");
                    executeFast.requery();
                    executeFast.bindInteger(1, i6);
                    executeFast.bindLong(2, j);
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 2:
                pk7 pk7Var2 = (pk7) obj;
                long j2 = this.c;
                en7 messagesStorage = pk7Var2.getMessagesStorage();
                messagesStorage.getClass();
                try {
                    try {
                        ArrayList arrayList5 = new ArrayList();
                        kp6 kp6Var = new kp6();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        ArrayList arrayList8 = new ArrayList();
                        long e2 = messagesStorage.getUserConfig().e();
                        SQLiteDatabase sQLiteDatabase = messagesStorage.b;
                        Locale locale = Locale.US;
                        long j3 = -j2;
                        int i7 = 1;
                        SQLiteCursor sQLiteCursor3 = sQLiteDatabase.queryFinalized("SELECT uid, data, read_state, out, mention FROM messages_v2 WHERE uid = " + j3 + " AND mid <= " + i6, new Object[0]);
                        while (sQLiteCursor3.next()) {
                            try {
                                try {
                                    arrayList2 = arrayList5;
                                } catch (Exception e3) {
                                    e = e3;
                                    sQLiteCursor2 = sQLiteCursor3;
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
                                                        Integer[] numArr = (Integer[]) kp6Var.f(longValue);
                                                        if (numArr == null) {
                                                            pk7Var = pk7Var2;
                                                            try {
                                                                numArr = new Integer[2];
                                                                numArr[i4] = 0;
                                                                numArr[i7] = 0;
                                                                kp6Var.k(longValue, numArr);
                                                            } catch (Exception e4) {
                                                                e = e4;
                                                                sQLiteCursor2 = sQLiteCursor3;
                                                                arrayList3 = arrayList8;
                                                                arrayList4 = arrayList7;
                                                                z3 = i7;
                                                                try {
                                                                    messagesStorage.p(e, z3);
                                                                    z2 = z3;
                                                                    sQLiteCursor2.dispose();
                                                                    messagesStorage.E(arrayList3, z2);
                                                                    bm.g3(new w51(messagesStorage, arrayList4, (byte) 5));
                                                                    messagesStorage.getFileLoader().getClass();
                                                                    uf4.r(0, arrayList6);
                                                                    i = 0;
                                                                    while (i < kp6Var.m()) {
                                                                    }
                                                                    ArrayList arrayList9 = arrayList2;
                                                                    SQLiteDatabase sQLiteDatabase2 = messagesStorage.b;
                                                                    Locale locale2 = Locale.US;
                                                                    sQLiteDatabase2.executeFast("UPDATE chat_settings_v2 SET pinned = 0 WHERE uid = " + j2 + " AND pinned <= " + i6).stepThis().dispose();
                                                                    messagesStorage.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                                                    sQLiteCursor3 = messagesStorage.b.queryFinalized("SELECT changes()", new Object[0]);
                                                                    try {
                                                                        if (!sQLiteCursor3.next()) {
                                                                        }
                                                                        sQLiteCursor3.dispose();
                                                                        if (intValue > 0) {
                                                                        }
                                                                        messagesStorage.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                                                                        messagesStorage.b.executeFast("DELETE FROM widget_state WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                                                                        messagesStorage.b.executeFast("DELETE FROM widget_heights WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                                                                        messagesStorage.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                                                                        messagesStorage.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                                                                        SQLiteDatabase sQLiteDatabase3 = messagesStorage.b;
                                                                        StringBuilder sb = new StringBuilder();
                                                                        sb.append("UPDATE media_counts_v2 SET old = 1 WHERE uid = ");
                                                                        sb.append(j3);
                                                                        sQLiteDatabase3.executeFast(sb.toString()).stepThis().dispose();
                                                                        messagesStorage.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j3).stepThis().dispose();
                                                                        messagesStorage.r2(arrayList9);
                                                                        arrayList = arrayList9;
                                                                    } catch (Exception e5) {
                                                                        e = e5;
                                                                        z = true;
                                                                        sQLitePreparedStatement2 = null;
                                                                        messagesStorage.p(e, z);
                                                                        if (sQLiteCursor3 != null) {
                                                                        }
                                                                        if (sQLitePreparedStatement2 != null) {
                                                                        }
                                                                        arrayList = null;
                                                                        pk7Var.getMessagesStorage().W1(j2, -j2, new ArrayList(), arrayList);
                                                                        return;
                                                                    }
                                                                } catch (Exception e6) {
                                                                    e = e6;
                                                                    sQLiteCursor3 = sQLiteCursor2;
                                                                    z = true;
                                                                    sQLitePreparedStatement2 = null;
                                                                    messagesStorage.p(e, z);
                                                                    if (sQLiteCursor3 != null) {
                                                                    }
                                                                    if (sQLitePreparedStatement2 != null) {
                                                                    }
                                                                    arrayList = null;
                                                                    pk7Var.getMessagesStorage().W1(j2, -j2, new ArrayList(), arrayList);
                                                                    return;
                                                                }
                                                                pk7Var.getMessagesStorage().W1(j2, -j2, new ArrayList(), arrayList);
                                                                return;
                                                            }
                                                        } else {
                                                            pk7Var = pk7Var2;
                                                        }
                                                        if (intValue2 < 2) {
                                                            numArr[i7] = Integer.valueOf(numArr[i7].intValue() + 1);
                                                        }
                                                        if (intValue2 == 0 || intValue2 == 2) {
                                                            numArr[i4] = Integer.valueOf(numArr[i4].intValue() + 1);
                                                        }
                                                        byteBufferValue = sQLiteCursor3.byteBufferValue(i7);
                                                        if (byteBufferValue == null) {
                                                            boolean z4 = i4;
                                                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z4), z4);
                                                            sQLiteCursor2 = sQLiteCursor3;
                                                            try {
                                                                try {
                                                                    TLdeserialize.readAttachPath(byteBufferValue, messagesStorage.getUserConfig().n);
                                                                    byteBufferValue.reuse();
                                                                    messagesStorage.a(TLdeserialize, arrayList6, arrayList8, arrayList7, false);
                                                                } catch (Exception e7) {
                                                                    e = e7;
                                                                    arrayList3 = arrayList8;
                                                                    arrayList4 = arrayList7;
                                                                    z3 = 1;
                                                                    messagesStorage.p(e, z3);
                                                                    z2 = z3;
                                                                    sQLiteCursor2.dispose();
                                                                    messagesStorage.E(arrayList3, z2);
                                                                    bm.g3(new w51(messagesStorage, arrayList4, (byte) 5));
                                                                    messagesStorage.getFileLoader().getClass();
                                                                    uf4.r(0, arrayList6);
                                                                    i = 0;
                                                                    while (i < kp6Var.m()) {
                                                                    }
                                                                    ArrayList arrayList92 = arrayList2;
                                                                    SQLiteDatabase sQLiteDatabase22 = messagesStorage.b;
                                                                    Locale locale22 = Locale.US;
                                                                    sQLiteDatabase22.executeFast("UPDATE chat_settings_v2 SET pinned = 0 WHERE uid = " + j2 + " AND pinned <= " + i6).stepThis().dispose();
                                                                    messagesStorage.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                                                    sQLiteCursor3 = messagesStorage.b.queryFinalized("SELECT changes()", new Object[0]);
                                                                    if (!sQLiteCursor3.next()) {
                                                                    }
                                                                    sQLiteCursor3.dispose();
                                                                    if (intValue > 0) {
                                                                    }
                                                                    messagesStorage.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                                                                    messagesStorage.b.executeFast("DELETE FROM widget_state WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                                                                    messagesStorage.b.executeFast("DELETE FROM widget_heights WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                                                                    messagesStorage.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                                                                    messagesStorage.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                                                                    SQLiteDatabase sQLiteDatabase32 = messagesStorage.b;
                                                                    StringBuilder sb2 = new StringBuilder();
                                                                    sb2.append("UPDATE media_counts_v2 SET old = 1 WHERE uid = ");
                                                                    sb2.append(j3);
                                                                    sQLiteDatabase32.executeFast(sb2.toString()).stepThis().dispose();
                                                                    messagesStorage.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j3).stepThis().dispose();
                                                                    messagesStorage.r2(arrayList92);
                                                                    arrayList = arrayList92;
                                                                    pk7Var.getMessagesStorage().W1(j2, -j2, new ArrayList(), arrayList);
                                                                    return;
                                                                }
                                                            } catch (Throwable th) {
                                                                th = th;
                                                                sQLiteCursor = sQLiteCursor2;
                                                                sQLitePreparedStatement = null;
                                                                if (sQLiteCursor != null) {
                                                                }
                                                                if (sQLitePreparedStatement != null) {
                                                                }
                                                                throw th;
                                                            }
                                                        } else {
                                                            sQLiteCursor2 = sQLiteCursor3;
                                                        }
                                                        arrayList5 = arrayList2;
                                                        arrayList7 = arrayList7;
                                                        arrayList8 = arrayList8;
                                                        sQLiteCursor3 = sQLiteCursor2;
                                                        pk7Var2 = pk7Var;
                                                        i5 = 0;
                                                        i7 = 1;
                                                    }
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    pk7Var = pk7Var2;
                                                }
                                            } catch (Throwable th2) {
                                                th = th2;
                                                sQLiteCursor = sQLiteCursor3;
                                                sQLitePreparedStatement = null;
                                                if (sQLiteCursor != null) {
                                                }
                                                if (sQLitePreparedStatement != null) {
                                                }
                                                throw th;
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
                                        pk7Var2 = pk7Var;
                                        i5 = 0;
                                        i7 = 1;
                                    } catch (Exception e9) {
                                        e = e9;
                                        sQLiteCursor2 = sQLiteCursor3;
                                    }
                                    pk7Var = pk7Var2;
                                } catch (Exception e10) {
                                    e = e10;
                                    sQLiteCursor2 = sQLiteCursor3;
                                    pk7Var = pk7Var2;
                                    arrayList3 = arrayList8;
                                    arrayList4 = arrayList7;
                                    z3 = 1;
                                    messagesStorage.p(e, z3);
                                    z2 = z3;
                                    sQLiteCursor2.dispose();
                                    messagesStorage.E(arrayList3, z2);
                                    bm.g3(new w51(messagesStorage, arrayList4, (byte) 5));
                                    messagesStorage.getFileLoader().getClass();
                                    uf4.r(0, arrayList6);
                                    i = 0;
                                    while (i < kp6Var.m()) {
                                    }
                                    ArrayList arrayList922 = arrayList2;
                                    SQLiteDatabase sQLiteDatabase222 = messagesStorage.b;
                                    Locale locale222 = Locale.US;
                                    sQLiteDatabase222.executeFast("UPDATE chat_settings_v2 SET pinned = 0 WHERE uid = " + j2 + " AND pinned <= " + i6).stepThis().dispose();
                                    messagesStorage.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                                    sQLiteCursor3 = messagesStorage.b.queryFinalized("SELECT changes()", new Object[0]);
                                    if (!sQLiteCursor3.next()) {
                                    }
                                    sQLiteCursor3.dispose();
                                    if (intValue > 0) {
                                    }
                                    messagesStorage.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                                    messagesStorage.b.executeFast("DELETE FROM widget_state WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                                    messagesStorage.b.executeFast("DELETE FROM widget_heights WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                                    messagesStorage.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                                    messagesStorage.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                                    SQLiteDatabase sQLiteDatabase322 = messagesStorage.b;
                                    StringBuilder sb22 = new StringBuilder();
                                    sb22.append("UPDATE media_counts_v2 SET old = 1 WHERE uid = ");
                                    sb22.append(j3);
                                    sQLiteDatabase322.executeFast(sb22.toString()).stepThis().dispose();
                                    messagesStorage.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j3).stepThis().dispose();
                                    messagesStorage.r2(arrayList922);
                                    arrayList = arrayList922;
                                    pk7Var.getMessagesStorage().W1(j2, -j2, new ArrayList(), arrayList);
                                    return;
                                }
                            } catch (Throwable th3) {
                                th = th3;
                                sQLiteCursor2 = sQLiteCursor3;
                                sQLiteCursor = sQLiteCursor2;
                                sQLitePreparedStatement = null;
                                if (sQLiteCursor != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                throw th;
                            }
                        }
                        sQLiteCursor2 = sQLiteCursor3;
                        arrayList2 = arrayList5;
                        pk7Var = pk7Var2;
                        arrayList3 = arrayList8;
                        arrayList4 = arrayList7;
                        z2 = true;
                        sQLiteCursor2.dispose();
                        try {
                            messagesStorage.E(arrayList3, z2);
                            bm.g3(new w51(messagesStorage, arrayList4, (byte) 5));
                            messagesStorage.getFileLoader().getClass();
                            uf4.r(0, arrayList6);
                            i = 0;
                            while (i < kp6Var.m()) {
                                long j4 = kp6Var.j(i);
                                Integer[] numArr2 = (Integer[]) kp6Var.n(i);
                                sQLiteCursor2 = messagesStorage.b.queryFinalized("SELECT unread_count, unread_count_i FROM dialogs WHERE did = " + j4, new Object[0]);
                                if (sQLiteCursor2.next()) {
                                    i2 = sQLiteCursor2.intValue(0);
                                    i3 = sQLiteCursor2.intValue(1);
                                } else {
                                    i2 = 0;
                                    i3 = 0;
                                }
                                sQLiteCursor2.dispose();
                                ArrayList arrayList10 = arrayList2;
                                arrayList10.add(Long.valueOf(j4));
                                int i8 = i;
                                sQLitePreparedStatement2 = messagesStorage.b.executeFast("UPDATE dialogs SET unread_count = ?, unread_count_i = ? WHERE did = ?");
                                try {
                                    sQLitePreparedStatement2.requery();
                                    sQLitePreparedStatement2.bindInteger(1, Math.max(0, i2 - numArr2[0].intValue()));
                                    sQLitePreparedStatement2.bindInteger(2, Math.max(0, i3 - numArr2[1].intValue()));
                                    sQLitePreparedStatement2.bindLong(3, j4);
                                    sQLitePreparedStatement2.step();
                                    sQLitePreparedStatement2.dispose();
                                    i = i8 + 1;
                                    arrayList2 = arrayList10;
                                } catch (Exception e11) {
                                    e = e11;
                                    sQLiteCursor3 = null;
                                    z = true;
                                    messagesStorage.p(e, z);
                                    if (sQLiteCursor3 != null) {
                                    }
                                    if (sQLitePreparedStatement2 != null) {
                                    }
                                    arrayList = null;
                                    pk7Var.getMessagesStorage().W1(j2, -j2, new ArrayList(), arrayList);
                                    return;
                                } catch (Throwable th4) {
                                    th = th4;
                                    sQLitePreparedStatement = sQLitePreparedStatement2;
                                    sQLiteCursor = null;
                                    if (sQLiteCursor != null) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    throw th;
                                }
                            }
                            ArrayList arrayList9222 = arrayList2;
                            SQLiteDatabase sQLiteDatabase2222 = messagesStorage.b;
                            Locale locale2222 = Locale.US;
                            sQLiteDatabase2222.executeFast("UPDATE chat_settings_v2 SET pinned = 0 WHERE uid = " + j2 + " AND pinned <= " + i6).stepThis().dispose();
                            messagesStorage.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j2 + " AND mid <= " + i6).stepThis().dispose();
                            sQLiteCursor3 = messagesStorage.b.queryFinalized("SELECT changes()", new Object[0]);
                            intValue = !sQLiteCursor3.next() ? sQLiteCursor3.intValue(0) : 0;
                            sQLiteCursor3.dispose();
                            if (intValue > 0) {
                                sQLiteCursor3 = messagesStorage.b.queryFinalized("SELECT count FROM chat_pinned_count WHERE uid = " + j3, new Object[0]);
                                if (sQLiteCursor3.next()) {
                                    int intValue3 = sQLiteCursor3.intValue(0);
                                    sQLitePreparedStatement2 = messagesStorage.b.executeFast("UPDATE chat_pinned_count SET count = ? WHERE uid = ?");
                                    try {
                                        try {
                                            sQLitePreparedStatement2.requery();
                                            sQLitePreparedStatement2.bindInteger(1, Math.max(0, intValue3 - intValue));
                                            sQLitePreparedStatement2.bindLong(2, j3);
                                            sQLitePreparedStatement2.step();
                                            sQLitePreparedStatement2.dispose();
                                        } catch (Exception e12) {
                                            e = e12;
                                            z = true;
                                            messagesStorage.p(e, z);
                                            if (sQLiteCursor3 != null) {
                                                sQLiteCursor3.dispose();
                                            }
                                            if (sQLitePreparedStatement2 != null) {
                                                sQLitePreparedStatement2.dispose();
                                            }
                                            arrayList = null;
                                            pk7Var.getMessagesStorage().W1(j2, -j2, new ArrayList(), arrayList);
                                            return;
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        sQLiteCursor = sQLiteCursor3;
                                        sQLitePreparedStatement = sQLitePreparedStatement2;
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        if (sQLitePreparedStatement != null) {
                                            sQLitePreparedStatement.dispose();
                                        }
                                        throw th;
                                    }
                                }
                                sQLiteCursor3.dispose();
                            }
                            messagesStorage.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                            messagesStorage.b.executeFast("DELETE FROM widget_state WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                            messagesStorage.b.executeFast("DELETE FROM widget_heights WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                            messagesStorage.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                            messagesStorage.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j3 + " AND mid <= " + i6).stepThis().dispose();
                            SQLiteDatabase sQLiteDatabase3222 = messagesStorage.b;
                            StringBuilder sb222 = new StringBuilder();
                            sb222.append("UPDATE media_counts_v2 SET old = 1 WHERE uid = ");
                            sb222.append(j3);
                            sQLiteDatabase3222.executeFast(sb222.toString()).stepThis().dispose();
                            messagesStorage.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j3).stepThis().dispose();
                            messagesStorage.r2(arrayList9222);
                            arrayList = arrayList9222;
                        } catch (Exception e13) {
                            e = e13;
                            sQLiteCursor3 = null;
                            z = true;
                            sQLitePreparedStatement2 = null;
                            messagesStorage.p(e, z);
                            if (sQLiteCursor3 != null) {
                            }
                            if (sQLitePreparedStatement2 != null) {
                            }
                            arrayList = null;
                            pk7Var.getMessagesStorage().W1(j2, -j2, new ArrayList(), arrayList);
                            return;
                        }
                    } catch (Exception e14) {
                        e = e14;
                        pk7Var = pk7Var2;
                    }
                    pk7Var.getMessagesStorage().W1(j2, -j2, new ArrayList(), arrayList);
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = null;
                }
                break;
            case 3:
                fc7 fc7Var = (fc7) obj;
                ArrayList arrayList11 = (ArrayList) ip8.d.remove(Long.valueOf(j));
                if (ip8.e.remove(Long.valueOf(j))) {
                    if (arrayList11 == null || arrayList11.isEmpty()) {
                        ip8.b(i6, fc7Var, null);
                        return;
                    }
                    int size = arrayList11.size();
                    while (i5 < size) {
                        Object obj2 = arrayList11.get(i5);
                        i5++;
                        ip8.b(i6, fc7Var, (Runnable) obj2);
                    }
                    return;
                }
                return;
            case 4:
                a();
                return;
            case 5:
                ((kua) obj).K0(i6, j);
                return;
            case 6:
                b();
                return;
            default:
                yhb yhbVar = (yhb) obj;
                int max = Math.max(yhbVar.f.get(j, 0), i6);
                yhbVar.f.put(j, max);
                yhbVar.k.i(max, j);
                TL_stories.PeerStories x = yhbVar.x(j);
                if (x == null || i6 <= x.max_read_id) {
                    return;
                }
                x.max_read_id = i6;
                Collections.sort(yhbVar.g, yhbVar.J);
                xw7.f(yhbVar.a).k(xw7.D5, new Object[0]);
                return;
        }
    }

    public /* synthetic */ kd2(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.b = i;
        this.c = j;
    }

    public /* synthetic */ kd2(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.c = j;
        this.b = i;
    }
}
