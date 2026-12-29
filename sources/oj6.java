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
import org.telegram.tgnet.tl.TL_stars;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class oj6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ oj6(Object obj, long j, Object obj2, byte b) {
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
        cn7 cn7Var = (cn7) this.c;
        long j = this.b;
        th7 th7Var = (th7) this.d;
        int[] iArr = new int[1];
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = cn7Var.b.queryFinalized("SELECT MAX(mid) FROM messages_v2 WHERE uid = " + j, new Object[0]);
                if (sQLiteCursor.next()) {
                    iArr[0] = sQLiteCursor.intValue(0);
                }
            } catch (Exception e) {
                cn7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            nm.h3(new fk7(th7Var, iArr, (byte) 2));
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
        cn7 cn7Var = (cn7) this.c;
        long j = this.b;
        av1 av1Var = (av1) this.d;
        int[] iArr = new int[1];
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = cn7Var.b.queryFinalized("SELECT MAX(mid) FROM messages_topics WHERE uid = ? AND topic_id = ?", Long.valueOf(cn7Var.getUserConfig().e()), Long.valueOf(j));
                if (sQLiteCursor.next()) {
                    iArr[0] = sQLiteCursor.intValue(0);
                }
            } catch (Exception e) {
                cn7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            nm.h3(new fk7(av1Var, iArr, (byte) 12));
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
        cn7 cn7Var = (cn7) this.c;
        long j = this.b;
        pi7 pi7Var = (pi7) this.d;
        boolean z = false;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = cn7Var.b;
                Locale locale = Locale.US;
                sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT last_mid FROM dialogs WHERE did = " + j, new Object[0]);
                if (sQLiteCursor.next()) {
                    z = sQLiteCursor.intValue(0) != 0;
                }
            } catch (Exception e) {
                cn7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            if (z) {
                return;
            }
            nm.h3(pi7Var);
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void d() {
        ns8 ns8Var = (ns8) this.c;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.b;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        ns8Var.b(false);
    }

    private final void e() {
        xm9 xm9Var = (xm9) this.c;
        TLObject tLObject = (TLObject) this.d;
        long j = xm9Var.l;
        long j2 = this.b;
        if (j == j2) {
            xm9Var.l = 0L;
        }
        if (tLObject instanceof TL_stars.resaleStarGifts) {
            TL_stars.resaleStarGifts resalestargifts = (TL_stars.resaleStarGifts) tLObject;
            if (resalestargifts.attributes.isEmpty()) {
                return;
            }
            int i = xm9Var.a;
            ArrayList<xrc> arrayList = resalestargifts.attributes;
            long j3 = resalestargifts.attributes_hash;
            xm9.l(i).put(Long.valueOf(j2), new vm9(arrayList, j3));
            cn7 c0 = cn7.c0(i);
            c0.a.b(new p50((Object) arrayList, (Object) c0, j2, j3, (byte) 13));
            if (xm9Var.m() == j2) {
                xm9Var.z();
                ubf ubfVar = xm9Var.d;
                if (ubfVar != null) {
                    ubfVar.a(Boolean.FALSE);
                }
            }
        }
    }

    private final void f() {
        px9 px9Var = (px9) this.c;
        dc7 dc7Var = (dc7) this.d;
        long j = this.b;
        qz9 W1 = dc7Var.W1(pz9.a(j));
        long[] jArr = (long[]) pz9.a.get(Long.valueOf(j));
        long j2 = jArr != null ? jArr[1] : 0L;
        if (W1 != null) {
            px9Var.a = W1;
        }
        if (j2 <= 0 || px9Var.b <= 0) {
            return;
        }
        px9Var.b = j2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:87|(5:88|89|90|91|92)|(3:97|(8:99|100|101|102|103|(1:105)(1:108)|106|107)(1:117)|93)|119|101|102|103|(0)(0)|106|107) */
    /* JADX WARN: Code restructure failed: missing block: B:110:0x01c1, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:112:0x01d0, code lost:
    
        ug4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0214, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:115:0x0215, code lost:
    
        cn7.w0.set(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:116:0x021a, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:86:0x0183, code lost:
    
        if (r6 == null) goto L66;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01e1  */
    /* JADX WARN: Removed duplicated region for block: B:108:0x01e4  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        bxb bxbVar;
        y4c y4cVar;
        SQLiteCursor sQLiteCursor;
        l2d l2dVar;
        boolean z;
        FileInputStream fileInputStream;
        byte[] bArr;
        bxb bxbVar2 = null;
        r6 = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r6 = null;
        r6 = null;
        r6 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r6 = null;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        r6 = null;
        SQLitePreparedStatement sQLitePreparedStatement5 = null;
        byte b = 2;
        byte b2 = 0;
        int i = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                lk6 lk6Var = (lk6) this.c;
                TLObject tLObject = (TLObject) this.d;
                long j = this.b;
                if (lk6Var.I != null) {
                    ifd ifdVar = (ifd) tLObject;
                    int i3 = 0;
                    while (i3 < ifdVar.messages.size()) {
                        if (!(ifdVar.messages.get(i3).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                            ifdVar.messages.remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                    lk6Var.getMessagesStorage().s1(ifdVar.users, ifdVar.chats, true, true);
                    lk6Var.getMessagesController().o4(ifdVar.users, false);
                    lk6Var.getMessagesController().h4(ifdVar.chats, false);
                    lk6Var.getLocationController().c.k(j, ifdVar.messages);
                    lk6Var.getNotificationCenter().k(ex7.O4, Long.valueOf(j));
                    lk6Var.s0(ifdVar.messages);
                    lk6Var.getLocationController().j(lk6Var.p0);
                    if (lk6Var.T0 == null) {
                        vj6 vj6Var = new vj6(lk6Var, b2);
                        lk6Var.T0 = vj6Var;
                        nm.i3(vj6Var, 5000L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                zz6 zz6Var = (zz6) this.c;
                wsb wsbVar = (wsb) this.d;
                long j2 = this.b;
                zz6Var.getClass();
                try {
                    SQLitePreparedStatement executeFast = zz6Var.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
                    executeFast.requery();
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(wsbVar.getObjectSize());
                    wsbVar.serializeToStream(nativeByteBuffer);
                    executeFast.bindLong(1, wsbVar.user_id);
                    executeFast.bindLong(2, j2);
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    ug4.g(e, true);
                    return;
                }
            case 2:
                zz6 zz6Var2 = (zz6) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                long j3 = this.b;
                try {
                    zz6Var2.getMessagesStorage().b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = zz6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_pinned_v2 VALUES(?, ?, ?)");
                    int size = arrayList.size();
                    while (b2 < size) {
                        TLRPC.Message message = (TLRPC.Message) arrayList.get(b2);
                        dc7.G5(message);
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
                    zz6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    ug4.g(e2, true);
                    return;
                }
            case 3:
                zz6 zz6Var3 = (zz6) this.c;
                vvc vvcVar = (vvc) this.d;
                long j4 = this.b;
                zz6Var3.getClass();
                try {
                    wsb L0 = zz6Var3.L0(vvcVar.bot_id, j4);
                    if (L0 != null) {
                        L0.commands = vvcVar.commands;
                    }
                    SQLitePreparedStatement executeFast3 = zz6Var3.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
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
                    ug4.g(e3, true);
                    return;
                }
            case 4:
                ((mk7) this.c).getNotificationCenter().k(48, Long.valueOf(this.b), (SparseArray) this.d);
                return;
            case 5:
                mk7 mk7Var = (mk7) this.c;
                igd igdVar = (igd) this.d;
                long j5 = this.b;
                sp6 sp6Var = mk7Var.Y4;
                if (sp6Var == null) {
                    sp6Var = new sp6();
                    mk7Var.Y4 = sp6Var;
                }
                boolean z2 = igdVar instanceof jgd;
                if (z2) {
                    sp6Var.k(j5, (jgd) igdVar);
                    mk7Var.getNotificationCenter().k(ex7.n3, Long.valueOf(j5));
                }
                w2e w2eVar = new w2e();
                if (z2) {
                    w2eVar.hash = igdVar.hash;
                }
                if (j5 != 0) {
                    w2eVar.peer = mk7Var.n1(j5);
                }
                mk7Var.getConnectionsManager().sendRequest(w2eVar, new wu0((Object) mk7Var, j5, (Object) igdVar, (Object) w2eVar, (byte) 4));
                return;
            case 6:
                mk7 mk7Var2 = (mk7) this.c;
                ea2 ea2Var = (ea2) this.d;
                long j6 = this.b;
                if (ea2Var != null) {
                    mk7Var2.getClass();
                    ea2Var.run();
                }
                mk7Var2.getNotificationCenter().k(ex7.g5, Long.valueOf(j6), 0L);
                return;
            case 7:
                wm7 wm7Var = (wm7) this.c;
                y1d y1dVar = (y1d) this.d;
                long j7 = this.b;
                int i4 = 0;
                while (true) {
                    if (i4 < y1dVar.chats.size()) {
                        bxbVar = y1dVar.chats.get(i4);
                        if (j7 != bxbVar.id) {
                            i4++;
                        }
                    } else {
                        bxbVar = null;
                    }
                }
                if (bxbVar == null || (y4cVar = bxbVar.migrated_to) == null) {
                    return;
                }
                long j8 = y4cVar.channel_id;
                while (true) {
                    if (i2 < y1dVar.chats.size()) {
                        bxb bxbVar3 = y1dVar.chats.get(i2);
                        if (j8 == bxbVar3.id) {
                            bxbVar2 = bxbVar3;
                        } else {
                            i2++;
                        }
                    }
                }
                if (bxbVar2 != null) {
                    wm7Var.run(j8);
                    return;
                }
                return;
            case 8:
                mk7 mk7Var3 = (mk7) this.c;
                long j9 = this.b;
                jgd jgdVar = (jgd) this.d;
                SQLiteDatabase sQLiteDatabase = mk7Var3.getMessagesStorage().b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM saved_reaction_tags WHERE topic_id = " + j9).stepThis().dispose();
                        sQLitePreparedStatement5 = sQLiteDatabase.executeFast("REPLACE INTO saved_reaction_tags VALUES(?, ?)");
                        sQLitePreparedStatement5.requery();
                        NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(jgdVar.getObjectSize());
                        jgdVar.serializeToStream(nativeByteBuffer4);
                        sQLitePreparedStatement5.bindLong(1, j9);
                        sQLitePreparedStatement5.bindByteBuffer(2, nativeByteBuffer4);
                        sQLitePreparedStatement5.step();
                    } catch (Throwable th) {
                        if (sQLitePreparedStatement5 != null) {
                            sQLitePreparedStatement5.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    ug4.g(e4, true);
                    if (sQLitePreparedStatement5 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement5.dispose();
                return;
            case 9:
                ((mk7) this.c).getNotificationCenter().k(98, Long.valueOf(this.b), Integer.valueOf(((syb) this.d).onlines));
                return;
            case 10:
                ((cn7) this.c).getMessagesController().m4.r(this.b, (TLRPC.TL_forumTopic) this.d, false);
                return;
            case 11:
                cn7 cn7Var = (cn7) this.c;
                long j10 = this.b;
                sp6 sp6Var2 = (sp6) this.d;
                try {
                    try {
                        cn7Var.b.executeFast("DELETE FROM channel_admins_v3 WHERE did = " + j10).stepThis().dispose();
                        cn7Var.b.beginTransaction();
                        SQLitePreparedStatement executeFast4 = cn7Var.b.executeFast("REPLACE INTO channel_admins_v3 VALUES(?, ?, ?)");
                        for (int i5 = 0; i5 < sp6Var2.m(); i5++) {
                            try {
                                executeFast4.requery();
                                executeFast4.bindLong(1, j10);
                                executeFast4.bindLong(2, sp6Var2.j(i5));
                                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) sp6Var2.n(i5);
                                NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(channelParticipant.getObjectSize());
                                channelParticipant.serializeToStream(nativeByteBuffer5);
                                executeFast4.bindByteBuffer(3, nativeByteBuffer5);
                                executeFast4.step();
                                nativeByteBuffer5.reuse();
                            } catch (Exception e5) {
                                e = e5;
                                sQLitePreparedStatement4 = executeFast4;
                                cn7Var.p(e, true);
                                SQLiteDatabase sQLiteDatabase2 = cn7Var.b;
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
                                SQLiteDatabase sQLiteDatabase3 = cn7Var.b;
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
                        cn7Var.b.commitTransaction();
                        SQLiteDatabase sQLiteDatabase4 = cn7Var.b;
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
                cn7 cn7Var2 = (cn7) this.c;
                long j11 = this.b;
                koc kocVar = (koc) this.d;
                try {
                    sQLiteCursor = cn7Var2.b.queryFinalized("SELECT uid, info, pinned FROM user_settings WHERE uid = " + j11, new Object[0]);
                    try {
                        try {
                            boolean next = sQLiteCursor.next();
                            if (next) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(1);
                                l2dVar = l2d.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true);
                                if (l2dVar != null) {
                                    l2dVar.pinned_msg_id = sQLiteCursor.intValue(2);
                                }
                                byteBufferValue.reuse();
                            } else {
                                l2dVar = null;
                            }
                            sQLiteCursor.dispose();
                            if (next && l2dVar != null && faf.a(l2dVar, kocVar)) {
                                SQLitePreparedStatement executeFast5 = cn7Var2.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
                                try {
                                    NativeByteBuffer nativeByteBuffer6 = new NativeByteBuffer(l2dVar.getObjectSize());
                                    l2dVar.serializeToStream(nativeByteBuffer6);
                                    executeFast5.bindLong(1, j11);
                                    executeFast5.bindByteBuffer(2, nativeByteBuffer6);
                                    executeFast5.bindInteger(3, l2dVar.pinned_msg_id);
                                    executeFast5.step();
                                    executeFast5.dispose();
                                    nativeByteBuffer6.reuse();
                                    return;
                                } catch (Exception e7) {
                                    e = e7;
                                    sQLitePreparedStatement3 = executeFast5;
                                    sQLiteCursor = null;
                                    cn7Var2.p(e, true);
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
                cn7 cn7Var3 = (cn7) this.c;
                long j12 = this.b;
                NativeByteBuffer nativeByteBuffer7 = (NativeByteBuffer) this.d;
                try {
                    try {
                        SQLitePreparedStatement executeFast6 = cn7Var3.b.executeFast("REPLACE INTO pending_tasks VALUES(?, ?)");
                        executeFast6.bindLong(1, j12);
                        executeFast6.bindByteBuffer(2, nativeByteBuffer7);
                        executeFast6.step();
                        executeFast6.dispose();
                    } catch (Exception e10) {
                        cn7Var3.p(e10, true);
                    }
                    return;
                } finally {
                    nativeByteBuffer7.reuse();
                }
            case 14:
                ((cn7) this.c).getMessagesController().p3(this.b, (bxb) this.d);
                return;
            case 15:
                cn7 cn7Var4 = (cn7) this.c;
                TLRPC.Message message2 = (TLRPC.Message) this.d;
                long j13 = this.b;
                try {
                    try {
                        cn7Var4.b.beginTransaction();
                        TLRPC.TL_message g0 = cn7Var4.g0(message2.id, j13);
                        bb7.a(message2, g0);
                        while (true) {
                            SQLiteDatabase sQLiteDatabase5 = cn7Var4.b;
                            if (i >= 2) {
                                sQLiteDatabase5.commitTransaction();
                                SQLiteDatabase sQLiteDatabase6 = cn7Var4.b;
                                if (sQLiteDatabase6 != null) {
                                    sQLiteDatabase6.commitTransaction();
                                    return;
                                }
                                return;
                            }
                            SQLitePreparedStatement executeFast7 = i == 0 ? sQLiteDatabase5.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase5.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                            try {
                                executeFast7.requery();
                                NativeByteBuffer c = bb7.c(g0);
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
                                cn7Var4.p(e, true);
                                SQLiteDatabase sQLiteDatabase7 = cn7Var4.b;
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
                                SQLiteDatabase sQLiteDatabase8 = cn7Var4.b;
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
                cn7 cn7Var5 = (cn7) this.c;
                File file = (File) this.d;
                long j14 = this.b;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    fileInputStream = new FileInputStream(file);
                    try {
                        bArr = new byte[TLObject.FLAG_20];
                    } catch (Throwable th9) {
                        try {
                            fileInputStream.close();
                            throw th9;
                        } catch (Throwable th10) {
                            th9.addSuppressed(th10);
                            throw th9;
                        }
                    }
                } catch (Throwable th11) {
                    th = th11;
                    z = false;
                    break;
                }
                while (a.x && VoIPService.getSharedInstance() == null) {
                    if (fileInputStream.read(bArr) < 0) {
                        z = true;
                        fileInputStream.close();
                        cn7.w0.set(false);
                        StringBuilder sb = new StringBuilder("deferred index prewarm ");
                        sb.append(z ? "read " : "stopped, ");
                        sb.append((j14 / 1024) / 1024);
                        sb.append("MB in ");
                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb.append("ms");
                        ug4.b(sb.toString());
                        cn7Var5.a.b(new zl7(cn7Var5, z, b));
                        return;
                    }
                }
                z = false;
                fileInputStream.close();
                cn7.w0.set(false);
                StringBuilder sb2 = new StringBuilder("deferred index prewarm ");
                sb2.append(z ? "read " : "stopped, ");
                sb2.append((j14 / 1024) / 1024);
                sb2.append("MB in ");
                sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                sb2.append("ms");
                ug4.b(sb2.toString());
                cn7Var5.a.b(new zl7(cn7Var5, z, b));
                return;
            case 17:
                cn7 cn7Var6 = (cn7) this.c;
                long j15 = this.b;
                xz8 xz8Var = (xz8) this.d;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase9 = cn7Var6.b;
                        Locale locale = Locale.US;
                        sQLiteCursor2 = sQLiteDatabase9.queryFinalized("SELECT data FROM profile_stories_albums WHERE dialog_id = " + j15 + " ORDER BY order_index ASC", new Object[0]);
                        while (sQLiteCursor2.next()) {
                            NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(0);
                            if (byteBufferValue2 != null) {
                                puc a = puc.a(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                byteBufferValue2.reuse();
                                if (a != null) {
                                    arrayList2.add(qfb.a(a));
                                }
                            }
                        }
                    } catch (Throwable th12) {
                        if (sQLiteCursor2 != null) {
                            sQLiteCursor2.dispose();
                        }
                        throw th12;
                    }
                } catch (Exception e13) {
                    cn7Var6.p(e13, true);
                    break;
                }
                sQLiteCursor2.dispose();
                xz8Var.x(arrayList2);
                return;
            case 18:
                a();
                return;
            case 19:
                b();
                return;
            case 20:
                ((cn7) this.c).getNotificationCenter().k(44, Long.valueOf(this.b), Boolean.TRUE, (ykd) this.d);
                return;
            case 21:
                c();
                return;
            case 22:
                cn7 cn7Var7 = (cn7) this.c;
                SparseArray sparseArray = (SparseArray) this.d;
                long j16 = this.b;
                cn7Var7.getClass();
                if (sparseArray.size() != 0) {
                    int min = Math.min(sparseArray.size(), 100);
                    for (int i6 = 0; i6 < min; i6++) {
                        cn7Var7.getNotificationCenter().k(ex7.q1, Long.valueOf(j16), Integer.valueOf(sparseArray.keyAt(i6)), (iic) sparseArray.valueAt(i6));
                    }
                    return;
                }
                return;
            case 23:
                ((NativeInstance) this.c).lambda$onParticipantDescriptionsRequired$2(this.b, (int[]) this.d);
                return;
            case 24:
                ((dz7) this.c).E(this.b, (String) this.d);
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
                yx9 yx9Var = (yx9) this.c;
                long j17 = this.b;
                Runnable runnable = (Runnable) this.d;
                yx9Var.H1 = j17;
                runnable.run();
                yx9Var.H1 = 0L;
                return;
            default:
                v87 v87Var = (v87) this.c;
                long j18 = this.b;
                Bitmap bitmap = (Bitmap) this.d;
                iz9 iz9Var = (iz9) v87Var.b;
                ArrayList arrayList3 = iz9Var.P;
                ArrayList arrayList4 = iz9Var.Q;
                int size2 = arrayList4.size() - 1;
                if (iz9Var.K || iz9Var.r() || (size2 >= 0 && j18 < ((Long) arrayList4.get(size2)).longValue() + iz9Var.R)) {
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
                    long j19 = iz9Var.R;
                    iz9Var.R = j19 == 0 ? 500000L : j19 << 1;
                    return;
                }
                return;
        }
    }

    public /* synthetic */ oj6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
