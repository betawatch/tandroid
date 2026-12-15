// default package

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class gt3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ lt3 b;
    public final /* synthetic */ db7 c;

    public /* synthetic */ gt3(lt3 lt3Var, db7 db7Var, byte b) {
        this.a = b;
        this.b = lt3Var;
        this.c = db7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        db7 db7Var = this.c;
        lt3 lt3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = lt3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, db7Var.F0().dc_id);
                    executeFast.bindLong(2, db7Var.F0().id);
                    executeFast.step();
                    executeFast.dispose();
                    break;
                } catch (Exception e) {
                    cg4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    lt3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + System.currentTimeMillis() + " WHERE hash = " + db7Var.F0().dc_id + " AND id = " + db7Var.F0().id).stepThis().dispose();
                    lt3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    cg4.g(e2, true);
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(db7Var.k.getObjectSize());
                    db7Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = lt3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, db7Var.F0().dc_id);
                    executeFast2.bindLong(3, db7Var.F0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    break;
                } catch (Exception e3) {
                    cg4.g(e3, true);
                    return;
                }
        }
    }
}
