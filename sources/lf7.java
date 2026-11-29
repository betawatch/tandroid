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

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class lf7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ nh7 b;

    public /* synthetic */ lf7(nh7 nh7Var, byte b) {
        this.a = b;
        this.b = nh7Var;
    }

    private final void a() {
        nh7 nh7Var;
        int i = 0;
        while (true) {
            nh7Var = this.b;
            if (i >= 2) {
                break;
            }
            nh7Var.getUserConfig().w(i, 0, 0, 0L, 0L, 0L, 0L);
            nh7Var.getUserConfig().y(i, 0);
            i++;
        }
        aec userConfig = nh7Var.getUserConfig();
        userConfig.j().edit().remove("filtersLoaded").apply();
        userConfig.Q = false;
        aec userConfig2 = nh7Var.getUserConfig();
        SharedPreferences.Editor edit = userConfig2.j().edit();
        for (String str : userConfig2.j().getAll().keySet()) {
            if (str.startsWith("2pinnedDialogsLoaded")) {
                edit.remove(str);
            }
        }
        edit.apply();
        nh7Var.getNotificationCenter().k(op7.O4, new Object[0]);
        nh7Var.getMediaDataController().H0(false, true, null);
        nh7Var.getNotificationCenter().k(op7.w5, new Object[0]);
        nh7Var.getMessagesController().P1().p();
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
        nh7 nh7Var = this.b;
        nh7Var.X = null;
        if (nh7Var.b == null || nh7Var.c == null || nh7Var.Z || !nh7Var.getMessagesController().o3) {
            return;
        }
        ?? r3 = 0;
        int i2 = 0;
        while (true) {
            String[][] strArr = nh7.s0;
            if (i2 >= 4) {
                return;
            }
            String str2 = strArr[i2][r3];
            try {
                if (nh7Var.q0(str2)) {
                    nh7Var.U0(str2);
                    i = i2;
                } else {
                    if (nh7Var.a0) {
                        return;
                    }
                    if (nh7Var.Y >= 20) {
                        StringBuilder p = um8.p("deferred index ", str2, " given up for this launch after ");
                        p.append(nh7Var.Y);
                        p.append(" attempts");
                        fd4.b(p.toString());
                        return;
                    }
                    if (!nh7Var.j()) {
                        nh7Var.F1(60000L);
                        return;
                    }
                    if (nh7Var.c != null && nh7Var.c0 < 3 && (nh7Var.b0 == 0 || SystemClock.elapsedRealtime() - nh7Var.b0 >= 60000)) {
                        long length = nh7Var.c.length();
                        try {
                            ActivityManager activityManager = (ActivityManager) a.b.getSystemService("activity");
                            ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                            activityManager.getMemoryInfo(memoryInfo);
                            if (length >= 67108864 && length <= memoryInfo.availMem / 2 && nh7.t0.compareAndSet(r3, true)) {
                                nh7Var.a0 = true;
                                nh7Var.c0++;
                                Thread thread = new Thread(new as6((Object) nh7Var, (Object) nh7Var.c, length, (byte) 14), "deferredIndexPrewarm_" + nh7Var.currentAccount);
                                thread.setPriority(1);
                                thread.start();
                                return;
                            }
                        } catch (Throwable th) {
                            fd4.g(th, true);
                        }
                    }
                    if (!nh7.t0.compareAndSet(r3, true)) {
                        nh7Var.F1(20000L);
                        return;
                    }
                    long elapsedRealtime = SystemClock.elapsedRealtime();
                    StringBuilder p2 = um8.p("deferred index ", str2, " build started, db size ");
                    p2.append(nh7Var.c.length());
                    p2.append(", attempts before = ");
                    b10.q(nh7Var.Y, p2);
                    try {
                        sQLiteDatabase = new SQLiteDatabase(nh7Var.c.getPath());
                        try {
                            sQLiteDatabase.interrupt();
                            int tryTransactionState = nh7Var.b.tryTransactionState();
                            nh7Var.b.setInterruptOnBusy(sQLiteDatabase);
                            if (tryTransactionState != 0) {
                                throw new SQLiteException("interrupted: the app's connection is in a transaction (" + tryTransactionState + ")");
                            }
                            try {
                                sQLiteDatabase.executeFast("PRAGMA busy_timeout = 2000").stepThis().dispose();
                                synchronized (nh7Var.V) {
                                    try {
                                        nh7Var.W = sQLiteDatabase;
                                    } finally {
                                    }
                                }
                                Thread thread2 = new Thread(new sa7(nh7Var, sQLiteDatabase, (byte) 15), "deferredIndexWatchdog_" + nh7Var.currentAccount);
                                try {
                                    thread2.setPriority(5);
                                    thread2.start();
                                    int i3 = r3;
                                    while (true) {
                                        String[] strArr2 = nh7.s0[i2];
                                        if (i3 <= strArr2.length) {
                                            if (i3 == 0) {
                                                str = "BEGIN IMMEDIATE";
                                            } else if (i3 < strArr2.length) {
                                                str = strArr2[i3];
                                            } else {
                                                if (nh7Var.b.tryTransactionState() != 0) {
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
                                                    fd4.b(sb.toString());
                                                    synchronized (nh7Var.V) {
                                                    }
                                                } catch (Throwable th3) {
                                                    synchronized (nh7Var.V) {
                                                        nh7Var.W = null;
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
                                                            nh7Var.b.setInterruptOnBusy(null);
                                                        } catch (Throwable unused) {
                                                        }
                                                        if (sQLiteDatabase != null) {
                                                            sQLiteDatabase.close();
                                                        }
                                                        nh7.t0.set(false);
                                                        throw th3;
                                                    }
                                                }
                                            }
                                        } else {
                                            z2 = nh7Var.q0(str2);
                                            synchronized (nh7Var.V) {
                                                nh7Var.W = null;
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
                                                nh7Var.b.setInterruptOnBusy(null);
                                            } catch (Throwable unused2) {
                                            }
                                            sQLiteDatabase.close();
                                            nh7.t0.set(r3);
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
                                fd4.b(sb2.toString());
                                synchronized (nh7Var.V) {
                                    nh7Var.W = null;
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
                                    nh7Var.b.setInterruptOnBusy(null);
                                } catch (Throwable unused3) {
                                }
                                if (sQLiteDatabase != null) {
                                    sQLiteDatabase.close();
                                }
                                nh7.t0.set(false);
                                z2 = false;
                                if (!z2) {
                                    if (nh7Var.Z) {
                                        return;
                                    }
                                    int i7 = nh7Var.Y + (z ? 1 : 5);
                                    nh7Var.Y = i7;
                                    nh7Var.F1(Math.min(600000L, i7 * 30000));
                                    return;
                                }
                                StringBuilder p3 = um8.p("deferred index ", str2, " built in ");
                                p3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                p3.append("ms, attempts before = ");
                                p3.append(nh7Var.Y);
                                fd4.b(p3.toString());
                                nh7Var.U0(str2);
                                i2 = i + 1;
                                r3 = 0;
                            }
                        } catch (Throwable th12) {
                            nh7Var.Z = true;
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
                fd4.g(e, true);
                return;
            }
        }
    }

    private final void c() {
        nh7 nh7Var = this.b;
        try {
            nh7Var.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
        } catch (Exception e) {
            nh7Var.p(e, true);
        }
    }

    private final void d() {
        nh7 nh7Var = this.b;
        try {
            nh7Var.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
        } catch (Exception e) {
            nh7Var.p(e, true);
        }
    }

    private final void e() {
        nh7 nh7Var = this.b;
        nh7Var.q(true);
        nh7Var.t();
        nh7Var.W0(1);
        hm.c3(new lf7(nh7Var, (byte) 22));
    }

    private final void f() {
        Throwable th;
        SQLiteCursor queryFinalized;
        nh7 nh7Var = this.b;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int i = 1;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                queryFinalized = nh7Var.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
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
                nh7Var.m0(arrayList3, arrayList2, false);
            }
        } catch (Exception e2) {
            e = e2;
            sQLiteCursor = queryFinalized;
            arrayList.clear();
            arrayList2.clear();
            nh7Var.p(e, true);
            if (sQLiteCursor != null) {
                sQLiteCursor.dispose();
            }
            rw2 contactsController = nh7Var.getContactsController();
            contactsController.getClass();
            hm.c3(new gw2(contactsController, arrayList2, i, arrayList, (byte) 0));
        } catch (Throwable th3) {
            th = th3;
            sQLiteCursor = queryFinalized;
            if (sQLiteCursor == null) {
                throw th;
            }
            sQLiteCursor.dispose();
            throw th;
        }
        rw2 contactsController2 = nh7Var.getContactsController();
        contactsController2.getClass();
        hm.c3(new gw2(contactsController2, arrayList2, i, arrayList, (byte) 0));
    }

    private final void g() {
        nh7 nh7Var = this.b;
        ArrayList arrayList = nh7Var.getMessagesController().G0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ee7) arrayList.get(i)).d = ((ee7) arrayList.get(i)).e;
        }
        nh7Var.L = nh7Var.N;
        nh7Var.M = nh7Var.O;
        op7 notificationCenter = nh7Var.getNotificationCenter();
        int i2 = ye7.t5;
        notificationCenter.k(2, 256);
    }

    private final void h() {
        nh7 nh7Var = this.b;
        if (nh7Var.X != null || nh7Var.a0) {
            return;
        }
        nh7Var.Y = 0;
        nh7Var.F1(15000L);
    }

    private final void i() {
        nh7 nh7Var = this.b;
        nh7Var.getNotificationCenter().k(op7.w5, new Object[0]);
        nh7Var.getNotificationCenter().k(op7.O4, new Object[0]);
        nh7Var.getMessagesController().G1().a();
    }

    private final void j() {
        nh7 nh7Var = this.b;
        SQLiteCursor sQLiteCursor = null;
        try {
            try {
                sQLiteCursor = nh7Var.b.queryFinalized("SELECT data FROM wallpapers2 WHERE 1 ORDER BY num ASC", new Object[0]);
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
                hm.c3(new tf(arrayList, (byte) 7));
                sQLiteCursor.dispose();
            } catch (Exception e) {
                nh7Var.p(e, true);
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
        this.b.getNotificationCenter().k(op7.w5, new Object[0]);
    }

    private final void m() {
        nh7 nh7Var = this.b;
        ArrayList arrayList = nh7Var.getMessagesController().G0;
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            ((ee7) arrayList.get(i)).d = ((ee7) arrayList.get(i)).e;
        }
        nh7Var.L = nh7Var.N;
        nh7Var.M = nh7Var.O;
        op7 notificationCenter = nh7Var.getNotificationCenter();
        int i2 = ye7.t5;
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
                nh7 nh7Var = this.b;
                if (nh7Var.R) {
                    return;
                }
                nh7Var.R = true;
                op7.f(nh7Var.currentAccount).k(op7.V4, Boolean.TRUE);
                hm.d3(new lf7(nh7Var, (byte) 3), 15000L);
                return;
            case 2:
                nh7 nh7Var2 = this.b;
                try {
                    zj6 zj6Var = new zj6();
                    Map<String, ?> all = ye7.t1(nh7Var2.currentAccount).X3.getAll();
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
                                    zj6Var.k(Long.parseLong(replace), Long.valueOf(j));
                                } catch (Exception e) {
                                    e.printStackTrace();
                                }
                            }
                        }
                    }
                    try {
                        nh7Var2.b.beginTransaction();
                        SQLitePreparedStatement executeFast = nh7Var2.b.executeFast("REPLACE INTO dialog_settings VALUES(?, ?)");
                        for (int i3 = 0; i3 < zj6Var.m(); i3++) {
                            executeFast.requery();
                            executeFast.bindLong(1, zj6Var.j(i3));
                            executeFast.bindLong(2, ((Long) zj6Var.n(i3)).longValue());
                            executeFast.step();
                        }
                        executeFast.dispose();
                        nh7Var2.b.commitTransaction();
                        return;
                    } catch (Exception e2) {
                        nh7Var2.p(e2, true);
                        return;
                    }
                } catch (Throwable th) {
                    nh7Var2.p(th, true);
                    return;
                }
            case 3:
                nh7 nh7Var3 = this.b;
                nh7Var3.R = false;
                op7.f(nh7Var3.currentAccount).k(op7.V4, Boolean.FALSE);
                return;
            case 4:
                nh7 nh7Var4 = this.b;
                try {
                    nh7Var4.b.executeFast("DELETE FROM widget_heights").stepThis().dispose();
                } catch (Exception e3) {
                    nh7Var4.p(e3, true);
                }
                int i4 = nh7Var4.currentAccount;
                ConcurrentHashMap concurrentHashMap = r3d.a;
                hm.c3(new fx0(i4, (byte) 16));
                return;
            case 5:
                nh7 nh7Var5 = this.b;
                if (nh7Var5.R) {
                    nh7Var5.R = false;
                    op7.f(nh7Var5.currentAccount).k(op7.V4, Boolean.FALSE);
                    return;
                }
                return;
            case 6:
                op7.f(this.b.currentAccount).k(op7.d5, new Object[0]);
                return;
            case 7:
                nh7 nh7Var6 = this.b;
                nh7Var6.R = true;
                op7.f(nh7Var6.currentAccount).k(op7.V4, Boolean.TRUE);
                return;
            case 8:
                nh7 nh7Var7 = this.b;
                nh7Var7.R = false;
                op7.f(nh7Var7.currentAccount).k(op7.V4, Boolean.FALSE);
                return;
            case 9:
                try {
                    this.b.b.executeFast("DELETE FROM fact_checks WHERE expires > " + System.currentTimeMillis()).stepThis().dispose();
                    return;
                } catch (Exception e4) {
                    fd4.g(e4, true);
                    return;
                }
            case 10:
                nh7 nh7Var8 = this.b;
                ArrayList arrayList = nh7Var8.getMessagesController().G0;
                int size = arrayList.size();
                for (int i5 = 0; i5 < size; i5++) {
                    ((ee7) arrayList.get(i5)).d = ((ee7) arrayList.get(i5)).e;
                }
                nh7Var8.L = nh7Var8.N;
                nh7Var8.M = nh7Var8.O;
                return;
            case 11:
                a();
                return;
            case 12:
                this.b.u1(true);
                return;
            case 13:
                nh7 nh7Var9 = this.b;
                try {
                    nh7Var9.b.executeFast("DELETE FROM sent_files_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e5) {
                    nh7Var9.p(e5, true);
                    return;
                }
            case 14:
                this.b.getNotificationCenter().k(op7.F1, new Object[0]);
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
                i();
                return;
            case 23:
                this.b.getMessagesController().G1().a();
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
                nh7 nh7Var10 = this.b;
                try {
                    ArrayList arrayList2 = new ArrayList();
                    ArrayList arrayList3 = new ArrayList();
                    ArrayList arrayList4 = new ArrayList();
                    ArrayList arrayList5 = new ArrayList();
                    SparseArray sparseArray = new SparseArray();
                    arrayList2.add(Long.valueOf(nh7Var10.getUserConfig().e()));
                    SQLiteCursor queryFinalized = nh7Var10.b.queryFinalized("SELECT id, ord, unread_count, flags, title, color, entities, noanimate FROM dialog_filter WHERE 1", new Object[0]);
                    boolean z2 = false;
                    int i6 = 0;
                    while (queryFinalized.next()) {
                        try {
                            try {
                                ee7 ee7Var = new ee7();
                                ee7Var.a = queryFinalized.intValue(r5);
                                ee7Var.f = queryFinalized.intValue(i2);
                                ee7Var.d = -1;
                                ee7Var.e = -1;
                                ee7Var.g = queryFinalized.intValue(i);
                                ee7Var.b = queryFinalized.stringValue(4);
                                ee7Var.m = queryFinalized.intValue(5);
                                ee7Var.c = new ArrayList();
                                NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(6);
                                if (byteBufferValue != null) {
                                    try {
                                        ee7Var.c = Vector.deserialize(byteBufferValue, new c17((byte) 18), (boolean) r5);
                                        byteBufferValue.reuse();
                                    } catch (Exception e6) {
                                        e = e6;
                                        z = i2;
                                        sQLiteCursor = queryFinalized;
                                        sQLitePreparedStatement = null;
                                        try {
                                            nh7Var10.p(e, z);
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
                                ee7Var.n = queryFinalized.intValue(7) == i2 ? i2 : r5;
                                nh7Var10.I.add(ee7Var);
                                nh7Var10.J.put(ee7Var.a, ee7Var);
                                sparseArray.put(ee7Var.a, ee7Var);
                                if (ee7Var.e < 0) {
                                    i6 = i2;
                                }
                                int i7 = r5;
                                int i8 = r5;
                                while (i7 < 2) {
                                    SQLiteDatabase sQLiteDatabase = nh7Var10.b;
                                    SQLiteCursor queryFinalized2 = i7 == 0 ? sQLiteDatabase.queryFinalized("SELECT peer, pin FROM dialog_filter_pin_v2 WHERE id = " + ee7Var.a, new Object[i8]) : sQLiteDatabase.queryFinalized("SELECT peer FROM dialog_filter_ep WHERE id = " + ee7Var.a, new Object[i8]);
                                    while (queryFinalized2.next()) {
                                        ArrayList arrayList6 = arrayList3;
                                        long longValue = queryFinalized2.longValue(i8);
                                        if (i7 == 0) {
                                            if (!fh3.B(longValue)) {
                                                ee7Var.h.add(Long.valueOf(longValue));
                                            }
                                            int intValue = queryFinalized2.intValue(1);
                                            if (intValue != Integer.MIN_VALUE) {
                                                ee7Var.j.put(longValue, intValue);
                                                if (!arrayList5.contains(Long.valueOf(longValue))) {
                                                    arrayList5.add(Long.valueOf(longValue));
                                                }
                                            }
                                        } else if (!fh3.B(longValue)) {
                                            ee7Var.i.add(Long.valueOf(longValue));
                                        }
                                        if (fh3.y(longValue)) {
                                            long j2 = -longValue;
                                            if (!arrayList6.contains(Long.valueOf(j2))) {
                                                arrayList6.add(Long.valueOf(j2));
                                            }
                                        } else if (!fh3.D(longValue)) {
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
                                if (ee7Var.a == 0) {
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
                                nh7Var10.p(e, z);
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
                        ee7 ee7Var2 = new ee7();
                        ee7Var2.a = 0;
                        ee7Var2.f = 0;
                        ee7Var2.m = -1;
                        ee7Var2.b = "ALL_CHATS";
                        int i10 = 0;
                        while (true) {
                            int size2 = nh7Var10.I.size();
                            ArrayList arrayList9 = nh7Var10.I;
                            if (i10 < size2) {
                                ((ee7) arrayList9.get(i10)).f++;
                                i10++;
                            } else {
                                arrayList9.add(ee7Var2);
                                nh7Var10.J.put(ee7Var2.a, ee7Var2);
                                sparseArray.put(ee7Var2.a, ee7Var2);
                                sQLitePreparedStatement = nh7Var10.b.executeFast("REPLACE INTO dialog_filter VALUES(?, ?, ?, ?, ?, ?, ?, ?)");
                                try {
                                    sQLitePreparedStatement.bindInteger(1, ee7Var2.a);
                                    sQLitePreparedStatement.bindInteger(2, ee7Var2.f);
                                    sQLitePreparedStatement.bindInteger(3, ee7Var2.d);
                                    sQLitePreparedStatement.bindInteger(4, ee7Var2.g);
                                    sQLitePreparedStatement.bindString(5, ee7Var2.b);
                                    sQLitePreparedStatement.bindInteger(6, ee7Var2.m);
                                    Vector vector = new Vector(new c17((byte) 18));
                                    NativeByteBuffer nativeByteBuffer = new NativeByteBuffer(vector.getObjectSize());
                                    vector.serializeToStream(nativeByteBuffer);
                                    sQLitePreparedStatement.bindByteBuffer(7, nativeByteBuffer);
                                    sQLitePreparedStatement.bindInteger(8, ee7Var2.n ? 1 : 0);
                                    sQLitePreparedStatement.stepThis().dispose();
                                    nativeByteBuffer.reuse();
                                } catch (Exception e8) {
                                    e = e8;
                                    sQLiteCursor = null;
                                    z = 1;
                                    nh7Var10.p(e, z);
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
                    Collections.sort(nh7Var10.I, new cb6((byte) 25));
                    if (i6 != 0) {
                        nh7Var10.i(true);
                    }
                    TLRPC.TL_messages_dialogs H0 = !arrayList5.isEmpty() ? nh7Var10.H0(arrayList2, arrayList8, arrayList4, TextUtils.join(",", arrayList5)) : new TLRPC.TL_messages_dialogs();
                    ArrayList arrayList10 = new ArrayList();
                    ArrayList arrayList11 = new ArrayList();
                    ArrayList arrayList12 = new ArrayList();
                    if (!arrayList4.isEmpty()) {
                        nh7Var10.V(TextUtils.join(",", arrayList4), arrayList12, arrayList2);
                    }
                    if (!arrayList2.isEmpty()) {
                        nh7Var10.m0(arrayList2, arrayList10, false);
                    }
                    if (!arrayList8.isEmpty()) {
                        nh7Var10.R(TextUtils.join(",", arrayList8), arrayList11);
                    }
                    ye7 messagesController = nh7Var10.getMessagesController();
                    ArrayList arrayList13 = new ArrayList(nh7Var10.I);
                    messagesController.getClass();
                    Utilities.d.c(new sc7(messagesController, H0, arrayList12, null, 0, arrayList13, arrayList10, arrayList11, null));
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
