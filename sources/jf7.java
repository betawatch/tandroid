// default package

import java.util.ArrayList;
import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class jf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ jf7(hg7 hg7Var, long j, byte b) {
        this.a = b;
        this.b = hg7Var;
        this.c = j;
    }

    @Override // java.lang.Runnable
    public final void run() {
        xj6 xj6Var;
        rd7 messagesController;
        byte b = this.a;
        SQLiteCursor sQLiteCursor = null;
        long j = this.c;
        hg7 hg7Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLiteDatabase sQLiteDatabase = hg7Var.b;
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM topics WHERE did = " + j).stepThis().dispose();
                    return;
                } catch (SQLiteException e) {
                    e.printStackTrace();
                    return;
                }
            case 1:
                try {
                    hg7Var.b.executeFast("DELETE FROM story_pushes WHERE uid = " + j).stepThis().dispose();
                    return;
                } catch (Exception e2) {
                    hg7Var.p(e2, true);
                    return;
                }
            case 2:
                hg7 hg7Var2 = this.b;
                try {
                    try {
                        long e3 = hg7Var2.getUserConfig().e();
                        SQLiteDatabase sQLiteDatabase2 = hg7Var2.b;
                        Long valueOf = Long.valueOf(e3);
                        Long valueOf2 = Long.valueOf(j);
                        Object[] objArr = new Object[2];
                        try {
                            objArr[0] = valueOf;
                            objArr[1] = valueOf2;
                            SQLiteCursor queryFinalized = sQLiteDatabase2.queryFinalized("SELECT mid FROM messages_topics WHERE uid = ? AND topic_id = ?", objArr);
                            try {
                                ArrayList arrayList = new ArrayList();
                                while (queryFinalized.next()) {
                                    arrayList.add(Integer.valueOf(queryFinalized.intValue(0)));
                                }
                                queryFinalized.dispose();
                                queryFinalized = hg7Var2.b.queryFinalized("SELECT mid, data FROM messages_v2 WHERE uid = ?", Long.valueOf(e3));
                                while (queryFinalized.next()) {
                                    int intValue = queryFinalized.intValue(0);
                                    if (!arrayList.contains(Integer.valueOf(intValue))) {
                                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(1);
                                        if (n57.Y1(e3, a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false)) == j) {
                                            arrayList.add(Integer.valueOf(intValue));
                                        }
                                        byteBufferValue.reuse();
                                    }
                                }
                                queryFinalized.dispose();
                                if (!arrayList.isEmpty()) {
                                    hg7Var2.V0(0, 0, e3, arrayList, true);
                                    hg7Var2.Y1(e3, -e3, arrayList, null);
                                    try {
                                        of7 of7Var = new of7(hg7Var2, e3, arrayList, (byte) 9);
                                        hg7Var2 = hg7Var2;
                                        pm.h3(of7Var);
                                    } catch (Exception e4) {
                                        e = e4;
                                        hg7Var2 = hg7Var2;
                                        hg7Var2.p(e, true);
                                        if (sQLiteCursor != null) {
                                            sQLiteCursor.dispose();
                                        }
                                        return;
                                    }
                                }
                            } catch (Exception e5) {
                                e = e5;
                                sQLiteCursor = queryFinalized;
                            } catch (Throwable th) {
                                th = th;
                                sQLiteCursor = queryFinalized;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        } catch (Exception e6) {
                            e = e6;
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    } catch (Throwable th3) {
                        th = th3;
                    }
                } catch (Exception e7) {
                    e = e7;
                }
                return;
            case 3:
                try {
                    hg7Var.b.executeFast("DELETE FROM wallpapers2 WHERE uid = " + j).stepThis().dispose();
                    return;
                } catch (Exception e8) {
                    hg7Var.p(e8, true);
                    return;
                }
            case 4:
                try {
                    hg7Var.b.executeFast("DELETE FROM media_counts_v2 WHERE uid = " + j).stepThis().dispose();
                    return;
                } catch (Exception e9) {
                    hg7Var.p(e9, true);
                    return;
                }
            case 5:
                try {
                    hg7Var.b.executeFast("DELETE FROM pending_tasks WHERE id = " + j).stepThis().dispose();
                    return;
                } catch (Exception e10) {
                    hg7Var.p(e10, true);
                    return;
                }
            case 6:
                long j2 = this.c;
                boolean z = true;
                try {
                    try {
                        SQLiteCursor queryFinalized2 = hg7Var.b.queryFinalized("SELECT uid, data FROM channel_admins_v3 WHERE did = " + j2, new Object[0]);
                        try {
                            xj6Var = new xj6();
                            while (queryFinalized2.next()) {
                                NativeByteBuffer byteBufferValue2 = queryFinalized2.byteBufferValue(1);
                                if (byteBufferValue2 != null) {
                                    TLRPC.ChannelParticipant TLdeserialize = TLRPC.ChannelParticipant.TLdeserialize(byteBufferValue2, byteBufferValue2.readInt32(false), false);
                                    byteBufferValue2.reuse();
                                    if (TLdeserialize != null) {
                                        xj6Var.k(queryFinalized2.longValue(0), TLdeserialize);
                                    }
                                }
                            }
                            queryFinalized2.dispose();
                            messagesController = hg7Var.getMessagesController();
                            messagesController.getClass();
                        } catch (Exception e11) {
                            e = e11;
                            sQLiteCursor = queryFinalized2;
                        } catch (Throwable th4) {
                            th = th4;
                            sQLiteCursor = queryFinalized2;
                        }
                    } catch (Exception e12) {
                        e = e12;
                    }
                } catch (Throwable th5) {
                    th = th5;
                }
                try {
                    pm.h3(new k71((Object) messagesController, j2, (Object) xj6Var, z, (byte) 5));
                    return;
                } catch (Exception e13) {
                    e = e13;
                    hg7Var.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                        return;
                    }
                    return;
                } catch (Throwable th6) {
                    th = th6;
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th;
                }
            default:
                try {
                    hg7Var.b.executeFast("DELETE FROM dialog_photos WHERE uid = " + j).stepThis().dispose();
                    hg7Var.b.executeFast("DELETE FROM dialog_photos_count WHERE uid = " + j).stepThis().dispose();
                    return;
                } catch (Exception e14) {
                    hg7Var.p(e14, true);
                    return;
                }
        }
    }
}
