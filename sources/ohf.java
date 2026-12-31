// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import java.util.ArrayList;
import java.util.HashMap;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class ohf implements ujb {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cw9 b;

    public /* synthetic */ ohf(cw9 cw9Var, byte b) {
        this.a = b;
        this.b = cw9Var;
    }

    @Override // ujb
    public final Object l() {
        SQLiteDatabase a;
        byte b = this.a;
        cw9 cw9Var = this.b;
        switch (b) {
            case 0:
                cw9Var.getClass();
                int i = pj2.e;
                sca scaVar = new sca((byte) 4, false);
                scaVar.c = null;
                scaVar.d = new ArrayList();
                scaVar.e = null;
                scaVar.b = "";
                HashMap hashMap = new HashMap();
                a = cw9Var.a();
                a.beginTransaction();
                try {
                    pj2 pj2Var = (pj2) cw9.l(a.rawQuery("SELECT log_source, reason, events_dropped_count FROM log_event_dropped", new String[0]), new da8(cw9Var, hashMap, scaVar, (byte) 10));
                    a.setTransactionSuccessful();
                    return pj2Var;
                } finally {
                }
            default:
                long a2 = cw9Var.b.a() - cw9Var.d.d;
                a = cw9Var.a();
                a.beginTransaction();
                try {
                    String[] strArr = {String.valueOf(a2)};
                    Cursor rawQuery = a.rawQuery("SELECT COUNT(*), transport_name FROM events WHERE timestamp_ms < ? GROUP BY transport_name", strArr);
                    while (rawQuery.moveToNext()) {
                        try {
                            cw9Var.f(rawQuery.getInt(0), ci6.c, rawQuery.getString(1));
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
