// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-3add1f9a697af1b90a51a104c1d33d7a17d78b4e6d0fbd30b77c0ba26513afc3 */
/* loaded from: classes.dex */
public final /* synthetic */ class iab implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kab b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ iab(kab kabVar, long j, int i, byte b) {
        this.a = b;
        this.b = kabVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        kab kabVar = this.b;
        switch (b) {
            case 0:
                uh7 uh7Var = kabVar.b;
                SQLiteDatabase sQLiteDatabase = uh7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    uh7Var.p(th, true);
                    return;
                }
            default:
                uh7 uh7Var2 = kabVar.b;
                SQLiteDatabase sQLiteDatabase2 = uh7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    uh7Var2.p(th2, true);
                }
        }
    }
}
