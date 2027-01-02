// default package

import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.SerializedSizeCalculator;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class pr3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg7 b;
    public final /* synthetic */ qr3 c;

    public /* synthetic */ pr3(hg7 hg7Var, qr3 qr3Var, byte b) {
        this.a = b;
        this.b = hg7Var;
        this.c = qr3Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        SQLiteDatabase sQLiteDatabase;
        SQLiteDatabase sQLiteDatabase2;
        byte b = this.a;
        int i = 0;
        SQLitePreparedStatement sQLitePreparedStatement = null;
        qr3 qr3Var = this.c;
        hg7 hg7Var = this.b;
        switch (b) {
            case 0:
                try {
                    try {
                        sQLiteDatabase2 = hg7Var.b;
                    } catch (Exception e) {
                        xc4.g(e, true);
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    }
                    if (sQLiteDatabase2 != null) {
                        sQLitePreparedStatement = sQLiteDatabase2.executeFast("REPLACE INTO story_drafts VALUES (?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        SerializedSizeCalculator serializedSizeCalculator = new SerializedSizeCalculator();
                        qr3Var.b(serializedSizeCalculator);
                        NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(serializedSizeCalculator.length());
                        qr3Var.b(nativeByteBuffer);
                        sQLitePreparedStatement.bindLong(1, qr3Var.a);
                        sQLitePreparedStatement.bindLong(2, qr3Var.b);
                        sQLitePreparedStatement.bindByteBuffer(3, nativeByteBuffer);
                        if (qr3Var.G) {
                            i = 1;
                        } else if (qr3Var.M) {
                            i = 2;
                        }
                        sQLitePreparedStatement.bindInteger(4, i);
                        sQLitePreparedStatement.step();
                        nativeByteBuffer.reuse();
                        sQLitePreparedStatement.dispose();
                        sQLitePreparedStatement.dispose();
                        return;
                    }
                    return;
                } catch (Throwable th) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th;
                }
            default:
                try {
                    try {
                        sQLiteDatabase = hg7Var.b;
                    } catch (Exception e2) {
                        xc4.g(e2, true);
                        if (sQLitePreparedStatement == null) {
                            return;
                        }
                    }
                    if (sQLiteDatabase != null) {
                        sQLitePreparedStatement = sQLiteDatabase.executeFast("INSERT INTO story_drafts VALUES (?, ?, ?, ?)");
                        sQLitePreparedStatement.requery();
                        SerializedSizeCalculator serializedSizeCalculator2 = new SerializedSizeCalculator();
                        qr3Var.b(serializedSizeCalculator2);
                        NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(serializedSizeCalculator2.length());
                        qr3Var.b(nativeByteBuffer2);
                        sQLitePreparedStatement.bindLong(1, qr3Var.a);
                        sQLitePreparedStatement.bindLong(2, qr3Var.b);
                        sQLitePreparedStatement.bindByteBuffer(3, nativeByteBuffer2);
                        if (qr3Var.G) {
                            i = 1;
                        } else if (qr3Var.M) {
                            i = 2;
                        }
                        sQLitePreparedStatement.bindInteger(4, i);
                        sQLitePreparedStatement.step();
                        nativeByteBuffer2.reuse();
                        sQLitePreparedStatement.dispose();
                        sQLitePreparedStatement.dispose();
                        return;
                    }
                    return;
                } catch (Throwable th2) {
                    if (sQLitePreparedStatement != null) {
                        sQLitePreparedStatement.dispose();
                    }
                    throw th2;
                }
        }
    }
}
