// default package

import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class tq6 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ut6 b;
    public final /* synthetic */ jpd c;

    public /* synthetic */ tq6(ut6 ut6Var, jpd jpdVar, byte b) {
        this.a = b;
        this.b = ut6Var;
        this.c = jpdVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        jpd jpdVar = this.c;
        ut6 ut6Var = this.b;
        switch (b) {
            case 0:
                ut6Var.Q.k(jpdVar.set.id, jpdVar);
                ut6Var.getNotificationCenter().k(67, Long.valueOf(jpdVar.set.id), jpdVar);
                break;
            case 1:
                ut6Var.Q.k(jpdVar.set.id, jpdVar);
                ut6Var.getNotificationCenter().k(67, Long.valueOf(jpdVar.set.id), jpdVar);
                break;
            case 2:
                xj6 xj6Var = ut6Var.L[4];
                for (int i = 0; i < jpdVar.documents.size(); i++) {
                    dsb dsbVar = jpdVar.documents.get(i);
                    xj6Var.k(dsbVar.id, dsbVar);
                }
                break;
            case 3:
                try {
                    SQLitePreparedStatement executeFast = ut6Var.getMessagesStorage().b.executeFast("REPLACE INTO web_recent_v3 VALUES(?, ?, ?, ?, ?, ?, ?, ?, ?, ?)");
                    executeFast.requery();
                    executeFast.bindString(1, "s_" + jpdVar.set.id);
                    executeFast.bindInteger(2, 6);
                    executeFast.bindString(3, "");
                    executeFast.bindString(4, "");
                    executeFast.bindString(5, "");
                    executeFast.bindInteger(6, 0);
                    executeFast.bindInteger(7, 0);
                    executeFast.bindInteger(8, 0);
                    executeFast.bindInteger(9, 0);
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(jpdVar.getObjectSize());
                    jpdVar.serializeToStream(nativeByteBuffer);
                    executeFast.bindByteBuffer(10, nativeByteBuffer);
                    executeFast.step();
                    nativeByteBuffer.reuse();
                    executeFast.dispose();
                    break;
                } catch (Exception e) {
                    xc4.g(e, true);
                }
            default:
                try {
                    SQLitePreparedStatement executeFast2 = ut6Var.getMessagesStorage().b.executeFast("REPLACE INTO stickersets2 VALUES(?, ?, ?, ?, ?)");
                    executeFast2.requery();
                    NativeByteBuffer nativeByteBuffer2 = new NativeByteBuffer(jpdVar.getObjectSize());
                    jpdVar.serializeToStream(nativeByteBuffer2);
                    executeFast2.bindLong(1, jpdVar.set.id);
                    executeFast2.bindByteBuffer(2, nativeByteBuffer2);
                    executeFast2.bindInteger(3, jpdVar.set.hash);
                    executeFast2.bindLong(4, System.currentTimeMillis());
                    String str = jpdVar.set.short_name;
                    executeFast2.bindString(5, str != null ? str.toLowerCase() : "");
                    executeFast2.step();
                    nativeByteBuffer2.reuse();
                    executeFast2.dispose();
                    break;
                } catch (Exception e2) {
                    xc4.g(e2, true);
                    return;
                }
        }
    }
}
