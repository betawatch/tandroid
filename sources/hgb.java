// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class hgb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jgb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ hgb(jgb jgbVar, long j, int i, byte b) {
        this.a = b;
        this.b = jgbVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        jgb jgbVar = this.b;
        switch (b) {
            case 0:
                wl7 wl7Var = jgbVar.b;
                SQLiteDatabase sQLiteDatabase = wl7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    wl7Var.p(th, true);
                    return;
                }
            default:
                wl7 wl7Var2 = jgbVar.b;
                SQLiteDatabase sQLiteDatabase2 = wl7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    wl7Var2.p(th2, true);
                }
        }
    }
}
