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
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class dd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ dd7(l85 l85Var, v75 v75Var, yjf yjfVar, long j) {
        this.a = (byte) 10;
        this.b = l85Var;
        this.e = v75Var;
        this.d = yjfVar;
        this.c = j;
    }

    private final void a() {
        gg7 gg7Var = (gg7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        iqb O0 = gg7Var.O0(Long.valueOf(this.c));
        if (O0.usernames != null) {
            for (int i = 0; i < O0.usernames.size(); i++) {
                sad sadVar = O0.usernames.get(i);
                if (sadVar != null && sadVar.editable) {
                    sadVar.username = str;
                    break;
                }
            }
        }
        ArrayList<sad> arrayList = O0.usernames;
        if (arrayList == null || arrayList.size() >= 1) {
            if (O0.usernames == null) {
                O0.usernames = new ArrayList<>();
            }
            sad sadVar2 = new sad();
            sadVar2.username = str;
            sadVar2.active = true;
            sadVar2.editable = true;
            O0.usernames.add(0, sadVar2);
        } else {
            O0.username = str;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(O0);
        gg7Var.getMessagesStorage().s1(null, arrayList2, true, true);
        gg7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
        runnable.run();
    }

    private final void b() {
        gg7 gg7Var = (gg7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = gg7Var.a0;
        bm6 bm6Var = gg7Var.M1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) bm6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                bm6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) gg7Var.X.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                z77 z77Var = (z77) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        z77 z77Var2 = (z77) arrayList2.get(i2);
                        if (z77Var.j1() == z77Var2.j1()) {
                            arrayList4.set(i, z77Var2);
                            if (z77Var2.k.peer_id.channel_id == 0) {
                                z77 z77Var3 = (z77) sparseArray.get(z77Var2.j1());
                                sparseArray.remove(z77Var2.j1());
                                if (z77Var3 != null) {
                                    sparseArray.put(z77Var3.j1(), z77Var3);
                                }
                            }
                            gg7Var.getNotificationCenter().k(ws7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        gg7Var.getNotificationCenter().k(ws7.o0, Long.valueOf(j), arrayList2);
    }

    private final void c() {
        gg7 gg7Var = (gg7) this.b;
        TLObject tLObject = (TLObject) this.d;
        j56 j56Var = (j56) this.e;
        long j = this.c;
        if (tLObject != null) {
            csd csdVar = (csd) tLObject;
            gg7Var.o4(csdVar.users, false);
            gg7Var.h4(csdVar.chats, false);
            ed2 ed2Var = new ed2();
            ed2Var.v(gg7Var.getAccountInstance(), j, csdVar);
            gg7Var.i1.k(csdVar.call.id, ed2Var);
            gg7Var.j1.k(j, ed2Var);
            gg7Var.getNotificationCenter().k(ws7.x2, Long.valueOf(j), Long.valueOf(csdVar.call.id), Boolean.FALSE);
            if (j56Var != null) {
                j56Var.run();
            }
        }
        gg7Var.r1.remove(Long.valueOf(j));
    }

    private final void d() {
        long j;
        wi7 wi7Var = (wi7) this.b;
        ygc ygcVar = (ygc) this.d;
        ygc ygcVar2 = (ygc) this.e;
        bm6 bm6Var = new bm6();
        bm6 bm6Var2 = new bm6();
        if (ygcVar.results != null && ygcVar.reactions_as_tags) {
            for (int i = 0; i < ygcVar.results.size(); i++) {
                p99 e = p99.e(ygcVar.results.get(i).reaction);
                bm6Var.k(e.h, e);
            }
        }
        if (ygcVar2 != null && ygcVar2.results != null && ygcVar2.reactions_as_tags) {
            for (int i2 = 0; i2 < ygcVar2.results.size(); i2++) {
                p99 e2 = p99.e(ygcVar2.results.get(i2).reaction);
                bm6Var2.k(e2.h, e2);
            }
        }
        int i3 = 0;
        boolean z = false;
        while (true) {
            int m = bm6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = bm6Var.j(i3);
            p99 p99Var = (p99) bm6Var.n(i3);
            if (!bm6Var2.d(j2)) {
                z = wi7Var.getMessagesController().L5(j, p99Var, false) || z;
            }
            i3++;
        }
        for (int i4 = 0; i4 < bm6Var2.m(); i4++) {
            long j3 = bm6Var2.j(i4);
            p99 p99Var2 = (p99) bm6Var2.n(i4);
            if (!bm6Var.d(j3)) {
                z = wi7Var.getMessagesController().L5(j, p99Var2, true) || z;
            }
        }
        if (z) {
            if (j != 0) {
                wi7Var.getMessagesController().J5(0L);
            }
            wi7Var.getMessagesController().J5(j);
        }
    }

    private final void e() {
        wi7 wi7Var = (wi7) this.b;
        wi7Var.getMessagesController().J((evb) this.d, (h4c) this.e, this.c);
    }

    private final void f() {
        wi7 wi7Var = (wi7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        wi7Var.getFileLoader().h(arrayList);
        wi7Var.getMessagesController().w3(arrayList2, this.c);
    }

    private final void g() {
        wi7 wi7Var = (wi7) this.b;
        iqb[] iqbVarArr = (iqb[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        iqbVarArr[0] = wi7Var.R(this.c);
        countDownLatch.countDown();
    }

    private final void h() {
        wi7 wi7Var = (wi7) this.b;
        s8d[] s8dVarArr = (s8d[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        s8dVarArr[0] = wi7Var.k0(this.c);
        countDownLatch.countDown();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r5 == null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void i() {
        wi7 wi7Var = (wi7) this.b;
        long j = this.c;
        Boolean[] boolArr = (Boolean[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = wi7Var.b.queryFinalized("SELECT date FROM dialogs WHERE did = " + j, new Object[0]);
                boolArr[0] = Boolean.valueOf(sQLiteCursor.next());
            } catch (Exception e) {
                wi7Var.p(e, true);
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
        wi7 wi7Var = (wi7) this.b;
        long j = this.c;
        Integer[] numArr = (Integer[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        wi7Var.getClass();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = wi7Var.b.queryFinalized("SELECT pts FROM dialogs WHERE did = " + (-j), new Object[0]);
                if (sQLiteCursor.next()) {
                    numArr[0] = Integer.valueOf(sQLiteCursor.intValue(0));
                }
            } catch (Exception e) {
                wi7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            try {
                countDownLatch.countDown();
            } catch (Exception e2) {
                wi7Var.p(e2, true);
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void k() {
        wi7 wi7Var = (wi7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                wi7Var.X(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    wi7Var.o0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                wi7Var.p(e, true);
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
        bm6 bm6Var;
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
        wi7 wi7Var = (wi7) this.b;
        long j = this.c;
        soc socVar = (soc) this.d;
        apc apcVar = (apc) this.e;
        boolean z = true;
        SQLiteCursor sQLiteCursor3 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = wi7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT uid, mid FROM polls_v2 WHERE id = " + j, new Object[0]);
                bm6 bm6Var2 = null;
                while (queryFinalized2.next()) {
                    try {
                        try {
                            try {
                                long longValue = queryFinalized2.longValue(0);
                                if (bm6Var2 == null) {
                                    bm6Var2 = new bm6();
                                }
                                ArrayList arrayList2 = (ArrayList) bm6Var2.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    bm6Var2.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized2.intValue(1)));
                            } catch (Exception e) {
                                e = e;
                                sQLiteCursor3 = queryFinalized2;
                                wi7Var.p(e, z);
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
                if (bm6Var2 != null) {
                    wi7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = wi7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast2 = wi7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                    int m = bm6Var2.m();
                    for (int i8 = 0; i8 < m; i8++) {
                        long j2 = bm6Var2.j(i8);
                        ArrayList arrayList3 = (ArrayList) bm6Var2.n(i8);
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Integer num = (Integer) arrayList3.get(i9);
                            SQLitePreparedStatement sQLitePreparedStatement5 = executeFast;
                            int i10 = size;
                            int i11 = 0;
                            boolean z2 = false;
                            while (i11 < 2) {
                                SQLiteDatabase sQLiteDatabase2 = wi7Var.b;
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
                                            wi7Var.p(e, z);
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
                                        fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r6), r6);
                                        sQLitePreparedStatement4 = executeFast2;
                                        i7 = m;
                                        kvd.b(TLdeserialize, byteBufferValue, wi7Var.getUserConfig().n);
                                        byteBufferValue.reuse();
                                        mfc mfcVar = TLdeserialize.media;
                                        if (mfcVar instanceof hgc) {
                                            hgc hgcVar = (hgc) mfcVar;
                                            if (socVar != null) {
                                                hgcVar.poll = socVar;
                                            }
                                            if (apcVar != null) {
                                                z77.t6(hgcVar, apcVar);
                                            }
                                            z77.G5(TLdeserialize);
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
                                SQLiteDatabase sQLiteDatabase3 = wi7Var.b;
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
                    SQLitePreparedStatement executeFast3 = wi7Var.b.executeFast("UPDATE media_v4 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast4 = wi7Var.b.executeFast("UPDATE media_topics SET data = ? WHERE mid = ? AND uid = ? AND topic_id = ?");
                    int m2 = bm6Var2.m();
                    SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                    int i15 = 0;
                    while (i15 < m2) {
                        try {
                            long j3 = bm6Var2.j(i15);
                            ArrayList arrayList4 = (ArrayList) bm6Var2.n(i15);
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
                                            SQLiteDatabase sQLiteDatabase4 = wi7Var.b;
                                            if (z3) {
                                                Locale locale5 = Locale.US;
                                                sQLitePreparedStatement = executeFast4;
                                                StringBuilder sb2 = new StringBuilder();
                                                bm6Var = bm6Var2;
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
                                                bm6Var = bm6Var2;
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
                                                        fac TLdeserialize2 = fac.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                                        arrayList = arrayList4;
                                                        i5 = size2;
                                                        kvd.b(TLdeserialize2, byteBufferValue2, wi7Var.getUserConfig().n);
                                                        byteBufferValue2.reuse();
                                                        mfc mfcVar2 = TLdeserialize2.media;
                                                        if (mfcVar2 instanceof hgc) {
                                                            hgc hgcVar2 = (hgc) mfcVar2;
                                                            if (socVar != null) {
                                                                hgcVar2.poll = socVar;
                                                            }
                                                            if (apcVar != null) {
                                                                z77.t6(hgcVar2, apcVar);
                                                            }
                                                            z77.G5(TLdeserialize2);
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
                                                        bm6Var2 = bm6Var;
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
                                                bm6Var2 = bm6Var;
                                                m2 = i;
                                                arrayList4 = arrayList;
                                                i15 = i3;
                                                size2 = i5;
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor7 = queryFinalized2;
                                                sQLiteCursor3 = sQLiteCursor7;
                                                z = true;
                                                wi7Var.p(e, z);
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
                                    bm6Var2 = bm6Var2;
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
                            bm6Var2 = bm6Var2;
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
                    wi7Var.b.commitTransaction();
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
        ds6 ds6Var = (ds6) this.e;
        Drawable[] drawableArr = PhotoViewer.m9;
        long j = this.c;
        sbf sbfVar = new sbf(photoViewer, str, ds6Var, j);
        if (photoViewer.H2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.G2.getWidth(), photoViewer.G2.getHeight(), Bitmap.Config.ARGB_8888);
            pm.B0(photoViewer.G2, createBitmap, new y78(sbfVar, createBitmap, (byte) 11));
            return;
        }
        TextureView textureView = photoViewer.F2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.F2.getHeight());
        if (bitmap == null) {
            sbfVar.a(hba.r(ds6Var.I, j, null, true));
        } else {
            sbfVar.a(bitmap);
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
        s09 s09Var;
        kv9 kv9Var;
        v75 v75Var;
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
                gg7 gg7Var = (gg7) this.b;
                yjf yjfVar = (yjf) this.d;
                lnd lndVar = (lnd) this.e;
                long j2 = this.c;
                if (yjfVar != null) {
                    yjfVar.a(lndVar);
                    return;
                } else {
                    sk.f(gg7Var.currentAccount, gg7Var.O0(Long.valueOf(j2)), lndVar);
                    return;
                }
            case 1:
                gg7 gg7Var2 = (gg7) this.b;
                jkd jkdVar = (jkd) this.d;
                ynd yndVar = (ynd) this.e;
                long j3 = this.c;
                bm6 bm6Var = gg7Var2.X;
                ConcurrentHashMap concurrentHashMap = gg7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = gg7Var2.U;
                gg7Var2.o4(jkdVar.users, false);
                gg7Var2.h4(jkdVar.chats, false);
                gg7Var2.o4(yndVar.users, false);
                gg7Var2.h4(yndVar.chats, false);
                qub qubVar = gg7Var2.v2;
                if (qubVar != null) {
                    long j4 = qubVar.id;
                    if (j4 < 0) {
                        iqb O0 = gg7Var2.O0(Long.valueOf(-j4));
                        if (gd2.r0(O0) || O0.restricted) {
                            gg7Var2.v4(gg7Var2.v2);
                        }
                    } else {
                        gg7Var2.v4(qubVar);
                    }
                }
                qub qubVar2 = yndVar.dialogs.get(0);
                gg7Var2.v2 = qubVar2;
                qubVar2.id = j3;
                qubVar2.folder_id = 0;
                if (nth.x(qubVar2)) {
                    LongSparseIntArray longSparseIntArray = gg7Var2.U0;
                    qub qubVar3 = gg7Var2.v2;
                    longSparseIntArray.put(-qubVar3.id, qubVar3.pts);
                }
                Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(gg7Var2.v2.id));
                if (num == null) {
                    num = r12;
                }
                concurrentHashMap2.put(Long.valueOf(gg7Var2.v2.id), Integer.valueOf(Math.max(num.intValue(), gg7Var2.v2.read_inbox_max_id)));
                Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(gg7Var2.v2.id));
                concurrentHashMap.put(Long.valueOf(gg7Var2.v2.id), Integer.valueOf(Math.max((num2 != null ? num2 : 0).intValue(), gg7Var2.v2.read_outbox_max_id)));
                gg7Var2.W.k(j3, gg7Var2.v2);
                if (!yndVar.messages.isEmpty()) {
                    bm6 bm6Var2 = new bm6();
                    bm6 bm6Var3 = new bm6();
                    for (int i = 0; i < yndVar.users.size(); i++) {
                        s8d s8dVar = yndVar.users.get(i);
                        bm6Var2.k(s8dVar.id, s8dVar);
                    }
                    for (int i2 = 0; i2 < yndVar.chats.size(); i2++) {
                        iqb iqbVar = yndVar.chats.get(i2);
                        bm6Var3.k(iqbVar.id, iqbVar);
                    }
                    z77 z77Var = new z77(gg7Var2.currentAccount, yndVar.messages.get(0), bm6Var2, bm6Var3, false, true);
                    ArrayList arrayList = (ArrayList) bm6Var.f(j3);
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    if (arrayList.size() > 0 && arrayList.get(0) != null && ((z77) arrayList.get(0)).L2() && ((z77) arrayList.get(0)).i1() != z77Var.i1()) {
                        arrayList.clear();
                    }
                    arrayList.add(z77Var);
                    bm6Var.k(j3, arrayList);
                    qub qubVar4 = gg7Var2.v2;
                    if (qubVar4.last_message_date == 0) {
                        qubVar4.last_message_date = z77Var.k.date;
                    }
                    gg7Var2.o4.f(j3);
                }
                gg7Var2.m5(null);
                gg7Var2.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 2:
                e50 e50Var = (e50) this.b;
                b50 b50Var = (b50) this.d;
                long j5 = this.c;
                byte[] bArr2 = (byte[]) this.e;
                if (e50Var.G == 7) {
                    long length = b50Var.b.length();
                    e50Var.a(b50Var, length);
                    synchronized (e50Var.l) {
                        if (b50Var.d && !b50Var.e) {
                            b50Var.e = true;
                            e50Var.k.execute(new t40(e50Var, b50Var, length, j5, (byte) 1));
                            e50Var.C = new i40(b50Var.b, j5, bArr2);
                            e50Var.u(8);
                            uh2 uh2Var = e50Var.f;
                            i40 i40Var = e50Var.C;
                            MediaController mediaController = ((pr6) uh2Var.b).a;
                            ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                            mediaController.n(i40Var);
                            e50Var.c();
                            e50Var.v();
                            e50Var.m("completed");
                        }
                    }
                    return;
                }
                return;
            case 3:
                q11 q11Var = (q11) this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                k01 k01Var = (k01) this.e;
                long j6 = this.c;
                if (arrayList2 != null && (s09Var = q11Var.f) != null && (kv9Var = ((qv9) s09Var.b).d) != null) {
                    kv9Var.onStreamChannels(arrayList2);
                }
                k01Var.a(j6);
                return;
            case 4:
                ((CameraController) this.b).lambda$finishRecordingVideo$15((File) this.d, (Bitmap) this.e, this.c);
                return;
            case 5:
                s12 s12Var = (s12) this.b;
                long j7 = this.c;
                wu1 wu1Var = (wu1) this.d;
                wue wueVar = (wue) this.e;
                Context context = s12Var.getContext();
                int i3 = s12Var.Q2;
                ha7 ha7Var = wu1Var.D5;
                if (ha7Var == null) {
                    ha7Var = ha7.a();
                }
                new ga7(context, i3, j7, ha7Var, wu1Var, wueVar, 0, new mw1(s12Var, wu1Var, (byte) 3)).show();
                return;
            case 6:
                sq sqVar = (sq) this.b;
                z77 z77Var2 = (z77) this.d;
                long j8 = this.c;
                e0d e0dVar = (e0d) this.e;
                boolean u3 = z77Var2.u3();
                wu1 wu1Var2 = (wu1) sqVar.a;
                e9b.a(wu1Var2.getCurrentAccount(), j8, z77Var2, e0dVar);
                ArrayList arrayList3 = new ArrayList();
                z77Var2.M1 = true;
                arrayList3.add(z77Var2);
                wu1Var2.getMessagesStorage().a.b(new sa2(sqVar, arrayList3, b4));
                if (!u3 && z77Var2.u3() && z77Var2.D == 24) {
                    wu1Var2.wd(arrayList3, true);
                    return;
                } else {
                    wu1Var2.wd(arrayList3, false);
                    return;
                }
            case 7:
                jl3 jl3Var = (jl3) this.b;
                mf7 mf7Var = (mf7) this.d;
                qub qubVar5 = (qub) this.e;
                long j9 = this.c;
                int i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (mf7Var != null) {
                    LongSparseIntArray longSparseIntArray2 = mf7Var.j;
                    if (jl3Var.P3(qubVar5)) {
                        int size = longSparseIntArray2.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            i4 = Math.min(i4, longSparseIntArray2.valueAt(i5));
                        }
                        i4 -= jl3Var.T2;
                    }
                }
                int i6 = i4;
                TLRPC.EncryptedChat c1 = nth.B(j9) ? jl3Var.getMessagesController().c1(Integer.valueOf((int) (4294967295L & j9))) : null;
                UndoView D3 = jl3Var.D3();
                if (D3 != null) {
                    if (jl3Var.P3(qubVar5)) {
                        jl3Var.T4(j9, false, mf7Var, i6, true);
                        D3.k(0L, 79, 1, 1600, null, null);
                    } else {
                        jl3Var.T4(j9, true, mf7Var, i6, true);
                        D3.k(0L, 78, 1, 1600, null, null);
                        if (mf7Var != null) {
                            ArrayList arrayList4 = mf7Var.h;
                            if (c1 != null) {
                                if (!arrayList4.contains(Long.valueOf(c1.user_id))) {
                                    mf7Var.h.add(Long.valueOf(c1.user_id));
                                }
                            } else if (!arrayList4.contains(Long.valueOf(j9))) {
                                mf7Var.h.add(Long.valueOf(j9));
                            }
                        }
                    }
                    if (mf7Var != null) {
                        yh4.H0(mf7Var, mf7Var.g, mf7Var.b, mf7Var.c, mf7Var.n, mf7Var.m, mf7Var.h, mf7Var.i, mf7Var.j, false, false, true, true, false, jl3Var, null);
                    }
                    jl3Var.getMessagesController().C4(jl3Var.b3, 0L, null);
                    jl3Var.z5(true);
                    if (jl3Var.i0 != null) {
                        int i7 = 0;
                        while (true) {
                            il3[] il3VarArr = jl3Var.i0;
                            if (i7 < il3VarArr.length) {
                                il3VarArr[i7].d.L = false;
                                i7++;
                            }
                        }
                    }
                    int i8 = gg7.A5;
                    jl3Var.Q5(196608, true);
                    return;
                }
                return;
            case 8:
                c cVar = (c) this.b;
                sud[] sudVarArr = (sud[]) this.d;
                long j10 = this.c;
                p pVar = (p) this.e;
                int i9 = 0;
                byte[] bArr3 = null;
                while (true) {
                    try {
                        if (i9 < sudVarArr.length) {
                            byte[] copyOfRange = Arrays.copyOfRange(sudVarArr[i9].data, 0, 32);
                            byte[] bArr4 = sudVarArr[i9].data;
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
                            v75Var = new v75(bArr3);
                            try {
                                Arrays.fill(bArr3, (byte) 0);
                                byte[] secretPhraseToPublicKey = WalletEngine2.secretPhraseToPublicKey(v75Var);
                                acd acdVar = cVar.e;
                                byte[] bArr8 = acdVar instanceof bcd ? ((bcd) acdVar).public_key : null;
                                if (secretPhraseToPublicKey != null && bArr8 != null && Arrays.equals(secretPhraseToPublicKey, bArr8)) {
                                    Arrays.fill(bArr3, (byte) 0);
                                    c.V("getSecretPhrase, received the phrase!");
                                    pVar.a(v75Var, null);
                                    return;
                                }
                                c.o("getSecretPhrase: mnemonic public key doesn't match one from server: server=" + Utilities.f(bArr8) + " derived=" + Utilities.f(secretPhraseToPublicKey));
                                v75Var.close();
                                pVar.a(null, "WALLET_WORDS_DONT_MATCH");
                                b = 0;
                            } catch (Throwable th3) {
                                th = th3;
                                if (v75Var != null) {
                                    try {
                                        v75Var.close();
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
                        v75Var = null;
                    }
                }
                Arrays.fill(bArr3, b);
                return;
            case 9:
                l85 l85Var = (l85) this.b;
                yjf yjfVar2 = (yjf) this.d;
                long j11 = this.c;
                String str = (String) this.e;
                if (yjfVar2 != null) {
                    if (j11 != l85Var.l()) {
                        str = "STORAGE_CANCELED";
                    }
                    yjfVar2.a(str);
                    return;
                }
                return;
            case 10:
                l85 l85Var2 = (l85) this.b;
                v75 v75Var2 = (v75) this.e;
                try {
                    new qbf((Object) l85Var2, this.d, this.c, (byte) 4).a(v75Var2);
                    if (v75Var2 != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (v75Var2 != null) {
                        v75Var2.close();
                    }
                }
            case 11:
                rd5 rd5Var = (rd5) this.b;
                long j12 = this.c;
                bf[] bfVarArr = (bf[]) this.d;
                s8d s8dVar2 = (s8d) this.e;
                ed2 ed2Var = rd5Var.S2;
                if (ed2Var == null || rd5Var.k2) {
                    return;
                }
                ed2Var.a(j12);
                rd5Var.y0(true);
                gh5 gh5Var = rd5Var.x3;
                if (gh5Var != null) {
                    gh5Var.dismiss();
                }
                try {
                    bfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                bfVarArr[0] = null;
                rd5Var.Y0().k(0L, 34, s8dVar2, rd5Var.R2, null, null);
                return;
            case 12:
                TLObject tLObject = (TLObject) this.d;
                gg7 gg7Var3 = (gg7) this.b;
                long j13 = this.c;
                vv5 vv5Var = (vv5) this.e;
                String str2 = LaunchActivity.I1;
                if (!(tLObject instanceof htd)) {
                    vv5Var.run();
                    return;
                }
                htd htdVar = (htd) tLObject;
                gg7Var3.o4(htdVar.users, false);
                gg7Var3.S1().c0(j13, htdVar.stories);
                vv5Var.run();
                return;
            case 13:
                re2 re2Var = (re2) this.b;
                LaunchActivity launchActivity = (LaunchActivity) re2Var.h;
                String str3 = (String) this.d;
                long j14 = this.c;
                e eVar = (e) this.e;
                if (str3 != null) {
                    l5 a = l5.a(launchActivity.S);
                    int i11 = a.a;
                    long j15 = -j14;
                    if (gg7.w1(i11).i1(j15, false, null) != null) {
                        iqb O02 = gg7.w1(i11).O0(Long.valueOf(j15));
                        gg7.w1(i11).n1(j14);
                        pei.l(O02, null, false, Boolean.valueOf(!r1.b.rtmp_stream), launchActivity, eVar, a);
                        return;
                    }
                    lqb P0 = gg7.w1(i11).P0(j15);
                    if (P0 != null) {
                        if (P0.call != null) {
                            gg7.w1(i11).i1(j15, true, new j56(re2Var, a, j14, eVar, (byte) 0));
                            return;
                        } else {
                            if (eVar.getParentActivity() != null) {
                                os2.v(null, 2131748794, j41.b0(eVar), R.raw.linkbroken, 36);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 14:
                cw6 cw6Var = (cw6) this.b;
                tze tzeVar = (tze) this.d;
                long j16 = this.c;
                ArrayList arrayList5 = (ArrayList) this.e;
                uze.a(tzeVar);
                cw6Var.getNotificationCenter().k(58, Long.valueOf(j16), arrayList5, null);
                return;
            case 15:
                gg7 gg7Var4 = (gg7) this.b;
                long j17 = this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                ghd ghdVar = (ghd) this.e;
                gg7Var4.W0.e(j17);
                if (arrayList6 != null) {
                    c = 0;
                    gg7Var4.E5(0, -j17, arrayList6);
                    gg7Var4.getNotificationCenter().k(3, new Object[0]);
                } else {
                    c = 0;
                }
                ws7 notificationCenter = gg7Var4.getNotificationCenter();
                Long valueOf = Long.valueOf(j17);
                Long valueOf2 = Long.valueOf(ghdVar.participant.inviter_id);
                Object[] objArr = new Object[2];
                objArr[c] = valueOf;
                objArr[1] = valueOf2;
                notificationCenter.k(ws7.v1, objArr);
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
                c69 c69Var = (c69) this.b;
                wi7 wi7Var = (wi7) this.d;
                long j18 = this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                try {
                    SQLiteDatabase sQLiteDatabase2 = wi7Var.b;
                    SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT topic_id, name, order_value, count FROM business_replies ORDER BY order_value ASC", new Object[0]);
                    while (queryFinalized.next()) {
                        try {
                            try {
                                try {
                                    b69 b69Var = new b69();
                                    b69Var.a = queryFinalized.intValue(0);
                                    b69Var.b = queryFinalized.stringValue(1);
                                    b69Var.c = queryFinalized.intValue(2);
                                    b69Var.f = queryFinalized.intValue(3);
                                    arrayList7.add(b69Var);
                                } catch (Exception e) {
                                    e = e;
                                    sQLiteCursor = queryFinalized;
                                    z = true;
                                    try {
                                        qe4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        pm.h3(new li7(c69Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 19));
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
                            b69 b69Var2 = (b69) arrayList7.get(i12);
                            boolean z3 = z2;
                            sQLiteCursor2 = queryFinalized;
                            int i13 = i12;
                            try {
                                Object[] objArr2 = new Object[1];
                                objArr2[z3 ? 1 : 0] = Integer.valueOf(b69Var2.a);
                                queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", objArr2);
                                if (!queryFinalized.next() || (byteBufferValue = queryFinalized.byteBufferValue(z3 ? 1 : 0)) == null) {
                                    sQLiteDatabase = sQLiteDatabase2;
                                    j = j18;
                                } else {
                                    fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z3), z3);
                                    sQLiteDatabase = sQLiteDatabase2;
                                    TLdeserialize.send_state = queryFinalized.intValue(1);
                                    kvd.b(TLdeserialize, byteBufferValue, j18);
                                    byteBufferValue.reuse();
                                    TLdeserialize.id = queryFinalized.intValue(2);
                                    TLdeserialize.date = queryFinalized.intValue(3);
                                    TLdeserialize.flags |= TLObject.FLAG_30;
                                    TLdeserialize.quick_reply_shortcut_id = queryFinalized.intValue(4);
                                    TLdeserialize.ttl = queryFinalized.intValue(5);
                                    wi7.d(TLdeserialize, arrayList10, arrayList11, null);
                                    j = j18;
                                    z77 z77Var3 = new z77(c69Var.a, TLdeserialize, false, true);
                                    b69Var2.e = z77Var3;
                                    b69Var2.d = TLdeserialize.id;
                                    z77Var3.s0(false);
                                    b69Var2.e.l(b69Var2.a, b69Var2.b);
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
                                qe4.g(e, z);
                                if (sQLiteCursor != null) {
                                }
                                pm.h3(new li7(c69Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 19));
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
                        wi7Var.T(TextUtils.join(",", arrayList11), arrayList9);
                    }
                    if (!arrayList10.isEmpty()) {
                        wi7Var.o0(arrayList10, arrayList8, false);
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
                pm.h3(new li7(c69Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 19));
                return;
        }
    }

    public /* synthetic */ dd7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ dd7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ dd7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public /* synthetic */ dd7(TLObject tLObject, gg7 gg7Var, long j, vv5 vv5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = gg7Var;
        this.c = j;
        this.e = vv5Var;
    }
}
