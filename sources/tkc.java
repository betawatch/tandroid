// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes.dex */
public final /* synthetic */ class tkc implements tqb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a1a b;

    public /* synthetic */ tkc(a1a a1aVar, byte b) {
        this.a = b;
        this.b = a1aVar;
    }

    @Override // tqb
    public final Object m() {
        SQLiteDatabase a;
        byte b = this.a;
        a1a a1aVar = this.b;
        switch (b) {
            case 0:
                a1aVar.getClass();
                int i = sl2.e;
                o9d o9dVar = new o9d();
                o9dVar.a = null;
                o9dVar.b = new ArrayList();
                o9dVar.c = null;
                o9dVar.d = "";
                HashMap hashMap = new HashMap();
                a = a1aVar.a();
                a.beginTransaction();
                try {
                    sl2 sl2Var = (sl2) a1a.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new ed8(a1aVar, hashMap, o9dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return sl2Var;
                } finally {
                }
            default:
                long c = a1aVar.b.c() - a1aVar.d.d;
                a = a1aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(c)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            a1aVar.e(rawQuery.getInt(0), vk6.c, rawQuery.getString(1));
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
