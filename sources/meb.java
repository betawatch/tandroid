// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class meb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ peb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ meb(peb pebVar, long j, int i, byte b) {
        this.a = b;
        this.b = pebVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        peb pebVar = this.b;
        switch (b) {
            case 0:
                xl7 xl7Var = pebVar.b;
                SQLiteDatabase sQLiteDatabase = xl7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    xl7Var.p(th, true);
                    return;
                }
            default:
                xl7 xl7Var2 = pebVar.b;
                SQLiteDatabase sQLiteDatabase2 = xl7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    xl7Var2.p(th2, true);
                }
        }
    }
}
