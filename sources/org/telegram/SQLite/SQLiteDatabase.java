package org.telegram.SQLite;

import org.telegram.messenger.a;

/* compiled from: r8-map-id-5b625a3610b181cdf59d3cd9b9c75780af53ee9d3a888e2f456980d6bde5d1b0 */
/* loaded from: classes.dex */
public class SQLiteDatabase {
    private boolean inTransaction;
    private boolean isOpen = true;
    private final long sqliteHandle;

    public SQLiteDatabase(String str) {
        this.sqliteHandle = opendb(str, a.h().getPath());
    }

    public void beginTransaction() {
        if (this.inTransaction) {
            boolean z = r11.a;
            commitTransaction();
        }
        this.inTransaction = true;
        beginTransaction(this.sqliteHandle);
    }

    public native void beginTransaction(long j);

    public void checkOpened() {
        if (!this.isOpen) {
            throw new SQLiteException("Database closed");
        }
    }

    public void close() {
        if (this.isOpen) {
            try {
                commitTransaction();
                closedb(this.sqliteHandle);
            } catch (SQLiteException e) {
                if (r11.a) {
                    zd4.e(e.getMessage(), e);
                }
            }
            this.isOpen = false;
        }
    }

    public native void closedb(long j);

    public void commitTransaction() {
        if (this.inTransaction) {
            this.inTransaction = false;
            commitTransaction(this.sqliteHandle);
        }
    }

    public native void commitTransaction(long j);

    public SQLitePreparedStatement executeFast(String str) {
        return new SQLitePreparedStatement(this, str);
    }

    public Integer executeInt(String str, Object... objArr) {
        checkOpened();
        SQLiteCursor queryFinalized = queryFinalized(str, objArr);
        try {
            if (queryFinalized.next()) {
                return Integer.valueOf(queryFinalized.intValue(0));
            }
            queryFinalized.dispose();
            return null;
        } finally {
            queryFinalized.dispose();
        }
    }

    public void explainQuery(String str, Object... objArr) {
        checkOpened();
        SQLiteCursor query = new SQLitePreparedStatement(this, m00.i("EXPLAIN QUERY PLAN ", str)).query(objArr);
        while (query.next()) {
            int columnCount = query.getColumnCount();
            StringBuilder sb = new StringBuilder();
            for (int i = 0; i < columnCount; i++) {
                sb.append(query.stringValue(i));
                sb.append(", ");
            }
            zd4.b("EXPLAIN QUERY PLAN ".concat(sb.toString()));
        }
        query.dispose();
    }

    public void finalize() {
        super.finalize();
        close();
    }

    public long getSQLiteHandle() {
        return this.sqliteHandle;
    }

    public void interrupt() {
        if (this.isOpen) {
            interrupt(this.sqliteHandle);
        }
    }

    public native void interrupt(long j);

    public native long opendb(String str, String str2);

    public SQLiteCursor queryFinalized(String str, Object... objArr) {
        checkOpened();
        return new SQLitePreparedStatement(this, str).query(objArr);
    }

    public native void setInterruptOnBusy(long j, long j2);

    public void setInterruptOnBusy(SQLiteDatabase sQLiteDatabase) {
        if (this.isOpen) {
            setInterruptOnBusy(this.sqliteHandle, sQLiteDatabase != null ? sQLiteDatabase.sqliteHandle : 0L);
        }
    }

    public boolean tableExists(String str) {
        checkOpened();
        return executeInt("SELECT rowid FROM sqlite_master WHERE type='table' AND name=?;", str) != null;
    }

    public int tryTransactionState() {
        if (this.isOpen) {
            return tryTransactionState(this.sqliteHandle);
        }
        return 0;
    }

    public native int tryTransactionState(long j);
}
