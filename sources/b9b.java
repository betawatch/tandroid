// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes3.dex */
public final /* synthetic */ class b9b implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ d9b b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ b9b(d9b d9bVar, long j, int i, byte b) {
        this.a = b;
        this.b = d9bVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        d9b d9bVar = this.b;
        switch (b) {
            case 0:
                rg7 rg7Var = d9bVar.b;
                SQLiteDatabase sQLiteDatabase = rg7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    rg7Var.p(th, true);
                    return;
                }
            default:
                rg7 rg7Var2 = d9bVar.b;
                SQLiteDatabase sQLiteDatabase2 = rg7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    rg7Var2.p(th2, true);
                }
        }
    }
}
