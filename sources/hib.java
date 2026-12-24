// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-966ff092c166fcf646599837fc6418284695b081f7ae8b15f032729deb3f92b2 */
/* loaded from: classes3.dex */
public final /* synthetic */ class hib implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ jib b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ hib(jib jibVar, long j, int i, byte b) {
        this.a = b;
        this.b = jibVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        jib jibVar = this.b;
        switch (b) {
            case 0:
                en7 en7Var = jibVar.b;
                SQLiteDatabase sQLiteDatabase = en7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    en7Var.p(th, true);
                    return;
                }
            default:
                en7 en7Var2 = jibVar.b;
                SQLiteDatabase sQLiteDatabase2 = en7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    en7Var2.p(th2, true);
                }
        }
    }
}
