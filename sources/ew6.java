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
import org.telegram.ui.ActionBar.e;
import org.telegram.ui.LaunchActivity;
import org.telegram.ui.ProfileActivity;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class ew6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Object d;

    public /* synthetic */ ew6(Object obj, long j, Object obj2, byte b) {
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
        wl7 wl7Var = (wl7) this.b;
        long j = this.c;
        lh7 lh7Var = (lh7) this.d;
        boolean z = false;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                SQLiteDatabase sQLiteDatabase = wl7Var.b;
                Locale locale = Locale.US;
                sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT last_mid FROM dialogs WHERE did = " + j, new Object[0]);
                if (sQLiteCursor.next()) {
                    z = sQLiteCursor.intValue(0) != 0;
                }
            } catch (Exception e) {
                wl7Var.p(e, true);
            }
            sQLiteCursor.dispose();
            if (z) {
                return;
            }
            bm.f3(lh7Var);
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void b() {
        ar8 ar8Var = (ar8) this.b;
        e eVar = (e) this.d;
        Bundle bundle = new Bundle();
        long j = this.c;
        if (j > 0) {
            bundle.putLong("user_id", j);
        } else {
            bundle.putLong("chat_id", -j);
        }
        eVar.presentFragment(new ProfileActivity(bundle, null));
        ar8Var.b(false);
    }

    private final void c() {
        h2a h2aVar = (h2a) this.b;
        TLObject tLObject = (TLObject) this.d;
        ro6 ro6Var = h2aVar.p;
        int i = h2aVar.a;
        if (tLObject instanceof TLRPC.messages_Messages) {
            TLRPC.messages_Messages messages_messages = (TLRPC.messages_Messages) tLObject;
            int size = messages_messages.messages.size();
            if (messages_messages instanceof TLRPC.TL_messages_messagesSlice) {
                size = ((TLRPC.TL_messages_messagesSlice) messages_messages).count;
            }
            ij7.s1(i).k4(messages_messages.users, false);
            ij7.s1(i).d4(messages_messages.chats, false);
            wl7.a0(i).p1(messages_messages.users, messages_messages.chats, true, true);
            boolean z = size > 0;
            long j = this.c;
            if (size > 0) {
                if (h2aVar.q(size, j, true)) {
                    h2aVar.k();
                } else if (!messages_messages.messages.isEmpty()) {
                    g2a a = g2a.a(i, messages_messages.messages.get(0));
                    a.e = size;
                    a.i = true;
                    h2aVar.c.add(a);
                    h2aVar.k();
                }
            }
            ArrayList arrayList = (ArrayList) ro6Var.f(j);
            ro6Var.l(j);
            if (arrayList != null) {
                for (int i2 = 0; i2 < arrayList.size(); i2++) {
                    ((qmc) arrayList.get(i2)).a(Boolean.valueOf(z));
                }
            }
        }
    }

    private final void d() {
        p4b p4bVar = (p4b) this.b;
        Runnable runnable = (Runnable) this.d;
        p4bVar.s2((int) this.c, p4bVar.getContext(), true);
        if (runnable != null) {
            runnable.run();
        }
    }

    private final void e() {
        vy0[] vy0VarArr = (vy0[]) this.b;
        TL_stories.Boost boost = (TL_stories.Boost) this.d;
        vy0 vy0Var = vy0VarArr[0];
        if (vy0Var != null) {
            vy0Var.dismiss();
        }
        e S = LaunchActivity.S();
        if (S == null) {
            return;
        }
        S.presentFragment(gw1.ca(boost.giveaway_msg_id, this.c));
    }

    /* JADX WARN: Can't wrap try/catch for region: R(10:157|158|(3:163|(8:165|166|167|168|169|(1:171)(1:174)|172|173)(1:184)|159)|186|167|168|169|(0)(0)|172|173) */
    /* JADX WARN: Code restructure failed: missing block: B:152:0x0259, code lost:
    
        if (r4 == null) goto L118;
     */
    /* JADX WARN: Code restructure failed: missing block: B:176:0x0299, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:177:0x029a, code lost:
    
        r15 = r0;
     */
    /* JADX WARN: Code restructure failed: missing block: B:52:0x0115, code lost:
    
        if (r4 == null) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:71:0x0169, code lost:
    
        if (r4 == null) goto L57;
     */
    /* JADX WARN: Removed duplicated region for block: B:171:0x02bc  */
    /* JADX WARN: Removed duplicated region for block: B:174:0x02bf  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0482  */
    /* JADX WARN: Removed duplicated region for block: B:297:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:299:? A[SYNTHETIC] */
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
        boolean z;
        FileInputStream fileInputStream;
        Exception exc3;
        Throwable th3;
        TLRPC.Chat chat2 = null;
        r4 = null;
        SQLiteCursor sQLiteCursor2 = null;
        r4 = null;
        SQLiteCursor sQLiteCursor3 = null;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r4 = null;
        SQLiteCursor sQLiteCursor4 = null;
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
        switch (this.a) {
            case 0:
                my6 my6Var = (my6) this.b;
                TL_update.TL_updateBotCommands tL_updateBotCommands = (TL_update.TL_updateBotCommands) this.d;
                long j = this.c;
                my6Var.getClass();
                try {
                    TL_bots.BotInfo K0 = my6Var.K0(tL_updateBotCommands.bot_id, j);
                    if (K0 != null) {
                        K0.commands = tL_updateBotCommands.commands;
                    }
                    SQLitePreparedStatement executeFast = my6Var.getMessagesStorage().b.executeFast("REPLACE INTO bot_info_v2 VALUES(?, ?, ?)");
                    executeFast.requery();
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(K0.getObjectSize());
                    K0.serializeToStream(nativeByteBuffer);
                    executeFast.bindLong(1, K0.user_id);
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
                my6 my6Var2 = (my6) this.b;
                ArrayList arrayList = (ArrayList) this.d;
                long j2 = this.c;
                try {
                    my6Var2.getMessagesStorage().b.beginTransaction();
                    SQLitePreparedStatement executeFast2 = my6Var2.getMessagesStorage().b.executeFast("REPLACE INTO chat_pinned_v2 VALUES(?, ?, ?)");
                    int size = arrayList.size();
                    while (i < size) {
                        TLRPC.Message message = (TLRPC.Message) arrayList.get(i);
                        xa7.u5(message);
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
                    my6Var2.getMessagesStorage().b.commitTransaction();
                    return;
                } catch (Exception e2) {
                    zf4.g(e2, true);
                    return;
                }
            case 2:
                ((ij7) this.b).getNotificationCenter().k(48, Long.valueOf(this.c), (SparseArray) this.d);
                return;
            case 3:
                ij7 ij7Var = (ij7) this.b;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = (TLRPC.messages_SavedReactionTags) this.d;
                long j3 = this.c;
                ro6 ro6Var = ij7Var.U4;
                if (ro6Var == null) {
                    ro6Var = new ro6();
                    ij7Var.U4 = ro6Var;
                }
                boolean z2 = messages_savedreactiontags instanceof TLRPC.TL_messages_savedReactionsTags;
                if (z2) {
                    ro6Var.k(j3, (TLRPC.TL_messages_savedReactionsTags) messages_savedreactiontags);
                    ij7Var.getNotificationCenter().k(ov7.k3, Long.valueOf(j3));
                }
                TLRPC.TL_messages_getSavedReactionTags tL_messages_getSavedReactionTags = new TLRPC.TL_messages_getSavedReactionTags();
                if (z2) {
                    tL_messages_getSavedReactionTags.hash = messages_savedreactiontags.hash;
                }
                if (j3 != 0) {
                    tL_messages_getSavedReactionTags.flags |= 1;
                    tL_messages_getSavedReactionTags.peer = ij7Var.j1(j3);
                }
                ij7Var.getConnectionsManager().sendRequest(tL_messages_getSavedReactionTags, new ou0(ij7Var, j3, (Object) messages_savedreactiontags, (TLObject) tL_messages_getSavedReactionTags, (byte) 3));
                return;
            case 4:
                ij7 ij7Var2 = (ij7) this.b;
                ja2 ja2Var = (ja2) this.d;
                long j4 = this.c;
                if (ja2Var != null) {
                    ij7Var2.getClass();
                    ja2Var.run();
                }
                ij7Var2.getNotificationCenter().k(ov7.c5, Long.valueOf(j4), 0L);
                return;
            case 5:
                ql7 ql7Var = (ql7) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.d;
                long j5 = this.c;
                int i2 = 0;
                while (true) {
                    if (i2 < updates.chats.size()) {
                        chat = updates.chats.get(i2);
                        if (j5 != chat.id) {
                            i2++;
                        }
                    } else {
                        chat = null;
                    }
                }
                if (chat == null || (inputChannel = chat.migrated_to) == null) {
                    return;
                }
                long j6 = inputChannel.channel_id;
                while (true) {
                    if (i < updates.chats.size()) {
                        TLRPC.Chat chat3 = updates.chats.get(i);
                        if (j6 == chat3.id) {
                            chat2 = chat3;
                        } else {
                            i++;
                        }
                    }
                }
                if (chat2 != null) {
                    ql7Var.run(j6);
                    return;
                }
                return;
            case 6:
                ij7 ij7Var3 = (ij7) this.b;
                long j7 = this.c;
                TLRPC.TL_messages_savedReactionsTags tL_messages_savedReactionsTags = (TLRPC.TL_messages_savedReactionsTags) this.d;
                SQLiteDatabase sQLiteDatabase = ij7Var3.getMessagesStorage().b;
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
                ((ij7) this.b).getNotificationCenter().k(98, Long.valueOf(this.c), Integer.valueOf(((TLRPC.TL_chatOnlines) this.d).onlines));
                return;
            case 8:
                wl7 wl7Var = (wl7) this.b;
                long j8 = this.c;
                TL_account.RequirementToContact requirementToContact = (TL_account.RequirementToContact) this.d;
                try {
                    sQLiteCursor = wl7Var.b.queryFinalized("SELECT uid, info, pinned FROM user_settings WHERE uid = " + j8, new Object[0]);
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
                            if (!next || userFull == null || !klc.a(userFull, requirementToContact)) {
                                return;
                            }
                            SQLitePreparedStatement executeFast3 = wl7Var.b.executeFast("REPLACE INTO user_settings VALUES(?, ?, ?)");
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
                                wl7Var.p(exc, true);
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
                ((wl7) this.b).getMessagesController().j4.q(this.c, (TLRPC.TL_forumTopic) this.d, false);
                return;
            case 10:
                wl7 wl7Var2 = (wl7) this.b;
                long j9 = this.c;
                ro6 ro6Var2 = (ro6) this.d;
                try {
                    try {
                        wl7Var2.b.executeFast("DELETE FROM channel_admins_v3 WHERE did = " + j9).stepThis().dispose();
                        wl7Var2.b.beginTransaction();
                        SQLitePreparedStatement executeFast4 = wl7Var2.b.executeFast("REPLACE INTO channel_admins_v3 VALUES(?, ?, ?)");
                        while (i < ro6Var2.m()) {
                            try {
                                executeFast4.requery();
                                executeFast4.bindLong(1, j9);
                                executeFast4.bindLong(2, ro6Var2.j(i));
                                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) ro6Var2.n(i);
                                NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(channelParticipant.getObjectSize());
                                channelParticipant.serializeToStream(nativeByteBuffer5);
                                executeFast4.bindByteBuffer(3, nativeByteBuffer5);
                                executeFast4.step();
                                nativeByteBuffer5.reuse();
                                i++;
                            } catch (Exception e7) {
                                exc2 = e7;
                                sQLitePreparedStatement3 = executeFast4;
                                wl7Var2.p(exc2, true);
                                SQLiteDatabase sQLiteDatabase2 = wl7Var2.b;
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
                                SQLiteDatabase sQLiteDatabase3 = wl7Var2.b;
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
                        wl7Var2.b.commitTransaction();
                        SQLiteDatabase sQLiteDatabase4 = wl7Var2.b;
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
                ((wl7) this.b).getMessagesController().m3(this.c, (TLRPC.Chat) this.d);
                return;
            case 12:
                wl7 wl7Var3 = (wl7) this.b;
                long j10 = this.c;
                NativeByteBuffer nativeByteBuffer6 = (NativeByteBuffer) this.d;
                try {
                    try {
                        SQLitePreparedStatement executeFast5 = wl7Var3.b.executeFast("REPLACE INTO pending_tasks VALUES(?, ?)");
                        executeFast5.bindLong(1, j10);
                        executeFast5.bindByteBuffer(2, nativeByteBuffer6);
                        executeFast5.step();
                        executeFast5.dispose();
                    } catch (Exception e9) {
                        wl7Var3.p(e9, true);
                    }
                    return;
                } finally {
                    nativeByteBuffer6.reuse();
                }
            case 13:
                wl7 wl7Var4 = (wl7) this.b;
                File file = (File) this.d;
                long j11 = this.c;
                long elapsedRealtime = SystemClock.elapsedRealtime();
                try {
                    fileInputStream = new FileInputStream(file);
                } catch (Throwable th9) {
                    Throwable th10 = th9;
                    z = false;
                    try {
                        zf4.g(th10, true);
                        wl7.t0.set(false);
                        StringBuilder sb = new StringBuilder("deferred index prewarm ");
                        sb.append(!z ? "read " : "stopped, ");
                        sb.append((j11 / 1024) / 1024);
                        sb.append("MB in ");
                        sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                        sb.append("ms");
                        zf4.b(sb.toString());
                        wl7Var4.a.b(new vk7(wl7Var4, z, b));
                        return;
                    } catch (Throwable th11) {
                        wl7.t0.set(false);
                        throw th11;
                    }
                }
                try {
                    byte[] bArr = new byte[TLObject.FLAG_20];
                    while (a.x && VoIPService.getSharedInstance() == null) {
                        if (fileInputStream.read(bArr) < 0) {
                            z = true;
                            fileInputStream.close();
                            wl7.t0.set(false);
                            StringBuilder sb2 = new StringBuilder("deferred index prewarm ");
                            sb2.append(!z ? "read " : "stopped, ");
                            sb2.append((j11 / 1024) / 1024);
                            sb2.append("MB in ");
                            sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                            sb2.append("ms");
                            zf4.b(sb2.toString());
                            wl7Var4.a.b(new vk7(wl7Var4, z, b));
                            return;
                        }
                    }
                    z = false;
                    fileInputStream.close();
                    wl7.t0.set(false);
                    StringBuilder sb22 = new StringBuilder("deferred index prewarm ");
                    sb22.append(!z ? "read " : "stopped, ");
                    sb22.append((j11 / 1024) / 1024);
                    sb22.append("MB in ");
                    sb22.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                    sb22.append("ms");
                    zf4.b(sb22.toString());
                    wl7Var4.a.b(new vk7(wl7Var4, z, b));
                    return;
                } finally {
                }
            case 14:
                wl7 wl7Var5 = (wl7) this.b;
                long j12 = this.c;
                ly8 ly8Var = (ly8) this.d;
                ArrayList arrayList2 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase5 = wl7Var5.b;
                        Locale locale = Locale.US;
                        sQLiteCursor4 = sQLiteDatabase5.queryFinalized("SELECT data FROM profile_stories_albums WHERE dialog_id = " + j12 + " ORDER BY order_index ASC", new Object[0]);
                        while (sQLiteCursor4.next()) {
                            NativeByteBuffer byteBufferValue2 = sQLiteCursor4.byteBufferValue(0);
                            if (byteBufferValue2 != null) {
                                TL_stories.TL_storyAlbum TLdeserialize = TL_stories.TL_storyAlbum.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                byteBufferValue2.reuse();
                                if (TLdeserialize != null) {
                                    arrayList2.add(sfb.a(TLdeserialize));
                                }
                            }
                        }
                    } catch (Throwable th12) {
                        if (sQLiteCursor4 == null) {
                            throw th12;
                        }
                        sQLiteCursor4.dispose();
                        throw th12;
                    }
                } catch (Exception e10) {
                    wl7Var5.p(e10, true);
                    break;
                }
                sQLiteCursor4.dispose();
                ly8Var.x(arrayList2);
                return;
            case 15:
                wl7 wl7Var6 = (wl7) this.b;
                TLRPC.Message message2 = (TLRPC.Message) this.d;
                long j13 = this.c;
                try {
                    try {
                        wl7Var6.b.beginTransaction();
                        TLRPC.TL_message e0 = wl7Var6.e0(message2.id, j13);
                        u97.a(message2, e0);
                        while (true) {
                            SQLiteDatabase sQLiteDatabase6 = wl7Var6.b;
                            if (i >= 2) {
                                sQLiteDatabase6.commitTransaction();
                                SQLiteDatabase sQLiteDatabase7 = wl7Var6.b;
                                if (sQLiteDatabase7 != null) {
                                    sQLiteDatabase7.commitTransaction();
                                    return;
                                }
                                return;
                            }
                            SQLitePreparedStatement executeFast6 = i == 0 ? sQLiteDatabase6.executeFast("UPDATE messages_v2 SET custom_params = ? WHERE mid = ? AND uid = ?") : sQLiteDatabase6.executeFast("UPDATE messages_topics SET custom_params = ? WHERE mid = ? AND uid = ?");
                            try {
                                executeFast6.requery();
                                NativeByteBuffer c = u97.c(e0);
                                if (c != null) {
                                    executeFast6.bindByteBuffer(1, c);
                                } else {
                                    executeFast6.bindNull(1);
                                }
                                executeFast6.bindInteger(2, message2.id);
                                executeFast6.bindLong(3, j13);
                                executeFast6.step();
                                executeFast6.dispose();
                                if (c != null) {
                                    c.reuse();
                                }
                                i++;
                            } catch (Exception e11) {
                                exc3 = e11;
                                sQLitePreparedStatement2 = executeFast6;
                                wl7Var6.p(exc3, true);
                                SQLiteDatabase sQLiteDatabase8 = wl7Var6.b;
                                if (sQLiteDatabase8 != null) {
                                    sQLiteDatabase8.commitTransaction();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                    return;
                                }
                                return;
                            } catch (Throwable th13) {
                                th3 = th13;
                                sQLitePreparedStatement = executeFast6;
                                SQLiteDatabase sQLiteDatabase9 = wl7Var6.b;
                                if (sQLiteDatabase9 != null) {
                                    sQLiteDatabase9.commitTransaction();
                                }
                                if (sQLitePreparedStatement == null) {
                                    throw th3;
                                }
                                sQLitePreparedStatement.dispose();
                                throw th3;
                            }
                        }
                    } catch (Throwable th14) {
                        th3 = th14;
                    }
                } catch (Exception e12) {
                    exc3 = e12;
                }
            case 16:
                wl7 wl7Var7 = (wl7) this.b;
                long j14 = this.c;
                dv1 dv1Var = (dv1) this.d;
                int[] iArr = new int[1];
                try {
                    try {
                        sQLiteCursor3 = wl7Var7.b.queryFinalized("SELECT MAX(mid) FROM messages_topics WHERE uid = ? AND topic_id = ?", Long.valueOf(wl7Var7.getUserConfig().e()), Long.valueOf(j14));
                        if (sQLiteCursor3.next()) {
                            iArr[0] = sQLiteCursor3.intValue(0);
                        }
                    } catch (Throwable th15) {
                        if (sQLiteCursor3 == null) {
                            throw th15;
                        }
                        sQLiteCursor3.dispose();
                        throw th15;
                    }
                } catch (Exception e13) {
                    wl7Var7.p(e13, true);
                    break;
                }
                sQLiteCursor3.dispose();
                bm.f3(new xe7(dv1Var, iArr, (byte) 28));
                return;
            case 17:
                wl7 wl7Var8 = (wl7) this.b;
                long j15 = this.c;
                ih7 ih7Var = (ih7) this.d;
                int[] iArr2 = new int[1];
                try {
                    try {
                        sQLiteCursor2 = wl7Var8.b.queryFinalized("SELECT MAX(mid) FROM messages_v2 WHERE uid = " + j15, new Object[0]);
                        if (sQLiteCursor2.next()) {
                            iArr2[0] = sQLiteCursor2.intValue(0);
                        }
                    } catch (Throwable th16) {
                        if (sQLiteCursor2 == null) {
                            throw th16;
                        }
                        sQLiteCursor2.dispose();
                        throw th16;
                    }
                } catch (Exception e14) {
                    wl7Var8.p(e14, true);
                    break;
                }
                sQLiteCursor2.dispose();
                bm.f3(new xe7(ih7Var, iArr2, (byte) 19));
                return;
            case 18:
                ((wl7) this.b).getNotificationCenter().k(44, Long.valueOf(this.c), Boolean.TRUE, (TLRPC.TL_updates_channelDifferenceTooLong) this.d);
                return;
            case 19:
                a();
                return;
            case 20:
                wl7 wl7Var9 = (wl7) this.b;
                SparseArray sparseArray = (SparseArray) this.d;
                long j16 = this.c;
                wl7Var9.getClass();
                if (sparseArray.size() != 0) {
                    int min = Math.min(sparseArray.size(), 100);
                    for (int i3 = 0; i3 < min; i3++) {
                        wl7Var9.getNotificationCenter().k(ov7.q1, Long.valueOf(j16), Integer.valueOf(sparseArray.keyAt(i3)), (TLRPC.TL_messageReactions) sparseArray.valueAt(i3));
                    }
                    return;
                }
                return;
            case 21:
                ((NativeInstance) this.b).lambda$onParticipantDescriptionsRequired$2(this.c, (int[]) this.d);
                return;
            case 22:
                ((mx7) this.b).E(this.c, (String) this.d);
                return;
            case 23:
                b();
                return;
            case 24:
                c();
                return;
            case 25:
                ((nsa) this.b).y1.presentFragment(gw1.ca(((xa7) this.d).f1(), this.c));
                return;
            case 26:
                p4b p4bVar = (p4b) this.b;
                u11 u11Var = (u11) this.d;
                long j17 = this.c;
                u11Var.c(false);
                p4bVar.s2((int) j17, p4bVar.getContext(), true);
                return;
            case 27:
                d();
                return;
            case 28:
                e();
                return;
            default:
                ((ncb) this.b).J1((TLRPC.TL_messages_emojiGroups) this.d, this.c);
                return;
        }
    }

    public /* synthetic */ ew6(Object obj, Object obj2, long j, byte b) {
        this.a = b;
        this.b = obj;
        this.d = obj2;
        this.c = j;
    }
}
