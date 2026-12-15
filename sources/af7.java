// default package

import java.util.ArrayList;
import java.util.List;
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

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class af7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;
    public final /* synthetic */ Object c;

    public /* synthetic */ af7(Object obj, Object obj2, byte b) {
        this.a = b;
        this.b = obj;
        this.c = obj2;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(3:(7:89|90|(2:92|(6:101|(2:103|(5:109|110|98|99|100)(1:105))(1:111)|106|107|108|100)(1:96))(1:112)|97|98|99|100)|86|87) */
    /* JADX WARN: Code restructure failed: missing block: B:190:0x02f5, code lost:
    
        r0 = e;
     */
    /* JADX WARN: Code restructure failed: missing block: B:191:0x02f6, code lost:
    
        r8 = r10;
        r5 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:192:0x02f0, code lost:
    
        r0 = th;
     */
    /* JADX WARN: Code restructure failed: missing block: B:193:0x02f1, code lost:
    
        r5 = r4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:194:0x02f2, code lost:
    
        r17 = null;
     */
    /* JADX WARN: Code restructure failed: missing block: B:266:0x03f1, code lost:
    
        if (r5 == null) goto L222;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:120:0x0328  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x032d  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0332  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0345  */
    /* JADX WARN: Removed duplicated region for block: B:133:0x034a  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x034f  */
    /* JADX WARN: Type inference failed for: r15v11 */
    /* JADX WARN: Type inference failed for: r15v12, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r15v13 */
    /* JADX WARN: Type inference failed for: r19v2, types: [boolean] */
    /* JADX WARN: Type inference failed for: r4v6, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r5v19, types: [org.telegram.tgnet.InputSerializedData, org.telegram.tgnet.NativeByteBuffer] */
    /* JADX WARN: Type inference failed for: r5v27, types: [int[], java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r8v26 */
    /* JADX WARN: Type inference failed for: r8v27, types: [org.telegram.tgnet.TLObject, org.telegram.tgnet.TLRPC$ChatFull] */
    /* JADX WARN: Type inference failed for: r8v29 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        SQLiteCursor sQLiteCursor;
        SQLiteCursor sQLiteCursor2;
        int i;
        SQLitePreparedStatement sQLitePreparedStatement;
        boolean z2;
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        NativeByteBuffer c;
        int i2;
        int i3;
        int i4;
        SQLiteCursor queryFinalized;
        TLRPC.TL_chatFull tL_chatFull;
        NativeByteBuffer byteBufferValue;
        byte b = 6;
        SQLiteCursor sQLiteCursor3 = null;
        r5 = null;
        r5 = null;
        SQLitePreparedStatement sQLitePreparedStatement2 = null;
        r5 = null;
        r5 = null;
        r5 = null;
        SQLiteCursor sQLiteCursor4 = null;
        ?? r5 = 0;
        int i5 = 2;
        byte b2 = 1;
        int i6 = 0;
        switch (this.a) {
            case 0:
                lj7 lj7Var = (lj7) this.b;
                TLRPC.TL_help_promoData tL_help_promoData = (TLRPC.TL_help_promoData) this.c;
                lj7Var.q(tL_help_promoData.pending_suggestions, tL_help_promoData.dismissed_suggestions, tL_help_promoData.custom_pending_suggestion);
                return;
            case 1:
                lj7 lj7Var2 = (lj7) this.b;
                TL_update.TL_updateChannel tL_updateChannel = (TL_update.TL_updateChannel) this.c;
                lj7Var2.getClass();
                lj7Var2.J0(tL_updateChannel.channel_id, 1, 0L, null);
                return;
            case 2:
                lj7 lj7Var3 = (lj7) this.b;
                wb5 wb5Var = (wb5) this.c;
                if (wb5Var != null) {
                    wb5Var.run();
                }
                lj7Var3.getNotificationCenter().k(2, 2);
                lj7Var3.getNotificationCenter().k(42, new Object[0]);
                return;
            case 3:
                lj7 lj7Var4 = (lj7) this.b;
                TLRPC.updates_ChannelDifference updates_channeldifference = (TLRPC.updates_ChannelDifference) this.c;
                lj7Var4.k4(updates_channeldifference.users, false);
                lj7Var4.d4(updates_channeldifference.chats, false);
                return;
            case 4:
                ((lj7) this.b).W2((TLRPC.TL_help_appConfig) this.c);
                return;
            case 5:
                ((lj7) this.b).getNotificationCenter().k(78, 4, ((TLRPC.TL_help_termsOfServiceUpdate) this.c).terms_of_service);
                return;
            case 6:
                lj7 lj7Var5 = (lj7) this.b;
                TLRPC.TL_channels_sendAsPeers tL_channels_sendAsPeers = (TLRPC.TL_channels_sendAsPeers) this.c;
                lj7Var5.k4(tL_channels_sendAsPeers.users, false);
                lj7Var5.d4(tL_channels_sendAsPeers.chats, false);
                return;
            case 7:
                lj7 lj7Var6 = (lj7) this.b;
                TLRPC.Updates updates = (TLRPC.Updates) this.c;
                lj7Var6.k4(updates.users, false);
                lj7Var6.d4(updates.chats, false);
                ArrayList<TLRPC.Chat> arrayList = updates.chats;
                if (arrayList == null || arrayList.isEmpty()) {
                    lj7Var6.getNotificationCenter().k(32, new Object[0]);
                    return;
                } else {
                    lj7Var6.getNotificationCenter().k(31, Long.valueOf(updates.chats.get(0).id));
                    return;
                }
            case 8:
                lj7 lj7Var7 = (lj7) this.b;
                TLRPC.messages_SponsoredMessages messages_sponsoredmessages = (TLRPC.messages_SponsoredMessages) this.c;
                lj7Var7.getClass();
                lj7Var7.k4(messages_sponsoredmessages.users, false);
                lj7Var7.d4(messages_sponsoredmessages.chats, false);
                return;
            case 9:
                xmc xmcVar = (xmc) this.b;
                Runnable runnable = (Runnable) this.c;
                if (xmcVar != null) {
                    xmcVar.a(null);
                }
                if (runnable != null) {
                    runnable.run();
                    return;
                }
                return;
            case 10:
                ka2 ka2Var = (ka2) this.b;
                TLRPC.TL_error tL_error = (TLRPC.TL_error) this.c;
                if (ka2Var != null) {
                    ka2Var.a(tL_error);
                    return;
                }
                return;
            case 11:
                ((zq2) this.b).a(0, (TLRPC.TL_error) this.c);
                return;
            case 12:
                lj7 lj7Var8 = (lj7) this.b;
                ((lb7) this.c).a(lj7Var8.R4);
                lj7Var8.Q4 = false;
                return;
            case 13:
                fw2 fw2Var = (fw2) this.b;
                TLRPC.User user = (TLRPC.User) this.c;
                if (fw2Var != null) {
                    fw2Var.accept(user);
                    return;
                }
                return;
            case 14:
                ConnectionsManager connectionsManager = (ConnectionsManager) this.b;
                connectionsManager.sendRequest((TLRPC.TL_auth_logOut) this.c, new r75(connectionsManager, (byte) 11));
                return;
            case 15:
                lj7 lj7Var9 = (lj7) this.b;
                TLRPC.updates_Difference updates_difference = (TLRPC.updates_Difference) this.c;
                lj7Var9.k1.clear();
                lj7Var9.r1.clear();
                lj7Var9.k4(updates_difference.users, false);
                lj7Var9.d4(updates_difference.chats, false);
                return;
            case 16:
                lj7 lj7Var10 = (lj7) this.b;
                ab7 ab7Var = (ab7) this.c;
                long B0 = ab7.B0(ab7Var.k);
                int f1 = ab7Var.f1();
                to6 to6Var = lj7Var10.C0;
                ArrayList arrayList2 = (ArrayList) to6Var.f(B0);
                if (arrayList2 == null) {
                    arrayList2 = io4.s(to6Var, B0);
                }
                if (arrayList2.contains(Integer.valueOf(f1))) {
                    return;
                }
                arrayList2.add(Integer.valueOf(f1));
                return;
            case 17:
                ej7 ej7Var = (ej7) this.b;
                TLObject tLObject = (TLObject) this.c;
                ej7Var.c = false;
                ej7Var.d = true;
                if (tLObject instanceof TL_account.TL_savedMusicIds) {
                    ej7Var.b.addAll(((TL_account.TL_savedMusicIds) tLObject).ids);
                }
                rv7.f(ej7Var.a).k(rv7.Y3, new Object[0]);
                return;
            case 18:
                zl7 zl7Var = (zl7) this.b;
                ah2 ah2Var = (ah2) this.c;
                try {
                    try {
                        try {
                            try {
                                ArrayList arrayList3 = new ArrayList();
                                ?? r15 = 0;
                                ?? queryFinalized2 = zl7Var.b.queryFinalized("SELECT data FROM gift_themes", new Object[0]);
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
                                        sQLiteCursor3 = queryFinalized2;
                                        z = true;
                                        zl7Var.p(e, z);
                                        break;
                                    } catch (Exception e2) {
                                        e = e2;
                                        sQLiteCursor3 = queryFinalized2;
                                        bg4.g(e, true);
                                        if (sQLiteCursor3 != null) {
                                            sQLiteCursor3.dispose();
                                        }
                                        bm.f3(new ca7(ah2Var, b));
                                        return;
                                    } catch (Throwable th) {
                                        th = th;
                                        sQLiteCursor3 = queryFinalized2;
                                        if (sQLiteCursor3 != null) {
                                            sQLiteCursor3.dispose();
                                        }
                                        throw th;
                                    }
                                }
                                queryFinalized2.dispose();
                                bm.f3(new af7(ah2Var, arrayList3, (byte) 23));
                                return;
                            } catch (SQLiteException e3) {
                                e = e3;
                                sQLiteCursor3 = null;
                            }
                        } catch (SQLiteException e4) {
                            e = e4;
                            z = true;
                            sQLiteCursor3 = null;
                        }
                    } catch (Exception e5) {
                        e = e5;
                        sQLiteCursor3 = null;
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor3 = null;
                    }
                } catch (Throwable th3) {
                    th = th3;
                }
            case 19:
                ((lh7) this.b).a(((int[]) this.c)[0]);
                return;
            case 20:
                zl7 zl7Var2 = (zl7) this.b;
                SQLiteDatabase sQLiteDatabase3 = (SQLiteDatabase) this.c;
                while (true) {
                    try {
                        Thread.sleep(50L);
                        boolean j = zl7Var2.j();
                        synchronized (zl7Var2.V) {
                            if (zl7Var2.W != sQLiteDatabase3) {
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
            case 21:
                zl7 zl7Var3 = (zl7) this.b;
                va vaVar = (va) this.c;
                try {
                    try {
                        zl7Var3.b.beginTransaction();
                        String[] strArr = {"messages_v2", "messages_topics"};
                        int i7 = 0;
                        int i8 = 0;
                        while (i7 < i5) {
                            try {
                                String str = strArr[i7];
                                ArrayList arrayList4 = new ArrayList();
                                ArrayList arrayList5 = new ArrayList();
                                SQLiteCursor queryFinalized3 = zl7Var3.b.queryFinalized("SELECT mid, uid, custom_params FROM " + str + " WHERE custom_params IS NOT NULL", new Object[i6]);
                                int i9 = i6;
                                while (queryFinalized3.next()) {
                                    try {
                                        NativeByteBuffer byteBufferValue3 = queryFinalized3.byteBufferValue(i5);
                                        if (byteBufferValue3 != null) {
                                            TLRPC.TL_message tL_message = new TLRPC.TL_message();
                                            x97.b(tL_message, byteBufferValue3);
                                            byteBufferValue3.reuse();
                                            boolean z3 = tL_message.voiceTranscriptionLocal;
                                            if (z3 || tL_message.videoSpeechLanguage != null) {
                                                if (tL_message.videoSpeechLanguage != null) {
                                                    tL_message.videoSpeechLanguage = r5;
                                                    if (!z3) {
                                                        int i10 = i6;
                                                        i3 = i7;
                                                        long intValue = queryFinalized3.intValue(i6);
                                                        long longValue = queryFinalized3.longValue(1);
                                                        i4 = i10;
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
                                                int i11 = i7;
                                                i9++;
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
                                                i7 = i11;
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
                                        i = i8;
                                        z2 = true;
                                        sQLiteCursor = queryFinalized3;
                                        try {
                                            zl7Var3.p(e, z2);
                                            sQLiteDatabase2 = zl7Var3.b;
                                            if (sQLiteDatabase2 != null) {
                                            }
                                            if (sQLiteCursor != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                            bm.f3(new ji7((Object) vaVar, i, (byte) 1));
                                            return;
                                        } catch (Throwable th4) {
                                            th = th4;
                                            sQLiteDatabase = zl7Var3.b;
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
                                        sQLiteDatabase = zl7Var3.b;
                                        if (sQLiteDatabase != null) {
                                        }
                                        if (sQLiteCursor != null) {
                                        }
                                        if (sQLitePreparedStatement != null) {
                                        }
                                        throw th;
                                    }
                                }
                                int i12 = i7;
                                queryFinalized3.dispose();
                                SQLitePreparedStatement executeFast = zl7Var3.b.executeFast("UPDATE " + str + " SET custom_params = ? WHERE mid = ? AND uid = ?");
                                int i13 = 0;
                                sQLiteCursor = r5;
                                while (i13 < arrayList4.size()) {
                                    try {
                                        try {
                                            executeFast.requery();
                                            c = x97.c((TLRPC.Message) arrayList5.get(i13));
                                            if (c != null) {
                                                z2 = true;
                                                try {
                                                    executeFast.bindByteBuffer(1, c);
                                                } catch (Exception e7) {
                                                    e = e7;
                                                    sQLitePreparedStatement = executeFast;
                                                    i = i8;
                                                    sQLiteCursor = sQLiteCursor;
                                                    zl7Var3.p(e, z2);
                                                    sQLiteDatabase2 = zl7Var3.b;
                                                    if (sQLiteDatabase2 != null) {
                                                    }
                                                    if (sQLiteCursor != null) {
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                    }
                                                    bm.f3(new ji7((Object) vaVar, i, (byte) 1));
                                                    return;
                                                } catch (Throwable th6) {
                                                    th = th6;
                                                    sQLitePreparedStatement = executeFast;
                                                    sQLiteDatabase = zl7Var3.b;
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
                                            i2 = i13;
                                            executeFast.bindInteger(2, (int) ((long[]) arrayList4.get(i13))[0]);
                                            i = i8;
                                        } catch (Exception e8) {
                                            e = e8;
                                            i = i8;
                                        }
                                        try {
                                            executeFast.bindLong(3, ((long[]) arrayList4.get(i2))[1]);
                                            executeFast.step();
                                            if (c != null) {
                                                c.reuse();
                                            }
                                            i13 = i2 + 1;
                                            i8 = i;
                                            sQLiteCursor = null;
                                        } catch (Exception e9) {
                                            e = e9;
                                            sQLitePreparedStatement = executeFast;
                                            sQLiteCursor = null;
                                            z2 = true;
                                            zl7Var3.p(e, z2);
                                            sQLiteDatabase2 = zl7Var3.b;
                                            if (sQLiteDatabase2 != null) {
                                                sQLiteDatabase2.commitTransaction();
                                            }
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                            }
                                            if (sQLitePreparedStatement != null) {
                                                sQLitePreparedStatement.dispose();
                                            }
                                            bm.f3(new ji7((Object) vaVar, i, (byte) 1));
                                            return;
                                        }
                                    } catch (Throwable th7) {
                                        th = th7;
                                        sQLitePreparedStatement = executeFast;
                                        sQLiteCursor = null;
                                    }
                                }
                                i = i8;
                                executeFast.dispose();
                                try {
                                    i8 = str.equals("messages_v2") ? i9 : i;
                                    i7 = i12 + 1;
                                    r5 = 0;
                                    i5 = 2;
                                    i6 = 0;
                                } catch (Exception e10) {
                                    e = e10;
                                    sQLiteCursor2 = null;
                                    z2 = true;
                                    sQLitePreparedStatement = null;
                                    sQLiteCursor = sQLiteCursor2;
                                    zl7Var3.p(e, z2);
                                    sQLiteDatabase2 = zl7Var3.b;
                                    if (sQLiteDatabase2 != null) {
                                    }
                                    if (sQLiteCursor != null) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    bm.f3(new ji7((Object) vaVar, i, (byte) 1));
                                    return;
                                }
                            } catch (Exception e11) {
                                e = e11;
                                i = i8;
                                sQLiteCursor2 = null;
                                z2 = true;
                                sQLitePreparedStatement = null;
                                sQLiteCursor = sQLiteCursor2;
                                zl7Var3.p(e, z2);
                                sQLiteDatabase2 = zl7Var3.b;
                                if (sQLiteDatabase2 != null) {
                                }
                                if (sQLiteCursor != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                bm.f3(new ji7((Object) vaVar, i, (byte) 1));
                                return;
                            }
                        }
                        i = i8;
                        zl7Var3.b.executeFast("DELETE FROM video_captions").stepThis().dispose();
                        SQLiteDatabase sQLiteDatabase4 = zl7Var3.b;
                        if (sQLiteDatabase4 != null) {
                            sQLiteDatabase4.commitTransaction();
                        }
                    } catch (Exception e12) {
                        e = e12;
                        sQLiteCursor2 = null;
                        i = 0;
                    }
                    bm.f3(new ji7((Object) vaVar, i, (byte) 1));
                    return;
                } catch (Throwable th8) {
                    th = th8;
                    sQLiteCursor = null;
                    break;
                }
            case 22:
                zl7 zl7Var4 = (zl7) this.b;
                TLRPC.ChatParticipants chatParticipants = (TLRPC.ChatParticipants) this.c;
                try {
                    try {
                        queryFinalized = zl7Var4.b.queryFinalized("SELECT info, pinned, online, inviter FROM chat_settings_v2 WHERE uid = " + chatParticipants.chat_id, new Object[0]);
                    } catch (Throwable th9) {
                        th = th9;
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
                        bm.f3(new wk7(zl7Var4, tL_chatFull, b2));
                        SQLitePreparedStatement executeFast2 = zl7Var4.b.executeFast("REPLACE INTO chat_settings_v2 VALUES(?, ?, ?, ?, ?, ?, ?)");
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
                    sQLiteCursor4 = queryFinalized;
                    zl7Var4.p(e, true);
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    return;
                } catch (Throwable th10) {
                    th = th10;
                    sQLiteCursor4 = queryFinalized;
                    if (sQLiteCursor4 != null) {
                        sQLiteCursor4.dispose();
                    }
                    throw th;
                }
                return;
            case 23:
                ((ah2) this.b).a((ArrayList) this.c);
                return;
            case 24:
                ((zl7) this.b).getMessagesController().Z3((TLRPC.TL_updates) this.c, false);
                return;
            case 25:
                ((vec) this.b).a((ArrayList) this.c);
                return;
            case 26:
                x2c x2cVar = (x2c) this.b;
                cl7 cl7Var = (cl7) this.c;
                y2c.a(x2cVar);
                cl7Var.run();
                return;
            case 27:
                ((zl7) this.b).D((qi7) this.c);
                return;
            case 28:
                zl7 zl7Var5 = (zl7) this.b;
                List<TLRPC.ChatTheme> list = (List) this.c;
                try {
                    try {
                        sQLitePreparedStatement2 = zl7Var5.b.executeFast("REPLACE INTO gift_themes VALUES(?, ?)");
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
                    } catch (Throwable th11) {
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        throw th11;
                    }
                } catch (SQLiteException e15) {
                    zl7Var5.p(e15, true);
                    if (sQLitePreparedStatement2 == null) {
                        return;
                    }
                    sQLitePreparedStatement2.dispose();
                    return;
                } catch (Exception e16) {
                    bg4.g(e16, true);
                    if (sQLitePreparedStatement2 != null) {
                        sQLitePreparedStatement2.dispose();
                        return;
                    }
                    return;
                }
            default:
                ((sr0) this.b).a((ul7) this.c);
                return;
        }
    }
}
