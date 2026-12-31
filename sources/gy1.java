// default package

import android.content.Context;
import android.util.SparseIntArray;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Dictation.DictationAsr;
import org.telegram.ui.LaunchActivity;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class gy1 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ int c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gy1(int i, long j, z77 z77Var) {
        this.a = (byte) 4;
        this.b = j;
        this.c = i;
        this.d = z77Var;
    }

    private final void a() {
        z77 z77Var = (z77) this.d;
        HashMap hashMap = ek8.d;
        long j = this.b;
        ArrayList arrayList = (ArrayList) hashMap.remove(Long.valueOf(j));
        if (ek8.e.remove(Long.valueOf(j))) {
            int i = this.c;
            if (arrayList == null || arrayList.isEmpty()) {
                ek8.b(i, z77Var, null);
                return;
            }
            int size = arrayList.size();
            int i2 = 0;
            while (i2 < size) {
                Object obj = arrayList.get(i2);
                i2++;
                ek8.b(i, z77Var, (Runnable) obj);
            }
        }
    }

    private final void b() {
        l5 l5Var = (l5) this.d;
        hba B = hba.B(l5Var.a);
        ArrayList arrayList = (ArrayList) B.a.get("group_" + this.b);
        if (arrayList == null || arrayList.isEmpty()) {
            return;
        }
        waa waaVar = (waa) arrayList.get(0);
        z77 z77Var = (z77) c50.g(1, waaVar.x);
        waaVar.G = z77Var.j1();
        z77Var.k.params.put("final", "1");
        rnd rndVar = new rnd();
        rndVar.messages.add(z77Var.k);
        if (!waaVar.I && !waaVar.J) {
            wi7.c0(l5Var.a).n1(-2, 0, this.c != 0 ? 1 : 0, waaVar.a, 0L, rndVar, false);
        }
        B.s0(waaVar, true);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Not initialized variable reg: 13, insn: 0x041c: MOVE (r4 I:??[OBJECT, ARRAY]) = (r13 I:??[OBJECT, ARRAY]) (LINE:1053), block:B:139:0x041b */
    /* JADX WARN: Removed duplicated region for block: B:109:0x02aa  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01c0 A[Catch: all -> 0x03fa, Exception -> 0x03fc, TRY_LEAVE, TryCatch #13 {Exception -> 0x03fc, all -> 0x03fa, blocks: (B:28:0x009a, B:57:0x01a2, B:58:0x01ba, B:60:0x01c0, B:65:0x01fd, B:90:0x0248, B:96:0x02b0, B:106:0x02f9), top: B:27:0x009a }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0403  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0408  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x041f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0424  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x02a5 A[Catch: all -> 0x03ee, Exception -> 0x03f1, TryCatch #11 {all -> 0x03ee, blocks: (B:31:0x00de, B:35:0x00e8, B:40:0x00f1, B:42:0x00fb, B:44:0x0105, B:46:0x0125, B:50:0x0138, B:55:0x019c, B:56:0x019f, B:61:0x01e8, B:63:0x01ee, B:64:0x01fa, B:91:0x029f, B:93:0x02a5, B:94:0x02ab, B:97:0x02ca, B:99:0x02d0, B:104:0x02f6, B:113:0x014d, B:115:0x0153, B:118:0x0171), top: B:30:0x00de }] */
    /* JADX WARN: Removed duplicated region for block: B:96:0x02b0 A[Catch: all -> 0x03fa, Exception -> 0x03fc, TRY_ENTER, TRY_LEAVE, TryCatch #13 {Exception -> 0x03fc, all -> 0x03fa, blocks: (B:28:0x009a, B:57:0x01a2, B:58:0x01ba, B:60:0x01c0, B:65:0x01fd, B:90:0x0248, B:96:0x02b0, B:106:0x02f9), top: B:27:0x009a }] */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1 */
    /* JADX WARN: Type inference failed for: r21v2 */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v1, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v5 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        oh2 w0;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteCursor sQLiteCursor;
        ?? r5;
        SQLitePreparedStatement sQLitePreparedStatement2;
        boolean z;
        SQLitePreparedStatement sQLitePreparedStatement3;
        ArrayList arrayList;
        bm6 bm6Var;
        ArrayList arrayList2;
        boolean z2;
        int i;
        int intValue;
        int i2;
        int i3;
        ArrayList arrayList3;
        byte b = this.a;
        long j = this.b;
        int i4 = this.c;
        Object obj = this.d;
        switch (b) {
            case 0:
                Context context = (Context) obj;
                if (!DictationAsr.a0() || (w0 = DictationAsr.w0(dp3.f(context, i4, j))) == null) {
                    return;
                }
                pm.h3(new kd7(DictationAsr.N((io3) w0.b) || !DictationAsr.M(), w0, context));
                return;
            case 1:
                e17 e17Var = ((hc2) obj).Jc;
                if (e17Var != null) {
                    if (i4 > 0) {
                        i4 = ((SparseIntArray) e17Var.c).get(i4, 0);
                    }
                    if (i4 != 0) {
                        ((jt2) e17Var.b).q(this.b, 0L, i4);
                        return;
                    }
                    return;
                }
                return;
            case 2:
                try {
                    SQLitePreparedStatement executeFast = ((ih6) obj).getMessagesStorage().b.executeFast("UPDATE sharing_locations SET proximity = ? WHERE uid = ?");
                    executeFast.requery();
                    executeFast.bindInteger(1, i4);
                    executeFast.bindLong(2, j);
                    executeFast.step();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 3:
                gg7 gg7Var = (gg7) obj;
                long j2 = this.b;
                wi7 messagesStorage = gg7Var.getMessagesStorage();
                messagesStorage.getClass();
                try {
                    try {
                        ArrayList arrayList4 = new ArrayList();
                        bm6 bm6Var2 = new bm6();
                        ArrayList arrayList5 = new ArrayList();
                        ArrayList arrayList6 = new ArrayList();
                        ArrayList arrayList7 = new ArrayList();
                        long e2 = messagesStorage.getUserConfig().e();
                        SQLiteDatabase sQLiteDatabase = messagesStorage.b;
                        Locale locale = Locale.US;
                        int i5 = 1;
                        long j3 = -j2;
                        int i6 = 0;
                        sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT uid, data, read_state, out, mention FROM messages_v2 WHERE uid = " + j3 + " AND mid <= " + i4, new Object[0]);
                        while (sQLiteCursor.next()) {
                            try {
                                try {
                                    ArrayList arrayList8 = arrayList5;
                                    ArrayList arrayList9 = arrayList7;
                                    try {
                                        long longValue = sQLiteCursor.longValue(i6);
                                        if (longValue != e2) {
                                            int i7 = 2;
                                            try {
                                                int intValue2 = sQLiteCursor.intValue(2);
                                                if (sQLiteCursor.intValue(3) == 0) {
                                                    Integer[] numArr = (Integer[]) bm6Var2.f(longValue);
                                                    if (numArr == null) {
                                                        Integer[] numArr2 = new Integer[2];
                                                        numArr2[0] = 0;
                                                        numArr2[i5] = 0;
                                                        bm6Var2.k(longValue, numArr2);
                                                        numArr = numArr2;
                                                        i7 = 2;
                                                    }
                                                    if (intValue2 < i7) {
                                                        numArr[i5] = Integer.valueOf(numArr[i5].intValue() + 1);
                                                    }
                                                    if (intValue2 == 0 || intValue2 == 2) {
                                                        numArr[0] = Integer.valueOf(numArr[0].intValue() + 1);
                                                    }
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                bm6Var = bm6Var2;
                                                arrayList2 = arrayList6;
                                                arrayList5 = arrayList8;
                                                z2 = i5;
                                                arrayList7 = arrayList9;
                                                try {
                                                    messagesStorage.p(e, z2);
                                                    sQLiteCursor.dispose();
                                                    messagesStorage.G(arrayList7, z2);
                                                    pm.h3(new w51(messagesStorage, arrayList2, (byte) 6));
                                                    messagesStorage.getFileLoader().getClass();
                                                    le4.r(0, arrayList5);
                                                    i = 0;
                                                    while (i < bm6Var.m()) {
                                                    }
                                                    SQLiteDatabase sQLiteDatabase2 = messagesStorage.b;
                                                    Locale locale2 = Locale.US;
                                                    sQLiteDatabase2.executeFast("UPDATE chat_settings_v2 SET pinned = 0 WHERE uid = " + j2 + " AND pinned <= " + i4).stepThis().dispose();
                                                    messagesStorage.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j2 + " AND mid <= " + i4).stepThis().dispose();
                                                    SQLiteCursor queryFinalized = messagesStorage.b.queryFinalized("SELECT changes()", new Object[0]);
                                                    if (!queryFinalized.next()) {
                                                    }
                                                    queryFinalized.dispose();
                                                    if (intValue > 0) {
                                                    }
                                                    messagesStorage.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                                                    messagesStorage.b.executeFast("DELETE FROM widget_state WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                                                    messagesStorage.b.executeFast("DELETE FROM widget_heights WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                                                    messagesStorage.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                                                    messagesStorage.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                                                    SQLiteDatabase sQLiteDatabase3 = messagesStorage.b;
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append("UPDATE media_counts_v2 SET old = 1 WHERE uid = ");
                                                    sb.append(j3);
                                                    sQLiteDatabase3.executeFast(sb.toString()).stepThis().dispose();
                                                    messagesStorage.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j3).stepThis().dispose();
                                                    messagesStorage.t2(arrayList4);
                                                    arrayList = arrayList4;
                                                } catch (Exception e4) {
                                                    e = e4;
                                                    z = true;
                                                    sQLitePreparedStatement3 = null;
                                                    messagesStorage.p(e, z);
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    if (sQLitePreparedStatement3 != null) {
                                                    }
                                                    arrayList = null;
                                                    gg7Var.getMessagesStorage().Y1(j2, -j2, new ArrayList(), arrayList);
                                                    return;
                                                }
                                                gg7Var.getMessagesStorage().Y1(j2, -j2, new ArrayList(), arrayList);
                                                return;
                                            }
                                        }
                                        NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(i5);
                                        if (byteBufferValue != null) {
                                            fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                                            kvd.b(TLdeserialize, byteBufferValue, messagesStorage.getUserConfig().n);
                                            byteBufferValue.reuse();
                                            arrayList5 = arrayList8;
                                            bm6Var = bm6Var2;
                                            arrayList7 = arrayList9;
                                            try {
                                                messagesStorage.a(TLdeserialize, arrayList5, arrayList7, arrayList6, false);
                                                arrayList3 = arrayList6;
                                            } catch (Exception e5) {
                                                e = e5;
                                                arrayList2 = arrayList6;
                                                z2 = true;
                                                messagesStorage.p(e, z2);
                                                sQLiteCursor.dispose();
                                                messagesStorage.G(arrayList7, z2);
                                                pm.h3(new w51(messagesStorage, arrayList2, (byte) 6));
                                                messagesStorage.getFileLoader().getClass();
                                                le4.r(0, arrayList5);
                                                i = 0;
                                                while (i < bm6Var.m()) {
                                                }
                                                SQLiteDatabase sQLiteDatabase22 = messagesStorage.b;
                                                Locale locale22 = Locale.US;
                                                sQLiteDatabase22.executeFast("UPDATE chat_settings_v2 SET pinned = 0 WHERE uid = " + j2 + " AND pinned <= " + i4).stepThis().dispose();
                                                messagesStorage.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j2 + " AND mid <= " + i4).stepThis().dispose();
                                                SQLiteCursor queryFinalized2 = messagesStorage.b.queryFinalized("SELECT changes()", new Object[0]);
                                                if (!queryFinalized2.next()) {
                                                }
                                                queryFinalized2.dispose();
                                                if (intValue > 0) {
                                                }
                                                messagesStorage.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                                                messagesStorage.b.executeFast("DELETE FROM widget_state WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                                                messagesStorage.b.executeFast("DELETE FROM widget_heights WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                                                messagesStorage.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                                                messagesStorage.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                                                SQLiteDatabase sQLiteDatabase32 = messagesStorage.b;
                                                StringBuilder sb2 = new StringBuilder();
                                                sb2.append("UPDATE media_counts_v2 SET old = 1 WHERE uid = ");
                                                sb2.append(j3);
                                                sQLiteDatabase32.executeFast(sb2.toString()).stepThis().dispose();
                                                messagesStorage.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j3).stepThis().dispose();
                                                messagesStorage.t2(arrayList4);
                                                arrayList = arrayList4;
                                                gg7Var.getMessagesStorage().Y1(j2, -j2, new ArrayList(), arrayList);
                                                return;
                                            }
                                        } else {
                                            bm6Var = bm6Var2;
                                            arrayList3 = arrayList6;
                                            arrayList5 = arrayList8;
                                            arrayList7 = arrayList9;
                                        }
                                        bm6Var2 = bm6Var;
                                        arrayList6 = arrayList3;
                                        i6 = 0;
                                        i5 = 1;
                                    } catch (Exception e6) {
                                        e = e6;
                                        bm6Var = bm6Var2;
                                        arrayList2 = arrayList6;
                                        arrayList5 = arrayList8;
                                        arrayList7 = arrayList9;
                                        z2 = true;
                                        messagesStorage.p(e, z2);
                                        sQLiteCursor.dispose();
                                        messagesStorage.G(arrayList7, z2);
                                        pm.h3(new w51(messagesStorage, arrayList2, (byte) 6));
                                        messagesStorage.getFileLoader().getClass();
                                        le4.r(0, arrayList5);
                                        i = 0;
                                        while (i < bm6Var.m()) {
                                        }
                                        SQLiteDatabase sQLiteDatabase222 = messagesStorage.b;
                                        Locale locale222 = Locale.US;
                                        sQLiteDatabase222.executeFast("UPDATE chat_settings_v2 SET pinned = 0 WHERE uid = " + j2 + " AND pinned <= " + i4).stepThis().dispose();
                                        messagesStorage.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j2 + " AND mid <= " + i4).stepThis().dispose();
                                        SQLiteCursor queryFinalized22 = messagesStorage.b.queryFinalized("SELECT changes()", new Object[0]);
                                        if (!queryFinalized22.next()) {
                                        }
                                        queryFinalized22.dispose();
                                        if (intValue > 0) {
                                        }
                                        messagesStorage.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                                        messagesStorage.b.executeFast("DELETE FROM widget_state WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                                        messagesStorage.b.executeFast("DELETE FROM widget_heights WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                                        messagesStorage.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                                        messagesStorage.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                                        SQLiteDatabase sQLiteDatabase322 = messagesStorage.b;
                                        StringBuilder sb22 = new StringBuilder();
                                        sb22.append("UPDATE media_counts_v2 SET old = 1 WHERE uid = ");
                                        sb22.append(j3);
                                        sQLiteDatabase322.executeFast(sb22.toString()).stepThis().dispose();
                                        messagesStorage.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j3).stepThis().dispose();
                                        messagesStorage.t2(arrayList4);
                                        arrayList = arrayList4;
                                        gg7Var.getMessagesStorage().Y1(j2, -j2, new ArrayList(), arrayList);
                                        return;
                                    }
                                } catch (Exception e7) {
                                    e = e7;
                                    bm6Var = bm6Var2;
                                }
                            } catch (Throwable th) {
                                th = th;
                                r5 = sQLiteCursor;
                                sQLitePreparedStatement = null;
                                if (r5 != 0) {
                                    r5.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                throw th;
                            }
                        }
                        bm6Var = bm6Var2;
                        arrayList2 = arrayList6;
                        z2 = true;
                        sQLiteCursor.dispose();
                        messagesStorage.G(arrayList7, z2);
                        pm.h3(new w51(messagesStorage, arrayList2, (byte) 6));
                        messagesStorage.getFileLoader().getClass();
                        le4.r(0, arrayList5);
                        i = 0;
                        while (i < bm6Var.m()) {
                            long j4 = bm6Var.j(i);
                            Integer[] numArr3 = (Integer[]) bm6Var.n(i);
                            SQLiteDatabase sQLiteDatabase4 = messagesStorage.b;
                            StringBuilder sb3 = new StringBuilder();
                            int i8 = i;
                            sb3.append("SELECT unread_count, unread_count_i FROM dialogs WHERE did = ");
                            sb3.append(j4);
                            SQLiteCursor queryFinalized3 = sQLiteDatabase4.queryFinalized(sb3.toString(), new Object[0]);
                            if (queryFinalized3.next()) {
                                i2 = queryFinalized3.intValue(0);
                                i3 = queryFinalized3.intValue(1);
                            } else {
                                i2 = 0;
                                i3 = 0;
                            }
                            queryFinalized3.dispose();
                            arrayList4.add(Long.valueOf(j4));
                            sQLitePreparedStatement = messagesStorage.b.executeFast("UPDATE dialogs SET unread_count = ?, unread_count_i = ? WHERE did = ?");
                            try {
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindInteger(1, Math.max(0, i2 - numArr3[0].intValue()));
                                sQLitePreparedStatement.bindInteger(2, Math.max(0, i3 - numArr3[1].intValue()));
                                sQLitePreparedStatement.bindLong(3, j4);
                                sQLitePreparedStatement.step();
                                sQLitePreparedStatement.dispose();
                                i = i8 + 1;
                            } catch (Exception e8) {
                                e = e8;
                                sQLitePreparedStatement3 = sQLitePreparedStatement;
                                sQLiteCursor = null;
                                z = true;
                                messagesStorage.p(e, z);
                                if (sQLiteCursor != null) {
                                }
                                if (sQLitePreparedStatement3 != null) {
                                }
                                arrayList = null;
                                gg7Var.getMessagesStorage().Y1(j2, -j2, new ArrayList(), arrayList);
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                r5 = 0;
                                if (r5 != 0) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                throw th;
                            }
                        }
                        SQLiteDatabase sQLiteDatabase2222 = messagesStorage.b;
                        Locale locale2222 = Locale.US;
                        sQLiteDatabase2222.executeFast("UPDATE chat_settings_v2 SET pinned = 0 WHERE uid = " + j2 + " AND pinned <= " + i4).stepThis().dispose();
                        messagesStorage.b.executeFast("DELETE FROM chat_pinned_v2 WHERE uid = " + j2 + " AND mid <= " + i4).stepThis().dispose();
                        SQLiteCursor queryFinalized222 = messagesStorage.b.queryFinalized("SELECT changes()", new Object[0]);
                        intValue = !queryFinalized222.next() ? queryFinalized222.intValue(0) : 0;
                        queryFinalized222.dispose();
                        if (intValue > 0) {
                            sQLiteCursor = messagesStorage.b.queryFinalized("SELECT count FROM chat_pinned_count WHERE uid = " + j3, new Object[0]);
                            if (sQLiteCursor.next()) {
                                int intValue3 = sQLiteCursor.intValue(0);
                                sQLitePreparedStatement3 = messagesStorage.b.executeFast("UPDATE chat_pinned_count SET count = ? WHERE uid = ?");
                                try {
                                    sQLitePreparedStatement3.requery();
                                    sQLitePreparedStatement3.bindInteger(1, Math.max(0, intValue3 - intValue));
                                    sQLitePreparedStatement3.bindLong(2, j3);
                                    sQLitePreparedStatement3.step();
                                    sQLitePreparedStatement3.dispose();
                                } catch (Exception e9) {
                                    e = e9;
                                    z = true;
                                    messagesStorage.p(e, z);
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    if (sQLitePreparedStatement3 != null) {
                                        sQLitePreparedStatement3.dispose();
                                    }
                                    arrayList = null;
                                    gg7Var.getMessagesStorage().Y1(j2, -j2, new ArrayList(), arrayList);
                                    return;
                                }
                            }
                            sQLiteCursor.dispose();
                        }
                        messagesStorage.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                        messagesStorage.b.executeFast("DELETE FROM widget_state WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                        messagesStorage.b.executeFast("DELETE FROM widget_heights WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                        messagesStorage.b.executeFast("DELETE FROM messages_topics WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                        messagesStorage.b.executeFast("DELETE FROM media_v4 WHERE uid = " + j3 + " AND mid <= " + i4).stepThis().dispose();
                        SQLiteDatabase sQLiteDatabase3222 = messagesStorage.b;
                        StringBuilder sb222 = new StringBuilder();
                        sb222.append("UPDATE media_counts_v2 SET old = 1 WHERE uid = ");
                        sb222.append(j3);
                        sQLiteDatabase3222.executeFast(sb222.toString()).stepThis().dispose();
                        messagesStorage.b.executeFast("UPDATE media_counts_topics SET old = 1 WHERE uid = " + j3).stepThis().dispose();
                        messagesStorage.t2(arrayList4);
                        arrayList = arrayList4;
                    } catch (Throwable th3) {
                        th = th3;
                        r5 = "SELECT uid, data, read_state, out, mention FROM messages_v2 WHERE uid = ";
                        sQLitePreparedStatement = sQLitePreparedStatement2;
                    }
                } catch (Exception e10) {
                    e = e10;
                    sQLiteCursor = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLitePreparedStatement = null;
                }
                gg7Var.getMessagesStorage().Y1(j2, -j2, new ArrayList(), arrayList);
                return;
            case 4:
                a();
                return;
            case 5:
                b();
                return;
            case 6:
                ((tla) obj).L0(i4, j);
                return;
            case 7:
                Long l = (Long) obj;
                e T = LaunchActivity.T();
                if (T != null) {
                    wu1 ra = wu1.ra(l.longValue());
                    T.presentFragment(ra);
                    iqb O0 = gg7.w1(i4).O0(Long.valueOf(-l.longValue()));
                    if (O0 != null) {
                        pm.i3(new m46(ra, this.b, O0, (byte) 1), 250L);
                        return;
                    }
                    return;
                }
                return;
            default:
                t8b t8bVar = (t8b) obj;
                int max = Math.max(t8bVar.f.get(j, 0), i4);
                t8bVar.f.put(j, max);
                t8bVar.k.i(max, j);
                qnc x = t8bVar.x(j);
                if (x == null || i4 <= x.max_read_id) {
                    return;
                }
                x.max_read_id = i4;
                Collections.sort(t8bVar.g, t8bVar.J);
                ws7.f(t8bVar.a).k(ws7.E5, new Object[0]);
                return;
        }
    }

    public /* synthetic */ gy1(Object obj, int i, long j, byte b) {
        this.a = b;
        this.d = obj;
        this.c = i;
        this.b = j;
    }

    public /* synthetic */ gy1(Object obj, long j, int i, byte b) {
        this.a = b;
        this.d = obj;
        this.b = j;
        this.c = i;
    }
}
