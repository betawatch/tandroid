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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final class ur9 implements Closeable {
    public static final g34 f = new g34("proto");
    public final au9 a;
    public final aj2 b;
    public final aj2 c;
    public final ob0 d;
    public final ny8 e;

    public ur9(aj2 aj2Var, aj2 aj2Var2, ob0 ob0Var, au9 au9Var, ny8 ny8Var) {
        this.a = au9Var;
        this.b = aj2Var;
        this.c = aj2Var2;
        this.d = ob0Var;
        this.e = ny8Var;
    }

    public static Long b(SQLiteDatabase sQLiteDatabase, pc0 pc0Var) {
        StringBuilder sb = new StringBuilder("backend_name = ? and priority = ?");
        ArrayList arrayList = new ArrayList(Arrays.asList(pc0Var.a, String.valueOf(vo8.a(pc0Var.c))));
        byte[] bArr = pc0Var.b;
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

    public static String j(Iterable iterable) {
        StringBuilder sb = new StringBuilder("(");
        Iterator it = iterable.iterator();
        while (it.hasNext()) {
            sb.append(((cc0) it.next()).a);
            if (it.hasNext()) {
                sb.append(',');
            }
        }
        sb.append(')');
        return sb.toString();
    }

    public static Object l(Cursor cursor, sr9 sr9Var) {
        try {
            return sr9Var.apply(cursor);
        } finally {
            cursor.close();
        }
    }

    public final SQLiteDatabase a() {
        au9 au9Var = this.a;
        Objects.requireNonNull(au9Var);
        aj2 aj2Var = this.c;
        long a = aj2Var.a();
        while (true) {
            try {
                return au9Var.getWritableDatabase();
            } catch (SQLiteDatabaseLockedException e) {
                if (aj2Var.a() >= this.d.c + a) {
                    throw new leb("Timed out while trying to open db.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public final void close() {
        this.a.close();
    }

    public final Object d(sr9 sr9Var) {
        SQLiteDatabase a = a();
        a.beginTransaction();
        try {
            Object apply = sr9Var.apply(a);
            a.setTransactionSuccessful();
            return apply;
        } finally {
            a.endTransaction();
        }
    }

    public final ArrayList e(SQLiteDatabase sQLiteDatabase, pc0 pc0Var, int i) {
        ArrayList arrayList = new ArrayList();
        Long b = b(sQLiteDatabase, pc0Var);
        if (b == null) {
            return arrayList;
        }
        l(sQLiteDatabase.query("events", new String[]{"_id", "transport_name", "timestamp_ms", "uptime_ms", "payload_encoding", "payload", "code", "inline", "product_id", "pseudonymous_id", "experiment_ids_clear_blob", "experiment_ids_encrypted_blob"}, "context_id = ?", new String[]{b.toString()}, null, null, null, String.valueOf(i)), new k78((Object) this, (Object) arrayList, (Object) pc0Var, (byte) 9));
        return arrayList;
    }

    public final void f(long j, xf6 xf6Var, String str) {
        d(new tt0((Object) str, (Object) xf6Var, j, (byte) 8));
    }

    public final Object i(meb mebVar) {
        SQLiteDatabase a = a();
        aj2 aj2Var = this.c;
        long a2 = aj2Var.a();
        while (true) {
            try {
                a.beginTransaction();
                try {
                    Object n = mebVar.n();
                    a.setTransactionSuccessful();
                    return n;
                } finally {
                    a.endTransaction();
                }
            } catch (SQLiteDatabaseLockedException e) {
                if (aj2Var.a() >= this.d.c + a2) {
                    throw new leb("Timed out while trying to acquire the lock.", e);
                }
                SystemClock.sleep(50L);
            }
        }
    }
}
