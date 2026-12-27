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

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes2.dex */
public final /* synthetic */ class sn7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;
    public final /* synthetic */ Object e;

    public /* synthetic */ sn7(hf5 hf5Var, re5 re5Var, qhe qheVar, long j) {
        this.a = (byte) 10;
        this.b = hf5Var;
        this.e = re5Var;
        this.d = qheVar;
        this.c = j;
    }

    private final void a() {
        kq7 kq7Var = (kq7) this.b;
        String str = (String) this.d;
        Runnable runnable = (Runnable) this.e;
        TLRPC.Chat O0 = kq7Var.O0(Long.valueOf(this.c));
        if (O0.usernames != null) {
            for (int i = 0; i < O0.usernames.size(); i++) {
                cgc cgcVar = O0.usernames.get(i);
                if (cgcVar != null && cgcVar.editable) {
                    cgcVar.username = str;
                    break;
                }
            }
        }
        ArrayList<cgc> arrayList = O0.usernames;
        if (arrayList == null || arrayList.size() >= 1) {
            if (O0.usernames == null) {
                O0.usernames = new ArrayList<>();
            }
            cgc cgcVar2 = new cgc();
            cgcVar2.username = str;
            cgcVar2.active = true;
            cgcVar2.editable = true;
            O0.usernames.add(0, cgcVar2);
        } else {
            O0.username = str;
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(O0);
        kq7Var.getMessagesStorage().r1(null, arrayList2, true, true);
        kq7Var.getNotificationCenter().k(2, Integer.valueOf(TLObject.FLAG_13));
        runnable.run();
    }

    private final void b() {
        kq7 kq7Var = (kq7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        SparseArray sparseArray = kq7Var.a0;
        fv6 fv6Var = kq7Var.M1;
        long j = this.c;
        ArrayList arrayList3 = (ArrayList) fv6Var.f(j);
        if (arrayList3 != null) {
            arrayList3.removeAll(arrayList);
            if (arrayList3.isEmpty()) {
                fv6Var.l(j);
            }
        }
        ArrayList arrayList4 = (ArrayList) kq7Var.X.f(j);
        if (arrayList4 != null) {
            for (int i = 0; i < arrayList4.size(); i++) {
                vh7 vh7Var = (vh7) arrayList4.get(i);
                int i2 = 0;
                while (true) {
                    if (i2 < arrayList2.size()) {
                        vh7 vh7Var2 = (vh7) arrayList2.get(i2);
                        if (vh7Var.i1() == vh7Var2.i1()) {
                            arrayList4.set(i, vh7Var2);
                            if (vh7Var2.k.peer_id.channel_id == 0) {
                                vh7 vh7Var3 = (vh7) sparseArray.get(vh7Var2.i1());
                                sparseArray.remove(vh7Var2.i1());
                                if (vh7Var3 != null) {
                                    sparseArray.put(vh7Var3.i1(), vh7Var3);
                                }
                            }
                            kq7Var.getNotificationCenter().k(e38.r, new Object[0]);
                        } else {
                            i2++;
                        }
                    }
                }
            }
        }
        kq7Var.getNotificationCenter().k(e38.o0, Long.valueOf(j), arrayList2);
    }

    private final void c() {
        kq7 kq7Var = (kq7) this.b;
        TLObject tLObject = (TLObject) this.d;
        qe6 qe6Var = (qe6) this.e;
        long j = this.c;
        if (tLObject != null) {
            TL_phone.groupCall groupcall = (TL_phone.groupCall) tLObject;
            kq7Var.q4(groupcall.users, false);
            kq7Var.j4(groupcall.chats, false);
            wg2 wg2Var = new wg2();
            wg2Var.v(kq7Var.getAccountInstance(), j, groupcall);
            kq7Var.i1.k(groupcall.call.id, wg2Var);
            kq7Var.j1.k(j, wg2Var);
            kq7Var.getNotificationCenter().k(e38.x2, Long.valueOf(j), Long.valueOf(groupcall.call.id), Boolean.FALSE);
            if (qe6Var != null) {
                qe6Var.run();
            }
        }
        kq7Var.r1.remove(Long.valueOf(j));
    }

    private final void d() {
        long j;
        at7 at7Var = (at7) this.b;
        TLRPC.TL_messageReactions tL_messageReactions = (TLRPC.TL_messageReactions) this.d;
        TLRPC.TL_messageReactions tL_messageReactions2 = (TLRPC.TL_messageReactions) this.e;
        fv6 fv6Var = new fv6();
        fv6 fv6Var2 = new fv6();
        if (tL_messageReactions.results != null && tL_messageReactions.reactions_as_tags) {
            for (int i = 0; i < tL_messageReactions.results.size(); i++) {
                jm9 d = jm9.d(tL_messageReactions.results.get(i).reaction);
                fv6Var.k(d.h, d);
            }
        }
        if (tL_messageReactions2 != null && tL_messageReactions2.results != null && tL_messageReactions2.reactions_as_tags) {
            for (int i2 = 0; i2 < tL_messageReactions2.results.size(); i2++) {
                jm9 d2 = jm9.d(tL_messageReactions2.results.get(i2).reaction);
                fv6Var2.k(d2.h, d2);
            }
        }
        int i3 = 0;
        boolean z = false;
        while (true) {
            int m = fv6Var.m();
            j = this.c;
            if (i3 >= m) {
                break;
            }
            long j2 = fv6Var.j(i3);
            jm9 jm9Var = (jm9) fv6Var.n(i3);
            if (!fv6Var2.d(j2)) {
                z = at7Var.getMessagesController().N5(j, jm9Var, false) || z;
            }
            i3++;
        }
        for (int i4 = 0; i4 < fv6Var2.m(); i4++) {
            long j3 = fv6Var2.j(i4);
            jm9 jm9Var2 = (jm9) fv6Var2.n(i4);
            if (!fv6Var.d(j3)) {
                z = at7Var.getMessagesController().N5(j, jm9Var2, true) || z;
            }
        }
        if (z) {
            if (j != 0) {
                at7Var.getMessagesController().L5(0L);
            }
            at7Var.getMessagesController().L5(j);
        }
    }

    private final void e() {
        at7 at7Var = (at7) this.b;
        at7Var.getMessagesController().J((TLRPC.TL_dialog) this.d, (TLRPC.InputPeer) this.e, this.c);
    }

    private final void f() {
        at7 at7Var = (at7) this.b;
        TLRPC.User[] userArr = (TLRPC.User[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        userArr[0] = at7Var.j0(this.c);
        countDownLatch.countDown();
    }

    private final void g() {
        at7 at7Var = (at7) this.b;
        ArrayList arrayList = (ArrayList) this.d;
        ArrayList arrayList2 = (ArrayList) this.e;
        at7Var.getFileLoader().h(arrayList);
        at7Var.getMessagesController().y3(arrayList2, this.c);
    }

    /* JADX WARN: Code restructure failed: missing block: B:17:0x0036, code lost:
    
        if (r5 == null) goto L10;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void h() {
        at7 at7Var = (at7) this.b;
        long j = this.c;
        Boolean[] boolArr = (Boolean[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = at7Var.b.queryFinalized("SELECT date FROM dialogs WHERE did = " + j, new Object[0]);
                boolArr[0] = Boolean.valueOf(sQLiteCursor.next());
            } catch (Exception e) {
                at7Var.p(e, true);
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
        at7 at7Var = (at7) this.b;
        long j = this.c;
        Integer[] numArr = (Integer[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        at7Var.getClass();
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = at7Var.b.queryFinalized("SELECT pts FROM dialogs WHERE did = " + (-j), new Object[0]);
                if (sQLiteCursor.next()) {
                    numArr[0] = Integer.valueOf(sQLiteCursor.intValue(0));
                }
            } catch (Exception e) {
                at7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            try {
                countDownLatch.countDown();
            } catch (Exception e2) {
                at7Var.p(e2, true);
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void j() {
        at7 at7Var = (at7) this.b;
        TLRPC.Chat[] chatArr = (TLRPC.Chat[]) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        chatArr[0] = at7Var.Q(this.c);
        countDownLatch.countDown();
    }

    private final void k() {
        at7 at7Var = (at7) this.b;
        long j = this.c;
        ArrayList arrayList = (ArrayList) this.d;
        CountDownLatch countDownLatch = (CountDownLatch) this.e;
        try {
            try {
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                at7Var.W(String.valueOf(j), arrayList3, arrayList2);
                if (!arrayList3.isEmpty() && !arrayList2.isEmpty()) {
                    ArrayList arrayList4 = new ArrayList();
                    at7Var.n0(arrayList2, arrayList4, false);
                    if (!arrayList4.isEmpty()) {
                        arrayList.add((TLObject) arrayList3.get(0));
                        arrayList.add((TLObject) arrayList4.get(0));
                    }
                }
            } catch (Exception e) {
                at7Var.p(e, true);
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
        fv6 fv6Var;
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
        at7 at7Var = (at7) this.b;
        long j = this.c;
        TLRPC.Poll poll = (TLRPC.Poll) this.d;
        TLRPC.PollResults pollResults = (TLRPC.PollResults) this.e;
        boolean z = true;
        SQLiteCursor sQLiteCursor3 = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = at7Var.b;
                Locale locale = Locale.US;
                SQLiteCursor queryFinalized2 = sQLiteDatabase.queryFinalized("SELECT uid, mid FROM polls_v2 WHERE id = " + j, new Object[0]);
                fv6 fv6Var2 = null;
                while (queryFinalized2.next()) {
                    try {
                        try {
                            try {
                                long longValue = queryFinalized2.longValue(0);
                                if (fv6Var2 == null) {
                                    fv6Var2 = new fv6();
                                }
                                ArrayList arrayList2 = (ArrayList) fv6Var2.f(longValue);
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                    fv6Var2.k(longValue, arrayList2);
                                }
                                arrayList2.add(Integer.valueOf(queryFinalized2.intValue(1)));
                            } catch (Exception e) {
                                e = e;
                                sQLiteCursor3 = queryFinalized2;
                                at7Var.p(e, z);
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
                if (fv6Var2 != null) {
                    at7Var.b.beginTransaction();
                    SQLitePreparedStatement executeFast = at7Var.b.executeFast("UPDATE messages_v2 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast2 = at7Var.b.executeFast("UPDATE messages_topics SET data = ? WHERE mid = ? AND uid = ?");
                    int m = fv6Var2.m();
                    for (int i8 = 0; i8 < m; i8++) {
                        long j2 = fv6Var2.j(i8);
                        ArrayList arrayList3 = (ArrayList) fv6Var2.n(i8);
                        int size = arrayList3.size();
                        int i9 = 0;
                        while (i9 < size) {
                            Integer num = (Integer) arrayList3.get(i9);
                            SQLitePreparedStatement sQLitePreparedStatement5 = executeFast;
                            int i10 = size;
                            int i11 = 0;
                            boolean z2 = false;
                            while (i11 < 2) {
                                SQLiteDatabase sQLiteDatabase2 = at7Var.b;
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
                                            at7Var.p(e, z);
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
                                        TLdeserialize.readAttachPath(byteBufferValue, at7Var.getUserConfig().n);
                                        byteBufferValue.reuse();
                                        TLRPC.MessageMedia messageMedia = TLdeserialize.media;
                                        if (messageMedia instanceof TLRPC.TL_messageMediaPoll) {
                                            TLRPC.TL_messageMediaPoll tL_messageMediaPoll = (TLRPC.TL_messageMediaPoll) messageMedia;
                                            if (poll != null) {
                                                tL_messageMediaPoll.poll = poll;
                                            }
                                            if (pollResults != null) {
                                                vh7.r6(tL_messageMediaPoll, pollResults);
                                            }
                                            vh7.E5(TLdeserialize);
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
                                SQLiteDatabase sQLiteDatabase3 = at7Var.b;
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
                    SQLitePreparedStatement executeFast3 = at7Var.b.executeFast("UPDATE media_v4 SET data = ? WHERE mid = ? AND uid = ?");
                    SQLitePreparedStatement executeFast4 = at7Var.b.executeFast("UPDATE media_topics SET data = ? WHERE mid = ? AND uid = ? AND topic_id = ?");
                    int m2 = fv6Var2.m();
                    SQLiteCursor sQLiteCursor5 = sQLiteCursor3;
                    int i15 = 0;
                    while (i15 < m2) {
                        try {
                            long j3 = fv6Var2.j(i15);
                            ArrayList arrayList4 = (ArrayList) fv6Var2.n(i15);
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
                                            SQLiteDatabase sQLiteDatabase4 = at7Var.b;
                                            if (z3) {
                                                Locale locale5 = Locale.US;
                                                sQLitePreparedStatement = executeFast4;
                                                StringBuilder sb2 = new StringBuilder();
                                                fv6Var = fv6Var2;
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
                                                fv6Var = fv6Var2;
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
                                                        TLdeserialize2.readAttachPath(byteBufferValue2, at7Var.getUserConfig().n);
                                                        byteBufferValue2.reuse();
                                                        TLRPC.MessageMedia messageMedia2 = TLdeserialize2.media;
                                                        if (messageMedia2 instanceof TLRPC.TL_messageMediaPoll) {
                                                            TLRPC.TL_messageMediaPoll tL_messageMediaPoll2 = (TLRPC.TL_messageMediaPoll) messageMedia2;
                                                            if (poll != null) {
                                                                tL_messageMediaPoll2.poll = poll;
                                                            }
                                                            if (pollResults != null) {
                                                                vh7.r6(tL_messageMediaPoll2, pollResults);
                                                            }
                                                            vh7.E5(TLdeserialize2);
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
                                                        fv6Var2 = fv6Var;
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
                                                fv6Var2 = fv6Var;
                                                m2 = i;
                                                arrayList4 = arrayList;
                                                i15 = i3;
                                                size2 = i5;
                                            } catch (Exception e5) {
                                                e = e5;
                                                sQLiteCursor7 = queryFinalized2;
                                                sQLiteCursor3 = sQLiteCursor7;
                                                z = true;
                                                at7Var.p(e, z);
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
                                    fv6Var2 = fv6Var2;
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
                            fv6Var2 = fv6Var2;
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
                    at7Var.b.commitTransaction();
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
        t17 t17Var = (t17) this.e;
        Drawable[] drawableArr = PhotoViewer.i9;
        long j = this.c;
        b9e b9eVar = new b9e(photoViewer, str, t17Var, j);
        if (photoViewer.H2) {
            Bitmap createBitmap = Bitmap.createBitmap(photoViewer.G2.getWidth(), photoViewer.G2.getHeight(), Bitmap.Config.ARGB_8888);
            an.B0(photoViewer.G2, createBitmap, new wi8(b9eVar, createBitmap, (byte) 9));
            return;
        }
        TextureView textureView = photoViewer.F2;
        Bitmap bitmap = textureView.getBitmap(textureView.getWidth(), photoViewer.F2.getHeight());
        if (bitmap == null) {
            b9eVar.a(wpa.r(t17Var.I, j, null, true));
        } else {
            b9eVar.a(bitmap);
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
        ui9 ui9Var;
        e9a e9aVar;
        re5 re5Var;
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
                kq7 kq7Var = (kq7) this.b;
                qhe qheVar = (qhe) this.d;
                kmc kmcVar = (kmc) this.e;
                long j2 = this.c;
                if (qheVar != null) {
                    qheVar.a(kmcVar);
                    return;
                } else {
                    dl.f(kq7Var.currentAccount, kq7Var.O0(Long.valueOf(j2)), kmcVar);
                    return;
                }
            case 1:
                kq7 kq7Var2 = (kq7) this.b;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.d;
                TLRPC.TL_messages_peerDialogs tL_messages_peerDialogs = (TLRPC.TL_messages_peerDialogs) this.e;
                long j3 = this.c;
                fv6 fv6Var = kq7Var2.X;
                ConcurrentHashMap concurrentHashMap = kq7Var2.V;
                ConcurrentHashMap concurrentHashMap2 = kq7Var2.U;
                kq7Var2.q4(tL_help_promoData.users, false);
                kq7Var2.j4(tL_help_promoData.chats, false);
                kq7Var2.q4(tL_messages_peerDialogs.users, false);
                kq7Var2.j4(tL_messages_peerDialogs.chats, false);
                TLRPC.Dialog dialog = kq7Var2.v2;
                if (dialog != null) {
                    long j4 = dialog.id;
                    if (j4 < 0) {
                        TLRPC.Chat O0 = kq7Var2.O0(Long.valueOf(-j4));
                        if (yg2.r0(O0) || O0.restricted) {
                            kq7Var2.x4(kq7Var2.v2);
                        }
                    } else {
                        kq7Var2.x4(dialog);
                    }
                }
                TLRPC.Dialog dialog2 = tL_messages_peerDialogs.dialogs.get(0);
                kq7Var2.v2 = dialog2;
                dialog2.id = j3;
                dialog2.folder_id = 0;
                if (dm3.x(dialog2)) {
                    LongSparseIntArray longSparseIntArray = kq7Var2.U0;
                    TLRPC.Dialog dialog3 = kq7Var2.v2;
                    longSparseIntArray.put(-dialog3.id, dialog3.pts);
                }
                Integer num = (Integer) concurrentHashMap2.get(Long.valueOf(kq7Var2.v2.id));
                if (num == null) {
                    num = r12;
                }
                concurrentHashMap2.put(Long.valueOf(kq7Var2.v2.id), Integer.valueOf(Math.max(num.intValue(), kq7Var2.v2.read_inbox_max_id)));
                Integer num2 = (Integer) concurrentHashMap.get(Long.valueOf(kq7Var2.v2.id));
                concurrentHashMap.put(Long.valueOf(kq7Var2.v2.id), Integer.valueOf(Math.max((num2 != null ? num2 : 0).intValue(), kq7Var2.v2.read_outbox_max_id)));
                kq7Var2.W.k(j3, kq7Var2.v2);
                if (!tL_messages_peerDialogs.messages.isEmpty()) {
                    fv6 fv6Var2 = new fv6();
                    fv6 fv6Var3 = new fv6();
                    for (int i2 = 0; i2 < tL_messages_peerDialogs.users.size(); i2++) {
                        TLRPC.User user = tL_messages_peerDialogs.users.get(i2);
                        fv6Var2.k(user.id, user);
                    }
                    for (int i3 = 0; i3 < tL_messages_peerDialogs.chats.size(); i3++) {
                        TLRPC.Chat chat = tL_messages_peerDialogs.chats.get(i3);
                        fv6Var3.k(chat.id, chat);
                    }
                    vh7 vh7Var = new vh7(kq7Var2.currentAccount, tL_messages_peerDialogs.messages.get(0), fv6Var2, fv6Var3, false, true);
                    ArrayList arrayList = (ArrayList) fv6Var.f(j3);
                    if (arrayList == null) {
                        arrayList = new ArrayList(1);
                    }
                    if (arrayList.size() > 0 && arrayList.get(0) != null && ((vh7) arrayList.get(0)).J2() && ((vh7) arrayList.get(0)).h1() != vh7Var.h1()) {
                        arrayList.clear();
                    }
                    arrayList.add(vh7Var);
                    fv6Var.k(j3, arrayList);
                    TLRPC.Dialog dialog4 = kq7Var2.v2;
                    if (dialog4.last_message_date == 0) {
                        dialog4.last_message_date = vh7Var.k.date;
                    }
                    kq7Var2.o4.d(j3);
                }
                kq7Var2.o5(null);
                kq7Var2.getNotificationCenter().k(3, Boolean.TRUE);
                return;
            case 2:
                y50 y50Var = (y50) this.b;
                v50 v50Var = (v50) this.d;
                long j5 = this.c;
                byte[] bArr2 = (byte[]) this.e;
                if (y50Var.G == 7) {
                    long length = v50Var.b.length();
                    y50Var.a(v50Var, length);
                    synchronized (y50Var.l) {
                        if (v50Var.d && !v50Var.e) {
                            v50Var.e = true;
                            y50Var.k.execute(new n50(y50Var, v50Var, length, j5, (byte) 1));
                            y50Var.C = new c50(v50Var.b, j5, bArr2);
                            y50Var.u(8);
                            sl2 sl2Var = y50Var.f;
                            c50 c50Var = y50Var.C;
                            MediaController mediaController = ((e17) sl2Var.b).a;
                            ConcurrentHashMap concurrentHashMap3 = MediaController.N1;
                            mediaController.n(c50Var);
                            y50Var.c();
                            y50Var.v();
                            y50Var.m("completed");
                        }
                    }
                    return;
                }
                return;
            case 3:
                c31 c31Var = (c31) this.b;
                ArrayList arrayList2 = (ArrayList) this.d;
                w11 w11Var = (w11) this.e;
                long j6 = this.c;
                if (arrayList2 != null && (ui9Var = c31Var.f) != null && (e9aVar = ((l9a) ui9Var.b).d) != null) {
                    e9aVar.onStreamChannels(arrayList2);
                }
                w11Var.a(j6);
                return;
            case 4:
                ((CameraController) this.b).lambda$finishRecordingVideo$15((File) this.d, (Bitmap) this.e, this.c);
                return;
            case 5:
                t42 t42Var = (t42) this.b;
                long j7 = this.c;
                rx1 rx1Var = (rx1) this.d;
                krd krdVar = (krd) this.e;
                Context context = t42Var.getContext();
                int i4 = t42Var.Q2;
                kk7 kk7Var = rx1Var.D5;
                if (kk7Var == null) {
                    kk7Var = kk7.a();
                }
                new jk7(context, i4, j7, kk7Var, rx1Var, krdVar, 0, new pw1(t42Var, rx1Var, (byte) 4)).show();
                return;
            case 6:
                gg2 gg2Var = (gg2) this.b;
                vh7 vh7Var2 = (vh7) this.d;
                long j8 = this.c;
                TL_stories.StoryItem storyItem = (TL_stories.StoryItem) this.e;
                boolean s3 = vh7Var2.s3();
                rx1 rx1Var2 = gg2Var.a;
                ypb.a(rx1Var2.getCurrentAccount(), j8, vh7Var2, storyItem);
                ArrayList arrayList3 = new ArrayList();
                vh7Var2.M1 = true;
                arrayList3.add(vh7Var2);
                rx1Var2.getMessagesStorage().a.b(new ce2(gg2Var, arrayList3, b4));
                if (!s3 && vh7Var2.s3() && vh7Var2.D == 24) {
                    rx1Var2.ud(arrayList3, true);
                    return;
                } else {
                    rx1Var2.ud(arrayList3, false);
                    return;
                }
            case 7:
                zp3 zp3Var = (zp3) this.b;
                qp7 qp7Var = (qp7) this.d;
                TLRPC.Dialog dialog5 = (TLRPC.Dialog) this.e;
                long j9 = this.c;
                int i5 = ConnectionsManager.DEFAULT_DATACENTER_ID;
                if (qp7Var != null) {
                    LongSparseIntArray longSparseIntArray2 = qp7Var.j;
                    if (zp3Var.P3(dialog5)) {
                        int size = longSparseIntArray2.size();
                        for (int i6 = 0; i6 < size; i6++) {
                            i5 = Math.min(i5, longSparseIntArray2.valueAt(i6));
                        }
                        i5 -= zp3Var.T2;
                    }
                }
                int i7 = i5;
                TLRPC.EncryptedChat c1 = dm3.B(j9) ? zp3Var.getMessagesController().c1(Integer.valueOf((int) (4294967295L & j9))) : null;
                UndoView D3 = zp3Var.D3();
                if (D3 != null) {
                    if (zp3Var.P3(dialog5)) {
                        zp3Var.T4(j9, false, qp7Var, i7, true);
                        D3.k(0L, 79, 1, 1600, null, null);
                    } else {
                        zp3Var.T4(j9, true, qp7Var, i7, true);
                        D3.k(0L, 78, 1, 1600, null, null);
                        if (qp7Var != null) {
                            ArrayList arrayList4 = qp7Var.h;
                            if (c1 != null) {
                                if (!arrayList4.contains(Long.valueOf(c1.user_id))) {
                                    qp7Var.h.add(Long.valueOf(c1.user_id));
                                }
                            } else if (!arrayList4.contains(Long.valueOf(j9))) {
                                qp7Var.h.add(Long.valueOf(j9));
                            }
                        }
                    }
                    if (qp7Var != null) {
                        zn4.H0(qp7Var, qp7Var.g, qp7Var.b, qp7Var.c, qp7Var.n, qp7Var.m, qp7Var.h, qp7Var.i, qp7Var.j, false, false, true, true, false, zp3Var, null);
                    }
                    zp3Var.getMessagesController().E4(zp3Var.b3, 0L, null);
                    zp3Var.x5(true);
                    if (zp3Var.i0 != null) {
                        int i8 = 0;
                        while (true) {
                            yp3[] yp3VarArr = zp3Var.i0;
                            if (i8 < yp3VarArr.length) {
                                yp3VarArr[i8].d.L = false;
                                i8++;
                            }
                        }
                    }
                    int i9 = kq7.A5;
                    zp3Var.O5(196608, true);
                    return;
                }
                return;
            case 8:
                c cVar = (c) this.b;
                rqc[] rqcVarArr = (rqc[]) this.d;
                long j10 = this.c;
                o oVar = (o) this.e;
                int i10 = 0;
                byte[] bArr3 = null;
                while (true) {
                    try {
                        if (i10 < rqcVarArr.length) {
                            byte[] copyOfRange = Arrays.copyOfRange(rqcVarArr[i10].data, 0, 32);
                            byte[] bArr4 = rqcVarArr[i10].data;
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
                            re5Var = new re5(bArr3);
                            try {
                                Arrays.fill(bArr3, (byte) 0);
                                byte[] secretPhraseToPublicKey = WalletEngine2.secretPhraseToPublicKey(re5Var);
                                TL_wallet.WalletState walletState = cVar.e;
                                byte[] bArr8 = walletState instanceof TL_wallet.TL_walletState ? ((TL_wallet.TL_walletState) walletState).public_key : null;
                                if (secretPhraseToPublicKey != null && bArr8 != null && Arrays.equals(secretPhraseToPublicKey, bArr8)) {
                                    Arrays.fill(bArr3, (byte) 0);
                                    c.V("getSecretPhrase, received the phrase!");
                                    oVar.a(re5Var, null);
                                    return;
                                }
                                c.o("getSecretPhrase: mnemonic public key doesn't match one from server: server=" + Utilities.f(bArr8) + " derived=" + Utilities.f(secretPhraseToPublicKey));
                                re5Var.close();
                                oVar.a(null, "WALLET_WORDS_DONT_MATCH");
                                b = 0;
                            } catch (Throwable th3) {
                                th = th3;
                                if (re5Var != null) {
                                    try {
                                        re5Var.close();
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
                        re5Var = null;
                    }
                }
                Arrays.fill(bArr3, b);
                return;
            case 9:
                hf5 hf5Var = (hf5) this.b;
                qhe qheVar2 = (qhe) this.d;
                long j11 = this.c;
                String str = (String) this.e;
                if (qheVar2 != null) {
                    if (j11 != hf5Var.l()) {
                        str = "STORAGE_CANCELED";
                    }
                    qheVar2.a(str);
                    return;
                }
                return;
            case 10:
                hf5 hf5Var2 = (hf5) this.b;
                re5 re5Var2 = (re5) this.e;
                try {
                    new z8e((Object) hf5Var2, this.d, this.c, (byte) 4).a(re5Var2);
                    if (re5Var2 != null) {
                        return;
                    } else {
                        return;
                    }
                } finally {
                    if (re5Var2 != null) {
                        re5Var2.close();
                    }
                }
            case 11:
                pl5 pl5Var = (pl5) this.b;
                long j12 = this.c;
                df[] dfVarArr = (df[]) this.d;
                TLRPC.User user2 = (TLRPC.User) this.e;
                wg2 wg2Var = pl5Var.S2;
                if (wg2Var == null || pl5Var.k2) {
                    return;
                }
                wg2Var.a(j12);
                pl5Var.z0(true);
                up5 up5Var = pl5Var.x3;
                if (up5Var != null) {
                    up5Var.dismiss();
                }
                try {
                    dfVarArr[0].dismiss();
                } catch (Throwable unused) {
                }
                dfVarArr[0] = null;
                pl5Var.Y0().k(0L, 34, user2, pl5Var.R2, null, null);
                return;
            case 12:
                TLObject tLObject = (TLObject) this.d;
                kq7 kq7Var3 = (kq7) this.b;
                long j13 = this.c;
                c56 c56Var = (c56) this.e;
                String str2 = LaunchActivity.I1;
                if (!(tLObject instanceof aqc)) {
                    c56Var.run();
                    return;
                }
                aqc aqcVar = (aqc) tLObject;
                kq7Var3.q4(aqcVar.users, false);
                kq7Var3.S1().c0(j13, aqcVar.stories);
                c56Var.run();
                return;
            case 13:
                re6 re6Var = (re6) this.b;
                LaunchActivity launchActivity = re6Var.h;
                String str3 = (String) this.d;
                long j14 = this.c;
                e eVar = (e) this.e;
                if (str3 != null) {
                    k5 a = k5.a(launchActivity.S);
                    int i12 = a.a;
                    long j15 = -j14;
                    if (kq7.w1(i12).i1(j15, false, null) != null) {
                        TLRPC.Chat O02 = kq7.w1(i12).O0(Long.valueOf(j15));
                        kq7.w1(i12).n1(j14);
                        lre.l(O02, null, false, Boolean.valueOf(!r1.b.rtmp_stream), launchActivity, eVar, a);
                        return;
                    }
                    TLRPC.ChatFull P0 = kq7.w1(i12).P0(j15);
                    if (P0 != null) {
                        if (P0.call != null) {
                            kq7.w1(i12).i1(j15, true, new qe6(re6Var, a, j14, eVar, (byte) 0));
                            return;
                        } else {
                            if (eVar.getParentActivity() != null) {
                                sw2.v(null, 2131748794, x51.b0(eVar), R.raw.linkbroken, 36);
                                return;
                            }
                            return;
                        }
                    }
                    return;
                }
                return;
            case 14:
                q57 q57Var = (q57) this.b;
                twd twdVar = (twd) this.d;
                long j16 = this.c;
                ArrayList arrayList5 = (ArrayList) this.e;
                uwd.a(twdVar);
                q57Var.getNotificationCenter().k(58, Long.valueOf(j16), arrayList5, null);
                return;
            case 15:
                kq7 kq7Var4 = (kq7) this.b;
                long j17 = this.c;
                ArrayList arrayList6 = (ArrayList) this.d;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.e;
                kq7Var4.W0.e(j17);
                if (arrayList6 != null) {
                    c = 0;
                    kq7Var4.G5(0, -j17, arrayList6);
                    kq7Var4.getNotificationCenter().k(3, new Object[0]);
                } else {
                    c = 0;
                }
                e38 notificationCenter = kq7Var4.getNotificationCenter();
                Long valueOf = Long.valueOf(j17);
                Long valueOf2 = Long.valueOf(tL_channels_channelParticipant.participant.inviter_id);
                Object[] objArr = new Object[2];
                objArr[c] = valueOf;
                objArr[1] = valueOf2;
                notificationCenter.k(e38.v1, objArr);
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
                pi9 pi9Var = (pi9) this.b;
                at7 at7Var = (at7) this.d;
                long j18 = this.c;
                Runnable runnable = (Runnable) this.e;
                ArrayList arrayList7 = new ArrayList();
                ArrayList arrayList8 = new ArrayList();
                ArrayList arrayList9 = new ArrayList();
                try {
                    SQLiteDatabase sQLiteDatabase2 = at7Var.b;
                    SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT topic_id, name, order_value, count FROM business_replies ORDER BY order_value ASC", new Object[0]);
                    while (queryFinalized.next()) {
                        try {
                            try {
                                try {
                                    oi9 oi9Var = new oi9();
                                    oi9Var.a = queryFinalized.intValue(0);
                                    oi9Var.b = queryFinalized.stringValue(1);
                                    oi9Var.c = queryFinalized.intValue(2);
                                    oi9Var.f = queryFinalized.intValue(3);
                                    arrayList7.add(oi9Var);
                                } catch (Exception e) {
                                    e = e;
                                    sQLiteCursor = queryFinalized;
                                    z = true;
                                    try {
                                        mk4.g(e, z);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        an.h3(new qs7(pi9Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 19));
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
                            oi9 oi9Var2 = (oi9) arrayList7.get(i13);
                            boolean z3 = z2;
                            sQLiteCursor2 = queryFinalized;
                            try {
                                Object[] objArr2 = new Object[i];
                                objArr2[z3 ? 1 : 0] = Integer.valueOf(oi9Var2.a);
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
                                    at7.d(TLdeserialize, arrayList10, arrayList11, null);
                                    j = j18;
                                    vh7 vh7Var3 = new vh7(pi9Var.a, TLdeserialize, false, true);
                                    oi9Var2.e = vh7Var3;
                                    oi9Var2.d = TLdeserialize.id;
                                    vh7Var3.s0(false);
                                    oi9Var2.e.l(oi9Var2.a, oi9Var2.b);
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
                                mk4.g(e, z);
                                if (sQLiteCursor != null) {
                                }
                                an.h3(new qs7(pi9Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 19));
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
                        at7Var.S(TextUtils.join(",", arrayList11), arrayList9);
                    }
                    if (!arrayList10.isEmpty()) {
                        at7Var.n0(arrayList10, arrayList8, false);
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
                an.h3(new qs7(pi9Var, arrayList8, arrayList9, arrayList7, runnable, (byte) 19));
                return;
        }
    }

    public /* synthetic */ sn7(Object obj, long j, Object obj2, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
        this.e = obj3;
    }

    public /* synthetic */ sn7(Object obj, Object obj2, long j, Object obj3, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
        this.e = obj3;
    }

    public /* synthetic */ sn7(Object obj, Object obj2, Object obj3, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.e = obj3;
        this.c = j;
    }

    public /* synthetic */ sn7(TLObject tLObject, kq7 kq7Var, long j, c56 c56Var) {
        this.a = (byte) 12;
        this.d = tLObject;
        this.b = kq7Var;
        this.c = j;
        this.e = c56Var;
    }
}
