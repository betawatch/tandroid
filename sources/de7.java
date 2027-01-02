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

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class de7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ hg7 b;

    public /* synthetic */ de7(hg7 hg7Var, byte b) {
        this.a = b;
        this.b = hg7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:319:0x06df, code lost:
    
        if (r7 != null) goto L329;
     */
    /* JADX WARN: Code restructure failed: missing block: B:387:0x078a, code lost:
    
        if (r3 != null) goto L382;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:295:0x06b1 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:363:0x075c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r13v2 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        boolean z;
        SQLitePreparedStatement sQLitePreparedStatement;
        SQLiteDatabase sQLiteDatabase;
        Thread thread;
        boolean z2;
        boolean z3;
        Thread thread2;
        Throwable th;
        SQLitePreparedStatement sQLitePreparedStatement2;
        SQLitePreparedStatement sQLitePreparedStatement3;
        SQLitePreparedStatement sQLitePreparedStatement4;
        String str;
        SQLiteCursor queryFinalized;
        byte b = 4;
        byte b2 = 3;
        SQLiteCursor sQLiteCursor = null;
        int i = 0;
        ?? r13 = 1;
        switch (this.a) {
            case 0:
                hg7 hg7Var = this.b;
                hg7Var.a0 = null;
                if (hg7Var.b == null || hg7Var.c == null || hg7Var.c0 || !hg7Var.getMessagesController().t3) {
                    return;
                }
                int i2 = 0;
                while (true) {
                    String[][] strArr = hg7.v0;
                    if (i2 >= b) {
                        return;
                    }
                    String str2 = strArr[i2][0];
                    try {
                        if (hg7Var.s0(str2)) {
                            try {
                                hg7Var.Z0(str2);
                            } catch (Exception e) {
                                e = e;
                                z = r13;
                                xc4.g(e, z);
                                return;
                            }
                        } else {
                            if (hg7Var.d0) {
                                return;
                            }
                            if (hg7Var.b0 >= 20) {
                                StringBuilder p = qm8.p("deferred index ", str2, " given up for this launch after ");
                                p.append(hg7Var.b0);
                                p.append(" attempts");
                                xc4.b(p.toString());
                                return;
                            }
                            if (!hg7Var.j()) {
                                hg7Var.K1(60000L);
                                return;
                            }
                            if (hg7Var.c != null && hg7Var.f0 < b2 && (hg7Var.e0 == 0 || SystemClock.elapsedRealtime() - hg7Var.e0 >= 60000)) {
                                long length = hg7Var.c.length();
                                try {
                                    ActivityManager activityManager = (ActivityManager) a.b.getSystemService("activity");
                                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                                    activityManager.getMemoryInfo(memoryInfo);
                                    if (length >= 67108864 && length <= memoryInfo.availMem / 2 && hg7.w0.compareAndSet(false, r13)) {
                                        hg7Var.d0 = r13;
                                        hg7Var.f0 += r13;
                                        Thread thread3 = new Thread(new vd6((Object) hg7Var, (Object) hg7Var.c, length, (byte) 15), "deferredIndexPrewarm_" + hg7Var.currentAccount);
                                        thread3.setPriority(r13);
                                        thread3.start();
                                        return;
                                    }
                                } catch (Throwable th2) {
                                    xc4.g(th2, r13);
                                }
                            }
                            if (!hg7.w0.compareAndSet(false, r13)) {
                                hg7Var.K1(20000L);
                                return;
                            }
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            StringBuilder p2 = qm8.p("deferred index ", str2, " build started, db size ");
                            p2.append(hg7Var.c.length());
                            p2.append(", attempts before = ");
                            b50.q(hg7Var.b0, p2);
                            try {
                                sQLiteDatabase = new SQLiteDatabase(hg7Var.c.getPath());
                                try {
                                    sQLiteDatabase.interrupt();
                                    int tryTransactionState = hg7Var.b.tryTransactionState();
                                    hg7Var.b.setInterruptOnBusy(sQLiteDatabase);
                                    if (tryTransactionState != 0) {
                                        throw new SQLiteException("interrupted: the app's connection is in a transaction (" + tryTransactionState + ")");
                                    }
                                    try {
                                        sQLiteDatabase.executeFast("PRAGMA busy_timeout = 2000").stepThis().dispose();
                                        synchronized (hg7Var.Y) {
                                            try {
                                                hg7Var.Z = sQLiteDatabase;
                                            } finally {
                                            }
                                        }
                                        thread = new Thread(new kd7(hg7Var, sQLiteDatabase, b2), "deferredIndexWatchdog_" + hg7Var.currentAccount);
                                        try {
                                            thread.setPriority(5);
                                            thread.start();
                                            int i3 = 0;
                                            while (true) {
                                                String[] strArr2 = hg7.v0[i2];
                                                if (i3 <= strArr2.length) {
                                                    if (i3 == 0) {
                                                        str = "BEGIN IMMEDIATE";
                                                    } else if (i3 < strArr2.length) {
                                                        str = strArr2[i3];
                                                    } else {
                                                        if (hg7Var.b.tryTransactionState() != 0) {
                                                            throw new SQLiteException("interrupted: the app's connection started a transaction");
                                                        }
                                                        str = "COMMIT";
                                                    }
                                                    sQLitePreparedStatement = sQLiteDatabase.executeFast(str);
                                                    try {
                                                        int step = sQLitePreparedStatement.step();
                                                        sQLitePreparedStatement.dispose();
                                                        if (step < 0) {
                                                            throw new SQLiteException("database is locked");
                                                        }
                                                        i3++;
                                                    } catch (Throwable th3) {
                                                        th = th3;
                                                        try {
                                                            String message = th.getMessage();
                                                            try {
                                                                if (message != null) {
                                                                    try {
                                                                        if (message.contains("interrupt")) {
                                                                            z2 = r13;
                                                                            StringBuilder sb = new StringBuilder();
                                                                            sb.append("deferred index ");
                                                                            sb.append(str2);
                                                                            sb.append(" not built after ");
                                                                            thread2 = thread;
                                                                            sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                                                            sb.append("ms: ");
                                                                            sb.append(message);
                                                                            xc4.b(sb.toString());
                                                                            synchronized (hg7Var.Y) {
                                                                                hg7Var.Z = null;
                                                                            }
                                                                            if (thread2 != null) {
                                                                                thread2.interrupt();
                                                                            }
                                                                            if (sQLitePreparedStatement != null) {
                                                                                sQLitePreparedStatement.dispose();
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
                                                                                                if (message2 != null && message2.contains("no transaction")) {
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
                                                                                    } catch (Throwable th5) {
                                                                                        th = th5;
                                                                                        sQLitePreparedStatement3 = null;
                                                                                    }
                                                                                    sQLitePreparedStatement3.dispose();
                                                                                }
                                                                            }
                                                                            try {
                                                                                hg7Var.b.setInterruptOnBusy(null);
                                                                            } catch (Throwable unused) {
                                                                            }
                                                                            if (sQLiteDatabase != null) {
                                                                                sQLiteDatabase.close();
                                                                            }
                                                                            hg7.w0.set(false);
                                                                            z3 = false;
                                                                            if (!z3) {
                                                                                if (hg7Var.c0) {
                                                                                    return;
                                                                                }
                                                                                int i5 = hg7Var.b0 + (z2 ? 1 : 5);
                                                                                hg7Var.b0 = i5;
                                                                                hg7Var.K1(Math.min(600000L, i5 * 30000));
                                                                                return;
                                                                            }
                                                                            StringBuilder p3 = qm8.p("deferred index ", str2, " built in ");
                                                                            p3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                                                            p3.append("ms, attempts before = ");
                                                                            p3.append(hg7Var.b0);
                                                                            xc4.b(p3.toString());
                                                                            hg7Var.Z0(str2);
                                                                            i2++;
                                                                            b = 4;
                                                                            b2 = 3;
                                                                            r13 = 1;
                                                                        }
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        thread2 = thread;
                                                                        synchronized (hg7Var.Y) {
                                                                            hg7Var.Z = null;
                                                                        }
                                                                        if (thread2 != null) {
                                                                            thread2.interrupt();
                                                                        }
                                                                        if (sQLitePreparedStatement != null) {
                                                                            sQLitePreparedStatement.dispose();
                                                                        }
                                                                        if (sQLiteDatabase != null) {
                                                                            for (int i6 = 0; i6 < 20; i6++) {
                                                                                try {
                                                                                    sQLitePreparedStatement2 = sQLiteDatabase.executeFast("ROLLBACK");
                                                                                    try {
                                                                                        sQLitePreparedStatement2.step();
                                                                                    } catch (Throwable th7) {
                                                                                        th = th7;
                                                                                        try {
                                                                                            String message3 = th.getMessage();
                                                                                            if (message3 != null && message3.contains("no transaction")) {
                                                                                                break;
                                                                                            } else {
                                                                                                if (sQLitePreparedStatement2 != null) {
                                                                                                    sQLitePreparedStatement2.dispose();
                                                                                                }
                                                                                            }
                                                                                        } finally {
                                                                                            if (sQLitePreparedStatement2 != null) {
                                                                                                sQLitePreparedStatement2.dispose();
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                } catch (Throwable th8) {
                                                                                    th = th8;
                                                                                    sQLitePreparedStatement2 = null;
                                                                                }
                                                                                sQLitePreparedStatement2.dispose();
                                                                            }
                                                                        }
                                                                        try {
                                                                            hg7Var.b.setInterruptOnBusy(null);
                                                                        } catch (Throwable unused2) {
                                                                        }
                                                                        if (sQLiteDatabase != null) {
                                                                            sQLiteDatabase.close();
                                                                        }
                                                                        hg7.w0.set(false);
                                                                        throw th;
                                                                    }
                                                                }
                                                                sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                                                sb.append("ms: ");
                                                                sb.append(message);
                                                                xc4.b(sb.toString());
                                                                synchronized (hg7Var.Y) {
                                                                }
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                                th = th;
                                                                synchronized (hg7Var.Y) {
                                                                }
                                                            }
                                                            z2 = false;
                                                            StringBuilder sb2 = new StringBuilder();
                                                            sb2.append("deferred index ");
                                                            sb2.append(str2);
                                                            sb2.append(" not built after ");
                                                            thread2 = thread;
                                                        } catch (Throwable th10) {
                                                            th = th10;
                                                            thread2 = thread;
                                                        }
                                                    }
                                                } else {
                                                    z3 = hg7Var.s0(str2);
                                                    synchronized (hg7Var.Y) {
                                                        hg7Var.Z = null;
                                                    }
                                                    thread.interrupt();
                                                    if (!z3) {
                                                        for (int i7 = 0; i7 < 20; i7++) {
                                                            try {
                                                                sQLitePreparedStatement4 = sQLiteDatabase.executeFast("ROLLBACK");
                                                                try {
                                                                    sQLitePreparedStatement4.step();
                                                                } catch (Throwable th11) {
                                                                    th = th11;
                                                                    try {
                                                                        String message4 = th.getMessage();
                                                                        if (message4 != null && message4.contains("no transaction")) {
                                                                            break;
                                                                        } else {
                                                                            if (sQLitePreparedStatement2 != null) {
                                                                                sQLitePreparedStatement2.dispose();
                                                                            }
                                                                        }
                                                                    } finally {
                                                                        if (sQLitePreparedStatement2 != null) {
                                                                            sQLitePreparedStatement2.dispose();
                                                                        }
                                                                    }
                                                                }
                                                            } catch (Throwable th12) {
                                                                th = th12;
                                                                sQLitePreparedStatement4 = null;
                                                            }
                                                        }
                                                    }
                                                    try {
                                                        hg7Var.b.setInterruptOnBusy(null);
                                                    } catch (Throwable unused3) {
                                                    }
                                                    sQLiteDatabase.close();
                                                    hg7.w0.set(false);
                                                    z2 = false;
                                                }
                                            }
                                        } catch (Throwable th13) {
                                            th = th13;
                                            sQLitePreparedStatement = null;
                                        }
                                    } catch (Throwable th14) {
                                        th = th14;
                                        sQLitePreparedStatement = null;
                                        thread = null;
                                    }
                                } catch (Throwable th15) {
                                    hg7Var.c0 = r13;
                                    throw th15;
                                }
                            } catch (Throwable th16) {
                                th = th16;
                                sQLitePreparedStatement = null;
                                sQLiteDatabase = null;
                                thread = null;
                            }
                        }
                        i2++;
                        b = 4;
                        b2 = 3;
                        r13 = 1;
                    } catch (Exception e2) {
                        e = e2;
                        z = true;
                    }
                }
                break;
            case 1:
                hg7 hg7Var2 = this.b;
                if (hg7Var2.U) {
                    return;
                }
                hg7Var2.U = true;
                jq7.f(hg7Var2.currentAccount).k(jq7.b5, Boolean.TRUE);
                pm.i3(new de7(hg7Var2, b), 15000L);
                return;
            case 2:
                hg7 hg7Var3 = this.b;
                try {
                    xj6 xj6Var = new xj6();
                    Map<String, ?> all = rd7.w1(hg7Var3.currentAccount).c4.getAll();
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
                                    xj6Var.k(Long.parseLong(replace), Long.valueOf(j));
                                } catch (Exception e3) {
                                    e3.printStackTrace();
                                }
                            }
                        }
                    }
                    try {
                        hg7Var3.b.beginTransaction();
                        SQLitePreparedStatement executeFast = hg7Var3.b.executeFast("REPLACE INTO dialog_settings VALUES(?, ?)");
                        while (i < xj6Var.m()) {
                            executeFast.requery();
                            executeFast.bindLong(1, xj6Var.j(i));
                            executeFast.bindLong(2, ((Long) xj6Var.n(i)).longValue());
                            executeFast.step();
                            i++;
                        }
                        executeFast.dispose();
                        hg7Var3.b.commitTransaction();
                        return;
                    } catch (Exception e4) {
                        hg7Var3.p(e4, true);
                        return;
                    }
                } catch (Throwable th17) {
                    hg7Var3.p(th17, true);
                    return;
                }
            case 3:
                hg7 hg7Var4 = this.b;
                try {
                    hg7Var4.b.executeFast("DELETE FROM widget_heights").stepThis().dispose();
                } catch (Exception e5) {
                    hg7Var4.p(e5, true);
                }
                int i8 = hg7Var4.currentAccount;
                ConcurrentHashMap concurrentHashMap = l9g.a;
                pm.h3(new hx0(i8, (byte) 18));
                return;
            case 4:
                hg7 hg7Var5 = this.b;
                hg7Var5.U = false;
                jq7.f(hg7Var5.currentAccount).k(jq7.b5, Boolean.FALSE);
                return;
            case 5:
                hg7 hg7Var6 = this.b;
                if (hg7Var6.U) {
                    hg7Var6.U = false;
                    jq7.f(hg7Var6.currentAccount).k(jq7.b5, Boolean.FALSE);
                    return;
                }
                return;
            case 6:
                jq7.f(this.b.currentAccount).k(jq7.j5, new Object[0]);
                return;
            case 7:
                hg7 hg7Var7 = this.b;
                hg7Var7.U = true;
                jq7.f(hg7Var7.currentAccount).k(jq7.b5, Boolean.TRUE);
                return;
            case 8:
                hg7 hg7Var8 = this.b;
                hg7Var8.U = false;
                jq7.f(hg7Var8.currentAccount).k(jq7.b5, Boolean.FALSE);
                return;
            case 9:
                try {
                    this.b.b.executeFast("DELETE FROM fact_checks WHERE expires > " + System.currentTimeMillis()).stepThis().dispose();
                    return;
                } catch (Exception e6) {
                    xc4.g(e6, true);
                    return;
                }
            case 10:
                hg7 hg7Var9 = this.b;
                ArrayList arrayList = hg7Var9.getMessagesController().L0;
                int size = arrayList.size();
                while (i < size) {
                    ((xc7) arrayList.get(i)).d = ((xc7) arrayList.get(i)).e;
                    i++;
                }
                hg7Var9.O = hg7Var9.Q;
                hg7Var9.P = hg7Var9.R;
                return;
            case 11:
                this.b.getMessagesController().Z0();
                return;
            case 12:
                hg7 hg7Var10 = this.b;
                for (int i9 = 0; i9 < 2; i9++) {
                    hg7Var10.getUserConfig().w(i9, 0, 0, 0L, 0L, 0L, 0L);
                    hg7Var10.getUserConfig().y(i9, 0);
                }
                yhf userConfig = hg7Var10.getUserConfig();
                userConfig.j().edit().remove("filtersLoaded").apply();
                userConfig.T = false;
                yhf userConfig2 = hg7Var10.getUserConfig();
                SharedPreferences.Editor edit = userConfig2.j().edit();
                for (String str3 : userConfig2.j().getAll().keySet()) {
                    if (str3.startsWith("2pinnedDialogsLoaded")) {
                        edit.remove(str3);
                    }
                }
                edit.apply();
                hg7Var10.getNotificationCenter().k(jq7.U4, new Object[0]);
                hg7Var10.getMediaDataController().I0(false, true, null);
                hg7Var10.getNotificationCenter().k(jq7.C5, new Object[0]);
                hg7Var10.getMessagesController().S1().p();
                return;
            case 13:
                this.b.b1(1);
                return;
            case 14:
                this.b.z1(true);
                return;
            case 15:
                hg7 hg7Var11 = this.b;
                try {
                    hg7Var11.b.executeFast("DELETE FROM sent_files_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e7) {
                    hg7Var11.p(e7, true);
                    return;
                }
            case 16:
                this.b.getNotificationCenter().k(jq7.H1, new Object[0]);
                return;
            case 17:
                hg7 hg7Var12 = this.b;
                try {
                    hg7Var12.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
                    return;
                } catch (Exception e8) {
                    hg7Var12.p(e8, true);
                    return;
                }
            case 18:
                hg7 hg7Var13 = this.b;
                try {
                    hg7Var13.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
                    return;
                } catch (Exception e9) {
                    hg7Var13.p(e9, true);
                    return;
                }
            case 19:
                hg7 hg7Var14 = this.b;
                hg7Var14.q(true);
                hg7Var14.t();
                hg7Var14.b1(1);
                pm.h3(new de7(hg7Var14, (byte) 25));
                return;
            case 20:
                hg7 hg7Var15 = this.b;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int i10 = 1;
                try {
                    try {
                        queryFinalized = hg7Var15.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
                    } catch (Throwable th18) {
                        th = th18;
                    }
                } catch (Exception e10) {
                    e = e10;
                }
                try {
                    ArrayList arrayList4 = new ArrayList();
                    while (queryFinalized.next()) {
                        long intValue = queryFinalized.intValue(0);
                        ppb ppbVar = new ppb();
                        ppbVar.user_id = intValue;
                        ppbVar.mutual = queryFinalized.intValue(1) == 1;
                        arrayList2.add(ppbVar);
                        arrayList4.add(Long.valueOf(ppbVar.user_id));
                    }
                    queryFinalized.dispose();
                    if (!arrayList4.isEmpty()) {
                        hg7Var15.o0(arrayList4, arrayList3, false);
                    }
                } catch (Exception e11) {
                    e = e11;
                    sQLiteCursor = queryFinalized;
                    arrayList2.clear();
                    arrayList3.clear();
                    hg7Var15.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    wu2 contactsController = hg7Var15.getContactsController();
                    contactsController.getClass();
                    pm.h3(new lu2(contactsController, arrayList3, i10, arrayList2, (byte) 0));
                    return;
                } catch (Throwable th19) {
                    th = th19;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th;
                }
                wu2 contactsController2 = hg7Var15.getContactsController();
                contactsController2.getClass();
                pm.h3(new lu2(contactsController2, arrayList3, i10, arrayList2, (byte) 0));
                return;
            case 21:
                hg7 hg7Var16 = this.b;
                if (hg7Var16.a0 != null || hg7Var16.d0) {
                    return;
                }
                hg7Var16.b0 = 0;
                hg7Var16.K1(15000L);
                return;
            case 22:
                hg7 hg7Var17 = this.b;
                ArrayList arrayList5 = hg7Var17.getMessagesController().L0;
                int size2 = arrayList5.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    ((xc7) arrayList5.get(i11)).d = ((xc7) arrayList5.get(i11)).e;
                }
                hg7Var17.O = hg7Var17.Q;
                hg7Var17.P = hg7Var17.R;
                jq7 notificationCenter = hg7Var17.getNotificationCenter();
                int i12 = rd7.A5;
                notificationCenter.k(2, 256);
                return;
            case 23:
                this.b.D0();
                return;
            case 24:
                this.b.getMessagesController().J1().a();
                return;
            case 25:
                hg7 hg7Var18 = this.b;
                hg7Var18.getNotificationCenter().k(jq7.C5, new Object[0]);
                hg7Var18.getNotificationCenter().k(jq7.U4, new Object[0]);
                hg7Var18.getMessagesController().J1().a();
                return;
            case 26:
                this.b.H0();
                return;
            case 27:
                this.b.G0();
                return;
            case 28:
                this.b.getNotificationCenter().k(jq7.C5, new Object[0]);
                return;
            default:
                hg7 hg7Var19 = this.b;
                ArrayList arrayList6 = hg7Var19.getMessagesController().L0;
                int size3 = arrayList6.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    ((xc7) arrayList6.get(i13)).d = ((xc7) arrayList6.get(i13)).e;
                }
                hg7Var19.O = hg7Var19.Q;
                hg7Var19.P = hg7Var19.R;
                jq7 notificationCenter2 = hg7Var19.getNotificationCenter();
                int i14 = rd7.A5;
                notificationCenter2.k(2, 256);
                return;
        }
    }
}
