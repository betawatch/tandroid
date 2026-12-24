// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes3.dex */
public final /* synthetic */ class dqb implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fqb b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;

    public /* synthetic */ dqb(fqb fqbVar, long j, int i, byte b) {
        this.a = b;
        this.b = fqbVar;
        this.c = j;
        this.d = i;
    }

    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        int i = this.d;
        long j = this.c;
        fqb fqbVar = this.b;
        switch (b) {
            case 0:
                et7 et7Var = fqbVar.b;
                SQLiteDatabase sQLiteDatabase = et7Var.b;
                try {
                    Locale locale = Locale.US;
                    sQLiteDatabase.executeFast("DELETE FROM stories WHERE dialog_id = " + j + " AND story_id = " + i).stepThis().dispose();
                    break;
                } catch (Throwable th) {
                    et7Var.p(th, true);
                    return;
                }
            default:
                et7 et7Var2 = fqbVar.b;
                SQLiteDatabase sQLiteDatabase2 = et7Var2.b;
                try {
                    Locale locale2 = Locale.US;
                    sQLiteDatabase2.executeFast("REPLACE INTO stories_counter VALUES(" + j + ", 0, " + i + ")").stepThis().dispose();
                    break;
                } catch (Throwable th2) {
                    et7Var2.p(th2, true);
                }
        }
    }
}
