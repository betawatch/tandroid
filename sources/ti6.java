// default package

import android.graphics.Bitmap;
import android.os.Bundle;
import android.os.SystemClock;
import android.util.SparseArray;
import java.io.File;
import java.io.FileInputStream;
import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.a;
import org.telegram.messenger.voip.NativeInstance;
import org.telegram.messenger.voip.VoIPService;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class ti6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ti6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        if (r6 == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        xl7 xl7Var = (xl7) this.c;
        long j = this.b;
        ng7 ng7Var = (ng7) this.d;
        int[] iArr = new int[1];
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = xl7Var.b.queryFinalized("SELECT MAX(mid) FROM messages_v2 WHERE uid = " + j, new Object[0]);
                if (sQLiteCursor.next()) {
                    iArr[0] = sQLiteCursor.intValue(0);
                }
            } catch (Exception e) {
                xl7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            nm.h3(new d77(ng7Var, iArr, (byte) 29));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x003f, code lost:
    
        if (r5 == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        xl7 xl7Var = (xl7) this.c;
        long j = this.b;
        zu1 zu1Var = (zu1) this.d;
        int[] iArr = new int[1];
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = xl7Var.b.queryFinalized("SELECT MAX(mid) FROM messages_topics WHERE uid = ? AND topic_id = ?", Long.valueOf(xl7Var.getUserConfig().e()), Long.valueOf(j));
                if (sQLiteCursor.next()) {
                    iArr[0] = sQLiteCursor.intValue(0);
                }
            } catch (Exception e) {
                xl7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            nm.h3(new yj7(zu1Var, iArr, (byte) 9));
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        if (r6 == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void c() {
        xl7 xl7Var = (xl7) this.c;
        long j = this.b;
        kh7 kh7Var = (kh7) this.d;
        boolean z = false;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = xl7Var.b;
                Locale locale = Locale.US;
                sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT last_mid FROM dialogs WHERE did = " + j, new Object[0]);
                if (sQLiteCursor.next()) {
                    z = sQLiteCursor.intValue(0) != 0;
                }
            } catch (Exception e) {
                xl7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            if (z) {
                return;
            }
            nm.h3(kh7Var);
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void d() {
        vq8 vq8Var = (vq8) this.c;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.b;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        vq8Var.b(false);
    }

    private final void e() {
        vv9 vv9Var = (vv9) this.c;
        xa7 xa7Var = (xa7) this.d;
        long j = this.b;
        xx9 W1 = xa7Var.W1(wx9.a(j));
        long[] jArr = (long[]) wx9.a.get(Long.valueOf(j));
        long j2 = jArr != null ? jArr[1] : 0L;
        if (W1 != null) {
            vv9Var.a = W1;
        }
        if (j2 <= 0 || vv9Var.b <= 0) {
            return;
        }
        vv9Var.b = j2;
    }

    private final void f() {
        ew9 ew9Var = (ew9) this.c;
        Runnable runnable = (Runnable) this.d;
        ew9Var.H1 = this.b;
        runnable.run();
        ew9Var.H1 = 0L;
    }

    private final void g() {
        p77 p77Var = (p77) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        ox9 ox9Var = (ox9) p77Var.b;
        ArrayList arrayList = ox9Var.P;
        ArrayList arrayList2 = ox9Var.Q;
        int size = arrayList2.size() - 1;
        if (!ox9Var.K && !ox9Var.r()) {
            long j = this.b;
            if (size < 0 || j >= ((Long) arrayList2.get(size)).longValue() + ox9Var.R) {
                arrayList.add(bitmap);
                arrayList2.add(Long.valueOf(j));
                if (arrayList.size() > 48) {
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        if (size2 % 2 == 1) {
                            ((Bitmap) arrayList.remove(size2)).recycle();
                            arrayList2.remove(size2);
                        }
                    }
                    long j2 = ox9Var.R;
                    ox9Var.R = j2 == 0 ? 500000L : j2 << 1;
                    return;
                }
                return;
            }
        }
        bitmap.recycle();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:90|91|(3:96|(8:98|99|100|101|102|(1:104)(1:107)|105|106)(1:116)|92)|118|100|101|102|(0)(0)|105|106) */
    /* JADX WARN: Code restructure failed: missing block: B:109:0x01d4, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:111:0x01e3, code lost:
    
        tg4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0227, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0228, code lost:
    
        xl7.w0.set(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x022d, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:80:0x0196, code lost:
    
        if (r5 == null) goto L66;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01f4  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01f7  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        tub tubVar;
        h2c h2cVar;
        SQLiteCursor sQLiteCursor;
        rzc rzcVar;
        boolean z;
        FileInputStream fileInputStream;
        tub tubVar2 = null;
        r5 = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r5 = null;
        r5 = null;
        r5 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r5 = null;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        r5 = null;
        SQLitePreparedStatement sQLitePreparedStatement5 = null;
        byte b = 2;
        byte b2 = 0;
        int i = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                qj6 qj6Var = (qj6) this.c;
                TLObject tLObject = (TLObject) this.d;
                long j = this.b;
                if (qj6Var.I != null) {
                    pcd pcdVar = (pcd) tLObject;
                    int i3 = 0;
                    while (i3 < pcdVar.messages.size()) {
                        if (!(pcdVar.messages.get(i3).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                            pcdVar.messages.remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                    qj6Var.getMessagesStorage().r1(pcdVar.users, pcdVar.chats, true, true);
                    qj6Var.getMessagesController().q4(pcdVar.users, false);
                    qj6Var.getMessagesController().j4(pcdVar.chats, false);
                    qj6Var.getLocationController().c.k(j, pcdVar.messages);
                    qj6Var.getNotificationCenter().k(yv7.O4, Long.valueOf(j));
                    qj6Var.s0(pcdVar.messages);
                    qj6Var.getLocationController().j(qj6Var.p0);
                    if (qj6Var.T0 == null) {
                        aj6 aj6Var = new aj6(qj6Var, b2);
                        qj6Var.T0 = aj6Var;
                        nm.i3(aj6Var, 5000L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                sy6 sy6Var = (sy6) this.c;
                oqb oqbVar = (oqb) this.d;
                long j2 = this.b;
                sy6Var.getClass();
                try {
                    SQLitePreparedStatement executeFast = sy6Var.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
                    executeFast.requery();
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(oqbVar.getObjectSize());
                    oqbVar.serializeToStream(nativeByteBuffer);
                    executeFast.bindLong(1, oqbVar.user_id);
                    executeFast.bindLong(2, j2);
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    tg4.g(e, true);
                    return;
                }
            case 2:
                sy6 sy6Var2 = (sy6) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                long j3 = this.b;
                try {
                    sy6Var2.getMessagesStorage().b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = sy6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_pinned_v2 VALUES(?, ?, ?)");
                    int size = arrayList.size();
                    while (b2 < size) {
                        TLRPC.Message message = (TLRPC.Message) arrayList.get(b2);
                        xa7.F5(message);
                        NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(message.getObjectSize());
                        message.serializeToStream(nativeByteBuffer2);
                        executeFast2.requery();
                        executeFast2.bindLong(1, j3);
                        executeFast2.bindInteger(2, message.id);
                        executeFast2.bindByteBuffer(3, nativeByteBuffer2);
                        executeFast2.step();
                        nativeByteBuffer2.reuse();
                        b2++;
                    }
                    executeFast2.dispose();
                    sy6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    tg4.g(e2, true);
                    return;
                }
            case 3:
                sy6 sy6Var3 = (sy6) this.c;
                dtc dtcVar = (dtc) this.d;
                long j4 = this.b;
                sy6Var3.getClass();
                try {
                    oqb L0 = sy6Var3.L0(dtcVar.bot_id, j4);
                    if (L0 != null) {
                        L0.commands = dtcVar.commands;
                    }
                    SQLitePreparedStatement executeFast3 = sy6Var3.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
                    executeFast3.requery();
                    NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(L0.getObjectSize());
                    L0.serializeToStream(nativeByteBuffer3);
                    executeFast3.bindLong(1, L0.user_id);
                    executeFast3.bindLong(2, j4);
                    executeFast3.bindByteBuffer(3, nativeByteBuffer3);
                    executeFast3.step();
                    nativeByteBuffer3.reuse();
                    executeFast3.dispose();
                    return;
                } catch (Exception e3) {
                    tg4.g(e3, true);
                    return;
                }
            case 4:
                ((gj7) this.c).getNotificationCenter().k(48, Long.valueOf(this.b), (SparseArray) this.d);
                return;
            case 5:
                gj7 gj7Var = (gj7) this.c;
                odd oddVar = (odd) this.d;
                long j5 = this.b;
                xo6 xo6Var = gj7Var.Y4;
                if (xo6Var == null) {
                    xo6Var = new xo6();
                    gj7Var.Y4 = xo6Var;
                }
                boolean z2 = oddVar instanceof pdd;
                if (z2) {
                    xo6Var.k(j5, (pdd) oddVar);
                    gj7Var.getNotificationCenter().k(yv7.n3, Long.valueOf(j5));
                }
                zzd zzdVar = new zzd();
                if (z2) {
                    zzdVar.hash = oddVar.hash;
                }
                if (j5 != 0) {
                    zzdVar.peer = gj7Var.n1(j5);
                }
                gj7Var.getConnectionsManager().sendRequest(zzdVar, new wu0(gj7Var, j5, (Object) oddVar, (TLObject) zzdVar, (byte) 3));
                return;
            case 6:
                gj7 gj7Var2 = (gj7) this.c;
                da2 da2Var = (da2) this.d;
                long j6 = this.b;
                if (da2Var != null) {
                    gj7Var2.getClass();
                    da2Var.run();
                }
                gj7Var2.getNotificationCenter().k(yv7.g5, Long.valueOf(j6), 0L);
                return;
            case 7:
                rl7 rl7Var = (rl7) this.c;
                ezc ezcVar = (ezc) this.d;
                long j7 = this.b;
                int i4 = 0;
                while (true) {
                    if (i4 < ezcVar.chats.size()) {
                        tubVar = ezcVar.chats.get(i4);
                        if (j7 != tubVar.id) {
                            i4++;
                        }
                    } else {
                        tubVar = null;
                    }
                }
                if (tubVar == null || (h2cVar = tubVar.migrated_to) == null) {
                    return;
                }
                long j8 = h2cVar.channel_id;
                while (true) {
                    if (i2 < ezcVar.chats.size()) {
                        tub tubVar3 = ezcVar.chats.get(i2);
                        if (j8 == tubVar3.id) {
                            tubVar2 = tubVar3;
                        } else {
                            i2++;
                        }
                    }
                }
                if (tubVar2 != null) {
                    rl7Var.run(j8);
                    return;
                }
                return;
            case 8:
                gj7 gj7Var3 = (gj7) this.c;
                long j9 = this.b;
                pdd pddVar = (pdd) this.d;
                SQLiteDatabase sQLiteDatabase = gj7Var3.getMessagesStorage().b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM saved_reaction_tags WHERE topic_id = " + j9).stepThis().dispose();
                        sQLitePreparedStatement5 = sQLiteDatabase.executeFast("REPLACE INTO saved_reaction_tags VALUES(?, ?)");
                        sQLitePreparedStatement5.requery();
                        NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(pddVar.getObjectSize());
                        pddVar.serializeToStream(nativeByteBuffer4);
                        sQLitePreparedStatement5.bindLong(1, j9);
                        sQLitePreparedStatement5.bindByteBuffer(2, nativeByteBuffer4);
                        sQLitePreparedStatement5.step();
                    } catch (Exception e4) {
                        tg4.g(e4, true);
                        if (sQLitePreparedStatement5 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement5.dispose();
                    return;
                } catch (Throwable th) {
                    if (sQLitePreparedStatement5 != null) {
                        sQLitePreparedStatement5.dispose();
                    }
                    throw th;
                }
            case 9:
                ((gj7) this.c).getNotificationCenter().k(98, Long.valueOf(this.b), Integer.valueOf(((kwb) this.d).onlines));
                return;
            case 10:
                ((xl7) this.c).getMessagesController().m4.r(this.b, (TLRPC.TL_forumTopic) this.d, false);
                return;
            case 11:
                xl7 xl7Var = (xl7) this.c;
                long j10 = this.b;
                xo6 xo6Var2 = (xo6) this.d;
                try {
                    try {
                        xl7Var.b.executeFast("DELETE FROM channel_admins_v3 WHERE did = " + j10).stepThis().dispose();
                        xl7Var.b.beginTransaction();
                        SQLitePreparedStatement executeFast4 = xl7Var.b.executeFast("REPLACE INTO channel_admins_v3 VALUES(?, ?, ?)");
                        for (int i5 = 0; i5 < xo6Var2.m(); i5++) {
                            try {
                                executeFast4.requery();
                                executeFast4.bindLong(1, j10);
                                executeFast4.bindLong(2, xo6Var2.j(i5));
                                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) xo6Var2.n(i5);
                                NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(channelParticipant.getObjectSize());
                                channelParticipant.serializeToStream(nativeByteBuffer5);
                                executeFast4.bindByteBuffer(3, nativeByteBuffer5);
                                executeFast4.step();
                                nativeByteBuffer5.reuse();
                            } catch (Exception e5) {
                                e = e5;
                                sQLitePreparedStatement4 = executeFast4;
                                xl7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase2 = xl7Var.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLitePreparedStatement4 != null) {
                                    sQLitePreparedStatement4.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                sQLitePreparedStatement4 = executeFast4;
                                SQLiteDatabase sQLiteDatabase3 = xl7Var.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                }
                                if (sQLitePreparedStatement4 != null) {
                                    sQLitePreparedStatement4.dispose();
                                }
                                throw th;
                            }
                        }
                        executeFast4.dispose();
                        xl7Var.b.commitTransaction();
                        SQLiteDatabase sQLiteDatabase4 = xl7Var.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                            return;
                        }
                        return;
                    } catch (Exception e6) {
                        e = e6;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            case 12:
                xl7 xl7Var2 = (xl7) this.c;
                long j11 = this.b;
                slc slcVar = (slc) this.d;
                try {
                    sQLiteCursor = xl7Var2.b.queryFinalized("SELECT uid, info, pinned FROM user_settings WHERE uid = " + j11, new Object[0]);
                    try {
                        try {
                            boolean next = sQLiteCursor.next();
                            if (next) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(1);
                                rzcVar = rzc.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true);
                                if (rzcVar != null) {
                                    rzcVar.pinned_msg_id = sQLiteCursor.intValue(2);
                                }
                                byteBufferValue.reuse();
                            } else {
                                rzcVar = null;
                            }
                            sQLiteCursor.dispose();
                            if (next && rzcVar != null && n6f.a(rzcVar, slcVar)) {
                                SQLitePreparedStatement executeFast5 = xl7Var2.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
                                try {
                                    NativeByteBuffer nativeByteBuffer6 = new NativeByteBuffer(rzcVar.getObjectSize());
                                    rzcVar.serializeToStream(nativeByteBuffer6);
                                    executeFast5.bindLong(1, j11);
                                    executeFast5.bindByteBuffer(2, nativeByteBuffer6);
                                    executeFast5.bindInteger(3, rzcVar.pinned_msg_id);
                                    executeFast5.step();
                                    executeFast5.dispose();
                                    nativeByteBuffer6.reuse();
                                    return;
                                } catch (Exception e7) {
                                    e = e7;
                                    sQLitePreparedStatement3 = executeFast5;
                                    sQLiteCursor = null;
                                    xl7Var2.p(e, true);
                                    if (sQLitePreparedStatement3 != null) {
                                        sQLitePreparedStatement3.dispose();
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th4) {
                                    th = th4;
                                    sQLitePreparedStatement3 = executeFast5;
                                    sQLiteCursor = null;
                                    if (sQLitePreparedStatement3 != null) {
                                        sQLitePreparedStatement3.dispose();
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    throw th;
                                }
                            }
                            return;
                        } catch (Exception e8) {
                            e = e8;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Exception e9) {
                    e = e9;
                    sQLiteCursor = null;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = null;
                }
                break;
            case 13:
                xl7 xl7Var3 = (xl7) this.c;
                long j12 = this.b;
                NativeByteBuffer nativeByteBuffer7 = (NativeByteBuffer) this.d;
                try {
                    try {
                        SQLitePreparedStatement executeFast6 = xl7Var3.b.executeFast("REPLACE INTO pending_tasks VALUES(?, ?)");
                        executeFast6.bindLong(1, j12);
                        executeFast6.bindByteBuffer(2, nativeByteBuffer7);
                        executeFast6.step();
                        executeFast6.dispose();
                    } finally {
                        nativeByteBuffer7.reuse();
                    }
                } catch (Exception e10) {
                    xl7Var3.p(e10, true);
                }
                return;
            case 14:
                ((xl7) this.c).getMessagesController().r3(this.b, (tub) this.d);
                return;
            case 15:
                xl7 xl7Var4 = (xl7) this.c;
                TLRPC.Message message2 = (TLRPC.Message) this.d;
                long j13 = this.b;
                try {
                    try {
                        xl7Var4.b.beginTransaction();
                        TLRPC.TL_message f0 = xl7Var4.f0(message2.id, j13);
                        v97.a(message2, f0);
                        while (true) {
                            SQLiteDatabase sQLiteDatabase5 = xl7Var4.b;
                            if (i >= 2) {
                                sQLiteDatabase5.commitTransaction();
                                SQLiteDatabase sQLiteDatabase6 = xl7Var4.b;
                                if (sQLiteDatabase6 != null) {
                                    sQLiteDatabase6.commitTransaction();
                                    return;
                                }
                                return;
                            }
                            SQLitePreparedStatement executeFast7 = i == 0 ? sQLiteDatabase5.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase5.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                            try {
                                executeFast7.requery();
                                NativeByteBuffer c = v97.c(f0);
                                if (c != null) {
                                    executeFast7.bindByteBuffer(1, c);
                                } else {
                                    executeFast7.bindNull(1);
                                }
                                executeFast7.bindInteger(2, message2.id);
                                executeFast7.bindLong(3, j13);
                                executeFast7.step();
                                executeFast7.dispose();
                                if (c != null) {
                                    c.reuse();
                                }
                                i++;
                            } catch (Exception e11) {
                                e = e11;
                                sQLitePreparedStatement2 = executeFast7;
                                xl7Var4.p(e, true);
                                SQLiteDatabase sQLiteDatabase7 = xl7Var4.b;
                                if (sQLiteDatabase7 != null) {
                                    sQLiteDatabase7.commitTransaction();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th7) {
                                th = th7;
                                sQLitePreparedStatement = executeFast7;
                                SQLiteDatabase sQLiteDatabase8 = xl7Var4.b;
                                if (sQLiteDatabase8 != null) {
                                    sQLiteDatabase8.commitTransaction();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                throw th;
                            }
                        }
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Exception e12) {
                    e = e12;
                }
            case 16:
                xl7 xl7Var5 = (xl7) this.c;
                File file = (File) this.d;
                long j14 = this.b;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (Throwable th9) {
                    th = th9;
                    z = false;
                    break;
                }
                try {
                    byte[] bArr = new byte[TLObject.FLAG_20];
                    while (a.x && VoIPService.getSharedInstance() == null) {
                        if (fileInputStream.read(bArr) < 0) {
                            z = true;
                            fileInputStream.close();
                            xl7.w0.set(false);
                            StringBuilder sb = new StringBuilder("deferred index prewarm ");
                            sb.append(z ? "read " : "stopped, ");
                            sb.append((j14 / 1024) / 1024);
                            sb.append("MB in ");
                            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                            sb.append("ms");
                            tg4.b(sb.toString());
                            xl7Var5.a.b(new tk7(xl7Var5, z, b));
                            return;
                        }
                    }
                    z = false;
                    fileInputStream.close();
                    xl7.w0.set(false);
                    StringBuilder sb2 = new StringBuilder("deferred index prewarm ");
                    sb2.append(z ? "read " : "stopped, ");
                    sb2.append((j14 / 1024) / 1024);
                    sb2.append("MB in ");
                    sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                    sb2.append("ms");
                    tg4.b(sb2.toString());
                    xl7Var5.a.b(new tk7(xl7Var5, z, b));
                    return;
                } finally {
                }
            case 17:
                xl7 xl7Var6 = (xl7) this.c;
                long j15 = this.b;
                fy8 fy8Var = (fy8) this.d;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase9 = xl7Var6.b;
                        Locale locale = Locale.US;
                        sQLiteCursor2 = sQLiteDatabase9.queryFinalized("SELECT data FROM profile_stories_albums WHERE dialog_id = " + j15 + " ORDER BY order_index ASC", new Object[0]);
                        while (sQLiteCursor2.next()) {
                            NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(0);
                            if (byteBufferValue2 != null) {
                                xrc a = xrc.a(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                byteBufferValue2.reuse();
                                if (a != null) {
                                    arrayList2.add(xdb.a(a));
                                }
                            }
                        }
                    } catch (Exception e13) {
                        xl7Var6.p(e13, true);
                        break;
                    }
                    sQLiteCursor2.dispose();
                    fy8Var.x(arrayList2);
                    return;
                } catch (Throwable th10) {
                    if (sQLiteCursor2 != null) {
                        sQLiteCursor2.dispose();
                    }
                    throw th10;
                }
            case 18:
                a();
                return;
            case 19:
                b();
                return;
            case 20:
                ((xl7) this.c).getNotificationCenter().k(44, Long.valueOf(this.b), Boolean.TRUE, (eid) this.d);
                return;
            case 21:
                c();
                return;
            case 22:
                xl7 xl7Var7 = (xl7) this.c;
                SparseArray sparseArray = (SparseArray) this.d;
                long j16 = this.b;
                xl7Var7.getClass();
                if (sparseArray.size() != 0) {
                    int min = Math.min(sparseArray.size(), 100);
                    for (int i6 = 0; i6 < min; i6++) {
                        xl7Var7.getNotificationCenter().k(yv7.q1, Long.valueOf(j16), Integer.valueOf(sparseArray.keyAt(i6)), (qfc) sparseArray.valueAt(i6));
                    }
                    return;
                }
                return;
            case 23:
                ((NativeInstance) this.c).lambda$onParticipantDescriptionsRequired$2(this.b, (int[]) this.d);
                return;
            case 24:
                ((xx7) this.c).E(this.b, (String) this.d);
                return;
            case 25:
                d();
                return;
            case 26:
                e();
                return;
            case 27:
                f();
                return;
            case 28:
                g();
                return;
            default:
                s1a s1aVar = (s1a) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                long j17 = this.b;
                xo6 xo6Var3 = s1aVar.p;
                int i7 = s1aVar.a;
                if (tLObject2 instanceof pcd) {
                    pcd pcdVar2 = (pcd) tLObject2;
                    int size2 = pcdVar2.messages.size();
                    if (pcdVar2 instanceof tcd) {
                        size2 = ((tcd) pcdVar2).count;
                    }
                    gj7.w1(i7).q4(pcdVar2.users, false);
                    gj7.w1(i7).j4(pcdVar2.chats, false);
                    xl7.b0(i7).r1(pcdVar2.users, pcdVar2.chats, true, true);
                    boolean z3 = size2 > 0;
                    if (size2 > 0) {
                        if (s1aVar.q(size2, j17, true)) {
                            s1aVar.k();
                        } else if (!pcdVar2.messages.isEmpty()) {
                            r1a a2 = r1a.a(i7, pcdVar2.messages.get(0));
                            a2.e = size2;
                            a2.i = true;
                            s1aVar.c.add(a2);
                            s1aVar.k();
                        }
                    }
                    ArrayList arrayList3 = (ArrayList) xo6Var3.f(j17);
                    xo6Var3.l(j17);
                    if (arrayList3 != null) {
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            ((d8f) arrayList3.get(i8)).a(Boolean.valueOf(z3));
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ti6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
