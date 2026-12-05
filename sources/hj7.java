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

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class hj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ak7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ ArrayList d;

    public /* synthetic */ hj7(ak7 ak7Var, long j, ArrayList arrayList, byte b) {
        this.a = b;
        this.b = ak7Var;
        this.c = j;
        this.d = arrayList;
    }

    private final void a() {
        ak7 ak7Var = this.b;
        ArrayList arrayList = this.d;
        long j = this.c;
        try {
            String join = TextUtils.join(", ", arrayList);
            SQLiteDatabase sQLiteDatabase = ak7Var.b;
            Locale locale = Locale.US;
            sQLiteDatabase.executeFast("DELETE FROM topics WHERE did = " + j + " AND topic_id IN (" + join + ")").stepThis().dispose();
            try {
                ak7Var.b.executeFast("DELETE FROM messages_v2 WHERE uid = " + j + " AND mid IN (SELECT mid FROM messages_topics WHERE uid = " + j + " AND topic_id IN (" + join + "))").stepThis().dispose();
            } catch (SQLiteException e) {
                e.printStackTrace();
            }
            SQLiteDatabase sQLiteDatabase2 = ak7Var.b;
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
        ak7 ak7Var = this.b;
        long j = this.c;
        ArrayList arrayList = this.d;
        long j2 = -j;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        try {
            try {
                ak7Var.b.executeFast("DELETE FROM channel_users_v2 WHERE did = " + j2).stepThis().dispose();
                ak7Var.b.beginTransaction();
                executeFast = ak7Var.b.executeFast("REPLACE INTO channel_users_v2 VALUES(?, ?, ?, ?)");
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
                executeFast.bindLong(2, e97.C1(channelParticipant.peer));
                executeFast.bindInteger(3, currentTimeMillis);
                NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(channelParticipant.getObjectSize());
                channelParticipant.serializeToStream(nativeByteBuffer);
                executeFast.bindByteBuffer(4, nativeByteBuffer);
                executeFast.step();
                nativeByteBuffer.reuse();
                currentTimeMillis--;
            }
            executeFast.dispose();
            ak7Var.b.commitTransaction();
            ak7Var.F0(j, true, null, false, true, 0);
            SQLiteDatabase sQLiteDatabase = ak7Var.b;
            if (sQLiteDatabase != null) {
                sQLiteDatabase.commitTransaction();
            }
        } catch (Exception e2) {
            exc = e2;
            sQLitePreparedStatement = executeFast;
            ak7Var.p(exc, true);
            SQLiteDatabase sQLiteDatabase2 = ak7Var.b;
            if (sQLiteDatabase2 != null) {
                sQLiteDatabase2.commitTransaction();
            }
            if (sQLitePreparedStatement != null) {
                sQLitePreparedStatement.dispose();
            }
        } catch (Throwable th3) {
            th = th3;
            sQLitePreparedStatement = executeFast;
            SQLiteDatabase sQLiteDatabase3 = ak7Var.b;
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
    /* JADX WARN: Removed duplicated region for block: B:100:0x03b6  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:108:0x03c2  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x03c7  */
    /* JADX WARN: Removed duplicated region for block: B:244:0x0483  */
    /* JADX WARN: Removed duplicated region for block: B:246:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0148  */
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
        ak7 ak7Var = this.b;
        ArrayList arrayList4 = this.d;
        long j = this.c;
        int i4 = 0;
        switch (b) {
            case 0:
                ArrayList arrayList5 = new ArrayList();
                try {
                    String join = TextUtils.join(",", arrayList4);
                    SQLiteDatabase sQLiteDatabase = ak7Var.b;
                    Locale locale = Locale.US;
                    boolean z = false;
                    sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT data FROM messages_v2 WHERE uid = " + j + " AND mid IN (" + join + ")", new Object[0]);
                    while (sQLiteCursor.next()) {
                        try {
                            try {
                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(z ? 1 : 0);
                                if (byteBufferValue != null) {
                                    try {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z), z);
                                        if (TLdeserialize != null) {
                                            TLdeserialize.readAttachPath(byteBufferValue, ak7Var.getUserConfig().n);
                                            if (!TLdeserialize.out && TLdeserialize.media_unread && e97.R4(TLdeserialize)) {
                                                z = false;
                                                arrayList5.add(new e97(ak7Var.currentAccount, TLdeserialize, false, false));
                                                byteBufferValue.reuse();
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
                                ak7Var.p(e, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                if (arrayList5.isEmpty()) {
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
                    sQLiteCursor = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                }
                if (arrayList5.isEmpty()) {
                    pl.e3(new p51(ak7Var, arrayList5, (byte) 4));
                    return;
                }
                return;
            case 1:
                ak7 ak7Var2 = this.b;
                long j2 = this.c;
                ArrayList arrayList6 = this.d;
                ak7Var2.T0(0, 0, j2, arrayList6);
                ak7Var2.getNotificationCenter().k(68, Long.valueOf(j2), arrayList6);
                return;
            case 2:
                ak7 ak7Var3 = this.b;
                try {
                    ArrayList arrayList7 = new ArrayList();
                    ArrayList arrayList8 = new ArrayList();
                    ArrayList arrayList9 = new ArrayList();
                    ArrayList arrayList10 = new ArrayList();
                    SQLiteDatabase sQLiteDatabase2 = ak7Var3.b;
                    Locale locale2 = Locale.US;
                    SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT data, mid, date, uid, custom_params FROM messages_v2 WHERE mid IN (" + TextUtils.join(",", arrayList4) + ") AND uid = " + j, new Object[0]);
                    while (queryFinalized.next()) {
                        try {
                            try {
                                NativeByteBuffer byteBufferValue2 = queryFinalized.byteBufferValue(0);
                                if (byteBufferValue2 != null) {
                                    TLRPC.Message TLdeserialize2 = TLRPC.Message.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    TLdeserialize2.readAttachPath(byteBufferValue2, ak7Var3.getUserConfig().n);
                                    byteBufferValue2.reuse();
                                    if (TLdeserialize2.media != null) {
                                        try {
                                            boolean a = ak7Var3.a(TLdeserialize2, arrayList7, arrayList9, arrayList8, true);
                                            arrayList = arrayList7;
                                            arrayList2 = arrayList9;
                                            arrayList3 = arrayList8;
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
                                                    b87.b(TLdeserialize2, byteBufferValue3);
                                                    byteBufferValue3.reuse();
                                                }
                                                arrayList10.add(TLdeserialize2);
                                            }
                                            arrayList7 = arrayList;
                                            arrayList8 = arrayList3;
                                            arrayList9 = arrayList2;
                                        } catch (Exception e3) {
                                            e = e3;
                                            ak7Var3 = ak7Var3;
                                            sQLiteCursor2 = queryFinalized;
                                            sQLitePreparedStatement = null;
                                            try {
                                                ak7Var3.p(e, true);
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
                                arrayList2 = arrayList9;
                                arrayList3 = arrayList8;
                                arrayList7 = arrayList;
                                arrayList8 = arrayList3;
                                arrayList9 = arrayList2;
                            } catch (Throwable th5) {
                                th = th5;
                                sQLiteCursor2 = queryFinalized;
                                sQLitePreparedStatement = null;
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e4) {
                            e = e4;
                        }
                    }
                    ArrayList arrayList11 = arrayList7;
                    ArrayList arrayList12 = arrayList9;
                    ArrayList arrayList13 = arrayList8;
                    queryFinalized.dispose();
                    ak7Var3.E(arrayList12, true);
                    if (arrayList10.isEmpty()) {
                        sQLitePreparedStatement = null;
                    } else {
                        sQLitePreparedStatement = ak7Var3.b.executeFast("REPLACE INTO messages_v2 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, ?, 0, ?, ?, ?)");
                        int i5 = 0;
                        while (true) {
                            try {
                                byte b2 = 13;
                                if (i5 < arrayList10.size()) {
                                    TLRPC.Message message = (TLRPC.Message) arrayList10.get(i5);
                                    e97.r5(message);
                                    NativeByteBuffer nativeByteBuffer3 = new NativeByteBuffer(message.getObjectSize());
                                    message.serializeToStream(nativeByteBuffer3);
                                    sQLitePreparedStatement.requery();
                                    sQLitePreparedStatement.bindInteger(1, message.id);
                                    ArrayList arrayList14 = arrayList10;
                                    sQLitePreparedStatement.bindLong(2, message.dialog_id);
                                    sQLitePreparedStatement.bindInteger(i3, e97.d2(message));
                                    sQLitePreparedStatement.bindInteger(i, message.send_state);
                                    sQLitePreparedStatement.bindInteger(5, message.date);
                                    sQLitePreparedStatement.bindByteBuffer(6, nativeByteBuffer3);
                                    sQLitePreparedStatement.bindInteger(i2, (message.out || message.from_scheduled) ? 1 : 0);
                                    sQLitePreparedStatement.bindInteger(8, message.ttl);
                                    if ((message.flags & 1024) != 0) {
                                        sQLitePreparedStatement.bindInteger(9, message.views);
                                    } else {
                                        sQLitePreparedStatement.bindInteger(9, ak7.d0(message));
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
                                        sQLitePreparedStatement.bindByteBuffer(14, nativeByteBuffer2);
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
                                    NativeByteBuffer c = b87.c(message);
                                    if (c != null) {
                                        sQLitePreparedStatement.bindByteBuffer(16, c);
                                    } else {
                                        sQLitePreparedStatement.bindNull(17);
                                    }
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
                                    i = 4;
                                    arrayList10 = arrayList14;
                                    i2 = 7;
                                    i3 = 3;
                                } else {
                                    ArrayList arrayList15 = arrayList10;
                                    if (sQLitePreparedStatement != null) {
                                        sQLitePreparedStatement.dispose();
                                        sQLitePreparedStatement = null;
                                    }
                                    pl.e3(new p51(ak7Var3, arrayList15, b2));
                                }
                            } catch (Exception e5) {
                                e = e5;
                                sQLiteCursor2 = null;
                                ak7Var3.p(e, true);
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
                    }
                    pl.e3(new p51(ak7Var3, arrayList13, (byte) 14));
                    ak7Var3.getFileLoader().getClass();
                    ze4.q(0, arrayList11);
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
            case 3:
                try {
                    ak7Var.b.beginTransaction();
                    ak7Var.b.executeFast("DELETE FROM profile_stories_albums WHERE dialog_id = " + j).stepThis().dispose();
                    SQLitePreparedStatement executeFast = ak7Var.b.executeFast("REPLACE INTO profile_stories_albums VALUES(?, ?, ?, ?)");
                    while (i4 < arrayList4.size()) {
                        try {
                            gdb gdbVar = (gdb) arrayList4.get(i4);
                            executeFast.requery();
                            executeFast.bindLong(1, j);
                            executeFast.bindInteger(2, gdbVar.a);
                            executeFast.bindInteger(3, i4);
                            TL_stories.TL_storyAlbum tL_storyAlbum = new TL_stories.TL_storyAlbum();
                            tL_storyAlbum.album_id = gdbVar.a;
                            tL_storyAlbum.title = gdbVar.b;
                            tL_storyAlbum.icon_photo = gdbVar.c;
                            tL_storyAlbum.icon_video = gdbVar.d;
                            NativeByteBuffer nativeByteBuffer4 = new NativeByteBuffer(tL_storyAlbum.getObjectSize());
                            tL_storyAlbum.serializeToStream(nativeByteBuffer4);
                            executeFast.bindByteBuffer(4, nativeByteBuffer4);
                            executeFast.step();
                            nativeByteBuffer4.reuse();
                            i4++;
                        } catch (Exception e7) {
                            e = e7;
                            sQLitePreparedStatement2 = executeFast;
                            try {
                                ak7Var.p(e, true);
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                ak7Var.b.commitTransaction();
                                return;
                            } catch (Throwable th8) {
                                th = th8;
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                ak7Var.b.commitTransaction();
                                throw th;
                            }
                        } catch (Throwable th9) {
                            th = th9;
                            sQLitePreparedStatement2 = executeFast;
                            if (sQLitePreparedStatement2 != null) {
                            }
                            ak7Var.b.commitTransaction();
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
                ak7Var.b.commitTransaction();
                return;
            case 4:
                HashSet hashSet = new HashSet();
                int size = arrayList4.size();
                int i8 = 0;
                while (i8 < size) {
                    Object obj = arrayList4.get(i8);
                    i8++;
                    TLRPC.Message message2 = (TLRPC.Message) obj;
                    if (ak7Var.getMessagesController().R3(message2)) {
                        hashSet.add(Long.valueOf(e97.R1(j, message2)));
                        i4 = 1;
                    }
                }
                if (i4 != 0) {
                    ak7Var.getMessagesController().G5(hashSet);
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
                ak7 ak7Var4 = this.b;
                long j3 = this.c;
                ArrayList arrayList16 = this.d;
                ak7Var4.T0(0, 0, j3, arrayList16);
                ak7Var4.getNotificationCenter().k(68, Long.valueOf(j3), arrayList16);
                return;
            case 8:
                ak7Var.getNotificationCenter().k(7, arrayList4, Long.valueOf(uh3.y(j) ? -j : 0L), Boolean.FALSE);
                return;
            default:
                ak7Var.getMessagesController().t3(arrayList4, j);
                ak7Var.getNotificationCenter().k(7, arrayList4, 0L, Boolean.FALSE);
                return;
        }
    }

    public /* synthetic */ hj7(ak7 ak7Var, ArrayList arrayList, long j, byte b) {
        this.a = b;
        this.b = ak7Var;
        this.d = arrayList;
        this.c = j;
    }
}
