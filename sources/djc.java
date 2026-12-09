// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes.dex */
public final /* synthetic */ class djc implements fpb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ a0a b;

    public /* synthetic */ djc(a0a a0aVar, byte b) {
        this.a = b;
        this.b = a0aVar;
    }

    @Override // fpb
    public final Object l() {
        SQLiteDatabase a;
        byte b = this.a;
        a0a a0aVar = this.b;
        switch (b) {
            case 0:
                a0aVar.getClass();
                int i = gl2.e;
                t7d t7dVar = new t7d();
                t7dVar.a = null;
                t7dVar.b = new ArrayList();
                t7dVar.c = null;
                t7dVar.d = "";
                HashMap hashMap = new HashMap();
                a = a0aVar.a();
                a.beginTransaction();
                try {
                    gl2 gl2Var = (gl2) a0a.h(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new ic8(a0aVar, hashMap, t7dVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return gl2Var;
                } finally {
                }
            default:
                long d = a0aVar.b.d() - a0aVar.d.d;
                a = a0aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(d)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            a0aVar.e(rawQuery.getInt(0), yj6.c, rawQuery.getString(1));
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
