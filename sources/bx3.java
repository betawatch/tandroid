// default package

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class bx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gx3 b;
    public final /* synthetic */ qh7 c;

    public /* synthetic */ bx3(gx3 gx3Var, qh7 qh7Var, byte b) {
        this.a = b;
        this.b = gx3Var;
        this.c = qh7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        qh7 qh7Var = this.c;
        gx3 gx3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = gx3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, qh7Var.I0().dc_id);
                    executeFast.bindLong(2, qh7Var.I0().id);
                    executeFast.step();
                    executeFast.dispose();
                    break;
                } catch (Exception e) {
                    rk4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    gx3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + System.currentTimeMillis() + " WHERE hash = " + qh7Var.I0().dc_id + " AND id = " + qh7Var.I0().id).stepThis().dispose();
                    gx3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    rk4.g(e2, true);
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(qh7Var.k.getObjectSize());
                    qh7Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = gx3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, qh7Var.I0().dc_id);
                    executeFast2.bindLong(3, qh7Var.I0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    break;
                } catch (Exception e3) {
                    rk4.g(e3, true);
                    return;
                }
        }
    }
}
