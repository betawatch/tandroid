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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class im7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn7 b;
    public final /* synthetic */ ArrayList c;
    public final /* synthetic */ long d;

    public /* synthetic */ im7(cn7 cn7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = cn7Var;
        this.d = j;
        this.c = arrayList;
    }

    private final void a() {
        cn7 cn7Var = this.b;
        ArrayList arrayList = this.c;
        long j = this.d;
        try {
            String join = TextUtils.join(", ", arrayList);
            SQLiteDatabase sQLiteDatabase = cn7Var.b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM topics WHERE did = " + j + " AND topic_id IN (" + join + ")").stepThis().dispose();
            try {
                cn7Var.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j + " AND mid IN (SELECT mid FROM messages_topics WHERE uid = " + j + " AND topic_id IN (" + join + "))").stepThis().dispose();
            } catch (SQLiteException e) {
                e.printStackTrace();
            }
            SQLiteDatabase sQLiteDatabase2 = cn7Var.b;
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
        cn7 cn7Var = this.b;
        long j = this.d;
        ArrayList arrayList = this.c;
        long j2 = -j;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                cn7Var.b.executeFast("DELETE FROM channel_users_v2 WHERE did = " + j2).stepThis().dispose();
                cn7Var.b.beginTransaction();
                executeFast = cn7Var.b.executeFast("REPLACE INTO channel_users_v2 VALUES(?, ?, ?, ?)");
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
                executeFast.bindLong(2, dc7.G1(channelParticipant.peer));
                executeFast.bindInteger(3, currentTimeMillis);
                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(channelParticipant.getObjectSize());
                channelParticipant.serializeToStream(nativeByteBuffer);
                executeFast.bindByteBuffer(4, nativeByteBuffer);
                executeFast.step();
                nativeByteBuffer.reuse();
                currentTimeMillis--;
            }
            executeFast.dispose();
            cn7Var.b.commitTransaction();
            cn7Var.J0(j, true, null, false, true, 0);
            SQLiteDatabase sQLiteDatabase = cn7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            exc = e2;
            sQLitePreparedStatement = executeFast;
            cn7Var.p(exc, true);
            SQLiteDatabase sQLiteDatabase2 = cn7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th3) {
            th = th3;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = cn7Var.b;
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

    /* JADX WARN: Finally extract failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x03d8  */
    /* JADX WARN: Removed duplicated region for block: B:106:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03e4  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x03e9  */
    /* JADX WARN: Removed duplicated region for block: B:243:0x047f  */
    /* JADX WARN: Removed duplicated region for block: B:245:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:253:0x048d  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x016d  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        SQLiteCursor sQLiteCursor2;
        SQLitePreparedStatement sQLitePreparedStatement;
        NativeByteBuffer nativeByteBuffer;
        NativeByteBuffer nativeByteBuffer2;
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        SQLitePreparedStatement sQLitePreparedStatement2;
        byte b = this.a;
        int i = 4;
        int i2 = 7;
        int i3 = 3;
        cn7 cn7Var = this.b;
        ArrayList arrayList4 = this.c;
        long j = this.d;
        SQLiteCursor sQLiteCursor3 = null;
        Object[] objArr = null;
        switch (b) {
            case 0:
                ArrayList arrayList5 = new ArrayList();
                try {
                    try {
                        String join = TextUtils.join(",", arrayList4);
                        SQLiteDatabase sQLiteDatabase = cn7Var.b;
                        Locale locale = Locale.US;
                        boolean z = false;
                        sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j + " AND mid IN (" + join + ")", new Object[0]);
                        while (sQLiteCursor.next()) {
                            try {
                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(z ? 1 : 0);
                                if (byteBufferValue != null) {
                                    try {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z), z);
                                        if (TLdeserialize != null) {
                                            TLdeserialize.readAttachPath(byteBufferValue, cn7Var.getUserConfig().n);
                                            if (!TLdeserialize.out && TLdeserialize.media_unread && dc7.f5(TLdeserialize)) {
                                                arrayList5.add(new dc7(cn7Var.currentAccount, TLdeserialize, false, false));
                                                byteBufferValue.reuse();
                                                z = false;
                                            }
                                        }
                                        byteBufferValue.reuse();
                                        z = false;
                                    } catch (Throwable th) {
                                        byteBufferValue.reuse();
                                        throw th;
                                    }
                                }
                            } catch (Exception e) {
                                e = e;
                                cn7Var.p(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                if (arrayList5.isEmpty()) {
                                }
                            }
                        }
                        sQLiteCursor.dispose();
                    } catch (Throwable th2) {
                        th = th2;
                        if (sQLiteCursor3 != null) {
                            sQLiteCursor3.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor3 = null;
                    if (sQLiteCursor3 != null) {
                    }
                    throw th;
                }
                if (arrayList5.isEmpty()) {
                    nm.h3(new i61(cn7Var, arrayList5, (byte) 20));
                    return;
                }
                return;
            case 1:
                cn7 cn7Var2 = this.b;
                try {
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    ArrayList arrayList9 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase2 = cn7Var2.b;
                    Locale locale2 = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data, mid, date, uid, custom_params FROM messages_v2 WHERE mid IN (" + TextUtils.join(",", arrayList4) + ") AND uid = " + j, new Object[0]);
                    while (queryFinalized.next()) {
                        try {
                            try {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    TLdeserialize2.readAttachPath(byteBufferValue2, cn7Var2.getUserConfig().n);
                                    byteBufferValue2.reuse();
                                    if (TLdeserialize2.media != null) {
                                        try {
                                            boolean a = cn7Var2.a(TLdeserialize2, arrayList6, arrayList8, arrayList7, true);
                                            arrayList = arrayList6;
                                            arrayList2 = arrayList8;
                                            arrayList3 = arrayList7;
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
                                                TLdeserialize2.dialog_id = queryFinalized.longValue(3);
                                                NativeByteBuffer byteBufferValue3 = queryFinalized.byteBufferValue(4);
                                                if (byteBufferValue3 != null) {
                                                    bb7.b(TLdeserialize2, byteBufferValue3);
                                                    byteBufferValue3.reuse();
                                                }
                                                arrayList9.add(TLdeserialize2);
                                            }
                                            arrayList6 = arrayList;
                                            arrayList7 = arrayList3;
                                            arrayList8 = arrayList2;
                                        } catch (Exception e3) {
                                            e = e3;
                                            cn7Var2 = cn7Var2;
                                            sQLiteCursor2 = queryFinalized;
                                            sQLitePreparedStatement = null;
                                            try {
                                                cn7Var2.p(e, true);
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
                                                    sQLiteCursor2.dispose();
                                                }
                                                if (sQLitePreparedStatement != null) {
                                                    sQLitePreparedStatement.dispose();
                                                }
                                                throw th;
                                            }
                                        }
                                    }
                                }
                                arrayList = arrayList6;
                                arrayList2 = arrayList8;
                                arrayList3 = arrayList7;
                                arrayList6 = arrayList;
                                arrayList7 = arrayList3;
                                arrayList8 = arrayList2;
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
                        } catch (Exception e4) {
                            e = e4;
                        }
                    }
                    ArrayList arrayList10 = arrayList6;
                    ArrayList arrayList11 = arrayList8;
                    ArrayList arrayList12 = arrayList7;
                    queryFinalized.dispose();
                    cn7Var2.G(arrayList11, true);
                    int i4 = 14;
                    if (arrayList9.isEmpty()) {
                        sQLitePreparedStatement = null;
                    } else {
                        sQLitePreparedStatement = cn7Var2.b.executeFast("REPLACE INTO messages_v2 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?, ?)");
                        int i5 = 0;
                        while (i5 < arrayList9.size()) {
                            try {
                                TLRPC.Message message = (TLRPC.Message) arrayList9.get(i5);
                                dc7.G5(message);
                                NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(message.getObjectSize());
                                message.serializeToStream(nativeByteBuffer3);
                                sQLitePreparedStatement.requery();
                                sQLitePreparedStatement.bindInteger(1, message.id);
                                sQLitePreparedStatement.bindLong(2, message.dialog_id);
                                sQLitePreparedStatement.bindInteger(i3, dc7.k2(message));
                                sQLitePreparedStatement.bindInteger(i, message.send_state);
                                sQLitePreparedStatement.bindInteger(5, message.date);
                                sQLitePreparedStatement.bindByteBuffer(6, nativeByteBuffer3);
                                sQLitePreparedStatement.bindInteger(i2, (message.out || message.from_scheduled) ? 1 : 0);
                                sQLitePreparedStatement.bindInteger(8, message.ttl);
                                if ((message.flags & 1024) != 0) {
                                    sQLitePreparedStatement.bindInteger(9, message.views);
                                } else {
                                    sQLitePreparedStatement.bindInteger(9, cn7.f0(message));
                                }
                                if (message.replyStory != null) {
                                    nativeByteBuffer = new NativeByteBuffer(message.replyStory.getObjectSize());
                                    message.replyStory.serializeToStream(nativeByteBuffer);
                                    sQLitePreparedStatement.bindByteBuffer(10, nativeByteBuffer);
                                } else {
                                    sQLitePreparedStatement.bindNull(10);
                                    nativeByteBuffer = null;
                                }
                                int i6 = message.stickerVerified;
                                sQLitePreparedStatement.bindInteger(11, i6 == 0 ? 1 : i6 == 2 ? 2 : 0);
                                sQLitePreparedStatement.bindInteger(12, message.mentioned ? 1 : 0);
                                sQLitePreparedStatement.bindInteger(13, message.forwards);
                                if (message.replies != null) {
                                    nativeByteBuffer2 = new NativeByteBuffer(message.replies.getObjectSize());
                                    message.replies.serializeToStream(nativeByteBuffer2);
                                    sQLitePreparedStatement.bindByteBuffer(i4, nativeByteBuffer2);
                                } else {
                                    sQLitePreparedStatement.bindNull(i4);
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
                                ukc ukcVar = message.peer_id;
                                sQLitePreparedStatement.bindLong(16, ukcVar != null ? ukcVar.channel_id : 0L);
                                NativeByteBuffer c = bb7.c(message);
                                if (c != null) {
                                    sQLitePreparedStatement.bindByteBuffer(16, c);
                                } else {
                                    sQLitePreparedStatement.bindNull(17);
                                }
                                NativeByteBuffer nativeByteBuffer4 = nativeByteBuffer2;
                                if ((message.flags & 131072) != 0) {
                                    sQLitePreparedStatement.bindLong(18, message.grouped_id);
                                } else {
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
                                if (nativeByteBuffer4 != null) {
                                    nativeByteBuffer4.reuse();
                                }
                                if (c != null) {
                                    c.reuse();
                                }
                                if (nativeByteBuffer != null) {
                                    nativeByteBuffer.reuse();
                                }
                                i5++;
                                i4 = 14;
                                i = 4;
                                i2 = 7;
                                i3 = 3;
                            } catch (Exception e5) {
                                e = e5;
                                sQLiteCursor2 = null;
                                cn7Var2.p(e, true);
                                if (sQLiteCursor2 != null) {
                                }
                                if (sQLitePreparedStatement == null) {
                                }
                                sQLitePreparedStatement.dispose();
                                return;
                            } catch (Throwable th6) {
                                th = th6;
                                sQLiteCursor2 = null;
                                if (sQLiteCursor2 != null) {
                                }
                                if (sQLitePreparedStatement != null) {
                                }
                                throw th;
                            }
                        }
                        if (sQLitePreparedStatement != null) {
                            sQLitePreparedStatement.dispose();
                            sQLitePreparedStatement = null;
                        }
                        nm.h3(new i61(cn7Var2, arrayList9, (byte) 13));
                    }
                    nm.h3(new i61(cn7Var2, arrayList12, (byte) 14));
                    cn7Var2.getFileLoader().getClass();
                    pg4.r(0, arrayList10);
                    if (sQLitePreparedStatement == null) {
                        return;
                    }
                } catch (Exception e6) {
                    e = e6;
                    sQLiteCursor2 = null;
                } catch (Throwable th7) {
                    th = th7;
                    sQLiteCursor2 = null;
                }
                sQLitePreparedStatement.dispose();
                return;
            case 2:
                try {
                    cn7Var.b.beginTransaction();
                    cn7Var.b.executeFast("DELETE FROM profile_stories_albums WHERE dialog_id = " + j).stepThis().dispose();
                    SQLitePreparedStatement executeFast = cn7Var.b.executeFast("REPLACE INTO profile_stories_albums VALUES(?, ?, ?, ?)");
                    for (int i8 = 0; i8 < arrayList4.size(); i8++) {
                        try {
                            qfb qfbVar = (qfb) arrayList4.get(i8);
                            executeFast.requery();
                            executeFast.bindLong(1, j);
                            executeFast.bindInteger(2, qfbVar.a);
                            executeFast.bindInteger(3, i8);
                            puc pucVar = new puc();
                            pucVar.album_id = qfbVar.a;
                            pucVar.title = qfbVar.b;
                            pucVar.icon_photo = qfbVar.c;
                            pucVar.icon_video = qfbVar.d;
                            NativeByteBuffer nativeByteBuffer5 = new NativeByteBuffer(pucVar.getObjectSize());
                            pucVar.serializeToStream(nativeByteBuffer5);
                            executeFast.bindByteBuffer(4, nativeByteBuffer5);
                            executeFast.step();
                            nativeByteBuffer5.reuse();
                        } catch (Exception e7) {
                            e = e7;
                            sQLitePreparedStatement2 = executeFast;
                            try {
                                cn7Var.p(e, true);
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                cn7Var.b.commitTransaction();
                                return;
                            } catch (Throwable th8) {
                                th = th8;
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                cn7Var.b.commitTransaction();
                                throw th;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            sQLitePreparedStatement2 = executeFast;
                            if (sQLitePreparedStatement2 != null) {
                            }
                            cn7Var.b.commitTransaction();
                            throw th;
                        }
                    }
                    if (executeFast != null) {
                        executeFast.dispose();
                    }
                } catch (Exception e8) {
                    e = e8;
                    sQLitePreparedStatement2 = null;
                } catch (Throwable th10) {
                    th = th10;
                    sQLitePreparedStatement2 = null;
                }
                cn7Var.b.commitTransaction();
                return;
            case 3:
                cn7 cn7Var3 = this.b;
                long j2 = this.d;
                ArrayList arrayList13 = this.c;
                cn7Var3.X0(0, 0, j2, arrayList13);
                cn7Var3.getNotificationCenter().k(68, Long.valueOf(j2), arrayList13);
                return;
            case 4:
                HashSet hashSet = new HashSet();
                int size = arrayList4.size();
                int i9 = 0;
                while (i9 < size) {
                    Object obj = arrayList4.get(i9);
                    i9++;
                    TLRPC.Message message2 = (TLRPC.Message) obj;
                    if (cn7Var.getMessagesController().V3(message2)) {
                        hashSet.add(Long.valueOf(dc7.Y1(j, message2)));
                        objArr = 1;
                    }
                }
                if (objArr != null) {
                    cn7Var.getMessagesController().K5(hashSet);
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
                cn7 cn7Var4 = this.b;
                long j3 = this.d;
                ArrayList arrayList14 = this.c;
                cn7Var4.X0(0, 0, j3, arrayList14);
                cn7Var4.getNotificationCenter().k(68, Long.valueOf(j3), arrayList14);
                return;
            case 8:
                cn7Var.getNotificationCenter().k(7, arrayList4, Long.valueOf(gj3.y(j) ? -j : 0L), Boolean.FALSE);
                return;
            default:
                cn7Var.getMessagesController().w3(arrayList4, j);
                cn7Var.getNotificationCenter().k(7, arrayList4, 0L, Boolean.FALSE);
                return;
        }
    }

    public /* synthetic */ im7(cn7 cn7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = cn7Var;
        this.c = arrayList;
        this.d = j;
    }
}
