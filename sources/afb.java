// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class afb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cfb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ afb(cfb cfbVar, long j, int i, byte b) {
        this.a = b;
        this.b = cfbVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        cfb cfbVar = this.b;
        switch (b) {
            case 0:
                ml7 ml7Var = cfbVar.b;
                SQLiteDatabase sQLiteDatabase = ml7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    ml7Var.p(th, true);
                    return;
                }
            default:
                ml7 ml7Var2 = cfbVar.b;
                SQLiteDatabase sQLiteDatabase2 = ml7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    ml7Var2.p(th2, true);
                }
        }
    }
}
