// default package

import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteDatabaseLockedException;
import android.os.SystemClock;
import android.util.Base64;
import j$.util.Objects;
import java.io.Closeable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes.dex */
public final class nx9 implements Closeable {
    public static final q54 f = new q54("proto");
    public final rz9 a;
    public final el2 b;
    public final el2 c;
    public final pa0 d;
    public final e29 e;

    public nx9(el2 el2Var, el2 el2Var2, pa0 pa0Var, rz9 rz9Var, e29 e29Var) {
        this.a = rz9Var;
        this.b = el2Var;
        this.c = el2Var2;
        this.d = pa0Var;
        this.e = e29Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, qb0 qb0Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(qb0Var.a, String.valueOf(xr8.a(qb0Var.c))));
        byte[] bArr = qb0Var.b;
        if (bArr != null) {
            sb.append(" and extras = ?");
            arrayList.add(Base64.encodeToString(bArr, 0));
        } else {
            sb.append(" and extras is null");
        }
        Cursor query = sQLiteDatabase.query("transport_contexts", new String[]{"_id"}, sb.toString(), (String[]) arrayList.toArray(new String[0]), null, null, null);
        try {
            return !query.moveToNext() ? null : Long.valueOf(query.getLong(0));
        } finally {
            query.close();
        }
    }

    public static String g(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((db0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object h(Cursor cursor, lx9 lx9Var) {
        try {
            return lx9Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        rz9 rz9Var = this.a;
        Objects.requireNonNull(rz9Var);
        el2 el2Var = this.c;
        long e = el2Var.e();
        while (true) {
            try {
                return rz9Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e2) {
                if (el2Var.e() >= this.d.c + e) {
                    throw new nmb("Timed out while trying to open db.", e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    public final Object c(lx9 lx9Var) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = lx9Var.apply(a);
            a.setTransactionSuccessful();
            return apply;
        } finally {
            a.endTransaction();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    public final ArrayList d(SQLiteDatabase sQLiteDatabase, qb0 qb0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, qb0Var);
        if (b == null) {
            return arrayList;
        }
        h(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new o98((Object) this, (Object) arrayList, (Object) qb0Var, (byte) 9));
        return arrayList;
    }

    public final void e(long j, di6 di6Var, String str) {
        c(new nt0((Object) str, (Object) di6Var, j, (byte) 8));
    }

    public final Object f(omb ombVar) {
        SQLiteDatabase a = a();
        el2 el2Var = this.c;
        long e = el2Var.e();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object m = ombVar.m();
                    a.setTransactionSuccessful();
                    return m;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e2) {
                if (el2Var.e() >= this.d.c + e) {
                    throw new nmb("Timed out while trying to acquire the lock.", e2);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
