// default package

import android.app.ActivityManager;
import android.content.SharedPreferences;
import android.os.SystemClock;
import j$.util.concurrent.ConcurrentHashMap;
import java.util.ArrayList;
import java.util.Map;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.SQLite.SQLiteException;
import org.telegram.SQLite.SQLitePreparedStatement;
import org.telegram.messenger.a;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class oq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ qs7 b;

    public /* synthetic */ oq7(qs7 qs7Var, byte b) {
        this.a = b;
        this.b = qs7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:319:0x06e0, code lost:
    
        if (r11 != null) goto L328;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x0788, code lost:
    
        if (r4 != null) goto L378;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:295:0x06b2 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r0v101, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r0v19, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r0v75, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r0v97, types: [java.util.concurrent.atomic.AtomicBoolean] */
    /* JADX WARN: Type inference failed for: r10v15 */
    /* JADX WARN: Type inference failed for: r10v16 */
    /* JADX WARN: Type inference failed for: r10v17 */
    /* JADX WARN: Type inference failed for: r10v3, types: [java.lang.Thread] */
    /* JADX WARN: Type inference failed for: r11v0 */
    /* JADX WARN: Type inference failed for: r11v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r11v2 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, byte] */
    /* JADX WARN: Type inference failed for: r12v2 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        SQLiteDatabase sQLiteDatabase;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLitePreparedStatement sQLitePreparedStatement2;
        boolean z2;
        boolean z3;
        ?? r10;
        SQLitePreparedStatement sQLitePreparedStatement3;
        SQLitePreparedStatement sQLitePreparedStatement4;
        SQLitePreparedStatement sQLitePreparedStatement5;
        String str;
        long intValue;
        SQLiteCursor queryFinalized;
        byte b = 3;
        SQLiteCursor sQLiteCursor = null;
        ?? r11 = 1;
        ?? r12 = 0;
        switch (this.a) {
            case 0:
                qs7 qs7Var = this.b;
                qs7Var.a0 = null;
                if (qs7Var.b == null || qs7Var.c == null || qs7Var.c0 || !qs7Var.getMessagesController().t3) {
                    return;
                }
                int i = 0;
                while (true) {
                    String[][] strArr = qs7.v0;
                    if (i >= 4) {
                        return;
                    }
                    String str2 = strArr[i][r12];
                    try {
                        if (qs7Var.q0(str2)) {
                            try {
                                qs7Var.X0(str2);
                            } catch (Exception e) {
                                e = e;
                                z = r11;
                                rk4.g(e, z);
                                return;
                            }
                        } else {
                            if (qs7Var.d0) {
                                return;
                            }
                            if (qs7Var.b0 >= 20) {
                                StringBuilder p = k09.p("deferred index ", str2, " given up for this launch after ");
                                p.append(qs7Var.b0);
                                p.append(" attempts");
                                rk4.b(p.toString());
                                return;
                            }
                            if (!qs7Var.j()) {
                                qs7Var.I1(60000L);
                                return;
                            }
                            if (qs7Var.c != null && qs7Var.f0 < b && (qs7Var.e0 == 0 || SystemClock.elapsedRealtime() - qs7Var.e0 >= 60000)) {
                                long length = qs7Var.c.length();
                                try {
                                    ActivityManager activityManager = (ActivityManager) a.b.getSystemService("activity");
                                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                                    activityManager.getMemoryInfo(memoryInfo);
                                    if (length >= 67108864 && length <= memoryInfo.availMem / 2 && qs7.w0.compareAndSet(r12, r11)) {
                                        qs7Var.d0 = r11;
                                        qs7Var.f0 += r11;
                                        ?? thread = new Thread(new dp6((Object) qs7Var, (Object) qs7Var.c, length, (byte) 16), "deferredIndexPrewarm_" + qs7Var.currentAccount);
                                        thread.setPriority(r11);
                                        thread.start();
                                        return;
                                    }
                                } catch (Throwable th) {
                                    rk4.g(th, r11);
                                }
                            }
                            if (!qs7.w0.compareAndSet(r12, r11)) {
                                qs7Var.I1(20000L);
                                return;
                            }
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            StringBuilder p2 = k09.p("deferred index ", str2, " build started, db size ");
                            p2.append(qs7Var.c.length());
                            p2.append(", attempts before = ");
                            y50.q(qs7Var.b0, p2);
                            try {
                                sQLiteDatabase = new SQLiteDatabase(qs7Var.c.getPath());
                                try {
                                    sQLiteDatabase.interrupt();
                                    int tryTransactionState = qs7Var.b.tryTransactionState();
                                    qs7Var.b.setInterruptOnBusy(sQLiteDatabase);
                                    if (tryTransactionState != 0) {
                                        throw new SQLiteException("interrupted: the app's connection is in a transaction (" + tryTransactionState + ")");
                                    }
                                    try {
                                        sQLiteDatabase.executeFast("PRAGMA busy_timeout = 2000").stepThis().dispose();
                                        synchronized (qs7Var.Y) {
                                            try {
                                                qs7Var.Z = sQLiteDatabase;
                                            } finally {
                                            }
                                        }
                                        Thread thread2 = new Thread(new wq7(qs7Var, sQLiteDatabase, r12), "deferredIndexWatchdog_" + qs7Var.currentAccount);
                                        try {
                                            thread2.setPriority(5);
                                            thread2.start();
                                            int i2 = r12;
                                            while (true) {
                                                String[] strArr2 = qs7.v0[i];
                                                if (i2 <= strArr2.length) {
                                                    if (i2 == 0) {
                                                        str = "BEGIN IMMEDIATE";
                                                    } else if (i2 < strArr2.length) {
                                                        str = strArr2[i2];
                                                    } else {
                                                        if (qs7Var.b.tryTransactionState() != 0) {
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
                                                        i2++;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        try {
                                                            String message = th.getMessage();
                                                            boolean z4 = (message == null && message.contains("interrupt")) ? r11 : r12;
                                                            rk4.b("deferred index " + str2 + " not built after " + (SystemClock.elapsedRealtime() - elapsedRealtime) + "ms: " + message);
                                                            synchronized (qs7Var.Y) {
                                                                qs7Var.Z = null;
                                                            }
                                                            if (r10 != 0) {
                                                                r10.interrupt();
                                                            }
                                                            if (sQLitePreparedStatement2 != null) {
                                                                sQLitePreparedStatement2.dispose();
                                                            }
                                                            if (sQLiteDatabase != null) {
                                                                for (int i3 = 0; i3 < 20; i3++) {
                                                                    try {
                                                                        sQLitePreparedStatement4 = sQLiteDatabase.executeFast("ROLLBACK");
                                                                        try {
                                                                            sQLitePreparedStatement4.step();
                                                                        } catch (Throwable th3) {
                                                                            th = th3;
                                                                            try {
                                                                                String message2 = th.getMessage();
                                                                                if (message2 != null && message2.contains("no transaction")) {
                                                                                    break;
                                                                                } else {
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
                                                                    } catch (Throwable th4) {
                                                                        th = th4;
                                                                        sQLitePreparedStatement4 = null;
                                                                    }
                                                                    sQLitePreparedStatement4.dispose();
                                                                }
                                                            }
                                                            try {
                                                                qs7Var.b.setInterruptOnBusy(null);
                                                            } catch (Throwable unused) {
                                                            }
                                                            if (sQLiteDatabase != null) {
                                                                sQLiteDatabase.close();
                                                            }
                                                            qs7.w0.set(false);
                                                            z2 = false;
                                                            z3 = z4;
                                                            if (!z2) {
                                                                if (qs7Var.c0) {
                                                                    return;
                                                                }
                                                                int i4 = qs7Var.b0 + (z3 ? 1 : 5);
                                                                qs7Var.b0 = i4;
                                                                qs7Var.I1(Math.min(600000L, i4 * 30000));
                                                                return;
                                                            }
                                                            StringBuilder p3 = k09.p("deferred index ", str2, " built in ");
                                                            p3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                                            p3.append("ms, attempts before = ");
                                                            p3.append(qs7Var.b0);
                                                            rk4.b(p3.toString());
                                                            qs7Var.X0(str2);
                                                            i++;
                                                            b = 3;
                                                            r11 = 1;
                                                            r12 = 0;
                                                        } catch (Throwable th5) {
                                                            synchronized (qs7Var.Y) {
                                                                qs7Var.Z = null;
                                                                if (r10 != 0) {
                                                                    r10.interrupt();
                                                                }
                                                                if (sQLitePreparedStatement2 != null) {
                                                                    sQLitePreparedStatement2.dispose();
                                                                }
                                                                if (sQLiteDatabase != null) {
                                                                    for (int i5 = 0; i5 < 20; i5++) {
                                                                        try {
                                                                            sQLitePreparedStatement3 = sQLiteDatabase.executeFast("ROLLBACK");
                                                                            try {
                                                                                sQLitePreparedStatement3.step();
                                                                            } catch (Throwable th6) {
                                                                                th = th6;
                                                                                try {
                                                                                    String message3 = th.getMessage();
                                                                                    if (message3 != null && message3.contains("no transaction")) {
                                                                                        break;
                                                                                    } else {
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
                                                                        } catch (Throwable th7) {
                                                                            th = th7;
                                                                            sQLitePreparedStatement3 = null;
                                                                        }
                                                                        sQLitePreparedStatement3.dispose();
                                                                    }
                                                                }
                                                                try {
                                                                    qs7Var.b.setInterruptOnBusy(null);
                                                                } catch (Throwable unused2) {
                                                                }
                                                                if (sQLiteDatabase != null) {
                                                                    sQLiteDatabase.close();
                                                                }
                                                                qs7.w0.set(false);
                                                                throw th5;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    z2 = qs7Var.q0(str2);
                                                    synchronized (qs7Var.Y) {
                                                        qs7Var.Z = null;
                                                    }
                                                    thread2.interrupt();
                                                    if (!z2) {
                                                        for (int i6 = r12; i6 < 20; i6++) {
                                                            try {
                                                                sQLitePreparedStatement5 = sQLiteDatabase.executeFast("ROLLBACK");
                                                                try {
                                                                    sQLitePreparedStatement5.step();
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                    try {
                                                                        String message4 = th.getMessage();
                                                                        if (message4 != null && message4.contains("no transaction")) {
                                                                            break;
                                                                        } else {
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
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                                sQLitePreparedStatement5 = null;
                                                            }
                                                        }
                                                    }
                                                    try {
                                                        qs7Var.b.setInterruptOnBusy(null);
                                                    } catch (Throwable unused3) {
                                                    }
                                                    sQLiteDatabase.close();
                                                    qs7.w0.set(r12);
                                                    z3 = r12;
                                                }
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            sQLitePreparedStatement2 = null;
                                            r10 = thread2;
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                        sQLitePreparedStatement = null;
                                        sQLitePreparedStatement2 = sQLitePreparedStatement;
                                        r10 = sQLitePreparedStatement;
                                        String message5 = th.getMessage();
                                        if (message5 == null) {
                                        }
                                        rk4.b("deferred index " + str2 + " not built after " + (SystemClock.elapsedRealtime() - elapsedRealtime) + "ms: " + message5);
                                        synchronized (qs7Var.Y) {
                                        }
                                    }
                                } catch (Throwable th12) {
                                    qs7Var.c0 = r11;
                                    throw th12;
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                sQLiteDatabase = null;
                                sQLitePreparedStatement = null;
                            }
                        }
                        i++;
                        b = 3;
                        r11 = 1;
                        r12 = 0;
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                    }
                }
                break;
            case 1:
                qs7 qs7Var2 = this.b;
                if (qs7Var2.U) {
                    return;
                }
                qs7Var2.U = true;
                v28.f(qs7Var2.currentAccount).k(v28.b5, Boolean.TRUE);
                cn.h3(new oq7(qs7Var2, b), 15000L);
                return;
            case 2:
                qs7 qs7Var3 = this.b;
                try {
                    jv6 jv6Var = new jv6();
                    Map<String, ?> all = cq7.w1(qs7Var3.currentAccount).c4.getAll();
                    for (Map.Entry<String, ?> entry : all.entrySet()) {
                        String key = entry.getKey();
                        if (key.startsWith("notify2_")) {
                            Integer num = (Integer) entry.getValue();
                            if (num.intValue() == 2 || num.intValue() == 3) {
                                String replace = key.replace("notify2_", "");
                                if (num.intValue() == 2) {
                                    intValue = 1;
                                } else {
                                    intValue = ((Integer) all.get("notifyuntil_" + replace)) != null ? (r0.intValue() << 32) | 1 : 1L;
                                }
                                try {
                                    jv6Var.k(Long.parseLong(replace), Long.valueOf(intValue));
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                            }
                        }
                    }
                    try {
                        qs7Var3.b.beginTransaction();
                        SQLitePreparedStatement executeFast = qs7Var3.b.executeFast("REPLACE INTO dialog_settings VALUES(?, ?)");
                        for (int i7 = 0; i7 < jv6Var.m(); i7++) {
                            executeFast.requery();
                            executeFast.bindLong(1, jv6Var.j(i7));
                            executeFast.bindLong(2, ((Long) jv6Var.n(i7)).longValue());
                            executeFast.step();
                        }
                        executeFast.dispose();
                        qs7Var3.b.commitTransaction();
                        return;
                    } catch (Exception e4) {
                        qs7Var3.p(e4, true);
                        return;
                    }
                } catch (Throwable th14) {
                    qs7Var3.p(th14, true);
                    return;
                }
            case 3:
                qs7 qs7Var4 = this.b;
                qs7Var4.U = false;
                v28.f(qs7Var4.currentAccount).k(v28.b5, Boolean.FALSE);
                return;
            case 4:
                qs7 qs7Var5 = this.b;
                try {
                    qs7Var5.b.executeFast("DELETE FROM widget_heights").stepThis().dispose();
                } catch (Exception e5) {
                    qs7Var5.p(e5, true);
                }
                int i8 = qs7Var5.currentAccount;
                ConcurrentHashMap concurrentHashMap = gnd.a;
                cn.g3(new az0(i8, (byte) 18));
                return;
            case 5:
                qs7 qs7Var6 = this.b;
                if (qs7Var6.U) {
                    qs7Var6.U = false;
                    v28.f(qs7Var6.currentAccount).k(v28.b5, Boolean.FALSE);
                    return;
                }
                return;
            case 6:
                v28.f(this.b.currentAccount).k(v28.j5, new Object[0]);
                return;
            case 7:
                qs7 qs7Var7 = this.b;
                qs7Var7.U = true;
                v28.f(qs7Var7.currentAccount).k(v28.b5, Boolean.TRUE);
                return;
            case 8:
                qs7 qs7Var8 = this.b;
                qs7Var8.U = false;
                v28.f(qs7Var8.currentAccount).k(v28.b5, Boolean.FALSE);
                return;
            case 9:
                try {
                    this.b.b.executeFast("DELETE FROM fact_checks WHERE expires > " + System.currentTimeMillis()).stepThis().dispose();
                    return;
                } catch (Exception e6) {
                    rk4.g(e6, true);
                    return;
                }
            case 10:
                qs7 qs7Var9 = this.b;
                ArrayList arrayList = qs7Var9.getMessagesController().L0;
                int size = arrayList.size();
                for (int i9 = 0; i9 < size; i9++) {
                    ((ip7) arrayList.get(i9)).d = ((ip7) arrayList.get(i9)).e;
                }
                qs7Var9.O = qs7Var9.Q;
                qs7Var9.P = qs7Var9.R;
                return;
            case 11:
                this.b.getMessagesController().Z0();
                return;
            case 12:
                qs7 qs7Var10 = this.b;
                for (int i10 = 0; i10 < 2; i10++) {
                    qs7Var10.getUserConfig().w(i10, 0, 0, 0L, 0L, 0L, 0L);
                    qs7Var10.getUserConfig().y(i10, 0);
                }
                yuc userConfig = qs7Var10.getUserConfig();
                userConfig.j().edit().remove("filtersLoaded").apply();
                userConfig.T = false;
                yuc userConfig2 = qs7Var10.getUserConfig();
                SharedPreferences.Editor edit = userConfig2.j().edit();
                for (String str3 : userConfig2.j().getAll().keySet()) {
                    if (str3.startsWith("2pinnedDialogsLoaded")) {
                        edit.remove(str3);
                    }
                }
                edit.apply();
                qs7Var10.getNotificationCenter().k(v28.U4, new Object[0]);
                qs7Var10.getMediaDataController().I0(false, true, null);
                qs7Var10.getNotificationCenter().k(v28.C5, new Object[0]);
                qs7Var10.getMessagesController().S1().p();
                return;
            case 13:
                this.b.Z0(1);
                return;
            case 14:
                this.b.x1(true);
                return;
            case 15:
                qs7 qs7Var11 = this.b;
                try {
                    qs7Var11.b.executeFast("DELETE FROM sent_files_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e7) {
                    qs7Var11.p(e7, true);
                    return;
                }
            case 16:
                this.b.getNotificationCenter().k(v28.H1, new Object[0]);
                return;
            case 17:
                qs7 qs7Var12 = this.b;
                try {
                    qs7Var12.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
                    return;
                } catch (Exception e8) {
                    qs7Var12.p(e8, true);
                    return;
                }
            case 18:
                qs7 qs7Var13 = this.b;
                try {
                    qs7Var13.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
                    return;
                } catch (Exception e9) {
                    qs7Var13.p(e9, true);
                    return;
                }
            case 19:
                qs7 qs7Var14 = this.b;
                qs7Var14.q(true);
                qs7Var14.t();
                qs7Var14.Z0(1);
                cn.g3(new oq7(qs7Var14, (byte) 25));
                return;
            case 20:
                qs7 qs7Var15 = this.b;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int i11 = 1;
                try {
                    try {
                        queryFinalized = qs7Var15.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
                    } catch (Throwable th15) {
                        th = th15;
                    }
                } catch (Exception e10) {
                    e = e10;
                }
                try {
                    ArrayList arrayList4 = new ArrayList();
                    while (queryFinalized.next()) {
                        long intValue2 = queryFinalized.intValue(0);
                        TLRPC.TL_contact tL_contact = new TLRPC.TL_contact();
                        tL_contact.user_id = intValue2;
                        tL_contact.mutual = queryFinalized.intValue(1) == 1;
                        arrayList2.add(tL_contact);
                        arrayList4.add(Long.valueOf(tL_contact.user_id));
                    }
                    queryFinalized.dispose();
                    if (!arrayList4.isEmpty()) {
                        qs7Var15.m0(arrayList4, arrayList3, false);
                    }
                } catch (Exception e11) {
                    e = e11;
                    sQLiteCursor = queryFinalized;
                    arrayList2.clear();
                    arrayList3.clear();
                    qs7Var15.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    h03 contactsController = qs7Var15.getContactsController();
                    contactsController.getClass();
                    cn.g3(new xz2(contactsController, arrayList3, i11, arrayList2, (byte) 0));
                    return;
                } catch (Throwable th16) {
                    th = th16;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th;
                }
                h03 contactsController2 = qs7Var15.getContactsController();
                contactsController2.getClass();
                cn.g3(new xz2(contactsController2, arrayList3, i11, arrayList2, (byte) 0));
                return;
            case 21:
                qs7 qs7Var16 = this.b;
                if (qs7Var16.a0 != null || qs7Var16.d0) {
                    return;
                }
                qs7Var16.b0 = 0;
                qs7Var16.I1(15000L);
                return;
            case 22:
                qs7 qs7Var17 = this.b;
                ArrayList arrayList5 = qs7Var17.getMessagesController().L0;
                int size2 = arrayList5.size();
                for (int i12 = 0; i12 < size2; i12++) {
                    ((ip7) arrayList5.get(i12)).d = ((ip7) arrayList5.get(i12)).e;
                }
                qs7Var17.O = qs7Var17.Q;
                qs7Var17.P = qs7Var17.R;
                v28 notificationCenter = qs7Var17.getNotificationCenter();
                int i13 = cq7.A5;
                notificationCenter.k(2, 256);
                return;
            case 23:
                this.b.B0();
                return;
            case 24:
                this.b.getMessagesController().J1().a();
                return;
            case 25:
                qs7 qs7Var18 = this.b;
                qs7Var18.getNotificationCenter().k(v28.C5, new Object[0]);
                qs7Var18.getNotificationCenter().k(v28.U4, new Object[0]);
                qs7Var18.getMessagesController().J1().a();
                return;
            case 26:
                this.b.F0();
                return;
            case 27:
                this.b.E0();
                return;
            case 28:
                this.b.getNotificationCenter().k(v28.C5, new Object[0]);
                return;
            default:
                qs7 qs7Var19 = this.b;
                ArrayList arrayList6 = qs7Var19.getMessagesController().L0;
                int size3 = arrayList6.size();
                for (int i14 = 0; i14 < size3; i14++) {
                    ((ip7) arrayList6.get(i14)).d = ((ip7) arrayList6.get(i14)).e;
                }
                qs7Var19.O = qs7Var19.Q;
                qs7Var19.P = qs7Var19.R;
                v28 notificationCenter2 = qs7Var19.getNotificationCenter();
                int i15 = cq7.A5;
                notificationCenter2.k(2, 256);
                return;
        }
    }
}
