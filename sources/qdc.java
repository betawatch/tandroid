// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class qdc implements sjb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ wu9 b;

    public /* synthetic */ qdc(wu9 wu9Var, byte b) {
        this.a = b;
        this.b = wu9Var;
    }

    @Override // sjb
    public final Object k() {
        SQLiteDatabase a;
        byte b = this.a;
        wu9 wu9Var = this.b;
        switch (b) {
            case 0:
                wu9Var.getClass();
                int i = pk2.e;
                t1d t1dVar = new t1d((byte) 3, false);
                t1dVar.b = null;
                t1dVar.c = new ArrayList();
                t1dVar.d = null;
                t1dVar.e = "";
                HashMap hashMap = new HashMap();
                a = wu9Var.a();
                a.beginTransaction();
                try {
                    pk2 pk2Var = (pk2) wu9.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new w68(wu9Var, hashMap, t1dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return pk2Var;
                } finally {
                }
            default:
                long e = wu9Var.b.e() - wu9Var.d.d;
                a = wu9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(e)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            wu9Var.e(rawQuery.getInt(0), bg6.c, rawQuery.getString(1));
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
