// default package

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class te7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ long c;
    public final /* synthetic */ long d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;

    public /* synthetic */ te7(int i, long j, long j2, int i2, vq2 vq2Var) {
        this.a = (byte) 1;
        this.b = i;
        this.c = j;
        this.d = j2;
        this.e = i2;
        this.f = vq2Var;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(3:171|172|174)|168|169) */
    /* JADX WARN: Can't wrap try/catch for region: R(3:(3:33|34|35)|30|31) */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x01f1, code lost:
    
        if (r13.intValue(2) != 0) goto L85;
     */
    /* JADX WARN: Code restructure failed: missing block: B:161:0x020c, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:162:0x020d, code lost:
    
        r5 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:0x016b, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x016c, code lost:
    
        r19 = r7;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x0435: MOVE (r17 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:1078), block:B:230:0x0435 */
    /* JADX WARN: Removed duplicated region for block: B:104:0x03f5  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x03fa  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x042b  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x0430  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x021c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x022c  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0286 A[Catch: all -> 0x03ec, Exception -> 0x03ee, TRY_ENTER, TryCatch #22 {Exception -> 0x03ee, all -> 0x03ec, blocks: (B:64:0x0286, B:66:0x03b3, B:68:0x03df, B:79:0x02b2, B:81:0x02b8), top: B:62:0x0284 }] */
    /* JADX WARN: Removed duplicated region for block: B:66:0x03b3 A[Catch: all -> 0x03ec, Exception -> 0x03ee, TRY_ENTER, TryCatch #22 {Exception -> 0x03ee, all -> 0x03ec, blocks: (B:64:0x0286, B:66:0x03b3, B:68:0x03df, B:79:0x02b2, B:81:0x02b8), top: B:62:0x0284 }] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x03e8  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0405 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:79:0x02b2 A[Catch: all -> 0x03ec, Exception -> 0x03ee, TryCatch #22 {Exception -> 0x03ee, all -> 0x03ec, blocks: (B:64:0x0286, B:66:0x03b3, B:68:0x03df, B:79:0x02b2, B:81:0x02b8), top: B:62:0x0284 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        SQLiteCursor sQLiteCursor2;
        boolean z;
        SQLiteCursor sQLiteCursor3;
        int i;
        boolean z2;
        ArrayList arrayList;
        ArrayList arrayList2;
        long j;
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z3;
        boolean isEmpty;
        long j2;
        long j3;
        HashSet hashSet;
        int i2;
        boolean z4;
        boolean z5;
        int i3;
        byte b = this.a;
        int i4 = this.e;
        long j4 = this.c;
        boolean z6 = false;
        z6 = false;
        z6 = false;
        z6 = false;
        int i5 = 1;
        Object obj = this.f;
        switch (b) {
            case 0:
                gj7 gj7Var = (gj7) obj;
                long j5 = this.c;
                int i6 = this.b;
                int i7 = this.e;
                xl7 messagesStorage = gj7Var.getMessagesStorage();
                messagesStorage.getClass();
                ArrayList arrayList3 = new ArrayList();
                SQLiteCursor sQLiteCursor4 = null;
                try {
                    try {
                        try {
                            hashSet = new HashSet();
                            SQLiteDatabase sQLiteDatabase = messagesStorage.b;
                            if (i6 != 0) {
                                try {
                                    Locale locale = Locale.US;
                                    try {
                                        sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT mid FROM messages_topics WHERE uid = " + j5 + " AND topic_id = " + i6 + " AND mid > 0 AND mid <= " + i7 + " UNION SELECT mid FROM media_topics WHERE uid = " + j5 + " AND topic_id = " + i6 + " AND mid > 0 AND mid <= " + i7, new Object[0]);
                                        while (sQLiteCursor2.next()) {
                                            try {
                                                hashSet.add(Integer.valueOf(sQLiteCursor2.intValue(0)));
                                            } catch (Exception e) {
                                                e = e;
                                                z = 1;
                                                messagesStorage.p(e, z);
                                                if (sQLiteCursor2 != null) {
                                                }
                                                sQLiteCursor3 = sQLiteCursor2;
                                                ArrayList arrayList4 = new ArrayList();
                                                i = 0;
                                                while (i < arrayList3.size()) {
                                                }
                                                z2 = z6;
                                                arrayList = arrayList3;
                                                arrayList2 = arrayList4;
                                                j = j5;
                                                if (i6 != 0) {
                                                }
                                                if (z2) {
                                                }
                                                if (sQLiteCursor3 != null) {
                                                }
                                                isEmpty = arrayList.isEmpty();
                                                j2 = this.d;
                                                if (isEmpty) {
                                                }
                                                messagesStorage.Y1(j, j2, arrayList, arrayList2);
                                                j3 = j2;
                                                arrayList = arrayList;
                                                j = j;
                                                nm.h3(new ag7(gj7Var, arrayList, j3, j, i7, i6));
                                                return;
                                            }
                                        }
                                        sQLiteCursor2.dispose();
                                        int a0 = messagesStorage.a0(j5);
                                        SQLiteDatabase sQLiteDatabase2 = messagesStorage.b;
                                        Locale locale2 = Locale.US;
                                        sQLiteCursor2 = sQLiteDatabase2.queryFinalized("SELECT mid, data FROM messages_v2 WHERE uid = " + j5 + " AND mid > 0 AND mid <= " + i7, new Object[0]);
                                        while (sQLiteCursor2.next()) {
                                            int intValue = sQLiteCursor2.intValue(z6 ? 1 : 0);
                                            if (!hashSet.contains(Integer.valueOf(intValue))) {
                                                NativeByteBuffer byteBufferValue = sQLiteCursor2.byteBufferValue(i5);
                                                if (byteBufferValue != null) {
                                                    i2 = i5;
                                                    try {
                                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z6), z6);
                                                        byteBufferValue.reuse();
                                                        if (TLdeserialize != null) {
                                                            TLdeserialize.dialog_id = j5;
                                                            long h2 = xa7.h2(messagesStorage.currentAccount, TLdeserialize, a0);
                                                            z4 = z6 ? 1 : 0;
                                                            if (h2 == i6) {
                                                                try {
                                                                    hashSet.add(Integer.valueOf(intValue));
                                                                } catch (Exception e2) {
                                                                    e = e2;
                                                                    z6 = z4;
                                                                    z = i2;
                                                                    messagesStorage.p(e, z);
                                                                    if (sQLiteCursor2 != null) {
                                                                    }
                                                                    sQLiteCursor3 = sQLiteCursor2;
                                                                    ArrayList arrayList42 = new ArrayList();
                                                                    i = 0;
                                                                    while (i < arrayList3.size()) {
                                                                    }
                                                                    z2 = z6;
                                                                    arrayList = arrayList3;
                                                                    arrayList2 = arrayList42;
                                                                    j = j5;
                                                                    if (i6 != 0) {
                                                                    }
                                                                    if (z2) {
                                                                    }
                                                                    if (sQLiteCursor3 != null) {
                                                                    }
                                                                    isEmpty = arrayList.isEmpty();
                                                                    j2 = this.d;
                                                                    if (isEmpty) {
                                                                    }
                                                                    messagesStorage.Y1(j, j2, arrayList, arrayList2);
                                                                    j3 = j2;
                                                                    arrayList = arrayList;
                                                                    j = j;
                                                                    nm.h3(new ag7(gj7Var, arrayList, j3, j, i7, i6));
                                                                    return;
                                                                }
                                                            }
                                                            z6 = z4;
                                                            i5 = i2;
                                                        }
                                                    } catch (Exception e3) {
                                                        e = e3;
                                                        z = i2;
                                                        messagesStorage.p(e, z);
                                                        if (sQLiteCursor2 != null) {
                                                        }
                                                        sQLiteCursor3 = sQLiteCursor2;
                                                        ArrayList arrayList422 = new ArrayList();
                                                        i = 0;
                                                        while (i < arrayList3.size()) {
                                                        }
                                                        z2 = z6;
                                                        arrayList = arrayList3;
                                                        arrayList2 = arrayList422;
                                                        j = j5;
                                                        if (i6 != 0) {
                                                        }
                                                        if (z2) {
                                                        }
                                                        if (sQLiteCursor3 != null) {
                                                        }
                                                        isEmpty = arrayList.isEmpty();
                                                        j2 = this.d;
                                                        if (isEmpty) {
                                                        }
                                                        messagesStorage.Y1(j, j2, arrayList, arrayList2);
                                                        j3 = j2;
                                                        arrayList = arrayList;
                                                        j = j;
                                                        nm.h3(new ag7(gj7Var, arrayList, j3, j, i7, i6));
                                                        return;
                                                    }
                                                } else {
                                                    i2 = i5;
                                                }
                                                z4 = z6 ? 1 : 0;
                                                z6 = z4;
                                                i5 = i2;
                                            }
                                        }
                                        i2 = i5;
                                        z4 = z6 ? 1 : 0;
                                        sQLiteCursor2.dispose();
                                        z6 = z4 ? 1 : 0;
                                    } catch (Exception e4) {
                                        e = e4;
                                        i2 = 1;
                                        z6 = false;
                                        sQLiteCursor2 = null;
                                        z = i2;
                                        messagesStorage.p(e, z);
                                        if (sQLiteCursor2 != null) {
                                            sQLiteCursor2.dispose();
                                        }
                                        sQLiteCursor3 = sQLiteCursor2;
                                        ArrayList arrayList4222 = new ArrayList();
                                        i = 0;
                                        while (i < arrayList3.size()) {
                                        }
                                        z2 = z6;
                                        arrayList = arrayList3;
                                        arrayList2 = arrayList4222;
                                        j = j5;
                                        if (i6 != 0) {
                                        }
                                        if (z2) {
                                        }
                                        if (sQLiteCursor3 != null) {
                                        }
                                        isEmpty = arrayList.isEmpty();
                                        j2 = this.d;
                                        if (isEmpty) {
                                        }
                                        messagesStorage.Y1(j, j2, arrayList, arrayList2);
                                        j3 = j2;
                                        arrayList = arrayList;
                                        j = j;
                                        nm.h3(new ag7(gj7Var, arrayList, j3, j, i7, i6));
                                        return;
                                    }
                                } catch (Exception e5) {
                                    e = e5;
                                    i2 = 1;
                                }
                            } else {
                                int i8 = 0;
                                sQLiteCursor2 = sQLiteDatabase.queryFinalized(String.format(Locale.US, "SELECT mid FROM messages_v2 WHERE uid = %1$d AND mid > 0 AND mid <= %2$d UNION SELECT mid FROM messages_topics WHERE uid = %1$d AND mid > 0 AND mid <= %2$d UNION SELECT mid FROM media_v4 WHERE uid = %1$d AND mid > 0 AND mid <= %2$d UNION SELECT mid FROM media_topics WHERE uid = %1$d AND mid > 0 AND mid <= %2$d UNION SELECT mid FROM chat_pinned_v2 WHERE uid = %1$d AND mid > 0 AND mid <= %2$d", Long.valueOf(j5), Integer.valueOf(i7)), new Object[0]);
                                while (sQLiteCursor2.next()) {
                                    try {
                                        hashSet.add(Integer.valueOf(sQLiteCursor2.intValue(i8)));
                                        i8 = 0;
                                    } catch (Exception e6) {
                                        e = e6;
                                        z = 1;
                                        z6 = false;
                                        messagesStorage.p(e, z);
                                        if (sQLiteCursor2 != null) {
                                        }
                                        sQLiteCursor3 = sQLiteCursor2;
                                        ArrayList arrayList42222 = new ArrayList();
                                        i = 0;
                                        while (i < arrayList3.size()) {
                                        }
                                        z2 = z6;
                                        arrayList = arrayList3;
                                        arrayList2 = arrayList42222;
                                        j = j5;
                                        if (i6 != 0) {
                                        }
                                        if (z2) {
                                        }
                                        if (sQLiteCursor3 != null) {
                                        }
                                        isEmpty = arrayList.isEmpty();
                                        j2 = this.d;
                                        if (isEmpty) {
                                        }
                                        messagesStorage.Y1(j, j2, arrayList, arrayList2);
                                        j3 = j2;
                                        arrayList = arrayList;
                                        j = j;
                                        nm.h3(new ag7(gj7Var, arrayList, j3, j, i7, i6));
                                        return;
                                    }
                                }
                                sQLiteCursor2.dispose();
                                sQLiteCursor2 = messagesStorage.b.queryFinalized("SELECT last_mid, unread_count, unread_count_i FROM dialogs WHERE did = " + j5, new Object[0]);
                                if (sQLiteCursor2.next()) {
                                    int intValue2 = sQLiteCursor2.intValue(0);
                                    if (intValue2 > 0 && intValue2 <= i7) {
                                        if (sQLiteCursor2.intValue(1) == 0) {
                                            break;
                                        }
                                        z5 = true;
                                        z6 = z5;
                                    }
                                    z5 = false;
                                    z6 = z5;
                                } else {
                                    z6 = false;
                                }
                                try {
                                    sQLiteCursor2.dispose();
                                } catch (Exception e7) {
                                    e = e7;
                                    z = 1;
                                    messagesStorage.p(e, z);
                                    if (sQLiteCursor2 != null) {
                                    }
                                    sQLiteCursor3 = sQLiteCursor2;
                                    ArrayList arrayList422222 = new ArrayList();
                                    i = 0;
                                    while (i < arrayList3.size()) {
                                    }
                                    z2 = z6;
                                    arrayList = arrayList3;
                                    arrayList2 = arrayList422222;
                                    j = j5;
                                    if (i6 != 0) {
                                    }
                                    if (z2) {
                                    }
                                    if (sQLiteCursor3 != null) {
                                    }
                                    isEmpty = arrayList.isEmpty();
                                    j2 = this.d;
                                    if (isEmpty) {
                                    }
                                    messagesStorage.Y1(j, j2, arrayList, arrayList2);
                                    j3 = j2;
                                    arrayList = arrayList;
                                    j = j;
                                    nm.h3(new ag7(gj7Var, arrayList, j3, j, i7, i6));
                                    return;
                                }
                            }
                        } catch (Exception e8) {
                            e = e8;
                            sQLiteCursor2 = null;
                            break;
                        }
                        try {
                            arrayList3.addAll(hashSet);
                            Collections.sort(arrayList3);
                            sQLiteCursor3 = null;
                        } catch (Exception e9) {
                            e = e9;
                            sQLiteCursor2 = null;
                            z = 1;
                            messagesStorage.p(e, z);
                            if (sQLiteCursor2 != null) {
                            }
                            sQLiteCursor3 = sQLiteCursor2;
                            ArrayList arrayList4222222 = new ArrayList();
                            i = 0;
                            while (i < arrayList3.size()) {
                            }
                            z2 = z6;
                            arrayList = arrayList3;
                            arrayList2 = arrayList4222222;
                            j = j5;
                            if (i6 != 0) {
                            }
                            if (z2) {
                            }
                            if (sQLiteCursor3 != null) {
                            }
                            isEmpty = arrayList.isEmpty();
                            j2 = this.d;
                            if (isEmpty) {
                            }
                            messagesStorage.Y1(j, j2, arrayList, arrayList2);
                            j3 = j2;
                            arrayList = arrayList;
                            j = j;
                            nm.h3(new ag7(gj7Var, arrayList, j3, j, i7, i6));
                            return;
                        }
                        ArrayList arrayList42222222 = new ArrayList();
                        i = 0;
                        while (i < arrayList3.size()) {
                            int i9 = i + 2000;
                            long j6 = j5;
                            ArrayList arrayList5 = arrayList3;
                            ArrayList arrayList6 = arrayList42222222;
                            boolean z7 = z6;
                            ArrayList U0 = messagesStorage.U0(0, 0, j6, new ArrayList(arrayList3.subList(i, Math.min(arrayList3.size(), i9))), true);
                            if (U0 != null) {
                                for (int i10 = 0; i10 < U0.size(); i10++) {
                                    if (!arrayList6.contains(U0.get(i10))) {
                                        arrayList6.add((Long) U0.get(i10));
                                    }
                                }
                            }
                            arrayList42222222 = arrayList6;
                            i = i9;
                            j5 = j6;
                            arrayList3 = arrayList5;
                            z6 = z7 ? 1 : 0;
                        }
                        z2 = z6;
                        arrayList = arrayList3;
                        arrayList2 = arrayList42222222;
                        j = j5;
                        try {
                            if (i6 != 0) {
                                SQLiteDatabase sQLiteDatabase3 = messagesStorage.b;
                                Locale locale3 = Locale.US;
                                sQLiteDatabase3.executeFast("DELETE FROM media_topics WHERE uid = " + j + " AND topic_id = " + i6 + " AND mid > 0 AND mid <= " + i7).stepThis().dispose();
                            } else if (!arrayList.isEmpty()) {
                                SQLiteDatabase sQLiteDatabase4 = messagesStorage.b;
                                Locale locale4 = Locale.US;
                                sQLiteDatabase4.executeFast("DELETE FROM media_v4 WHERE uid = " + j + " AND mid > 0 AND mid <= " + i7).stepThis().dispose();
                                messagesStorage.b.executeFast("DELETE FROM media_topics WHERE uid = " + j + " AND mid > 0 AND mid <= " + i7).stepThis().dispose();
                                messagesStorage.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j + " AND mid > 0 AND mid <= " + i7).stepThis().dispose();
                                SQLiteCursor queryFinalized = messagesStorage.b.queryFinalized("SELECT changes()", new Object[0]);
                                try {
                                    int intValue3 = queryFinalized.next() ? queryFinalized.intValue(0) : 0;
                                    queryFinalized.dispose();
                                    if (intValue3 > 0) {
                                        try {
                                            queryFinalized = messagesStorage.b.queryFinalized("SELECT count FROM chat_pinned_count WHERE uid = " + j, new Object[0]);
                                            if (queryFinalized.next()) {
                                                int intValue4 = queryFinalized.intValue(0);
                                                sQLitePreparedStatement = messagesStorage.b.executeFast("UPDATE chat_pinned_count SET count = ? WHERE uid = ?");
                                                try {
                                                    sQLitePreparedStatement.bindInteger(1, Math.max(0, intValue4 - intValue3));
                                                    sQLitePreparedStatement.bindLong(2, j);
                                                    sQLitePreparedStatement.step();
                                                    sQLitePreparedStatement.dispose();
                                                } catch (Exception e10) {
                                                    e = e10;
                                                    sQLiteCursor4 = queryFinalized;
                                                    z3 = true;
                                                    try {
                                                        messagesStorage.p(e, z3);
                                                        if (sQLiteCursor4 != null) {
                                                            sQLiteCursor4.dispose();
                                                        }
                                                        if (sQLitePreparedStatement != null) {
                                                            sQLitePreparedStatement.dispose();
                                                        }
                                                        isEmpty = arrayList.isEmpty();
                                                        j2 = this.d;
                                                        if (isEmpty) {
                                                        }
                                                        messagesStorage.Y1(j, j2, arrayList, arrayList2);
                                                        j3 = j2;
                                                        arrayList = arrayList;
                                                        j = j;
                                                        nm.h3(new ag7(gj7Var, arrayList, j3, j, i7, i6));
                                                        return;
                                                    } catch (Throwable th) {
                                                        th = th;
                                                        if (sQLiteCursor4 != null) {
                                                            sQLiteCursor4.dispose();
                                                        }
                                                        if (sQLitePreparedStatement != null) {
                                                            sQLitePreparedStatement.dispose();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Throwable th2) {
                                                    th = th2;
                                                    sQLiteCursor4 = queryFinalized;
                                                    if (sQLiteCursor4 != null) {
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                    }
                                                    throw th;
                                                }
                                            }
                                            queryFinalized.dispose();
                                        } catch (Exception e11) {
                                            e = e11;
                                            sQLitePreparedStatement = null;
                                        } catch (Throwable th3) {
                                            th = th3;
                                            sQLitePreparedStatement = null;
                                            if (sQLiteCursor4 != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    sQLiteCursor3 = null;
                                } catch (Exception e12) {
                                    e = e12;
                                    sQLitePreparedStatement = null;
                                    z3 = true;
                                    sQLiteCursor4 = queryFinalized;
                                    messagesStorage.p(e, z3);
                                    if (sQLiteCursor4 != null) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    isEmpty = arrayList.isEmpty();
                                    j2 = this.d;
                                    if (isEmpty) {
                                    }
                                    messagesStorage.Y1(j, j2, arrayList, arrayList2);
                                    j3 = j2;
                                    arrayList = arrayList;
                                    j = j;
                                    nm.h3(new ag7(gj7Var, arrayList, j3, j, i7, i6));
                                    return;
                                } catch (Throwable th4) {
                                    th = th4;
                                    sQLitePreparedStatement = null;
                                }
                            }
                            if (z2) {
                                messagesStorage.b.executeFast("UPDATE dialogs SET unread_count = 0, unread_count_i = 0 WHERE did = " + j).stepThis().dispose();
                                messagesStorage.y1(false);
                                if (!arrayList2.contains(Long.valueOf(j))) {
                                    arrayList2.add(Long.valueOf(j));
                                }
                            }
                            if (sQLiteCursor3 != null) {
                                sQLiteCursor3.dispose();
                            }
                        } catch (Exception e13) {
                            e = e13;
                            sQLitePreparedStatement = null;
                            sQLiteCursor4 = sQLiteCursor3;
                        } catch (Throwable th5) {
                            th = th5;
                            sQLitePreparedStatement = null;
                            sQLiteCursor4 = sQLiteCursor3;
                        }
                        isEmpty = arrayList.isEmpty();
                        j2 = this.d;
                        if (isEmpty || z2) {
                            messagesStorage.Y1(j, j2, arrayList, arrayList2);
                            j3 = j2;
                            arrayList = arrayList;
                            j = j;
                        } else {
                            j3 = j2;
                        }
                        nm.h3(new ag7(gj7Var, arrayList, j3, j, i7, i6));
                        return;
                    } catch (Throwable th6) {
                        th = th6;
                        if (sQLiteCursor4 != null) {
                            sQLiteCursor4.dispose();
                        }
                        throw th;
                    }
                } catch (Throwable th7) {
                    th = th7;
                    sQLiteCursor4 = sQLiteCursor;
                }
            case 1:
                k95.a(this.b, this.c, this.d, i4 + 1, (vq2) obj);
                return;
            case 2:
                sy6 sy6Var = (sy6) obj;
                long j7 = this.d;
                int i11 = this.b;
                try {
                    SQLitePreparedStatement executeFast = j4 != 0 ? sy6Var.getMessagesStorage().b.executeFast("REPLACE INTO media_counts_topics VALUES(?, ?, ?, ?, ?)") : sy6Var.getMessagesStorage().b.executeFast("REPLACE INTO media_counts_v2 VALUES(?, ?, ?, ?)");
                    executeFast.requery();
                    executeFast.bindLong(1, j7);
                    if (j4 != 0) {
                        executeFast.bindLong(2, j4);
                        i3 = 3;
                    } else {
                        i3 = 2;
                    }
                    executeFast.bindInteger(i3, i11);
                    executeFast.bindInteger(i3 + 1, i4);
                    executeFast.bindInteger(i3 + 2, 0);
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (Exception e14) {
                    tg4.g(e14, true);
                    return;
                }
            default:
                ((xl7) obj).l2(this.b, this.e, -j4, this.d);
                return;
        }
    }

    public /* synthetic */ te7(ph0 ph0Var, long j, long j2, int i, int i2, byte b) {
        this.a = b;
        this.f = ph0Var;
        this.c = j;
        this.d = j2;
        this.b = i;
        this.e = i2;
    }
}
