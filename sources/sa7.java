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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class sa7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ sa7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    private final void a() {
        nh7 nh7Var = (nh7) this.b;
        mr7 mr7Var = (mr7) this.c;
        long j = mr7Var.a;
        try {
            nh7Var.b.executeFast("DELETE FROM story_pushes WHERE uid = " + j).stepThis().dispose();
            SQLitePreparedStatement executeFast = nh7Var.b.executeFast("REPLACE INTO story_pushes VALUES(?, ?, ?, ?, ?, ?)");
            for (Map.Entry entry : mr7Var.c.entrySet()) {
                int intValue = ((Integer) entry.getKey()).intValue();
                long longValue = ((Long) ((Pair) entry.getValue()).first).longValue();
                long longValue2 = ((Long) ((Pair) entry.getValue()).second).longValue();
                executeFast.requery();
                executeFast.bindLong(1, j);
                executeFast.bindInteger(2, intValue);
                executeFast.bindLong(3, longValue);
                String str = mr7Var.b;
                if (str == null) {
                    str = "";
                    mr7Var.b = "";
                }
                executeFast.bindString(4, str);
                executeFast.bindInteger(5, mr7Var.d ? 1 : 0);
                executeFast.bindLong(6, longValue2);
                executeFast.step();
            }
            executeFast.dispose();
        } catch (Exception e) {
            nh7Var.p(e, true);
        }
    }

    private final void b() {
        nh7 nh7Var = (nh7) this.b;
        HashMap hashMap = (HashMap) this.c;
        for (mh7 mh7Var : hashMap.keySet()) {
            Integer num = (Integer) hashMap.get(mh7Var);
            num.getClass();
            try {
                SQLiteDatabase sQLiteDatabase = nh7Var.b;
                Locale locale = Locale.US;
                long j = mh7Var.a;
                long j2 = mh7Var.b;
                sQLiteDatabase.executeFast("UPDATE topics SET read_outbox = max((SELECT read_outbox FROM topics WHERE did = " + j + " AND topic_id = " + j2 + "), " + num + ") WHERE did = " + j + " AND topic_id = " + j2).stepThis().dispose();
            } catch (SQLiteException e) {
                nh7Var.p(e, true);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(4:146|147|(3:149|150|(4:152|153|154|155)(1:157))(1:158)|156)|143|144) */
    /* JADX WARN: Code restructure failed: missing block: B:233:0x035e, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:234:0x035f, code lost:
    
        r15 = r10;
        r11 = r5;
        r9 = r6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:303:0x043b, code lost:
    
        if (r9 == null) goto L254;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:167:0x037d  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x0382  */
    /* JADX WARN: Removed duplicated region for block: B:171:0x0387  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x03a0  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x03a5  */
    /* JADX WARN: Type inference failed for: r11v10 */
    /* JADX WARN: Type inference failed for: r11v16 */
    /* JADX WARN: Type inference failed for: r11v18 */
    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v20, types: [org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$ChatFull] */
    /* JADX WARN: Type inference failed for: r11v22 */
    /* JADX WARN: Type inference failed for: r11v26 */
    /* JADX WARN: Type inference failed for: r11v4, types: [int] */
    /* JADX WARN: Type inference failed for: r11v6, types: [boolean] */
    /* JADX WARN: Type inference failed for: r15v26 */
    /* JADX WARN: Type inference failed for: r15v27 */
    /* JADX WARN: Type inference failed for: r15v8, types: [boolean] */
    /* JADX WARN: Type inference failed for: r1v39, types: [nh7] */
    /* JADX WARN: Type inference failed for: r3v5, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r4v8, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r5v10, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v11 */
    /* JADX WARN: Type inference failed for: r5v9 */
    /* JADX WARN: Type inference failed for: r9v21 */
    /* JADX WARN: Type inference failed for: r9v22, types: [int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r9v30 */
    /* JADX WARN: Type inference failed for: r9v35 */
    /* JADX WARN: Type inference failed for: r9v36 */
    /* JADX WARN: Type inference failed for: r9v56 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        SQLiteCursor sQLiteCursor;
        byte b;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteDatabase sQLiteDatabase;
        int i;
        ?? r15;
        SQLiteDatabase sQLiteDatabase2;
        byte b2;
        byte b3;
        String str;
        ArrayList arrayList;
        int i2;
        byte b4;
        byte b5;
        SQLiteCursor queryFinalized;
        TLRPC.TL_chatFull tL_chatFull;
        NativeByteBuffer byteBufferValue;
        int i3 = 7;
        int i4 = 2;
        SQLiteCursor sQLiteCursor2 = null;
        r9 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r9 = null;
        r9 = null;
        SQLitePreparedStatement sQLitePreparedStatement3 = null;
        r9 = null;
        r9 = null;
        r9 = null;
        SQLiteCursor sQLiteCursor3 = null;
        ?? r9 = 0;
        byte b6 = 1;
        int i5 = 0;
        int i6 = 0;
        switch (this.a) {
            case 0:
                ((ye7) this.b).X2((TLRPC.TL_help_appConfig) this.c);
                return;
            case 1:
                ye7 ye7Var = (ye7) this.b;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.c;
                ye7Var.k4(updates_channeldifference.users, false);
                ye7Var.d4(updates_channeldifference.chats, false);
                return;
            case 2:
                ye7 ye7Var2 = (ye7) this.b;
                TL_update.TL_updateChannel tL_updateChannel = (TL_update.TL_updateChannel) this.c;
                ye7Var2.getClass();
                ye7Var2.K0(tL_updateChannel.channel_id, 1, 0L, null);
                return;
            case 3:
                ye7 ye7Var3 = (ye7) this.b;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.c;
                ye7Var3.q(tL_help_promoData.pending_suggestions, tL_help_promoData.dismissed_suggestions, tL_help_promoData.custom_pending_suggestion);
                return;
            case 4:
                ye7 ye7Var4 = (ye7) this.b;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.c;
                ye7Var4.k4(tL_channels_sendAsPeers.users, false);
                ye7Var4.d4(tL_channels_sendAsPeers.chats, false);
                return;
            case 5:
                ye7 ye7Var5 = (ye7) this.b;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) this.c;
                ye7Var5.getClass();
                ye7Var5.k4(messages_sponsoredmessages.users, false);
                ye7Var5.d4(messages_sponsoredmessages.chats, false);
                return;
            case 6:
                ye7 ye7Var6 = (ye7) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                ye7Var6.k4(updates.users, false);
                ye7Var6.d4(updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList2 = updates.chats;
                if (arrayList2 == null || arrayList2.isEmpty()) {
                    ye7Var6.getNotificationCenter().k(30, new Object[0]);
                    return;
                } else {
                    ye7Var6.getNotificationCenter().k(29, Long.valueOf(updates.chats.get(0).id));
                    return;
                }
            case 7:
                rfc rfcVar = (rfc) this.b;
                Runnable runnable = (Runnable) this.c;
                if (rfcVar != null) {
                    rfcVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 8:
                ye7 ye7Var7 = (ye7) this.b;
                ((nk7) this.c).a(ye7Var7.O4);
                ye7Var7.N4 = false;
                return;
            case 9:
                p92 p92Var = (p92) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (p92Var != null) {
                    p92Var.a(tL_error);
                    return;
                }
                return;
            case 10:
                ((up2) this.b).a(0, (TLRPC.TL_error) this.c);
                return;
            case 11:
                uu2 uu2Var = (uu2) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                if (uu2Var != null) {
                    uu2Var.accept(user);
                    return;
                }
                return;
            case 12:
                ye7 ye7Var8 = (ye7) this.b;
                s67 s67Var = (s67) this.c;
                long B0 = s67.B0(s67Var.k);
                int e1 = s67Var.e1();
                zj6 zj6Var = ye7Var8.A0;
                ArrayList arrayList3 = (ArrayList) zj6Var.f(B0);
                if (arrayList3 == null) {
                    arrayList3 = te4.s(zj6Var, B0);
                }
                if (arrayList3.contains(Integer.valueOf(e1))) {
                    return;
                }
                arrayList3.add(Integer.valueOf(e1));
                return;
            case 13:
                se7 se7Var = (se7) this.b;
                TLObject tLObject = (TLObject) this.c;
                se7Var.c = false;
                se7Var.d = true;
                if (tLObject instanceof TL_account.TL_savedMusicIds) {
                    se7Var.b.addAll(((TL_account.TL_savedMusicIds) tLObject).ids);
                }
                op7.f(se7Var.a).k(op7.W3, new Object[0]);
                return;
            case 14:
                nh7 nh7Var = (nh7) this.b;
                zf2 zf2Var = (zf2) this.c;
                try {
                    try {
                        try {
                            try {
                                ArrayList arrayList4 = new ArrayList();
                                ?? r5 = 0;
                                ?? queryFinalized2 = nh7Var.b.queryFinalized("SELECT data FROM gift_themes", new Object[0]);
                                while (queryFinalized2.next()) {
                                    try {
                                        ?? byteBufferValue2 = queryFinalized2.byteBufferValue(r5);
                                        if (byteBufferValue2 != 0) {
                                            TLRPC.ChatTheme TLdeserialize = TLRPC.ChatTheme.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r5), r5);
                                            byteBufferValue2.reuse();
                                            if (TLdeserialize instanceof TLRPC.TL_chatThemeUniqueGift) {
                                                arrayList4.add((TLRPC.TL_chatThemeUniqueGift) TLdeserialize);
                                            }
                                        }
                                        r5 = 0;
                                    } catch (SQLiteException e) {
                                        e = e;
                                        sQLiteCursor2 = queryFinalized2;
                                        z = true;
                                        nh7Var.p(e, z);
                                        break;
                                    } catch (Exception e2) {
                                        e = e2;
                                        sQLiteCursor2 = queryFinalized2;
                                        fd4.g(e, true);
                                        if (sQLiteCursor2 != null) {
                                            sQLiteCursor2.dispose();
                                        }
                                        hm.c3(new c97(zf2Var, (byte) 3));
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
                                hm.c3(new sa7(zf2Var, arrayList4, (byte) 18));
                                return;
                            } catch (SQLiteException e3) {
                                e = e3;
                                sQLiteCursor2 = null;
                            }
                        } catch (SQLiteException e4) {
                            e = e4;
                            z = true;
                            sQLiteCursor2 = null;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        sQLiteCursor2 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor2 = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            case 15:
                nh7 nh7Var2 = (nh7) this.b;
                SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.c;
                while (true) {
                    try {
                        Thread.sleep(50L);
                        boolean j = nh7Var2.j();
                        synchronized (nh7Var2.V) {
                            if (nh7Var2.W != sQLiteDatabase3) {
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
                ?? r1 = (nh7) this.b;
                sa saVar = (sa) this.c;
                try {
                    try {
                        r1.b.beginTransaction();
                        String[] strArr = {"messages_v2", "messages_topics"};
                        int i7 = 0;
                        i = 0;
                        while (i7 < i4) {
                            try {
                                str = strArr[i7];
                                arrayList = new ArrayList();
                                ArrayList arrayList5 = new ArrayList();
                                SQLiteCursor queryFinalized3 = r1.b.queryFinalized("SELECT mid, uid, custom_params FROM " + str + " WHERE custom_params IS NOT NULL", new Object[i6]);
                                while (queryFinalized3.next()) {
                                    try {
                                        try {
                                            NativeByteBuffer byteBufferValue3 = queryFinalized3.byteBufferValue(i4);
                                            if (byteBufferValue3 != null) {
                                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                                q57.b(tL_message, byteBufferValue3);
                                                byteBufferValue3.reuse();
                                                if (tL_message.voiceTranscriptionLocal) {
                                                    tL_message.voiceTranscription = r9;
                                                    tL_message.voiceTranscriptionWords = r9;
                                                    tL_message.voiceTranscriptionLocal = i6;
                                                    tL_message.voiceTranscriptionOpen = i6;
                                                    tL_message.voiceTranscriptionFinal = i6;
                                                    tL_message.voiceTranscriptionId = 0L;
                                                    long intValue = queryFinalized3.intValue(i6 == true ? 1 : 0);
                                                    long longValue = queryFinalized3.longValue(b6);
                                                    boolean z2 = i6 == true ? 1 : 0;
                                                    long[] jArr = new long[2];
                                                    jArr[z2 ? 1 : 0] = intValue;
                                                    jArr[b6] = longValue;
                                                    arrayList.add(jArr);
                                                    arrayList5.add(tL_message);
                                                    i6 = z2 ? 1 : 0;
                                                    i4 = 2;
                                                    r9 = 0;
                                                }
                                            }
                                        } catch (Exception e6) {
                                            e = e6;
                                            i5 = i;
                                            sQLiteCursor = queryFinalized3;
                                            b2 = b6;
                                            sQLitePreparedStatement = null;
                                            r15 = b2;
                                            try {
                                                r1.p(e, r15);
                                                sQLiteDatabase2 = r1.b;
                                                if (sQLiteDatabase2 != null) {
                                                }
                                                if (sQLiteCursor != null) {
                                                }
                                                if (sQLitePreparedStatement != null) {
                                                }
                                                i = i5;
                                                hm.c3(new om3((Object) saVar, i, (byte) 29));
                                                return;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                sQLiteDatabase = r1.b;
                                                if (sQLiteDatabase != null) {
                                                }
                                                if (sQLiteCursor != null) {
                                                }
                                                if (sQLitePreparedStatement != null) {
                                                }
                                                throw th;
                                            }
                                        }
                                    } catch (Throwable th5) {
                                        th = th5;
                                        sQLiteCursor = queryFinalized3;
                                        sQLitePreparedStatement = null;
                                        sQLiteDatabase = r1.b;
                                        if (sQLiteDatabase != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        throw th;
                                    }
                                }
                                i2 = i6 == true ? 1 : 0;
                                queryFinalized3.dispose();
                                SQLitePreparedStatement executeFast = r1.b.executeFast("UPDATE " + str + " SET custom_params = ? WHERE mid = ? AND uid = ?");
                                int i8 = i2;
                                while (i8 < arrayList.size()) {
                                    try {
                                        try {
                                            executeFast.requery();
                                            NativeByteBuffer c = q57.c((TLRPC.Message) arrayList5.get(i8));
                                            if (c != null) {
                                                try {
                                                    executeFast.bindByteBuffer(b6, c);
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    i5 = i;
                                                    sQLitePreparedStatement = executeFast;
                                                    b5 = b6;
                                                    sQLiteCursor = null;
                                                    r15 = b5;
                                                    r1.p(e, r15);
                                                    sQLiteDatabase2 = r1.b;
                                                    if (sQLiteDatabase2 != null) {
                                                    }
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                    }
                                                    i = i5;
                                                    hm.c3(new om3((Object) saVar, i, (byte) 29));
                                                    return;
                                                }
                                            } else {
                                                executeFast.bindNull(b6);
                                            }
                                            b4 = b6;
                                            try {
                                                executeFast.bindInteger(2, (int) ((long[]) arrayList.get(i8))[i2]);
                                                int i9 = i8;
                                                executeFast.bindLong(3, ((long[]) arrayList.get(i8))[b4 == true ? 1 : 0]);
                                                executeFast.step();
                                                if (c != null) {
                                                    c.reuse();
                                                }
                                                i8 = i9 + 1;
                                                b6 = b4 == true ? 1 : 0;
                                            } catch (Exception e8) {
                                                e = e8;
                                                i5 = i;
                                                sQLitePreparedStatement = executeFast;
                                                b5 = b4;
                                                sQLiteCursor = null;
                                                r15 = b5;
                                                r1.p(e, r15);
                                                sQLiteDatabase2 = r1.b;
                                                if (sQLiteDatabase2 != null) {
                                                    sQLiteDatabase2.commitTransaction();
                                                }
                                                if (sQLiteCursor != null) {
                                                    sQLiteCursor.dispose();
                                                }
                                                if (sQLitePreparedStatement != null) {
                                                    sQLitePreparedStatement.dispose();
                                                }
                                                i = i5;
                                                hm.c3(new om3((Object) saVar, i, (byte) 29));
                                                return;
                                            }
                                        } catch (Exception e9) {
                                            e = e9;
                                            b4 = b6;
                                        }
                                    } catch (Throwable th6) {
                                        th = th6;
                                        sQLitePreparedStatement = executeFast;
                                        sQLiteCursor = null;
                                        sQLiteDatabase = r1.b;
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
                                b3 = b6;
                                executeFast.dispose();
                            } catch (Exception e10) {
                                e = e10;
                                b3 = b6;
                            }
                            try {
                                if (str.equals("messages_v2")) {
                                    i = arrayList.size();
                                }
                                i7++;
                                b6 = b3 == true ? 1 : 0;
                                i6 = i2;
                                i4 = 2;
                                r9 = 0;
                            } catch (Exception e11) {
                                e = e11;
                                i5 = i;
                                b = b3;
                                sQLiteCursor = null;
                                b2 = b;
                                sQLitePreparedStatement = null;
                                r15 = b2;
                                r1.p(e, r15);
                                sQLiteDatabase2 = r1.b;
                                if (sQLiteDatabase2 != null) {
                                }
                                if (sQLiteCursor != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                i = i5;
                                hm.c3(new om3((Object) saVar, i, (byte) 29));
                                return;
                            }
                        }
                        SQLiteDatabase sQLiteDatabase4 = r1.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                    } catch (Exception e12) {
                        e = e12;
                        b = 1;
                    }
                    hm.c3(new om3((Object) saVar, i, (byte) 29));
                    return;
                } catch (Throwable th7) {
                    th = th7;
                    sQLiteCursor = null;
                }
            case 17:
                nh7 nh7Var3 = (nh7) this.b;
                TLRPC.ChatParticipants chatParticipants = (TLRPC.ChatParticipants) this.c;
                try {
                    try {
                        queryFinalized = nh7Var3.b.queryFinalized("SELECT info, pinned, online, inviter FROM chat_settings_v2 WHERE uid = " + chatParticipants.chat_id, new Object[0]);
                    } catch (Throwable th8) {
                        th = th8;
                    }
                } catch (Exception e13) {
                    e = e13;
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
                        hm.c3(new lg7(nh7Var3, tL_chatFull, b6));
                        SQLitePreparedStatement executeFast2 = nh7Var3.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                    }
                } catch (Exception e14) {
                    e = e14;
                    sQLiteCursor3 = queryFinalized;
                    nh7Var3.p(e, true);
                    if (sQLiteCursor3 != null) {
                        sQLiteCursor3.dispose();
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
                return;
            case 18:
                ((zf2) this.b).a((ArrayList) this.c);
                return;
            case 19:
                ((nh7) this.b).getMessagesController().Z3((TLRPC.TL_updates) this.c, false);
                return;
            case 20:
                rvb rvbVar = (rvb) this.b;
                qg7 qg7Var = (qg7) this.c;
                svb.a(rvbVar);
                qg7Var.run();
                return;
            case 21:
                ((nh7) this.b).D((ee7) this.c);
                return;
            case 22:
                nh7 nh7Var4 = (nh7) this.b;
                List<TLRPC.ChatTheme> list = (List) this.c;
                try {
                    try {
                        sQLitePreparedStatement3 = nh7Var4.b.executeFast("REPLACE INTO gift_themes VALUES(?, ?)");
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
                } catch (SQLiteException e15) {
                    nh7Var4.p(e15, true);
                    if (sQLitePreparedStatement3 == null) {
                        return;
                    }
                    sQLitePreparedStatement3.dispose();
                    return;
                } catch (Exception e16) {
                    fd4.g(e16, true);
                    if (sQLitePreparedStatement3 != null) {
                        sQLitePreparedStatement3.dispose();
                        return;
                    }
                    return;
                }
            case 23:
                ((wu1) this.b).a(((int[]) this.c)[0]);
                return;
            case 24:
                nh7 nh7Var5 = (nh7) this.b;
                String str2 = (String) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = nh7Var5.b.executeFast("DELETE FROM onchain_offer_intents WHERE slug = ?");
                        sQLitePreparedStatement2.bindString(1, str2);
                        sQLitePreparedStatement2.step();
                    } catch (Throwable th11) {
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th11;
                    }
                } catch (Exception e17) {
                    nh7Var5.p(e17, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                }
                sQLitePreparedStatement2.dispose();
                return;
            case 25:
                a();
                return;
            case 26:
                b();
                return;
            case 27:
                ((bd7) this.b).a(((int[]) this.c)[0]);
                return;
            case 28:
                ex2 ex2Var = (ex2) this.b;
                Context context = (Context) this.c;
                IntentFilter intentFilter = new IntentFilter();
                intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                context.registerReceiver(new al(ex2Var, (byte) 10), intentFilter);
                return;
            default:
                al alVar = (al) this.b;
                Context context2 = (Context) this.c;
                ex2 ex2Var2 = (ex2) alVar.b;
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
                                                i3 = 8;
                                            }
                                        }
                                        i3 = 5;
                                    }
                                }
                                i3 = 2;
                            }
                            switch (activeNetworkInfo.getSubtype()) {
                                case 1:
                                case 2:
                                    i3 = 3;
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
                                    i3 = 4;
                                    break;
                                case 13:
                                    i3 = 5;
                                    break;
                                case 16:
                                case 19:
                                default:
                                    i3 = 6;
                                    break;
                                case 18:
                                    i3 = 2;
                                    break;
                                case 20:
                                    if (Build.VERSION.SDK_INT >= 29) {
                                        i3 = 9;
                                        break;
                                    }
                                    break;
                            }
                        } else {
                            i3 = 1;
                        }
                    } catch (SecurityException unused3) {
                    }
                    if (Build.VERSION.SDK_INT >= 31 || i3 != 5) {
                        ex2Var2.i(i3);
                        return;
                    } else {
                        y00.g(context2, ex2Var2);
                        return;
                    }
                }
                i3 = 0;
                if (Build.VERSION.SDK_INT >= 31) {
                }
                ex2Var2.i(i3);
                return;
        }
    }
}
