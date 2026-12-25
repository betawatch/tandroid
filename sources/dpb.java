// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes3.dex */
public final /* synthetic */ class dpb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gpb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ dpb(gpb gpbVar, long j, int i, byte b) {
        this.a = b;
        this.b = gpbVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        gpb gpbVar = this.b;
        switch (b) {
            case 0:
                qs7 qs7Var = gpbVar.b;
                SQLiteDatabase sQLiteDatabase = qs7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    qs7Var.p(th, true);
                    return;
                }
            default:
                qs7 qs7Var2 = gpbVar.b;
                SQLiteDatabase sQLiteDatabase2 = qs7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    qs7Var2.p(th2, true);
                }
        }
    }
}
