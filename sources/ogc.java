// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-ba393c585da00baac83b6d7f9ee8e5d62b3d2bde997b6b230f12026b1b5a583e */
/* loaded from: classes.dex */
public final /* synthetic */ class ogc implements omb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nx9 b;

    public /* synthetic */ ogc(nx9 nx9Var, byte b) {
        this.a = b;
        this.b = nx9Var;
    }

    @Override // omb
    public final Object m() {
        SQLiteDatabase a;
        byte b = this.a;
        nx9 nx9Var = this.b;
        switch (b) {
            case 0:
                nx9Var.getClass();
                int i = xk2.e;
                d5d d5dVar = new d5d((byte) 3, false);
                d5dVar.b = null;
                d5dVar.c = new ArrayList();
                d5dVar.d = null;
                d5dVar.e = "";
                HashMap hashMap = new HashMap();
                a = nx9Var.a();
                a.beginTransaction();
                try {
                    xk2 xk2Var = (xk2) nx9.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new o98(nx9Var, hashMap, d5dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return xk2Var;
                } finally {
                }
            default:
                long e = nx9Var.b.e() - nx9Var.d.d;
                a = nx9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(e)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            nx9Var.e(rawQuery.getInt(0), di6.c, rawQuery.getString(1));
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
