// default package

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class ns3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ss3 b;
    public final /* synthetic */ k97 c;

    public /* synthetic */ ns3(ss3 ss3Var, k97 k97Var, byte b) {
        this.a = b;
        this.b = ss3Var;
        this.c = k97Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        k97 k97Var = this.c;
        ss3 ss3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = ss3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, k97Var.F0().dc_id);
                    executeFast.bindLong(2, k97Var.F0().id);
                    executeFast.step();
                    executeFast.dispose();
                    break;
                } catch (Exception e) {
                    if4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    ss3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + System.currentTimeMillis() + " WHERE hash = " + k97Var.F0().dc_id + " AND id = " + k97Var.F0().id).stepThis().dispose();
                    ss3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    if4.g(e2, true);
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(k97Var.k.getObjectSize());
                    k97Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = ss3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, k97Var.F0().dc_id);
                    executeFast2.bindLong(3, k97Var.F0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    break;
                } catch (Exception e3) {
                    if4.g(e3, true);
                    return;
                }
        }
    }
}
