// default package

import org.telegram.SQLite.SQLitePreparedStatement;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes.dex */
public final /* synthetic */ class kx6 implements Runnable {
    public final /* synthetic */ sy6 a;
    public final /* synthetic */ long b;
    public final /* synthetic */ byte c;
    public final /* synthetic */ double d;

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ kx6(sy6 sy6Var, long j, int i, double d) {
        this.a = sy6Var;
        this.b = j;
        this.c = i;
        this.d = d;
    }

    @Override // java.lang.Runnable
    public final void run() {
        sy6 sy6Var = this.a;
        long j = this.b;
        byte b = this.c;
        double d = this.d;
        try {
            SQLitePreparedStatement executeFast = sy6Var.getMessagesStorage().b.executeFast("REPLACE INTO chat_hints VALUES(?, ?, ?, ?)");
            executeFast.requery();
            executeFast.bindLong(1, j);
            executeFast.bindInteger(2, b);
            executeFast.bindDouble(3, d);
            executeFast.bindInteger(4, ((int) System.currentTimeMillis()) / 1000);
            executeFast.step();
            executeFast.dispose();
        } catch (Exception e) {
            cg4.g(e, true);
        }
    }
}
