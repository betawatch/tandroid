// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-71122512f85cf79503d3b766acc862758d2d9cffe6c1d809514d5c7faa936c6c */
/* loaded from: classes.dex */
public final /* synthetic */ class tic implements bpb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rz9 b;

    public /* synthetic */ tic(rz9 rz9Var, byte b) {
        this.a = b;
        this.b = rz9Var;
    }

    @Override // bpb
    public final Object j() {
        SQLiteDatabase a;
        byte b = this.a;
        rz9 rz9Var = this.b;
        switch (b) {
            case 0:
                rz9Var.getClass();
                int i = gl2.e;
                k7d k7dVar = new k7d();
                k7dVar.a = null;
                k7dVar.b = new ArrayList();
                k7dVar.c = null;
                k7dVar.d = "";
                HashMap hashMap = new HashMap();
                a = rz9Var.a();
                a.beginTransaction();
                try {
                    gl2 gl2Var = (gl2) rz9.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new zb8(rz9Var, hashMap, k7dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return gl2Var;
                } finally {
                }
            default:
                long d = rz9Var.b.d() - rz9Var.d.d;
                a = rz9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(d)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            rz9Var.e(rawQuery.getInt(0), xj6.c, rawQuery.getString(1));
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
