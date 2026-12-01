// default package

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class or3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ tr3 b;
    public final /* synthetic */ a87 c;

    public /* synthetic */ or3(tr3 tr3Var, a87 a87Var, byte b) {
        this.a = b;
        this.b = tr3Var;
        this.c = a87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        a87 a87Var = this.c;
        tr3 tr3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = tr3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, a87Var.F0().dc_id);
                    executeFast.bindLong(2, a87Var.F0().id);
                    executeFast.step();
                    executeFast.dispose();
                    break;
                } catch (Exception e) {
                    ae4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    tr3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + System.currentTimeMillis() + " WHERE hash = " + a87Var.F0().dc_id + " AND id = " + a87Var.F0().id).stepThis().dispose();
                    tr3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ae4.g(e2, true);
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(a87Var.k.getObjectSize());
                    a87Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = tr3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, a87Var.F0().dc_id);
                    executeFast2.bindLong(3, a87Var.F0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    break;
                } catch (Exception e3) {
                    ae4.g(e3, true);
                    return;
                }
        }
    }
}
