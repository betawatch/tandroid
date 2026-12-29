// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ggb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ igb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ ggb(igb igbVar, long j, int i, byte b) {
        this.a = b;
        this.b = igbVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        igb igbVar = this.b;
        switch (b) {
            case 0:
                cn7 cn7Var = igbVar.b;
                SQLiteDatabase sQLiteDatabase = cn7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    cn7Var.p(th, true);
                    return;
                }
            default:
                cn7 cn7Var2 = igbVar.b;
                SQLiteDatabase sQLiteDatabase2 = cn7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    cn7Var2.p(th2, true);
                }
        }
    }
}
