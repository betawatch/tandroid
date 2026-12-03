// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class ngc implements nmb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mx9 b;

    public /* synthetic */ ngc(mx9 mx9Var, byte b) {
        this.a = b;
        this.b = mx9Var;
    }

    @Override // nmb
    public final Object m() {
        SQLiteDatabase a;
        byte b = this.a;
        mx9 mx9Var = this.b;
        switch (b) {
            case 0:
                mx9Var.getClass();
                int i = xk2.e;
                c5d c5dVar = new c5d((byte) 3, false);
                c5dVar.b = null;
                c5dVar.c = new ArrayList();
                c5dVar.d = null;
                c5dVar.e = "";
                HashMap hashMap = new HashMap();
                a = mx9Var.a();
                a.beginTransaction();
                try {
                    xk2 xk2Var = (xk2) mx9.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new n98(mx9Var, hashMap, c5dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return xk2Var;
                } finally {
                }
            default:
                long e = mx9Var.b.e() - mx9Var.d.d;
                a = mx9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(e)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            mx9Var.e(rawQuery.getInt(0), ci6.c, rawQuery.getString(1));
                        } catch (Throwable th) {
                            rawQuery.close();
                            throw th;
                        }
                    }
                    rawQuery.close();
                    int delete = a.delete("events", "timestamp_ms < ?", strArr);
                    a.setTransactionSuccessful();
                    a.endTransaction();
                    return Integer.valueOf(delete);
                } finally {
                }
        }
    }
}
