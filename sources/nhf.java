// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class nhf implements meb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ ur9 b;

    public /* synthetic */ nhf(ur9 ur9Var, byte b) {
        this.a = b;
        this.b = ur9Var;
    }

    @Override // meb
    public final Object n() {
        SQLiteDatabase a;
        byte b = this.a;
        ur9 ur9Var = this.b;
        switch (b) {
            case 0:
                ur9Var.getClass();
                int i = ti2.e;
                m7g m7gVar = new m7g((byte) 4, false);
                m7gVar.b = null;
                m7gVar.c = new ArrayList();
                m7gVar.d = null;
                m7gVar.e = "";
                HashMap hashMap = new HashMap();
                a = ur9Var.a();
                a.beginTransaction();
                try {
                    ti2 ti2Var = (ti2) ur9.l(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new k78((Object) ur9Var, (Object) hashMap, (Object) m7gVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return ti2Var;
                } finally {
                }
            default:
                long a2 = ur9Var.b.a() - ur9Var.d.d;
                a = ur9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(a2)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            ur9Var.f(rawQuery.getInt(0), xf6.c, rawQuery.getString(1));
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
