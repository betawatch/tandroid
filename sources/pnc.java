// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes.dex */
public final /* synthetic */ class pnc implements ftb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w2a b;

    public /* synthetic */ pnc(w2a w2aVar, byte b) {
        this.a = b;
        this.b = w2aVar;
    }

    @Override // ftb
    public final Object n() {
        SQLiteDatabase a;
        byte b = this.a;
        w2a w2aVar = this.b;
        switch (b) {
            case 0:
                w2aVar.getClass();
                int i = sl2.e;
                xcd xcdVar = new xcd();
                xcdVar.a = null;
                xcdVar.b = new ArrayList();
                xcdVar.c = null;
                xcdVar.d = "";
                HashMap hashMap = new HashMap();
                a = w2aVar.a();
                a.beginTransaction();
                try {
                    sl2 sl2Var = (sl2) w2a.i(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new ve8(w2aVar, hashMap, xcdVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return sl2Var;
                } finally {
                }
            default:
                long d = w2aVar.b.d() - w2aVar.d.d;
                a = w2aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(d)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            w2aVar.f(rawQuery.getInt(0), kl6.c, rawQuery.getString(1));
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
