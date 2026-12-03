// default package

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class hs3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ms3 b;
    public final /* synthetic */ s87 c;

    public /* synthetic */ hs3(ms3 ms3Var, s87 s87Var, byte b) {
        this.a = b;
        this.b = ms3Var;
        this.c = s87Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        s87 s87Var = this.c;
        ms3 ms3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = ms3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, s87Var.F0().dc_id);
                    executeFast.bindLong(2, s87Var.F0().id);
                    executeFast.step();
                    executeFast.dispose();
                    break;
                } catch (Exception e) {
                    ue4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    ms3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + System.currentTimeMillis() + " WHERE hash = " + s87Var.F0().dc_id + " AND id = " + s87Var.F0().id).stepThis().dispose();
                    ms3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    ue4.g(e2, true);
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(s87Var.k.getObjectSize());
                    s87Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = ms3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, s87Var.F0().dc_id);
                    executeFast2.bindLong(3, s87Var.F0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    break;
                } catch (Exception e3) {
                    ue4.g(e3, true);
                    return;
                }
        }
    }
}
