// default package

import java.util.Locale;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class dx3 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ix3 b;
    public final /* synthetic */ fi7 c;

    public /* synthetic */ dx3(ix3 ix3Var, fi7 fi7Var, byte b) {
        this.a = b;
        this.b = ix3Var;
        this.c = fi7Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        fi7 fi7Var = this.c;
        ix3 ix3Var = this.b;
        switch (b) {
            case 0:
                try {
                    SQLitePreparedStatement executeFast = ix3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE hash = ? AND id = ?");
                    executeFast.bindInteger(1, fi7Var.I0().dc_id);
                    executeFast.bindLong(2, fi7Var.I0().id);
                    executeFast.step();
                    executeFast.dispose();
                    break;
                } catch (Exception e) {
                    tk4.g(e, true);
                    return;
                }
            case 1:
                try {
                    Locale locale = Locale.ENGLISH;
                    ix3Var.getMessagesStorage().b.executeFast("UPDATE downloading_documents SET state = 1, date = " + System.currentTimeMillis() + " WHERE hash = " + fi7Var.I0().dc_id + " AND id = " + fi7Var.I0().id).stepThis().dispose();
                    ix3Var.getMessagesStorage().b.executeFast("DELETE FROM downloading_documents WHERE state = 1 AND rowid NOT IN (SELECT rowid FROM downloading_documents WHERE state = 1 ORDER BY date DESC LIMIT 100)").stepThis().dispose();
                    break;
                } catch (Exception e2) {
                    tk4.g(e2, true);
                }
            default:
                try {
                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(fi7Var.k.getObjectSize());
                    fi7Var.k.serializeToStream(nativeByteBuffer);
                    SQLitePreparedStatement executeFast2 = ix3Var.getMessagesStorage().b.executeFast("REPLACE INTO downloading_documents VALUES(?, ?, ?, ?, ?)");
                    executeFast2.bindByteBuffer(1, nativeByteBuffer);
                    executeFast2.bindInteger(2, fi7Var.I0().dc_id);
                    executeFast2.bindLong(3, fi7Var.I0().id);
                    executeFast2.bindInteger(4, 0);
                    executeFast2.bindLong(5, System.currentTimeMillis());
                    executeFast2.step();
                    executeFast2.dispose();
                    nativeByteBuffer.reuse();
                    break;
                } catch (Exception e3) {
                    tk4.g(e3, true);
                    return;
                }
        }
    }
}
