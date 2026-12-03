// default package

import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.util.Pair;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;

/* compiled from: r8-map-id-832090d34393f6056ddeaefea1773c1ea5139d267963948ca7a040b2b2d2c056 */
/* loaded from: classes.dex */
public final /* synthetic */ class hd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ hd7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        pj7 pj7Var = (pj7) this.b;
        eu7 eu7Var = (eu7) this.c;
        long j = eu7Var.a;
        try {
            pj7Var.b.executeFast("DELETE FROM story_pushes WHERE uid = " + j).stepThis().dispose();
            SQLitePreparedStatement executeFast = pj7Var.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
            for (Map.Entry entry : eu7Var.c.entrySet()) {
                int intValue = ((Integer) entry.getKey()).intValue();
                long longValue = ((Long) ((Pair) entry.getValue()).first).longValue();
                long longValue2 = ((Long) ((Pair) entry.getValue()).second).longValue();
                executeFast.requery();
                executeFast.bindLong(1, j);
                executeFast.bindInteger(2, intValue);
                executeFast.bindLong(3, longValue);
                String str = eu7Var.b;
                if (str == null) {
                    str = "";
                    eu7Var.b = "";
                }
                executeFast.bindString(4, str);
                executeFast.bindInteger(5, eu7Var.d ? 1 : 0);
                executeFast.bindLong(6, longValue2);
                executeFast.step();
            }
            executeFast.dispose();
        } catch (Exception e) {
            pj7Var.p(e, true);
        }
    }

    private final void b() {
        pj7 pj7Var = (pj7) this.b;
        HashMap hashMap = (HashMap) this.c;
        for (oj7 oj7Var : hashMap.keySet()) {
            Integer num = (Integer) hashMap.get(oj7Var);
            num.getClass();
            try {
                SQLiteDatabase sQLiteDatabase = pj7Var.b;
                Locale locale = Locale.US;
                long j = oj7Var.a;
                long j2 = oj7Var.b;
                sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j + " AND topic_id = " + j2 + "), " + num + ") WHERE did = " + j + " AND topic_id = " + j2).stepThis().dispose();
            } catch (SQLiteException e) {
                pj7Var.p(e, true);
            }
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:290:0x0431, code lost:
    
        if (r8 == null) goto L241;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:165:0x0362  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x0367  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x037f  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0384  */
    /* JADX WARN: Removed duplicated region for block: B:180:0x0389  */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v11 */
    /* JADX WARN: Type inference failed for: r11v13 */
    /* JADX WARN: Type inference failed for: r11v14 */
    /* JADX WARN: Type inference failed for: r11v15, types: [org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$ChatFull] */
    /* JADX WARN: Type inference failed for: r11v2, types: [int] */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r11v4 */
    /* JADX WARN: Type inference failed for: r3v11, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r4v9, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r5v10 */
    /* JADX WARN: Type inference failed for: r5v11, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v12 */
    /* JADX WARN: Type inference failed for: r8v20 */
    /* JADX WARN: Type inference failed for: r8v21, types: [int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r8v30 */
    /* JADX WARN: Type inference failed for: r8v32 */
    /* JADX WARN: Type inference failed for: r8v36 */
    /* JADX WARN: Type inference failed for: r8v55 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        byte b;
        int i;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        SQLiteCursor queryFinalized;
        TLRPC.TL_chatFull tL_chatFull;
        NativeByteBuffer byteBufferValue;
        int i2 = 7;
        SQLiteCursor sQLiteCursor2 = null;
        r8 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r8 = null;
        r8 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r8 = null;
        SQLiteCursor sQLiteCursor3 = null;
        ?? r8 = 0;
        int i3 = 2;
        byte b2 = 1;
        int i4 = 0;
        switch (this.a) {
            case 0:
                ah7 ah7Var = (ah7) this.b;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.c;
                ah7Var.k4(updates_channeldifference.users, false);
                ah7Var.d4(updates_channeldifference.chats, false);
                return;
            case 1:
                ah7 ah7Var2 = (ah7) this.b;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.c;
                ah7Var2.q(tL_help_promoData.pending_suggestions, tL_help_promoData.dismissed_suggestions, tL_help_promoData.custom_pending_suggestion);
                return;
            case 2:
                ah7 ah7Var3 = (ah7) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                ah7Var3.k4(updates.users, false);
                ah7Var3.d4(updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList = updates.chats;
                if (arrayList == null || arrayList.isEmpty()) {
                    ah7Var3.getNotificationCenter().k(30, new Object[0]);
                    return;
                } else {
                    ah7Var3.getNotificationCenter().k(29, Long.valueOf(updates.chats.get(0).id));
                    return;
                }
            case 3:
                ah7 ah7Var4 = (ah7) this.b;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.c;
                ah7Var4.k4(tL_channels_sendAsPeers.users, false);
                ah7Var4.d4(tL_channels_sendAsPeers.chats, false);
                return;
            case 4:
                qic qicVar = (qic) this.b;
                Runnable runnable = (Runnable) this.c;
                if (qicVar != null) {
                    qicVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 5:
                ah7 ah7Var5 = (ah7) this.b;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) this.c;
                ah7Var5.getClass();
                ah7Var5.k4(messages_sponsoredmessages.users, false);
                ah7Var5.d4(messages_sponsoredmessages.chats, false);
                return;
            case 6:
                ah7 ah7Var6 = (ah7) this.b;
                ((lm7) this.c).a(ah7Var6.P4);
                ah7Var6.O4 = false;
                return;
            case 7:
                ((fq2) this.b).a(0, (TLRPC.TL_error) this.c);
                return;
            case 8:
                ba2 ba2Var = (ba2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (ba2Var != null) {
                    ba2Var.a(tL_error);
                    return;
                }
                return;
            case 9:
                mv2 mv2Var = (mv2) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                if (mv2Var != null) {
                    mv2Var.accept(user);
                    return;
                }
                return;
            case 10:
                ah7 ah7Var7 = (ah7) this.b;
                u87 u87Var = (u87) this.c;
                long B0 = u87.B0(u87Var.k);
                int f1 = u87Var.f1();
                bm6 bm6Var = ah7Var7.C0;
                ArrayList arrayList2 = (ArrayList) bm6Var.f(B0);
                if (arrayList2 == null) {
                    arrayList2 = en4.s(bm6Var, B0);
                }
                if (arrayList2.contains(Integer.valueOf(f1))) {
                    return;
                }
                arrayList2.add(Integer.valueOf(f1));
                return;
            case 11:
                ah7 ah7Var8 = (ah7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] d2 = ah7Var8.getMessagesStorage().d2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (d2 != null) {
                    pl.e3(new kl6((Object) ah7Var8, (Object) d2, (Object) tL_updateMessageID, (byte) 18));
                    return;
                }
                return;
            case 12:
                ug7 ug7Var = (ug7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ug7Var.c = false;
                ug7Var.d = true;
                if (tLObject instanceof TL_account.TL_savedMusicIds) {
                    ug7Var.b.addAll(((TL_account.TL_savedMusicIds) tLObject).ids);
                }
                es7.f(ug7Var.a).k(es7.W3, new Object[0]);
                return;
            case 13:
                pj7 pj7Var = (pj7) this.b;
                kg2 kg2Var = (kg2) this.c;
                try {
                    try {
                        ArrayList arrayList3 = new ArrayList();
                        ?? r5 = 0;
                        ?? queryFinalized2 = pj7Var.b.queryFinalized("SELECT data FROM gift_themes", new Object[0]);
                        while (queryFinalized2.next()) {
                            try {
                                ?? byteBufferValue2 = queryFinalized2.byteBufferValue(r5);
                                if (byteBufferValue2 != 0) {
                                    TLRPC.ChatTheme TLdeserialize = TLRPC.ChatTheme.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r5), r5);
                                    byteBufferValue2.reuse();
                                    if (TLdeserialize instanceof TLRPC.TL_chatThemeUniqueGift) {
                                        arrayList3.add((TLRPC.TL_chatThemeUniqueGift) TLdeserialize);
                                    }
                                }
                                r5 = 0;
                            } catch (SQLiteException e) {
                                e = e;
                                sQLiteCursor2 = queryFinalized2;
                                pj7Var.p(e, true);
                                break;
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor2 = queryFinalized2;
                                ve4.g(e, true);
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                pl.e3(new pf7(kg2Var, (byte) 2));
                                return;
                            } catch (Throwable th) {
                                th = th;
                                sQLiteCursor2 = queryFinalized2;
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                throw th;
                            }
                        }
                        queryFinalized2.dispose();
                        pl.e3(new hd7(kg2Var, arrayList3, (byte) 16));
                        return;
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (SQLiteException e3) {
                    e = e3;
                    sQLiteCursor2 = null;
                } catch (Exception e4) {
                    e = e4;
                    sQLiteCursor2 = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor2 = null;
                }
            case 14:
                ((bf7) this.b).a(((int[]) this.c)[0]);
                return;
            case 15:
                pj7 pj7Var2 = (pj7) this.b;
                SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.c;
                while (true) {
                    try {
                        Thread.sleep(50L);
                        boolean j = pj7Var2.j();
                        synchronized (pj7Var2.V) {
                            if (pj7Var2.W != sQLiteDatabase3) {
                                return;
                            }
                            if (!j) {
                                try {
                                    sQLiteDatabase3.interrupt();
                                } catch (Throwable unused) {
                                }
                            }
                        }
                    } catch (InterruptedException unused2) {
                        return;
                    }
                }
            case 16:
                ((kg2) this.b).a((ArrayList) this.c);
                return;
            case 17:
                pj7 pj7Var3 = (pj7) this.b;
                sa saVar = (sa) this.c;
                try {
                    try {
                        pj7Var3.b.beginTransaction();
                        String[] strArr = {"messages_v2", "messages_topics"};
                        int i5 = 0;
                        i = 0;
                        while (i5 < i3) {
                            try {
                                String str = strArr[i5];
                                ArrayList arrayList4 = new ArrayList();
                                ArrayList arrayList5 = new ArrayList();
                                SQLiteCursor queryFinalized3 = pj7Var3.b.queryFinalized("SELECT mid, uid, custom_params FROM " + str + " WHERE custom_params IS NOT NULL", new Object[i4]);
                                while (queryFinalized3.next()) {
                                    try {
                                        try {
                                            NativeByteBuffer byteBufferValue3 = queryFinalized3.byteBufferValue(i3);
                                            if (byteBufferValue3 != null) {
                                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                                r77.b(tL_message, byteBufferValue3);
                                                byteBufferValue3.reuse();
                                                if (tL_message.voiceTranscriptionLocal) {
                                                    tL_message.voiceTranscription = r8;
                                                    tL_message.voiceTranscriptionWords = r8;
                                                    tL_message.voiceTranscriptionLocal = i4;
                                                    tL_message.voiceTranscriptionOpen = i4;
                                                    tL_message.voiceTranscriptionFinal = i4;
                                                    tL_message.voiceTranscriptionId = 0L;
                                                    long intValue = queryFinalized3.intValue(i4 == true ? 1 : 0);
                                                    long longValue = queryFinalized3.longValue(1);
                                                    b = i4 == true ? 1 : 0;
                                                    try {
                                                        long[] jArr = new long[2];
                                                        jArr[b] = intValue;
                                                        jArr[1] = longValue;
                                                        arrayList4.add(jArr);
                                                        arrayList5.add(tL_message);
                                                        i4 = b;
                                                        r8 = 0;
                                                        i3 = 2;
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        sQLiteCursor = queryFinalized3;
                                                        sQLitePreparedStatement = null;
                                                        try {
                                                            pj7Var3.p(e, true);
                                                            sQLiteDatabase2 = pj7Var3.b;
                                                            if (sQLiteDatabase2 != null) {
                                                                sQLiteDatabase2.commitTransaction();
                                                            }
                                                            if (sQLiteCursor != null) {
                                                                sQLiteCursor.dispose();
                                                            }
                                                            if (sQLitePreparedStatement != null) {
                                                                sQLitePreparedStatement.dispose();
                                                            }
                                                            pl.e3(new oi7(saVar, i, b));
                                                            return;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            sQLiteDatabase = pj7Var3.b;
                                                            if (sQLiteDatabase != null) {
                                                                sQLiteDatabase.commitTransaction();
                                                            }
                                                            if (sQLiteCursor != null) {
                                                                sQLiteCursor.dispose();
                                                            }
                                                            if (sQLitePreparedStatement != null) {
                                                                sQLitePreparedStatement.dispose();
                                                            }
                                                            throw th;
                                                        }
                                                    }
                                                } else {
                                                    continue;
                                                }
                                            }
                                        } catch (Throwable th5) {
                                            th = th5;
                                            sQLiteCursor = queryFinalized3;
                                            sQLitePreparedStatement = null;
                                            sQLiteDatabase = pj7Var3.b;
                                            if (sQLiteDatabase != null) {
                                            }
                                            if (sQLiteCursor != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e6) {
                                        e = e6;
                                        b = i4 == true ? 1 : 0;
                                    }
                                }
                                b = i4 == true ? 1 : 0;
                                queryFinalized3.dispose();
                                try {
                                    SQLitePreparedStatement executeFast = pj7Var3.b.executeFast("UPDATE " + str + " SET custom_params = ? WHERE mid = ? AND uid = ?");
                                    for (int i6 = b; i6 < arrayList4.size(); i6++) {
                                        try {
                                            executeFast.requery();
                                            NativeByteBuffer c = r77.c((TLRPC.Message) arrayList5.get(i6));
                                            if (c != null) {
                                                executeFast.bindByteBuffer(1, c);
                                            } else {
                                                executeFast.bindNull(1);
                                            }
                                            executeFast.bindInteger(2, (int) ((long[]) arrayList4.get(i6))[b]);
                                            executeFast.bindLong(3, ((long[]) arrayList4.get(i6))[1]);
                                            executeFast.step();
                                            if (c != null) {
                                                c.reuse();
                                            }
                                        } catch (Exception e7) {
                                            e = e7;
                                            sQLitePreparedStatement = executeFast;
                                            sQLiteCursor = null;
                                            pj7Var3.p(e, true);
                                            sQLiteDatabase2 = pj7Var3.b;
                                            if (sQLiteDatabase2 != null) {
                                            }
                                            if (sQLiteCursor != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            pl.e3(new oi7(saVar, i, b));
                                            return;
                                        } catch (Throwable th6) {
                                            th = th6;
                                            sQLitePreparedStatement = executeFast;
                                            sQLiteCursor = null;
                                            sQLiteDatabase = pj7Var3.b;
                                            if (sQLiteDatabase != null) {
                                            }
                                            if (sQLiteCursor != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            throw th;
                                        }
                                    }
                                    executeFast.dispose();
                                    if (str.equals("messages_v2")) {
                                        i = arrayList4.size();
                                    }
                                    i5++;
                                    i4 = b;
                                    r8 = 0;
                                    i3 = 2;
                                } catch (Exception e8) {
                                    e = e8;
                                    sQLiteCursor = null;
                                    sQLitePreparedStatement = null;
                                    pj7Var3.p(e, true);
                                    sQLiteDatabase2 = pj7Var3.b;
                                    if (sQLiteDatabase2 != null) {
                                    }
                                    if (sQLiteCursor != null) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    pl.e3(new oi7(saVar, i, b));
                                    return;
                                }
                            } catch (Exception e9) {
                                e = e9;
                                b = i4;
                            }
                        }
                        b = i4;
                        SQLiteDatabase sQLiteDatabase4 = pj7Var3.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                    } catch (Exception e10) {
                        e = e10;
                        b = 0;
                        i = 0;
                    }
                    pl.e3(new oi7(saVar, i, b));
                    return;
                } catch (Throwable th7) {
                    th = th7;
                    sQLiteCursor = null;
                }
            case 18:
                pj7 pj7Var4 = (pj7) this.b;
                TLRPC.ChatParticipants chatParticipants = (TLRPC.ChatParticipants) this.c;
                try {
                    try {
                        queryFinalized = pj7Var4.b.queryFinalized("SELECT info, pinned, online, inviter FROM chat_settings_v2 WHERE uid = " + chatParticipants.chat_id, new Object[0]);
                    } catch (Exception e11) {
                        e = e11;
                    }
                } catch (Throwable th8) {
                    th = th8;
                }
                try {
                    if (!queryFinalized.next() || (byteBufferValue = queryFinalized.byteBufferValue(0)) == null) {
                        tL_chatFull = 0;
                    } else {
                        TLRPC.ChatFull TLdeserialize2 = TLRPC.ChatFull.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                        TLdeserialize2.pinned_msg_id = queryFinalized.intValue(1);
                        TLdeserialize2.online_count = queryFinalized.intValue(2);
                        TLdeserialize2.inviterId = queryFinalized.longValue(3);
                        tL_chatFull = TLdeserialize2;
                    }
                    queryFinalized.dispose();
                    if (tL_chatFull instanceof TLRPC.TL_chatFull) {
                        tL_chatFull.participants = chatParticipants;
                        pl.e3(new rh7(pj7Var4, tL_chatFull, b2));
                        SQLitePreparedStatement executeFast2 = pj7Var4.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(tL_chatFull.getObjectSize());
                        tL_chatFull.serializeToStream(nativeByteBuffer);
                        executeFast2.bindLong(1, tL_chatFull.id);
                        executeFast2.bindByteBuffer(2, nativeByteBuffer);
                        executeFast2.bindInteger(3, tL_chatFull.pinned_msg_id);
                        executeFast2.bindInteger(4, tL_chatFull.online_count);
                        executeFast2.bindLong(5, tL_chatFull.inviterId);
                        executeFast2.bindInteger(6, tL_chatFull.invitesCount);
                        executeFast2.bindInteger(7, tL_chatFull.participants_count);
                        executeFast2.step();
                        executeFast2.dispose();
                        nativeByteBuffer.reuse();
                        return;
                    }
                    return;
                } catch (Exception e12) {
                    e = e12;
                    sQLiteCursor3 = queryFinalized;
                    pj7Var4.p(e, true);
                    if (sQLiteCursor3 != null) {
                        sQLiteCursor3.dispose();
                        return;
                    }
                    return;
                } catch (Throwable th9) {
                    th = th9;
                    sQLiteCursor3 = queryFinalized;
                    if (sQLiteCursor3 != null) {
                        sQLiteCursor3.dispose();
                    }
                    throw th;
                }
            case 19:
                ((pj7) this.b).getMessagesController().Z3((TLRPC.TL_updates) this.c, false);
                return;
            case 20:
                myb mybVar = (myb) this.b;
                ti7 ti7Var = (ti7) this.c;
                nyb.a(mybVar);
                ti7Var.run();
                return;
            case 21:
                ((pj7) this.b).D((gg7) this.c);
                return;
            case 22:
                ((zu1) this.b).a(((int[]) this.c)[0]);
                return;
            case 23:
                pj7 pj7Var5 = (pj7) this.b;
                List<TLRPC.ChatTheme> list = (List) this.c;
                try {
                    try {
                        try {
                            sQLitePreparedStatement3 = pj7Var5.b.executeFast("REPLACE INTO gift_themes VALUES(?, ?)");
                            for (TLRPC.ChatTheme chatTheme : list) {
                                if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                                    TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) chatTheme;
                                    sQLitePreparedStatement3.requery();
                                    sQLitePreparedStatement3.bindString(1, tL_chatThemeUniqueGift.gift.slug);
                                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_chatThemeUniqueGift.getObjectSize());
                                    tL_chatThemeUniqueGift.serializeToStream(nativeByteBuffer2);
                                    sQLitePreparedStatement3.bindByteBuffer(2, nativeByteBuffer2);
                                    nativeByteBuffer2.reuse();
                                    sQLitePreparedStatement3.step();
                                }
                            }
                            sQLitePreparedStatement3.dispose();
                            return;
                        } catch (Throwable th10) {
                            if (sQLitePreparedStatement3 != null) {
                                sQLitePreparedStatement3.dispose();
                            }
                            throw th10;
                        }
                    } catch (Exception e13) {
                        ve4.g(e13, true);
                        if (sQLitePreparedStatement3 != null) {
                            sQLitePreparedStatement3.dispose();
                            return;
                        }
                        return;
                    }
                } catch (SQLiteException e14) {
                    pj7Var5.p(e14, true);
                    if (sQLitePreparedStatement3 == null) {
                        return;
                    }
                    sQLitePreparedStatement3.dispose();
                    return;
                }
            case 24:
                ((h71) this.b).a((kj7) this.c);
                return;
            case 25:
                pj7 pj7Var6 = (pj7) this.b;
                String str2 = (String) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = pj7Var6.b.executeFast("DELETE FROM onchain_offer_intents WHERE slug = ?");
                        sQLitePreparedStatement2.bindString(1, str2);
                        sQLitePreparedStatement2.step();
                    } catch (Exception e15) {
                        pj7Var6.p(e15, true);
                        if (sQLitePreparedStatement2 == null) {
                            return;
                        }
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                } catch (Throwable th11) {
                    if (sQLitePreparedStatement2 != null) {
                        sQLitePreparedStatement2.dispose();
                    }
                    throw th11;
                }
            case 26:
                a();
                return;
            case 27:
                b();
                return;
            case 28:
                wx2 wx2Var = (wx2) this.b;
                Context context = (Context) this.c;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new ik(wx2Var, (byte) 10), intentFilter);
                return;
            default:
                ik ikVar = (ik) this.b;
                Context context2 = (Context) this.c;
                wx2 wx2Var2 = (wx2) ikVar.b;
                ConnectivityManager connectivityManager = (ConnectivityManager) context2.getSystemService("connectivity");
                if (connectivityManager != null) {
                    try {
                        NetworkInfo activeNetworkInfo = connectivityManager.getActiveNetworkInfo();
                        if (activeNetworkInfo != null && activeNetworkInfo.isConnected()) {
                            int type = activeNetworkInfo.getType();
                            if (type != 0) {
                                if (type != 1) {
                                    if (type != 4 && type != 5) {
                                        if (type != 6) {
                                            if (type != 9) {
                                                i2 = 8;
                                            }
                                        }
                                        i2 = 5;
                                    }
                                }
                                i2 = 2;
                            }
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    i2 = 3;
                                    break;
                                case 3:
                                case 4:
                                case 5:
                                case 6:
                                case 7:
                                case 8:
                                case 9:
                                case 10:
                                case 11:
                                case 12:
                                case 14:
                                case 15:
                                case 17:
                                    i2 = 4;
                                    break;
                                case 13:
                                    i2 = 5;
                                    break;
                                case 16:
                                case 19:
                                default:
                                    i2 = 6;
                                    break;
                                case 18:
                                    i2 = 2;
                                    break;
                                case 20:
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        i2 = 9;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            i2 = 1;
                        }
                    } catch (SecurityException unused3) {
                    }
                    if (Build.VERSION.SDK_INT >= 31 || i2 != 5) {
                        wx2Var2.i(i2);
                        return;
                    } else {
                        vy.i(context2, wx2Var2);
                        return;
                    }
                }
                i2 = 0;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                wx2Var2.i(i2);
                return;
        }
    }
}
