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

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ag6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ag6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        if (r6 == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        wi7 wi7Var = (wi7) this.c;
        long j = this.b;
        pe7 pe7Var = (pe7) this.d;
        boolean z = false;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = wi7Var.b;
                Locale locale = Locale.US;
                sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT last_mid FROM dialogs WHERE did = " + j, new Object[0]);
                if (sQLiteCursor.next()) {
                    z = sQLiteCursor.intValue(0) != 0;
                }
            } catch (Exception e) {
                wi7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            if (z) {
                return;
            }
            pm.h3(pe7Var);
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void b() {
        SQLiteDatabase sQLiteDatabase;
        wi7 wi7Var = (wi7) this.c;
        fac facVar = (fac) this.d;
        long j = this.b;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                wi7Var.b.beginTransaction();
                thc g0 = wi7Var.g0(facVar.id, j);
                a77.a(facVar, g0);
                int i = 0;
                while (true) {
                    sQLiteDatabase = wi7Var.b;
                    if (i >= 2) {
                        break;
                    }
                    SQLitePreparedStatement executeFast = i == 0 ? sQLiteDatabase.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                    try {
                        executeFast.requery();
                        NativeByteBuffer c = a77.c(g0);
                        if (c != null) {
                            executeFast.bindByteBuffer(1, c);
                        } else {
                            executeFast.bindNull(1);
                        }
                        executeFast.bindInteger(2, facVar.id);
                        executeFast.bindLong(3, j);
                        executeFast.step();
                        executeFast.dispose();
                        if (c != null) {
                            c.reuse();
                        }
                        i++;
                    } catch (Exception e) {
                        e = e;
                        sQLitePreparedStatement = executeFast;
                        wi7Var.p(e, true);
                        SQLiteDatabase sQLiteDatabase2 = wi7Var.b;
                        if (sQLiteDatabase2 != null) {
                            sQLiteDatabase2.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        sQLitePreparedStatement = executeFast;
                        SQLiteDatabase sQLiteDatabase3 = wi7Var.b;
                        if (sQLiteDatabase3 != null) {
                            sQLiteDatabase3.commitTransaction();
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                        }
                        throw th;
                    }
                }
                sQLiteDatabase.commitTransaction();
                SQLiteDatabase sQLiteDatabase4 = wi7Var.b;
                if (sQLiteDatabase4 != null) {
                    sQLiteDatabase4.commitTransaction();
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e2) {
            e = e2;
        }
    }

    private final void c() {
        sn8 sn8Var = (sn8) this.c;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.b;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        sn8Var.b(false);
    }

    private final void d() {
        kh9 kh9Var = (kh9) this.c;
        TLObject tLObject = (TLObject) this.d;
        long j = kh9Var.l;
        long j2 = this.b;
        if (j == j2) {
            kh9Var.l = 0L;
        }
        if (tLObject instanceof rqd) {
            rqd rqdVar = (rqd) tLObject;
            if (rqdVar.attributes.isEmpty()) {
                return;
            }
            int i = kh9Var.a;
            ArrayList<hwc> arrayList = rqdVar.attributes;
            long j3 = rqdVar.attributes_hash;
            kh9.l(i).put(Long.valueOf(j2), new ih9(arrayList, j3));
            wi7 c0 = wi7.c0(i);
            c0.a.b(new k50((Object) arrayList, (Object) c0, j2, j3, (byte) 13));
            if (kh9Var.m() == j2) {
                kh9Var.z();
                yjf yjfVar = kh9Var.d;
                if (yjfVar != null) {
                    yjfVar.a(Boolean.FALSE);
                }
            }
        }
    }

    private final void e() {
        qr9 qr9Var = (qr9) this.c;
        z77 z77Var = (z77) this.d;
        long j = this.b;
        st9 W1 = z77Var.W1(rt9.a(j));
        long[] jArr = (long[]) rt9.a.get(Long.valueOf(j));
        long j2 = jArr != null ? jArr[1] : 0L;
        if (W1 != null) {
            qr9Var.a = W1;
        }
        if (j2 <= 0 || qr9Var.b <= 0) {
            return;
        }
        qr9Var.b = j2;
    }

    private final void f() {
        zr9 zr9Var = (zr9) this.c;
        Runnable runnable = (Runnable) this.d;
        zr9Var.H1 = this.b;
        runnable.run();
        zr9Var.H1 = 0L;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:120|(5:121|122|123|124|125)|(3:130|(8:132|133|134|135|136|(1:138)(1:141)|139|140)(1:150)|126)|152|134|135|136|(0)(0)|139|140) */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x020d, code lost:
    
        if (r6 == null) goto L94;
     */
    /* JADX WARN: Code restructure failed: missing block: B:143:0x024b, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:145:0x025a, code lost:
    
        qe4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:147:0x029e, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:148:0x029f, code lost:
    
        wi7.w0.set(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:149:0x02a4, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:73:0x015b, code lost:
    
        if (r6 == null) goto L59;
     */
    /* JADX WARN: Code restructure failed: missing block: B:90:0x01a6, code lost:
    
        if (r6 == null) goto L74;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:138:0x026b  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x026e  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        iqb iqbVar;
        c0c c0cVar;
        SQLiteCursor sQLiteCursor;
        t8d t8dVar;
        boolean z;
        FileInputStream fileInputStream;
        byte[] bArr;
        iqb iqbVar2 = null;
        r6 = null;
        SQLiteCursor sQLiteCursor2 = null;
        r6 = null;
        SQLiteCursor sQLiteCursor3 = null;
        r6 = null;
        SQLiteCursor sQLiteCursor4 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        r6 = null;
        r6 = null;
        r6 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r6 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        byte b = 2;
        byte b2 = 0;
        int i = 0;
        switch (this.a) {
            case 0:
                vg6 vg6Var = (vg6) this.c;
                TLObject tLObject = (TLObject) this.d;
                long j = this.b;
                if (vg6Var.I != null) {
                    pnd pndVar = (pnd) tLObject;
                    int i2 = 0;
                    while (i2 < pndVar.messages.size()) {
                        if (!(pndVar.messages.get(i2).media instanceof yfc)) {
                            pndVar.messages.remove(i2);
                            i2--;
                        }
                        i2++;
                    }
                    vg6Var.getMessagesStorage().s1(pndVar.users, pndVar.chats, true, true);
                    vg6Var.getMessagesController().o4(pndVar.users, false);
                    vg6Var.getMessagesController().h4(pndVar.chats, false);
                    vg6Var.getLocationController().c.k(j, pndVar.messages);
                    vg6Var.getNotificationCenter().k(ws7.O4, Long.valueOf(j));
                    vg6Var.r0(pndVar.messages);
                    vg6Var.getLocationController().j(vg6Var.p0);
                    if (vg6Var.T0 == null) {
                        hg6 hg6Var = new hg6(vg6Var, b2);
                        vg6Var.T0 = hg6Var;
                        pm.i3(hg6Var, 5000L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                cw6 cw6Var = (cw6) this.c;
                qlb qlbVar = (qlb) this.d;
                long j2 = this.b;
                cw6Var.getClass();
                try {
                    SQLitePreparedStatement executeFast = cw6Var.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
                    executeFast.requery();
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(qlbVar.getObjectSize());
                    qlbVar.serializeToStream(nativeByteBuffer);
                    executeFast.bindLong(1, qlbVar.user_id);
                    executeFast.bindLong(2, j2);
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    qe4.g(e, true);
                    return;
                }
            case 2:
                cw6 cw6Var2 = (cw6) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                long j3 = this.b;
                try {
                    cw6Var2.getMessagesStorage().b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = cw6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_pinned_v2 VALUES(?, ?, ?)");
                    int size = arrayList.size();
                    while (b2 < size) {
                        fac facVar = (fac) arrayList.get(b2);
                        z77.G5(facVar);
                        NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(facVar.getObjectSize());
                        facVar.serializeToStream(nativeByteBuffer2);
                        executeFast2.requery();
                        executeFast2.bindLong(1, j3);
                        executeFast2.bindInteger(2, facVar.id);
                        executeFast2.bindByteBuffer(3, nativeByteBuffer2);
                        executeFast2.step();
                        nativeByteBuffer2.reuse();
                        b2++;
                    }
                    executeFast2.dispose();
                    cw6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    qe4.g(e2, true);
                    return;
                }
            case 3:
                cw6 cw6Var3 = (cw6) this.c;
                e2d e2dVar = (e2d) this.d;
                long j4 = this.b;
                cw6Var3.getClass();
                try {
                    qlb L0 = cw6Var3.L0(e2dVar.bot_id, j4);
                    if (L0 != null) {
                        L0.commands = e2dVar.commands;
                    }
                    SQLitePreparedStatement executeFast3 = cw6Var3.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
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
                    qe4.g(e3, true);
                    return;
                }
            case 4:
                ((gg7) this.c).getNotificationCenter().k(48, Long.valueOf(this.b), (SparseArray) this.d);
                return;
            case 5:
                gg7 gg7Var = (gg7) this.c;
                rod rodVar = (rod) this.d;
                long j5 = this.b;
                bm6 bm6Var = gg7Var.Y4;
                if (bm6Var == null) {
                    bm6Var = new bm6();
                    gg7Var.Y4 = bm6Var;
                }
                boolean z2 = rodVar instanceof sod;
                if (z2) {
                    bm6Var.k(j5, (sod) rodVar);
                    gg7Var.getNotificationCenter().k(ws7.n3, Long.valueOf(j5));
                }
                xbe xbeVar = new xbe();
                if (z2) {
                    xbeVar.hash = rodVar.hash;
                }
                if (j5 != 0) {
                    xbeVar.peer = gg7Var.n1(j5);
                }
                gg7Var.getConnectionsManager().sendRequest(xbeVar, new lu0((Object) gg7Var, j5, (Object) rodVar, (Object) xbeVar, (byte) 4));
                return;
            case 6:
                qi7 qi7Var = (qi7) this.c;
                g8d g8dVar = (g8d) this.d;
                long j6 = this.b;
                int i3 = 0;
                while (true) {
                    if (i3 < g8dVar.chats.size()) {
                        iqbVar = g8dVar.chats.get(i3);
                        if (j6 != iqbVar.id) {
                            i3++;
                        }
                    } else {
                        iqbVar = null;
                    }
                }
                if (iqbVar == null || (c0cVar = iqbVar.migrated_to) == null) {
                    return;
                }
                long j7 = c0cVar.channel_id;
                while (true) {
                    if (i < g8dVar.chats.size()) {
                        iqb iqbVar3 = g8dVar.chats.get(i);
                        if (j7 == iqbVar3.id) {
                            iqbVar2 = iqbVar3;
                        } else {
                            i++;
                        }
                    }
                }
                if (iqbVar2 != null) {
                    qi7Var.run(j7);
                    return;
                }
                return;
            case 7:
                gg7 gg7Var2 = (gg7) this.c;
                x82 x82Var = (x82) this.d;
                long j8 = this.b;
                if (x82Var != null) {
                    gg7Var2.getClass();
                    x82Var.run();
                }
                gg7Var2.getNotificationCenter().k(ws7.g5, Long.valueOf(j8), 0L);
                return;
            case 8:
                gg7 gg7Var3 = (gg7) this.c;
                long j9 = this.b;
                sod sodVar = (sod) this.d;
                SQLiteDatabase sQLiteDatabase = gg7Var3.getMessagesStorage().b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM saved_reaction_tags WHERE topic_id = " + j9).stepThis().dispose();
                        sQLitePreparedStatement3 = sQLiteDatabase.executeFast("REPLACE INTO saved_reaction_tags VALUES(?, ?)");
                        sQLitePreparedStatement3.requery();
                        NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(sodVar.getObjectSize());
                        sodVar.serializeToStream(nativeByteBuffer4);
                        sQLitePreparedStatement3.bindLong(1, j9);
                        sQLitePreparedStatement3.bindByteBuffer(2, nativeByteBuffer4);
                        sQLitePreparedStatement3.step();
                    } catch (Throwable th) {
                        if (sQLitePreparedStatement3 != null) {
                            sQLitePreparedStatement3.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    qe4.g(e4, true);
                    if (sQLitePreparedStatement3 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement3.dispose();
                return;
            case 9:
                ((gg7) this.c).getNotificationCenter().k(98, Long.valueOf(this.b), Integer.valueOf(((jsb) this.d).onlines));
                return;
            case 10:
                wi7 wi7Var = (wi7) this.c;
                long j10 = this.b;
                bm6 bm6Var2 = (bm6) this.d;
                try {
                    try {
                        wi7Var.b.executeFast("DELETE FROM channel_admins_v3 WHERE did = " + j10).stepThis().dispose();
                        wi7Var.b.beginTransaction();
                        SQLitePreparedStatement executeFast4 = wi7Var.b.executeFast("REPLACE INTO channel_admins_v3 VALUES(?, ?, ?)");
                        for (int i4 = 0; i4 < bm6Var2.m(); i4++) {
                            try {
                                executeFast4.requery();
                                executeFast4.bindLong(1, j10);
                                executeFast4.bindLong(2, bm6Var2.j(i4));
                                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) bm6Var2.n(i4);
                                NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(channelParticipant.getObjectSize());
                                channelParticipant.serializeToStream(nativeByteBuffer5);
                                executeFast4.bindByteBuffer(3, nativeByteBuffer5);
                                executeFast4.step();
                                nativeByteBuffer5.reuse();
                            } catch (Exception e5) {
                                e = e5;
                                sQLitePreparedStatement2 = executeFast4;
                                wi7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase2 = wi7Var.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                return;
                            } catch (Throwable th2) {
                                th = th2;
                                sQLitePreparedStatement2 = executeFast4;
                                SQLiteDatabase sQLiteDatabase3 = wi7Var.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                throw th;
                            }
                        }
                        executeFast4.dispose();
                        wi7Var.b.commitTransaction();
                        SQLiteDatabase sQLiteDatabase4 = wi7Var.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e6) {
                    e = e6;
                }
                return;
            case 11:
                ((wi7) this.c).getMessagesController().m4.r(this.b, (gyb) this.d, false);
                return;
            case 12:
                wi7 wi7Var2 = (wi7) this.c;
                long j11 = this.b;
                nrc nrcVar = (nrc) this.d;
                try {
                    sQLiteCursor = wi7Var2.b.queryFinalized("SELECT uid, info, pinned FROM user_settings WHERE uid = " + j11, new Object[0]);
                    try {
                        try {
                            boolean next = sQLiteCursor.next();
                            if (next) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(1);
                                t8dVar = t8d.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true);
                                if (t8dVar != null) {
                                    t8dVar.pinned_msg_id = sQLiteCursor.intValue(2);
                                }
                                byteBufferValue.reuse();
                            } else {
                                t8dVar = null;
                            }
                            sQLiteCursor.dispose();
                            if (next && t8dVar != null && iif.a(t8dVar, nrcVar)) {
                                SQLitePreparedStatement executeFast5 = wi7Var2.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
                                try {
                                    NativeByteBuffer nativeByteBuffer6 = new NativeByteBuffer(t8dVar.getObjectSize());
                                    t8dVar.serializeToStream(nativeByteBuffer6);
                                    executeFast5.bindLong(1, j11);
                                    executeFast5.bindByteBuffer(2, nativeByteBuffer6);
                                    executeFast5.bindInteger(3, t8dVar.pinned_msg_id);
                                    executeFast5.step();
                                    executeFast5.dispose();
                                    nativeByteBuffer6.reuse();
                                    return;
                                } catch (Exception e7) {
                                    e = e7;
                                    sQLitePreparedStatement = executeFast5;
                                    sQLiteCursor = null;
                                    wi7Var2.p(e, true);
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th4) {
                                    th = th4;
                                    sQLitePreparedStatement = executeFast5;
                                    sQLiteCursor = null;
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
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
                wi7 wi7Var3 = (wi7) this.c;
                long j12 = this.b;
                NativeByteBuffer nativeByteBuffer7 = (NativeByteBuffer) this.d;
                try {
                    try {
                        SQLitePreparedStatement executeFast6 = wi7Var3.b.executeFast("REPLACE INTO pending_tasks VALUES(?, ?)");
                        executeFast6.bindLong(1, j12);
                        executeFast6.bindByteBuffer(2, nativeByteBuffer7);
                        executeFast6.step();
                        executeFast6.dispose();
                    } catch (Exception e10) {
                        wi7Var3.p(e10, true);
                    }
                    return;
                } finally {
                    nativeByteBuffer7.reuse();
                }
            case 14:
                ((wi7) this.c).getMessagesController().p3(this.b, (iqb) this.d);
                return;
            case 15:
                wi7 wi7Var4 = (wi7) this.c;
                File file = (File) this.d;
                long j13 = this.b;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        bArr = new byte[TLObject.FLAG_20];
                    } catch (Throwable th7) {
                        try {
                            fileInputStream.close();
                            throw th7;
                        } catch (Throwable th8) {
                            th7.addSuppressed(th8);
                            throw th7;
                        }
                    }
                } catch (Throwable th9) {
                    th = th9;
                    z = false;
                    break;
                }
                while (a.x && VoIPService.getSharedInstance() == null) {
                    if (fileInputStream.read(bArr) < 0) {
                        z = true;
                        fileInputStream.close();
                        wi7.w0.set(false);
                        StringBuilder sb = new StringBuilder("deferred index prewarm ");
                        sb.append(z ? "read " : "stopped, ");
                        sb.append((j13 / 1024) / 1024);
                        sb.append("MB in ");
                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb.append("ms");
                        qe4.b(sb.toString());
                        wi7Var4.a.b(new wh7(wi7Var4, z, b));
                        return;
                    }
                }
                z = false;
                fileInputStream.close();
                wi7.w0.set(false);
                StringBuilder sb2 = new StringBuilder("deferred index prewarm ");
                sb2.append(z ? "read " : "stopped, ");
                sb2.append((j13 / 1024) / 1024);
                sb2.append("MB in ");
                sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                sb2.append("ms");
                qe4.b(sb2.toString());
                wi7Var4.a.b(new wh7(wi7Var4, z, b));
                return;
            case 16:
                wi7 wi7Var5 = (wi7) this.c;
                long j14 = this.b;
                xu8 xu8Var = (xu8) this.d;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase5 = wi7Var5.b;
                        Locale locale = Locale.US;
                        sQLiteCursor4 = sQLiteDatabase5.queryFinalized("SELECT data FROM profile_stories_albums WHERE dialog_id = " + j14 + " ORDER BY order_index ASC", new Object[0]);
                        while (sQLiteCursor4.next()) {
                            NativeByteBuffer byteBufferValue2 = sQLiteCursor4.byteBufferValue(0);
                            if (byteBufferValue2 != null) {
                                c0d a = c0d.a(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                byteBufferValue2.reuse();
                                if (a != null) {
                                    arrayList2.add(m8b.a(a));
                                }
                            }
                        }
                    } catch (Exception e11) {
                        wi7Var5.p(e11, true);
                        break;
                    }
                    sQLiteCursor4.dispose();
                    xu8Var.x(arrayList2);
                    return;
                } catch (Throwable th10) {
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th10;
                }
            case 17:
                wi7 wi7Var6 = (wi7) this.c;
                long j15 = this.b;
                od7 od7Var = (od7) this.d;
                int[] iArr = new int[1];
                try {
                    try {
                        sQLiteCursor3 = wi7Var6.b.queryFinalized("SELECT MAX(mid) FROM messages_v2 WHERE uid = " + j15, new Object[0]);
                        if (sQLiteCursor3.next()) {
                            iArr[0] = sQLiteCursor3.intValue(0);
                        }
                    } catch (Throwable th11) {
                        if (sQLiteCursor3 != null) {
                            sQLiteCursor3.dispose();
                        }
                        throw th11;
                    }
                } catch (Exception e12) {
                    wi7Var6.p(e12, true);
                    break;
                }
                sQLiteCursor3.dispose();
                pm.h3(new zf7(od7Var, iArr, b));
                return;
            case 18:
                wi7 wi7Var7 = (wi7) this.c;
                long j16 = this.b;
                cu1 cu1Var = (cu1) this.d;
                int[] iArr2 = new int[1];
                try {
                    try {
                        sQLiteCursor2 = wi7Var7.b.queryFinalized("SELECT MAX(mid) FROM messages_topics WHERE uid = ? AND topic_id = ?", Long.valueOf(wi7Var7.getUserConfig().e()), Long.valueOf(j16));
                        if (sQLiteCursor2.next()) {
                            iArr2[0] = sQLiteCursor2.intValue(0);
                        }
                    } catch (Throwable th12) {
                        if (sQLiteCursor2 != null) {
                            sQLiteCursor2.dispose();
                        }
                        throw th12;
                    }
                } catch (Exception e13) {
                    wi7Var7.p(e13, true);
                    break;
                }
                sQLiteCursor2.dispose();
                pm.h3(new zf7(cu1Var, iArr2, (byte) 12));
                return;
            case 19:
                ((wi7) this.c).getNotificationCenter().k(44, Long.valueOf(this.b), Boolean.TRUE, (ttd) this.d);
                return;
            case 20:
                a();
                return;
            case 21:
                wi7 wi7Var8 = (wi7) this.c;
                SparseArray sparseArray = (SparseArray) this.d;
                long j17 = this.b;
                wi7Var8.getClass();
                if (sparseArray.size() != 0) {
                    int min = Math.min(sparseArray.size(), 100);
                    for (int i5 = 0; i5 < min; i5++) {
                        wi7Var8.getNotificationCenter().k(ws7.q1, Long.valueOf(j17), Integer.valueOf(sparseArray.keyAt(i5)), (ygc) sparseArray.valueAt(i5));
                    }
                    return;
                }
                return;
            case 22:
                b();
                return;
            case 23:
                ((NativeInstance) this.c).lambda$onParticipantDescriptionsRequired$2(this.b, (int[]) this.d);
                return;
            case 24:
                ((vu7) this.c).H(this.b, (String) this.d);
                return;
            case 25:
                c();
                return;
            case 26:
                d();
                return;
            case 27:
                e();
                return;
            case 28:
                f();
                return;
            default:
                g88 g88Var = (g88) this.c;
                long j18 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                kt9 kt9Var = (kt9) g88Var.b;
                ArrayList arrayList3 = kt9Var.P;
                ArrayList arrayList4 = kt9Var.Q;
                int size2 = arrayList4.size() - 1;
                if (kt9Var.K || kt9Var.r() || (size2 >= 0 && j18 < ((Long) arrayList4.get(size2)).longValue() + kt9Var.R)) {
                    bitmap.recycle();
                    return;
                }
                arrayList3.add(bitmap);
                arrayList4.add(Long.valueOf(j18));
                if (arrayList3.size() > 48) {
                    for (int size3 = arrayList3.size() - 1; size3 >= 0; size3--) {
                        if (size3 % 2 == 1) {
                            ((Bitmap) arrayList3.remove(size3)).recycle();
                            arrayList4.remove(size3);
                        }
                    }
                    long j19 = kt9Var.R;
                    kt9Var.R = j19 == 0 ? 500000L : j19 << 1;
                    return;
                }
                return;
        }
    }

    public /* synthetic */ ag6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
