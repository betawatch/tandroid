// default package

import android.app.ActivityManager;
import android.content.SharedPreferences;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.SparseArray;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.Utilities;
import org.telegram.messenger.a;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;
import org.telegram.tgnet.Vector;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes.dex */
public final /* synthetic */ class kh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ oj7 b;

    public /* synthetic */ kh7(oj7 oj7Var, byte b) {
        this.a = b;
        this.b = oj7Var;
    }

    private final void a() {
        oj7 oj7Var;
        int i = 0;
        while (true) {
            oj7Var = this.b;
            if (i >= 2) {
                break;
            }
            oj7Var.getUserConfig().w(i, 0, 0, 0L, 0L, 0L, 0L);
            oj7Var.getUserConfig().y(i, 0);
            i++;
        }
        xgc userConfig = oj7Var.getUserConfig();
        userConfig.j().edit().remove("filtersLoaded").apply();
        userConfig.Q = false;
        xgc userConfig2 = oj7Var.getUserConfig();
        SharedPreferences.Editor edit = userConfig2.j().edit();
        for (String str : userConfig2.j().getAll().keySet()) {
            if (str.startsWith("2pinnedDialogsLoaded")) {
                edit.remove(str);
            }
        }
        edit.apply();
        oj7Var.getNotificationCenter().k(ds7.O4, new Object[0]);
        oj7Var.getMediaDataController().H0(false, true, null);
        oj7Var.getNotificationCenter().k(ds7.w5, new Object[0]);
        oj7Var.getMessagesController().O1().p();
    }

    /* JADX WARN: Code restructure failed: missing block: B:115:0x029d, code lost:
    
        if (r4 != null) goto L159;
     */
    /* JADX WARN: Code restructure failed: missing block: B:181:0x0341, code lost:
    
        if (r5 != null) goto L208;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:91:0x026f A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v17, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r0v70, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r0v92, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r12v15 */
    /* JADX WARN: Type inference failed for: r12v16 */
    /* JADX WARN: Type inference failed for: r12v17 */
    /* JADX WARN: Type inference failed for: r12v2, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [boolean] */
    /* JADX WARN: Type inference failed for: r3v16 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    private final void b() {
        SQLiteDatabase sQLiteDatabase;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        int i;
        boolean z;
        boolean z2;
        ?? r12;
        SQLitePreparedStatement sQLitePreparedStatement3;
        SQLitePreparedStatement sQLitePreparedStatement4;
        SQLitePreparedStatement sQLitePreparedStatement5;
        String str;
        oj7 oj7Var = this.b;
        oj7Var.X = null;
        if (oj7Var.b == null || oj7Var.c == null || oj7Var.Z || !oj7Var.getMessagesController().o3) {
            return;
        }
        ?? r3 = 0;
        int i2 = 0;
        while (true) {
            String[][] strArr = oj7.s0;
            if (i2 >= 4) {
                return;
            }
            String str2 = strArr[i2][r3];
            try {
                if (oj7Var.q0(str2)) {
                    oj7Var.U0(str2);
                    i = i2;
                } else {
                    if (oj7Var.a0) {
                        return;
                    }
                    if (oj7Var.Y >= 20) {
                        StringBuilder p = np8.p("deferred index ", str2, " given up for this launch after ");
                        p.append(oj7Var.Y);
                        p.append(" attempts");
                        ue4.b(p.toString());
                        return;
                    }
                    if (!oj7Var.j()) {
                        oj7Var.F1(60000L);
                        return;
                    }
                    if (oj7Var.c != null && oj7Var.c0 < 3 && (oj7Var.b0 == 0 || SystemClock.elapsedRealtime() - oj7Var.b0 >= 60000)) {
                        long length = oj7Var.c.length();
                        try {
                            ActivityManager activityManager = (ActivityManager) a.b.getSystemService("activity");
                            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                            activityManager.getMemoryInfo(memoryInfo);
                            if (length >= 67108864 && length <= memoryInfo.availMem / 2 && oj7.t0.compareAndSet(r3, true)) {
                                oj7Var.a0 = true;
                                oj7Var.c0++;
                                Thread thread = new Thread(new yt6((Object) oj7Var, (Object) oj7Var.c, length, (byte) 14), "deferredIndexPrewarm_" + oj7Var.currentAccount);
                                thread.setPriority(1);
                                thread.start();
                                return;
                            }
                        } catch (Throwable th) {
                            ue4.g(th, true);
                        }
                    }
                    if (!oj7.t0.compareAndSet(r3, true)) {
                        oj7Var.F1(20000L);
                        return;
                    }
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    StringBuilder p2 = np8.p("deferred index ", str2, " build started, db size ");
                    p2.append(oj7Var.c.length());
                    p2.append(", attempts before = ");
                    z00.q(oj7Var.Y, p2);
                    try {
                        sQLiteDatabase = new SQLiteDatabase(oj7Var.c.getPath());
                        try {
                            sQLiteDatabase.interrupt();
                            int tryTransactionState = oj7Var.b.tryTransactionState();
                            oj7Var.b.setInterruptOnBusy(sQLiteDatabase);
                            if (tryTransactionState != 0) {
                                throw new SQLiteException("interrupted: the app's connection is in a transaction (" + tryTransactionState + ")");
                            }
                            try {
                                sQLiteDatabase.executeFast("PRAGMA busy_timeout = 2000").stepThis().dispose();
                                synchronized (oj7Var.V) {
                                    try {
                                        oj7Var.W = sQLiteDatabase;
                                    } finally {
                                    }
                                }
                                Thread thread2 = new Thread(new vc7(oj7Var, sQLiteDatabase, (byte) 15), "deferredIndexWatchdog_" + oj7Var.currentAccount);
                                try {
                                    thread2.setPriority(5);
                                    thread2.start();
                                    int i3 = r3;
                                    while (true) {
                                        String[] strArr2 = oj7.s0[i2];
                                        if (i3 <= strArr2.length) {
                                            if (i3 == 0) {
                                                str = "BEGIN IMMEDIATE";
                                            } else if (i3 < strArr2.length) {
                                                str = strArr2[i3];
                                            } else {
                                                if (oj7Var.b.tryTransactionState() != 0) {
                                                    throw new SQLiteException("interrupted: the app's connection started a transaction");
                                                }
                                                str = "COMMIT";
                                            }
                                            sQLitePreparedStatement2 = sQLiteDatabase.executeFast(str);
                                            try {
                                                int step = sQLitePreparedStatement2.step();
                                                sQLitePreparedStatement2.dispose();
                                                if (step < 0) {
                                                    throw new SQLiteException("database is locked");
                                                }
                                                i3++;
                                            } catch (Throwable th2) {
                                                th = th2;
                                                try {
                                                    String message = th.getMessage();
                                                    if (message == null) {
                                                    }
                                                    StringBuilder sb = new StringBuilder();
                                                    sb.append("deferred index ");
                                                    sb.append(str2);
                                                    sb.append(" not built after ");
                                                    i = i2;
                                                    sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                                    sb.append("ms: ");
                                                    sb.append(message);
                                                    ue4.b(sb.toString());
                                                    synchronized (oj7Var.V) {
                                                    }
                                                } catch (Throwable th3) {
                                                    synchronized (oj7Var.V) {
                                                        oj7Var.W = null;
                                                        if (r12 != 0) {
                                                            r12.interrupt();
                                                        }
                                                        if (sQLitePreparedStatement2 != null) {
                                                            sQLitePreparedStatement2.dispose();
                                                        }
                                                        if (sQLiteDatabase != null) {
                                                            for (int i4 = 0; i4 < 20; i4++) {
                                                                try {
                                                                    sQLitePreparedStatement3 = sQLiteDatabase.executeFast("ROLLBACK");
                                                                    try {
                                                                        sQLitePreparedStatement3.step();
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        try {
                                                                            String message2 = th.getMessage();
                                                                            if (message2 == null || !message2.contains("no transaction")) {
                                                                                if (sQLitePreparedStatement3 != null) {
                                                                                    sQLitePreparedStatement3.dispose();
                                                                                }
                                                                            }
                                                                        } finally {
                                                                            if (sQLitePreparedStatement3 != null) {
                                                                                sQLitePreparedStatement3.dispose();
                                                                            }
                                                                        }
                                                                    }
                                                                } catch (Throwable th5) {
                                                                    th = th5;
                                                                    sQLitePreparedStatement3 = null;
                                                                }
                                                                sQLitePreparedStatement3.dispose();
                                                                break;
                                                            }
                                                        }
                                                        try {
                                                            oj7Var.b.setInterruptOnBusy(null);
                                                        } catch (Throwable unused) {
                                                        }
                                                        if (sQLiteDatabase != null) {
                                                            sQLiteDatabase.close();
                                                        }
                                                        oj7.t0.set(false);
                                                        throw th3;
                                                    }
                                                }
                                            }
                                        } else {
                                            z2 = oj7Var.q0(str2);
                                            synchronized (oj7Var.V) {
                                                oj7Var.W = null;
                                            }
                                            thread2.interrupt();
                                            if (!z2) {
                                                for (int i5 = r3; i5 < 20; i5++) {
                                                    try {
                                                        sQLitePreparedStatement5 = sQLiteDatabase.executeFast("ROLLBACK");
                                                        try {
                                                            sQLitePreparedStatement5.step();
                                                        } catch (Throwable th6) {
                                                            th = th6;
                                                            try {
                                                                String message3 = th.getMessage();
                                                                if (message3 == null || !message3.contains("no transaction")) {
                                                                    if (sQLitePreparedStatement5 != null) {
                                                                        sQLitePreparedStatement5.dispose();
                                                                    }
                                                                }
                                                            } finally {
                                                                if (sQLitePreparedStatement5 != null) {
                                                                    sQLitePreparedStatement5.dispose();
                                                                }
                                                            }
                                                        }
                                                    } catch (Throwable th7) {
                                                        th = th7;
                                                        sQLitePreparedStatement5 = null;
                                                    }
                                                    break;
                                                }
                                            }
                                            try {
                                                oj7Var.b.setInterruptOnBusy(null);
                                            } catch (Throwable unused2) {
                                            }
                                            sQLiteDatabase.close();
                                            oj7.t0.set(r3);
                                            z = r3;
                                            i = i2;
                                        }
                                    }
                                } catch (Throwable th8) {
                                    th = th8;
                                    sQLitePreparedStatement2 = null;
                                    r12 = thread2;
                                }
                            } catch (Throwable th9) {
                                th = th9;
                                sQLitePreparedStatement = null;
                                sQLitePreparedStatement2 = sQLitePreparedStatement;
                                r12 = sQLitePreparedStatement;
                                String message4 = th.getMessage();
                                z = (message4 == null && message4.contains("interrupt")) ? true : r3;
                                StringBuilder sb2 = new StringBuilder();
                                sb2.append("deferred index ");
                                sb2.append(str2);
                                sb2.append(" not built after ");
                                i = i2;
                                sb2.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                sb2.append("ms: ");
                                sb2.append(message4);
                                ue4.b(sb2.toString());
                                synchronized (oj7Var.V) {
                                    oj7Var.W = null;
                                }
                                if (r12 != 0) {
                                    r12.interrupt();
                                }
                                if (sQLitePreparedStatement2 != null) {
                                    sQLitePreparedStatement2.dispose();
                                }
                                if (sQLiteDatabase != null) {
                                    for (int i6 = 0; i6 < 20; i6++) {
                                        try {
                                            sQLitePreparedStatement4 = sQLiteDatabase.executeFast("ROLLBACK");
                                            try {
                                                sQLitePreparedStatement4.step();
                                            } catch (Throwable th10) {
                                                th = th10;
                                                try {
                                                    String message5 = th.getMessage();
                                                    if (message5 == null || !message5.contains("no transaction")) {
                                                        if (sQLitePreparedStatement4 != null) {
                                                            sQLitePreparedStatement4.dispose();
                                                        }
                                                    }
                                                } finally {
                                                    if (sQLitePreparedStatement4 != null) {
                                                        sQLitePreparedStatement4.dispose();
                                                    }
                                                }
                                            }
                                        } catch (Throwable th11) {
                                            th = th11;
                                            sQLitePreparedStatement4 = null;
                                        }
                                        sQLitePreparedStatement4.dispose();
                                        break;
                                    }
                                }
                                try {
                                    oj7Var.b.setInterruptOnBusy(null);
                                } catch (Throwable unused3) {
                                }
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.close();
                                }
                                oj7.t0.set(false);
                                z2 = false;
                                if (!z2) {
                                    if (oj7Var.Z) {
                                        return;
                                    }
                                    int i7 = oj7Var.Y + (z ? 1 : 5);
                                    oj7Var.Y = i7;
                                    oj7Var.F1(Math.min(600000L, i7 * 30000));
                                    return;
                                }
                                StringBuilder p3 = np8.p("deferred index ", str2, " built in ");
                                p3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                p3.append("ms, attempts before = ");
                                p3.append(oj7Var.Y);
                                ue4.b(p3.toString());
                                oj7Var.U0(str2);
                                i2 = i + 1;
                                r3 = 0;
                            }
                        } catch (Throwable th12) {
                            oj7Var.Z = true;
                            throw th12;
                        }
                    } catch (Throwable th13) {
                        th = th13;
                        sQLiteDatabase = null;
                        sQLitePreparedStatement = null;
                    }
                }
                i2 = i + 1;
                r3 = 0;
            } catch (Exception e) {
                ue4.g(e, true);
                return;
            }
        }
    }

    private final void c() {
        oj7 oj7Var = this.b;
        try {
            oj7Var.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
        } catch (Exception e) {
            oj7Var.p(e, true);
        }
    }

    private final void d() {
        oj7 oj7Var = this.b;
        try {
            oj7Var.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
        } catch (Exception e) {
            oj7Var.p(e, true);
        }
    }

    private final void e() {
        oj7 oj7Var = this.b;
        oj7Var.q(true);
        oj7Var.t();
        oj7Var.W0(1);
        ol.d3(new kh7(oj7Var, (byte) 23));
    }

    private final void f() {
        Throwable th;
        SQLiteCursor queryFinalized;
        oj7 oj7Var = this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 1;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                queryFinalized = oj7Var.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            ArrayList arrayList3 = new ArrayList();
            while (queryFinalized.next()) {
                long intValue = queryFinalized.intValue(0);
                TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                tL_contact.user_id = intValue;
                tL_contact.mutual = queryFinalized.intValue(1) == 1;
                arrayList.add(tL_contact);
                arrayList3.add(Long.valueOf(tL_contact.user_id));
            }
            queryFinalized.dispose();
            if (!arrayList3.isEmpty()) {
                oj7Var.m0(arrayList3, arrayList2, false);
            }
        } catch (Exception e2) {
            e = e2;
            sQLiteCursor = queryFinalized;
            arrayList.clear();
            arrayList2.clear();
            oj7Var.p(e, true);
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            ix2 contactsController = oj7Var.getContactsController();
            contactsController.getClass();
            ol.d3(new xw2(contactsController, arrayList2, i, arrayList, (byte) 0));
        } catch (Throwable th3) {
            th = th3;
            sQLiteCursor = queryFinalized;
            if (sQLiteCursor == null) {
                throw th;
            }
            sQLiteCursor.dispose();
            throw th;
        }
        ix2 contactsController2 = oj7Var.getContactsController();
        contactsController2.getClass();
        ol.d3(new xw2(contactsController2, arrayList2, i, arrayList, (byte) 0));
    }

    private final void g() {
        oj7 oj7Var = this.b;
        if (oj7Var.X != null || oj7Var.a0) {
            return;
        }
        oj7Var.Y = 0;
        oj7Var.F1(15000L);
    }

    private final void h() {
        oj7 oj7Var = this.b;
        ArrayList arrayList = oj7Var.getMessagesController().G0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((eg7) arrayList.get(i)).d = ((eg7) arrayList.get(i)).e;
        }
        oj7Var.L = oj7Var.N;
        oj7Var.M = oj7Var.O;
        ds7 notificationCenter = oj7Var.getNotificationCenter();
        int i2 = yg7.s5;
        notificationCenter.k(2, 256);
    }

    private final void i() {
        oj7 oj7Var = this.b;
        oj7Var.getNotificationCenter().k(ds7.w5, new Object[0]);
        oj7Var.getNotificationCenter().k(ds7.O4, new Object[0]);
        oj7Var.getMessagesController().F1().a();
    }

    private final void j() {
        oj7 oj7Var = this.b;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = oj7Var.b.queryFinalized("SELECT data FROM wallpapers2 WHERE 1 ORDER BY num ASC", new Object[0]);
                ArrayList arrayList = new ArrayList();
                while (sQLiteCursor.next()) {
                    NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                    if (byteBufferValue != null) {
                        TLRPC.WallPaper TLdeserialize = TLRPC.WallPaper.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(false), false);
                        byteBufferValue.reuse();
                        if (TLdeserialize != null) {
                            arrayList.add(TLdeserialize);
                        }
                    }
                }
                ol.d3(new ze(arrayList, (byte) 7));
                sQLiteCursor.dispose();
            } catch (Exception e) {
                oj7Var.p(e, true);
                if (sQLiteCursor != null) {
                    sQLiteCursor.dispose();
                }
            }
        } catch (Throwable th) {
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            throw th;
        }
    }

    private final void k() {
        this.b.C0();
    }

    private final void l() {
        this.b.getNotificationCenter().k(ds7.w5, new Object[0]);
    }

    private final void m() {
        oj7 oj7Var = this.b;
        ArrayList arrayList = oj7Var.getMessagesController().G0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((eg7) arrayList.get(i)).d = ((eg7) arrayList.get(i)).e;
        }
        oj7Var.L = oj7Var.N;
        oj7Var.M = oj7Var.O;
        ds7 notificationCenter = oj7Var.getNotificationCenter();
        int i2 = yg7.s5;
        notificationCenter.k(2, 256);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:80:0x02db  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x02e0  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02e7  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x02ec  */
    /* JADX WARN: Type inference failed for: r5v0 */
    /* JADX WARN: Type inference failed for: r5v22, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r5v44 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteCursor sQLiteCursor;
        boolean z;
        int i = 3;
        ?? r5 = 0;
        int i2 = 1;
        switch (this.a) {
            case 0:
                b();
                return;
            case 1:
                oj7 oj7Var = this.b;
                if (oj7Var.R) {
                    return;
                }
                oj7Var.R = true;
                ds7.f(oj7Var.currentAccount).k(ds7.V4, Boolean.TRUE);
                ol.e3(new kh7(oj7Var, (byte) 3), 15000L);
                return;
            case 2:
                oj7 oj7Var2 = this.b;
                try {
                    zl6 zl6Var = new zl6();
                    Map<String, ?> all = yg7.s1(oj7Var2.currentAccount).X3.getAll();
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        String key = entry.getKey();
                        if (key.startsWith("notify2_")) {
                            Integer num = (Integer) entry.getValue();
                            if (num.intValue() == 2 || num.intValue() == 3) {
                                String replace = key.replace("notify2_", "");
                                long j = 1;
                                if (num.intValue() != 2) {
                                    if (((Integer) all.get("notifyuntil_" + replace)) != null) {
                                        j = 1 | (r0.intValue() << 32);
                                    }
                                }
                                try {
                                    zl6Var.k(Long.parseLong(replace), Long.valueOf(j));
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                    try {
                        oj7Var2.b.beginTransaction();
                        SQLitePreparedStatement executeFast = oj7Var2.b.executeFast("REPLACE INTO dialog_settings VALUES(?, ?)");
                        for (int i3 = 0; i3 < zl6Var.m(); i3++) {
                            executeFast.requery();
                            executeFast.bindLong(1, zl6Var.j(i3));
                            executeFast.bindLong(2, ((Long) zl6Var.n(i3)).longValue());
                            executeFast.step();
                        }
                        executeFast.dispose();
                        oj7Var2.b.commitTransaction();
                        return;
                    } catch (Exception e2) {
                        oj7Var2.p(e2, true);
                        return;
                    }
                } catch (Throwable th) {
                    oj7Var2.p(th, true);
                    return;
                }
            case 3:
                oj7 oj7Var3 = this.b;
                oj7Var3.R = false;
                ds7.f(oj7Var3.currentAccount).k(ds7.V4, Boolean.FALSE);
                return;
            case 4:
                oj7 oj7Var4 = this.b;
                try {
                    oj7Var4.b.executeFast("DELETE FROM widget_heights").stepThis().dispose();
                } catch (Exception e3) {
                    oj7Var4.p(e3, true);
                }
                int i4 = oj7Var4.currentAccount;
                ConcurrentHashMap concurrentHashMap = b7d.a;
                ol.d3(new dx0(i4, (byte) 16));
                return;
            case 5:
                oj7 oj7Var5 = this.b;
                if (oj7Var5.R) {
                    oj7Var5.R = false;
                    ds7.f(oj7Var5.currentAccount).k(ds7.V4, Boolean.FALSE);
                    return;
                }
                return;
            case 6:
                ds7.f(this.b.currentAccount).k(ds7.d5, new Object[0]);
                return;
            case 7:
                oj7 oj7Var6 = this.b;
                oj7Var6.R = true;
                ds7.f(oj7Var6.currentAccount).k(ds7.V4, Boolean.TRUE);
                return;
            case 8:
                oj7 oj7Var7 = this.b;
                oj7Var7.R = false;
                ds7.f(oj7Var7.currentAccount).k(ds7.V4, Boolean.FALSE);
                return;
            case 9:
                try {
                    this.b.b.executeFast("DELETE FROM fact_checks WHERE expires > " + System.currentTimeMillis()).stepThis().dispose();
                    return;
                } catch (Exception e4) {
                    ue4.g(e4, true);
                    return;
                }
            case 10:
                oj7 oj7Var8 = this.b;
                ArrayList arrayList = oj7Var8.getMessagesController().G0;
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((eg7) arrayList.get(i5)).d = ((eg7) arrayList.get(i5)).e;
                }
                oj7Var8.L = oj7Var8.N;
                oj7Var8.M = oj7Var8.O;
                return;
            case 11:
                a();
                return;
            case 12:
                this.b.u1(true);
                return;
            case 13:
                oj7 oj7Var9 = this.b;
                try {
                    oj7Var9.b.executeFast("DELETE FROM sent_files_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e5) {
                    oj7Var9.p(e5, true);
                    return;
                }
            case 14:
                this.b.getNotificationCenter().k(ds7.F1, new Object[0]);
                return;
            case 15:
                c();
                return;
            case 16:
                d();
                return;
            case 17:
                e();
                return;
            case 18:
                f();
                return;
            case 19:
                g();
                return;
            case 20:
                h();
                return;
            case 21:
                this.b.z0();
                return;
            case 22:
                this.b.getMessagesController().F1().a();
                return;
            case 23:
                i();
                return;
            case 24:
                this.b.D0();
                return;
            case 25:
                k();
                return;
            case 26:
                l();
                return;
            case 27:
                j();
                return;
            case 28:
                m();
                return;
            default:
                oj7 oj7Var10 = this.b;
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SparseArray sparseArray = new SparseArray();
                    arrayList2.add(Long.valueOf(oj7Var10.getUserConfig().e()));
                    SQLiteCursor queryFinalized = oj7Var10.b.queryFinalized("SELECT id, ord, unread_count, flags, title, color, entities, noanimate FROM dialog_filter WHERE 1", new Object[0]);
                    boolean z2 = false;
                    int i6 = 0;
                    while (queryFinalized.next()) {
                        try {
                            try {
                                eg7 eg7Var = new eg7();
                                eg7Var.a = queryFinalized.intValue(r5);
                                eg7Var.f = queryFinalized.intValue(i2);
                                eg7Var.d = -1;
                                eg7Var.e = -1;
                                eg7Var.g = queryFinalized.intValue(i);
                                eg7Var.b = queryFinalized.stringValue(4);
                                eg7Var.m = queryFinalized.intValue(5);
                                eg7Var.c = new ArrayList();
                                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(6);
                                if (byteBufferValue != null) {
                                    try {
                                        eg7Var.c = Vector.deserialize(byteBufferValue, new a37((byte) 23), (boolean) r5);
                                        byteBufferValue.reuse();
                                    } catch (Exception e6) {
                                        e = e6;
                                        z = i2;
                                        sQLiteCursor = queryFinalized;
                                        sQLitePreparedStatement = null;
                                        try {
                                            oj7Var10.p(e, z);
                                            if (sQLiteCursor != null) {
                                            }
                                            if (sQLitePreparedStatement != null) {
                                            }
                                        } catch (Throwable th2) {
                                            th = th2;
                                            if (sQLiteCursor != null) {
                                                sQLiteCursor.dispose();
                                            }
                                            if (sQLitePreparedStatement != null) {
                                                sQLitePreparedStatement.dispose();
                                            }
                                            throw th;
                                        }
                                    }
                                }
                                eg7Var.n = queryFinalized.intValue(7) == i2 ? i2 : r5;
                                oj7Var10.I.add(eg7Var);
                                oj7Var10.J.put(eg7Var.a, eg7Var);
                                sparseArray.put(eg7Var.a, eg7Var);
                                if (eg7Var.e < 0) {
                                    i6 = i2;
                                }
                                int i7 = r5;
                                int i8 = r5;
                                while (i7 < 2) {
                                    SQLiteDatabase sQLiteDatabase = oj7Var10.b;
                                    SQLiteCursor queryFinalized2 = i7 == 0 ? sQLiteDatabase.queryFinalized("SELECT peer, pin FROM dialog_filter_pin_v2 WHERE id = " + eg7Var.a, new Object[i8]) : sQLiteDatabase.queryFinalized("SELECT peer FROM dialog_filter_ep WHERE id = " + eg7Var.a, new Object[i8]);
                                    while (queryFinalized2.next()) {
                                        ArrayList arrayList6 = arrayList3;
                                        long longValue = queryFinalized2.longValue(i8);
                                        if (i7 == 0) {
                                            if (!uh3.B(longValue)) {
                                                eg7Var.h.add(Long.valueOf(longValue));
                                            }
                                            int intValue = queryFinalized2.intValue(1);
                                            if (intValue != Integer.MIN_VALUE) {
                                                eg7Var.j.put(longValue, intValue);
                                                if (!arrayList5.contains(Long.valueOf(longValue))) {
                                                    arrayList5.add(Long.valueOf(longValue));
                                                }
                                            }
                                        } else if (!uh3.B(longValue)) {
                                            eg7Var.i.add(Long.valueOf(longValue));
                                        }
                                        if (uh3.y(longValue)) {
                                            long j2 = -longValue;
                                            if (!arrayList6.contains(Long.valueOf(j2))) {
                                                arrayList6.add(Long.valueOf(j2));
                                            }
                                        } else if (!uh3.D(longValue)) {
                                            int i9 = (int) (longValue & 4294967295L);
                                            if (!arrayList4.contains(Integer.valueOf(i9))) {
                                                arrayList4.add(Integer.valueOf(i9));
                                            }
                                        } else if (!arrayList2.contains(Long.valueOf(longValue))) {
                                            arrayList2.add(Long.valueOf(longValue));
                                        }
                                        arrayList3 = arrayList6;
                                        i8 = 0;
                                    }
                                    queryFinalized2.dispose();
                                    i7++;
                                    arrayList3 = arrayList3;
                                    i8 = 0;
                                }
                                ArrayList arrayList7 = arrayList3;
                                if (eg7Var.a == 0) {
                                    z2 = true;
                                }
                                arrayList3 = arrayList7;
                                i = 3;
                                r5 = 0;
                                i2 = 1;
                            } catch (Exception e7) {
                                e = e7;
                                sQLiteCursor = queryFinalized;
                                sQLitePreparedStatement = null;
                                z = 1;
                                oj7Var10.p(e, z);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                if (sQLitePreparedStatement != null) {
                                    sQLitePreparedStatement.dispose();
                                    return;
                                }
                                return;
                            }
                        } catch (Throwable th3) {
                            th = th3;
                            sQLiteCursor = queryFinalized;
                            sQLitePreparedStatement = null;
                            if (sQLiteCursor != null) {
                            }
                            if (sQLitePreparedStatement != null) {
                            }
                            throw th;
                        }
                    }
                    ArrayList arrayList8 = arrayList3;
                    queryFinalized.dispose();
                    if (!z2) {
                        eg7 eg7Var2 = new eg7();
                        eg7Var2.a = 0;
                        eg7Var2.f = 0;
                        eg7Var2.m = -1;
                        eg7Var2.b = "ALL_CHATS";
                        int i10 = 0;
                        while (true) {
                            int size2 = oj7Var10.I.size();
                            ArrayList arrayList9 = oj7Var10.I;
                            if (i10 < size2) {
                                ((eg7) arrayList9.get(i10)).f++;
                                i10++;
                            } else {
                                arrayList9.add(eg7Var2);
                                oj7Var10.J.put(eg7Var2.a, eg7Var2);
                                sparseArray.put(eg7Var2.a, eg7Var2);
                                sQLitePreparedStatement = oj7Var10.b.executeFast("REPLACE INTO dialog_filter VALUES(?, ?, ?, ?, ?, ?, ?, ?)");
                                try {
                                    sQLitePreparedStatement.bindInteger(1, eg7Var2.a);
                                    sQLitePreparedStatement.bindInteger(2, eg7Var2.f);
                                    sQLitePreparedStatement.bindInteger(3, eg7Var2.d);
                                    sQLitePreparedStatement.bindInteger(4, eg7Var2.g);
                                    sQLitePreparedStatement.bindString(5, eg7Var2.b);
                                    sQLitePreparedStatement.bindInteger(6, eg7Var2.m);
                                    Vector vector = new Vector(new a37((byte) 23));
                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(vector.getObjectSize());
                                    vector.serializeToStream(nativeByteBuffer);
                                    sQLitePreparedStatement.bindByteBuffer(7, nativeByteBuffer);
                                    sQLitePreparedStatement.bindInteger(8, eg7Var2.n ? 1 : 0);
                                    sQLitePreparedStatement.stepThis().dispose();
                                    nativeByteBuffer.reuse();
                                } catch (Exception e8) {
                                    e = e8;
                                    sQLiteCursor = null;
                                    z = 1;
                                    oj7Var10.p(e, z);
                                    if (sQLiteCursor != null) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                } catch (Throwable th4) {
                                    th = th4;
                                    sQLiteCursor = null;
                                    if (sQLiteCursor != null) {
                                    }
                                    if (sQLitePreparedStatement != null) {
                                    }
                                    throw th;
                                }
                            }
                        }
                    }
                    Collections.sort(oj7Var10.I, new cd6((byte) 25));
                    if (i6 != 0) {
                        oj7Var10.i(true);
                    }
                    TLRPC.TL_messages_dialogs H0 = !arrayList5.isEmpty() ? oj7Var10.H0(arrayList2, arrayList8, arrayList4, TextUtils.join(",", arrayList5)) : new TLRPC.TL_messages_dialogs();
                    ArrayList arrayList10 = new ArrayList();
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    if (!arrayList4.isEmpty()) {
                        oj7Var10.V(TextUtils.join(",", arrayList4), arrayList12, arrayList2);
                    }
                    if (!arrayList2.isEmpty()) {
                        oj7Var10.m0(arrayList2, arrayList10, false);
                    }
                    if (!arrayList8.isEmpty()) {
                        oj7Var10.R(TextUtils.join(",", arrayList8), arrayList11);
                    }
                    yg7 messagesController = oj7Var10.getMessagesController();
                    ArrayList arrayList13 = new ArrayList(oj7Var10.I);
                    messagesController.getClass();
                    Utilities.d.c(new re7(messagesController, H0, arrayList12, null, 0, arrayList13, arrayList10, arrayList11, null));
                    return;
                } catch (Exception e9) {
                    e = e9;
                    sQLitePreparedStatement = null;
                } catch (Throwable th5) {
                    th = th5;
                    sQLitePreparedStatement = null;
                }
        }
    }
}
