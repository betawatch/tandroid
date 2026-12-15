// default package

import java.util.Locale;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes.dex */
public final /* synthetic */ class bl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ am7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ tl7 d;

    public /* synthetic */ bl7(am7 am7Var, long j, tl7 tl7Var, byte b) {
        this.a = b;
        this.b = am7Var;
        this.c = j;
        this.d = tl7Var;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        byte b = this.a;
        SQLiteCursor sQLiteCursor = null;
        final tl7 tl7Var = this.d;
        long j = this.c;
        am7 am7Var = this.b;
        Object[] objArr = 0;
        final byte b2 = 1;
        switch (b) {
            case 0:
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = am7Var.b;
                        Locale locale = Locale.US;
                        sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT COUNT(mid) FROM messages_v2 WHERE uid = " + j, new Object[0]);
                        final int intValue = sQLiteCursor.next() ? sQLiteCursor.intValue(0) : 0;
                        sQLiteCursor.dispose();
                        bm.f3(new Runnable() { // from class: gk7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = b2;
                                int i = intValue;
                                tl7 tl7Var2 = tl7Var;
                                switch (b3) {
                                    case 0:
                                        tl7Var2.a(i);
                                        break;
                                    default:
                                        tl7Var2.a(i);
                                        break;
                                }
                            }
                        });
                    } catch (Exception e) {
                        am7Var.p(e, true);
                        if (sQLiteCursor == null) {
                            return;
                        }
                    }
                    sQLiteCursor.dispose();
                    return;
                } catch (Throwable th) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th;
                }
            default:
                try {
                    try {
                        if (am7Var.K.f(j) == null) {
                            sQLiteCursor = am7Var.b.queryFinalized("SELECT folder_id FROM dialogs WHERE did = ?", Long.valueOf(j));
                            r7 = sQLiteCursor.next() ? sQLiteCursor.intValue(0) : -1;
                            sQLiteCursor.dispose();
                        }
                        final Object[] objArr2 = objArr == true ? 1 : 0;
                        bm.f3(new Runnable() { // from class: gk7
                            @Override // java.lang.Runnable
                            public final void run() {
                                byte b3 = objArr2;
                                int i = r2;
                                tl7 tl7Var2 = tl7Var;
                                switch (b3) {
                                    case 0:
                                        tl7Var2.a(i);
                                        break;
                                    default:
                                        tl7Var2.a(i);
                                        break;
                                }
                            }
                        });
                        if (sQLiteCursor == null) {
                            return;
                        }
                    } catch (Exception e2) {
                        am7Var.p(e2, true);
                        if (sQLiteCursor == null) {
                            return;
                        }
                    }
                    sQLiteCursor.dispose();
                    return;
                } catch (Throwable th2) {
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th2;
                }
        }
    }
}
