// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public final /* synthetic */ class nbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qbb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ nbb(qbb qbbVar, long j, int i, byte b) {
        this.a = b;
        this.b = qbbVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        qbb qbbVar = this.b;
        switch (b) {
            case 0:
                vi7 vi7Var = qbbVar.b;
                SQLiteDatabase sQLiteDatabase = vi7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    vi7Var.p(th, true);
                    return;
                }
            default:
                vi7 vi7Var2 = qbbVar.b;
                SQLiteDatabase sQLiteDatabase2 = vi7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    vi7Var2.p(th2, true);
                }
        }
    }
}
