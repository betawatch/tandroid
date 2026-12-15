// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes.dex */
public final /* synthetic */ class mkc implements mqb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x0a b;

    public /* synthetic */ mkc(x0a x0aVar, byte b) {
        this.a = b;
        this.b = x0aVar;
    }

    @Override // mqb
    public final Object m() {
        SQLiteDatabase a;
        byte b = this.a;
        x0a x0aVar = this.b;
        switch (b) {
            case 0:
                x0aVar.getClass();
                int i = sl2.e;
                f9d f9dVar = new f9d();
                f9dVar.a = null;
                f9dVar.b = new ArrayList();
                f9dVar.c = null;
                f9dVar.d = "";
                HashMap hashMap = new HashMap();
                a = x0aVar.a();
                a.beginTransaction();
                try {
                    sl2 sl2Var = (sl2) x0a.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new bd8(x0aVar, hashMap, f9dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return sl2Var;
                } finally {
                }
            default:
                long c = x0aVar.b.c() - x0aVar.d.d;
                a = x0aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(c)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            x0aVar.e(rawQuery.getInt(0), tk6.c, rawQuery.getString(1));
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
