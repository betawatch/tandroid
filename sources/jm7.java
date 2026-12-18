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

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class jm7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ jm7(ge5 ge5Var, pd5 pd5Var, yvc yvcVar, long j) {
        this.a = (byte) 10;
        this.b = ge5Var;
        this.e = pd5Var;
        this.d = yvcVar;
        this.c = j;
    }

    private final void a() {
        ep7 ep7Var = (ep7) this.b;
        TLObject tLObject = (TLObject) this.d;
        qd6 qd6Var = (qd6) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            ep7Var.k4(groupcall.users, false);
            ep7Var.d4(groupcall.chats, false);
            bg2 bg2Var = new bg2();
            bg2Var.v(ep7Var.getAccountInstance(), j, groupcall);
            ep7Var.i1.k(groupcall.call.id, bg2Var);
            ep7Var.j1.k(j, bg2Var);
            ep7Var.getNotificationCenter().k(v18.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (qd6Var != null) {
                qd6Var.run();
            }
        }
        ep7Var.r1.remove(Long.valueOf(j));
    }

    private final void b() {
        ep7 ep7Var = (ep7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = ep7Var.M0(Long.valueOf(this.c));
        if (M0.usernames != null) {
            for (int i = 0; i < M0.usernames.size(); i++) {
                TLRPC.TL_username tL_username = M0.usernames.get(i);
                if (tL_username != null && tL_username.editable) {
                    tL_username.username = str;
                    break;
                }
            }
        }
        ArrayList<TLRPC.TL_username> arrayList = M0.usernames;
        if (arrayList == null || arrayList.size() >= 1) {
            if (M0.usernames == null) {
                M0.usernames = new ArrayList<>();
            }
            TLRPC.TL_username tL_username2 = new TLRPC.TL_username();
            tL_username2.username = str;
            tL_username2.active = true;
            tL_username2.editable = true;
            M0.usernames.add(0, tL_username2);
        } else {
            M0.username = str;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(M0);
        ep7Var.getMessagesStorage().q1(null, arrayList2, true, true);
        ep7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
        runnable.run();
    }

    private final void c() {
        ep7 ep7Var = (ep7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = ep7Var.a0;
        cu6 cu6Var = ep7Var.M1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) cu6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                cu6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) ep7Var.X.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                ug7 ug7Var = (ug7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        ug7 ug7Var2 = (ug7) arrayList2.get(i2);
                        if (ug7Var.f1() == ug7Var2.f1()) {
                            arrayList4.set(i, ug7Var2);
                            if (ug7Var2.k.peer_id.channel_id == 0) {
                                ug7 ug7Var3 = (ug7) sparseArray.get(ug7Var2.f1());
                                sparseArray.remove(ug7Var2.f1());
                                if (ug7Var3 != null) {
                                    sparseArray.put(ug7Var3.f1(), ug7Var3);
                                }
                            }
                            ep7Var.getNotificationCenter().k(v18.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        ep7Var.getNotificationCenter().k(v18.o0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j;
        sr7 sr7Var = (sr7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        cu6 cu6Var = new cu6();
        cu6 cu6Var2 = new cu6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                vk9 d = vk9.d(tL_messageReactions.results.get(i).reaction);
                cu6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                vk9 d2 = vk9.d(tL_messageReactions2.results.get(i2).reaction);
                cu6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z = false;
        while (true) {
            int m = cu6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = cu6Var.j(i3);
            vk9 vk9Var = (vk9) cu6Var.n(i3);
            if (!cu6Var2.d(j2)) {
                z = sr7Var.getMessagesController().H5(j, vk9Var, false) || z;
            }
            i3++;
        }
        for (int i4 = 0; i4 < cu6Var2.m(); i4++) {
            long j3 = cu6Var2.j(i4);
            vk9 vk9Var2 = (vk9) cu6Var2.n(i4);
            if (!cu6Var.d(j3)) {
                z = sr7Var.getMessagesController().H5(j, vk9Var2, true) || z;
            }
        }
        if (z) {
            if (j != 0) {
                sr7Var.getMessagesController().F5(0L);
            }
            sr7Var.getMessagesController().F5(j);
        }
    }

    private final void e() {
        sr7 sr7Var = (sr7) this.b;
        sr7Var.getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, this.c);
    }

    private final void f() {
        sr7 sr7Var = (sr7) this.b;
        TLRPC.User[] userArr = (TLRPC.User[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        userArr[0] = sr7Var.i0(this.c);
        countDownLatch.countDown();
    }

    private final void g() {
        sr7 sr7Var = (sr7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        sr7Var.getFileLoader().h(arrayList);
        sr7Var.getMessagesController().t3(arrayList2, this.c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r5 == null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void h() {
        sr7 sr7Var = (sr7) this.b;
        long j = this.c;
        Boolean[] boolArr = (Boolean[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = sr7Var.b.queryFinalized("SELECT date FROM dialogs WHERE did = " + j, new Object[0]);
                boolArr[0] = Boolean.valueOf(sQLiteCursor.next());
            } catch (Exception e) {
                sr7Var.p(e, true);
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
        sr7 sr7Var = (sr7) this.b;
        long j = this.c;
        Integer[] numArr = (Integer[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        sr7Var.getClass();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = sr7Var.b.queryFinalized("SELECT pts FROM dialogs WHERE did = " + (-j), new Object[0]);
                if (sQLiteCursor.next()) {
                    numArr[0] = Integer.valueOf(sQLiteCursor.intValue(0));
                }
            } catch (Exception e) {
                sr7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            try {
                countDownLatch.countDown();
            } catch (Exception e2) {
                sr7Var.p(e2, true);
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void j() {
        sr7 sr7Var = (sr7) this.b;
        TLRPC.Chat[] chatArr = (TLRPC.Chat[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        chatArr[0] = sr7Var.P(this.c);
        countDownLatch.countDown();
    }

    private final void k() {
        sr7 sr7Var = (sr7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                sr7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    sr7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                sr7Var.p(e, true);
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
        cu6 cu6Var;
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
        sr7 sr7Var = (sr7) this.b;
        long j = this.c;
        TLRPC.Poll poll = (TLRPC.Poll) this.d;
        TLRPC.PollResults pollResults = (TLRPC.PollResults) this.e;
        boolean z = true;
        SQLiteCursor sQLiteCursor3 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = sr7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT uid, mid FROM polls_v2 WHERE id = " + j, new Object[0]);
                cu6 cu6Var2 = null;
                while (queryFinalized2.next()) {
                    try {
                        try {
                            try {
                                long longValue = queryFinalized2.longValue(0);
                                if (cu6Var2 == null) {
                                    cu6Var2 = new cu6();
                                }
                                ArrayList arrayList2 = (ArrayList) cu6Var2.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    cu6Var2.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized2.intValue(1)));
                            } catch (Exception e) {
                                e = e;
                                sQLiteCursor3 = queryFinalized2;
                                sr7Var.p(e, z);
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
                if (cu6Var2 != null) {
                    sr7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = sr7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast2 = sr7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                    int m = cu6Var2.m();
                    for (int i8 = 0; i8 < m; i8++) {
                        long j2 = cu6Var2.j(i8);
                        ArrayList arrayList3 = (ArrayList) cu6Var2.n(i8);
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Integer num = (Integer) arrayList3.get(i9);
                            SQLitePreparedStatement sQLitePreparedStatement5 = executeFast;
                            int i10 = size;
                            int i11 = 0;
                            boolean z2 = false;
                            while (i11 < 2) {
                                SQLiteDatabase sQLiteDatabase2 = sr7Var.b;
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
                                            sr7Var.p(e, z);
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
                                        TLdeserialize.readAttachPath(byteBufferValue, sr7Var.getUserConfig().n);
                                        byteBufferValue.reuse();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                            if (poll != null) {
                                                tL_messageMediaPoll.poll = poll;
                                            }
                                            if (pollResults != null) {
                                                ug7.k6(tL_messageMediaPoll, pollResults);
                                            }
                                            ug7.x5(TLdeserialize);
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
                                SQLiteDatabase sQLiteDatabase3 = sr7Var.b;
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
                    SQLitePreparedStatement executeFast3 = sr7Var.b.executeFast("UPDATE media_v4 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast4 = sr7Var.b.executeFast("UPDATE media_topics SET data = ? WHERE mid = ? AND uid = ? AND topic_id = ?");
                    int m2 = cu6Var2.m();
                    SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                    int i15 = 0;
                    while (i15 < m2) {
                        try {
                            long j3 = cu6Var2.j(i15);
                            ArrayList arrayList4 = (ArrayList) cu6Var2.n(i15);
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
                                            SQLiteDatabase sQLiteDatabase4 = sr7Var.b;
                                            if (z3) {
                                                Locale locale5 = Locale.US;
                                                sQLitePreparedStatement = executeFast4;
                                                StringBuilder sb2 = new StringBuilder();
                                                cu6Var = cu6Var2;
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
                                                cu6Var = cu6Var2;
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
                                                        TLdeserialize2.readAttachPath(byteBufferValue2, sr7Var.getUserConfig().n);
                                                        byteBufferValue2.reuse();
                                                        TLRPC.MessageMedia messageMedia2 = TLdeserialize2.media;
                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                            TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                            if (poll != null) {
                                                                tL_messageMediaPoll2.poll = poll;
                                                            }
                                                            if (pollResults != null) {
                                                                ug7.k6(tL_messageMediaPoll2, pollResults);
                                                            }
                                                            ug7.x5(TLdeserialize2);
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
                                                        cu6Var2 = cu6Var;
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
                                                cu6Var2 = cu6Var;
                                                m2 = i;
                                                arrayList4 = arrayList;
                                                i15 = i3;
                                                size2 = i5;
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor7 = queryFinalized2;
                                                sQLiteCursor3 = sQLiteCursor7;
                                                z = true;
                                                sr7Var.p(e, z);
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
                                    cu6Var2 = cu6Var2;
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
                            cu6Var2 = cu6Var2;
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
                    sr7Var.b.commitTransaction();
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
        p07 p07Var = (p07) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        long j = this.c;
        rnc rncVar = new rnc(photoViewer, str, p07Var, j);
        if (photoViewer.H2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.G2.getWidth(), photoViewer.G2.getHeight(), Bitmap.Config.ARGB_8888);
            cm.A0(photoViewer.G2, createBitmap, new ik8(rncVar, createBitmap, (byte) 6));
            return;
        }
        TextureView textureView = photoViewer.F2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.F2.getHeight());
        if (bitmap == null) {
            rncVar.a(noa.r(p07Var.I, j, null, true));
        } else {
            rncVar.a(bitmap);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:208:0x0404, code lost:
    
        org.telegram.ui.Wallet.c.m("getSecretPhrase: couldn't decrypt " + r0 + " part");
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
        dp9 dp9Var;
        x7a x7aVar;
        pd5 pd5Var;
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
        byte b4 = 7;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                ep7 ep7Var = (ep7) this.b;
                yvc yvcVar = (yvc) this.d;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.e;
                long j2 = this.c;
                if (yvcVar != null) {
                    yvcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    ek.f(ep7Var.currentAccount, ep7Var.M0(Long.valueOf(j2)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                ep7 ep7Var2 = (ep7) this.b;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.d;
                TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) this.e;
                long j3 = this.c;
                cu6 cu6Var = ep7Var2.X;
                ConcurrentHashMap concurrentHashMap = ep7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = ep7Var2.U;
                ep7Var2.k4(tL_help_promoData.users, false);
                ep7Var2.d4(tL_help_promoData.chats, false);
                ep7Var2.k4(tL_messages_peerDialogs.users, false);
                ep7Var2.d4(tL_messages_peerDialogs.chats, false);
                TLRPC.Dialog dialog = ep7Var2.v2;
                if (dialog != null) {
                    long j4 = dialog.id;
                    if (j4 < 0) {
                        TLRPC.Chat M0 = ep7Var2.M0(Long.valueOf(-j4));
                        if (dg2.r0(M0) || M0.restricted) {
                            ep7Var2.r4(ep7Var2.v2);
                        }
                    } else {
                        ep7Var2.r4(dialog);
                    }
                }
                TLRPC.Dialog dialog2 = tL_messages_peerDialogs.dialogs.get(0);
                ep7Var2.v2 = dialog2;
                dialog2.id = j3;
                dialog2.folder_id = 0;
                if (gl3.x(dialog2)) {
                    LongSparseIntArray longSparseIntArray = ep7Var2.U0;
                    TLRPC.Dialog dialog3 = ep7Var2.v2;
                    longSparseIntArray.put(-dialog3.id, dialog3.pts);
                }
                Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(ep7Var2.v2.id));
                if (num == null) {
                    num = r12;
                }
                concurrentHashMap2.put(Long.valueOf(ep7Var2.v2.id), Integer.valueOf(Math.max(num.intValue(), ep7Var2.v2.read_inbox_max_id)));
                Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(ep7Var2.v2.id));
                concurrentHashMap.put(Long.valueOf(ep7Var2.v2.id), Integer.valueOf(Math.max((num2 != null ? num2 : 0).intValue(), ep7Var2.v2.read_outbox_max_id)));
                ep7Var2.W.k(j3, ep7Var2.v2);
                if (!tL_messages_peerDialogs.messages.isEmpty()) {
                    cu6 cu6Var2 = new cu6();
                    cu6 cu6Var3 = new cu6();
                    for (int i = 0; i < tL_messages_peerDialogs.users.size(); i++) {
                        TLRPC.User user = tL_messages_peerDialogs.users.get(i);
                        cu6Var2.k(user.id, user);
                    }
                    for (int i2 = 0; i2 < tL_messages_peerDialogs.chats.size(); i2++) {
                        TLRPC.Chat chat = tL_messages_peerDialogs.chats.get(i2);
                        cu6Var3.k(chat.id, chat);
                    }
                    ug7 ug7Var = new ug7(ep7Var2.currentAccount, tL_messages_peerDialogs.messages.get(0), cu6Var2, cu6Var3, false, true);
                    ArrayList arrayList = (ArrayList) cu6Var.f(j3);
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    if (arrayList.size() > 0 && arrayList.get(0) != null && ((ug7) arrayList.get(0)).E2() && ((ug7) arrayList.get(0)).e1() != ug7Var.e1()) {
                        arrayList.clear();
                    }
                    arrayList.add(ug7Var);
                    cu6Var.k(j3, arrayList);
                    TLRPC.Dialog dialog4 = ep7Var2.v2;
                    if (dialog4.last_message_date == 0) {
                        dialog4.last_message_date = ug7Var.k.date;
                    }
                    ep7Var2.o4.d(j3);
                }
                ep7Var2.i5(null);
                ep7Var2.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 2:
                a50 a50Var = (a50) this.b;
                x40 x40Var = (x40) this.d;
                long j5 = this.c;
                byte[] bArr2 = (byte[]) this.e;
                if (a50Var.G == 7) {
                    long length = x40Var.b.length();
                    a50Var.a(x40Var, length);
                    synchronized (a50Var.l) {
                        if (x40Var.d && !x40Var.e) {
                            x40Var.e = true;
                            a50Var.k.execute(new p40(a50Var, x40Var, length, j5, (byte) 1));
                            a50Var.C = new d40(x40Var.b, j5, bArr2);
                            a50Var.u(8);
                            o97 o97Var = a50Var.f;
                            d40 d40Var = a50Var.C;
                            MediaController mediaController = ((a07) o97Var.a).a;
                            ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                            mediaController.n(d40Var);
                            a50Var.c();
                            a50Var.v();
                            a50Var.m("completed");
                        }
                    }
                    return;
                }
                return;
            case 3:
                h21 h21Var = (h21) this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                c11 c11Var = (c11) this.e;
                long j6 = this.c;
                if (arrayList2 != null && (dp9Var = h21Var.f) != null && (x7aVar = ((d8a) dp9Var.b).d) != null) {
                    x7aVar.onStreamChannels(arrayList2);
                }
                c11Var.a(j6);
                return;
            case 4:
                ((CameraController) this.b).lambda$finishRecordingVideo$15((File) this.d, (Bitmap) this.e, this.c);
                return;
            case 5:
                d42 d42Var = (d42) this.b;
                long j7 = this.c;
                zw1 zw1Var = (zw1) this.d;
                f6c f6cVar = (f6c) this.e;
                Context context = d42Var.getContext();
                int i3 = d42Var.Q2;
                ij7 ij7Var = zw1Var.B5;
                if (ij7Var == null) {
                    ij7Var = ij7.a();
                }
                new hj7(context, i3, j7, ij7Var, zw1Var, f6cVar, 0, new py1((Object) d42Var, (Object) zw1Var, (byte) 3)).show();
                return;
            case 6:
                lf2 lf2Var = (lf2) this.b;
                ug7 ug7Var2 = (ug7) this.d;
                long j8 = this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                boolean l3 = ug7Var2.l3();
                zw1 zw1Var2 = lf2Var.a;
                gob.a(zw1Var2.getCurrentAccount(), j8, ug7Var2, storyItem);
                ArrayList arrayList3 = new ArrayList();
                ug7Var2.M1 = true;
                arrayList3.add(ug7Var2);
                zw1Var2.getMessagesStorage().a.b(new nd2(lf2Var, arrayList3, b4));
                if (!l3 && ug7Var2.l3() && ug7Var2.D == 24) {
                    zw1Var2.jd(arrayList3, true);
                    return;
                } else {
                    zw1Var2.jd(arrayList3, false);
                    return;
                }
            case 7:
                bp3 bp3Var = (bp3) this.b;
                ko7 ko7Var = (ko7) this.d;
                TLRPC.Dialog dialog5 = (TLRPC.Dialog) this.e;
                long j9 = this.c;
                int i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (ko7Var != null) {
                    LongSparseIntArray longSparseIntArray2 = ko7Var.j;
                    if (bp3Var.P3(dialog5)) {
                        int size = longSparseIntArray2.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            i4 = Math.min(i4, longSparseIntArray2.valueAt(i5));
                        }
                        i4 -= bp3Var.T2;
                    }
                }
                int i6 = i4;
                TLRPC.EncryptedChat a1 = gl3.B(j9) ? bp3Var.getMessagesController().a1(Integer.valueOf((int) (4294967295L & j9))) : null;
                UndoView D3 = bp3Var.D3();
                if (D3 != null) {
                    if (bp3Var.P3(dialog5)) {
                        bp3Var.T4(j9, false, ko7Var, i6, true);
                        D3.k(0L, 79, 1, 1600, null, null);
                    } else {
                        bp3Var.T4(j9, true, ko7Var, i6, true);
                        D3.k(0L, 78, 1, 1600, null, null);
                        if (ko7Var != null) {
                            ArrayList arrayList4 = ko7Var.h;
                            if (a1 != null) {
                                if (!arrayList4.contains(Long.valueOf(a1.user_id))) {
                                    ko7Var.h.add(Long.valueOf(a1.user_id));
                                }
                            } else if (!arrayList4.contains(Long.valueOf(j9))) {
                                ko7Var.h.add(Long.valueOf(j9));
                            }
                        }
                    }
                    if (ko7Var != null) {
                        bn4.H0(ko7Var, ko7Var.g, ko7Var.b, ko7Var.c, ko7Var.n, ko7Var.m, ko7Var.h, ko7Var.i, ko7Var.j, false, false, true, true, false, bp3Var, null);
                    }
                    bp3Var.getMessagesController().y4(bp3Var.b3, 0L, null);
                    bp3Var.y5(true);
                    if (bp3Var.i0 != null) {
                        int i7 = 0;
                        while (true) {
                            ap3[] ap3VarArr = bp3Var.i0;
                            if (i7 < ap3VarArr.length) {
                                ap3VarArr[i7].d.L = false;
                                i7++;
                            }
                        }
                    }
                    int i8 = ep7.z5;
                    bp3Var.P5(196608, true);
                    return;
                }
                return;
            case 8:
                c cVar = (c) this.b;
                TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr = (TL_wallet.encryptedSecretPhrasePart[]) this.d;
                long j10 = this.c;
                o oVar = (o) this.e;
                int i9 = 0;
                byte[] bArr3 = null;
                while (true) {
                    try {
                        if (i9 < encryptedsecretphrasepartArr.length) {
                            byte[] copyOfRange = Arrays.copyOfRange(encryptedsecretphrasepartArr[i9].data, 0, 32);
                            byte[] bArr4 = encryptedsecretphrasepartArr[i9].data;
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
                                                c.m("getSecretPhrase: part " + i9 + " has length " + mnemonic_decryptedkeypart.share.length + " while other had " + bArr3.length);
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
                            c.m("getSecretPhrase: no parts???");
                            oVar.a(null, "WALLET_NO_PARTS");
                            if (bArr3 == null) {
                                return;
                            } else {
                                b = 0;
                            }
                        } else {
                            pd5Var = new pd5(bArr3);
                            try {
                                Arrays.fill(bArr3, (byte) 0);
                                byte[] secretPhraseToPublicKey = WalletEngine2.secretPhraseToPublicKey(pd5Var);
                                TL_wallet.WalletState walletState = cVar.e;
                                byte[] bArr8 = walletState instanceof TL_wallet.TL_walletState ? ((TL_wallet.TL_walletState) walletState).public_key : null;
                                if (secretPhraseToPublicKey != null && bArr8 != null && Arrays.equals(secretPhraseToPublicKey, bArr8)) {
                                    Arrays.fill(bArr3, (byte) 0);
                                    c.S("getSecretPhrase, received the phrase!");
                                    oVar.a(pd5Var, null);
                                    return;
                                }
                                c.m("getSecretPhrase: mnemonic public key doesn't match one from server: server=" + Utilities.f(bArr8) + " derived=" + Utilities.f(secretPhraseToPublicKey));
                                pd5Var.close();
                                oVar.a(null, "WALLET_WORDS_DONT_MATCH");
                                b = 0;
                            } catch (Throwable th3) {
                                th = th3;
                                if (pd5Var != null) {
                                    try {
                                        pd5Var.close();
                                    } finally {
                                        if (bArr3 != null) {
                                            Arrays.fill(bArr3, (byte) 0);
                                        }
                                    }
                                }
                                oVar.a(null, th.getMessage() == null ? "NULL_ERROR" : th.getMessage());
                                c.n("getSecretPhrase: encryption error", th);
                                if (bArr3 != null) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        pd5Var = null;
                    }
                }
                Arrays.fill(bArr3, b);
                return;
            case 9:
                ge5 ge5Var = (ge5) this.b;
                yvc yvcVar2 = (yvc) this.d;
                long j11 = this.c;
                String str = (String) this.e;
                if (yvcVar2 != null) {
                    if (j11 != ge5Var.l()) {
                        str = "STORAGE_CANCELED";
                    }
                    yvcVar2.a(str);
                    return;
                }
                return;
            case 10:
                ge5 ge5Var2 = (ge5) this.b;
                pd5 pd5Var2 = (pd5) this.e;
                try {
                    new pnc((Object) ge5Var2, this.d, this.c, (byte) 4).a(pd5Var2);
                    if (pd5Var2 != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (pd5Var2 != null) {
                        pd5Var2.close();
                    }
                }
            case 11:
                rk5 rk5Var = (rk5) this.b;
                long j12 = this.c;
                ee[] eeVarArr = (ee[]) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                bg2 bg2Var = rk5Var.S2;
                if (bg2Var == null || rk5Var.k2) {
                    return;
                }
                bg2Var.a(j12);
                rk5Var.x0(true);
                wo5 wo5Var = rk5Var.x3;
                if (wo5Var != null) {
                    wo5Var.dismiss();
                }
                try {
                    eeVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                eeVarArr[0] = null;
                rk5Var.X0().k(0L, 34, user2, rk5Var.R2, null, null);
                return;
            case 12:
                TLObject tLObject = (TLObject) this.d;
                ep7 ep7Var3 = (ep7) this.b;
                long j13 = this.c;
                t46 t46Var = (t46) this.e;
                String str2 = LaunchActivity.G1;
                if (!(tLObject instanceof TL_stories.TL_stories_peerStories)) {
                    t46Var.run();
                    return;
                }
                TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                ep7Var3.k4(tL_stories_peerStories.users, false);
                ep7Var3.O1().c0(j13, tL_stories_peerStories.stories);
                t46Var.run();
                return;
            case 13:
                rd6 rd6Var = (rd6) this.b;
                LaunchActivity launchActivity = rd6Var.h;
                String str3 = (String) this.d;
                long j14 = this.c;
                e eVar = (e) this.e;
                if (str3 != null) {
                    k5 a = k5.a(launchActivity.S);
                    int i11 = a.a;
                    long j15 = -j14;
                    if (ep7.s1(i11).g1(j15, false, null) != null) {
                        TLRPC.Chat M02 = ep7.s1(i11).M0(Long.valueOf(j15));
                        ep7.s1(i11).j1(j14);
                        u5d.l(M02, null, false, Boolean.valueOf(!r1.b.rtmp_stream), launchActivity, eVar, a);
                        return;
                    }
                    TLRPC.ChatFull N0 = ep7.s1(i11).N0(j15);
                    if (N0 != null) {
                        if (N0.call != null) {
                            ep7.s1(i11).g1(j15, true, new qd6(rd6Var, a, j14, eVar, (byte) 0));
                            return;
                        } else {
                            if (eVar.getParentActivity() != null) {
                                xv2.v(null, 2131748837, d51.b0(eVar), R.raw.linkbroken, 36);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 14:
                l47 l47Var = (l47) this.b;
                kbc kbcVar = (kbc) this.d;
                long j16 = this.c;
                ArrayList arrayList5 = (ArrayList) this.e;
                lbc.a(kbcVar);
                l47Var.getNotificationCenter().k(58, Long.valueOf(j16), arrayList5, null);
                return;
            case 15:
                a();
                return;
            case 16:
                ep7 ep7Var4 = (ep7) this.b;
                long j17 = this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.e;
                ep7Var4.W0.e(j17);
                if (arrayList6 != null) {
                    c = 0;
                    ep7Var4.A5(0, -j17, arrayList6);
                    ep7Var4.getNotificationCenter().k(3, new Object[0]);
                } else {
                    c = 0;
                }
                v18 notificationCenter = ep7Var4.getNotificationCenter();
                Long valueOf = Long.valueOf(j17);
                Long valueOf2 = Long.valueOf(tL_channels_channelParticipant.participant.inviter_id);
                Object[] objArr = new Object[2];
                objArr[c] = valueOf;
                objArr[1] = valueOf2;
                notificationCenter.k(v18.v1, objArr);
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
                bh9 bh9Var = (bh9) this.b;
                sr7 sr7Var = (sr7) this.d;
                long j18 = this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                try {
                    SQLiteDatabase sQLiteDatabase2 = sr7Var.b;
                    SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT topic_id, name, order_value, count FROM business_replies ORDER BY order_value ASC", new Object[0]);
                    while (queryFinalized.next()) {
                        try {
                            try {
                                try {
                                    ah9 ah9Var = new ah9();
                                    ah9Var.a = queryFinalized.intValue(0);
                                    ah9Var.b = queryFinalized.stringValue(1);
                                    ah9Var.c = queryFinalized.intValue(2);
                                    ah9Var.f = queryFinalized.intValue(3);
                                    arrayList7.add(ah9Var);
                                } catch (Exception e) {
                                    e = e;
                                    sQLiteCursor = queryFinalized;
                                    z = true;
                                    try {
                                        pj4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        cm.f3(new uf8((Object) bh9Var, (Object) arrayList8, (Object) arrayList9, (Object) arrayList7, (Object) runnable, (byte) 16));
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
                            ah9 ah9Var2 = (ah9) arrayList7.get(i12);
                            boolean z3 = z2;
                            sQLiteCursor2 = queryFinalized;
                            int i13 = i12;
                            try {
                                Object[] objArr2 = new Object[1];
                                objArr2[z3 ? 1 : 0] = Integer.valueOf(ah9Var2.a);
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
                                    sr7.d(TLdeserialize, arrayList10, arrayList11, null);
                                    j = j18;
                                    ug7 ug7Var3 = new ug7(bh9Var.a, TLdeserialize, false, true);
                                    ah9Var2.e = ug7Var3;
                                    ah9Var2.d = TLdeserialize.id;
                                    ug7Var3.r0(false);
                                    ah9Var2.e.l(ah9Var2.a, ah9Var2.b);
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
                                pj4.g(e, z);
                                if (sQLiteCursor != null) {
                                }
                                cm.f3(new uf8((Object) bh9Var, (Object) arrayList8, (Object) arrayList9, (Object) arrayList7, (Object) runnable, (byte) 16));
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
                        sr7Var.R(TextUtils.join(",", arrayList11), arrayList9);
                    }
                    if (!arrayList10.isEmpty()) {
                        sr7Var.m0(arrayList10, arrayList8, false);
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
                cm.f3(new uf8((Object) bh9Var, (Object) arrayList8, (Object) arrayList9, (Object) arrayList7, (Object) runnable, (byte) 16));
                return;
        }
    }

    public /* synthetic */ jm7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ jm7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ jm7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public /* synthetic */ jm7(TLObject tLObject, ep7 ep7Var, long j, t46 t46Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = ep7Var;
        this.c = j;
        this.e = t46Var;
    }
}
