// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class lgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ngb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ lgb(ngb ngbVar, long j, int i, byte b) {
        this.a = b;
        this.b = ngbVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        ngb ngbVar = this.b;
        switch (b) {
            case 0:
                am7 am7Var = ngbVar.b;
                SQLiteDatabase sQLiteDatabase = am7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    am7Var.p(th, true);
                    return;
                }
            default:
                am7 am7Var2 = ngbVar.b;
                SQLiteDatabase sQLiteDatabase2 = am7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    am7Var2.p(th2, true);
                }
        }
    }
}
