// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class s5f implements xob {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h0a b;

    public /* synthetic */ s5f(h0a h0aVar, byte b) {
        this.a = b;
        this.b = h0aVar;
    }

    @Override // xob
    public final Object h() {
        SQLiteDatabase a;
        byte b = this.a;
        h0a h0aVar = this.b;
        switch (b) {
            case 0:
                h0aVar.getClass();
                int i = al2.e;
                fha fhaVar = new fha((byte) 4, false);
                fhaVar.c = null;
                fhaVar.d = new ArrayList();
                fhaVar.e = null;
                fhaVar.b = "";
                HashMap hashMap = new HashMap();
                a = h0aVar.a();
                a.beginTransaction();
                try {
                    al2 al2Var = (al2) h0a.l(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new bd8(h0aVar, hashMap, fhaVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return al2Var;
                } finally {
                }
            default:
                long f = h0aVar.b.f() - h0aVar.d.d;
                a = h0aVar.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(f)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            h0aVar.f(rawQuery.getInt(0), yk6.c, rawQuery.getString(1));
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
