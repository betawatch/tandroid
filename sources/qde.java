// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes.dex */
public final /* synthetic */ class qde implements ozb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x8a b;

    public /* synthetic */ qde(x8a x8aVar, byte b) {
        this.a = b;
        this.b = x8aVar;
    }

    @Override // ozb
    public final Object f() {
        SQLiteDatabase a;
        byte b = this.a;
        x8a x8aVar = this.b;
        switch (b) {
            case 0:
                x8aVar.getClass();
                int i = pn2.e;
                e4f e4fVar = new e4f((byte) 3, false);
                e4fVar.b = null;
                e4fVar.c = new ArrayList();
                e4fVar.d = null;
                e4fVar.e = "";
                HashMap hashMap = new HashMap();
                a = x8aVar.a();
                a.beginTransaction();
                try {
                    pn2 pn2Var = (pn2) x8a.l(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new ek8(x8aVar, hashMap, e4fVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return pn2Var;
                } finally {
                }
            default:
                long t = x8aVar.b.t() - x8aVar.d.d;
                a = x8aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(t)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            x8aVar.f(rawQuery.getInt(0), dr6.c, rawQuery.getString(1));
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
