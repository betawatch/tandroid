// default package

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.SparseArray;
import android.view.TextureView;
import j$.util.concurrent.ConcurrentHashMap;
import java.io.File;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import java.util.concurrent.CountDownLatch;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.MediaController;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.beta.R;
import org.telegram.messenger.camera.CameraController;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.messenger.voip.ConferenceCall;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.SerializedData;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class qa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qa7(p65 p65Var, z55 z55Var, xjf xjfVar, long j) {
        this.a = (byte) 10;
        this.b = p65Var;
        this.e = z55Var;
        this.d = xjfVar;
        this.c = j;
    }

    private final void a() {
        rd7 rd7Var = (rd7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        jlb O0 = rd7Var.O0(Long.valueOf(this.c));
        if (O0.usernames != null) {
            for (int i = 0; i < O0.usernames.size(); i++) {
                wad wadVar = O0.usernames.get(i);
                if (wadVar != null && wadVar.editable) {
                    wadVar.username = str;
                    break;
                }
            }
        }
        ArrayList<wad> arrayList = O0.usernames;
        if (arrayList == null || arrayList.size() >= 1) {
            if (O0.usernames == null) {
                O0.usernames = new ArrayList<>();
            }
            wad wadVar2 = new wad();
            wadVar2.username = str;
            wadVar2.active = true;
            wadVar2.editable = true;
            O0.usernames.add(0, wadVar2);
        } else {
            O0.username = str;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(O0);
        rd7Var.getMessagesStorage().s1(null, arrayList2, true, true);
        rd7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
        runnable.run();
    }

    private final void b() {
        rd7 rd7Var = (rd7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = rd7Var.a0;
        xj6 xj6Var = rd7Var.M1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) xj6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                xj6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) rd7Var.X.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                n57 n57Var = (n57) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        n57 n57Var2 = (n57) arrayList2.get(i2);
                        if (n57Var.j1() == n57Var2.j1()) {
                            arrayList4.set(i, n57Var2);
                            if (n57Var2.k.peer_id.channel_id == 0) {
                                n57 n57Var3 = (n57) sparseArray.get(n57Var2.j1());
                                sparseArray.remove(n57Var2.j1());
                                if (n57Var3 != null) {
                                    sparseArray.put(n57Var3.j1(), n57Var3);
                                }
                            }
                            rd7Var.getNotificationCenter().k(jq7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        rd7Var.getNotificationCenter().k(jq7.o0, Long.valueOf(j), arrayList2);
    }

    private final void c() {
        rd7 rd7Var = (rd7) this.b;
        TLObject tLObject = (TLObject) this.d;
        e36 e36Var = (e36) this.e;
        long j = this.c;
        if (tLObject != null) {
            hsd hsdVar = (hsd) tLObject;
            rd7Var.o4(hsdVar.users, false);
            rd7Var.h4(hsdVar.chats, false);
            jc2 jc2Var = new jc2();
            jc2Var.v(rd7Var.getAccountInstance(), j, hsdVar);
            rd7Var.i1.k(hsdVar.call.id, jc2Var);
            rd7Var.j1.k(j, jc2Var);
            rd7Var.getNotificationCenter().k(jq7.x2, Long.valueOf(j), Long.valueOf(hsdVar.call.id), Boolean.FALSE);
            if (e36Var != null) {
                e36Var.run();
            }
        }
        rd7Var.r1.remove(Long.valueOf(j));
    }

    private final void d() {
        long j;
        hg7 hg7Var = (hg7) this.b;
        sfc sfcVar = (sfc) this.d;
        sfc sfcVar2 = (sfc) this.e;
        xj6 xj6Var = new xj6();
        xj6 xj6Var2 = new xj6();
        if (sfcVar.results != null && sfcVar.reactions_as_tags) {
            for (int i = 0; i < sfcVar.results.size(); i++) {
                a69 e = a69.e(sfcVar.results.get(i).reaction);
                xj6Var.k(e.h, e);
            }
        }
        if (sfcVar2 != null && sfcVar2.results != null && sfcVar2.reactions_as_tags) {
            for (int i2 = 0; i2 < sfcVar2.results.size(); i2++) {
                a69 e2 = a69.e(sfcVar2.results.get(i2).reaction);
                xj6Var2.k(e2.h, e2);
            }
        }
        int i3 = 0;
        boolean z = false;
        while (true) {
            int m = xj6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = xj6Var.j(i3);
            a69 a69Var = (a69) xj6Var.n(i3);
            if (!xj6Var2.d(j2)) {
                z = hg7Var.getMessagesController().L5(j, a69Var, false) || z;
            }
            i3++;
        }
        for (int i4 = 0; i4 < xj6Var2.m(); i4++) {
            long j3 = xj6Var2.j(i4);
            a69 a69Var2 = (a69) xj6Var2.n(i4);
            if (!xj6Var.d(j3)) {
                z = hg7Var.getMessagesController().L5(j, a69Var2, true) || z;
            }
        }
        if (z) {
            if (j != 0) {
                hg7Var.getMessagesController().J5(0L);
            }
            hg7Var.getMessagesController().J5(j);
        }
    }

    private final void e() {
        hg7 hg7Var = (hg7) this.b;
        hg7Var.getMessagesController().J((yrb) this.d, (r2c) this.e, this.c);
    }

    private final void f() {
        hg7 hg7Var = (hg7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        hg7Var.getFileLoader().h(arrayList);
        hg7Var.getMessagesController().w3(arrayList2, this.c);
    }

    private final void g() {
        hg7 hg7Var = (hg7) this.b;
        jlb[] jlbVarArr = (jlb[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        jlbVarArr[0] = hg7Var.R(this.c);
        countDownLatch.countDown();
    }

    private final void h() {
        hg7 hg7Var = (hg7) this.b;
        w8d[] w8dVarArr = (w8d[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        w8dVarArr[0] = hg7Var.k0(this.c);
        countDownLatch.countDown();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r5 == null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void i() {
        hg7 hg7Var = (hg7) this.b;
        long j = this.c;
        Boolean[] boolArr = (Boolean[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = hg7Var.b.queryFinalized("SELECT date FROM dialogs WHERE did = " + j, new Object[0]);
                boolArr[0] = Boolean.valueOf(sQLiteCursor.next());
            } catch (Exception e) {
                hg7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            countDownLatch.countDown();
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0040, code lost:
    
        if (r6 == null) goto L22;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void j() {
        hg7 hg7Var = (hg7) this.b;
        long j = this.c;
        Integer[] numArr = (Integer[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        hg7Var.getClass();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = hg7Var.b.queryFinalized("SELECT pts FROM dialogs WHERE did = " + (-j), new Object[0]);
                if (sQLiteCursor.next()) {
                    numArr[0] = Integer.valueOf(sQLiteCursor.intValue(0));
                }
            } catch (Exception e) {
                hg7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            try {
                countDownLatch.countDown();
            } catch (Exception e2) {
                hg7Var.p(e2, true);
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void k() {
        hg7 hg7Var = (hg7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                hg7Var.X(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    hg7Var.o0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                hg7Var.p(e, true);
            }
        } finally {
            countDownLatch.countDown();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0370  */
    /* JADX WARN: Removed duplicated region for block: B:26:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0377  */
    /* JADX WARN: Type inference failed for: r6v22 */
    /* JADX WARN: Type inference failed for: r6v23, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r6v34 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void l() {
        SQLitePreparedStatement sQLitePreparedStatement;
        xj6 xj6Var;
        int i;
        int i2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        int i3;
        int i4;
        ArrayList arrayList;
        int i5;
        int i6;
        ?? r6;
        SQLiteCursor queryFinalized;
        SQLitePreparedStatement sQLitePreparedStatement3;
        SQLiteCursor sQLiteCursor;
        SQLitePreparedStatement sQLitePreparedStatement4;
        int i7;
        SQLiteCursor sQLiteCursor2;
        hg7 hg7Var = (hg7) this.b;
        long j = this.c;
        aoc aocVar = (aoc) this.d;
        ioc iocVar = (ioc) this.e;
        boolean z = true;
        SQLiteCursor sQLiteCursor3 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = hg7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT uid, mid FROM polls_v2 WHERE id = " + j, new Object[0]);
                xj6 xj6Var2 = null;
                while (queryFinalized2.next()) {
                    try {
                        try {
                            try {
                                long longValue = queryFinalized2.longValue(0);
                                if (xj6Var2 == null) {
                                    xj6Var2 = new xj6();
                                }
                                ArrayList arrayList2 = (ArrayList) xj6Var2.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    xj6Var2.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized2.intValue(1)));
                            } catch (Exception e) {
                                e = e;
                                sQLiteCursor3 = queryFinalized2;
                                hg7Var.p(e, z);
                                if (sQLiteCursor3 != null) {
                                    sQLiteCursor3.dispose();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th) {
                            th = th;
                            sQLiteCursor3 = queryFinalized2;
                        }
                    } catch (Exception e2) {
                        e = e2;
                        sQLiteCursor3 = queryFinalized2;
                    }
                }
                queryFinalized2.dispose();
                if (xj6Var2 != null) {
                    hg7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = hg7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast2 = hg7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                    int m = xj6Var2.m();
                    for (int i8 = 0; i8 < m; i8++) {
                        long j2 = xj6Var2.j(i8);
                        ArrayList arrayList3 = (ArrayList) xj6Var2.n(i8);
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Integer num = (Integer) arrayList3.get(i9);
                            SQLitePreparedStatement sQLitePreparedStatement5 = executeFast;
                            int i10 = size;
                            int i11 = 0;
                            boolean z2 = false;
                            while (i11 < 2) {
                                SQLiteDatabase sQLiteDatabase2 = hg7Var.b;
                                int i12 = i9;
                                if (i11 == 1) {
                                    Locale locale2 = Locale.US;
                                    try {
                                        StringBuilder sb = new StringBuilder();
                                        i6 = i11;
                                        sb.append("SELECT data FROM messages_topics WHERE mid = ");
                                        sb.append(num);
                                        sb.append(" AND uid = ");
                                        sb.append(j2);
                                        sQLiteCursor2 = sQLiteCursor3;
                                        try {
                                            queryFinalized = sQLiteDatabase2.queryFinalized(sb.toString(), new Object[0]);
                                            sQLitePreparedStatement3 = executeFast2;
                                            r6 = 0;
                                        } catch (Exception e3) {
                                            e = e3;
                                            sQLiteCursor3 = sQLiteCursor2;
                                            z = true;
                                            hg7Var.p(e, z);
                                            if (sQLiteCursor3 != null) {
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            sQLiteCursor3 = sQLiteCursor2;
                                            if (sQLiteCursor3 != null) {
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e4) {
                                        e = e4;
                                        sQLiteCursor2 = sQLiteCursor3;
                                    } catch (Throwable th3) {
                                        th = th3;
                                        sQLiteCursor2 = sQLiteCursor3;
                                    }
                                } else {
                                    i6 = i11;
                                    Locale locale3 = Locale.US;
                                    r6 = 0;
                                    queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data FROM messages_v2 WHERE mid = " + num + " AND uid = " + j2, new Object[0]);
                                    sQLitePreparedStatement3 = sQLitePreparedStatement5;
                                }
                                if (queryFinalized.next()) {
                                    NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(r6);
                                    if (byteBufferValue != 0) {
                                        sQLiteCursor = queryFinalized;
                                        a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r6), r6);
                                        sQLitePreparedStatement4 = executeFast2;
                                        i7 = m;
                                        pvd.b(TLdeserialize, byteBufferValue, hg7Var.getUserConfig().n);
                                        byteBufferValue.reuse();
                                        fec fecVar = TLdeserialize.media;
                                        if (fecVar instanceof bfc) {
                                            bfc bfcVar = (bfc) fecVar;
                                            if (aocVar != null) {
                                                bfcVar.poll = aocVar;
                                            }
                                            if (iocVar != null) {
                                                n57.t6(bfcVar, iocVar);
                                            }
                                            n57.G5(TLdeserialize);
                                            NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(TLdeserialize.getObjectSize());
                                            TLdeserialize.serializeToStream(nativeByteBuffer);
                                            sQLitePreparedStatement3.requery();
                                            sQLitePreparedStatement3.bindByteBuffer(1, nativeByteBuffer);
                                            sQLitePreparedStatement3.bindInteger(2, num.intValue());
                                            sQLitePreparedStatement3.bindLong(3, j2);
                                            sQLitePreparedStatement3.step();
                                            nativeByteBuffer.reuse();
                                        }
                                    } else {
                                        sQLiteCursor = queryFinalized;
                                        sQLitePreparedStatement4 = executeFast2;
                                        i7 = m;
                                    }
                                    z2 = true;
                                } else {
                                    sQLiteCursor = queryFinalized;
                                    sQLitePreparedStatement4 = executeFast2;
                                    i7 = m;
                                }
                                sQLiteCursor.dispose();
                                i11 = i6 + 1;
                                i9 = i12;
                                sQLiteCursor3 = sQLiteCursor;
                                executeFast2 = sQLitePreparedStatement4;
                                m = i7;
                            }
                            int i13 = i9;
                            SQLiteCursor sQLiteCursor4 = sQLiteCursor3;
                            SQLitePreparedStatement sQLitePreparedStatement6 = executeFast2;
                            int i14 = m;
                            if (!z2) {
                                SQLiteDatabase sQLiteDatabase3 = hg7Var.b;
                                Locale locale4 = Locale.US;
                                sQLiteDatabase3.executeFast("DELETE FROM polls_v2 WHERE mid = " + num + " AND uid = " + j2).stepThis().dispose();
                            }
                            i9 = i13 + 1;
                            executeFast = sQLitePreparedStatement5;
                            size = i10;
                            sQLiteCursor3 = sQLiteCursor4;
                            executeFast2 = sQLitePreparedStatement6;
                            m = i14;
                        }
                    }
                    SQLitePreparedStatement sQLitePreparedStatement7 = executeFast2;
                    executeFast.dispose();
                    sQLitePreparedStatement7.dispose();
                    SQLitePreparedStatement executeFast3 = hg7Var.b.executeFast("UPDATE media_v4 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast4 = hg7Var.b.executeFast("UPDATE media_topics SET data = ? WHERE mid = ? AND uid = ? AND topic_id = ?");
                    int m2 = xj6Var2.m();
                    SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                    int i15 = 0;
                    while (i15 < m2) {
                        try {
                            long j3 = xj6Var2.j(i15);
                            ArrayList arrayList4 = (ArrayList) xj6Var2.n(i15);
                            int size2 = arrayList4.size();
                            SQLiteCursor sQLiteCursor6 = sQLiteCursor5;
                            int i16 = 0;
                            while (i16 < size2) {
                                try {
                                    Integer num2 = (Integer) arrayList4.get(i16);
                                    SQLitePreparedStatement sQLitePreparedStatement8 = executeFast3;
                                    SQLiteCursor sQLiteCursor7 = sQLiteCursor6;
                                    int i17 = 0;
                                    while (i17 < 1) {
                                        boolean z3 = i17 == 1;
                                        try {
                                            SQLiteDatabase sQLiteDatabase4 = hg7Var.b;
                                            if (z3) {
                                                Locale locale5 = Locale.US;
                                                sQLitePreparedStatement = executeFast4;
                                                StringBuilder sb2 = new StringBuilder();
                                                xj6Var = xj6Var2;
                                                sb2.append("SELECT data, topic_id FROM media_topics WHERE mid = ");
                                                sb2.append(num2);
                                                sb2.append(" AND uid = ");
                                                sb2.append(j3);
                                                i = m2;
                                                queryFinalized2 = sQLiteDatabase4.queryFinalized(sb2.toString(), new Object[0]);
                                                sQLitePreparedStatement2 = sQLitePreparedStatement;
                                                i2 = 0;
                                            } else {
                                                sQLitePreparedStatement = executeFast4;
                                                xj6Var = xj6Var2;
                                                i = m2;
                                                Locale locale6 = Locale.US;
                                                i2 = 0;
                                                queryFinalized2 = sQLiteDatabase4.queryFinalized("SELECT data FROM media_v4 WHERE mid = " + num2 + " AND uid = " + j3, new Object[0]);
                                                sQLitePreparedStatement2 = sQLitePreparedStatement8;
                                            }
                                            try {
                                                if (queryFinalized2.next()) {
                                                    NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(i2);
                                                    i3 = i15;
                                                    long longValue2 = z3 ? queryFinalized2.longValue(1) : 0L;
                                                    if (byteBufferValue2 != null) {
                                                        sQLiteCursor7 = queryFinalized2;
                                                        i4 = i16;
                                                        a9c TLdeserialize2 = a9c.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                                        arrayList = arrayList4;
                                                        i5 = size2;
                                                        pvd.b(TLdeserialize2, byteBufferValue2, hg7Var.getUserConfig().n);
                                                        byteBufferValue2.reuse();
                                                        fec fecVar2 = TLdeserialize2.media;
                                                        if (fecVar2 instanceof bfc) {
                                                            bfc bfcVar2 = (bfc) fecVar2;
                                                            if (aocVar != null) {
                                                                bfcVar2.poll = aocVar;
                                                            }
                                                            if (iocVar != null) {
                                                                n57.t6(bfcVar2, iocVar);
                                                            }
                                                            n57.G5(TLdeserialize2);
                                                            NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(TLdeserialize2.getObjectSize());
                                                            TLdeserialize2.serializeToStream(nativeByteBuffer2);
                                                            sQLitePreparedStatement2.requery();
                                                            sQLitePreparedStatement2.bindByteBuffer(1, nativeByteBuffer2);
                                                            sQLitePreparedStatement2.bindInteger(2, num2.intValue());
                                                            sQLitePreparedStatement2.bindLong(3, j3);
                                                            if (z3) {
                                                                sQLitePreparedStatement2.bindLong(4, longValue2);
                                                            }
                                                            sQLitePreparedStatement2.step();
                                                            nativeByteBuffer2.reuse();
                                                        }
                                                        sQLiteCursor7.dispose();
                                                        i17++;
                                                        i16 = i4;
                                                        executeFast4 = sQLitePreparedStatement;
                                                        xj6Var2 = xj6Var;
                                                        m2 = i;
                                                        arrayList4 = arrayList;
                                                        i15 = i3;
                                                        size2 = i5;
                                                    } else {
                                                        sQLiteCursor7 = queryFinalized2;
                                                    }
                                                } else {
                                                    sQLiteCursor7 = queryFinalized2;
                                                    i3 = i15;
                                                }
                                                i4 = i16;
                                                arrayList = arrayList4;
                                                i5 = size2;
                                                sQLiteCursor7.dispose();
                                                i17++;
                                                i16 = i4;
                                                executeFast4 = sQLitePreparedStatement;
                                                xj6Var2 = xj6Var;
                                                m2 = i;
                                                arrayList4 = arrayList;
                                                i15 = i3;
                                                size2 = i5;
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor7 = queryFinalized2;
                                                sQLiteCursor3 = sQLiteCursor7;
                                                z = true;
                                                hg7Var.p(e, z);
                                                if (sQLiteCursor3 != null) {
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                sQLiteCursor7 = queryFinalized2;
                                                sQLiteCursor3 = sQLiteCursor7;
                                                if (sQLiteCursor3 != null) {
                                                    sQLiteCursor3.dispose();
                                                }
                                                throw th;
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                        } catch (Throwable th5) {
                                            th = th5;
                                        }
                                    }
                                    i16++;
                                    sQLiteCursor6 = sQLiteCursor7;
                                    executeFast3 = sQLitePreparedStatement8;
                                    xj6Var2 = xj6Var2;
                                    arrayList4 = arrayList4;
                                } catch (Exception e7) {
                                    e = e7;
                                    sQLiteCursor3 = sQLiteCursor6;
                                } catch (Throwable th6) {
                                    th = th6;
                                    sQLiteCursor3 = sQLiteCursor6;
                                }
                            }
                            i15++;
                            sQLiteCursor5 = sQLiteCursor6;
                            xj6Var2 = xj6Var2;
                        } catch (Exception e8) {
                            e = e8;
                            sQLiteCursor3 = sQLiteCursor5;
                        } catch (Throwable th7) {
                            th = th7;
                            sQLiteCursor3 = sQLiteCursor5;
                        }
                    }
                    SQLitePreparedStatement sQLitePreparedStatement9 = executeFast4;
                    executeFast3.dispose();
                    sQLitePreparedStatement9.dispose();
                    hg7Var.b.commitTransaction();
                    sQLiteCursor3 = sQLiteCursor5;
                }
                if (sQLiteCursor3 != null) {
                    sQLiteCursor3.dispose();
                }
            } catch (Throwable th8) {
                th = th8;
            }
        } catch (Exception e9) {
            e = e9;
        }
    }

    private final void m() {
        PhotoViewer photoViewer = (PhotoViewer) this.b;
        String str = (String) this.d;
        vp6 vp6Var = (vp6) this.e;
        Drawable[] drawableArr = PhotoViewer.m9;
        long j = this.c;
        tbf tbfVar = new tbf(photoViewer, str, vp6Var, j);
        if (photoViewer.H2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.G2.getWidth(), photoViewer.G2.getHeight(), Bitmap.Config.ARGB_8888);
            pm.B0(photoViewer.G2, createBitmap, new j58(tbfVar, createBitmap, (byte) 11));
            return;
        }
        TextureView textureView = photoViewer.F2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.F2.getHeight());
        if (bitmap == null) {
            tbfVar.a(u6a.r(vp6Var.I, j, null, true));
        } else {
            tbfVar.a(bitmap);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:208:0x0408, code lost:
    
        org.telegram.ui.Wallet.c.o("getSecretPhrase: couldn't decrypt " + r0 + " part");
        r5.a(null, "WALLET_PART_" + r0 + "_CANT_DECRYPT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x043b, code lost:
    
        if (r9 == null) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x043d, code lost:
    
        r0 = r9.share;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x043f, code lost:
    
        if (r0 == null) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0441, code lost:
    
        r11 = 0;
        java.util.Arrays.fill(r0, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0447, code lost:
    
        java.util.Arrays.fill(r7, r11);
        r8.cleanup();
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x044d, code lost:
    
        if (r6 == null) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0446, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0163  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        jx8 jx8Var;
        cr9 cr9Var;
        z55 z55Var;
        byte b;
        TL_wallet.mnemonic_decryptedKeyPart mnemonic_decryptedkeypart;
        byte b2;
        byte[] bArr;
        byte b3;
        char c;
        SQLiteCursor sQLiteCursor;
        boolean z;
        SQLiteCursor sQLiteCursor2;
        SQLiteDatabase sQLiteDatabase;
        long j;
        NativeByteBuffer byteBufferValue;
        byte b4 = 8;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                rd7 rd7Var = (rd7) this.b;
                xjf xjfVar = (xjf) this.d;
                qnd qndVar = (qnd) this.e;
                long j2 = this.c;
                if (xjfVar != null) {
                    xjfVar.a(qndVar);
                    return;
                } else {
                    sk.f(rd7Var.currentAccount, rd7Var.O0(Long.valueOf(j2)), qndVar);
                    return;
                }
            case 1:
                rd7 rd7Var2 = (rd7) this.b;
                nkd nkdVar = (nkd) this.d;
                dod dodVar = (dod) this.e;
                long j3 = this.c;
                xj6 xj6Var = rd7Var2.X;
                ConcurrentHashMap concurrentHashMap = rd7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = rd7Var2.U;
                rd7Var2.o4(nkdVar.users, false);
                rd7Var2.h4(nkdVar.chats, false);
                rd7Var2.o4(dodVar.users, false);
                rd7Var2.h4(dodVar.chats, false);
                krb krbVar = rd7Var2.v2;
                if (krbVar != null) {
                    long j4 = krbVar.id;
                    if (j4 < 0) {
                        jlb O0 = rd7Var2.O0(Long.valueOf(-j4));
                        if (lc2.r0(O0) || O0.restricted) {
                            rd7Var2.v4(rd7Var2.v2);
                        }
                    } else {
                        rd7Var2.v4(krbVar);
                    }
                }
                krb krbVar2 = dodVar.dialogs.get(0);
                rd7Var2.v2 = krbVar2;
                krbVar2.id = j3;
                krbVar2.folder_id = 0;
                if (pth.x(krbVar2)) {
                    LongSparseIntArray longSparseIntArray = rd7Var2.U0;
                    krb krbVar3 = rd7Var2.v2;
                    longSparseIntArray.put(-krbVar3.id, krbVar3.pts);
                }
                Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(rd7Var2.v2.id));
                if (num == null) {
                    num = r12;
                }
                concurrentHashMap2.put(Long.valueOf(rd7Var2.v2.id), Integer.valueOf(Math.max(num.intValue(), rd7Var2.v2.read_inbox_max_id)));
                Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(rd7Var2.v2.id));
                concurrentHashMap.put(Long.valueOf(rd7Var2.v2.id), Integer.valueOf(Math.max((num2 != null ? num2 : 0).intValue(), rd7Var2.v2.read_outbox_max_id)));
                rd7Var2.W.k(j3, rd7Var2.v2);
                if (!dodVar.messages.isEmpty()) {
                    xj6 xj6Var2 = new xj6();
                    xj6 xj6Var3 = new xj6();
                    for (int i = 0; i < dodVar.users.size(); i++) {
                        w8d w8dVar = dodVar.users.get(i);
                        xj6Var2.k(w8dVar.id, w8dVar);
                    }
                    for (int i2 = 0; i2 < dodVar.chats.size(); i2++) {
                        jlb jlbVar = dodVar.chats.get(i2);
                        xj6Var3.k(jlbVar.id, jlbVar);
                    }
                    n57 n57Var = new n57(rd7Var2.currentAccount, dodVar.messages.get(0), xj6Var2, xj6Var3, false, true);
                    ArrayList arrayList = (ArrayList) xj6Var.f(j3);
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    if (arrayList.size() > 0 && arrayList.get(0) != null && ((n57) arrayList.get(0)).L2() && ((n57) arrayList.get(0)).i1() != n57Var.i1()) {
                        arrayList.clear();
                    }
                    arrayList.add(n57Var);
                    xj6Var.k(j3, arrayList);
                    krb krbVar4 = rd7Var2.v2;
                    if (krbVar4.last_message_date == 0) {
                        krbVar4.last_message_date = n57Var.k.date;
                    }
                    rd7Var2.o4.f(j3);
                }
                rd7Var2.m5(null);
                rd7Var2.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 2:
                d50 d50Var = (d50) this.b;
                a50 a50Var = (a50) this.d;
                long j5 = this.c;
                byte[] bArr2 = (byte[]) this.e;
                if (d50Var.G == 7) {
                    long length = a50Var.b.length();
                    d50Var.a(a50Var, length);
                    synchronized (d50Var.l) {
                        if (a50Var.d && !a50Var.e) {
                            a50Var.e = true;
                            d50Var.k.execute(new s40(d50Var, a50Var, length, j5, (byte) 1));
                            d50Var.C = new h40(a50Var.b, j5, bArr2);
                            d50Var.u(8);
                            yg2 yg2Var = d50Var.f;
                            h40 h40Var = d50Var.C;
                            MediaController mediaController = (MediaController) ((ya3) yg2Var.b).b;
                            ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                            mediaController.n(h40Var);
                            d50Var.c();
                            d50Var.v();
                            d50Var.m("completed");
                        }
                    }
                    return;
                }
                return;
            case 3:
                l11 l11Var = (l11) this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                f01 f01Var = (f01) this.e;
                long j6 = this.c;
                if (arrayList2 != null && (jx8Var = l11Var.f) != null && (cr9Var = ((ir9) jx8Var.b).d) != null) {
                    cr9Var.onStreamChannels(arrayList2);
                }
                f01Var.a(j6);
                return;
            case 4:
                ((CameraController) this.b).lambda$finishRecordingVideo$15((File) this.d, (Bitmap) this.e, this.c);
                return;
            case 5:
                f12 f12Var = (f12) this.b;
                long j7 = this.c;
                ku1 ku1Var = (ku1) this.d;
                ave aveVar = (ave) this.e;
                Context context = f12Var.getContext();
                int i3 = f12Var.Q2;
                s77 s77Var = ku1Var.D5;
                if (s77Var == null) {
                    s77Var = s77.a();
                }
                new r77(context, i3, j7, s77Var, ku1Var, aveVar, 0, new aw1(f12Var, ku1Var, (byte) 3)).show();
                return;
            case 6:
                sq sqVar = (sq) this.b;
                n57 n57Var2 = (n57) this.d;
                long j8 = this.c;
                i0d i0dVar = (i0d) this.e;
                boolean u3 = n57Var2.u3();
                ku1 ku1Var2 = (ku1) sqVar.a;
                z3b.a(ku1Var2.getCurrentAccount(), j8, n57Var2, i0dVar);
                ArrayList arrayList3 = new ArrayList();
                n57Var2.M1 = true;
                arrayList3.add(n57Var2);
                ku1Var2.getMessagesStorage().a.b(new x92(sqVar, arrayList3, b4));
                if (!u3 && n57Var2.u3() && n57Var2.D == 24) {
                    ku1Var2.wd(arrayList3, true);
                    return;
                } else {
                    ku1Var2.wd(arrayList3, false);
                    return;
                }
            case 7:
                dk3 dk3Var = (dk3) this.b;
                xc7 xc7Var = (xc7) this.d;
                krb krbVar5 = (krb) this.e;
                long j9 = this.c;
                int i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (xc7Var != null) {
                    LongSparseIntArray longSparseIntArray2 = xc7Var.j;
                    if (dk3Var.P3(krbVar5)) {
                        int size = longSparseIntArray2.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            i4 = Math.min(i4, longSparseIntArray2.valueAt(i5));
                        }
                        i4 -= dk3Var.T2;
                    }
                }
                int i6 = i4;
                eub c1 = pth.B(j9) ? dk3Var.getMessagesController().c1(Integer.valueOf((int) (4294967295L & j9))) : null;
                UndoView D3 = dk3Var.D3();
                if (D3 != null) {
                    if (dk3Var.P3(krbVar5)) {
                        dk3Var.T4(j9, false, xc7Var, i6, true);
                        D3.k(0L, 79, 1, 1600, null, null);
                    } else {
                        dk3Var.T4(j9, true, xc7Var, i6, true);
                        D3.k(0L, 78, 1, 1600, null, null);
                        if (xc7Var != null) {
                            ArrayList arrayList4 = xc7Var.h;
                            if (c1 != null) {
                                if (!arrayList4.contains(Long.valueOf(c1.user_id))) {
                                    xc7Var.h.add(Long.valueOf(c1.user_id));
                                }
                            } else if (!arrayList4.contains(Long.valueOf(j9))) {
                                xc7Var.h.add(Long.valueOf(j9));
                            }
                        }
                    }
                    if (xc7Var != null) {
                        fg4.H0(xc7Var, xc7Var.g, xc7Var.b, xc7Var.c, xc7Var.n, xc7Var.m, xc7Var.h, xc7Var.i, xc7Var.j, false, false, true, true, false, dk3Var, null);
                    }
                    dk3Var.getMessagesController().C4(dk3Var.b3, 0L, null);
                    dk3Var.z5(true);
                    if (dk3Var.i0 != null) {
                        int i7 = 0;
                        while (true) {
                            ck3[] ck3VarArr = dk3Var.i0;
                            if (i7 < ck3VarArr.length) {
                                ck3VarArr[i7].d.L = false;
                                i7++;
                            }
                        }
                    }
                    int i8 = rd7.A5;
                    dk3Var.Q5(196608, true);
                    return;
                }
                return;
            case 8:
                c cVar = (c) this.b;
                xud[] xudVarArr = (xud[]) this.d;
                long j10 = this.c;
                p pVar = (p) this.e;
                int i9 = 0;
                byte[] bArr3 = null;
                while (true) {
                    try {
                        if (i9 < xudVarArr.length) {
                            byte[] copyOfRange = Arrays.copyOfRange(xudVarArr[i9].data, 0, 32);
                            byte[] bArr4 = xudVarArr[i9].data;
                            byte[] copyOfRange2 = Arrays.copyOfRange(bArr4, 32, bArr4.length);
                            long key_from_public_key = ConferenceCall.key_from_public_key(copyOfRange);
                            byte[] decrypt_message_for_one = ConferenceCall.decrypt_message_for_one(ConferenceCall.key_from_ecdh(j10, key_from_public_key), copyOfRange2);
                            ConferenceCall.key_destroy(key_from_public_key);
                            SerializedData serializedData = new SerializedData(decrypt_message_for_one);
                            try {
                                mnemonic_decryptedkeypart = TL_wallet.mnemonic_decryptedKeyPart.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                                if (mnemonic_decryptedkeypart == null) {
                                    break;
                                } else {
                                    try {
                                        byte[] bArr5 = mnemonic_decryptedkeypart.share;
                                        if (bArr5 == null) {
                                            break;
                                        } else {
                                            if (bArr3 == null) {
                                                bArr3 = (byte[]) bArr5.clone();
                                            } else if (bArr5.length != bArr3.length) {
                                                c.o("getSecretPhrase: part " + i9 + " has length " + mnemonic_decryptedkeypart.share.length + " while other had " + bArr3.length);
                                                pVar.a(null, "WALLET_PART_SHARE_UNEQUAL_LENGHTS");
                                                byte[] bArr6 = mnemonic_decryptedkeypart.share;
                                                if (bArr6 != null) {
                                                    b = 0;
                                                    Arrays.fill(bArr6, (byte) 0);
                                                } else {
                                                    b = 0;
                                                }
                                                Arrays.fill(decrypt_message_for_one, b);
                                                serializedData.cleanup();
                                            } else {
                                                for (int i10 = 0; i10 < bArr3.length; i10++) {
                                                    bArr3[i10] = (byte) (bArr3[i10] ^ mnemonic_decryptedkeypart.share[i10]);
                                                }
                                            }
                                            byte[] bArr7 = mnemonic_decryptedkeypart.share;
                                            if (bArr7 != null) {
                                                b3 = 0;
                                                Arrays.fill(bArr7, (byte) 0);
                                            } else {
                                                b3 = 0;
                                            }
                                            Arrays.fill(decrypt_message_for_one, b3);
                                            serializedData.cleanup();
                                            i9++;
                                        }
                                    } catch (Throwable th) {
                                        th = th;
                                        if (mnemonic_decryptedkeypart == null || (bArr = mnemonic_decryptedkeypart.share) == null) {
                                            b2 = 0;
                                        } else {
                                            b2 = 0;
                                            Arrays.fill(bArr, (byte) 0);
                                        }
                                        Arrays.fill(decrypt_message_for_one, b2);
                                        serializedData.cleanup();
                                        throw th;
                                    }
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                mnemonic_decryptedkeypart = null;
                            }
                        } else if (bArr3 == null) {
                            c.o("getSecretPhrase: no parts???");
                            pVar.a(null, "WALLET_NO_PARTS");
                            if (bArr3 == null) {
                                return;
                            } else {
                                b = 0;
                            }
                        } else {
                            z55Var = new z55(bArr3);
                            try {
                                Arrays.fill(bArr3, (byte) 0);
                                byte[] secretPhraseToPublicKey = WalletEngine2.secretPhraseToPublicKey(z55Var);
                                ecd ecdVar = cVar.e;
                                byte[] bArr8 = ecdVar instanceof fcd ? ((fcd) ecdVar).public_key : null;
                                if (secretPhraseToPublicKey != null && bArr8 != null && Arrays.equals(secretPhraseToPublicKey, bArr8)) {
                                    Arrays.fill(bArr3, (byte) 0);
                                    c.V("getSecretPhrase, received the phrase!");
                                    pVar.a(z55Var, null);
                                    return;
                                }
                                c.o("getSecretPhrase: mnemonic public key doesn't match one from server: server=" + Utilities.f(bArr8) + " derived=" + Utilities.f(secretPhraseToPublicKey));
                                z55Var.close();
                                pVar.a(null, "WALLET_WORDS_DONT_MATCH");
                                b = 0;
                            } catch (Throwable th3) {
                                th = th3;
                                if (z55Var != null) {
                                    try {
                                        z55Var.close();
                                    } finally {
                                        if (bArr3 != null) {
                                            Arrays.fill(bArr3, (byte) 0);
                                        }
                                    }
                                }
                                pVar.a(null, th.getMessage() == null ? "NULL_ERROR" : th.getMessage());
                                c.p("getSecretPhrase: encryption error", th);
                                if (bArr3 != null) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        z55Var = null;
                    }
                }
                Arrays.fill(bArr3, b);
                return;
            case 9:
                p65 p65Var = (p65) this.b;
                xjf xjfVar2 = (xjf) this.d;
                long j11 = this.c;
                String str = (String) this.e;
                if (xjfVar2 != null) {
                    if (j11 != p65Var.l()) {
                        str = "STORAGE_CANCELED";
                    }
                    xjfVar2.a(str);
                    return;
                }
                return;
            case 10:
                p65 p65Var2 = (p65) this.b;
                z55 z55Var2 = (z55) this.e;
                try {
                    new rbf((Object) p65Var2, this.d, this.c, (byte) 4).a(z55Var2);
                    if (z55Var2 != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (z55Var2 != null) {
                        z55Var2.close();
                    }
                }
            case 11:
                vb5 vb5Var = (vb5) this.b;
                long j12 = this.c;
                bf[] bfVarArr = (bf[]) this.d;
                w8d w8dVar2 = (w8d) this.e;
                jc2 jc2Var = vb5Var.S2;
                if (jc2Var == null || vb5Var.k2) {
                    return;
                }
                jc2Var.a(j12);
                vb5Var.z0(true);
                kf5 kf5Var = vb5Var.x3;
                if (kf5Var != null) {
                    kf5Var.dismiss();
                }
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                bfVarArr[0] = null;
                vb5Var.Y0().k(0L, 34, w8dVar2, vb5Var.R2, null, null);
                return;
            case 12:
                TLObject tLObject = (TLObject) this.d;
                rd7 rd7Var3 = (rd7) this.b;
                long j13 = this.c;
                vt5 vt5Var = (vt5) this.e;
                String str2 = LaunchActivity.I1;
                if (!(tLObject instanceof mtd)) {
                    vt5Var.run();
                    return;
                }
                mtd mtdVar = (mtd) tLObject;
                rd7Var3.o4(mtdVar.users, false);
                rd7Var3.S1().c0(j13, mtdVar.stories);
                vt5Var.run();
                return;
            case 13:
                wd2 wd2Var = (wd2) this.b;
                LaunchActivity launchActivity = (LaunchActivity) wd2Var.h;
                String str3 = (String) this.d;
                long j14 = this.c;
                e eVar = (e) this.e;
                if (str3 != null) {
                    l5 a = l5.a(launchActivity.S);
                    int i11 = a.a;
                    long j15 = -j14;
                    if (rd7.w1(i11).i1(j15, false, null) != null) {
                        jlb O02 = rd7.w1(i11).O0(Long.valueOf(j15));
                        rd7.w1(i11).n1(j14);
                        efi.l(O02, null, false, Boolean.valueOf(!r1.b.rtmp_stream), launchActivity, eVar, a);
                        return;
                    }
                    nlb P0 = rd7.w1(i11).P0(j15);
                    if (P0 != null) {
                        if (P0.call != null) {
                            rd7.w1(i11).i1(j15, true, new e36(wd2Var, a, j14, eVar, (byte) 0));
                            return;
                        } else {
                            if (eVar.getParentActivity() != null) {
                                sr2.u(null, 2131748794, d41.b0(eVar), R.raw.linkbroken, 36);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 14:
                ut6 ut6Var = (ut6) this.b;
                xze xzeVar = (xze) this.d;
                long j16 = this.c;
                ArrayList arrayList5 = (ArrayList) this.e;
                yze.a(xzeVar);
                ut6Var.getNotificationCenter().k(58, Long.valueOf(j16), arrayList5, null);
                return;
            case 15:
                rd7 rd7Var4 = (rd7) this.b;
                long j17 = this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                jhd jhdVar = (jhd) this.e;
                rd7Var4.W0.e(j17);
                if (arrayList6 != null) {
                    c = 0;
                    rd7Var4.E5(0, -j17, arrayList6);
                    rd7Var4.getNotificationCenter().k(3, new Object[0]);
                } else {
                    c = 0;
                }
                jq7 notificationCenter = rd7Var4.getNotificationCenter();
                Long valueOf = Long.valueOf(j17);
                Long valueOf2 = Long.valueOf(jhdVar.participant.inviter_id);
                Object[] objArr = new Object[2];
                objArr[c] = valueOf;
                objArr[1] = valueOf2;
                notificationCenter.k(jq7.v1, objArr);
                return;
            case 16:
                a();
                return;
            case 17:
                b();
                return;
            case 18:
                c();
                return;
            case 19:
                d();
                return;
            case 20:
                e();
                return;
            case 21:
                f();
                return;
            case 22:
                g();
                return;
            case 23:
                h();
                return;
            case 24:
                i();
                return;
            case 25:
                j();
                return;
            case 26:
                k();
                return;
            case 27:
                l();
                return;
            case 28:
                m();
                return;
            default:
                p29 p29Var = (p29) this.b;
                hg7 hg7Var = (hg7) this.d;
                long j18 = this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                try {
                    SQLiteDatabase sQLiteDatabase2 = hg7Var.b;
                    SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT topic_id, name, order_value, count FROM business_replies ORDER BY order_value ASC", new Object[0]);
                    while (queryFinalized.next()) {
                        try {
                            try {
                                try {
                                    o29 o29Var = new o29();
                                    o29Var.a = queryFinalized.intValue(0);
                                    o29Var.b = queryFinalized.stringValue(1);
                                    o29Var.c = queryFinalized.intValue(2);
                                    o29Var.f = queryFinalized.intValue(3);
                                    arrayList7.add(o29Var);
                                } catch (Exception e) {
                                    e = e;
                                    sQLiteCursor = queryFinalized;
                                    z = true;
                                    try {
                                        xc4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        pm.h3(new wf7(p29Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 19));
                                        return;
                                    } catch (Throwable th5) {
                                        th = th5;
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        throw th;
                                    }
                                }
                            } catch (Throwable th6) {
                                th = th6;
                                sQLiteCursor = queryFinalized;
                            }
                        } catch (Exception e2) {
                            e = e2;
                            sQLiteCursor = queryFinalized;
                        }
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList10 = new ArrayList();
                    ArrayList arrayList11 = new ArrayList();
                    int i12 = 0;
                    while (i12 < arrayList7.size()) {
                        try {
                            o29 o29Var2 = (o29) arrayList7.get(i12);
                            boolean z3 = z2;
                            sQLiteCursor2 = queryFinalized;
                            int i13 = i12;
                            try {
                                Object[] objArr2 = new Object[1];
                                objArr2[z3 ? 1 : 0] = Integer.valueOf(o29Var2.a);
                                queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", objArr2);
                                if (!queryFinalized.next() || (byteBufferValue = queryFinalized.byteBufferValue(z3 ? 1 : 0)) == null) {
                                    sQLiteDatabase = sQLiteDatabase2;
                                    j = j18;
                                } else {
                                    a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z3), z3);
                                    sQLiteDatabase = sQLiteDatabase2;
                                    TLdeserialize.send_state = queryFinalized.intValue(1);
                                    pvd.b(TLdeserialize, byteBufferValue, j18);
                                    byteBufferValue.reuse();
                                    TLdeserialize.id = queryFinalized.intValue(2);
                                    TLdeserialize.date = queryFinalized.intValue(3);
                                    TLdeserialize.flags |= TLObject.FLAG_30;
                                    TLdeserialize.quick_reply_shortcut_id = queryFinalized.intValue(4);
                                    TLdeserialize.ttl = queryFinalized.intValue(5);
                                    hg7.d(TLdeserialize, arrayList10, arrayList11, null);
                                    j = j18;
                                    n57 n57Var3 = new n57(p29Var.a, TLdeserialize, false, true);
                                    o29Var2.e = n57Var3;
                                    o29Var2.d = TLdeserialize.id;
                                    n57Var3.s0(false);
                                    o29Var2.e.l(o29Var2.a, o29Var2.b);
                                }
                                queryFinalized.dispose();
                                i12 = i13 + 1;
                                sQLiteDatabase2 = sQLiteDatabase;
                                j18 = j;
                                z2 = false;
                            } catch (Exception e3) {
                                e = e3;
                                sQLiteCursor = sQLiteCursor2;
                                z = true;
                                xc4.g(e, z);
                                if (sQLiteCursor != null) {
                                }
                                pm.h3(new wf7(p29Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 19));
                                return;
                            } catch (Throwable th7) {
                                th = th7;
                                sQLiteCursor = sQLiteCursor2;
                                if (sQLiteCursor != null) {
                                }
                                throw th;
                            }
                        } catch (Exception e4) {
                            e = e4;
                            sQLiteCursor2 = queryFinalized;
                        } catch (Throwable th8) {
                            th = th8;
                            sQLiteCursor2 = queryFinalized;
                        }
                    }
                    sQLiteCursor2 = queryFinalized;
                    if (!arrayList11.isEmpty()) {
                        hg7Var.T(TextUtils.join(",", arrayList11), arrayList9);
                    }
                    if (!arrayList10.isEmpty()) {
                        hg7Var.o0(arrayList10, arrayList8, false);
                    }
                    sQLiteCursor2.dispose();
                } catch (Exception e5) {
                    e = e5;
                    z = true;
                    sQLiteCursor = null;
                } catch (Throwable th9) {
                    th = th9;
                    sQLiteCursor = null;
                }
                pm.h3(new wf7(p29Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 19));
                return;
        }
    }

    public /* synthetic */ qa7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ qa7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ qa7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public /* synthetic */ qa7(TLObject tLObject, rd7 rd7Var, long j, vt5 vt5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = rd7Var;
        this.c = j;
        this.e = vt5Var;
    }
}
