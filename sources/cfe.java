// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class cfe implements v0c {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w9a b;

    public /* synthetic */ cfe(w9a w9aVar, byte b) {
        this.a = b;
        this.b = w9aVar;
    }

    @Override // v0c
    public final Object f() {
        SQLiteDatabase a;
        byte b = this.a;
        w9a w9aVar = this.b;
        switch (b) {
            case 0:
                w9aVar.getClass();
                int i = qn2.e;
                t5f t5fVar = new t5f((byte) 3, false);
                t5fVar.b = null;
                t5fVar.c = new ArrayList();
                t5fVar.d = null;
                t5fVar.e = "";
                HashMap hashMap = new HashMap();
                a = w9aVar.a();
                a.beginTransaction();
                try {
                    qn2 qn2Var = (qn2) w9a.l(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new fl8(w9aVar, hashMap, t5fVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return qn2Var;
                } finally {
                }
            default:
                long t = w9aVar.b.t() - w9aVar.d.d;
                a = w9aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(t)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            w9aVar.f(rawQuery.getInt(0), fr6.c, rawQuery.getString(1));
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
