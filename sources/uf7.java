// default package

import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLObject;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_account;
import org.telegram.tgnet.tl.TL_update;
import org.telegram.tlgen.TLMethod_auth_logOut;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes.dex */
public final /* synthetic */ class uf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ uf7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:235:0x0383, code lost:
    
        if (r5 == null) goto L200;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:100:0x02dc  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02e1  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x02bb  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02c0  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02c5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x02d7  */
    /* JADX WARN: Type inference failed for: r15v12 */
    /* JADX WARN: Type inference failed for: r15v13, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v14 */
    /* JADX WARN: Type inference failed for: r19v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v7, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r5v20, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r5v28, types: [int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v50 */
    /* JADX WARN: Type inference failed for: r8v16 */
    /* JADX WARN: Type inference failed for: r8v17, types: [org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$ChatFull] */
    /* JADX WARN: Type inference failed for: r8v19 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        SQLiteCursor sQLiteCursor;
        SQLiteCursor sQLiteCursor2;
        boolean z2;
        int i;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        int i2;
        SQLiteCursor sQLiteCursor3;
        int i3;
        int i4;
        SQLiteCursor queryFinalized;
        TLRPC.TL_chatFull tL_chatFull;
        NativeByteBuffer byteBufferValue;
        byte b = 6;
        SQLiteCursor sQLiteCursor4 = null;
        r5 = null;
        r5 = null;
        r5 = null;
        SQLiteCursor sQLiteCursor5 = null;
        ?? r5 = 0;
        int i5 = 2;
        byte b2 = 1;
        int i6 = 0;
        switch (this.a) {
            case 0:
                pk7 pk7Var = (pk7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                pk7Var.k1.clear();
                pk7Var.r1.clear();
                pk7Var.m4(updates_difference.users, false);
                pk7Var.f4(updates_difference.chats, false);
                return;
            case 1:
                pk7 pk7Var2 = (pk7) this.b;
                TLRPC.TL_channels_channelParticipant tL_channels_channelParticipant = (TLRPC.TL_channels_channelParticipant) this.c;
                pk7Var2.m4(tL_channels_channelParticipant.users, false);
                pk7Var2.f4(tL_channels_channelParticipant.chats, false);
                return;
            case 2:
                pk7 pk7Var3 = (pk7) this.b;
                ya5 ya5Var = (ya5) this.c;
                if (ya5Var != null) {
                    ya5Var.run();
                }
                pk7Var3.getNotificationCenter().k(2, 2);
                pk7Var3.getNotificationCenter().k(42, new Object[0]);
                return;
            case 3:
                ((pk7) this.b).getNotificationCenter().k(78, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                return;
            case 4:
                pk7 pk7Var4 = (pk7) this.b;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.c;
                pk7Var4.q(tL_help_promoData.pending_suggestions, tL_help_promoData.dismissed_suggestions, tL_help_promoData.custom_pending_suggestion);
                return;
            case 5:
                pk7 pk7Var5 = (pk7) this.b;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.c;
                pk7Var5.m4(updates_channeldifference.users, false);
                pk7Var5.f4(updates_channeldifference.chats, false);
                return;
            case 6:
                pk7 pk7Var6 = (pk7) this.b;
                TL_update.TL_updateChannel tL_updateChannel = (TL_update.TL_updateChannel) this.c;
                pk7Var6.getClass();
                pk7Var6.J0(tL_updateChannel.channel_id, 1, 0L, null);
                return;
            case 7:
                ((pk7) this.b).X2((TLRPC.TL_help_appConfig) this.c);
                return;
            case 8:
                pk7 pk7Var7 = (pk7) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                pk7Var7.m4(updates.users, false);
                pk7Var7.f4(updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList = updates.chats;
                if (arrayList == null || arrayList.isEmpty()) {
                    pk7Var7.getNotificationCenter().k(32, new Object[0]);
                    return;
                } else {
                    pk7Var7.getNotificationCenter().k(31, Long.valueOf(updates.chats.get(0).id));
                    return;
                }
            case 9:
                cqc cqcVar = (cqc) this.b;
                Runnable runnable = (Runnable) this.c;
                if (cqcVar != null) {
                    cqcVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 10:
                pk7 pk7Var8 = (pk7) this.b;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.c;
                pk7Var8.m4(tL_channels_sendAsPeers.users, false);
                pk7Var8.f4(tL_channels_sendAsPeers.chats, false);
                return;
            case 11:
                pk7 pk7Var9 = (pk7) this.b;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) this.c;
                pk7Var9.getClass();
                pk7Var9.m4(messages_sponsoredmessages.users, false);
                pk7Var9.f4(messages_sponsoredmessages.chats, false);
                return;
            case 12:
                ((xq2) this.b).a(0, (TLRPC.TL_error) this.c);
                return;
            case 13:
                pk7 pk7Var10 = (pk7) this.b;
                ((qc7) this.c).a(pk7Var10.R4);
                pk7Var10.Q4 = false;
                return;
            case 14:
                ja2 ja2Var = (ja2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (ja2Var != null) {
                    ja2Var.a(tL_error);
                    return;
                }
                return;
            case 15:
                dw2 dw2Var = (dw2) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                if (dw2Var != null) {
                    dw2Var.accept(user);
                    return;
                }
                return;
            case 16:
                ConnectionsManager connectionsManager = (ConnectionsManager) this.b;
                connectionsManager.sendRequest((TLMethod_auth_logOut) this.c, new ef5(connectionsManager, (byte) 11));
                return;
            case 17:
                pk7 pk7Var11 = (pk7) this.b;
                fc7 fc7Var = (fc7) this.c;
                long E0 = fc7.E0(fc7Var.k);
                int i1 = fc7Var.i1();
                kp6 kp6Var = pk7Var11.C0;
                ArrayList arrayList2 = (ArrayList) kp6Var.f(E0);
                if (arrayList2 == null) {
                    arrayList2 = ho4.s(kp6Var, E0);
                }
                if (arrayList2.contains(Integer.valueOf(i1))) {
                    return;
                }
                arrayList2.add(Integer.valueOf(i1));
                return;
            case 18:
                pk7 pk7Var12 = (pk7) this.b;
                TL_update.TL_updateMessageID tL_updateMessageID = (TL_update.TL_updateMessageID) this.c;
                long[] f2 = pk7Var12.getMessagesStorage().f2(tL_updateMessageID.random_id, 0L, null, tL_updateMessageID.id, 0, -1, 0);
                if (f2 != null) {
                    bm.g3(new vn6(pk7Var12, f2, tL_updateMessageID, (byte) 23));
                    return;
                }
                return;
            case 19:
                jk7 jk7Var = (jk7) this.b;
                TLObject tLObject = (TLObject) this.c;
                jk7Var.c = false;
                jk7Var.d = true;
                if (tLObject instanceof TL_account.TL_savedMusicIds) {
                    jk7Var.b.addAll(((TL_account.TL_savedMusicIds) tLObject).ids);
                }
                xw7.f(jk7Var.a).k(xw7.b4, new Object[0]);
                return;
            case 20:
                en7 en7Var = (en7) this.b;
                ah2 ah2Var = (ah2) this.c;
                try {
                    try {
                        try {
                            try {
                                ArrayList arrayList3 = new ArrayList();
                                ?? r15 = 0;
                                ?? queryFinalized2 = en7Var.b.queryFinalized("SELECT data FROM gift_themes", new Object[0]);
                                while (queryFinalized2.next()) {
                                    try {
                                        ?? byteBufferValue2 = queryFinalized2.byteBufferValue(r15);
                                        if (byteBufferValue2 != 0) {
                                            TLRPC.ChatTheme TLdeserialize = TLRPC.ChatTheme.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(r15), r15);
                                            byteBufferValue2.reuse();
                                            if (TLdeserialize instanceof TLRPC.TL_chatThemeUniqueGift) {
                                                arrayList3.add((TLRPC.TL_chatThemeUniqueGift) TLdeserialize);
                                            }
                                        }
                                        r15 = 0;
                                    } catch (SQLiteException e) {
                                        e = e;
                                        sQLiteCursor4 = queryFinalized2;
                                        z = true;
                                        en7Var.p(e, z);
                                        break;
                                    } catch (Exception e2) {
                                        e = e2;
                                        sQLiteCursor4 = queryFinalized2;
                                        zf4.g(e, true);
                                        if (sQLiteCursor4 != null) {
                                            sQLiteCursor4.dispose();
                                        }
                                        bm.g3(new hb7(ah2Var, b));
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        sQLiteCursor4 = queryFinalized2;
                                        if (sQLiteCursor4 != null) {
                                            sQLiteCursor4.dispose();
                                        }
                                        throw th;
                                    }
                                }
                                queryFinalized2.dispose();
                                bm.g3(new uf7(ah2Var, arrayList3, (byte) 25));
                                return;
                            } catch (SQLiteException e3) {
                                e = e3;
                                sQLiteCursor4 = null;
                            }
                        } catch (SQLiteException e4) {
                            e = e4;
                            z = true;
                            sQLiteCursor4 = null;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        sQLiteCursor4 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor4 = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            case 21:
                ((qi7) this.b).a(((int[]) this.c)[0]);
                return;
            case 22:
                en7 en7Var2 = (en7) this.b;
                SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.c;
                while (true) {
                    try {
                        Thread.sleep(50L);
                        boolean j = en7Var2.j();
                        synchronized (en7Var2.V) {
                            if (en7Var2.W != sQLiteDatabase3) {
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
            case 23:
                en7 en7Var3 = (en7) this.b;
                va vaVar = (va) this.c;
                try {
                    try {
                        en7Var3.b.beginTransaction();
                        String[] strArr = {"messages_v2", "messages_topics"};
                        int i7 = 0;
                        i = 0;
                        while (i7 < i5) {
                            try {
                                String str = strArr[i7];
                                ArrayList arrayList4 = new ArrayList();
                                ArrayList arrayList5 = new ArrayList();
                                SQLiteCursor queryFinalized3 = en7Var3.b.queryFinalized("SELECT mid, uid, custom_params FROM " + str + " WHERE custom_params IS NOT NULL", new Object[i6]);
                                int i8 = i6;
                                while (queryFinalized3.next()) {
                                    try {
                                        try {
                                            NativeByteBuffer byteBufferValue3 = queryFinalized3.byteBufferValue(i5);
                                            if (byteBufferValue3 != null) {
                                                TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                                cb7.b(tL_message, byteBufferValue3);
                                                byteBufferValue3.reuse();
                                                boolean z3 = tL_message.voiceTranscriptionLocal;
                                                if (z3 || tL_message.videoSpeechLanguage != null) {
                                                    if (tL_message.videoSpeechLanguage != null) {
                                                        tL_message.videoSpeechLanguage = r5;
                                                        if (!z3) {
                                                            int i9 = i6;
                                                            i3 = i7;
                                                            long intValue = queryFinalized3.intValue(i6);
                                                            long longValue = queryFinalized3.longValue(1);
                                                            i4 = i9;
                                                            long[] jArr = new long[2];
                                                            jArr[i4] = intValue;
                                                            jArr[1] = longValue;
                                                            arrayList4.add(jArr);
                                                            arrayList5.add(tL_message);
                                                            i7 = i3;
                                                            i6 = i4;
                                                            i5 = 2;
                                                        }
                                                    }
                                                    ?? r19 = i6;
                                                    int i10 = i7;
                                                    i8++;
                                                    tL_message.voiceTranscription = r5;
                                                    tL_message.voiceTranscriptionWords = r5;
                                                    tL_message.voiceTranscriptionLocal = r19;
                                                    tL_message.voiceTranscriptionOpen = r19;
                                                    tL_message.voiceTranscriptionFinal = r19;
                                                    tL_message.voiceTranscriptionId = 0L;
                                                    long intValue2 = queryFinalized3.intValue(r19 == true ? 1 : 0);
                                                    long longValue2 = queryFinalized3.longValue(1);
                                                    long[] jArr2 = new long[2];
                                                    jArr2[r19 == true ? 1 : 0] = intValue2;
                                                    jArr2[1] = longValue2;
                                                    arrayList4.add(jArr2);
                                                    arrayList5.add(tL_message);
                                                    i7 = i10;
                                                    i5 = 2;
                                                    i6 = 0;
                                                }
                                            }
                                            i4 = i6;
                                            i3 = i7;
                                            i7 = i3;
                                            i6 = i4;
                                            i5 = 2;
                                        } catch (Exception e6) {
                                            e = e6;
                                            sQLitePreparedStatement = r5;
                                            z2 = true;
                                            sQLiteCursor = queryFinalized3;
                                            try {
                                                en7Var3.p(e, z2);
                                                sQLiteDatabase2 = en7Var3.b;
                                                if (sQLiteDatabase2 != null) {
                                                }
                                                if (sQLiteCursor != null) {
                                                }
                                                if (sQLitePreparedStatement != null) {
                                                }
                                                bm.g3(new cm7((Object) vaVar, i, (byte) 0));
                                                return;
                                            } catch (Throwable th4) {
                                                th = th4;
                                                sQLiteDatabase = en7Var3.b;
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
                                        } catch (Throwable th5) {
                                            th = th5;
                                            sQLitePreparedStatement = r5;
                                            sQLiteCursor = queryFinalized3;
                                            sQLiteDatabase = en7Var3.b;
                                            if (sQLiteDatabase != null) {
                                            }
                                            if (sQLiteCursor != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            throw th;
                                        }
                                    } catch (Exception e7) {
                                        e = e7;
                                        sQLiteCursor3 = queryFinalized3;
                                        z2 = true;
                                        sQLiteCursor2 = sQLiteCursor3;
                                        sQLitePreparedStatement = null;
                                        sQLiteCursor = sQLiteCursor2;
                                        en7Var3.p(e, z2);
                                        sQLiteDatabase2 = en7Var3.b;
                                        if (sQLiteDatabase2 != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        bm.g3(new cm7((Object) vaVar, i, (byte) 0));
                                        return;
                                    } catch (Throwable th6) {
                                        th = th6;
                                        sQLiteCursor = queryFinalized3;
                                        sQLitePreparedStatement = null;
                                        sQLiteDatabase = en7Var3.b;
                                        if (sQLiteDatabase != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        throw th;
                                    }
                                }
                                int i11 = i7;
                                queryFinalized3.dispose();
                                SQLitePreparedStatement executeFast = en7Var3.b.executeFast("UPDATE " + str + " SET custom_params = ? WHERE mid = ? AND uid = ?");
                                int i12 = 0;
                                sQLiteCursor = r5;
                                while (i12 < arrayList4.size()) {
                                    try {
                                        try {
                                            executeFast.requery();
                                            NativeByteBuffer c = cb7.c((TLRPC.Message) arrayList5.get(i12));
                                            if (c != null) {
                                                z2 = true;
                                                try {
                                                    executeFast.bindByteBuffer(1, c);
                                                } catch (Exception e8) {
                                                    e = e8;
                                                    sQLitePreparedStatement = executeFast;
                                                    sQLiteCursor = sQLiteCursor;
                                                    en7Var3.p(e, z2);
                                                    sQLiteDatabase2 = en7Var3.b;
                                                    if (sQLiteDatabase2 != null) {
                                                    }
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                    }
                                                    bm.g3(new cm7((Object) vaVar, i, (byte) 0));
                                                    return;
                                                } catch (Throwable th7) {
                                                    th = th7;
                                                    sQLitePreparedStatement = executeFast;
                                                    sQLiteDatabase = en7Var3.b;
                                                    if (sQLiteDatabase != null) {
                                                    }
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                    }
                                                    throw th;
                                                }
                                            } else {
                                                executeFast.bindNull(1);
                                            }
                                            int i13 = i12;
                                            executeFast.bindInteger(2, (int) ((long[]) arrayList4.get(i12))[0]);
                                            int i14 = i;
                                            try {
                                                executeFast.bindLong(3, ((long[]) arrayList4.get(i13))[1]);
                                                executeFast.step();
                                                if (c != null) {
                                                    c.reuse();
                                                }
                                                i12 = i13 + 1;
                                                i = i14;
                                                sQLiteCursor = null;
                                            } catch (Exception e9) {
                                                e = e9;
                                                sQLitePreparedStatement = executeFast;
                                                i = i14;
                                                sQLiteCursor = null;
                                                z2 = true;
                                                en7Var3.p(e, z2);
                                                sQLiteDatabase2 = en7Var3.b;
                                                if (sQLiteDatabase2 != null) {
                                                }
                                                if (sQLiteCursor != null) {
                                                }
                                                if (sQLitePreparedStatement != null) {
                                                }
                                                bm.g3(new cm7((Object) vaVar, i, (byte) 0));
                                                return;
                                            }
                                        } catch (Throwable th8) {
                                            th = th8;
                                            sQLitePreparedStatement = executeFast;
                                            sQLiteCursor = null;
                                        }
                                    } catch (Exception e10) {
                                        e = e10;
                                        sQLitePreparedStatement = executeFast;
                                    }
                                }
                                i2 = i;
                                executeFast.dispose();
                                try {
                                    i = str.equals("messages_v2") ? i8 : i2;
                                    i7 = i11 + 1;
                                    r5 = 0;
                                    i5 = 2;
                                    i6 = 0;
                                } catch (Exception e11) {
                                    e = e11;
                                    i = i2;
                                    sQLiteCursor3 = null;
                                    z2 = true;
                                    sQLiteCursor2 = sQLiteCursor3;
                                    sQLitePreparedStatement = null;
                                    sQLiteCursor = sQLiteCursor2;
                                    en7Var3.p(e, z2);
                                    sQLiteDatabase2 = en7Var3.b;
                                    if (sQLiteDatabase2 != null) {
                                        sQLiteDatabase2.commitTransaction();
                                    }
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    bm.g3(new cm7((Object) vaVar, i, (byte) 0));
                                    return;
                                }
                            } catch (Exception e12) {
                                e = e12;
                                sQLiteCursor3 = null;
                                z2 = true;
                                sQLiteCursor2 = sQLiteCursor3;
                                sQLitePreparedStatement = null;
                                sQLiteCursor = sQLiteCursor2;
                                en7Var3.p(e, z2);
                                sQLiteDatabase2 = en7Var3.b;
                                if (sQLiteDatabase2 != null) {
                                }
                                if (sQLiteCursor != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                bm.g3(new cm7((Object) vaVar, i, (byte) 0));
                                return;
                            }
                        }
                        i2 = i;
                        en7Var3.b.executeFast("DELETE FROM video_captions").stepThis().dispose();
                        SQLiteDatabase sQLiteDatabase4 = en7Var3.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                        i = i2;
                    } catch (Exception e13) {
                        e = e13;
                        sQLiteCursor2 = null;
                        z2 = true;
                        i = 0;
                    }
                    bm.g3(new cm7((Object) vaVar, i, (byte) 0));
                    return;
                } catch (Throwable th9) {
                    th = th9;
                    sQLiteCursor = null;
                }
                break;
            case 24:
                en7 en7Var4 = (en7) this.b;
                TLRPC.ChatParticipants chatParticipants = (TLRPC.ChatParticipants) this.c;
                try {
                    try {
                        queryFinalized = en7Var4.b.queryFinalized("SELECT info, pinned, online, inviter FROM chat_settings_v2 WHERE uid = " + chatParticipants.chat_id, new Object[0]);
                    } catch (Throwable th10) {
                        th = th10;
                    }
                } catch (Exception e14) {
                    e = e14;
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
                        bm.g3(new am7(en7Var4, tL_chatFull, b2));
                        SQLitePreparedStatement executeFast2 = en7Var4.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                } catch (Exception e15) {
                    e = e15;
                    sQLiteCursor5 = queryFinalized;
                    en7Var4.p(e, true);
                    if (sQLiteCursor5 != null) {
                        sQLiteCursor5.dispose();
                    }
                    return;
                } catch (Throwable th11) {
                    th = th11;
                    sQLiteCursor5 = queryFinalized;
                    if (sQLiteCursor5 != null) {
                        sQLiteCursor5.dispose();
                    }
                    throw th;
                }
                return;
            case 25:
                ((ah2) this.b).a((ArrayList) this.c);
                return;
            case 26:
                ((en7) this.b).getMessagesController().b4((TLRPC.TL_updates) this.c, false);
                return;
            case 27:
                ((ohc) this.b).a((ArrayList) this.c);
                return;
            case 28:
                r5c r5cVar = (r5c) this.b;
                hm7 hm7Var = (hm7) this.c;
                s5c.a(r5cVar);
                hm7Var.run();
                return;
            default:
                ((en7) this.b).D((vj7) this.c);
                return;
        }
    }
}
