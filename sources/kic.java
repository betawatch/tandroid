// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-5de51eeb0a9f20d882ec678c342273d82081a8075cb4f410cfa24668f2c1617a */
/* loaded from: classes.dex */
public final /* synthetic */ class kic implements job {
    public final /* synthetic */ byte a;
    public final /* synthetic */ fz9 b;

    public /* synthetic */ kic(fz9 fz9Var, byte b) {
        this.a = b;
        this.b = fz9Var;
    }

    @Override // job
    public final Object f() {
        SQLiteDatabase a;
        byte b = this.a;
        fz9 fz9Var = this.b;
        switch (b) {
            case 0:
                fz9Var.getClass();
                int i = cl2.e;
                z6d z6dVar = new z6d((byte) 3, false);
                z6dVar.b = null;
                z6dVar.c = new ArrayList();
                z6dVar.d = null;
                z6dVar.e = "";
                HashMap hashMap = new HashMap();
                a = fz9Var.a();
                a.beginTransaction();
                try {
                    cl2 cl2Var = (cl2) fz9.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new db8(fz9Var, hashMap, z6dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return cl2Var;
                } finally {
                }
            default:
                long d = fz9Var.b.d() - fz9Var.d.d;
                a = fz9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(d)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            fz9Var.e(rawQuery.getInt(0), ti6.c, rawQuery.getString(1));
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
