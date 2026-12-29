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
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class qh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ qh7(fb5 fb5Var, pa5 pa5Var, ubf ubfVar, long j) {
        this.a = (byte) 10;
        this.b = fb5Var;
        this.e = pa5Var;
        this.d = ubfVar;
        this.c = j;
    }

    private final void a() {
        mk7 mk7Var = (mk7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        bxb O0 = mk7Var.O0(Long.valueOf(this.c));
        if (O0.usernames != null) {
            for (int i = 0; i < O0.usernames.size(); i++) {
                a4d a4dVar = O0.usernames.get(i);
                if (a4dVar != null && a4dVar.editable) {
                    a4dVar.username = str;
                    break;
                }
            }
        }
        ArrayList<a4d> arrayList = O0.usernames;
        if (arrayList == null || arrayList.size() >= 1) {
            if (O0.usernames == null) {
                O0.usernames = new ArrayList<>();
            }
            a4d a4dVar2 = new a4d();
            a4dVar2.username = str;
            a4dVar2.active = true;
            a4dVar2.editable = true;
            O0.usernames.add(0, a4dVar2);
        } else {
            O0.username = str;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(O0);
        mk7Var.getMessagesStorage().s1(null, arrayList2, true, true);
        mk7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
        runnable.run();
    }

    private final void b() {
        mk7 mk7Var = (mk7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = mk7Var.a0;
        sp6 sp6Var = mk7Var.M1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) sp6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                sp6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) mk7Var.X.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                dc7 dc7Var = (dc7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        dc7 dc7Var2 = (dc7) arrayList2.get(i2);
                        if (dc7Var.j1() == dc7Var2.j1()) {
                            arrayList4.set(i, dc7Var2);
                            if (dc7Var2.k.peer_id.channel_id == 0) {
                                dc7 dc7Var3 = (dc7) sparseArray.get(dc7Var2.j1());
                                sparseArray.remove(dc7Var2.j1());
                                if (dc7Var3 != null) {
                                    sparseArray.put(dc7Var3.j1(), dc7Var3);
                                }
                            }
                            mk7Var.getNotificationCenter().k(ex7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        mk7Var.getNotificationCenter().k(ex7.o0, Long.valueOf(j), arrayList2);
    }

    private final void c() {
        mk7 mk7Var = (mk7) this.b;
        TLObject tLObject = (TLObject) this.d;
        u86 u86Var = (u86) this.e;
        long j = this.c;
        if (tLObject != null) {
            ijd ijdVar = (ijd) tLObject;
            mk7Var.o4(ijdVar.users, false);
            mk7Var.h4(ijdVar.chats, false);
            oe2 oe2Var = new oe2();
            oe2Var.v(mk7Var.getAccountInstance(), j, ijdVar);
            mk7Var.i1.k(ijdVar.call.id, oe2Var);
            mk7Var.j1.k(j, oe2Var);
            mk7Var.getNotificationCenter().k(ex7.x2, Long.valueOf(j), Long.valueOf(ijdVar.call.id), Boolean.FALSE);
            if (u86Var != null) {
                u86Var.run();
            }
        }
        mk7Var.r1.remove(Long.valueOf(j));
    }

    private final void d() {
        long j;
        cn7 cn7Var = (cn7) this.b;
        iic iicVar = (iic) this.d;
        iic iicVar2 = (iic) this.e;
        sp6 sp6Var = new sp6();
        sp6 sp6Var2 = new sp6();
        if (iicVar.results != null && iicVar.reactions_as_tags) {
            for (int i = 0; i < iicVar.results.size(); i++) {
                af9 e = af9.e(iicVar.results.get(i).reaction);
                sp6Var.k(e.h, e);
            }
        }
        if (iicVar2 != null && iicVar2.results != null && iicVar2.reactions_as_tags) {
            for (int i2 = 0; i2 < iicVar2.results.size(); i2++) {
                af9 e2 = af9.e(iicVar2.results.get(i2).reaction);
                sp6Var2.k(e2.h, e2);
            }
        }
        int i3 = 0;
        boolean z = false;
        while (true) {
            int m = sp6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = sp6Var.j(i3);
            af9 af9Var = (af9) sp6Var.n(i3);
            if (!sp6Var2.d(j2)) {
                z = cn7Var.getMessagesController().L5(j, af9Var, false) || z;
            }
            i3++;
        }
        for (int i4 = 0; i4 < sp6Var2.m(); i4++) {
            long j3 = sp6Var2.j(i4);
            af9 af9Var2 = (af9) sp6Var2.n(i4);
            if (!sp6Var.d(j3)) {
                z = cn7Var.getMessagesController().L5(j, af9Var2, true) || z;
            }
        }
        if (z) {
            if (j != 0) {
                cn7Var.getMessagesController().J5(0L);
            }
            cn7Var.getMessagesController().J5(j);
        }
    }

    private final void e() {
        cn7 cn7Var = (cn7) this.b;
        cn7Var.getMessagesController().J((q0c) this.d, (g8c) this.e, this.c);
    }

    private final void f() {
        cn7 cn7Var = (cn7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        cn7Var.getFileLoader().h(arrayList);
        cn7Var.getMessagesController().w3(arrayList2, this.c);
    }

    private final void g() {
        cn7 cn7Var = (cn7) this.b;
        bxb[] bxbVarArr = (bxb[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        bxbVarArr[0] = cn7Var.R(this.c);
        countDownLatch.countDown();
    }

    private final void h() {
        cn7 cn7Var = (cn7) this.b;
        k2d[] k2dVarArr = (k2d[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        k2dVarArr[0] = cn7Var.k0(this.c);
        countDownLatch.countDown();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r5 == null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void i() {
        cn7 cn7Var = (cn7) this.b;
        long j = this.c;
        Boolean[] boolArr = (Boolean[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = cn7Var.b.queryFinalized("SELECT date FROM dialogs WHERE did = " + j, new Object[0]);
                boolArr[0] = Boolean.valueOf(sQLiteCursor.next());
            } catch (Exception e) {
                cn7Var.p(e, true);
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
        cn7 cn7Var = (cn7) this.b;
        long j = this.c;
        Integer[] numArr = (Integer[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        cn7Var.getClass();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = cn7Var.b.queryFinalized("SELECT pts FROM dialogs WHERE did = " + (-j), new Object[0]);
                if (sQLiteCursor.next()) {
                    numArr[0] = Integer.valueOf(sQLiteCursor.intValue(0));
                }
            } catch (Exception e) {
                cn7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            try {
                countDownLatch.countDown();
            } catch (Exception e2) {
                cn7Var.p(e2, true);
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void k() {
        cn7 cn7Var = (cn7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                cn7Var.X(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    cn7Var.o0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                cn7Var.p(e, true);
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
        sp6 sp6Var;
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
        cn7 cn7Var = (cn7) this.b;
        long j = this.c;
        gmc gmcVar = (gmc) this.d;
        jmc jmcVar = (jmc) this.e;
        boolean z = true;
        SQLiteCursor sQLiteCursor3 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = cn7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT uid, mid FROM polls_v2 WHERE id = " + j, new Object[0]);
                sp6 sp6Var2 = null;
                while (queryFinalized2.next()) {
                    try {
                        try {
                            try {
                                long longValue = queryFinalized2.longValue(0);
                                if (sp6Var2 == null) {
                                    sp6Var2 = new sp6();
                                }
                                ArrayList arrayList2 = (ArrayList) sp6Var2.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    sp6Var2.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized2.intValue(1)));
                            } catch (Exception e) {
                                e = e;
                                sQLiteCursor3 = queryFinalized2;
                                cn7Var.p(e, z);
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
                if (sp6Var2 != null) {
                    cn7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = cn7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast2 = cn7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                    int m = sp6Var2.m();
                    for (int i8 = 0; i8 < m; i8++) {
                        long j2 = sp6Var2.j(i8);
                        ArrayList arrayList3 = (ArrayList) sp6Var2.n(i8);
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Integer num = (Integer) arrayList3.get(i9);
                            SQLitePreparedStatement sQLitePreparedStatement5 = executeFast;
                            int i10 = size;
                            int i11 = 0;
                            boolean z2 = false;
                            while (i11 < 2) {
                                SQLiteDatabase sQLiteDatabase2 = cn7Var.b;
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
                                            cn7Var.p(e, z);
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
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(r6), r6);
                                        sQLitePreparedStatement4 = executeFast2;
                                        i7 = m;
                                        TLdeserialize.readAttachPath(byteBufferValue, cn7Var.getUserConfig().n);
                                        byteBufferValue.reuse();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                            if (gmcVar != null) {
                                                tL_messageMediaPoll.poll = gmcVar;
                                            }
                                            if (jmcVar != null) {
                                                dc7.t6(tL_messageMediaPoll, jmcVar);
                                            }
                                            dc7.G5(TLdeserialize);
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
                                SQLiteDatabase sQLiteDatabase3 = cn7Var.b;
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
                    SQLitePreparedStatement executeFast3 = cn7Var.b.executeFast("UPDATE media_v4 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast4 = cn7Var.b.executeFast("UPDATE media_topics SET data = ? WHERE mid = ? AND uid = ? AND topic_id = ?");
                    int m2 = sp6Var2.m();
                    SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                    int i15 = 0;
                    while (i15 < m2) {
                        try {
                            long j3 = sp6Var2.j(i15);
                            ArrayList arrayList4 = (ArrayList) sp6Var2.n(i15);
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
                                            SQLiteDatabase sQLiteDatabase4 = cn7Var.b;
                                            if (z3) {
                                                Locale locale5 = Locale.US;
                                                sQLitePreparedStatement = executeFast4;
                                                StringBuilder sb2 = new StringBuilder();
                                                sp6Var = sp6Var2;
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
                                                sp6Var = sp6Var2;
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
                                                        TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                                        arrayList = arrayList4;
                                                        i5 = size2;
                                                        TLdeserialize2.readAttachPath(byteBufferValue2, cn7Var.getUserConfig().n);
                                                        byteBufferValue2.reuse();
                                                        TLRPC.MessageMedia messageMedia2 = TLdeserialize2.media;
                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                            TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                            if (gmcVar != null) {
                                                                tL_messageMediaPoll2.poll = gmcVar;
                                                            }
                                                            if (jmcVar != null) {
                                                                dc7.t6(tL_messageMediaPoll2, jmcVar);
                                                            }
                                                            dc7.G5(TLdeserialize2);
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
                                                        sp6Var2 = sp6Var;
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
                                                sp6Var2 = sp6Var;
                                                m2 = i;
                                                arrayList4 = arrayList;
                                                i15 = i3;
                                                size2 = i5;
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor7 = queryFinalized2;
                                                sQLiteCursor3 = sQLiteCursor7;
                                                z = true;
                                                cn7Var.p(e, z);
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
                                    sp6Var2 = sp6Var2;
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
                            sp6Var2 = sp6Var2;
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
                    cn7Var.b.commitTransaction();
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
        bw6 bw6Var = (bw6) this.e;
        Drawable[] drawableArr = PhotoViewer.m9;
        long j = this.c;
        k3f k3fVar = new k3f(photoViewer, str, bw6Var, j);
        if (photoViewer.H2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.G2.getWidth(), photoViewer.G2.getHeight(), Bitmap.Config.ARGB_8888);
            nm.B0(photoViewer.G2, createBitmap, new oc8(k3fVar, createBitmap, (byte) 11));
            return;
        }
        TextureView textureView = photoViewer.F2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.F2.getHeight());
        if (bitmap == null) {
            k3fVar.a(oha.r(bw6Var.I, j, null, true));
        } else {
            k3fVar.a(bitmap);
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
        o79 o79Var;
        j1a j1aVar;
        pa5 pa5Var;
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
                mk7 mk7Var = (mk7) this.b;
                ubf ubfVar = (ubf) this.d;
                efd efdVar = (efd) this.e;
                long j2 = this.c;
                if (ubfVar != null) {
                    ubfVar.a(efdVar);
                    return;
                } else {
                    qk.f(mk7Var.currentAccount, mk7Var.O0(Long.valueOf(j2)), efdVar);
                    return;
                }
            case 1:
                mk7 mk7Var2 = (mk7) this.b;
                ecd ecdVar = (ecd) this.d;
                ofd ofdVar = (ofd) this.e;
                long j3 = this.c;
                sp6 sp6Var = mk7Var2.X;
                ConcurrentHashMap concurrentHashMap = mk7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = mk7Var2.U;
                mk7Var2.o4(ecdVar.users, false);
                mk7Var2.h4(ecdVar.chats, false);
                mk7Var2.o4(ofdVar.users, false);
                mk7Var2.h4(ofdVar.chats, false);
                g0c g0cVar = mk7Var2.v2;
                if (g0cVar != null) {
                    long j4 = g0cVar.id;
                    if (j4 < 0) {
                        bxb O0 = mk7Var2.O0(Long.valueOf(-j4));
                        if (qe2.r0(O0) || O0.restricted) {
                            mk7Var2.v4(mk7Var2.v2);
                        }
                    } else {
                        mk7Var2.v4(g0cVar);
                    }
                }
                g0c g0cVar2 = ofdVar.dialogs.get(0);
                mk7Var2.v2 = g0cVar2;
                g0cVar2.id = j3;
                g0cVar2.folder_id = 0;
                if (gj3.x(g0cVar2)) {
                    LongSparseIntArray longSparseIntArray = mk7Var2.U0;
                    g0c g0cVar3 = mk7Var2.v2;
                    longSparseIntArray.put(-g0cVar3.id, g0cVar3.pts);
                }
                Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(mk7Var2.v2.id));
                if (num == null) {
                    num = r12;
                }
                concurrentHashMap2.put(Long.valueOf(mk7Var2.v2.id), Integer.valueOf(Math.max(num.intValue(), mk7Var2.v2.read_inbox_max_id)));
                Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(mk7Var2.v2.id));
                concurrentHashMap.put(Long.valueOf(mk7Var2.v2.id), Integer.valueOf(Math.max((num2 != null ? num2 : 0).intValue(), mk7Var2.v2.read_outbox_max_id)));
                mk7Var2.W.k(j3, mk7Var2.v2);
                if (!ofdVar.messages.isEmpty()) {
                    sp6 sp6Var2 = new sp6();
                    sp6 sp6Var3 = new sp6();
                    for (int i = 0; i < ofdVar.users.size(); i++) {
                        k2d k2dVar = ofdVar.users.get(i);
                        sp6Var2.k(k2dVar.id, k2dVar);
                    }
                    for (int i2 = 0; i2 < ofdVar.chats.size(); i2++) {
                        bxb bxbVar = ofdVar.chats.get(i2);
                        sp6Var3.k(bxbVar.id, bxbVar);
                    }
                    dc7 dc7Var = new dc7(mk7Var2.currentAccount, ofdVar.messages.get(0), sp6Var2, sp6Var3, false, true);
                    ArrayList arrayList = (ArrayList) sp6Var.f(j3);
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    if (arrayList.size() > 0 && arrayList.get(0) != null && ((dc7) arrayList.get(0)).L2() && ((dc7) arrayList.get(0)).i1() != dc7Var.i1()) {
                        arrayList.clear();
                    }
                    arrayList.add(dc7Var);
                    sp6Var.k(j3, arrayList);
                    g0c g0cVar4 = mk7Var2.v2;
                    if (g0cVar4.last_message_date == 0) {
                        g0cVar4.last_message_date = dc7Var.k.date;
                    }
                    mk7Var2.o4.f(j3);
                }
                mk7Var2.m5(null);
                mk7Var2.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 2:
                j50 j50Var = (j50) this.b;
                g50 g50Var = (g50) this.d;
                long j5 = this.c;
                byte[] bArr2 = (byte[]) this.e;
                if (j50Var.G == 7) {
                    long length = g50Var.b.length();
                    j50Var.a(g50Var, length);
                    synchronized (j50Var.l) {
                        if (g50Var.d && !g50Var.e) {
                            g50Var.e = true;
                            j50Var.k.execute(new y40(j50Var, g50Var, length, j5, (byte) 1));
                            j50Var.C = new n40(g50Var.b, j5, bArr2);
                            j50Var.u(8);
                            gj2 gj2Var = j50Var.f;
                            n40 n40Var = j50Var.C;
                            MediaController mediaController = ((mv6) gj2Var.b).a;
                            ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                            mediaController.n(n40Var);
                            j50Var.c();
                            j50Var.v();
                            j50Var.m("completed");
                        }
                    }
                    return;
                }
                return;
            case 3:
                b21 b21Var = (b21) this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                v01 v01Var = (v01) this.e;
                long j6 = this.c;
                if (arrayList2 != null && (o79Var = b21Var.f) != null && (j1aVar = ((p1a) o79Var.b).d) != null) {
                    j1aVar.onStreamChannels(arrayList2);
                }
                v01Var.a(j6);
                return;
            case 4:
                ((CameraController) this.b).lambda$finishRecordingVideo$15((File) this.d, (Bitmap) this.e, this.c);
                return;
            case 5:
                w22 w22Var = (w22) this.b;
                long j7 = this.c;
                yv1 yv1Var = (yv1) this.d;
                ule uleVar = (ule) this.e;
                Context context = w22Var.getContext();
                int i3 = w22Var.Q2;
                ne7 ne7Var = yv1Var.D5;
                if (ne7Var == null) {
                    ne7Var = ne7.a();
                }
                new me7(context, i3, j7, ne7Var, yv1Var, uleVar, 0, new ox1(w22Var, yv1Var, (byte) 3)).show();
                return;
            case 6:
                zd2 zd2Var = (zd2) this.b;
                dc7 dc7Var2 = (dc7) this.d;
                long j8 = this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                boolean u3 = dc7Var2.u3();
                yv1 yv1Var2 = zd2Var.a;
                igb.a(yv1Var2.getCurrentAccount(), j8, dc7Var2, storyItem);
                ArrayList arrayList3 = new ArrayList();
                dc7Var2.M1 = true;
                arrayList3.add(dc7Var2);
                yv1Var2.getMessagesStorage().a.b(new ac2(zd2Var, arrayList3, b4));
                if (!u3 && dc7Var2.u3() && dc7Var2.D == 24) {
                    yv1Var2.wd(arrayList3, true);
                    return;
                } else {
                    yv1Var2.wd(arrayList3, false);
                    return;
                }
            case 7:
                an3 an3Var = (an3) this.b;
                sj7 sj7Var = (sj7) this.d;
                g0c g0cVar5 = (g0c) this.e;
                long j9 = this.c;
                int i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (sj7Var != null) {
                    LongSparseIntArray longSparseIntArray2 = sj7Var.j;
                    if (an3Var.P3(g0cVar5)) {
                        int size = longSparseIntArray2.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            i4 = Math.min(i4, longSparseIntArray2.valueAt(i5));
                        }
                        i4 -= an3Var.T2;
                    }
                }
                int i6 = i4;
                TLRPC.EncryptedChat c1 = gj3.B(j9) ? an3Var.getMessagesController().c1(Integer.valueOf((int) (4294967295L & j9))) : null;
                UndoView D3 = an3Var.D3();
                if (D3 != null) {
                    if (an3Var.P3(g0cVar5)) {
                        an3Var.T4(j9, false, sj7Var, i6, true);
                        D3.k(0L, 79, 1, 1600, null, null);
                    } else {
                        an3Var.T4(j9, true, sj7Var, i6, true);
                        D3.k(0L, 78, 1, 1600, null, null);
                        if (sj7Var != null) {
                            ArrayList arrayList4 = sj7Var.h;
                            if (c1 != null) {
                                if (!arrayList4.contains(Long.valueOf(c1.user_id))) {
                                    sj7Var.h.add(Long.valueOf(c1.user_id));
                                }
                            } else if (!arrayList4.contains(Long.valueOf(j9))) {
                                sj7Var.h.add(Long.valueOf(j9));
                            }
                        }
                    }
                    if (sj7Var != null) {
                        ik4.H0(sj7Var, sj7Var.g, sj7Var.b, sj7Var.c, sj7Var.n, sj7Var.m, sj7Var.h, sj7Var.i, sj7Var.j, false, false, true, true, false, an3Var, null);
                    }
                    an3Var.getMessagesController().C4(an3Var.b3, 0L, null);
                    an3Var.x5(true);
                    if (an3Var.i0 != null) {
                        int i7 = 0;
                        while (true) {
                            zm3[] zm3VarArr = an3Var.i0;
                            if (i7 < zm3VarArr.length) {
                                zm3VarArr[i7].d.L = false;
                                i7++;
                            }
                        }
                    }
                    int i8 = mk7.A5;
                    an3Var.O5(196608, true);
                    return;
                }
                return;
            case 8:
                c cVar = (c) this.b;
                uld[] uldVarArr = (uld[]) this.d;
                long j10 = this.c;
                p pVar = (p) this.e;
                int i9 = 0;
                byte[] bArr3 = null;
                while (true) {
                    try {
                        if (i9 < uldVarArr.length) {
                            byte[] copyOfRange = Arrays.copyOfRange(uldVarArr[i9].data, 0, 32);
                            byte[] bArr4 = uldVarArr[i9].data;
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
                            pa5Var = new pa5(bArr3);
                            try {
                                Arrays.fill(bArr3, (byte) 0);
                                byte[] secretPhraseToPublicKey = WalletEngine2.secretPhraseToPublicKey(pa5Var);
                                u4d u4dVar = cVar.e;
                                byte[] bArr8 = u4dVar instanceof v4d ? ((v4d) u4dVar).public_key : null;
                                if (secretPhraseToPublicKey != null && bArr8 != null && Arrays.equals(secretPhraseToPublicKey, bArr8)) {
                                    Arrays.fill(bArr3, (byte) 0);
                                    c.V("getSecretPhrase, received the phrase!");
                                    pVar.a(pa5Var, null);
                                    return;
                                }
                                c.o("getSecretPhrase: mnemonic public key doesn't match one from server: server=" + Utilities.f(bArr8) + " derived=" + Utilities.f(secretPhraseToPublicKey));
                                pa5Var.close();
                                pVar.a(null, "WALLET_WORDS_DONT_MATCH");
                                b = 0;
                            } catch (Throwable th3) {
                                th = th3;
                                if (pa5Var != null) {
                                    try {
                                        pa5Var.close();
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
                        pa5Var = null;
                    }
                }
                Arrays.fill(bArr3, b);
                return;
            case 9:
                fb5 fb5Var = (fb5) this.b;
                ubf ubfVar2 = (ubf) this.d;
                long j11 = this.c;
                String str = (String) this.e;
                if (ubfVar2 != null) {
                    if (j11 != fb5Var.l()) {
                        str = "STORAGE_CANCELED";
                    }
                    ubfVar2.a(str);
                    return;
                }
                return;
            case 10:
                fb5 fb5Var2 = (fb5) this.b;
                pa5 pa5Var2 = (pa5) this.e;
                try {
                    new i3f((Object) fb5Var2, this.d, this.c, (byte) 4).a(pa5Var2);
                    if (pa5Var2 != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (pa5Var2 != null) {
                        pa5Var2.close();
                    }
                }
            case 11:
                og5 og5Var = (og5) this.b;
                long j12 = this.c;
                ze[] zeVarArr = (ze[]) this.d;
                k2d k2dVar2 = (k2d) this.e;
                oe2 oe2Var = og5Var.S2;
                if (oe2Var == null || og5Var.k2) {
                    return;
                }
                oe2Var.a(j12);
                og5Var.z0(true);
                ik5 ik5Var = og5Var.x3;
                if (ik5Var != null) {
                    ik5Var.dismiss();
                }
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                zeVarArr[0] = null;
                og5Var.Y0().k(0L, 34, k2dVar2, og5Var.R2, null, null);
                return;
            case 12:
                TLObject tLObject = (TLObject) this.d;
                mk7 mk7Var3 = (mk7) this.b;
                long j13 = this.c;
                hz5 hz5Var = (hz5) this.e;
                String str2 = LaunchActivity.I1;
                if (!(tLObject instanceof nkd)) {
                    hz5Var.run();
                    return;
                }
                nkd nkdVar = (nkd) tLObject;
                mk7Var3.o4(nkdVar.users, false);
                mk7Var3.S1().c0(j13, nkdVar.stories);
                hz5Var.run();
                return;
            case 13:
                bg2 bg2Var = (bg2) this.b;
                LaunchActivity launchActivity = (LaunchActivity) bg2Var.h;
                String str3 = (String) this.d;
                long j14 = this.c;
                e eVar = (e) this.e;
                if (str3 != null) {
                    j5 a = j5.a(launchActivity.S);
                    int i11 = a.a;
                    long j15 = -j14;
                    if (mk7.w1(i11).i1(j15, false, null) != null) {
                        bxb O02 = mk7.w1(i11).O0(Long.valueOf(j15));
                        mk7.w1(i11).n1(j14);
                        ulf.l(O02, null, false, Boolean.valueOf(!r1.b.rtmp_stream), launchActivity, eVar, a);
                        return;
                    }
                    dxb P0 = mk7.w1(i11).P0(j15);
                    if (P0 != null) {
                        if (P0.call != null) {
                            mk7.w1(i11).i1(j15, true, new u86(bg2Var, a, j14, eVar, (byte) 0));
                            return;
                        } else {
                            if (eVar.getParentActivity() != null) {
                                eu2.v(null, 2131748794, v41.b0(eVar), R.raw.linkbroken, 36);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 14:
                zz6 zz6Var = (zz6) this.b;
                wqe wqeVar = (wqe) this.d;
                long j16 = this.c;
                ArrayList arrayList5 = (ArrayList) this.e;
                xqe.a(wqeVar);
                zz6Var.getNotificationCenter().k(58, Long.valueOf(j16), arrayList5, null);
                return;
            case 15:
                mk7 mk7Var4 = (mk7) this.b;
                long j17 = this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                e9d e9dVar = (e9d) this.e;
                mk7Var4.W0.e(j17);
                if (arrayList6 != null) {
                    c = 0;
                    mk7Var4.E5(0, -j17, arrayList6);
                    mk7Var4.getNotificationCenter().k(3, new Object[0]);
                } else {
                    c = 0;
                }
                ex7 notificationCenter = mk7Var4.getNotificationCenter();
                Long valueOf = Long.valueOf(j17);
                Long valueOf2 = Long.valueOf(e9dVar.participant.inviter_id);
                Object[] objArr = new Object[2];
                objArr[c] = valueOf;
                objArr[1] = valueOf2;
                notificationCenter.k(ex7.v1, objArr);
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
                jb9 jb9Var = (jb9) this.b;
                cn7 cn7Var = (cn7) this.d;
                long j18 = this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                try {
                    SQLiteDatabase sQLiteDatabase2 = cn7Var.b;
                    SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT topic_id, name, order_value, count FROM business_replies ORDER BY order_value ASC", new Object[0]);
                    while (queryFinalized.next()) {
                        try {
                            try {
                                try {
                                    ib9 ib9Var = new ib9();
                                    ib9Var.a = queryFinalized.intValue(0);
                                    ib9Var.b = queryFinalized.stringValue(1);
                                    ib9Var.c = queryFinalized.intValue(2);
                                    ib9Var.f = queryFinalized.intValue(3);
                                    arrayList7.add(ib9Var);
                                } catch (Exception e) {
                                    e = e;
                                    sQLiteCursor = queryFinalized;
                                    z = true;
                                    try {
                                        ug4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        nm.h3(new rm7(jb9Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 19));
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
                            ib9 ib9Var2 = (ib9) arrayList7.get(i12);
                            boolean z3 = z2;
                            sQLiteCursor2 = queryFinalized;
                            int i13 = i12;
                            try {
                                Object[] objArr2 = new Object[1];
                                objArr2[z3 ? 1 : 0] = Integer.valueOf(ib9Var2.a);
                                queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data, send_state, mid, date, topic_id, ttl FROM quick_replies_messages WHERE topic_id = ? ORDER BY mid ASC", objArr2);
                                if (!queryFinalized.next() || (byteBufferValue = queryFinalized.byteBufferValue(z3 ? 1 : 0)) == null) {
                                    sQLiteDatabase = sQLiteDatabase2;
                                    j = j18;
                                } else {
                                    TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z3), z3);
                                    sQLiteDatabase = sQLiteDatabase2;
                                    TLdeserialize.send_state = queryFinalized.intValue(1);
                                    TLdeserialize.readAttachPath(byteBufferValue, j18);
                                    byteBufferValue.reuse();
                                    TLdeserialize.id = queryFinalized.intValue(2);
                                    TLdeserialize.date = queryFinalized.intValue(3);
                                    TLdeserialize.flags |= TLObject.FLAG_30;
                                    TLdeserialize.quick_reply_shortcut_id = queryFinalized.intValue(4);
                                    TLdeserialize.ttl = queryFinalized.intValue(5);
                                    cn7.d(TLdeserialize, arrayList10, arrayList11, null);
                                    j = j18;
                                    dc7 dc7Var3 = new dc7(jb9Var.a, TLdeserialize, false, true);
                                    ib9Var2.e = dc7Var3;
                                    ib9Var2.d = TLdeserialize.id;
                                    dc7Var3.s0(false);
                                    ib9Var2.e.l(ib9Var2.a, ib9Var2.b);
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
                                ug4.g(e, z);
                                if (sQLiteCursor != null) {
                                }
                                nm.h3(new rm7(jb9Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 19));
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
                        cn7Var.T(TextUtils.join(",", arrayList11), arrayList9);
                    }
                    if (!arrayList10.isEmpty()) {
                        cn7Var.o0(arrayList10, arrayList8, false);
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
                nm.h3(new rm7(jb9Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 19));
                return;
        }
    }

    public /* synthetic */ qh7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ qh7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ qh7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public /* synthetic */ qh7(TLObject tLObject, mk7 mk7Var, long j, hz5 hz5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = mk7Var;
        this.c = j;
        this.e = hz5Var;
    }
}
