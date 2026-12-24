// default package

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
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class kx6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ kx6(Object obj, long j, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = j;
        this.d = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:23:0x0038, code lost:
    
        if (r6 == null) goto L13;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void a() {
        en7 en7Var = (en7) this.b;
        long j = this.c;
        ui7 ui7Var = (ui7) this.d;
        boolean z = false;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = en7Var.b;
                Locale locale = Locale.US;
                sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT last_mid FROM dialogs WHERE did = " + j, new Object[0]);
                if (sQLiteCursor.next()) {
                    z = sQLiteCursor.intValue(0) != 0;
                }
            } catch (Exception e) {
                en7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            if (z) {
                return;
            }
            bm.g3(ui7Var);
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void b() {
        h4a h4aVar = (h4a) this.b;
        TLObject tLObject = (TLObject) this.d;
        kp6 kp6Var = h4aVar.p;
        int i = h4aVar.a;
        if (tLObject instanceof TLRPC.messages_Messages) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int size = messages_messages.messages.size();
            if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                size = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
            }
            pk7.u1(i).m4(messages_messages.users, false);
            pk7.u1(i).f4(messages_messages.chats, false);
            en7.a0(i).q1(messages_messages.users, messages_messages.chats, true, true);
            boolean z = size > 0;
            long j = this.c;
            if (size > 0) {
                if (h4aVar.q(size, j, true)) {
                    h4aVar.k();
                } else if (!messages_messages.messages.isEmpty()) {
                    g4a a = g4a.a(i, messages_messages.messages.get(0));
                    a.e = size;
                    a.i = true;
                    h4aVar.c.add(a);
                    h4aVar.k();
                }
            }
            ArrayList arrayList = (ArrayList) kp6Var.f(j);
            kp6Var.l(j);
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((cqc) arrayList.get(i2)).a(Boolean.valueOf(z));
                }
            }
        }
    }

    private final void c() {
        ((kua) this.b).h1.presentFragment(zv1.ea(((fc7) this.d).i1(), this.c));
    }

    private final void d() {
        o6b o6bVar = (o6b) this.b;
        ((r11) this.d).c(false);
        o6bVar.z2((int) this.c, o6bVar.getContext(), true);
    }

    private final void e() {
        o6b o6bVar = (o6b) this.b;
        Runnable runnable = (Runnable) this.d;
        o6bVar.z2((int) this.c, o6bVar.getContext(), true);
        if (runnable != null) {
            runnable.run();
        }
    }

    private final void f() {
        ry0[] ry0VarArr = (ry0[]) this.b;
        TL_stories.Boost boost = (TL_stories.Boost) this.d;
        ry0 ry0Var = ry0VarArr[0];
        if (ry0Var != null) {
            ry0Var.dismiss();
        }
        e T = LaunchActivity.T();
        if (T == null) {
            return;
        }
        T.presentFragment(zv1.ea(boost.giveaway_msg_id, this.c));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:111|112|(3:117|(8:119|120|121|122|123|(1:125)(1:128)|126|127)(1:138)|113)|140|121|122|123|(0)(0)|126|127) */
    /* JADX WARN: Code restructure failed: missing block: B:130:0x0212, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:131:0x0213, code lost:
    
        r15 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:133:0x0224, code lost:
    
        zf4.g(r15, true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:135:0x0268, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:136:0x0269, code lost:
    
        en7.t0.set(false);
     */
    /* JADX WARN: Code restructure failed: missing block: B:137:0x026f, code lost:
    
        throw r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x011e, code lost:
    
        if (r4 == null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:75:0x0168, code lost:
    
        if (r4 == null) goto L61;
     */
    /* JADX WARN: Code restructure failed: missing block: B:99:0x01d2, code lost:
    
        if (r4 == null) goto L82;
     */
    /* JADX WARN: Removed duplicated region for block: B:125:0x0235  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x0238  */
    /* JADX WARN: Removed duplicated region for block: B:300:0x0481  */
    /* JADX WARN: Removed duplicated region for block: B:302:0x0486  */
    /* JADX WARN: Removed duplicated region for block: B:304:? A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        TLRPC.Chat chat;
        TLRPC.InputChannel inputChannel;
        Throwable th;
        SQLiteCursor sQLiteCursor;
        Exception exc;
        TLRPC.UserFull userFull;
        Throwable th2;
        Exception exc2;
        Exception exc3;
        Throwable th3;
        boolean z;
        FileInputStream fileInputStream;
        TLRPC.Chat chat2 = null;
        r4 = null;
        SQLiteCursor sQLiteCursor2 = null;
        r4 = null;
        SQLiteCursor sQLiteCursor3 = null;
        r4 = null;
        SQLiteCursor sQLiteCursor4 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r4 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r4 = null;
        r4 = null;
        r4 = null;
        SQLitePreparedStatement sQLitePreparedStatement4 = null;
        r4 = null;
        SQLitePreparedStatement sQLitePreparedStatement5 = null;
        byte b = 2;
        int i = 0;
        byte b2 = 1;
        switch (this.a) {
            case 0:
                uz6 uz6Var = (uz6) this.b;
                TL_update.TL_updateBotCommands tL_updateBotCommands = (TL_update.TL_updateBotCommands) this.d;
                long j = this.c;
                uz6Var.getClass();
                try {
                    TL_bots.BotInfo L0 = uz6Var.L0(tL_updateBotCommands.bot_id, j);
                    if (L0 != null) {
                        L0.commands = tL_updateBotCommands.commands;
                    }
                    SQLitePreparedStatement executeFast = uz6Var.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
                    executeFast.requery();
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(L0.getObjectSize());
                    L0.serializeToStream(nativeByteBuffer);
                    executeFast.bindLong(1, L0.user_id);
                    executeFast.bindLong(2, j);
                    executeFast.bindByteBuffer(3, nativeByteBuffer);
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    executeFast.dispose();
                    return;
                } catch (Exception e) {
                    zf4.g(e, true);
                    return;
                }
            case 1:
                uz6 uz6Var2 = (uz6) this.b;
                ArrayList arrayList = (ArrayList) this.d;
                long j2 = this.c;
                try {
                    uz6Var2.getMessagesStorage().b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = uz6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_pinned_v2 VALUES(?, ?, ?)");
                    int size = arrayList.size();
                    while (i < size) {
                        TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                        fc7.C5(message);
                        NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(message.getObjectSize());
                        message.serializeToStream(nativeByteBuffer2);
                        executeFast2.requery();
                        executeFast2.bindLong(1, j2);
                        executeFast2.bindInteger(2, message.id);
                        executeFast2.bindByteBuffer(3, nativeByteBuffer2);
                        executeFast2.step();
                        nativeByteBuffer2.reuse();
                        i++;
                    }
                    executeFast2.dispose();
                    uz6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 2:
                ((pk7) this.b).getNotificationCenter().k(48, Long.valueOf(this.c), (SparseArray) this.d);
                return;
            case 3:
                pk7 pk7Var = (pk7) this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.d;
                long j3 = this.c;
                kp6 kp6Var = pk7Var.U4;
                if (kp6Var == null) {
                    kp6Var = new kp6();
                    pk7Var.U4 = kp6Var;
                }
                boolean z2 = messages_savedreactiontags instanceof TLRPC.TL_messages_savedReactionsTags;
                if (z2) {
                    kp6Var.k(j3, (TLRPC.TL_messages_savedReactionsTags) messages_savedreactiontags);
                    pk7Var.getNotificationCenter().k(xw7.n3, Long.valueOf(j3));
                }
                TLMethod_messages_getSavedReactionTags tLMethod_messages_getSavedReactionTags = new TLMethod_messages_getSavedReactionTags();
                if (z2) {
                    tLMethod_messages_getSavedReactionTags.hash = messages_savedreactiontags.hash;
                }
                if (j3 != 0) {
                    tLMethod_messages_getSavedReactionTags.peer = pk7Var.l1(j3);
                }
                pk7Var.getConnectionsManager().sendRequest(tLMethod_messages_getSavedReactionTags, new ku0((Object) pk7Var, j3, (Object) messages_savedreactiontags, (Object) tLMethod_messages_getSavedReactionTags, (byte) 4));
                return;
            case 4:
                ym7 ym7Var = (ym7) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                long j4 = this.c;
                int i2 = 0;
                while (true) {
                    if (i2 < updates.chats.size()) {
                        chat = updates.chats.get(i2);
                        if (j4 != chat.id) {
                            i2++;
                        }
                    } else {
                        chat = null;
                    }
                }
                if (chat == null || (inputChannel = chat.migrated_to) == null) {
                    return;
                }
                long j5 = inputChannel.channel_id;
                while (true) {
                    if (i < updates.chats.size()) {
                        TLRPC.Chat chat3 = updates.chats.get(i);
                        if (j5 == chat3.id) {
                            chat2 = chat3;
                        } else {
                            i++;
                        }
                    }
                }
                if (chat2 != null) {
                    ym7Var.run(j5);
                    return;
                }
                return;
            case 5:
                pk7 pk7Var2 = (pk7) this.b;
                ia2 ia2Var = (ia2) this.d;
                long j6 = this.c;
                if (ia2Var != null) {
                    pk7Var2.getClass();
                    ia2Var.run();
                }
                pk7Var2.getNotificationCenter().k(xw7.f5, Long.valueOf(j6), 0L);
                return;
            case 6:
                pk7 pk7Var3 = (pk7) this.b;
                long j7 = this.c;
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) this.d;
                SQLiteDatabase sQLiteDatabase = pk7Var3.getMessagesStorage().b;
                try {
                    try {
                        sQLiteDatabase.executeFast("DELETE FROM saved_reaction_tags WHERE topic_id = " + j7).stepThis().dispose();
                        sQLitePreparedStatement5 = sQLiteDatabase.executeFast("REPLACE INTO saved_reaction_tags VALUES(?, ?)");
                        sQLitePreparedStatement5.requery();
                        NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(tL_messages_savedReactionsTags.getObjectSize());
                        tL_messages_savedReactionsTags.serializeToStream(nativeByteBuffer3);
                        sQLitePreparedStatement5.bindLong(1, j7);
                        sQLitePreparedStatement5.bindByteBuffer(2, nativeByteBuffer3);
                        sQLitePreparedStatement5.step();
                    } catch (Exception e3) {
                        zf4.g(e3, true);
                        if (sQLitePreparedStatement5 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement5.dispose();
                    return;
                } finally {
                }
            case 7:
                ((pk7) this.b).getNotificationCenter().k(98, Long.valueOf(this.c), Integer.valueOf(((TLRPC.TL_chatOnlines) this.d).onlines));
                return;
            case 8:
                en7 en7Var = (en7) this.b;
                long j8 = this.c;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) this.d;
                try {
                    sQLiteCursor = en7Var.b.queryFinalized("SELECT uid, info, pinned FROM user_settings WHERE uid = " + j8, new Object[0]);
                    try {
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
                            if (!next || userFull == null || !moc.a(userFull, requirementToContact)) {
                                return;
                            }
                            SQLitePreparedStatement executeFast3 = en7Var.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
                            try {
                                NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(userFull.getObjectSize());
                                userFull.serializeToStream(nativeByteBuffer4);
                                executeFast3.bindLong(1, j8);
                                executeFast3.bindByteBuffer(2, nativeByteBuffer4);
                                executeFast3.bindInteger(3, userFull.pinned_msg_id);
                                executeFast3.step();
                                executeFast3.dispose();
                                nativeByteBuffer4.reuse();
                                return;
                            } catch (Exception e4) {
                                e = e4;
                                sQLiteCursor = null;
                                sQLitePreparedStatement4 = executeFast3;
                                exc = e;
                                en7Var.p(exc, true);
                                if (sQLitePreparedStatement4 != null) {
                                    sQLitePreparedStatement4.dispose();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th4) {
                                th = th4;
                                sQLiteCursor = null;
                                sQLitePreparedStatement4 = executeFast3;
                                th = th;
                                if (sQLitePreparedStatement4 != null) {
                                }
                                if (sQLiteCursor != null) {
                                }
                            }
                        } catch (Exception e5) {
                            e = e5;
                        }
                    } catch (Throwable th5) {
                        th = th5;
                    }
                } catch (Exception e6) {
                    exc = e6;
                    sQLiteCursor = null;
                } catch (Throwable th6) {
                    th = th6;
                    sQLiteCursor = null;
                    if (sQLitePreparedStatement4 != null) {
                        sQLitePreparedStatement4.dispose();
                    }
                    if (sQLiteCursor != null) {
                        throw th;
                    }
                    sQLiteCursor.dispose();
                    throw th;
                }
                break;
            case 9:
                ((en7) this.b).getMessagesController().j4.r(this.c, (TLRPC.TL_forumTopic) this.d, false);
                return;
            case 10:
                en7 en7Var2 = (en7) this.b;
                long j9 = this.c;
                kp6 kp6Var2 = (kp6) this.d;
                try {
                    try {
                        en7Var2.b.executeFast("DELETE FROM channel_admins_v3 WHERE did = " + j9).stepThis().dispose();
                        en7Var2.b.beginTransaction();
                        SQLitePreparedStatement executeFast4 = en7Var2.b.executeFast("REPLACE INTO channel_admins_v3 VALUES(?, ?, ?)");
                        while (i < kp6Var2.m()) {
                            try {
                                executeFast4.requery();
                                executeFast4.bindLong(1, j9);
                                executeFast4.bindLong(2, kp6Var2.j(i));
                                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) kp6Var2.n(i);
                                NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(channelParticipant.getObjectSize());
                                channelParticipant.serializeToStream(nativeByteBuffer5);
                                executeFast4.bindByteBuffer(3, nativeByteBuffer5);
                                executeFast4.step();
                                nativeByteBuffer5.reuse();
                                i++;
                            } catch (Exception e7) {
                                exc2 = e7;
                                sQLitePreparedStatement3 = executeFast4;
                                en7Var2.p(exc2, true);
                                SQLiteDatabase sQLiteDatabase2 = en7Var2.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLitePreparedStatement3 != null) {
                                    sQLitePreparedStatement3.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th7) {
                                th2 = th7;
                                sQLitePreparedStatement3 = executeFast4;
                                SQLiteDatabase sQLiteDatabase3 = en7Var2.b;
                                if (sQLiteDatabase3 != null) {
                                    sQLiteDatabase3.commitTransaction();
                                }
                                if (sQLitePreparedStatement3 == null) {
                                    throw th2;
                                }
                                sQLitePreparedStatement3.dispose();
                                throw th2;
                            }
                        }
                        executeFast4.dispose();
                        en7Var2.b.commitTransaction();
                        SQLiteDatabase sQLiteDatabase4 = en7Var2.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                            return;
                        }
                        return;
                    } catch (Exception e8) {
                        exc2 = e8;
                    }
                } catch (Throwable th8) {
                    th2 = th8;
                }
            case 11:
                en7 en7Var3 = (en7) this.b;
                long j10 = this.c;
                NativeByteBuffer nativeByteBuffer6 = (NativeByteBuffer) this.d;
                try {
                    try {
                        SQLitePreparedStatement executeFast5 = en7Var3.b.executeFast("REPLACE INTO pending_tasks VALUES(?, ?)");
                        executeFast5.bindLong(1, j10);
                        executeFast5.bindByteBuffer(2, nativeByteBuffer6);
                        executeFast5.step();
                        executeFast5.dispose();
                    } finally {
                        nativeByteBuffer6.reuse();
                    }
                } catch (Exception e9) {
                    en7Var3.p(e9, true);
                }
                return;
            case 12:
                ((en7) this.b).getMessagesController().o3(this.c, (TLRPC.Chat) this.d);
                return;
            case 13:
                en7 en7Var4 = (en7) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.d;
                long j11 = this.c;
                try {
                    try {
                        en7Var4.b.beginTransaction();
                        TLRPC.TL_message e0 = en7Var4.e0(message2.id, j11);
                        cb7.a(message2, e0);
                        while (true) {
                            SQLiteDatabase sQLiteDatabase5 = en7Var4.b;
                            if (i >= 2) {
                                sQLiteDatabase5.commitTransaction();
                                SQLiteDatabase sQLiteDatabase6 = en7Var4.b;
                                if (sQLiteDatabase6 != null) {
                                    sQLiteDatabase6.commitTransaction();
                                    return;
                                }
                                return;
                            }
                            SQLitePreparedStatement executeFast6 = i == 0 ? sQLiteDatabase5.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase5.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                            try {
                                executeFast6.requery();
                                NativeByteBuffer c = cb7.c(e0);
                                if (c != null) {
                                    executeFast6.bindByteBuffer(1, c);
                                } else {
                                    executeFast6.bindNull(1);
                                }
                                executeFast6.bindInteger(2, message2.id);
                                executeFast6.bindLong(3, j11);
                                executeFast6.step();
                                executeFast6.dispose();
                                if (c != null) {
                                    c.reuse();
                                }
                                i++;
                            } catch (Exception e10) {
                                exc3 = e10;
                                sQLitePreparedStatement2 = executeFast6;
                                en7Var4.p(exc3, true);
                                SQLiteDatabase sQLiteDatabase7 = en7Var4.b;
                                if (sQLiteDatabase7 != null) {
                                    sQLiteDatabase7.commitTransaction();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th9) {
                                th3 = th9;
                                sQLitePreparedStatement = executeFast6;
                                SQLiteDatabase sQLiteDatabase8 = en7Var4.b;
                                if (sQLiteDatabase8 != null) {
                                    sQLiteDatabase8.commitTransaction();
                                }
                                if (sQLitePreparedStatement == null) {
                                    throw th3;
                                }
                                sQLitePreparedStatement.dispose();
                                throw th3;
                            }
                        }
                    } catch (Throwable th10) {
                        th3 = th10;
                    }
                } catch (Exception e11) {
                    exc3 = e11;
                }
            case 14:
                en7 en7Var5 = (en7) this.b;
                File file = (File) this.d;
                long j12 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (Throwable th11) {
                    Throwable th12 = th11;
                    z = false;
                    break;
                }
                try {
                    byte[] bArr = new byte[TLObject.FLAG_20];
                    while (a.x && VoIPService.getSharedInstance() == null) {
                        if (fileInputStream.read(bArr) < 0) {
                            z = true;
                            fileInputStream.close();
                            en7.t0.set(false);
                            StringBuilder sb = new StringBuilder("deferred index prewarm ");
                            sb.append(z ? "read " : "stopped, ");
                            sb.append((j12 / 1024) / 1024);
                            sb.append("MB in ");
                            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                            sb.append("ms");
                            zf4.b(sb.toString());
                            en7Var5.a.b(new em7(en7Var5, z, b));
                            return;
                        }
                    }
                    z = false;
                    fileInputStream.close();
                    en7.t0.set(false);
                    StringBuilder sb2 = new StringBuilder("deferred index prewarm ");
                    sb2.append(z ? "read " : "stopped, ");
                    sb2.append((j12 / 1024) / 1024);
                    sb2.append("MB in ");
                    sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                    sb2.append("ms");
                    zf4.b(sb2.toString());
                    en7Var5.a.b(new em7(en7Var5, z, b));
                    return;
                } finally {
                }
            case 15:
                en7 en7Var6 = (en7) this.b;
                long j13 = this.c;
                i09 i09Var = (i09) this.d;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase9 = en7Var6.b;
                        Locale locale = Locale.US;
                        sQLiteCursor4 = sQLiteDatabase9.queryFinalized("SELECT data FROM profile_stories_albums WHERE dialog_id = " + j13 + " ORDER BY order_index ASC", new Object[0]);
                        while (sQLiteCursor4.next()) {
                            NativeByteBuffer byteBufferValue2 = sQLiteCursor4.byteBufferValue(0);
                            if (byteBufferValue2 != null) {
                                TL_stories.TL_storyAlbum TLdeserialize = TL_stories.TL_storyAlbum.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                byteBufferValue2.reuse();
                                if (TLdeserialize != null) {
                                    arrayList2.add(shb.a(TLdeserialize));
                                }
                            }
                        }
                    } catch (Exception e12) {
                        en7Var6.p(e12, true);
                        break;
                    }
                    sQLiteCursor4.dispose();
                    i09Var.x(arrayList2);
                    return;
                } catch (Throwable th13) {
                    if (sQLiteCursor4 == null) {
                        throw th13;
                    }
                    sQLiteCursor4.dispose();
                    throw th13;
                }
            case 16:
                en7 en7Var7 = (en7) this.b;
                long j14 = this.c;
                qi7 qi7Var = (qi7) this.d;
                int[] iArr = new int[1];
                try {
                    try {
                        sQLiteCursor3 = en7Var7.b.queryFinalized("SELECT MAX(mid) FROM messages_v2 WHERE uid = " + j14, new Object[0]);
                        if (sQLiteCursor3.next()) {
                            iArr[0] = sQLiteCursor3.intValue(0);
                        }
                    } catch (Throwable th14) {
                        if (sQLiteCursor3 == null) {
                            throw th14;
                        }
                        sQLiteCursor3.dispose();
                        throw th14;
                    }
                } catch (Exception e13) {
                    en7Var7.p(e13, true);
                    break;
                }
                sQLiteCursor3.dispose();
                bm.g3(new uf7(qi7Var, iArr, (byte) 21));
                return;
            case 17:
                en7 en7Var8 = (en7) this.b;
                long j15 = this.c;
                wu1 wu1Var = (wu1) this.d;
                int[] iArr2 = new int[1];
                try {
                    try {
                        sQLiteCursor2 = en7Var8.b.queryFinalized("SELECT MAX(mid) FROM messages_topics WHERE uid = ? AND topic_id = ?", Long.valueOf(en7Var8.getUserConfig().e()), Long.valueOf(j15));
                        if (sQLiteCursor2.next()) {
                            iArr2[0] = sQLiteCursor2.intValue(0);
                        }
                    } catch (Throwable th15) {
                        if (sQLiteCursor2 == null) {
                            throw th15;
                        }
                        sQLiteCursor2.dispose();
                        throw th15;
                    }
                } catch (Exception e14) {
                    en7Var8.p(e14, true);
                    break;
                }
                sQLiteCursor2.dispose();
                bm.g3(new im7(wu1Var, iArr2, b2));
                return;
            case 18:
                ((en7) this.b).getNotificationCenter().k(44, Long.valueOf(this.c), Boolean.TRUE, (TLRPC.TL_updates_channelDifferenceTooLong) this.d);
                return;
            case 19:
                a();
                return;
            case 20:
                en7 en7Var9 = (en7) this.b;
                SparseArray sparseArray = (SparseArray) this.d;
                long j16 = this.c;
                en7Var9.getClass();
                if (sparseArray.size() != 0) {
                    int min = Math.min(sparseArray.size(), 100);
                    for (int i3 = 0; i3 < min; i3++) {
                        en7Var9.getNotificationCenter().k(xw7.q1, Long.valueOf(j16), Integer.valueOf(sparseArray.keyAt(i3)), (TLRPC.TL_messageReactions) sparseArray.valueAt(i3));
                    }
                    return;
                }
                return;
            case 21:
                ((NativeInstance) this.b).lambda$onParticipantDescriptionsRequired$2(this.c, (int[]) this.d);
                return;
            case 22:
                ((vy7) this.b).E(this.c, (String) this.d);
                return;
            case 23:
                ws8 ws8Var = (ws8) this.b;
                long j17 = this.c;
                e eVar = (e) this.d;
                Bundle bundle = new Bundle();
                if (j17 > 0) {
                    bundle.putLong("user_id", j17);
                } else {
                    bundle.putLong("chat_id", -j17);
                }
                eVar.presentFragment(new ProfileActivity(bundle, null));
                ws8Var.b(false);
                return;
            case 24:
                b();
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
                ((neb) this.b).K1((TLRPC.TL_messages_emojiGroups) this.d, this.c);
                return;
        }
    }

    public /* synthetic */ kx6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
