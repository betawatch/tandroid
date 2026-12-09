// default package

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class rs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ws3 b;
    public final /* synthetic */ pa7 c;

    public /* synthetic */ rs3(ws3 ws3Var, pa7 pa7Var, byte b) {
        this.a = b;
        this.b = ws3Var;
        this.c = pa7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        pa7 pa7Var = this.c;
        ws3 ws3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = ws3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, pa7Var.F0().dc_id);
                    executeFast.bindLong(2, pa7Var.F0().id);
                    executeFast.step();
                    executeFast.dispose();
                    break;
                } catch (Exception e) {
                    mf4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    ws3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + System.currentTimeMillis() + " WHERE hash = " + pa7Var.F0().dc_id + " AND id = " + pa7Var.F0().id).stepThis().dispose();
                    ws3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    mf4.g(e2, true);
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(pa7Var.k.getObjectSize());
                    pa7Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = ws3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, pa7Var.F0().dc_id);
                    executeFast2.bindLong(3, pa7Var.F0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    break;
                } catch (Exception e3) {
                    mf4.g(e3, true);
                    return;
                }
        }
    }
}
