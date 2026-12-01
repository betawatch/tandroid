// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes.dex */
public final /* synthetic */ class mbb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ obb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ mbb(obb obbVar, long j, int i, byte b) {
        this.a = b;
        this.b = obbVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        obb obbVar = this.b;
        switch (b) {
            case 0:
                vi7 vi7Var = obbVar.b;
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
                vi7 vi7Var2 = obbVar.b;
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
