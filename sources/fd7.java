// default package

import android.util.Pair;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class fd7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ fd7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        ak7 ak7Var = (ak7) this.b;
        String str = (String) this.c;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                sQLitePreparedStatement = ak7Var.b.executeFast("DELETE FROM onchain_offer_intents WHERE slug = ?");
                sQLitePreparedStatement.bindString(1, str);
                sQLitePreparedStatement.step();
                sQLitePreparedStatement.dispose();
            } catch (Exception e) {
                ak7Var.p(e, true);
                if (sQLitePreparedStatement != null) {
                    sQLitePreparedStatement.dispose();
                }
            }
        } catch (Throwable th) {
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:253:0x041c, code lost:
    
        if (r6 == null) goto L206;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:129:0x034d  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0352  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x0357  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x036a  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x036f  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0374  */
    /* JADX WARN: Type inference failed for: r3v4, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r4v8, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v13 */
    /* JADX WARN: Type inference failed for: r6v23 */
    /* JADX WARN: Type inference failed for: r6v24, types: [int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r6v33 */
    /* JADX WARN: Type inference failed for: r6v35 */
    /* JADX WARN: Type inference failed for: r6v39 */
    /* JADX WARN: Type inference failed for: r6v56 */
    /* JADX WARN: Type inference failed for: r9v0 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v13 */
    /* JADX WARN: Type inference failed for: r9v14 */
    /* JADX WARN: Type inference failed for: r9v15, types: [org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$ChatFull] */
    /* JADX WARN: Type inference failed for: r9v2, types: [int] */
    /* JADX WARN: Type inference failed for: r9v22 */
    /* JADX WARN: Type inference failed for: r9v3, types: [boolean] */
    /* JADX WARN: Type inference failed for: r9v4 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b;
        int i;
        SQLiteCursor sQLiteCursor;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        String str;
        ArrayList arrayList;
        ArrayList arrayList2;
        SQLiteCursor queryFinalized;
        TLRPC.TL_chatFull tL_chatFull;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2 = null;
        r6 = null;
        r6 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r6 = null;
        SQLiteCursor sQLiteCursor3 = null;
        ?? r6 = 0;
        int i2 = 2;
        byte b2 = 1;
        int i3 = 0;
        switch (this.a) {
            case 0:
                ((kh7) this.b).W2((TLRPC.TL_help_appConfig) this.c);
                return;
            case 1:
                kh7 kh7Var = (kh7) this.b;
                xc5 xc5Var = (xc5) this.c;
                if (xc5Var != null) {
                    xc5Var.run();
                }
                kh7Var.getNotificationCenter().k(2, 2);
                kh7Var.getNotificationCenter().k(42, new Object[0]);
                return;
            case 2:
                kh7 kh7Var2 = (kh7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                kh7Var2.k4(tL_channels_channelParticipant.users, false);
                kh7Var2.d4(tL_channels_channelParticipant.chats, false);
                return;
            case 3:
                kh7 kh7Var3 = (kh7) this.b;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.c;
                kh7Var3.k4(updates_channeldifference.users, false);
                kh7Var3.d4(updates_channeldifference.chats, false);
                return;
            case 4:
                kh7 kh7Var4 = (kh7) this.b;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.c;
                kh7Var4.q(tL_help_promoData.pending_suggestions, tL_help_promoData.dismissed_suggestions, tL_help_promoData.custom_pending_suggestion);
                return;
            case 5:
                kh7 kh7Var5 = (kh7) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                kh7Var5.k4(updates.users, false);
                kh7Var5.d4(updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList3 = updates.chats;
                if (arrayList3 == null || arrayList3.isEmpty()) {
                    kh7Var5.getNotificationCenter().k(32, new Object[0]);
                    return;
                } else {
                    kh7Var5.getNotificationCenter().k(31, Long.valueOf(updates.chats.get(0).id));
                    return;
                }
            case 6:
                fkc fkcVar = (fkc) this.b;
                Runnable runnable = (Runnable) this.c;
                if (fkcVar != null) {
                    fkcVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 7:
                kh7 kh7Var6 = (kh7) this.b;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) this.c;
                kh7Var6.getClass();
                kh7Var6.k4(messages_sponsoredmessages.users, false);
                kh7Var6.d4(messages_sponsoredmessages.chats, false);
                return;
            case 8:
                kh7 kh7Var7 = (kh7) this.b;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.c;
                kh7Var7.k4(tL_channels_sendAsPeers.users, false);
                kh7Var7.d4(tL_channels_sendAsPeers.chats, false);
                return;
            case 9:
                aa2 aa2Var = (aa2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (aa2Var != null) {
                    aa2Var.a(tL_error);
                    return;
                }
                return;
            case 10:
                ((fq2) this.b).a(0, (TLRPC.TL_error) this.c);
                return;
            case 11:
                kh7 kh7Var8 = (kh7) this.b;
                ((wm7) this.c).a(kh7Var8.P4);
                kh7Var8.O4 = false;
                return;
            case 12:
                lv2 lv2Var = (lv2) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                if (lv2Var != null) {
                    lv2Var.accept(user);
                    return;
                }
                return;
            case 13:
                ConnectionsManager connectionsManager = (ConnectionsManager) this.b;
                connectionsManager.sendRequest((TLRPC.TL_auth_logOut) this.c, new p55(connectionsManager, (byte) 11));
                return;
            case 14:
                kh7 kh7Var9 = (kh7) this.b;
                e97 e97Var = (e97) this.c;
                long B0 = e97.B0(e97Var.k);
                int f1 = e97Var.f1();
                lm6 lm6Var = kh7Var9.C0;
                ArrayList arrayList4 = (ArrayList) lm6Var.f(B0);
                if (arrayList4 == null) {
                    arrayList4 = tg4.t(lm6Var, B0);
                }
                if (arrayList4.contains(Integer.valueOf(f1))) {
                    return;
                }
                arrayList4.add(Integer.valueOf(f1));
                return;
            case 15:
                eh7 eh7Var = (eh7) this.b;
                TLObject tLObject = (TLObject) this.c;
                eh7Var.c = false;
                eh7Var.d = true;
                if (tLObject instanceof TL_account.TL_savedMusicIds) {
                    eh7Var.b.addAll(((TL_account.TL_savedMusicIds) tLObject).ids);
                }
                rt7.f(eh7Var.a).k(rt7.Y3, new Object[0]);
                return;
            case 16:
                ak7 ak7Var = (ak7) this.b;
                jg2 jg2Var = (jg2) this.c;
                try {
                    try {
                        ArrayList arrayList5 = new ArrayList();
                        ?? r5 = 0;
                        ?? queryFinalized2 = ak7Var.b.queryFinalized("SELECT data FROM gift_themes", new Object[0]);
                        while (queryFinalized2.next()) {
                            try {
                                ?? byteBufferValue2 = queryFinalized2.byteBufferValue(r5);
                                if (byteBufferValue2 != 0) {
                                    TLRPC.ChatTheme TLdeserialize = TLRPC.ChatTheme.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r5), r5);
                                    byteBufferValue2.reuse();
                                    if (TLdeserialize instanceof TLRPC.TL_chatThemeUniqueGift) {
                                        arrayList5.add((TLRPC.TL_chatThemeUniqueGift) TLdeserialize);
                                    }
                                }
                                r5 = 0;
                            } catch (SQLiteException e) {
                                e = e;
                                sQLiteCursor2 = queryFinalized2;
                                ak7Var.p(e, true);
                                break;
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor2 = queryFinalized2;
                                ef4.g(e, true);
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                pl.e3(new ob7(jg2Var, (byte) 3));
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
                        pl.e3(new fd7(jg2Var, arrayList5, (byte) 19));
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
            case 17:
                ((lf7) this.b).a(((int[]) this.c)[0]);
                return;
            case 18:
                ak7 ak7Var2 = (ak7) this.b;
                SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.c;
                while (true) {
                    try {
                        Thread.sleep(50L);
                        boolean j = ak7Var2.j();
                        synchronized (ak7Var2.V) {
                            if (ak7Var2.W != sQLiteDatabase3) {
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
            case 19:
                ((jg2) this.b).a((ArrayList) this.c);
                return;
            case 20:
                ak7 ak7Var3 = (ak7) this.b;
                sa saVar = (sa) this.c;
                try {
                    try {
                        ak7Var3.b.beginTransaction();
                        String[] strArr = {"messages_v2", "messages_topics"};
                        int i4 = 0;
                        i = 0;
                        while (i4 < i2) {
                            try {
                                str = strArr[i4];
                                arrayList = new ArrayList();
                                arrayList2 = new ArrayList();
                                SQLiteCursor queryFinalized3 = ak7Var3.b.queryFinalized("SELECT mid, uid, custom_params FROM " + str + " WHERE custom_params IS NOT NULL", new Object[i3]);
                                while (queryFinalized3.next()) {
                                    try {
                                        try {
                                            NativeByteBuffer byteBufferValue3 = queryFinalized3.byteBufferValue(i2);
                                            if (byteBufferValue3 != null) {
                                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                                b87.b(tL_message, byteBufferValue3);
                                                byteBufferValue3.reuse();
                                                if (tL_message.voiceTranscriptionLocal) {
                                                    tL_message.voiceTranscription = r6;
                                                    tL_message.voiceTranscriptionWords = r6;
                                                    tL_message.voiceTranscriptionLocal = i3;
                                                    tL_message.voiceTranscriptionOpen = i3;
                                                    tL_message.voiceTranscriptionFinal = i3;
                                                    tL_message.voiceTranscriptionId = 0L;
                                                    long intValue = queryFinalized3.intValue(i3 == true ? 1 : 0);
                                                    long longValue = queryFinalized3.longValue(1);
                                                    b = i3 == true ? 1 : 0;
                                                    try {
                                                        long[] jArr = new long[2];
                                                        jArr[b] = intValue;
                                                        jArr[1] = longValue;
                                                        arrayList.add(jArr);
                                                        arrayList2.add(tL_message);
                                                        i3 = b;
                                                        r6 = 0;
                                                        i2 = 2;
                                                    } catch (Exception e5) {
                                                        e = e5;
                                                        sQLiteCursor = queryFinalized3;
                                                        sQLitePreparedStatement = null;
                                                        try {
                                                            ak7Var3.p(e, true);
                                                            sQLiteDatabase2 = ak7Var3.b;
                                                            if (sQLiteDatabase2 != null) {
                                                            }
                                                            if (sQLiteCursor != null) {
                                                            }
                                                            if (sQLitePreparedStatement != null) {
                                                            }
                                                            pl.e3(new yi7(saVar, i, b));
                                                            return;
                                                        } catch (Throwable th4) {
                                                            th = th4;
                                                            sQLiteDatabase = ak7Var3.b;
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
                                            sQLiteDatabase = ak7Var3.b;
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
                                        b = i3 == true ? 1 : 0;
                                    }
                                }
                                b = i3 == true ? 1 : 0;
                                queryFinalized3.dispose();
                            } catch (Exception e7) {
                                e = e7;
                                b = i3;
                            }
                            try {
                                SQLitePreparedStatement executeFast = ak7Var3.b.executeFast("UPDATE " + str + " SET custom_params = ? WHERE mid = ? AND uid = ?");
                                for (int i5 = b; i5 < arrayList.size(); i5++) {
                                    try {
                                        executeFast.requery();
                                        NativeByteBuffer c = b87.c((TLRPC.Message) arrayList2.get(i5));
                                        if (c != null) {
                                            executeFast.bindByteBuffer(1, c);
                                        } else {
                                            executeFast.bindNull(1);
                                        }
                                        executeFast.bindInteger(2, (int) ((long[]) arrayList.get(i5))[b]);
                                        executeFast.bindLong(3, ((long[]) arrayList.get(i5))[1]);
                                        executeFast.step();
                                        if (c != null) {
                                            c.reuse();
                                        }
                                    } catch (Exception e8) {
                                        e = e8;
                                        sQLitePreparedStatement = executeFast;
                                        sQLiteCursor = null;
                                        ak7Var3.p(e, true);
                                        sQLiteDatabase2 = ak7Var3.b;
                                        if (sQLiteDatabase2 != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        pl.e3(new yi7(saVar, i, b));
                                        return;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        sQLitePreparedStatement = executeFast;
                                        sQLiteCursor = null;
                                        sQLiteDatabase = ak7Var3.b;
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
                                    i = arrayList.size();
                                }
                                i4++;
                                i3 = b;
                                r6 = 0;
                                i2 = 2;
                            } catch (Exception e9) {
                                e = e9;
                                sQLiteCursor = null;
                                sQLitePreparedStatement = null;
                                ak7Var3.p(e, true);
                                sQLiteDatabase2 = ak7Var3.b;
                                if (sQLiteDatabase2 != null) {
                                    sQLiteDatabase2.commitTransaction();
                                }
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                pl.e3(new yi7(saVar, i, b));
                                return;
                            }
                        }
                        b = i3;
                        SQLiteDatabase sQLiteDatabase4 = ak7Var3.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                    } catch (Throwable th7) {
                        th = th7;
                        sQLiteCursor = null;
                    }
                } catch (Exception e10) {
                    e = e10;
                    b = 0;
                    i = 0;
                }
                pl.e3(new yi7(saVar, i, b));
                return;
            case 21:
                ak7 ak7Var4 = (ak7) this.b;
                TLRPC.ChatParticipants chatParticipants = (TLRPC.ChatParticipants) this.c;
                try {
                    try {
                        queryFinalized = ak7Var4.b.queryFinalized("SELECT info, pinned, online, inviter FROM chat_settings_v2 WHERE uid = " + chatParticipants.chat_id, new Object[0]);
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
                        pl.e3(new ci7(ak7Var4, tL_chatFull, b2));
                        SQLitePreparedStatement executeFast2 = ak7Var4.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                    ak7Var4.p(e, true);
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
            case 22:
                ((ak7) this.b).getMessagesController().Z3((TLRPC.TL_updates) this.c, false);
                return;
            case 23:
                c0c c0cVar = (c0c) this.b;
                dj7 dj7Var = (dj7) this.c;
                d0c.a(c0cVar);
                dj7Var.run();
                return;
            case 24:
                ((ak7) this.b).D((qg7) this.c);
                return;
            case 25:
                ((yu1) this.b).a(((int[]) this.c)[0]);
                return;
            case 26:
                ak7 ak7Var5 = (ak7) this.b;
                List<TLRPC.ChatTheme> list = (List) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = ak7Var5.b.executeFast("REPLACE INTO gift_themes VALUES(?, ?)");
                        for (TLRPC.ChatTheme chatTheme : list) {
                            if (chatTheme instanceof TLRPC.TL_chatThemeUniqueGift) {
                                TLRPC.TL_chatThemeUniqueGift tL_chatThemeUniqueGift = (TLRPC.TL_chatThemeUniqueGift) chatTheme;
                                sQLitePreparedStatement2.requery();
                                sQLitePreparedStatement2.bindString(1, tL_chatThemeUniqueGift.gift.slug);
                                NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(tL_chatThemeUniqueGift.getObjectSize());
                                tL_chatThemeUniqueGift.serializeToStream(nativeByteBuffer2);
                                sQLitePreparedStatement2.bindByteBuffer(2, nativeByteBuffer2);
                                nativeByteBuffer2.reuse();
                                sQLitePreparedStatement2.step();
                            }
                        }
                        sQLitePreparedStatement2.dispose();
                        return;
                    } catch (Throwable th10) {
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th10;
                    }
                } catch (SQLiteException e13) {
                    ak7Var5.p(e13, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                } catch (Exception e14) {
                    ef4.g(e14, true);
                    if (sQLitePreparedStatement2 != null) {
                        sQLitePreparedStatement2.dispose();
                        return;
                    }
                    return;
                }
            case 27:
                ((h71) this.b).a((vj7) this.c);
                return;
            case 28:
                a();
                return;
            default:
                ak7 ak7Var6 = (ak7) this.b;
                pv7 pv7Var = (pv7) this.c;
                long j2 = pv7Var.a;
                try {
                    ak7Var6.b.executeFast("DELETE FROM story_pushes WHERE uid = " + j2).stepThis().dispose();
                    SQLitePreparedStatement executeFast3 = ak7Var6.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
                    for (Map.Entry entry : pv7Var.c.entrySet()) {
                        int intValue2 = ((Integer) entry.getKey()).intValue();
                        long longValue2 = ((Long) ((Pair) entry.getValue()).first).longValue();
                        long longValue3 = ((Long) ((Pair) entry.getValue()).second).longValue();
                        executeFast3.requery();
                        executeFast3.bindLong(1, j2);
                        executeFast3.bindInteger(2, intValue2);
                        executeFast3.bindLong(3, longValue2);
                        String str2 = pv7Var.b;
                        if (str2 == null) {
                            str2 = "";
                            pv7Var.b = "";
                        }
                        executeFast3.bindString(4, str2);
                        executeFast3.bindInteger(5, pv7Var.d ? 1 : 0);
                        executeFast3.bindLong(6, longValue3);
                        executeFast3.step();
                    }
                    executeFast3.dispose();
                    return;
                } catch (Exception e15) {
                    ak7Var6.p(e15, true);
                    return;
                }
        }
    }
}
