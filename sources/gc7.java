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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class gc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ gc7(d55 d55Var, v45 v45Var, rfc rfcVar, long j) {
        this.a = (byte) 10;
        this.b = d55Var;
        this.e = v45Var;
        this.d = rfcVar;
        this.c = j;
    }

    private final void a() {
        ye7 ye7Var = (ye7) this.b;
        TLObject tLObject = (TLObject) this.d;
        q36 q36Var = (q36) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            ye7Var.k4(groupcall.users, false);
            ye7Var.d4(groupcall.chats, false);
            be2 be2Var = new be2();
            be2Var.v(ye7Var.getAccountInstance(), j, groupcall);
            ye7Var.d1.k(groupcall.call.id, be2Var);
            ye7Var.e1.k(j, be2Var);
            ye7Var.getNotificationCenter().k(op7.v2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (q36Var != null) {
                q36Var.run();
            }
        }
        ye7Var.m1.remove(Long.valueOf(j));
    }

    private final void b() {
        ye7 ye7Var = (ye7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat N0 = ye7Var.N0(Long.valueOf(this.c));
        if (N0.usernames != null) {
            for (int i = 0; i < N0.usernames.size(); i++) {
                TLRPC.TL_username tL_username = N0.usernames.get(i);
                if (tL_username != null && tL_username.editable) {
                    tL_username.username = str;
                    break;
                }
            }
        }
        ArrayList<TLRPC.TL_username> arrayList = N0.usernames;
        if (arrayList == null || arrayList.size() >= 1) {
            if (N0.usernames == null) {
                N0.usernames = new ArrayList<>();
            }
            TLRPC.TL_username tL_username2 = new TLRPC.TL_username();
            tL_username2.username = str;
            tL_username2.active = true;
            tL_username2.editable = true;
            N0.usernames.add(0, tL_username2);
        } else {
            N0.username = str;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(N0);
        ye7Var.getMessagesStorage().n1(null, arrayList2, true, true);
        ye7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
        runnable.run();
    }

    private final void c() {
        ye7 ye7Var = (ye7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = ye7Var.V;
        zj6 zj6Var = ye7Var.H1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) zj6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                zj6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) ye7Var.S.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                s67 s67Var = (s67) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        s67 s67Var2 = (s67) arrayList2.get(i2);
                        if (s67Var.e1() == s67Var2.e1()) {
                            arrayList4.set(i, s67Var2);
                            if (s67Var2.k.peer_id.channel_id == 0) {
                                s67 s67Var3 = (s67) sparseArray.get(s67Var2.e1());
                                sparseArray.remove(s67Var2.e1());
                                if (s67Var3 != null) {
                                    sparseArray.put(s67Var3.e1(), s67Var3);
                                }
                            }
                            ye7Var.getNotificationCenter().k(op7.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        ye7Var.getNotificationCenter().k(op7.m0, Long.valueOf(j), arrayList2);
    }

    private final void d() {
        nh7 nh7Var = (nh7) this.b;
        nh7Var.getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, this.c);
    }

    private final void e() {
        long j;
        nh7 nh7Var = (nh7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        zj6 zj6Var = new zj6();
        zj6 zj6Var2 = new zj6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                l79 d = l79.d(tL_messageReactions.results.get(i).reaction);
                zj6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                l79 d2 = l79.d(tL_messageReactions2.results.get(i2).reaction);
                zj6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z = false;
        while (true) {
            int m = zj6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = zj6Var.j(i3);
            l79 l79Var = (l79) zj6Var.n(i3);
            if (!zj6Var2.d(j2)) {
                z = nh7Var.getMessagesController().H5(j, l79Var, false) || z;
            }
            i3++;
        }
        for (int i4 = 0; i4 < zj6Var2.m(); i4++) {
            long j3 = zj6Var2.j(i4);
            l79 l79Var2 = (l79) zj6Var2.n(i4);
            if (!zj6Var.d(j3)) {
                z = nh7Var.getMessagesController().H5(j, l79Var2, true) || z;
            }
        }
        if (z) {
            if (j != 0) {
                nh7Var.getMessagesController().F5(0L);
            }
            nh7Var.getMessagesController().F5(j);
        }
    }

    private final void f() {
        nh7 nh7Var = (nh7) this.b;
        TLRPC.User[] userArr = (TLRPC.User[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        userArr[0] = nh7Var.i0(this.c);
        countDownLatch.countDown();
    }

    private final void g() {
        nh7 nh7Var = (nh7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        nh7Var.getFileLoader().g(arrayList);
        nh7Var.getMessagesController().u3(arrayList2, this.c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r5 == null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void h() {
        nh7 nh7Var = (nh7) this.b;
        long j = this.c;
        Boolean[] boolArr = (Boolean[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = nh7Var.b.queryFinalized("SELECT date FROM dialogs WHERE did = " + j, new Object[0]);
                boolArr[0] = Boolean.valueOf(sQLiteCursor.next());
            } catch (Exception e) {
                nh7Var.p(e, true);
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
        nh7 nh7Var = (nh7) this.b;
        long j = this.c;
        Integer[] numArr = (Integer[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        nh7Var.getClass();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = nh7Var.b.queryFinalized("SELECT pts FROM dialogs WHERE did = " + (-j), new Object[0]);
                if (sQLiteCursor.next()) {
                    numArr[0] = Integer.valueOf(sQLiteCursor.intValue(0));
                }
            } catch (Exception e) {
                nh7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            try {
                countDownLatch.countDown();
            } catch (Exception e2) {
                nh7Var.p(e2, true);
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void j() {
        nh7 nh7Var = (nh7) this.b;
        TLRPC.Chat[] chatArr = (TLRPC.Chat[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        chatArr[0] = nh7Var.P(this.c);
        countDownLatch.countDown();
    }

    private final void k() {
        nh7 nh7Var = (nh7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                nh7Var.V(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    nh7Var.m0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                nh7Var.p(e, true);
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
        zj6 zj6Var;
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
        nh7 nh7Var = (nh7) this.b;
        long j = this.c;
        TLRPC.Poll poll = (TLRPC.Poll) this.d;
        TLRPC.PollResults pollResults = (TLRPC.PollResults) this.e;
        boolean z = true;
        SQLiteCursor sQLiteCursor3 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = nh7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT uid, mid FROM polls_v2 WHERE id = " + j, new Object[0]);
                zj6 zj6Var2 = null;
                while (queryFinalized2.next()) {
                    try {
                        try {
                            try {
                                long longValue = queryFinalized2.longValue(0);
                                if (zj6Var2 == null) {
                                    zj6Var2 = new zj6();
                                }
                                ArrayList arrayList2 = (ArrayList) zj6Var2.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    zj6Var2.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized2.intValue(1)));
                            } catch (Exception e) {
                                e = e;
                                sQLiteCursor3 = queryFinalized2;
                                nh7Var.p(e, z);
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
                if (zj6Var2 != null) {
                    nh7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = nh7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast2 = nh7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                    int m = zj6Var2.m();
                    for (int i8 = 0; i8 < m; i8++) {
                        long j2 = zj6Var2.j(i8);
                        ArrayList arrayList3 = (ArrayList) zj6Var2.n(i8);
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Integer num = (Integer) arrayList3.get(i9);
                            SQLitePreparedStatement sQLitePreparedStatement5 = executeFast;
                            int i10 = size;
                            int i11 = 0;
                            boolean z2 = false;
                            while (i11 < 2) {
                                SQLiteDatabase sQLiteDatabase2 = nh7Var.b;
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
                                            nh7Var.p(e, z);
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
                                        TLdeserialize.readAttachPath(byteBufferValue, nh7Var.getUserConfig().n);
                                        byteBufferValue.reuse();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                            if (poll != null) {
                                                tL_messageMediaPoll.poll = poll;
                                            }
                                            if (pollResults != null) {
                                                s67.c6(tL_messageMediaPoll, pollResults);
                                            }
                                            s67.p5(TLdeserialize);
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
                                SQLiteDatabase sQLiteDatabase3 = nh7Var.b;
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
                    SQLitePreparedStatement executeFast3 = nh7Var.b.executeFast("UPDATE media_v4 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast4 = nh7Var.b.executeFast("UPDATE media_topics SET data = ? WHERE mid = ? AND uid = ? AND topic_id = ?");
                    int m2 = zj6Var2.m();
                    SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                    int i15 = 0;
                    while (i15 < m2) {
                        try {
                            long j3 = zj6Var2.j(i15);
                            ArrayList arrayList4 = (ArrayList) zj6Var2.n(i15);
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
                                            SQLiteDatabase sQLiteDatabase4 = nh7Var.b;
                                            if (z3) {
                                                Locale locale5 = Locale.US;
                                                sQLitePreparedStatement = executeFast4;
                                                StringBuilder sb2 = new StringBuilder();
                                                zj6Var = zj6Var2;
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
                                                zj6Var = zj6Var2;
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
                                                        TLdeserialize2.readAttachPath(byteBufferValue2, nh7Var.getUserConfig().n);
                                                        byteBufferValue2.reuse();
                                                        TLRPC.MessageMedia messageMedia2 = TLdeserialize2.media;
                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                            TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                            if (poll != null) {
                                                                tL_messageMediaPoll2.poll = poll;
                                                            }
                                                            if (pollResults != null) {
                                                                s67.c6(tL_messageMediaPoll2, pollResults);
                                                            }
                                                            s67.p5(TLdeserialize2);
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
                                                        zj6Var2 = zj6Var;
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
                                                zj6Var2 = zj6Var;
                                                m2 = i;
                                                arrayList4 = arrayList;
                                                i15 = i3;
                                                size2 = i5;
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor7 = queryFinalized2;
                                                sQLiteCursor3 = sQLiteCursor7;
                                                z = true;
                                                nh7Var.p(e, z);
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
                                    zj6Var2 = zj6Var2;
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
                            zj6Var2 = zj6Var2;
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
                    nh7Var.b.commitTransaction();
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
        lq6 lq6Var = (lq6) this.e;
        Drawable[] drawableArr = PhotoViewer.e9;
        long j = this.c;
        s7c s7cVar = new s7c(photoViewer, str, lq6Var, j);
        if (photoViewer.E2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.D2.getWidth(), photoViewer.D2.getHeight(), Bitmap.Config.ARGB_8888);
            hm.z0(photoViewer.D2, createBitmap, new h78(s7cVar, createBitmap, (byte) 6));
            return;
        }
        TextureView textureView = photoViewer.C2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.C2.getHeight());
        if (bitmap == null) {
            s7cVar.a(jaa.r(lq6Var.I, j, null, true));
        } else {
            s7cVar.a(bitmap);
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
        y89 y89Var;
        eu9 eu9Var;
        v45 v45Var;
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
                ye7 ye7Var = (ye7) this.b;
                rfc rfcVar = (rfc) this.d;
                TLRPC.TL_messages_invitedUsers tL_messages_invitedUsers = (TLRPC.TL_messages_invitedUsers) this.e;
                long j2 = this.c;
                if (rfcVar != null) {
                    rfcVar.a(tL_messages_invitedUsers);
                    return;
                } else {
                    jk.f(ye7Var.currentAccount, ye7Var.N0(Long.valueOf(j2)), tL_messages_invitedUsers);
                    return;
                }
            case 1:
                ye7 ye7Var2 = (ye7) this.b;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.d;
                TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) this.e;
                long j3 = this.c;
                zj6 zj6Var = ye7Var2.S;
                ConcurrentHashMap concurrentHashMap = ye7Var2.Q;
                ConcurrentHashMap concurrentHashMap2 = ye7Var2.P;
                ye7Var2.k4(tL_help_promoData.users, false);
                ye7Var2.d4(tL_help_promoData.chats, false);
                ye7Var2.k4(tL_messages_peerDialogs.users, false);
                ye7Var2.d4(tL_messages_peerDialogs.chats, false);
                TLRPC.Dialog dialog = ye7Var2.q2;
                if (dialog != null) {
                    long j4 = dialog.id;
                    if (j4 < 0) {
                        TLRPC.Chat N0 = ye7Var2.N0(Long.valueOf(-j4));
                        if (de2.r0(N0) || N0.restricted) {
                            ye7Var2.r4(ye7Var2.q2);
                        }
                    } else {
                        ye7Var2.r4(dialog);
                    }
                }
                TLRPC.Dialog dialog2 = tL_messages_peerDialogs.dialogs.get(0);
                ye7Var2.q2 = dialog2;
                dialog2.id = j3;
                dialog2.folder_id = 0;
                if (fh3.x(dialog2)) {
                    LongSparseIntArray longSparseIntArray = ye7Var2.P0;
                    TLRPC.Dialog dialog3 = ye7Var2.q2;
                    longSparseIntArray.put(-dialog3.id, dialog3.pts);
                }
                Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(ye7Var2.q2.id));
                if (num == null) {
                    num = r12;
                }
                concurrentHashMap2.put(Long.valueOf(ye7Var2.q2.id), Integer.valueOf(Math.max(num.intValue(), ye7Var2.q2.read_inbox_max_id)));
                Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(ye7Var2.q2.id));
                concurrentHashMap.put(Long.valueOf(ye7Var2.q2.id), Integer.valueOf(Math.max((num2 != null ? num2 : 0).intValue(), ye7Var2.q2.read_outbox_max_id)));
                ye7Var2.R.k(j3, ye7Var2.q2);
                if (!tL_messages_peerDialogs.messages.isEmpty()) {
                    zj6 zj6Var2 = new zj6();
                    zj6 zj6Var3 = new zj6();
                    for (int i = 0; i < tL_messages_peerDialogs.users.size(); i++) {
                        TLRPC.User user = tL_messages_peerDialogs.users.get(i);
                        zj6Var2.k(user.id, user);
                    }
                    for (int i2 = 0; i2 < tL_messages_peerDialogs.chats.size(); i2++) {
                        TLRPC.Chat chat = tL_messages_peerDialogs.chats.get(i2);
                        zj6Var3.k(chat.id, chat);
                    }
                    s67 s67Var = new s67(ye7Var2.currentAccount, tL_messages_peerDialogs.messages.get(0), zj6Var2, zj6Var3, false, true);
                    ArrayList arrayList = (ArrayList) zj6Var.f(j3);
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    if (arrayList.size() > 0 && arrayList.get(0) != null && ((s67) arrayList.get(0)).z2() && ((s67) arrayList.get(0)).d1() != s67Var.d1()) {
                        arrayList.clear();
                    }
                    arrayList.add(s67Var);
                    zj6Var.k(j3, arrayList);
                    TLRPC.Dialog dialog4 = ye7Var2.q2;
                    if (dialog4.last_message_date == 0) {
                        dialog4.last_message_date = s67Var.k.date;
                    }
                    ye7Var2.j4.c(j3);
                }
                ye7Var2.i5(null);
                ye7Var2.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 2:
                h40 h40Var = (h40) this.b;
                f40 f40Var = (f40) this.d;
                long j5 = this.c;
                byte[] bArr3 = (byte[]) this.e;
                if (h40Var.G == 7) {
                    long length = f40Var.b.length();
                    h40Var.a(f40Var, length);
                    synchronized (h40Var.l) {
                        if (f40Var.d && !f40Var.e) {
                            f40Var.e = true;
                            h40Var.k.execute(new v30(h40Var, f40Var, length, j5, (byte) 2));
                            h40Var.C = new m30(f40Var.b, j5, bArr3);
                            h40Var.s(8);
                            si2 si2Var = h40Var.f;
                            m30 m30Var = h40Var.C;
                            MediaController mediaController = ((rp6) si2Var.b).a;
                            ConcurrentHashMap concurrentHashMap3 = MediaController.W1;
                            mediaController.p(m30Var);
                            h40Var.c();
                            h40Var.t();
                            h40Var.l("completed");
                        }
                    }
                    return;
                }
                return;
            case 3:
                i11 i11Var = (i11) this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                d01 d01Var = (d01) this.e;
                long j6 = this.c;
                if (arrayList2 != null && (y89Var = i11Var.f) != null && (eu9Var = ((ku9) y89Var.b).d) != null) {
                    eu9Var.onStreamChannels(arrayList2);
                }
                d01Var.a(j6);
                return;
            case 4:
                ((CameraController) this.b).lambda$finishRecordingVideo$15((File) this.d, (Bitmap) this.e, this.c);
                return;
            case 5:
                o22 o22Var = (o22) this.b;
                long j7 = this.c;
                zv1 zv1Var = (zv1) this.d;
                wqb wqbVar = (wqb) this.e;
                Context context = o22Var.getContext();
                int i3 = o22Var.G3;
                e97 e97Var = zv1Var.y5;
                if (e97Var == null) {
                    e97Var = e97.a();
                }
                new d97(context, i3, j7, e97Var, zv1Var, wqbVar, 0, new ox1((Object) o22Var, (Object) zv1Var, (byte) 3)).show();
                return;
            case 6:
                ld2 ld2Var = (ld2) this.b;
                s67 s67Var2 = (s67) this.d;
                long j8 = this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                boolean g3 = s67Var2.g3();
                zv1 zv1Var2 = ld2Var.a;
                l9b.a(zv1Var2.getCurrentAccount(), j8, s67Var2, storyItem);
                ArrayList arrayList3 = new ArrayList();
                s67Var2.M1 = true;
                arrayList3.add(s67Var2);
                zv1Var2.getMessagesStorage().a.c(new hb2(ld2Var, arrayList3, (byte) 9));
                if (!g3 && s67Var2.g3() && s67Var2.D == 24) {
                    zv1Var2.cd(arrayList3, true);
                    return;
                } else {
                    zv1Var2.cd(arrayList3, false);
                    return;
                }
            case 7:
                bl3 bl3Var = (bl3) this.b;
                ee7 ee7Var = (ee7) this.d;
                TLRPC.Dialog dialog5 = (TLRPC.Dialog) this.e;
                long j9 = this.c;
                int i4 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (ee7Var != null) {
                    LongSparseIntArray longSparseIntArray2 = ee7Var.j;
                    if (bl3Var.H3(dialog5)) {
                        int size = longSparseIntArray2.size();
                        for (int i5 = 0; i5 < size; i5++) {
                            i4 = Math.min(i4, longSparseIntArray2.valueAt(i5));
                        }
                        i4 -= bl3Var.Q2;
                    }
                }
                int i6 = i4;
                TLRPC.EncryptedChat b1 = fh3.B(j9) ? bl3Var.getMessagesController().b1(Integer.valueOf((int) (4294967295L & j9))) : null;
                UndoView w3 = bl3Var.w3();
                if (w3 != null) {
                    if (bl3Var.H3(dialog5)) {
                        bl3Var.L4(j9, false, ee7Var, i6, true);
                        w3.k(0L, 79, 1, 1600, null, null);
                    } else {
                        bl3Var.L4(j9, true, ee7Var, i6, true);
                        w3.k(0L, 78, 1, 1600, null, null);
                        if (ee7Var != null) {
                            ArrayList arrayList4 = ee7Var.h;
                            if (b1 != null) {
                                if (!arrayList4.contains(Long.valueOf(b1.user_id))) {
                                    ee7Var.h.add(Long.valueOf(b1.user_id));
                                }
                            } else if (!arrayList4.contains(Long.valueOf(j9))) {
                                ee7Var.h.add(Long.valueOf(j9));
                            }
                        }
                    }
                    if (ee7Var != null) {
                        rg4.z0(ee7Var, ee7Var.g, ee7Var.b, ee7Var.c, ee7Var.n, ee7Var.m, ee7Var.h, ee7Var.i, ee7Var.j, false, false, true, true, false, bl3Var, null);
                    }
                    bl3Var.getMessagesController().y4(bl3Var.Y2, 0L, null);
                    bl3Var.p5(true);
                    if (bl3Var.f0 != null) {
                        int i7 = 0;
                        while (true) {
                            al3[] al3VarArr = bl3Var.f0;
                            if (i7 < al3VarArr.length) {
                                al3VarArr[i7].d.I = false;
                                i7++;
                            }
                        }
                    }
                    int i8 = ye7.t5;
                    bl3Var.G5(196608, true);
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
                            v45Var = new v45(bArr4);
                            try {
                                Arrays.fill(bArr4, (byte) 0);
                                byte[] secretPhraseToPublicKey = WalletEngine2.secretPhraseToPublicKey(v45Var);
                                TL_wallet.WalletState walletState = cVar.e;
                                byte[] bArr9 = walletState instanceof TL_wallet.TL_walletState ? ((TL_wallet.TL_walletState) walletState).public_key : null;
                                if (secretPhraseToPublicKey != null && bArr9 != null && Arrays.equals(secretPhraseToPublicKey, bArr9)) {
                                    Arrays.fill(bArr4, (byte) 0);
                                    c.P("getSecretPhrase, received the phrase!");
                                    pVar.a(v45Var, null);
                                    return;
                                }
                                c.m("getSecretPhrase: mnemonic public key doesn't match one from server: server=" + Utilities.f(bArr9) + " derived=" + Utilities.f(secretPhraseToPublicKey));
                                v45Var.close();
                                pVar.a(null, "WALLET_WORDS_DONT_MATCH");
                                b = 0;
                            } catch (Throwable th3) {
                                th = th3;
                                if (v45Var != null) {
                                    try {
                                        v45Var.close();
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
                        v45Var = null;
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
                d55 d55Var = (d55) this.b;
                rfc rfcVar2 = (rfc) this.d;
                long j11 = this.c;
                String str = (String) this.e;
                if (rfcVar2 != null) {
                    if (j11 != d55Var.l()) {
                        str = "STORAGE_CANCELED";
                    }
                    rfcVar2.a(str);
                    return;
                }
                return;
            case 10:
                d55 d55Var2 = (d55) this.b;
                v45 v45Var2 = (v45) this.e;
                try {
                    new q7c((Object) d55Var2, this.d, this.c, (byte) 4).a(v45Var2);
                    if (v45Var2 != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (v45Var2 != null) {
                        v45Var2.close();
                    }
                }
            case 11:
                db5 db5Var = (db5) this.b;
                long j12 = this.c;
                ie[] ieVarArr = (ie[]) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                be2 be2Var = db5Var.T2;
                if (be2Var == null || db5Var.l2) {
                    return;
                }
                be2Var.a(j12);
                db5Var.E0(true);
                lf5 lf5Var = db5Var.y3;
                if (lf5Var != null) {
                    lf5Var.dismiss();
                }
                try {
                    ieVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                ieVarArr[0] = null;
                db5Var.d1().k(0L, 34, user2, db5Var.S2, null, null);
                return;
            case 12:
                TLObject tLObject = (TLObject) this.d;
                ye7 ye7Var3 = (ye7) this.b;
                long j13 = this.c;
                gu5 gu5Var = (gu5) this.e;
                String str2 = LaunchActivity.C1;
                if (!(tLObject instanceof TL_stories.TL_stories_peerStories)) {
                    gu5Var.run();
                    return;
                }
                TL_stories.TL_stories_peerStories tL_stories_peerStories = (TL_stories.TL_stories_peerStories) tLObject;
                ye7Var3.k4(tL_stories_peerStories.users, false);
                ye7Var3.P1().c0(j13, tL_stories_peerStories.stories);
                gu5Var.run();
                return;
            case 13:
                r36 r36Var = (r36) this.b;
                LaunchActivity launchActivity = r36Var.h;
                String str3 = (String) this.d;
                long j14 = this.c;
                e eVar = (e) this.e;
                if (str3 != null) {
                    k5 a = k5.a(launchActivity.P);
                    int i11 = a.a;
                    long j15 = -j14;
                    if (ye7.t1(i11).h1(j15, false, null) != null) {
                        TLRPC.Chat N02 = ye7.t1(i11).N0(Long.valueOf(j15));
                        ye7.t1(i11).k1(j14);
                        aoc.l(N02, null, false, Boolean.valueOf(!r1.b.rtmp_stream), launchActivity, eVar, a);
                        return;
                    }
                    TLRPC.ChatFull O0 = ye7.t1(i11).O0(j15);
                    if (O0 != null) {
                        if (O0.call != null) {
                            ye7.t1(i11).h1(j15, true, new q36(r36Var, a, j14, eVar, (byte) 0));
                            return;
                        } else {
                            if (eVar.getParentActivity() != null) {
                                ht2.v(null, 2131748874, d41.b0(eVar), R.raw.linkbroken, 36);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 14:
                iu6 iu6Var = (iu6) this.b;
                rvb rvbVar = (rvb) this.d;
                long j16 = this.c;
                ArrayList arrayList5 = (ArrayList) this.e;
                svb.a(rvbVar);
                iu6Var.getNotificationCenter().k(56, Long.valueOf(j16), arrayList5, null);
                return;
            case 15:
                a();
                return;
            case 16:
                ye7 ye7Var4 = (ye7) this.b;
                long j17 = this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.e;
                ye7Var4.R0.e(j17);
                if (arrayList6 != null) {
                    c = 0;
                    ye7Var4.A5(0, -j17, arrayList6);
                    ye7Var4.getNotificationCenter().k(3, new Object[0]);
                } else {
                    c = 0;
                }
                op7 notificationCenter = ye7Var4.getNotificationCenter();
                Long valueOf = Long.valueOf(j17);
                Long valueOf2 = Long.valueOf(tL_channels_channelParticipant.participant.inviter_id);
                Object[] objArr = new Object[2];
                objArr[c] = valueOf;
                objArr[1] = valueOf2;
                notificationCenter.k(op7.t1, objArr);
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
                q39 q39Var = (q39) this.b;
                nh7 nh7Var = (nh7) this.d;
                long j18 = this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                try {
                    SQLiteDatabase sQLiteDatabase2 = nh7Var.b;
                    SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT topic_id, name, order_value, count FROM business_replies ORDER BY order_value ASC", new Object[0]);
                    while (queryFinalized.next()) {
                        try {
                            try {
                                p39 p39Var = new p39();
                                p39Var.a = queryFinalized.intValue(0);
                                p39Var.b = queryFinalized.stringValue(1);
                                p39Var.c = queryFinalized.intValue(2);
                                p39Var.f = queryFinalized.intValue(3);
                                arrayList7.add(p39Var);
                            } catch (Exception e) {
                                e = e;
                                z = true;
                                sQLiteCursor = queryFinalized;
                                try {
                                    fd4.g(e, z);
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    hm.c3(new hr7(q39Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 17));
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
                        p39 p39Var2 = (p39) arrayList7.get(i12);
                        boolean z3 = z2;
                        int i13 = i12;
                        Object[] objArr2 = new Object[1];
                        objArr2[z3 ? 1 : 0] = Integer.valueOf(p39Var2.a);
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
                            nh7.d(TLdeserialize, arrayList10, arrayList11, null);
                            j = j18;
                            s67 s67Var3 = new s67(q39Var.a, TLdeserialize, false, true);
                            p39Var2.e = s67Var3;
                            p39Var2.d = TLdeserialize.id;
                            s67Var3.r0(false);
                            p39Var2.e.l(p39Var2.a, p39Var2.b);
                        }
                        queryFinalized.dispose();
                        i12 = i13 + 1;
                        sQLiteDatabase2 = sQLiteDatabase;
                        j18 = j;
                        z2 = false;
                    }
                    if (!arrayList11.isEmpty()) {
                        nh7Var.R(TextUtils.join(",", arrayList11), arrayList9);
                    }
                    if (!arrayList10.isEmpty()) {
                        nh7Var.m0(arrayList10, arrayList8, false);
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
                hm.c3(new hr7(q39Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 17));
                return;
        }
    }

    public /* synthetic */ gc7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ gc7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ gc7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public /* synthetic */ gc7(TLObject tLObject, ye7 ye7Var, long j, gu5 gu5Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = ye7Var;
        this.c = j;
        this.e = gu5Var;
    }
}
