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
import org.telegram.tgnet.tl.TL_phone;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_wallet;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.Components.UndoView;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.PhotoViewer;
import org.telegram.ui.Wallet.WalletEngine2;
import org.telegram.ui.Wallet.c;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class bn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ bn7(lf5 lf5Var, ue5 ue5Var, cxc cxcVar, long j) {
        this.a = (byte) 10;
        this.b = lf5Var;
        this.e = ue5Var;
        this.d = cxcVar;
        this.c = j;
    }

    private final void a() {
        cq7 cq7Var = (cq7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat O0 = cq7Var.O0(Long.valueOf(this.c));
        if (O0.usernames != null) {
            for (int i = 0; i < O0.usernames.size(); i++) {
                TLRPC.TL_username tL_username = O0.usernames.get(i);
                if (tL_username != null && tL_username.editable) {
                    tL_username.username = str;
                    break;
                }
            }
        }
        ArrayList<TLRPC.TL_username> arrayList = O0.usernames;
        if (arrayList == null || arrayList.size() >= 1) {
            if (O0.usernames == null) {
                O0.usernames = new ArrayList<>();
            }
            TLRPC.TL_username tL_username2 = new TLRPC.TL_username();
            tL_username2.username = str;
            tL_username2.active = true;
            tL_username2.editable = true;
            O0.usernames.add(0, tL_username2);
        } else {
            O0.username = str;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(O0);
        cq7Var.getMessagesStorage().q1(null, arrayList2, true, true);
        cq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
        runnable.run();
    }

    private final void b() {
        cq7 cq7Var = (cq7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = cq7Var.a0;
        jv6 jv6Var = cq7Var.M1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) jv6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                jv6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) cq7Var.X.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                qh7 qh7Var = (qh7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        qh7 qh7Var2 = (qh7) arrayList2.get(i2);
                        if (qh7Var.i1() == qh7Var2.i1()) {
                            arrayList4.set(i, qh7Var2);
                            if (qh7Var2.k.peer_id.channel_id == 0) {
                                qh7 qh7Var3 = (qh7) sparseArray.get(qh7Var2.i1());
                                sparseArray.remove(qh7Var2.i1());
                                if (qh7Var3 != null) {
                                    sparseArray.put(qh7Var3.i1(), qh7Var3);
                                }
                            }
                            cq7Var.getNotificationCenter().k(v28.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        cq7Var.getNotificationCenter().k(v28.o0, Long.valueOf(j), arrayList2);
    }

    private final void c() {
        cq7 cq7Var = (cq7) this.b;
        TLObject tLObject = (TLObject) this.d;
        ve6 ve6Var = (ve6) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            cq7Var.p4(groupcall.users, false);
            cq7Var.i4(groupcall.chats, false);
            dh2 dh2Var = new dh2();
            dh2Var.v(cq7Var.getAccountInstance(), j, groupcall);
            cq7Var.i1.k(groupcall.call.id, dh2Var);
            cq7Var.j1.k(j, dh2Var);
            cq7Var.getNotificationCenter().k(v28.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (ve6Var != null) {
                ve6Var.run();
            }
        }
        cq7Var.r1.remove(Long.valueOf(j));
    }

    private final void d() {
        long j;
        qs7 qs7Var = (qs7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        jv6 jv6Var = new jv6();
        jv6 jv6Var2 = new jv6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                pl9 d = pl9.d(tL_messageReactions.results.get(i).reaction);
                jv6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                pl9 d2 = pl9.d(tL_messageReactions2.results.get(i2).reaction);
                jv6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z = false;
        while (true) {
            int m = jv6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = jv6Var.j(i3);
            pl9 pl9Var = (pl9) jv6Var.n(i3);
            if (!jv6Var2.d(j2)) {
                z = qs7Var.getMessagesController().M5(j, pl9Var, false) || z;
            }
            i3++;
        }
        for (int i4 = 0; i4 < jv6Var2.m(); i4++) {
            long j3 = jv6Var2.j(i4);
            pl9 pl9Var2 = (pl9) jv6Var2.n(i4);
            if (!jv6Var.d(j3)) {
                z = qs7Var.getMessagesController().M5(j, pl9Var2, true) || z;
            }
        }
        if (z) {
            if (j != 0) {
                qs7Var.getMessagesController().K5(0L);
            }
            qs7Var.getMessagesController().K5(j);
        }
    }

    private final void e() {
        qs7 qs7Var = (qs7) this.b;
        qs7Var.getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, this.c);
    }

    private final void f() {
        qs7 qs7Var = (qs7) this.b;
        TLRPC.User[] userArr = (TLRPC.User[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        userArr[0] = qs7Var.i0(this.c);
        countDownLatch.countDown();
    }

    private final void g() {
        qs7 qs7Var = (qs7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        qs7Var.getFileLoader().h(arrayList);
        qs7Var.getMessagesController().y3(arrayList2, this.c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r5 == null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void h() {
        qs7 qs7Var = (qs7) this.b;
        long j = this.c;
        Boolean[] boolArr = (Boolean[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = qs7Var.b.queryFinalized("SELECT date FROM dialogs WHERE did = " + j, new Object[0]);
                boolArr[0] = Boolean.valueOf(sQLiteCursor.next());
            } catch (Exception e) {
                qs7Var.p(e, true);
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
    private final void i() {
        qs7 qs7Var = (qs7) this.b;
        long j = this.c;
        Integer[] numArr = (Integer[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        qs7Var.getClass();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = qs7Var.b.queryFinalized("SELECT pts FROM dialogs WHERE did = " + (-j), new Object[0]);
                if (sQLiteCursor.next()) {
                    numArr[0] = Integer.valueOf(sQLiteCursor.intValue(0));
                }
            } catch (Exception e) {
                qs7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            try {
                countDownLatch.countDown();
            } catch (Exception e2) {
                qs7Var.p(e2, true);
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void j() {
        qs7 qs7Var = (qs7) this.b;
        TLRPC.Chat[] chatArr = (TLRPC.Chat[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        chatArr[0] = qs7Var.P(this.c);
        countDownLatch.countDown();
    }

    private final void k() {
        qs7 qs7Var = (qs7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                qs7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    qs7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                qs7Var.p(e, true);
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
        jv6 jv6Var;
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
        qs7 qs7Var = (qs7) this.b;
        long j = this.c;
        TLRPC.Poll poll = (TLRPC.Poll) this.d;
        TLRPC.PollResults pollResults = (TLRPC.PollResults) this.e;
        boolean z = true;
        SQLiteCursor sQLiteCursor3 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = qs7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT uid, mid FROM polls_v2 WHERE id = " + j, new Object[0]);
                jv6 jv6Var2 = null;
                while (queryFinalized2.next()) {
                    try {
                        try {
                            try {
                                long longValue = queryFinalized2.longValue(0);
                                if (jv6Var2 == null) {
                                    jv6Var2 = new jv6();
                                }
                                ArrayList arrayList2 = (ArrayList) jv6Var2.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    jv6Var2.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized2.intValue(1)));
                            } catch (Exception e) {
                                e = e;
                                sQLiteCursor3 = queryFinalized2;
                                qs7Var.p(e, z);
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
                if (jv6Var2 != null) {
                    qs7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = qs7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast2 = qs7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                    int m = jv6Var2.m();
                    for (int i8 = 0; i8 < m; i8++) {
                        long j2 = jv6Var2.j(i8);
                        ArrayList arrayList3 = (ArrayList) jv6Var2.n(i8);
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Integer num = (Integer) arrayList3.get(i9);
                            SQLitePreparedStatement sQLitePreparedStatement5 = executeFast;
                            int i10 = size;
                            int i11 = 0;
                            boolean z2 = false;
                            while (i11 < 2) {
                                SQLiteDatabase sQLiteDatabase2 = qs7Var.b;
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
                                            qs7Var.p(e, z);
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
                                        TLdeserialize.readAttachPath(byteBufferValue, qs7Var.getUserConfig().n);
                                        byteBufferValue.reuse();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                            if (poll != null) {
                                                tL_messageMediaPoll.poll = poll;
                                            }
                                            if (pollResults != null) {
                                                qh7.r6(tL_messageMediaPoll, pollResults);
                                            }
                                            qh7.E5(TLdeserialize);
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
                                SQLiteDatabase sQLiteDatabase3 = qs7Var.b;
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
                    SQLitePreparedStatement executeFast3 = qs7Var.b.executeFast("UPDATE media_v4 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast4 = qs7Var.b.executeFast("UPDATE media_topics SET data = ? WHERE mid = ? AND uid = ? AND topic_id = ?");
                    int m2 = jv6Var2.m();
                    SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                    int i15 = 0;
                    while (i15 < m2) {
                        try {
                            long j3 = jv6Var2.j(i15);
                            ArrayList arrayList4 = (ArrayList) jv6Var2.n(i15);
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
                                            SQLiteDatabase sQLiteDatabase4 = qs7Var.b;
                                            if (z3) {
                                                Locale locale5 = Locale.US;
                                                sQLitePreparedStatement = executeFast4;
                                                StringBuilder sb2 = new StringBuilder();
                                                jv6Var = jv6Var2;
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
                                                jv6Var = jv6Var2;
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
                                                        TLdeserialize2.readAttachPath(byteBufferValue2, qs7Var.getUserConfig().n);
                                                        byteBufferValue2.reuse();
                                                        TLRPC.MessageMedia messageMedia2 = TLdeserialize2.media;
                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                            TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                            if (poll != null) {
                                                                tL_messageMediaPoll2.poll = poll;
                                                            }
                                                            if (pollResults != null) {
                                                                qh7.r6(tL_messageMediaPoll2, pollResults);
                                                            }
                                                            qh7.E5(TLdeserialize2);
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
                                                        jv6Var2 = jv6Var;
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
                                                jv6Var2 = jv6Var;
                                                m2 = i;
                                                arrayList4 = arrayList;
                                                i15 = i3;
                                                size2 = i5;
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor7 = queryFinalized2;
                                                sQLiteCursor3 = sQLiteCursor7;
                                                z = true;
                                                qs7Var.p(e, z);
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
                                    jv6Var2 = jv6Var2;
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
                            jv6Var2 = jv6Var2;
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
                    qs7Var.b.commitTransaction();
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
        l17 l17Var = (l17) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        long j = this.c;
        ooc oocVar = new ooc(photoViewer, str, l17Var, j);
        if (photoViewer.H2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.G2.getWidth(), photoViewer.G2.getHeight(), Bitmap.Config.ARGB_8888);
            cn.B0(photoViewer.G2, createBitmap, new vk8(oocVar, createBitmap, (byte) 6));
            return;
        }
        TextureView textureView = photoViewer.F2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.F2.getHeight());
        if (bitmap == null) {
            oocVar.a(epa.r(l17Var.I, j, null, true));
        } else {
            oocVar.a(bitmap);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:208:0x0404, code lost:
    
        org.telegram.ui.Wallet.c.o("getSecretPhrase: couldn't decrypt " + r0 + " part");
        r5.a(null, "WALLET_PART_" + r0 + "_CANT_DECRYPT");
     */
    /* JADX WARN: Code restructure failed: missing block: B:209:0x0437, code lost:
    
        if (r9 == null) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:210:0x0439, code lost:
    
        r0 = r9.share;
     */
    /* JADX WARN: Code restructure failed: missing block: B:211:0x043b, code lost:
    
        if (r0 == null) goto L179;
     */
    /* JADX WARN: Code restructure failed: missing block: B:212:0x043d, code lost:
    
        r11 = 0;
        java.util.Arrays.fill(r0, (byte) 0);
     */
    /* JADX WARN: Code restructure failed: missing block: B:213:0x0443, code lost:
    
        java.util.Arrays.fill(r7, r11);
        r8.cleanup();
     */
    /* JADX WARN: Code restructure failed: missing block: B:214:0x0449, code lost:
    
        if (r6 == null) goto L412;
     */
    /* JADX WARN: Code restructure failed: missing block: B:216:?, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:217:0x0442, code lost:
    
        r11 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0151  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0162  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        zj9 zj9Var;
        m8a m8aVar;
        ue5 ue5Var;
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
                cq7 cq7Var = (cq7) this.b;
                cxc cxcVar = (cxc) this.d;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.e;
                long j2 = this.c;
                if (cxcVar != null) {
                    cxcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    el.f(cq7Var.currentAccount, cq7Var.O0(Long.valueOf(j2)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                cq7 cq7Var2 = (cq7) this.b;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.d;
                TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) this.e;
                long j3 = this.c;
                jv6 jv6Var = cq7Var2.X;
                ConcurrentHashMap concurrentHashMap = cq7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = cq7Var2.U;
                cq7Var2.p4(tL_help_promoData.users, false);
                cq7Var2.i4(tL_help_promoData.chats, false);
                cq7Var2.p4(tL_messages_peerDialogs.users, false);
                cq7Var2.i4(tL_messages_peerDialogs.chats, false);
                TLRPC.Dialog dialog = cq7Var2.v2;
                if (dialog != null) {
                    long j4 = dialog.id;
                    if (j4 < 0) {
                        TLRPC.Chat O0 = cq7Var2.O0(Long.valueOf(-j4));
                        if (fh2.r0(O0) || O0.restricted) {
                            cq7Var2.w4(cq7Var2.v2);
                        }
                    } else {
                        cq7Var2.w4(dialog);
                    }
                }
                TLRPC.Dialog dialog2 = tL_messages_peerDialogs.dialogs.get(0);
                cq7Var2.v2 = dialog2;
                dialog2.id = j3;
                dialog2.folder_id = 0;
                if (im3.x(dialog2)) {
                    LongSparseIntArray longSparseIntArray = cq7Var2.U0;
                    TLRPC.Dialog dialog3 = cq7Var2.v2;
                    longSparseIntArray.put(-dialog3.id, dialog3.pts);
                }
                Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(cq7Var2.v2.id));
                if (num == null) {
                    num = r12;
                }
                concurrentHashMap2.put(Long.valueOf(cq7Var2.v2.id), Integer.valueOf(Math.max(num.intValue(), cq7Var2.v2.read_inbox_max_id)));
                Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(cq7Var2.v2.id));
                concurrentHashMap.put(Long.valueOf(cq7Var2.v2.id), Integer.valueOf(Math.max((num2 != null ? num2 : 0).intValue(), cq7Var2.v2.read_outbox_max_id)));
                cq7Var2.W.k(j3, cq7Var2.v2);
                if (!tL_messages_peerDialogs.messages.isEmpty()) {
                    jv6 jv6Var2 = new jv6();
                    jv6 jv6Var3 = new jv6();
                    for (int i2 = 0; i2 < tL_messages_peerDialogs.users.size(); i2++) {
                        TLRPC.User user = tL_messages_peerDialogs.users.get(i2);
                        jv6Var2.k(user.id, user);
                    }
                    for (int i3 = 0; i3 < tL_messages_peerDialogs.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_peerDialogs.chats.get(i3);
                        jv6Var3.k(chat.id, chat);
                    }
                    qh7 qh7Var = new qh7(cq7Var2.currentAccount, tL_messages_peerDialogs.messages.get(0), jv6Var2, jv6Var3, false, true);
                    ArrayList arrayList = (ArrayList) jv6Var.f(j3);
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    if (arrayList.size() > 0 && arrayList.get(0) != null && ((qh7) arrayList.get(0)).J2() && ((qh7) arrayList.get(0)).h1() != qh7Var.h1()) {
                        arrayList.clear();
                    }
                    arrayList.add(qh7Var);
                    jv6Var.k(j3, arrayList);
                    TLRPC.Dialog dialog4 = cq7Var2.v2;
                    if (dialog4.last_message_date == 0) {
                        dialog4.last_message_date = qh7Var.k.date;
                    }
                    cq7Var2.o4.d(j3);
                }
                cq7Var2.n5(null);
                cq7Var2.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 2:
                a60 a60Var = (a60) this.b;
                x50 x50Var = (x50) this.d;
                long j5 = this.c;
                byte[] bArr2 = (byte[]) this.e;
                if (a60Var.G == 7) {
                    long length = x50Var.b.length();
                    a60Var.a(x50Var, length);
                    synchronized (a60Var.l) {
                        if (x50Var.d && !x50Var.e) {
                            x50Var.e = true;
                            a60Var.k.execute(new p50(a60Var, x50Var, length, j5, (byte) 1));
                            a60Var.C = new e50(x50Var.b, j5, bArr2);
                            a60Var.u(8);
                            zl2 zl2Var = a60Var.f;
                            e50 e50Var = a60Var.C;
                            MediaController mediaController = ((w07) zl2Var.b).a;
                            ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                            mediaController.n(e50Var);
                            a60Var.c();
                            a60Var.v();
                            a60Var.m("completed");
                        }
                    }
                    return;
                }
                return;
            case 3:
                g31 g31Var = (g31) this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                a21 a21Var = (a21) this.e;
                long j6 = this.c;
                if (arrayList2 != null && (zj9Var = g31Var.f) != null && (m8aVar = ((s8a) zj9Var.b).d) != null) {
                    m8aVar.onStreamChannels(arrayList2);
                }
                a21Var.a(j6);
                return;
            case 4:
                ((CameraController) this.b).lambda$finishRecordingVideo$15((File) this.d, (Bitmap) this.e, this.c);
                return;
            case 5:
                y42 y42Var = (y42) this.b;
                long j7 = this.c;
                wx1 wx1Var = (wx1) this.d;
                z6c z6cVar = (z6c) this.e;
                Context context = y42Var.getContext();
                int i4 = y42Var.Q2;
                fk7 fk7Var = wx1Var.C5;
                if (fk7Var == null) {
                    fk7Var = fk7.a();
                }
                new ek7(context, i4, j7, fk7Var, wx1Var, z6cVar, 0, new uw1(y42Var, wx1Var, (byte) 4)).show();
                return;
            case 6:
                ng2 ng2Var = (ng2) this.b;
                qh7 qh7Var2 = (qh7) this.d;
                long j8 = this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                boolean s3 = qh7Var2.s3();
                wx1 wx1Var2 = ng2Var.a;
                gpb.a(wx1Var2.getCurrentAccount(), j8, qh7Var2, storyItem);
                ArrayList arrayList3 = new ArrayList();
                qh7Var2.M1 = true;
                arrayList3.add(qh7Var2);
                wx1Var2.getMessagesStorage().a.b(new je2(ng2Var, arrayList3, b4));
                if (!s3 && qh7Var2.s3() && qh7Var2.D == 24) {
                    wx1Var2.qd(arrayList3, true);
                    return;
                } else {
                    wx1Var2.qd(arrayList3, false);
                    return;
                }
            case 7:
                eq3 eq3Var = (eq3) this.b;
                ip7 ip7Var = (ip7) this.d;
                TLRPC.Dialog dialog5 = (TLRPC.Dialog) this.e;
                long j9 = this.c;
                int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (ip7Var != null) {
                    LongSparseIntArray longSparseIntArray2 = ip7Var.j;
                    if (eq3Var.P3(dialog5)) {
                        int size = longSparseIntArray2.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            i5 = Math.min(i5, longSparseIntArray2.valueAt(i6));
                        }
                        i5 -= eq3Var.T2;
                    }
                }
                int i7 = i5;
                TLRPC.EncryptedChat c1 = im3.B(j9) ? eq3Var.getMessagesController().c1(Integer.valueOf((int) (4294967295L & j9))) : null;
                UndoView D3 = eq3Var.D3();
                if (D3 != null) {
                    if (eq3Var.P3(dialog5)) {
                        eq3Var.T4(j9, false, ip7Var, i7, true);
                        D3.k(0L, 79, 1, 1600, null, null);
                    } else {
                        eq3Var.T4(j9, true, ip7Var, i7, true);
                        D3.k(0L, 78, 1, 1600, null, null);
                        if (ip7Var != null) {
                            ArrayList arrayList4 = ip7Var.h;
                            if (c1 != null) {
                                if (!arrayList4.contains(Long.valueOf(c1.user_id))) {
                                    ip7Var.h.add(Long.valueOf(c1.user_id));
                                }
                            } else if (!arrayList4.contains(Long.valueOf(j9))) {
                                ip7Var.h.add(Long.valueOf(j9));
                            }
                        }
                    }
                    if (ip7Var != null) {
                        eo4.H0(ip7Var, ip7Var.g, ip7Var.b, ip7Var.c, ip7Var.n, ip7Var.m, ip7Var.h, ip7Var.i, ip7Var.j, false, false, true, true, false, eq3Var, null);
                    }
                    eq3Var.getMessagesController().D4(eq3Var.b3, 0L, null);
                    eq3Var.x5(true);
                    if (eq3Var.i0 != null) {
                        int i8 = 0;
                        while (true) {
                            dq3[] dq3VarArr = eq3Var.i0;
                            if (i8 < dq3VarArr.length) {
                                dq3VarArr[i8].d.L = false;
                                i8++;
                            }
                        }
                    }
                    int i9 = cq7.A5;
                    eq3Var.O5(196608, true);
                    return;
                }
                return;
            case 8:
                c cVar = (c) this.b;
                TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr = (TL_wallet.encryptedSecretPhrasePart[]) this.d;
                long j10 = this.c;
                o oVar = (o) this.e;
                int i10 = 0;
                byte[] bArr3 = null;
                while (true) {
                    try {
                        if (i10 < encryptedsecretphrasepartArr.length) {
                            byte[] copyOfRange = Arrays.copyOfRange(encryptedsecretphrasepartArr[i10].data, 0, 32);
                            byte[] bArr4 = encryptedsecretphrasepartArr[i10].data;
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
                                                oVar.a(null, "WALLET_PART_SHARE_UNEQUAL_LENGHTS");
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
                            oVar.a(null, "WALLET_NO_PARTS");
                            if (bArr3 == null) {
                                return;
                            } else {
                                b = 0;
                            }
                        } else {
                            ue5Var = new ue5(bArr3);
                            try {
                                Arrays.fill(bArr3, (byte) 0);
                                byte[] secretPhraseToPublicKey = WalletEngine2.secretPhraseToPublicKey(ue5Var);
                                TL_wallet.WalletState walletState = cVar.e;
                                byte[] bArr8 = walletState instanceof TL_wallet.TL_walletState ? ((TL_wallet.TL_walletState) walletState).public_key : null;
                                if (secretPhraseToPublicKey != null && bArr8 != null && Arrays.equals(secretPhraseToPublicKey, bArr8)) {
                                    Arrays.fill(bArr3, (byte) 0);
                                    c.V("getSecretPhrase, received the phrase!");
                                    oVar.a(ue5Var, null);
                                    return;
                                }
                                c.o("getSecretPhrase: mnemonic public key doesn't match one from server: server=" + Utilities.f(bArr8) + " derived=" + Utilities.f(secretPhraseToPublicKey));
                                ue5Var.close();
                                oVar.a(null, "WALLET_WORDS_DONT_MATCH");
                                b = 0;
                            } catch (Throwable th3) {
                                th = th3;
                                if (ue5Var != null) {
                                    try {
                                        ue5Var.close();
                                    } finally {
                                        if (bArr3 != null) {
                                            Arrays.fill(bArr3, (byte) 0);
                                        }
                                    }
                                }
                                oVar.a(null, th.getMessage() == null ? "NULL_ERROR" : th.getMessage());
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
                        ue5Var = null;
                    }
                }
                Arrays.fill(bArr3, b);
                return;
            case 9:
                lf5 lf5Var = (lf5) this.b;
                cxc cxcVar2 = (cxc) this.d;
                long j11 = this.c;
                String str = (String) this.e;
                if (cxcVar2 != null) {
                    if (j11 != lf5Var.l()) {
                        str = "STORAGE_CANCELED";
                    }
                    cxcVar2.a(str);
                    return;
                }
                return;
            case 10:
                lf5 lf5Var2 = (lf5) this.b;
                ue5 ue5Var2 = (ue5) this.e;
                try {
                    new moc((Object) lf5Var2, this.d, this.c, (byte) 4).a(ue5Var2);
                    if (ue5Var2 != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (ue5Var2 != null) {
                        ue5Var2.close();
                    }
                }
            case 11:
                ul5 ul5Var = (ul5) this.b;
                long j12 = this.c;
                ef[] efVarArr = (ef[]) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                dh2 dh2Var = ul5Var.S2;
                if (dh2Var == null || ul5Var.k2) {
                    return;
                }
                dh2Var.a(j12);
                ul5Var.z0(true);
                zp5 zp5Var = ul5Var.x3;
                if (zp5Var != null) {
                    zp5Var.dismiss();
                }
                try {
                    efVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                efVarArr[0] = null;
                ul5Var.Y0().k(0L, 34, user2, ul5Var.R2, null, null);
                return;
            case 12:
                TLObject tLObject = (TLObject) this.d;
                cq7 cq7Var3 = (cq7) this.b;
                long j13 = this.c;
                h56 h56Var = (h56) this.e;
                String str2 = LaunchActivity.I1;
                if (!(tLObject instanceof TL_stories.TL_stories_peerStories)) {
                    h56Var.run();
                    return;
                }
                TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                cq7Var3.p4(tL_stories_peerStories.users, false);
                cq7Var3.S1().c0(j13, tL_stories_peerStories.stories);
                h56Var.run();
                return;
            case 13:
                we6 we6Var = (we6) this.b;
                LaunchActivity launchActivity = we6Var.h;
                String str3 = (String) this.d;
                long j14 = this.c;
                e eVar = (e) this.e;
                if (str3 != null) {
                    k5 a = k5.a(launchActivity.S);
                    int i12 = a.a;
                    long j15 = -j14;
                    if (cq7.w1(i12).i1(j15, false, null) != null) {
                        TLRPC.Chat O02 = cq7.w1(i12).O0(Long.valueOf(j15));
                        cq7.w1(i12).n1(j14);
                        t6d.l(O02, null, false, Boolean.valueOf(!r1.b.rtmp_stream), launchActivity, eVar, a);
                        return;
                    }
                    TLRPC.ChatFull P0 = cq7.w1(i12).P0(j15);
                    if (P0 != null) {
                        if (P0.call != null) {
                            cq7.w1(i12).i1(j15, true, new ve6(we6Var, a, j14, eVar, (byte) 0));
                            return;
                        } else {
                            if (eVar.getParentActivity() != null) {
                                yw2.v(null, 2131748794, b61.b0(eVar), R.raw.linkbroken, 36);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 14:
                i57 i57Var = (i57) this.b;
                fcc fccVar = (fcc) this.d;
                long j16 = this.c;
                ArrayList arrayList5 = (ArrayList) this.e;
                gcc.a(fccVar);
                i57Var.getNotificationCenter().k(58, Long.valueOf(j16), arrayList5, null);
                return;
            case 15:
                cq7 cq7Var4 = (cq7) this.b;
                long j17 = this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.e;
                cq7Var4.W0.e(j17);
                if (arrayList6 != null) {
                    c = 0;
                    cq7Var4.F5(0, -j17, arrayList6);
                    cq7Var4.getNotificationCenter().k(3, new Object[0]);
                } else {
                    c = 0;
                }
                v28 notificationCenter = cq7Var4.getNotificationCenter();
                Long valueOf = Long.valueOf(j17);
                Long valueOf2 = Long.valueOf(tL_channels_channelParticipant.participant.inviter_id);
                Object[] objArr = new Object[2];
                objArr[c] = valueOf;
                objArr[1] = valueOf2;
                notificationCenter.k(v28.v1, objArr);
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
                vh9 vh9Var = (vh9) this.b;
                qs7 qs7Var = (qs7) this.d;
                long j18 = this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                try {
                    SQLiteDatabase sQLiteDatabase2 = qs7Var.b;
                    SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT topic_id, name, order_value, count FROM business_replies ORDER BY order_value ASC", new Object[0]);
                    while (queryFinalized.next()) {
                        try {
                            try {
                                try {
                                    uh9 uh9Var = new uh9();
                                    uh9Var.a = queryFinalized.intValue(0);
                                    uh9Var.b = queryFinalized.stringValue(1);
                                    uh9Var.c = queryFinalized.intValue(2);
                                    uh9Var.f = queryFinalized.intValue(3);
                                    arrayList7.add(uh9Var);
                                } catch (Exception e) {
                                    e = e;
                                    sQLiteCursor = queryFinalized;
                                    z = true;
                                    try {
                                        rk4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        cn.g3(new fz7((Object) vh9Var, (Object) arrayList8, (Object) arrayList9, (Object) arrayList7, (Object) runnable, (byte) 18));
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
                            uh9 uh9Var2 = (uh9) arrayList7.get(i13);
                            boolean z3 = z2;
                            sQLiteCursor2 = queryFinalized;
                            try {
                                Object[] objArr2 = new Object[i];
                                objArr2[z3 ? 1 : 0] = Integer.valueOf(uh9Var2.a);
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
                                    qs7.d(TLdeserialize, arrayList10, arrayList11, null);
                                    j = j18;
                                    qh7 qh7Var3 = new qh7(vh9Var.a, TLdeserialize, false, true);
                                    uh9Var2.e = qh7Var3;
                                    uh9Var2.d = TLdeserialize.id;
                                    qh7Var3.s0(false);
                                    uh9Var2.e.l(uh9Var2.a, uh9Var2.b);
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
                                rk4.g(e, z);
                                if (sQLiteCursor != null) {
                                }
                                cn.g3(new fz7((Object) vh9Var, (Object) arrayList8, (Object) arrayList9, (Object) arrayList7, (Object) runnable, (byte) 18));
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
                        qs7Var.R(TextUtils.join(",", arrayList11), arrayList9);
                    }
                    if (!arrayList10.isEmpty()) {
                        qs7Var.m0(arrayList10, arrayList8, false);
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
                cn.g3(new fz7((Object) vh9Var, (Object) arrayList8, (Object) arrayList9, (Object) arrayList7, (Object) runnable, (byte) 18));
                return;
        }
    }

    public /* synthetic */ bn7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ bn7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ bn7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public /* synthetic */ bn7(TLObject tLObject, cq7 cq7Var, long j, h56 h56Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = cq7Var;
        this.c = j;
        this.e = h56Var;
    }
}
