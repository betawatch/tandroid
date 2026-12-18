// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class ptc implements azb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ p8a b;

    public /* synthetic */ ptc(p8a p8aVar, byte b) {
        this.a = b;
        this.b = p8aVar;
    }

    @Override // azb
    public final Object i() {
        SQLiteDatabase a;
        byte b = this.a;
        p8a p8aVar = this.b;
        switch (b) {
            case 0:
                p8aVar.getClass();
                int i = vm2.e;
                zjd zjdVar = new zjd((byte) 3, false);
                zjdVar.b = null;
                zjdVar.c = new ArrayList();
                zjdVar.d = null;
                zjdVar.e = "";
                HashMap hashMap = new HashMap();
                a = p8aVar.a();
                a.beginTransaction();
                try {
                    vm2 vm2Var = (vm2) p8a.k(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new xj8(p8aVar, hashMap, zjdVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return vm2Var;
                } finally {
                }
            default:
                long u = p8aVar.b.u() - p8aVar.d.d;
                a = p8aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(u)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            p8aVar.e(rawQuery.getInt(0), dq6.c, rawQuery.getString(1));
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
