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
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_bots;
import org.telegram.tgnet.tl.TL_stories;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_messages_getSavedReactionTags;
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class gp6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ long b;
    public final /* synthetic */ Object c;
    public final /* synthetic */ Object d;

    public /* synthetic */ gp6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.c = obj;
        this.b = j;
        this.d = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:18:0x0036, code lost:
    
        if (r7 == null) goto L11;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        et7 et7Var = (et7) this.c;
        long j = this.b;
        qo7 qo7Var = (qo7) this.d;
        int[] iArr = new int[1];
        byte b = 0;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = et7Var.b.queryFinalized("SELECT MAX(mid) FROM messages_v2 WHERE uid = " + j, new Object[0]);
                if (sQLiteCursor.next()) {
                    iArr[0] = sQLiteCursor.intValue(0);
                }
            } catch (Exception e) {
                et7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            cn.g3(new ar7(qo7Var, iArr, b));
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
        et7 et7Var = (et7) this.c;
        long j = this.b;
        uw1 uw1Var = (uw1) this.d;
        int[] iArr = new int[1];
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = et7Var.b.queryFinalized("SELECT MAX(mid) FROM messages_topics WHERE uid = ? AND topic_id = ?", Long.valueOf(et7Var.getUserConfig().e()), Long.valueOf(j));
                if (sQLiteCursor.next()) {
                    iArr[0] = sQLiteCursor.intValue(0);
                }
            } catch (Exception e) {
                et7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            cn.g3(new ar7(uw1Var, iArr, (byte) 10));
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
        et7 et7Var = (et7) this.c;
        long j = this.b;
        uo7 uo7Var = (uo7) this.d;
        boolean z = false;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = et7Var.b;
                Locale locale = Locale.US;
                sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT last_mid FROM dialogs WHERE did = " + j, new Object[0]);
                if (sQLiteCursor.next()) {
                    z = sQLiteCursor.intValue(0) != 0;
                }
            } catch (Exception e) {
                et7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            if (z) {
                return;
            }
            cn.g3(uo7Var);
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void d() {
        kz8 kz8Var = (kz8) this.c;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.b;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        kz8Var.b(false);
    }

    private final void e() {
        l5a l5aVar = (l5a) this.c;
        fi7 fi7Var = (fi7) this.d;
        long j = this.b;
        n7a V1 = fi7Var.V1(m7a.a(j));
        long[] jArr = (long[]) m7a.a.get(Long.valueOf(j));
        long j2 = jArr != null ? jArr[1] : 0L;
        if (V1 != null) {
            l5aVar.a = V1;
        }
        if (j2 <= 0 || l5aVar.b <= 0) {
            return;
        }
        l5aVar.b = j2;
    }

    private final void f() {
        v5a v5aVar = (v5a) this.c;
        Runnable runnable = (Runnable) this.d;
        v5aVar.H1 = this.b;
        runnable.run();
        v5aVar.H1 = 0L;
    }

    private final void g() {
        zp8 zp8Var = (zp8) this.c;
        Bitmap bitmap = (Bitmap) this.d;
        f7a f7aVar = (f7a) zp8Var.b;
        ArrayList arrayList = f7aVar.P;
        ArrayList arrayList2 = f7aVar.Q;
        int size = arrayList2.size() - 1;
        if (!f7aVar.K && !f7aVar.q()) {
            long j = this.b;
            if (size < 0 || j >= ((Long) arrayList2.get(size)).longValue() + f7aVar.R) {
                arrayList.add(bitmap);
                arrayList2.add(Long.valueOf(j));
                if (arrayList.size() > 48) {
                    for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                        if (size2 % 2 == 1) {
                            ((Bitmap) arrayList.remove(size2)).recycle();
                            arrayList2.remove(size2);
                        }
                    }
                    long j2 = f7aVar.R;
                    f7aVar.R = j2 == 0 ? 500000L : j2 << 1;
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
    
        tk4.g(r0, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:113:0x0227, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:114:0x0228, code lost:
    
        et7.w0.set(false);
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
    /* JADX WARN: Type inference failed for: r4v10 */
    /* JADX WARN: Type inference failed for: r4v18 */
    /* JADX WARN: Type inference failed for: r4v9, types: [java.lang.String] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Chat chat;
        TLRPC.InputChannel inputChannel;
        SQLiteCursor sQLiteCursor;
        TLRPC.UserFull userFull;
        boolean z;
        FileInputStream fileInputStream;
        TLRPC.Chat chat2 = null;
        r5 = null;
        SQLiteCursor sQLiteCursor2 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r5 = null;
        r5 = null;
        r5 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r5 = null;
        r5 = null;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        SQLitePreparedStatement sQLitePreparedStatement5 = null;
        r5 = null;
        SQLitePreparedStatement sQLitePreparedStatement6 = null;
        byte b = 2;
        byte b2 = 0;
        int i = 0;
        int i2 = 0;
        switch (this.a) {
            case 0:
                eq6 eq6Var = (eq6) this.c;
                TLObject tLObject = (TLObject) this.d;
                long j = this.b;
                if (eq6Var.I != null) {
                    TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
                    int i3 = 0;
                    while (i3 < messages_messages.messages.size()) {
                        if (!(messages_messages.messages.get(i3).media instanceof TLRPC.TL_messageMediaGeoLive)) {
                            messages_messages.messages.remove(i3);
                            i3--;
                        }
                        i3++;
                    }
                    eq6Var.getMessagesStorage().q1(messages_messages.users, messages_messages.chats, true, true);
                    eq6Var.getMessagesController().o4(messages_messages.users, false);
                    eq6Var.getMessagesController().h4(messages_messages.chats, false);
                    eq6Var.getLocationController().c.k(j, messages_messages.messages);
                    eq6Var.getNotificationCenter().k(j38.O4, Long.valueOf(j));
                    eq6Var.r0(messages_messages.messages);
                    eq6Var.getLocationController().j(eq6Var.p0);
                    if (eq6Var.T0 == null) {
                        np6 np6Var = new np6(eq6Var, b2);
                        eq6Var.T0 = np6Var;
                        cn.h3(np6Var, 5000L);
                        return;
                    }
                    return;
                }
                return;
            case 1:
                x57 x57Var = (x57) this.c;
                TL_bots.BotInfo botInfo = (TL_bots.BotInfo) this.d;
                long j2 = this.b;
                x57Var.getClass();
                try {
                    SQLitePreparedStatement executeFast = x57Var.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
                    executeFast.requery();
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(botInfo.getObjectSize());
                    botInfo.serializeToStream(nativeByteBuffer);
                    executeFast.bindLong(1, botInfo.user_id);
                    executeFast.bindLong(2, j2);
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 2:
                x57 x57Var2 = (x57) this.c;
                TL_update.TL_updateBotCommands tL_updateBotCommands = (TL_update.TL_updateBotCommands) this.d;
                long j3 = this.b;
                x57Var2.getClass();
                try {
                    TL_bots.BotInfo L0 = x57Var2.L0(tL_updateBotCommands.bot_id, j3);
                    if (L0 != null) {
                        L0.commands = tL_updateBotCommands.commands;
                    }
                    SQLitePreparedStatement executeFast2 = x57Var2.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(L0.getObjectSize());
                    L0.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindLong(1, L0.user_id);
                    executeFast2.bindLong(2, j3);
                    executeFast2.bindByteBuffer(3, nativeByteBuffer2);
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                    return;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                    return;
                }
            case 3:
                x57 x57Var3 = (x57) this.c;
                ArrayList arrayList = (ArrayList) this.d;
                long j4 = this.b;
                try {
                    x57Var3.getMessagesStorage().b.beginTransaction();
                    SQLitePreparedStatement executeFast3 = x57Var3.getMessagesStorage().b.executeFast("REPLACE INTO chat_pinned_v2 VALUES(?, ?, ?)");
                    int size = arrayList.size();
                    while (b2 < size) {
                        TLRPC.Message message = (TLRPC.Message) arrayList.get(b2);
                        fi7.E5(message);
                        NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(message.getObjectSize());
                        message.serializeToStream(nativeByteBuffer3);
                        executeFast3.requery();
                        executeFast3.bindLong(1, j4);
                        executeFast3.bindInteger(2, message.id);
                        executeFast3.bindByteBuffer(3, nativeByteBuffer3);
                        executeFast3.step();
                        nativeByteBuffer3.reuse();
                        b2++;
                    }
                    executeFast3.dispose();
                    x57Var3.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e3) {
                    tk4.g(e3, true);
                    return;
                }
            case 4:
                ((pq7) this.c).getNotificationCenter().k(48, Long.valueOf(this.b), (SparseArray) this.d);
                return;
            case 5:
                pq7 pq7Var = (pq7) this.c;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.d;
                long j5 = this.b;
                mv6 mv6Var = pq7Var.Y4;
                if (mv6Var == null) {
                    mv6Var = new mv6();
                    pq7Var.Y4 = mv6Var;
                }
                boolean z2 = messages_savedreactiontags instanceof TLRPC.TL_messages_savedReactionsTags;
                if (z2) {
                    mv6Var.k(j5, (TLRPC.TL_messages_savedReactionsTags) messages_savedreactiontags);
                    pq7Var.getNotificationCenter().k(j38.n3, Long.valueOf(j5));
                }
                TLMethod_messages_getSavedReactionTags tLMethod_messages_getSavedReactionTags = new TLMethod_messages_getSavedReactionTags();
                if (z2) {
                    tLMethod_messages_getSavedReactionTags.hash = messages_savedreactiontags.hash;
                }
                if (j5 != 0) {
                    tLMethod_messages_getSavedReactionTags.peer = pq7Var.m1(j5);
                }
                pq7Var.getConnectionsManager().sendRequest(tLMethod_messages_getSavedReactionTags, new bw0((Object) pq7Var, j5, (Object) messages_savedreactiontags, (Object) tLMethod_messages_getSavedReactionTags, (byte) 4));
                return;
            case 6:
                ys7 ys7Var = (ys7) this.c;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                long j6 = this.b;
                int i4 = 0;
                while (true) {
                    if (i4 < updates.chats.size()) {
                        chat = updates.chats.get(i4);
                        if (j6 != chat.id) {
                            i4++;
                        }
                    } else {
                        chat = null;
                    }
                }
                if (chat == null || (inputChannel = chat.migrated_to) == null) {
                    return;
                }
                long j7 = inputChannel.channel_id;
                while (true) {
                    if (i2 < updates.chats.size()) {
                        TLRPC.Chat chat3 = updates.chats.get(i2);
                        if (j7 == chat3.id) {
                            chat2 = chat3;
                        } else {
                            i2++;
                        }
                    }
                }
                if (chat2 != null) {
                    ys7Var.run(j7);
                    return;
                }
                return;
            case 7:
                pq7 pq7Var2 = (pq7) this.c;
                nc2 nc2Var = (nc2) this.d;
                long j8 = this.b;
                if (nc2Var != null) {
                    pq7Var2.getClass();
                    nc2Var.run();
                }
                pq7Var2.getNotificationCenter().k(j38.g5, Long.valueOf(j8), 0L);
                return;
            case 8:
                pq7 pq7Var3 = (pq7) this.c;
                long j9 = this.b;
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) this.d;
                SQLiteDatabase sQLiteDatabase = pq7Var3.getMessagesStorage().b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM saved_reaction_tags WHERE topic_id = " + j9).stepThis().dispose();
                        sQLitePreparedStatement6 = sQLiteDatabase.executeFast("REPLACE INTO saved_reaction_tags VALUES(?, ?)");
                        sQLitePreparedStatement6.requery();
                        NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(tL_messages_savedReactionsTags.getObjectSize());
                        tL_messages_savedReactionsTags.serializeToStream(nativeByteBuffer4);
                        sQLitePreparedStatement6.bindLong(1, j9);
                        sQLitePreparedStatement6.bindByteBuffer(2, nativeByteBuffer4);
                        sQLitePreparedStatement6.step();
                    } catch (Exception e4) {
                        tk4.g(e4, true);
                        if (sQLitePreparedStatement6 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement6.dispose();
                    return;
                } catch (Throwable th) {
                    if (sQLitePreparedStatement6 != null) {
                        sQLitePreparedStatement6.dispose();
                    }
                    throw th;
                }
            case 9:
                ((pq7) this.c).getNotificationCenter().k(98, Long.valueOf(this.b), Integer.valueOf(((TLRPC.TL_chatOnlines) this.d).onlines));
                return;
            case 10:
                et7 et7Var = (et7) this.c;
                long j10 = this.b;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) this.d;
                SQLiteCursor sQLiteCursor3 = "SELECT uid, info, pinned FROM user_settings WHERE uid = ";
                try {
                    try {
                        sQLiteCursor = et7Var.b.queryFinalized("SELECT uid, info, pinned FROM user_settings WHERE uid = " + j10, new Object[0]);
                        try {
                            boolean next = sQLiteCursor.next();
                            if (next) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(1);
                                userFull = TLRPC.UserFull.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true);
                                if (userFull != null) {
                                    userFull.pinned_msg_id = sQLiteCursor.intValue(2);
                                }
                                byteBufferValue.reuse();
                            } else {
                                userFull = null;
                            }
                            sQLiteCursor.dispose();
                            if (next && userFull != null && uwc.a(userFull, requirementToContact)) {
                                SQLitePreparedStatement executeFast4 = et7Var.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
                                try {
                                    NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(userFull.getObjectSize());
                                    userFull.serializeToStream(nativeByteBuffer5);
                                    executeFast4.bindLong(1, j10);
                                    executeFast4.bindByteBuffer(2, nativeByteBuffer5);
                                    executeFast4.bindInteger(3, userFull.pinned_msg_id);
                                    executeFast4.step();
                                    executeFast4.dispose();
                                    nativeByteBuffer5.reuse();
                                    return;
                                } catch (Exception e5) {
                                    e = e5;
                                    sQLitePreparedStatement4 = executeFast4;
                                    sQLiteCursor = null;
                                    et7Var.p(e, true);
                                    if (sQLitePreparedStatement4 != null) {
                                        sQLitePreparedStatement4.dispose();
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                        return;
                                    }
                                    return;
                                } catch (Throwable th2) {
                                    th = th2;
                                    sQLitePreparedStatement5 = executeFast4;
                                    sQLiteCursor3 = 0;
                                    if (sQLitePreparedStatement5 != null) {
                                        sQLitePreparedStatement5.dispose();
                                    }
                                    if (sQLiteCursor3 != 0) {
                                        sQLiteCursor3.dispose();
                                    }
                                    throw th;
                                }
                            }
                            return;
                        } catch (Exception e6) {
                            e = e6;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e7) {
                    e = e7;
                    sQLiteCursor = null;
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteCursor3 = 0;
                }
                break;
            case 11:
                ((et7) this.c).getMessagesController().m4.r(this.b, (TLRPC.TL_forumTopic) this.d, false);
                return;
            case 12:
                et7 et7Var2 = (et7) this.c;
                long j11 = this.b;
                mv6 mv6Var2 = (mv6) this.d;
                try {
                    try {
                        et7Var2.b.executeFast("DELETE FROM channel_admins_v3 WHERE did = " + j11).stepThis().dispose();
                        et7Var2.b.beginTransaction();
                        SQLitePreparedStatement executeFast5 = et7Var2.b.executeFast("REPLACE INTO channel_admins_v3 VALUES(?, ?, ?)");
                        for (int i5 = 0; i5 < mv6Var2.m(); i5++) {
                            try {
                                executeFast5.requery();
                                executeFast5.bindLong(1, j11);
                                executeFast5.bindLong(2, mv6Var2.j(i5));
                                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) mv6Var2.n(i5);
                                NativeByteBuffer nativeByteBuffer6 = new NativeByteBuffer(channelParticipant.getObjectSize());
                                channelParticipant.serializeToStream(nativeByteBuffer6);
                                executeFast5.bindByteBuffer(3, nativeByteBuffer6);
                                executeFast5.step();
                                nativeByteBuffer6.reuse();
                            } catch (Exception e8) {
                                e = e8;
                                sQLitePreparedStatement3 = executeFast5;
                                et7Var2.p(e, true);
                                SQLiteDatabase sQLiteDatabase2 = et7Var2.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLitePreparedStatement3 != null) {
                                    sQLitePreparedStatement3.dispose();
                                }
                                return;
                            } catch (Throwable th5) {
                                th = th5;
                                sQLitePreparedStatement3 = executeFast5;
                                SQLiteDatabase sQLiteDatabase3 = et7Var2.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                }
                                if (sQLitePreparedStatement3 != null) {
                                    sQLitePreparedStatement3.dispose();
                                }
                                throw th;
                            }
                        }
                        executeFast5.dispose();
                        et7Var2.b.commitTransaction();
                        SQLiteDatabase sQLiteDatabase4 = et7Var2.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                    } catch (Throwable th6) {
                        th = th6;
                    }
                } catch (Exception e9) {
                    e = e9;
                }
                return;
            case 13:
                et7 et7Var3 = (et7) this.c;
                long j12 = this.b;
                NativeByteBuffer nativeByteBuffer7 = (NativeByteBuffer) this.d;
                try {
                    try {
                        SQLitePreparedStatement executeFast6 = et7Var3.b.executeFast("REPLACE INTO pending_tasks VALUES(?, ?)");
                        executeFast6.bindLong(1, j12);
                        executeFast6.bindByteBuffer(2, nativeByteBuffer7);
                        executeFast6.step();
                        executeFast6.dispose();
                    } finally {
                        nativeByteBuffer7.reuse();
                    }
                } catch (Exception e10) {
                    et7Var3.p(e10, true);
                }
                return;
            case 14:
                ((et7) this.c).getMessagesController().q3(this.b, (TLRPC.Chat) this.d);
                return;
            case 15:
                et7 et7Var4 = (et7) this.c;
                TLRPC.Message message2 = (TLRPC.Message) this.d;
                long j13 = this.b;
                try {
                    try {
                        et7Var4.b.beginTransaction();
                        TLRPC.TL_message e0 = et7Var4.e0(message2.id, j13);
                        dh7.a(message2, e0);
                        while (true) {
                            SQLiteDatabase sQLiteDatabase5 = et7Var4.b;
                            if (i >= 2) {
                                sQLiteDatabase5.commitTransaction();
                                SQLiteDatabase sQLiteDatabase6 = et7Var4.b;
                                if (sQLiteDatabase6 != null) {
                                    sQLiteDatabase6.commitTransaction();
                                    return;
                                }
                                return;
                            }
                            SQLitePreparedStatement executeFast7 = i == 0 ? sQLiteDatabase5.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase5.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                            try {
                                executeFast7.requery();
                                NativeByteBuffer c = dh7.c(e0);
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
                                et7Var4.p(e, true);
                                SQLiteDatabase sQLiteDatabase7 = et7Var4.b;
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
                                SQLiteDatabase sQLiteDatabase8 = et7Var4.b;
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
                et7 et7Var5 = (et7) this.c;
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
                            et7.w0.set(false);
                            StringBuilder sb = new StringBuilder("deferred index prewarm ");
                            sb.append(z ? "read " : "stopped, ");
                            sb.append((j14 / 1024) / 1024);
                            sb.append("MB in ");
                            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                            sb.append("ms");
                            tk4.b(sb.toString());
                            et7Var5.a.b(new fs7(et7Var5, z, b));
                            return;
                        }
                    }
                    z = false;
                    fileInputStream.close();
                    et7.w0.set(false);
                    StringBuilder sb2 = new StringBuilder("deferred index prewarm ");
                    sb2.append(z ? "read " : "stopped, ");
                    sb2.append((j14 / 1024) / 1024);
                    sb2.append("MB in ");
                    sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                    sb2.append("ms");
                    tk4.b(sb2.toString());
                    et7Var5.a.b(new fs7(et7Var5, z, b));
                    return;
                } finally {
                }
            case 17:
                et7 et7Var6 = (et7) this.c;
                long j15 = this.b;
                y69 y69Var = (y69) this.d;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase9 = et7Var6.b;
                        Locale locale = Locale.US;
                        sQLiteCursor2 = sQLiteDatabase9.queryFinalized("SELECT data FROM profile_stories_albums WHERE dialog_id = " + j15 + " ORDER BY order_index ASC", new Object[0]);
                        while (sQLiteCursor2.next()) {
                            NativeByteBuffer byteBufferValue2 = sQLiteCursor2.byteBufferValue(0);
                            if (byteBufferValue2 != null) {
                                TL_stories.TL_storyAlbum TLdeserialize = TL_stories.TL_storyAlbum.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                byteBufferValue2.reuse();
                                if (TLdeserialize != null) {
                                    arrayList2.add(npb.a(TLdeserialize));
                                }
                            }
                        }
                    } catch (Exception e13) {
                        et7Var6.p(e13, true);
                        break;
                    }
                    sQLiteCursor2.dispose();
                    y69Var.x(arrayList2);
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
                ((et7) this.c).getNotificationCenter().k(44, Long.valueOf(this.b), Boolean.TRUE, (TLRPC.TL_updates_channelDifferenceTooLong) this.d);
                return;
            case 21:
                c();
                return;
            case 22:
                et7 et7Var7 = (et7) this.c;
                SparseArray sparseArray = (SparseArray) this.d;
                long j16 = this.b;
                et7Var7.getClass();
                if (sparseArray.size() != 0) {
                    int min = Math.min(sparseArray.size(), 100);
                    for (int i6 = 0; i6 < min; i6++) {
                        et7Var7.getNotificationCenter().k(j38.q1, Long.valueOf(j16), Integer.valueOf(sparseArray.keyAt(i6)), (TLRPC.TL_messageReactions) sparseArray.valueAt(i6));
                    }
                    return;
                }
                return;
            case 23:
                ((NativeInstance) this.c).lambda$onParticipantDescriptionsRequired$2(this.b, (int[]) this.d);
                return;
            case 24:
                ((h58) this.c).E(this.b, (String) this.d);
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
                qba qbaVar = (qba) this.c;
                TLObject tLObject2 = (TLObject) this.d;
                long j17 = this.b;
                mv6 mv6Var3 = qbaVar.p;
                int i7 = qbaVar.a;
                if (tLObject2 instanceof TLRPC.messages_Messages) {
                    TLRPC.messages_Messages messages_messages2 = (TLRPC.messages_Messages) tLObject2;
                    int size2 = messages_messages2.messages.size();
                    if (messages_messages2 instanceof TLRPC.TL_messages_messagesSlice) {
                        size2 = ((TLRPC.TL_messages_messagesSlice) messages_messages2).count;
                    }
                    pq7.v1(i7).o4(messages_messages2.users, false);
                    pq7.v1(i7).h4(messages_messages2.chats, false);
                    et7.a0(i7).q1(messages_messages2.users, messages_messages2.chats, true, true);
                    boolean z3 = size2 > 0;
                    if (size2 > 0) {
                        if (qbaVar.q(size2, j17, true)) {
                            qbaVar.k();
                        } else if (!messages_messages2.messages.isEmpty()) {
                            pba a = pba.a(i7, messages_messages2.messages.get(0));
                            a.e = size2;
                            a.i = true;
                            qbaVar.c.add(a);
                            qbaVar.k();
                        }
                    }
                    ArrayList arrayList3 = (ArrayList) mv6Var3.f(j17);
                    mv6Var3.l(j17);
                    if (arrayList3 != null) {
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            ((kyc) arrayList3.get(i8)).a(Boolean.valueOf(z3));
                        }
                        return;
                    }
                    return;
                }
                return;
        }
    }

    public /* synthetic */ gp6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.c = obj;
        this.d = obj2;
        this.b = j;
    }
}
