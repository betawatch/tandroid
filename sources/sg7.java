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

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class sg7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ sg7(q95 q95Var, z85 z85Var, zmc zmcVar, long j) {
        this.a = (byte) 10;
        this.b = q95Var;
        this.e = z85Var;
        this.d = zmcVar;
        this.c = j;
    }

    private final void a() {
        mj7 mj7Var = (mj7) this.b;
        TLObject tLObject = (TLObject) this.d;
        j86 j86Var = (j86) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            mj7Var.k4(groupcall.users, false);
            mj7Var.d4(groupcall.chats, false);
            ze2 ze2Var = new ze2();
            ze2Var.v(mj7Var.getAccountInstance(), j, groupcall);
            mj7Var.f1.k(groupcall.call.id, ze2Var);
            mj7Var.g1.k(j, ze2Var);
            mj7Var.getNotificationCenter().k(sv7.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (j86Var != null) {
                j86Var.run();
            }
        }
        mj7Var.o1.remove(Long.valueOf(j));
    }

    private final void b() {
        mj7 mj7Var = (mj7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat M0 = mj7Var.M0(Long.valueOf(this.c));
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
        mj7Var.getMessagesStorage().q1(null, arrayList2, true, true);
        mj7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
        runnable.run();
    }

    private final void c() {
        mj7 mj7Var = (mj7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = mj7Var.X;
        uo6 uo6Var = mj7Var.J1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) uo6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                uo6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) mj7Var.U.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                bb7 bb7Var = (bb7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        bb7 bb7Var2 = (bb7) arrayList2.get(i2);
                        if (bb7Var.f1() == bb7Var2.f1()) {
                            arrayList4.set(i, bb7Var2);
                            if (bb7Var2.k.peer_id.channel_id == 0) {
                                bb7 bb7Var3 = (bb7) sparseArray.get(bb7Var2.f1());
                                sparseArray.remove(bb7Var2.f1());
                                if (bb7Var3 != null) {
                                    sparseArray.put(bb7Var3.f1(), bb7Var3);
                                }
                            }
                            mj7Var.getNotificationCenter().k(sv7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        mj7Var.getNotificationCenter().k(sv7.o0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        long j;
        am7 am7Var = (am7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        uo6 uo6Var = new uo6();
        uo6 uo6Var2 = new uo6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                yd9 d = yd9.d(tL_messageReactions.results.get(i).reaction);
                uo6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                yd9 d2 = yd9.d(tL_messageReactions2.results.get(i2).reaction);
                uo6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z = false;
        while (true) {
            int m = uo6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = uo6Var.j(i3);
            yd9 yd9Var = (yd9) uo6Var.n(i3);
            if (!uo6Var2.d(j2)) {
                z = am7Var.getMessagesController().H5(j, yd9Var, false) || z;
            }
            i3++;
        }
        for (int i4 = 0; i4 < uo6Var2.m(); i4++) {
            long j3 = uo6Var2.j(i4);
            yd9 yd9Var2 = (yd9) uo6Var2.n(i4);
            if (!uo6Var.d(j3)) {
                z = am7Var.getMessagesController().H5(j, yd9Var2, true) || z;
            }
        }
        if (z) {
            if (j != 0) {
                am7Var.getMessagesController().F5(0L);
            }
            am7Var.getMessagesController().F5(j);
        }
    }

    private final void e() {
        am7 am7Var = (am7) this.b;
        am7Var.getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, this.c);
    }

    private final void f() {
        am7 am7Var = (am7) this.b;
        TLRPC.User[] userArr = (TLRPC.User[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        userArr[0] = am7Var.i0(this.c);
        countDownLatch.countDown();
    }

    private final void g() {
        am7 am7Var = (am7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        am7Var.getFileLoader().h(arrayList);
        am7Var.getMessagesController().t3(arrayList2, this.c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r5 == null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void h() {
        am7 am7Var = (am7) this.b;
        long j = this.c;
        Boolean[] boolArr = (Boolean[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = am7Var.b.queryFinalized("SELECT date FROM dialogs WHERE did = " + j, new Object[0]);
                boolArr[0] = Boolean.valueOf(sQLiteCursor.next());
            } catch (Exception e) {
                am7Var.p(e, true);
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
        am7 am7Var = (am7) this.b;
        long j = this.c;
        Integer[] numArr = (Integer[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        am7Var.getClass();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = am7Var.b.queryFinalized("SELECT pts FROM dialogs WHERE did = " + (-j), new Object[0]);
                if (sQLiteCursor.next()) {
                    numArr[0] = Integer.valueOf(sQLiteCursor.intValue(0));
                }
            } catch (Exception e) {
                am7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            try {
                countDownLatch.countDown();
            } catch (Exception e2) {
                am7Var.p(e2, true);
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void j() {
        am7 am7Var = (am7) this.b;
        TLRPC.Chat[] chatArr = (TLRPC.Chat[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        chatArr[0] = am7Var.P(this.c);
        countDownLatch.countDown();
    }

    private final void k() {
        am7 am7Var = (am7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                am7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    am7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                am7Var.p(e, true);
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
        uo6 uo6Var;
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
        am7 am7Var = (am7) this.b;
        long j = this.c;
        TLRPC.Poll poll = (TLRPC.Poll) this.d;
        TLRPC.PollResults pollResults = (TLRPC.PollResults) this.e;
        boolean z = true;
        SQLiteCursor sQLiteCursor3 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = am7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT uid, mid FROM polls_v2 WHERE id = " + j, new Object[0]);
                uo6 uo6Var2 = null;
                while (queryFinalized2.next()) {
                    try {
                        try {
                            try {
                                long longValue = queryFinalized2.longValue(0);
                                if (uo6Var2 == null) {
                                    uo6Var2 = new uo6();
                                }
                                ArrayList arrayList2 = (ArrayList) uo6Var2.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    uo6Var2.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized2.intValue(1)));
                            } catch (Exception e) {
                                e = e;
                                sQLiteCursor3 = queryFinalized2;
                                am7Var.p(e, z);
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
                if (uo6Var2 != null) {
                    am7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = am7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast2 = am7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                    int m = uo6Var2.m();
                    for (int i8 = 0; i8 < m; i8++) {
                        long j2 = uo6Var2.j(i8);
                        ArrayList arrayList3 = (ArrayList) uo6Var2.n(i8);
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Integer num = (Integer) arrayList3.get(i9);
                            SQLitePreparedStatement sQLitePreparedStatement5 = executeFast;
                            int i10 = size;
                            int i11 = 0;
                            boolean z2 = false;
                            while (i11 < 2) {
                                SQLiteDatabase sQLiteDatabase2 = am7Var.b;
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
                                            am7Var.p(e, z);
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
                                        TLdeserialize.readAttachPath(byteBufferValue, am7Var.getUserConfig().n);
                                        byteBufferValue.reuse();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                            if (poll != null) {
                                                tL_messageMediaPoll.poll = poll;
                                            }
                                            if (pollResults != null) {
                                                bb7.h6(tL_messageMediaPoll, pollResults);
                                            }
                                            bb7.u5(TLdeserialize);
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
                                SQLiteDatabase sQLiteDatabase3 = am7Var.b;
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
                    SQLitePreparedStatement executeFast3 = am7Var.b.executeFast("UPDATE media_v4 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast4 = am7Var.b.executeFast("UPDATE media_topics SET data = ? WHERE mid = ? AND uid = ? AND topic_id = ?");
                    int m2 = uo6Var2.m();
                    SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                    int i15 = 0;
                    while (i15 < m2) {
                        try {
                            long j3 = uo6Var2.j(i15);
                            ArrayList arrayList4 = (ArrayList) uo6Var2.n(i15);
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
                                            SQLiteDatabase sQLiteDatabase4 = am7Var.b;
                                            if (z3) {
                                                Locale locale5 = Locale.US;
                                                sQLitePreparedStatement = executeFast4;
                                                StringBuilder sb2 = new StringBuilder();
                                                uo6Var = uo6Var2;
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
                                                uo6Var = uo6Var2;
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
                                                        TLdeserialize2.readAttachPath(byteBufferValue2, am7Var.getUserConfig().n);
                                                        byteBufferValue2.reuse();
                                                        TLRPC.MessageMedia messageMedia2 = TLdeserialize2.media;
                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                            TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                            if (poll != null) {
                                                                tL_messageMediaPoll2.poll = poll;
                                                            }
                                                            if (pollResults != null) {
                                                                bb7.h6(tL_messageMediaPoll2, pollResults);
                                                            }
                                                            bb7.u5(TLdeserialize2);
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
                                                        uo6Var2 = uo6Var;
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
                                                uo6Var2 = uo6Var;
                                                m2 = i;
                                                arrayList4 = arrayList;
                                                i15 = i3;
                                                size2 = i5;
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor7 = queryFinalized2;
                                                sQLiteCursor3 = sQLiteCursor7;
                                                z = true;
                                                am7Var.p(e, z);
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
                                    uo6Var2 = uo6Var2;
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
                            uo6Var2 = uo6Var2;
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
                    am7Var.b.commitTransaction();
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
        Drawable[] drawableArr = PhotoViewer.f9;
        long j = this.c;
        zec zecVar = new zec(photoViewer, str, uu6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            bm.A0(photoViewer.D2, createBitmap, new h28(zecVar, createBitmap, (byte) 24));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            zecVar.a(rga.r(uu6Var.I, j, null, true));
        } else {
            zecVar.a(bitmap);
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(3:9|10|12)|6|7) */
    /* JADX WARN: Code restructure failed: missing block: B:49:0x0131, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x010f, code lost:
    
        r6 = r9;
        r5 = true;
     */
    /* JADX WARN: Removed duplicated region for block: B:25:0x014f  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        un9 un9Var;
        j0a j0aVar;
        z85 z85Var;
        byte b;
        byte[] decrypt_message_for_one;
        SerializedData serializedData;
        TL_wallet.mnemonic_decryptedKeyPart mnemonic_decryptedkeypart;
        byte b2;
        byte[] bArr;
        byte[] bArr2;
        byte b3;
        char c;
        SQLiteCursor sQLiteCursor;
        boolean z;
        SQLiteDatabase sQLiteDatabase;
        long j;
        NativeByteBuffer byteBufferValue;
        boolean z2 = false;
        switch (this.a) {
            case 0:
                mj7 mj7Var = (mj7) this.b;
                zmc zmcVar = (zmc) this.d;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.e;
                long j2 = this.c;
                if (zmcVar != null) {
                    zmcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    dk.f(mj7Var.currentAccount, mj7Var.M0(Long.valueOf(j2)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                mj7 mj7Var2 = (mj7) this.b;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.d;
                TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) this.e;
                long j3 = this.c;
                uo6 uo6Var = mj7Var2.U;
                ConcurrentHashMap concurrentHashMap = mj7Var2.S;
                ConcurrentHashMap concurrentHashMap2 = mj7Var2.R;
                mj7Var2.k4(tL_help_promoData.users, false);
                mj7Var2.d4(tL_help_promoData.chats, false);
                mj7Var2.k4(tL_messages_peerDialogs.users, false);
                mj7Var2.d4(tL_messages_peerDialogs.chats, false);
                TLRPC.Dialog dialog = mj7Var2.s2;
                if (dialog != null) {
                    long j4 = dialog.id;
                    if (j4 < 0) {
                        TLRPC.Chat M0 = mj7Var2.M0(Long.valueOf(-j4));
                        if (bf2.r0(M0) || M0.restricted) {
                            mj7Var2.r4(mj7Var2.s2);
                        }
                    } else {
                        mj7Var2.r4(dialog);
                    }
                }
                TLRPC.Dialog dialog2 = tL_messages_peerDialogs.dialogs.get(0);
                mj7Var2.s2 = dialog2;
                dialog2.id = j3;
                dialog2.folder_id = 0;
                if (si3.x(dialog2)) {
                    LongSparseIntArray longSparseIntArray = mj7Var2.R0;
                    TLRPC.Dialog dialog3 = mj7Var2.s2;
                    longSparseIntArray.put(-dialog3.id, dialog3.pts);
                }
                Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(mj7Var2.s2.id));
                if (num == null) {
                    num = r12;
                }
                concurrentHashMap2.put(Long.valueOf(mj7Var2.s2.id), Integer.valueOf(Math.max(num.intValue(), mj7Var2.s2.read_inbox_max_id)));
                Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(mj7Var2.s2.id));
                concurrentHashMap.put(Long.valueOf(mj7Var2.s2.id), Integer.valueOf(Math.max((num2 != null ? num2 : 0).intValue(), mj7Var2.s2.read_outbox_max_id)));
                mj7Var2.T.k(j3, mj7Var2.s2);
                if (!tL_messages_peerDialogs.messages.isEmpty()) {
                    uo6 uo6Var2 = new uo6();
                    uo6 uo6Var3 = new uo6();
                    for (int i = 0; i < tL_messages_peerDialogs.users.size(); i++) {
                        TLRPC.User user = tL_messages_peerDialogs.users.get(i);
                        uo6Var2.k(user.id, user);
                    }
                    for (int i2 = 0; i2 < tL_messages_peerDialogs.chats.size(); i2++) {
                        TLRPC.Chat chat = tL_messages_peerDialogs.chats.get(i2);
                        uo6Var3.k(chat.id, chat);
                    }
                    bb7 bb7Var = new bb7(mj7Var2.currentAccount, tL_messages_peerDialogs.messages.get(0), uo6Var2, uo6Var3, false, true);
                    ArrayList arrayList = (ArrayList) uo6Var.f(j3);
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    if (arrayList.size() > 0 && arrayList.get(0) != null && ((bb7) arrayList.get(0)).B2() && ((bb7) arrayList.get(0)).e1() != bb7Var.e1()) {
                        arrayList.clear();
                    }
                    arrayList.add(bb7Var);
                    uo6Var.k(j3, arrayList);
                    TLRPC.Dialog dialog4 = mj7Var2.s2;
                    if (dialog4.last_message_date == 0) {
                        dialog4.last_message_date = bb7Var.k.date;
                    }
                    mj7Var2.l4.d(j3);
                }
                mj7Var2.i5(null);
                mj7Var2.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 2:
                q40 q40Var = (q40) this.b;
                n40 n40Var = (n40) this.d;
                long j5 = this.c;
                byte[] bArr3 = (byte[]) this.e;
                if (q40Var.G == 7) {
                    long length = n40Var.b.length();
                    q40Var.a(n40Var, length);
                    synchronized (q40Var.l) {
                        if (n40Var.d && !n40Var.e) {
                            n40Var.e = true;
                            q40Var.k.execute(new f40(q40Var, n40Var, length, j5, (byte) 1));
                            q40Var.C = new t30(n40Var.b, j5, bArr3);
                            q40Var.u(8);
                            v37 v37Var = q40Var.f;
                            t30 t30Var = q40Var.C;
                            MediaController mediaController = ((du6) v37Var.b).a;
                            ConcurrentHashMap concurrentHashMap3 = MediaController.K1;
                            mediaController.o(t30Var);
                            q40Var.c();
                            q40Var.v();
                            q40Var.m("completed");
                        }
                    }
                    return;
                }
                return;
            case 3:
                r11 r11Var = (r11) this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                m01 m01Var = (m01) this.e;
                long j6 = this.c;
                if (arrayList2 != null && (un9Var = r11Var.f) != null && (j0aVar = ((p0a) un9Var.b).d) != null) {
                    j0aVar.onStreamChannels(arrayList2);
                }
                m01Var.a(j6);
                return;
            case 4:
                ((CameraController) this.b).lambda$finishRecordingVideo$15((File) this.d, (Bitmap) this.e, this.c);
                return;
            case 5:
                b32 b32Var = (b32) this.b;
                long j7 = this.c;
                gw1 gw1Var = (gw1) this.d;
                ayb aybVar = (ayb) this.e;
                Context context = b32Var.getContext();
                int i3 = b32Var.N2;
                qd7 qd7Var = gw1Var.y5;
                if (qd7Var == null) {
                    qd7Var = qd7.a();
                }
                new pd7(context, i3, j7, qd7Var, gw1Var, aybVar, 0, new ux1((Object) b32Var, (Object) gw1Var, (byte) 3)).show();
                return;
            case 6:
                ie2 ie2Var = (ie2) this.b;
                bb7 bb7Var2 = (bb7) this.d;
                long j8 = this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                boolean i32 = bb7Var2.i3();
                gw1 gw1Var2 = ie2Var.a;
                ngb.a(gw1Var2.getCurrentAccount(), j8, bb7Var2, storyItem);
                ArrayList arrayList3 = new ArrayList();
                bb7Var2.M1 = true;
                arrayList3.add(bb7Var2);
                gw1Var2.getMessagesStorage().a.b(new kc2(ie2Var, arrayList3, (byte) 6));
                if (!i32 && bb7Var2.i3() && bb7Var2.D == 24) {
                    gw1Var2.cd(arrayList3, true);
                    return;
                } else {
                    gw1Var2.cd(arrayList3, false);
                    return;
                }
            case 7:
                om3 om3Var = (om3) this.b;
                ri7 ri7Var = (ri7) this.d;
                TLRPC.Dialog dialog5 = (TLRPC.Dialog) this.e;
                long j9 = this.c;
                int i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (ri7Var != null) {
                    LongSparseIntArray longSparseIntArray2 = ri7Var.j;
                    if (om3Var.I3(dialog5)) {
                        int size = longSparseIntArray2.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            i4 = Math.min(i4, longSparseIntArray2.valueAt(i5));
                        }
                        i4 -= om3Var.Q2;
                    }
                }
                int i6 = i4;
                TLRPC.EncryptedChat a1 = si3.B(j9) ? om3Var.getMessagesController().a1(Integer.valueOf((int) (4294967295L & j9))) : null;
                UndoView w3 = om3Var.w3();
                if (w3 != null) {
                    if (om3Var.I3(dialog5)) {
                        om3Var.M4(j9, false, ri7Var, i6, true);
                        w3.k(0L, 79, 1, 1600, null, null);
                    } else {
                        om3Var.M4(j9, true, ri7Var, i6, true);
                        w3.k(0L, 78, 1, 1600, null, null);
                        if (ri7Var != null) {
                            ArrayList arrayList4 = ri7Var.h;
                            if (a1 != null) {
                                if (!arrayList4.contains(Long.valueOf(a1.user_id))) {
                                    ri7Var.h.add(Long.valueOf(a1.user_id));
                                }
                            } else if (!arrayList4.contains(Long.valueOf(j9))) {
                                ri7Var.h.add(Long.valueOf(j9));
                            }
                        }
                    }
                    if (ri7Var != null) {
                        nj4.A0(ri7Var, ri7Var.g, ri7Var.b, ri7Var.c, ri7Var.n, ri7Var.m, ri7Var.h, ri7Var.i, ri7Var.j, false, false, true, true, false, om3Var, null);
                    }
                    om3Var.getMessagesController().y4(om3Var.Y2, 0L, null);
                    om3Var.q5(true);
                    if (om3Var.f0 != null) {
                        int i7 = 0;
                        while (true) {
                            nm3[] nm3VarArr = om3Var.f0;
                            if (i7 < nm3VarArr.length) {
                                nm3VarArr[i7].d.I = false;
                                i7++;
                            }
                        }
                    }
                    int i8 = mj7.w5;
                    om3Var.H5(196608, true);
                    return;
                }
                return;
            case 8:
                c cVar = (c) this.b;
                TL_wallet.encryptedSecretPhrasePart[] encryptedsecretphrasepartArr = (TL_wallet.encryptedSecretPhrasePart[]) this.d;
                long j10 = this.c;
                p pVar = (p) this.e;
                int i9 = 0;
                byte[] bArr4 = null;
                while (true) {
                    try {
                        if (i9 < encryptedsecretphrasepartArr.length) {
                            byte[] copyOfRange = Arrays.copyOfRange(encryptedsecretphrasepartArr[i9].data, 0, 32);
                            byte[] bArr5 = encryptedsecretphrasepartArr[i9].data;
                            byte[] copyOfRange2 = Arrays.copyOfRange(bArr5, 32, bArr5.length);
                            long key_from_public_key = ConferenceCall.key_from_public_key(copyOfRange);
                            decrypt_message_for_one = ConferenceCall.decrypt_message_for_one(ConferenceCall.key_from_ecdh(j10, key_from_public_key), copyOfRange2);
                            ConferenceCall.key_destroy(key_from_public_key);
                            serializedData = new SerializedData(decrypt_message_for_one);
                            try {
                                mnemonic_decryptedkeypart = TL_wallet.mnemonic_decryptedKeyPart.TLdeserialize(serializedData, serializedData.readInt32(false), false);
                                if (mnemonic_decryptedkeypart != null) {
                                    try {
                                        byte[] bArr6 = mnemonic_decryptedkeypart.share;
                                        if (bArr6 != null) {
                                            if (bArr4 == null) {
                                                bArr4 = (byte[]) bArr6.clone();
                                            } else if (bArr6.length != bArr4.length) {
                                                c.m("getSecretPhrase: part " + i9 + " has length " + mnemonic_decryptedkeypart.share.length + " while other had " + bArr4.length);
                                                pVar.a(null, "WALLET_PART_SHARE_UNEQUAL_LENGHTS");
                                                byte[] bArr7 = mnemonic_decryptedkeypart.share;
                                                if (bArr7 != null) {
                                                    b = 0;
                                                    Arrays.fill(bArr7, (byte) 0);
                                                } else {
                                                    b = 0;
                                                }
                                                Arrays.fill(decrypt_message_for_one, b);
                                                serializedData.cleanup();
                                            } else {
                                                for (int i10 = 0; i10 < bArr4.length; i10++) {
                                                    bArr4[i10] = (byte) (bArr4[i10] ^ mnemonic_decryptedkeypart.share[i10]);
                                                }
                                            }
                                            byte[] bArr8 = mnemonic_decryptedkeypart.share;
                                            if (bArr8 != null) {
                                                b3 = 0;
                                                Arrays.fill(bArr8, (byte) 0);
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
                        } else if (bArr4 == null) {
                            c.m("getSecretPhrase: no parts???");
                            pVar.a(null, "WALLET_NO_PARTS");
                            if (bArr4 == null) {
                                return;
                            } else {
                                b = 0;
                            }
                        } else {
                            z85Var = new z85(bArr4);
                            try {
                                Arrays.fill(bArr4, (byte) 0);
                                byte[] secretPhraseToPublicKey = WalletEngine2.secretPhraseToPublicKey(z85Var);
                                TL_wallet.WalletState walletState = cVar.e;
                                byte[] bArr9 = walletState instanceof TL_wallet.TL_walletState ? ((TL_wallet.TL_walletState) walletState).public_key : null;
                                if (secretPhraseToPublicKey != null && bArr9 != null && Arrays.equals(secretPhraseToPublicKey, bArr9)) {
                                    Arrays.fill(bArr4, (byte) 0);
                                    c.S("getSecretPhrase, received the phrase!");
                                    pVar.a(z85Var, null);
                                    return;
                                }
                                c.m("getSecretPhrase: mnemonic public key doesn't match one from server: server=" + Utilities.f(bArr9) + " derived=" + Utilities.f(secretPhraseToPublicKey));
                                z85Var.close();
                                pVar.a(null, "WALLET_WORDS_DONT_MATCH");
                                b = 0;
                            } catch (Throwable th3) {
                                th = th3;
                                if (z85Var != null) {
                                    try {
                                        z85Var.close();
                                    } finally {
                                        if (bArr4 != null) {
                                            Arrays.fill(bArr4, (byte) 0);
                                        }
                                    }
                                }
                                pVar.a(null, th.getMessage() == null ? "NULL_ERROR" : th.getMessage());
                                c.n("getSecretPhrase: encryption error", th);
                                if (bArr4 != null) {
                                    return;
                                } else {
                                    return;
                                }
                            }
                        }
                    } catch (Throwable th4) {
                        th = th4;
                        z85Var = null;
                    }
                }
                c.m("getSecretPhrase: couldn't decrypt " + i9 + " part");
                pVar.a(null, "WALLET_PART_" + i9 + "_CANT_DECRYPT");
                if (mnemonic_decryptedkeypart == null || (bArr2 = mnemonic_decryptedkeypart.share) == null) {
                    b = 0;
                } else {
                    b = 0;
                    Arrays.fill(bArr2, (byte) 0);
                }
                Arrays.fill(decrypt_message_for_one, b);
                serializedData.cleanup();
                if (bArr4 != null) {
                    Arrays.fill(bArr4, b);
                    return;
                }
                return;
            case 9:
                q95 q95Var = (q95) this.b;
                zmc zmcVar2 = (zmc) this.d;
                long j11 = this.c;
                String str = (String) this.e;
                if (zmcVar2 != null) {
                    if (j11 != q95Var.l()) {
                        str = "STORAGE_CANCELED";
                    }
                    zmcVar2.a(str);
                    return;
                }
                return;
            case 10:
                q95 q95Var2 = (q95) this.b;
                z85 z85Var2 = (z85) this.e;
                try {
                    new xec((Object) q95Var2, this.d, this.c, (byte) 4).a(z85Var2);
                    if (z85Var2 != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (z85Var2 != null) {
                        z85Var2.close();
                    }
                }
            case 11:
                vf5 vf5Var = (vf5) this.b;
                long j12 = this.c;
                de[] deVarArr = (de[]) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                ze2 ze2Var = vf5Var.P2;
                if (ze2Var == null || vf5Var.h2) {
                    return;
                }
                ze2Var.a(j12);
                vf5Var.y0(true);
                ck5 ck5Var = vf5Var.u3;
                if (ck5Var != null) {
                    ck5Var.dismiss();
                }
                try {
                    deVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                deVarArr[0] = null;
                vf5Var.X0().k(0L, 34, user2, vf5Var.O2, null, null);
                return;
            case 12:
                TLObject tLObject = (TLObject) this.d;
                mj7 mj7Var3 = (mj7) this.b;
                long j13 = this.c;
                sz5 sz5Var = (sz5) this.e;
                String str2 = LaunchActivity.D1;
                if (!(tLObject instanceof TL_stories.TL_stories_peerStories)) {
                    sz5Var.run();
                    return;
                }
                TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                mj7Var3.k4(tL_stories_peerStories.users, false);
                mj7Var3.O1().c0(j13, tL_stories_peerStories.stories);
                sz5Var.run();
                return;
            case 13:
                k86 k86Var = (k86) this.b;
                LaunchActivity launchActivity = k86Var.h;
                String str3 = (String) this.d;
                long j14 = this.c;
                e eVar = (e) this.e;
                if (str3 != null) {
                    k5 a = k5.a(launchActivity.P);
                    int i11 = a.a;
                    long j15 = -j14;
                    if (mj7.s1(i11).g1(j15, false, null) != null) {
                        TLRPC.Chat M02 = mj7.s1(i11).M0(Long.valueOf(j15));
                        mj7.s1(i11).j1(j14);
                        jvc.l(M02, null, false, Boolean.valueOf(!r1.b.rtmp_stream), launchActivity, eVar, a);
                        return;
                    }
                    TLRPC.ChatFull N0 = mj7.s1(i11).N0(j15);
                    if (N0 != null) {
                        if (N0.call != null) {
                            mj7.s1(i11).g1(j15, true, new j86(k86Var, a, j14, eVar, (byte) 0));
                            return;
                        } else {
                            if (eVar.getParentActivity() != null) {
                                zu2.u(null, 2131748873, m41.b0(eVar), R.raw.linkbroken, 36);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 14:
                qy6 qy6Var = (qy6) this.b;
                z2c z2cVar = (z2c) this.d;
                long j16 = this.c;
                ArrayList arrayList5 = (ArrayList) this.e;
                a3c.a(z2cVar);
                qy6Var.getNotificationCenter().k(58, Long.valueOf(j16), arrayList5, null);
                return;
            case 15:
                a();
                return;
            case 16:
                mj7 mj7Var4 = (mj7) this.b;
                long j17 = this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.e;
                mj7Var4.T0.e(j17);
                if (arrayList6 != null) {
                    c = 0;
                    mj7Var4.A5(0, -j17, arrayList6);
                    mj7Var4.getNotificationCenter().k(3, new Object[0]);
                } else {
                    c = 0;
                }
                sv7 notificationCenter = mj7Var4.getNotificationCenter();
                Long valueOf = Long.valueOf(j17);
                Long valueOf2 = Long.valueOf(tL_channels_channelParticipant.participant.inviter_id);
                Object[] objArr = new Object[2];
                objArr[c] = valueOf;
                objArr[1] = valueOf2;
                notificationCenter.k(sv7.v1, objArr);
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
                ea9 ea9Var = (ea9) this.b;
                am7 am7Var = (am7) this.d;
                long j18 = this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                try {
                    SQLiteDatabase sQLiteDatabase2 = am7Var.b;
                    SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT topic_id, name, order_value, count FROM business_replies ORDER BY order_value ASC", new Object[0]);
                    while (queryFinalized.next()) {
                        try {
                            try {
                                da9 da9Var = new da9();
                                da9Var.a = queryFinalized.intValue(0);
                                da9Var.b = queryFinalized.stringValue(1);
                                da9Var.c = queryFinalized.intValue(2);
                                da9Var.f = queryFinalized.intValue(3);
                                arrayList7.add(da9Var);
                            } catch (Exception e) {
                                e = e;
                                z = true;
                                sQLiteCursor = queryFinalized;
                                try {
                                    cg4.g(e, z);
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    bm.f3(new c98((Object) ea9Var, (Object) arrayList8, (Object) arrayList9, (Object) arrayList7, (Object) runnable, (byte) 16));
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
                            if (sQLiteCursor != null) {
                            }
                            throw th;
                        }
                    }
                    queryFinalized.dispose();
                    ArrayList arrayList10 = new ArrayList();
                    ArrayList arrayList11 = new ArrayList();
                    int i12 = 0;
                    while (i12 < arrayList7.size()) {
                        da9 da9Var2 = (da9) arrayList7.get(i12);
                        boolean z3 = z2;
                        int i13 = i12;
                        Object[] objArr2 = new Object[1];
                        objArr2[z3 ? 1 : 0] = Integer.valueOf(da9Var2.a);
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
                            am7.d(TLdeserialize, arrayList10, arrayList11, null);
                            j = j18;
                            bb7 bb7Var3 = new bb7(ea9Var.a, TLdeserialize, false, true);
                            da9Var2.e = bb7Var3;
                            da9Var2.d = TLdeserialize.id;
                            bb7Var3.r0(false);
                            da9Var2.e.l(da9Var2.a, da9Var2.b);
                        }
                        queryFinalized.dispose();
                        i12 = i13 + 1;
                        sQLiteDatabase2 = sQLiteDatabase;
                        j18 = j;
                        z2 = false;
                    }
                    if (!arrayList11.isEmpty()) {
                        am7Var.R(TextUtils.join(",", arrayList11), arrayList9);
                    }
                    if (!arrayList10.isEmpty()) {
                        am7Var.m0(arrayList10, arrayList8, false);
                    }
                    queryFinalized.dispose();
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                    sQLiteCursor = null;
                } catch (Throwable th7) {
                    th = th7;
                    sQLiteCursor = null;
                }
                bm.f3(new c98((Object) ea9Var, (Object) arrayList8, (Object) arrayList9, (Object) arrayList7, (Object) runnable, (byte) 16));
                return;
        }
    }

    public /* synthetic */ sg7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ sg7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ sg7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public /* synthetic */ sg7(TLObject tLObject, mj7 mj7Var, long j, sz5 sz5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = mj7Var;
        this.c = j;
        this.e = sz5Var;
    }
}
