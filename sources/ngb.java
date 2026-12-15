// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-b78054911641fad130f3384c0752c0d0afc6b436e2fd9729f87b5acaecd66c86 */
/* loaded from: classes3.dex */
public final /* synthetic */ class ngb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ pgb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ ngb(pgb pgbVar, long j, int i, byte b) {
        this.a = b;
        this.b = pgbVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        pgb pgbVar = this.b;
        switch (b) {
            case 0:
                cm7 cm7Var = pgbVar.b;
                SQLiteDatabase sQLiteDatabase = cm7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    cm7Var.p(th, true);
                    return;
                }
            default:
                cm7 cm7Var2 = pgbVar.b;
                SQLiteDatabase sQLiteDatabase2 = cm7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    cm7Var2.p(th2, true);
                }
        }
    }
}
