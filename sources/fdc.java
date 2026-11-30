// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-95adefebf0e7cafb5e06a9f2fc60f8b44e360f7f761004b2176a9636622390f5 */
/* loaded from: classes.dex */
public final /* synthetic */ class fdc implements ijb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mu9 b;

    public /* synthetic */ fdc(mu9 mu9Var, byte b) {
        this.a = b;
        this.b = mu9Var;
    }

    @Override // ijb
    public final Object j() {
        SQLiteDatabase a;
        byte b = this.a;
        mu9 mu9Var = this.b;
        switch (b) {
            case 0:
                mu9Var.getClass();
                int i = qj2.e;
                i1d i1dVar = new i1d((byte) 3, false);
                i1dVar.b = null;
                i1dVar.c = new ArrayList();
                i1dVar.d = null;
                i1dVar.e = "";
                HashMap hashMap = new HashMap();
                a = mu9Var.a();
                a.beginTransaction();
                try {
                    qj2 qj2Var = (qj2) mu9.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new n68(mu9Var, hashMap, i1dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return qj2Var;
                } finally {
                }
            default:
                long e = mu9Var.b.e() - mu9Var.d.d;
                a = mu9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(e)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            mu9Var.e(rawQuery.getInt(0), gf6.c, rawQuery.getString(1));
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
