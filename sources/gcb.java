// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final /* synthetic */ class gcb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ icb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ gcb(icb icbVar, long j, int i, byte b) {
        this.a = b;
        this.b = icbVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        icb icbVar = this.b;
        switch (b) {
            case 0:
                pj7 pj7Var = icbVar.b;
                SQLiteDatabase sQLiteDatabase = pj7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    pj7Var.p(th, true);
                    return;
                }
            default:
                pj7 pj7Var2 = icbVar.b;
                SQLiteDatabase sQLiteDatabase2 = pj7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    pj7Var2.p(th2, true);
                }
        }
    }
}
