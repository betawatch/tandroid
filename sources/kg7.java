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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class kg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ kg7(db5 db5Var, oa5 oa5Var, d8f d8fVar, long j) {
        this.a = (byte) 10;
        this.b = db5Var;
        this.e = oa5Var;
        this.d = d8fVar;
        this.c = j;
    }

    private final void a() {
        gj7 gj7Var = (gj7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        tub O0 = gj7Var.O0(Long.valueOf(this.c));
        if (O0.usernames != null) {
            for (int i = 0; i < O0.usernames.size(); i++) {
                g1d g1dVar = O0.usernames.get(i);
                if (g1dVar != null && g1dVar.editable) {
                    g1dVar.username = str;
                    break;
                }
            }
        }
        ArrayList<g1d> arrayList = O0.usernames;
        if (arrayList == null || arrayList.size() >= 1) {
            if (O0.usernames == null) {
                O0.usernames = new ArrayList<>();
            }
            g1d g1dVar2 = new g1d();
            g1dVar2.username = str;
            g1dVar2.active = true;
            g1dVar2.editable = true;
            O0.usernames.add(0, g1dVar2);
        } else {
            O0.username = str;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(O0);
        gj7Var.getMessagesStorage().r1(null, arrayList2, true, true);
        gj7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
        runnable.run();
    }

    private final void b() {
        gj7 gj7Var = (gj7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = gj7Var.a0;
        xo6 xo6Var = gj7Var.M1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) xo6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                xo6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) gj7Var.X.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                xa7 xa7Var = (xa7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        xa7 xa7Var2 = (xa7) arrayList2.get(i2);
                        if (xa7Var.j1() == xa7Var2.j1()) {
                            arrayList4.set(i, xa7Var2);
                            if (xa7Var2.k.peer_id.channel_id == 0) {
                                xa7 xa7Var3 = (xa7) sparseArray.get(xa7Var2.j1());
                                sparseArray.remove(xa7Var2.j1());
                                if (xa7Var3 != null) {
                                    sparseArray.put(xa7Var3.j1(), xa7Var3);
                                }
                            }
                            gj7Var.getNotificationCenter().k(yv7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        gj7Var.getNotificationCenter().k(yv7.o0, Long.valueOf(j), arrayList2);
    }

    private final void c() {
        gj7 gj7Var = (gj7) this.b;
        TLObject tLObject = (TLObject) this.d;
        r86 r86Var = (r86) this.e;
        long j = this.c;
        if (tLObject != null) {
            ogd ogdVar = (ogd) tLObject;
            gj7Var.q4(ogdVar.users, false);
            gj7Var.j4(ogdVar.chats, false);
            ne2 ne2Var = new ne2();
            ne2Var.v(gj7Var.getAccountInstance(), j, ogdVar);
            gj7Var.i1.k(ogdVar.call.id, ne2Var);
            gj7Var.j1.k(j, ne2Var);
            gj7Var.getNotificationCenter().k(yv7.x2, Long.valueOf(j), Long.valueOf(ogdVar.call.id), Boolean.FALSE);
            if (r86Var != null) {
                r86Var.run();
            }
        }
        gj7Var.r1.remove(Long.valueOf(j));
    }

    private final void d() {
        long j;
        xl7 xl7Var = (xl7) this.b;
        qfc qfcVar = (qfc) this.d;
        qfc qfcVar2 = (qfc) this.e;
        xo6 xo6Var = new xo6();
        xo6 xo6Var2 = new xo6();
        if (qfcVar.results != null && qfcVar.reactions_as_tags) {
            for (int i = 0; i < qfcVar.results.size(); i++) {
                id9 e = id9.e(qfcVar.results.get(i).reaction);
                xo6Var.k(e.h, e);
            }
        }
        if (qfcVar2 != null && qfcVar2.results != null && qfcVar2.reactions_as_tags) {
            for (int i2 = 0; i2 < qfcVar2.results.size(); i2++) {
                id9 e2 = id9.e(qfcVar2.results.get(i2).reaction);
                xo6Var2.k(e2.h, e2);
            }
        }
        int i3 = 0;
        boolean z = false;
        while (true) {
            int m = xo6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = xo6Var.j(i3);
            id9 id9Var = (id9) xo6Var.n(i3);
            if (!xo6Var2.d(j2)) {
                z = xl7Var.getMessagesController().N5(j, id9Var, false) || z;
            }
            i3++;
        }
        for (int i4 = 0; i4 < xo6Var2.m(); i4++) {
            long j3 = xo6Var2.j(i4);
            id9 id9Var2 = (id9) xo6Var2.n(i4);
            if (!xo6Var.d(j3)) {
                z = xl7Var.getMessagesController().N5(j, id9Var2, true) || z;
            }
        }
        if (z) {
            if (j != 0) {
                xl7Var.getMessagesController().L5(0L);
            }
            xl7Var.getMessagesController().L5(j);
        }
    }

    private final void e() {
        xl7 xl7Var = (xl7) this.b;
        xl7Var.getMessagesController().J((iyb) this.d, (p5c) this.e, this.c);
    }

    private final void f() {
        xl7 xl7Var = (xl7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        xl7Var.getFileLoader().h(arrayList);
        xl7Var.getMessagesController().y3(arrayList2, this.c);
    }

    private final void g() {
        xl7 xl7Var = (xl7) this.b;
        tub[] tubVarArr = (tub[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        tubVarArr[0] = xl7Var.Q(this.c);
        countDownLatch.countDown();
    }

    private final void h() {
        xl7 xl7Var = (xl7) this.b;
        qzc[] qzcVarArr = (qzc[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        qzcVarArr[0] = xl7Var.j0(this.c);
        countDownLatch.countDown();
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r5 == null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void i() {
        xl7 xl7Var = (xl7) this.b;
        long j = this.c;
        Boolean[] boolArr = (Boolean[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = xl7Var.b.queryFinalized("SELECT date FROM dialogs WHERE did = " + j, new Object[0]);
                boolArr[0] = Boolean.valueOf(sQLiteCursor.next());
            } catch (Exception e) {
                xl7Var.p(e, true);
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
        xl7 xl7Var = (xl7) this.b;
        long j = this.c;
        Integer[] numArr = (Integer[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        xl7Var.getClass();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = xl7Var.b.queryFinalized("SELECT pts FROM dialogs WHERE did = " + (-j), new Object[0]);
                if (sQLiteCursor.next()) {
                    numArr[0] = Integer.valueOf(sQLiteCursor.intValue(0));
                }
            } catch (Exception e) {
                xl7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            try {
                countDownLatch.countDown();
            } catch (Exception e2) {
                xl7Var.p(e2, true);
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void k() {
        xl7 xl7Var = (xl7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                xl7Var.W(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    xl7Var.n0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                xl7Var.p(e, true);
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
        xo6 xo6Var;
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
        xl7 xl7Var = (xl7) this.b;
        long j = this.c;
        ojc ojcVar = (ojc) this.d;
        rjc rjcVar = (rjc) this.e;
        boolean z = true;
        SQLiteCursor sQLiteCursor3 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = xl7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT uid, mid FROM polls_v2 WHERE id = " + j, new Object[0]);
                xo6 xo6Var2 = null;
                while (queryFinalized2.next()) {
                    try {
                        try {
                            try {
                                long longValue = queryFinalized2.longValue(0);
                                if (xo6Var2 == null) {
                                    xo6Var2 = new xo6();
                                }
                                ArrayList arrayList2 = (ArrayList) xo6Var2.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    xo6Var2.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized2.intValue(1)));
                            } catch (Exception e) {
                                e = e;
                                sQLiteCursor3 = queryFinalized2;
                                xl7Var.p(e, z);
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
                if (xo6Var2 != null) {
                    xl7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = xl7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast2 = xl7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                    int m = xo6Var2.m();
                    for (int i8 = 0; i8 < m; i8++) {
                        long j2 = xo6Var2.j(i8);
                        ArrayList arrayList3 = (ArrayList) xo6Var2.n(i8);
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Integer num = (Integer) arrayList3.get(i9);
                            SQLitePreparedStatement sQLitePreparedStatement5 = executeFast;
                            int i10 = size;
                            int i11 = 0;
                            boolean z2 = false;
                            while (i11 < 2) {
                                SQLiteDatabase sQLiteDatabase2 = xl7Var.b;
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
                                            xl7Var.p(e, z);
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
                                        TLdeserialize.readAttachPath(byteBufferValue, xl7Var.getUserConfig().n);
                                        byteBufferValue.reuse();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                            if (ojcVar != null) {
                                                tL_messageMediaPoll.poll = ojcVar;
                                            }
                                            if (rjcVar != null) {
                                                xa7.s6(tL_messageMediaPoll, rjcVar);
                                            }
                                            xa7.F5(TLdeserialize);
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
                                SQLiteDatabase sQLiteDatabase3 = xl7Var.b;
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
                    SQLitePreparedStatement executeFast3 = xl7Var.b.executeFast("UPDATE media_v4 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast4 = xl7Var.b.executeFast("UPDATE media_topics SET data = ? WHERE mid = ? AND uid = ? AND topic_id = ?");
                    int m2 = xo6Var2.m();
                    SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                    int i15 = 0;
                    while (i15 < m2) {
                        try {
                            long j3 = xo6Var2.j(i15);
                            ArrayList arrayList4 = (ArrayList) xo6Var2.n(i15);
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
                                            SQLiteDatabase sQLiteDatabase4 = xl7Var.b;
                                            if (z3) {
                                                Locale locale5 = Locale.US;
                                                sQLitePreparedStatement = executeFast4;
                                                StringBuilder sb2 = new StringBuilder();
                                                xo6Var = xo6Var2;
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
                                                xo6Var = xo6Var2;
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
                                                        TLdeserialize2.readAttachPath(byteBufferValue2, xl7Var.getUserConfig().n);
                                                        byteBufferValue2.reuse();
                                                        TLRPC.MessageMedia messageMedia2 = TLdeserialize2.media;
                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                            TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                            if (ojcVar != null) {
                                                                tL_messageMediaPoll2.poll = ojcVar;
                                                            }
                                                            if (rjcVar != null) {
                                                                xa7.s6(tL_messageMediaPoll2, rjcVar);
                                                            }
                                                            xa7.F5(TLdeserialize2);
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
                                                        xo6Var2 = xo6Var;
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
                                                xo6Var2 = xo6Var;
                                                m2 = i;
                                                arrayList4 = arrayList;
                                                i15 = i3;
                                                size2 = i5;
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor7 = queryFinalized2;
                                                sQLiteCursor3 = sQLiteCursor7;
                                                z = true;
                                                xl7Var.p(e, z);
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
                                    xo6Var2 = xo6Var2;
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
                            xo6Var2 = xo6Var2;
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
                    xl7Var.b.commitTransaction();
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
        uu6 uu6Var = (uu6) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        long j = this.c;
        yze yzeVar = new yze(photoViewer, str, uu6Var, j);
        if (photoViewer.H2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.G2.getWidth(), photoViewer.G2.getHeight(), Bitmap.Config.ARGB_8888);
            nm.B0(photoViewer.G2, createBitmap, new nd8(yzeVar, createBitmap, (byte) 6));
            return;
        }
        TextureView textureView = photoViewer.F2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.F2.getHeight());
        if (bitmap == null) {
            yzeVar.a(vfa.r(uu6Var.I, j, null, true));
        } else {
            yzeVar.a(bitmap);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:208:0x0407, code lost:
    
        org.telegram.ui.Wallet.c.o("getSecretPhrase: couldn't decrypt " + r0 + " part");
        r5.a(null, "WALLET_PART_" + r0 + "_CANT_DECRYPT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x043a, code lost:
    
        if (r9 == null) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x043c, code lost:
    
        r0 = r9.share;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x043e, code lost:
    
        if (r0 == null) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x0440, code lost:
    
        r11 = 0;
        java.util.Arrays.fill(r0, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0446, code lost:
    
        java.util.Arrays.fill(r7, r11);
        r8.cleanup();
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x044c, code lost:
    
        if (r6 == null) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0445, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0162  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        tb9 tb9Var;
        qz9 qz9Var;
        oa5 oa5Var;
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
        int i = 1;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                gj7 gj7Var = (gj7) this.b;
                d8f d8fVar = (d8f) this.d;
                kcd kcdVar = (kcd) this.e;
                long j2 = this.c;
                if (d8fVar != null) {
                    d8fVar.a(kcdVar);
                    return;
                } else {
                    qk.f(gj7Var.currentAccount, gj7Var.O0(Long.valueOf(j2)), kcdVar);
                    return;
                }
            case 1:
                gj7 gj7Var2 = (gj7) this.b;
                k9d k9dVar = (k9d) this.d;
                vcd vcdVar = (vcd) this.e;
                long j3 = this.c;
                xo6 xo6Var = gj7Var2.X;
                ConcurrentHashMap concurrentHashMap = gj7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = gj7Var2.U;
                gj7Var2.q4(k9dVar.users, false);
                gj7Var2.j4(k9dVar.chats, false);
                gj7Var2.q4(vcdVar.users, false);
                gj7Var2.j4(vcdVar.chats, false);
                yxb yxbVar = gj7Var2.v2;
                if (yxbVar != null) {
                    long j4 = yxbVar.id;
                    if (j4 < 0) {
                        tub O0 = gj7Var2.O0(Long.valueOf(-j4));
                        if (pe2.r0(O0) || O0.restricted) {
                            gj7Var2.x4(gj7Var2.v2);
                        }
                    } else {
                        gj7Var2.x4(yxbVar);
                    }
                }
                yxb yxbVar2 = vcdVar.dialogs.get(0);
                gj7Var2.v2 = yxbVar2;
                yxbVar2.id = j3;
                yxbVar2.folder_id = 0;
                if (fj3.x(yxbVar2)) {
                    LongSparseIntArray longSparseIntArray = gj7Var2.U0;
                    yxb yxbVar3 = gj7Var2.v2;
                    longSparseIntArray.put(-yxbVar3.id, yxbVar3.pts);
                }
                Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(gj7Var2.v2.id));
                if (num == null) {
                    num = r12;
                }
                concurrentHashMap2.put(Long.valueOf(gj7Var2.v2.id), Integer.valueOf(Math.max(num.intValue(), gj7Var2.v2.read_inbox_max_id)));
                Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(gj7Var2.v2.id));
                concurrentHashMap.put(Long.valueOf(gj7Var2.v2.id), Integer.valueOf(Math.max((num2 != null ? num2 : 0).intValue(), gj7Var2.v2.read_outbox_max_id)));
                gj7Var2.W.k(j3, gj7Var2.v2);
                if (!vcdVar.messages.isEmpty()) {
                    xo6 xo6Var2 = new xo6();
                    xo6 xo6Var3 = new xo6();
                    for (int i2 = 0; i2 < vcdVar.users.size(); i2++) {
                        qzc qzcVar = vcdVar.users.get(i2);
                        xo6Var2.k(qzcVar.id, qzcVar);
                    }
                    for (int i3 = 0; i3 < vcdVar.chats.size(); i3++) {
                        tub tubVar = vcdVar.chats.get(i3);
                        xo6Var3.k(tubVar.id, tubVar);
                    }
                    xa7 xa7Var = new xa7(gj7Var2.currentAccount, vcdVar.messages.get(0), xo6Var2, xo6Var3, false, true);
                    ArrayList arrayList = (ArrayList) xo6Var.f(j3);
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    if (arrayList.size() > 0 && arrayList.get(0) != null && ((xa7) arrayList.get(0)).K2() && ((xa7) arrayList.get(0)).i1() != xa7Var.i1()) {
                        arrayList.clear();
                    }
                    arrayList.add(xa7Var);
                    xo6Var.k(j3, arrayList);
                    yxb yxbVar4 = gj7Var2.v2;
                    if (yxbVar4.last_message_date == 0) {
                        yxbVar4.last_message_date = xa7Var.k.date;
                    }
                    gj7Var2.o4.d(j3);
                }
                gj7Var2.o5(null);
                gj7Var2.getNotificationCenter().k(3, Boolean.TRUE);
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
                            fj2 fj2Var = j50Var.f;
                            n40 n40Var = j50Var.C;
                            MediaController mediaController = ((gu6) fj2Var.b).a;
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
                a21 a21Var = (a21) this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                u01 u01Var = (u01) this.e;
                long j6 = this.c;
                if (arrayList2 != null && (tb9Var = a21Var.f) != null && (qz9Var = ((wz9) tb9Var.b).d) != null) {
                    qz9Var.onStreamChannels(arrayList2);
                }
                u01Var.a(j6);
                return;
            case 4:
                ((CameraController) this.b).lambda$finishRecordingVideo$15((File) this.d, (Bitmap) this.e, this.c);
                return;
            case 5:
                v22 v22Var = (v22) this.b;
                long j7 = this.c;
                yv1 yv1Var = (yv1) this.d;
                wie wieVar = (wie) this.e;
                Context context = v22Var.getContext();
                int i4 = v22Var.Q2;
                hd7 hd7Var = yv1Var.D5;
                if (hd7Var == null) {
                    hd7Var = hd7.a();
                }
                new gd7(context, i4, j7, hd7Var, yv1Var, wieVar, 0, new av1(v22Var, yv1Var, (byte) 4)).show();
                return;
            case 6:
                yd2 yd2Var = (yd2) this.b;
                xa7 xa7Var2 = (xa7) this.d;
                long j8 = this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                boolean t3 = xa7Var2.t3();
                yv1 yv1Var2 = yd2Var.a;
                peb.a(yv1Var2.getCurrentAccount(), j8, xa7Var2, storyItem);
                ArrayList arrayList3 = new ArrayList();
                xa7Var2.M1 = true;
                arrayList3.add(xa7Var2);
                yv1Var2.getMessagesStorage().a.b(new zb2(yd2Var, arrayList3, b4));
                if (!t3 && xa7Var2.t3() && xa7Var2.D == 24) {
                    yv1Var2.ud(arrayList3, true);
                    return;
                } else {
                    yv1Var2.ud(arrayList3, false);
                    return;
                }
            case 7:
                zm3 zm3Var = (zm3) this.b;
                ni7 ni7Var = (ni7) this.d;
                yxb yxbVar5 = (yxb) this.e;
                long j9 = this.c;
                int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (ni7Var != null) {
                    LongSparseIntArray longSparseIntArray2 = ni7Var.j;
                    if (zm3Var.P3(yxbVar5)) {
                        int size = longSparseIntArray2.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            i5 = Math.min(i5, longSparseIntArray2.valueAt(i6));
                        }
                        i5 -= zm3Var.T2;
                    }
                }
                int i7 = i5;
                TLRPC.EncryptedChat c1 = fj3.B(j9) ? zm3Var.getMessagesController().c1(Integer.valueOf((int) (4294967295L & j9))) : null;
                UndoView D3 = zm3Var.D3();
                if (D3 != null) {
                    if (zm3Var.P3(yxbVar5)) {
                        zm3Var.T4(j9, false, ni7Var, i7, true);
                        D3.k(0L, 79, 1, 1600, null, null);
                    } else {
                        zm3Var.T4(j9, true, ni7Var, i7, true);
                        D3.k(0L, 78, 1, 1600, null, null);
                        if (ni7Var != null) {
                            ArrayList arrayList4 = ni7Var.h;
                            if (c1 != null) {
                                if (!arrayList4.contains(Long.valueOf(c1.user_id))) {
                                    ni7Var.h.add(Long.valueOf(c1.user_id));
                                }
                            } else if (!arrayList4.contains(Long.valueOf(j9))) {
                                ni7Var.h.add(Long.valueOf(j9));
                            }
                        }
                    }
                    if (ni7Var != null) {
                        hk4.H0(ni7Var, ni7Var.g, ni7Var.b, ni7Var.c, ni7Var.n, ni7Var.m, ni7Var.h, ni7Var.i, ni7Var.j, false, false, true, true, false, zm3Var, null);
                    }
                    zm3Var.getMessagesController().E4(zm3Var.b3, 0L, null);
                    zm3Var.x5(true);
                    if (zm3Var.i0 != null) {
                        int i8 = 0;
                        while (true) {
                            ym3[] ym3VarArr = zm3Var.i0;
                            if (i8 < ym3VarArr.length) {
                                ym3VarArr[i8].d.L = false;
                                i8++;
                            }
                        }
                    }
                    int i9 = gj7.A5;
                    zm3Var.O5(196608, true);
                    return;
                }
                return;
            case 8:
                c cVar = (c) this.b;
                ajd[] ajdVarArr = (ajd[]) this.d;
                long j10 = this.c;
                p pVar = (p) this.e;
                int i10 = 0;
                byte[] bArr3 = null;
                while (true) {
                    try {
                        if (i10 < ajdVarArr.length) {
                            byte[] copyOfRange = Arrays.copyOfRange(ajdVarArr[i10].data, 0, 32);
                            byte[] bArr4 = ajdVarArr[i10].data;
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
                                                c.o("getSecretPhrase: part " + i10 + " has length " + mnemonic_decryptedkeypart.share.length + " while other had " + bArr3.length);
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
                                                for (int i11 = 0; i11 < bArr3.length; i11++) {
                                                    bArr3[i11] = (byte) (bArr3[i11] ^ mnemonic_decryptedkeypart.share[i11]);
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
                                            i10++;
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
                            oa5Var = new oa5(bArr3);
                            try {
                                Arrays.fill(bArr3, (byte) 0);
                                byte[] secretPhraseToPublicKey = WalletEngine2.secretPhraseToPublicKey(oa5Var);
                                a2d a2dVar = cVar.e;
                                byte[] bArr8 = a2dVar instanceof b2d ? ((b2d) a2dVar).public_key : null;
                                if (secretPhraseToPublicKey != null && bArr8 != null && Arrays.equals(secretPhraseToPublicKey, bArr8)) {
                                    Arrays.fill(bArr3, (byte) 0);
                                    c.V("getSecretPhrase, received the phrase!");
                                    pVar.a(oa5Var, null);
                                    return;
                                }
                                c.o("getSecretPhrase: mnemonic public key doesn't match one from server: server=" + Utilities.f(bArr8) + " derived=" + Utilities.f(secretPhraseToPublicKey));
                                oa5Var.close();
                                pVar.a(null, "WALLET_WORDS_DONT_MATCH");
                                b = 0;
                            } catch (Throwable th3) {
                                th = th3;
                                if (oa5Var != null) {
                                    try {
                                        oa5Var.close();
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
                        oa5Var = null;
                    }
                }
                Arrays.fill(bArr3, b);
                return;
            case 9:
                db5 db5Var = (db5) this.b;
                d8f d8fVar2 = (d8f) this.d;
                long j11 = this.c;
                String str = (String) this.e;
                if (d8fVar2 != null) {
                    if (j11 != db5Var.l()) {
                        str = "STORAGE_CANCELED";
                    }
                    d8fVar2.a(str);
                    return;
                }
                return;
            case 10:
                db5 db5Var2 = (db5) this.b;
                oa5 oa5Var2 = (oa5) this.e;
                try {
                    new wze((Object) db5Var2, this.d, this.c, (byte) 4).a(oa5Var2);
                    if (oa5Var2 != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (oa5Var2 != null) {
                        oa5Var2.close();
                    }
                }
            case 11:
                mg5 mg5Var = (mg5) this.b;
                long j12 = this.c;
                ze[] zeVarArr = (ze[]) this.d;
                qzc qzcVar2 = (qzc) this.e;
                ne2 ne2Var = mg5Var.S2;
                if (ne2Var == null || mg5Var.k2) {
                    return;
                }
                ne2Var.a(j12);
                mg5Var.z0(true);
                gk5 gk5Var = mg5Var.x3;
                if (gk5Var != null) {
                    gk5Var.dismiss();
                }
                try {
                    zeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                zeVarArr[0] = null;
                mg5Var.Y0().k(0L, 34, qzcVar2, mg5Var.R2, null, null);
                return;
            case 12:
                TLObject tLObject = (TLObject) this.d;
                gj7 gj7Var3 = (gj7) this.b;
                long j13 = this.c;
                oz5 oz5Var = (oz5) this.e;
                String str2 = LaunchActivity.I1;
                if (!(tLObject instanceof thd)) {
                    oz5Var.run();
                    return;
                }
                thd thdVar = (thd) tLObject;
                gj7Var3.q4(thdVar.users, false);
                gj7Var3.S1().c0(j13, thdVar.stories);
                oz5Var.run();
                return;
            case 13:
                ag2 ag2Var = (ag2) this.b;
                LaunchActivity launchActivity = (LaunchActivity) ag2Var.h;
                String str3 = (String) this.d;
                long j14 = this.c;
                e eVar = (e) this.e;
                if (str3 != null) {
                    j5 a = j5.a(launchActivity.S);
                    int i12 = a.a;
                    long j15 = -j14;
                    if (gj7.w1(i12).i1(j15, false, null) != null) {
                        tub O02 = gj7.w1(i12).O0(Long.valueOf(j15));
                        gj7.w1(i12).n1(j14);
                        yhf.l(O02, null, false, Boolean.valueOf(!r1.b.rtmp_stream), launchActivity, eVar, a);
                        return;
                    }
                    vub P0 = gj7.w1(i12).P0(j15);
                    if (P0 != null) {
                        if (P0.call != null) {
                            gj7.w1(i12).i1(j15, true, new r86(ag2Var, a, j14, eVar, (byte) 0));
                            return;
                        } else {
                            if (eVar.getParentActivity() != null) {
                                du2.v(null, 2131748794, u41.b0(eVar), R.raw.linkbroken, 36);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 14:
                sy6 sy6Var = (sy6) this.b;
                vne vneVar = (vne) this.d;
                long j16 = this.c;
                ArrayList arrayList5 = (ArrayList) this.e;
                wne.a(vneVar);
                sy6Var.getNotificationCenter().k(58, Long.valueOf(j16), arrayList5, null);
                return;
            case 15:
                gj7 gj7Var4 = (gj7) this.b;
                long j17 = this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                k6d k6dVar = (k6d) this.e;
                gj7Var4.W0.e(j17);
                if (arrayList6 != null) {
                    c = 0;
                    gj7Var4.G5(0, -j17, arrayList6);
                    gj7Var4.getNotificationCenter().k(3, new Object[0]);
                } else {
                    c = 0;
                }
                yv7 notificationCenter = gj7Var4.getNotificationCenter();
                Long valueOf = Long.valueOf(j17);
                Long valueOf2 = Long.valueOf(k6dVar.participant.inviter_id);
                Object[] objArr = new Object[2];
                objArr[c] = valueOf;
                objArr[1] = valueOf2;
                notificationCenter.k(yv7.v1, objArr);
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
                q99 q99Var = (q99) this.b;
                xl7 xl7Var = (xl7) this.d;
                long j18 = this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                try {
                    SQLiteDatabase sQLiteDatabase2 = xl7Var.b;
                    SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT topic_id, name, order_value, count FROM business_replies ORDER BY order_value ASC", new Object[0]);
                    while (queryFinalized.next()) {
                        try {
                            try {
                                try {
                                    p99 p99Var = new p99();
                                    p99Var.a = queryFinalized.intValue(0);
                                    p99Var.b = queryFinalized.stringValue(1);
                                    p99Var.c = queryFinalized.intValue(2);
                                    p99Var.f = queryFinalized.intValue(3);
                                    arrayList7.add(p99Var);
                                } catch (Exception e) {
                                    e = e;
                                    sQLiteCursor = queryFinalized;
                                    z = true;
                                    try {
                                        tg4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        nm.h3(new ml7(q99Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 19));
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
                    int i13 = 0;
                    while (i13 < arrayList7.size()) {
                        try {
                            p99 p99Var2 = (p99) arrayList7.get(i13);
                            boolean z3 = z2;
                            sQLiteCursor2 = queryFinalized;
                            try {
                                Object[] objArr2 = new Object[i];
                                objArr2[z3 ? 1 : 0] = Integer.valueOf(p99Var2.a);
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
                                    xl7.d(TLdeserialize, arrayList10, arrayList11, null);
                                    j = j18;
                                    xa7 xa7Var3 = new xa7(q99Var.a, TLdeserialize, false, true);
                                    p99Var2.e = xa7Var3;
                                    p99Var2.d = TLdeserialize.id;
                                    xa7Var3.s0(false);
                                    p99Var2.e.l(p99Var2.a, p99Var2.b);
                                }
                                queryFinalized.dispose();
                                i13++;
                                sQLiteDatabase2 = sQLiteDatabase;
                                j18 = j;
                                i = 1;
                                z2 = false;
                            } catch (Exception e3) {
                                e = e3;
                                sQLiteCursor = sQLiteCursor2;
                                z = true;
                                tg4.g(e, z);
                                if (sQLiteCursor != null) {
                                }
                                nm.h3(new ml7(q99Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 19));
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
                        xl7Var.S(TextUtils.join(",", arrayList11), arrayList9);
                    }
                    if (!arrayList10.isEmpty()) {
                        xl7Var.n0(arrayList10, arrayList8, false);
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
                nm.h3(new ml7(q99Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 19));
                return;
        }
    }

    public /* synthetic */ kg7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ kg7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ kg7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public /* synthetic */ kg7(TLObject tLObject, gj7 gj7Var, long j, oz5 oz5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = gj7Var;
        this.c = j;
        this.e = oz5Var;
    }
}
