// default package

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.tl.TL_stories;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class ms7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ et7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ ms7(et7 et7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = et7Var;
        this.d = j;
        this.c = arrayList;
    }

    private final void a() {
        et7 et7Var = this.b;
        ArrayList arrayList = this.c;
        long j = this.d;
        try {
            String join = TextUtils.join(", ", arrayList);
            SQLiteDatabase sQLiteDatabase = et7Var.b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM topics WHERE did = " + j + " AND topic_id IN (" + join + ")").stepThis().dispose();
            try {
                et7Var.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j + " AND mid IN (SELECT mid FROM messages_topics WHERE uid = " + j + " AND topic_id IN (" + join + "))").stepThis().dispose();
            } catch (SQLiteException e) {
                e.printStackTrace();
            }
            SQLiteDatabase sQLiteDatabase2 = et7Var.b;
            Locale locale2 = Locale.US;
            sQLiteDatabase2.executeFast("DELETE FROM messages_topics WHERE uid = " + j + " AND topic_id IN (" + join + ")").stepThis().dispose();
        } catch (SQLiteException e2) {
            e2.printStackTrace();
        }
    }

    private final void b() {
        Exception exc;
        Throwable th;
        SQLitePreparedStatement executeFast;
        et7 et7Var = this.b;
        long j = this.d;
        ArrayList arrayList = this.c;
        long j2 = -j;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                et7Var.b.executeFast("DELETE FROM channel_users_v2 WHERE did = " + j2).stepThis().dispose();
                et7Var.b.beginTransaction();
                executeFast = et7Var.b.executeFast("REPLACE INTO channel_users_v2 VALUES(?, ?, ?, ?)");
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (Exception e) {
            exc = e;
        }
        try {
            int currentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            for (int i = 0; i < arrayList.size(); i++) {
                TLRPC.ChannelParticipant channelParticipant = (TLRPC.ChannelParticipant) arrayList.get(i);
                executeFast.requery();
                executeFast.bindLong(1, j2);
                executeFast.bindLong(2, fi7.F1(channelParticipant.peer));
                executeFast.bindInteger(3, currentTimeMillis);
                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(channelParticipant.getObjectSize());
                channelParticipant.serializeToStream(nativeByteBuffer);
                executeFast.bindByteBuffer(4, nativeByteBuffer);
                executeFast.step();
                nativeByteBuffer.reuse();
                currentTimeMillis--;
            }
            executeFast.dispose();
            et7Var.b.commitTransaction();
            et7Var.H0(j, true, null, false, true, 0);
            SQLiteDatabase sQLiteDatabase = et7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            exc = e2;
            sQLitePreparedStatement = executeFast;
            et7Var.p(exc, true);
            SQLiteDatabase sQLiteDatabase2 = et7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th3) {
            th = th3;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = et7Var.b;
            if (sQLiteDatabase3 != null) {
                sQLiteDatabase3.commitTransaction();
            }
            if (sQLitePreparedStatement == null) {
                throw th;
            }
            sQLitePreparedStatement.dispose();
            throw th;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:43:0x0148, code lost:
    
        if (r1 != null) goto L45;
     */
    /* JADX WARN: Code restructure failed: missing block: B:44:0x015a, code lost:
    
        r11.b.commitTransaction();
     */
    /* JADX WARN: Code restructure failed: missing block: B:45:0x015f, code lost:
    
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:46:0x0157, code lost:
    
        r1.dispose();
     */
    /* JADX WARN: Code restructure failed: missing block: B:50:0x0155, code lost:
    
        if (r1 == null) goto L46;
     */
    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:103:0x03df  */
    /* JADX WARN: Removed duplicated region for block: B:107:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:111:0x03eb  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x03f0  */
    /* JADX WARN: Removed duplicated region for block: B:257:0x0487  */
    /* JADX WARN: Removed duplicated region for block: B:259:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0164  */
    /* JADX WARN: Type inference failed for: r1v0, types: [byte] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        boolean z;
        SQLitePreparedStatement sQLitePreparedStatement;
        et7 et7Var;
        boolean z2;
        SQLiteCursor sQLiteCursor2;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        ArrayList arrayList;
        ArrayList arrayList2;
        SQLitePreparedStatement sQLitePreparedStatement2;
        SQLitePreparedStatement sQLitePreparedStatement3;
        ?? r1 = this.a;
        byte b = 19;
        int i = 4;
        int i2 = 7;
        int i3 = 3;
        et7 et7Var2 = this.b;
        ArrayList arrayList3 = this.c;
        long j = this.d;
        int i4 = 1;
        boolean z3 = false;
        Object[] objArr = null;
        switch (r1) {
            case 0:
                ArrayList arrayList4 = new ArrayList();
                try {
                    String join = TextUtils.join(",", arrayList3);
                    SQLiteDatabase sQLiteDatabase = et7Var2.b;
                    Locale locale = Locale.US;
                    boolean z4 = false;
                    sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j + " AND mid IN (" + join + ")", new Object[0]);
                    while (sQLiteCursor.next()) {
                        try {
                            try {
                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(z4 ? 1 : 0);
                                if (byteBufferValue != null) {
                                    try {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z4), z4);
                                        if (TLdeserialize != null) {
                                            TLdeserialize.readAttachPath(byteBufferValue, et7Var2.getUserConfig().n);
                                            if (!TLdeserialize.out && TLdeserialize.media_unread && fi7.d5(TLdeserialize)) {
                                                z4 = false;
                                                arrayList4.add(new fi7(et7Var2.currentAccount, TLdeserialize, false, false));
                                                byteBufferValue.reuse();
                                            }
                                        }
                                        byteBufferValue.reuse();
                                        z4 = false;
                                    } catch (Throwable th) {
                                        byteBufferValue.reuse();
                                        throw th;
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                z = true;
                                et7Var2.p(e, z);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                if (arrayList4.isEmpty()) {
                                }
                            }
                        } catch (Throwable th2) {
                            th = th2;
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            throw th;
                        }
                    }
                    sQLiteCursor.dispose();
                } catch (Exception e2) {
                    e = e2;
                    z = true;
                    sQLiteCursor = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                }
                if (arrayList4.isEmpty()) {
                    cn.g3(new q71(et7Var2, arrayList4, b));
                    return;
                }
                return;
            case 1:
                et7 et7Var3 = this.b;
                try {
                    ArrayList arrayList5 = new ArrayList();
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase2 = et7Var3.b;
                    Locale locale2 = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data, mid, date, uid, custom_params FROM messages_v2 WHERE mid IN (" + TextUtils.join(",", arrayList3) + ") AND uid = " + j, new Object[0]);
                    while (queryFinalized.next()) {
                        try {
                            try {
                                try {
                                    NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(z3 ? 1 : 0);
                                    if (byteBufferValue2 != null) {
                                        TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(z3), z3);
                                        TLdeserialize2.readAttachPath(byteBufferValue2, et7Var3.getUserConfig().n);
                                        byteBufferValue2.reuse();
                                        if (TLdeserialize2.media != null) {
                                            try {
                                                boolean a = et7Var3.a(TLdeserialize2, arrayList5, arrayList7, arrayList6, true);
                                                ArrayList arrayList9 = arrayList5;
                                                arrayList = arrayList7;
                                                arrayList2 = arrayList6;
                                                if (a) {
                                                    TLRPC.MessageMedia messageMedia = TLdeserialize2.media;
                                                    if (messageMedia.document != null) {
                                                        messageMedia.document = new TLRPC.TL_documentEmpty();
                                                    } else if (messageMedia.photo != null) {
                                                        messageMedia.photo = new TLRPC.TL_photoEmpty();
                                                    }
                                                    TLdeserialize2.media.flags &= -2;
                                                    TLdeserialize2.id = queryFinalized.intValue(1);
                                                    TLdeserialize2.date = queryFinalized.intValue(2);
                                                    arrayList5 = arrayList9;
                                                    TLdeserialize2.dialog_id = queryFinalized.longValue(3);
                                                    NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(4);
                                                    if (byteBufferValue3 != null) {
                                                        dh7.b(TLdeserialize2, byteBufferValue3);
                                                        byteBufferValue3.reuse();
                                                    }
                                                    arrayList8.add(TLdeserialize2);
                                                    arrayList6 = arrayList2;
                                                    arrayList7 = arrayList;
                                                    z3 = false;
                                                } else {
                                                    arrayList5 = arrayList9;
                                                    arrayList6 = arrayList2;
                                                    arrayList7 = arrayList;
                                                }
                                            } catch (Exception e3) {
                                                e = e3;
                                                et7Var3 = et7Var3;
                                                et7Var = et7Var3;
                                                z2 = true;
                                                sQLiteCursor2 = queryFinalized;
                                                sQLitePreparedStatement = null;
                                                try {
                                                    et7Var.p(e, z2);
                                                    if (sQLiteCursor2 != null) {
                                                        sQLiteCursor2.dispose();
                                                    }
                                                    if (sQLitePreparedStatement == null) {
                                                        return;
                                                    }
                                                    sQLitePreparedStatement.dispose();
                                                    return;
                                                } catch (Throwable th4) {
                                                    th = th4;
                                                    if (sQLiteCursor2 != null) {
                                                    }
                                                    if (sQLitePreparedStatement != null) {
                                                    }
                                                    throw th;
                                                }
                                            }
                                        }
                                    }
                                    arrayList = arrayList7;
                                    arrayList2 = arrayList6;
                                    arrayList6 = arrayList2;
                                    arrayList7 = arrayList;
                                    z3 = false;
                                } catch (Exception e4) {
                                    e = e4;
                                }
                            } catch (Exception e5) {
                                e = e5;
                                et7Var = et7Var3;
                                sQLiteCursor2 = queryFinalized;
                                z2 = true;
                            }
                        } catch (Throwable th5) {
                            th = th5;
                            sQLiteCursor2 = queryFinalized;
                            sQLitePreparedStatement = null;
                            if (sQLiteCursor2 != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    ArrayList arrayList10 = arrayList7;
                    ArrayList arrayList11 = arrayList6;
                    queryFinalized.dispose();
                    et7Var3.E(arrayList10, true);
                    if (arrayList8.isEmpty()) {
                        et7Var = et7Var3;
                        sQLitePreparedStatement = null;
                    } else {
                        sQLitePreparedStatement = et7Var3.b.executeFast("REPLACE INTO messages_v2 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?, ?)");
                        int i5 = 0;
                        while (true) {
                            try {
                                try {
                                    byte b2 = 12;
                                    if (i5 < arrayList8.size()) {
                                        TLRPC.Message message = (TLRPC.Message) arrayList8.get(i5);
                                        fi7.E5(message);
                                        NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(message.getObjectSize());
                                        message.serializeToStream(nativeByteBuffer3);
                                        sQLitePreparedStatement.requery();
                                        sQLitePreparedStatement.bindInteger(i4, message.id);
                                        sQLitePreparedStatement.bindLong(2, message.dialog_id);
                                        sQLitePreparedStatement.bindInteger(i3, fi7.j2(message));
                                        sQLitePreparedStatement.bindInteger(i, message.send_state);
                                        sQLitePreparedStatement.bindInteger(5, message.date);
                                        sQLitePreparedStatement.bindByteBuffer(6, nativeByteBuffer3);
                                        sQLitePreparedStatement.bindInteger(i2, (message.out || message.from_scheduled) ? 1 : 0);
                                        sQLitePreparedStatement.bindInteger(8, message.ttl);
                                        if ((message.flags & 1024) != 0) {
                                            sQLitePreparedStatement.bindInteger(9, message.views);
                                        } else {
                                            sQLitePreparedStatement.bindInteger(9, et7.d0(message));
                                        }
                                        if (message.replyStory != null) {
                                            NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(message.replyStory.getObjectSize());
                                            message.replyStory.serializeToStream(nativeByteBuffer4);
                                            sQLitePreparedStatement.bindByteBuffer(10, nativeByteBuffer4);
                                            nativeByteBuffer = nativeByteBuffer4;
                                        } else {
                                            sQLitePreparedStatement.bindNull(10);
                                            nativeByteBuffer = null;
                                        }
                                        int i6 = message.stickerVerified;
                                        sQLitePreparedStatement.bindInteger(11, i6 == 0 ? 1 : i6 == 2 ? 2 : 0);
                                        sQLitePreparedStatement.bindInteger(12, message.mentioned ? 1 : 0);
                                        sQLitePreparedStatement.bindInteger(13, message.forwards);
                                        if (message.replies != null) {
                                            NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(message.replies.getObjectSize());
                                            message.replies.serializeToStream(nativeByteBuffer5);
                                            sQLitePreparedStatement.bindByteBuffer(14, nativeByteBuffer5);
                                            nativeByteBuffer2 = nativeByteBuffer5;
                                        } else {
                                            sQLitePreparedStatement.bindNull(14);
                                            nativeByteBuffer2 = null;
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader = message.reply_to;
                                        if (messageReplyHeader != null) {
                                            int i7 = messageReplyHeader.reply_to_top_id;
                                            if (i7 == 0) {
                                                i7 = messageReplyHeader.reply_to_msg_id;
                                            }
                                            sQLitePreparedStatement.bindInteger(15, i7);
                                        } else {
                                            sQLitePreparedStatement.bindInteger(15, 0);
                                        }
                                        TLRPC.Peer peer = message.peer_id;
                                        sQLitePreparedStatement.bindLong(16, peer != null ? peer.channel_id : 0L);
                                        NativeByteBuffer c = dh7.c(message);
                                        if (c != null) {
                                            sQLitePreparedStatement.bindByteBuffer(16, c);
                                        } else {
                                            sQLitePreparedStatement.bindNull(17);
                                        }
                                        if ((message.flags & 131072) != 0) {
                                            et7Var = et7Var3;
                                            try {
                                                sQLitePreparedStatement.bindLong(18, message.grouped_id);
                                            } catch (Exception e6) {
                                                e = e6;
                                                z2 = true;
                                                sQLiteCursor2 = null;
                                                et7Var.p(e, z2);
                                                if (sQLiteCursor2 != null) {
                                                }
                                                if (sQLitePreparedStatement == null) {
                                                }
                                                sQLitePreparedStatement.dispose();
                                                return;
                                            }
                                        } else {
                                            et7Var = et7Var3;
                                            sQLitePreparedStatement.bindNull(18);
                                        }
                                        TLRPC.MessageReplyHeader messageReplyHeader2 = message.reply_to;
                                        if (messageReplyHeader2 != null) {
                                            sQLitePreparedStatement.bindInteger(19, messageReplyHeader2.story_id);
                                        } else {
                                            sQLitePreparedStatement.bindInteger(19, 0);
                                        }
                                        sQLitePreparedStatement.step();
                                        nativeByteBuffer3.reuse();
                                        if (nativeByteBuffer2 != null) {
                                            nativeByteBuffer2.reuse();
                                        }
                                        if (c != null) {
                                            c.reuse();
                                        }
                                        if (nativeByteBuffer != null) {
                                            nativeByteBuffer.reuse();
                                        }
                                        i5++;
                                        et7Var3 = et7Var;
                                        i = 4;
                                        i4 = 1;
                                        i2 = 7;
                                        i3 = 3;
                                    } else {
                                        et7Var = et7Var3;
                                        if (sQLitePreparedStatement != null) {
                                            sQLitePreparedStatement.dispose();
                                            sQLitePreparedStatement = null;
                                        }
                                        cn.g3(new q71(et7Var, arrayList8, b2));
                                    }
                                } catch (Throwable th6) {
                                    th = th6;
                                    sQLiteCursor2 = null;
                                    if (sQLiteCursor2 != null) {
                                        sQLiteCursor2.dispose();
                                    }
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                    }
                                    throw th;
                                }
                            } catch (Exception e7) {
                                e = e7;
                                et7Var = et7Var3;
                                z2 = true;
                                sQLiteCursor2 = null;
                                et7Var.p(e, z2);
                                if (sQLiteCursor2 != null) {
                                }
                                if (sQLitePreparedStatement == null) {
                                }
                                sQLitePreparedStatement.dispose();
                                return;
                            }
                        }
                    }
                    cn.g3(new q71(et7Var, arrayList11, (byte) 13));
                    et7Var.getFileLoader().getClass();
                    ok4.r(0, arrayList5);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                } catch (Exception e8) {
                    e = e8;
                    et7Var = et7Var3;
                    z2 = true;
                    sQLitePreparedStatement = null;
                } catch (Throwable th7) {
                    th = th7;
                    sQLitePreparedStatement = null;
                }
                sQLitePreparedStatement.dispose();
                return;
            case 2:
                try {
                    try {
                        et7Var2.b.beginTransaction();
                        et7Var2.b.executeFast("DELETE FROM profile_stories_albums WHERE dialog_id = " + j).stepThis().dispose();
                        sQLitePreparedStatement3 = et7Var2.b.executeFast("REPLACE INTO profile_stories_albums VALUES(?, ?, ?, ?)");
                        for (int i8 = 0; i8 < arrayList3.size(); i8++) {
                            try {
                                npb npbVar = (npb) arrayList3.get(i8);
                                sQLitePreparedStatement3.requery();
                                sQLitePreparedStatement3.bindLong(1, j);
                                sQLitePreparedStatement3.bindInteger(2, npbVar.a);
                                sQLitePreparedStatement3.bindInteger(3, i8);
                                TL_stories.TL_storyAlbum tL_storyAlbum = new TL_stories.TL_storyAlbum();
                                tL_storyAlbum.album_id = npbVar.a;
                                tL_storyAlbum.title = npbVar.b;
                                tL_storyAlbum.icon_photo = npbVar.c;
                                tL_storyAlbum.icon_video = npbVar.d;
                                NativeByteBuffer nativeByteBuffer6 = new NativeByteBuffer(tL_storyAlbum.getObjectSize());
                                tL_storyAlbum.serializeToStream(nativeByteBuffer6);
                                sQLitePreparedStatement3.bindByteBuffer(4, nativeByteBuffer6);
                                sQLitePreparedStatement3.step();
                                nativeByteBuffer6.reuse();
                            } catch (Exception e9) {
                                e = e9;
                                et7Var2.p(e, true);
                                break;
                            }
                        }
                        break;
                    } catch (Throwable th8) {
                        th = th8;
                        sQLitePreparedStatement2 = r1;
                        if (sQLitePreparedStatement2 != null) {
                            sQLitePreparedStatement2.dispose();
                        }
                        et7Var2.b.commitTransaction();
                        throw th;
                    }
                } catch (Exception e10) {
                    e = e10;
                    sQLitePreparedStatement3 = null;
                } catch (Throwable th9) {
                    th = th9;
                    sQLitePreparedStatement2 = null;
                    if (sQLitePreparedStatement2 != null) {
                    }
                    et7Var2.b.commitTransaction();
                    throw th;
                }
            case 3:
                et7 et7Var4 = this.b;
                long j2 = this.d;
                ArrayList arrayList12 = this.c;
                et7Var4.V0(0, 0, j2, arrayList12);
                et7Var4.getNotificationCenter().k(68, Long.valueOf(j2), arrayList12);
                return;
            case 4:
                HashSet hashSet = new HashSet();
                int size = arrayList3.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList3.get(i9);
                    i9++;
                    TLRPC.Message message2 = (TLRPC.Message) obj;
                    if (et7Var2.getMessagesController().V3(message2)) {
                        hashSet.add(Long.valueOf(fi7.X1(j, message2)));
                        objArr = 1;
                    }
                }
                if (objArr != null) {
                    et7Var2.getMessagesController().K5(hashSet);
                    return;
                }
                return;
            case 5:
                a();
                return;
            case 6:
                b();
                return;
            case 7:
                et7 et7Var5 = this.b;
                long j3 = this.d;
                ArrayList arrayList13 = this.c;
                et7Var5.V0(0, 0, j3, arrayList13);
                et7Var5.getNotificationCenter().k(68, Long.valueOf(j3), arrayList13);
                return;
            case 8:
                et7Var2.getNotificationCenter().k(7, arrayList3, Long.valueOf(km3.y(j) ? -j : 0L), Boolean.FALSE);
                return;
            default:
                et7Var2.getMessagesController().x3(arrayList3, j);
                et7Var2.getNotificationCenter().k(7, arrayList3, 0L, Boolean.FALSE);
                return;
        }
    }

    public /* synthetic */ ms7(et7 et7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = et7Var;
        this.c = arrayList;
        this.d = j;
    }
}
