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

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class rk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ cn7 b;

    public /* synthetic */ rk7(cn7 cn7Var, byte b) {
        this.a = b;
        this.b = cn7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:311:0x06ba, code lost:
    
        if (r7 != null) goto L322;
     */
    /* JADX WARN: Code restructure failed: missing block: B:379:0x0765, code lost:
    
        if (r3 != null) goto L375;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:287:0x068c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:355:0x0737 A[EXC_TOP_SPLITTER, SYNTHETIC] */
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
                cn7 cn7Var = this.b;
                try {
                    cn7Var.b.executeFast("DELETE FROM widget_heights").stepThis().dispose();
                } catch (Exception e) {
                    cn7Var.p(e, true);
                }
                int i2 = cn7Var.currentAccount;
                ConcurrentHashMap concurrentHashMap = z1g.a;
                nm.h3(new wx0(i2, (byte) 18));
                return;
            case 1:
                cn7 cn7Var2 = this.b;
                cn7Var2.a0 = null;
                if (cn7Var2.b == null || cn7Var2.c == null || cn7Var2.c0 || !cn7Var2.getMessagesController().t3) {
                    return;
                }
                int i3 = 0;
                while (true) {
                    String[][] strArr = cn7.v0;
                    if (i3 >= b) {
                        return;
                    }
                    String str2 = strArr[i3][0];
                    try {
                        if (cn7Var2.s0(str2)) {
                            try {
                                cn7Var2.Z0(str2);
                            } catch (Exception e2) {
                                e = e2;
                                z = r13;
                                ug4.g(e, z);
                                return;
                            }
                        } else {
                            if (cn7Var2.d0) {
                                return;
                            }
                            if (cn7Var2.b0 >= 20) {
                                StringBuilder p = nu8.p("deferred index ", str2, " given up for this launch after ");
                                p.append(cn7Var2.b0);
                                p.append(" attempts");
                                ug4.b(p.toString());
                                return;
                            }
                            if (!cn7Var2.j()) {
                                cn7Var2.K1(60000L);
                                return;
                            }
                            if (cn7Var2.c != null && cn7Var2.f0 < b2 && (cn7Var2.e0 == 0 || SystemClock.elapsedRealtime() - cn7Var2.e0 >= 60000)) {
                                long length = cn7Var2.c.length();
                                try {
                                    ActivityManager activityManager = (ActivityManager) a.b.getSystemService("activity");
                                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                                    activityManager.getMemoryInfo(memoryInfo);
                                    if (length >= 67108864 && length <= memoryInfo.availMem / 2 && cn7.w0.compareAndSet(false, r13)) {
                                        cn7Var2.d0 = r13;
                                        cn7Var2.f0 += r13;
                                        Thread thread3 = new Thread(new oj6((Object) cn7Var2, (Object) cn7Var2.c, length, (byte) 16), "deferredIndexPrewarm_" + cn7Var2.currentAccount);
                                        thread3.setPriority(r13);
                                        thread3.start();
                                        return;
                                    }
                                } catch (Throwable th2) {
                                    ug4.g(th2, r13);
                                }
                            }
                            if (!cn7.w0.compareAndSet(false, r13)) {
                                cn7Var2.K1(20000L);
                                return;
                            }
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            StringBuilder p2 = nu8.p("deferred index ", str2, " build started, db size ");
                            p2.append(cn7Var2.c.length());
                            p2.append(", attempts before = ");
                            h50.q(cn7Var2.b0, p2);
                            try {
                                sQLiteDatabase = new SQLiteDatabase(cn7Var2.c.getPath());
                                try {
                                    sQLiteDatabase.interrupt();
                                    int tryTransactionState = cn7Var2.b.tryTransactionState();
                                    cn7Var2.b.setInterruptOnBusy(sQLiteDatabase);
                                    if (tryTransactionState != 0) {
                                        throw new SQLiteException("interrupted: the app's connection is in a transaction (" + tryTransactionState + ")");
                                    }
                                    try {
                                        sQLiteDatabase.executeFast("PRAGMA busy_timeout = 2000").stepThis().dispose();
                                        synchronized (cn7Var2.Y) {
                                            try {
                                                cn7Var2.Z = sQLiteDatabase;
                                            } finally {
                                            }
                                        }
                                        thread = new Thread(new fk7(cn7Var2, sQLiteDatabase, b2), "deferredIndexWatchdog_" + cn7Var2.currentAccount);
                                        try {
                                            thread.setPriority(5);
                                            thread.start();
                                            int i4 = 0;
                                            while (true) {
                                                String[] strArr2 = cn7.v0[i3];
                                                if (i4 <= strArr2.length) {
                                                    if (i4 == 0) {
                                                        str = "BEGIN IMMEDIATE";
                                                    } else if (i4 < strArr2.length) {
                                                        str = strArr2[i4];
                                                    } else {
                                                        if (cn7Var2.b.tryTransactionState() != 0) {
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
                                                        i4++;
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
                                                                            ug4.b(sb.toString());
                                                                            synchronized (cn7Var2.Y) {
                                                                                cn7Var2.Z = null;
                                                                            }
                                                                            if (thread2 != null) {
                                                                                thread2.interrupt();
                                                                            }
                                                                            if (sQLitePreparedStatement != null) {
                                                                                sQLitePreparedStatement.dispose();
                                                                            }
                                                                            if (sQLiteDatabase != null) {
                                                                                for (int i5 = 0; i5 < 20; i5++) {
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
                                                                                cn7Var2.b.setInterruptOnBusy(null);
                                                                            } catch (Throwable unused) {
                                                                            }
                                                                            if (sQLiteDatabase != null) {
                                                                                sQLiteDatabase.close();
                                                                            }
                                                                            cn7.w0.set(false);
                                                                            z3 = false;
                                                                            if (!z3) {
                                                                                if (cn7Var2.c0) {
                                                                                    return;
                                                                                }
                                                                                int i6 = cn7Var2.b0 + (z2 ? 1 : 5);
                                                                                cn7Var2.b0 = i6;
                                                                                cn7Var2.K1(Math.min(600000L, i6 * 30000));
                                                                                return;
                                                                            }
                                                                            StringBuilder p3 = nu8.p("deferred index ", str2, " built in ");
                                                                            p3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                                                            p3.append("ms, attempts before = ");
                                                                            p3.append(cn7Var2.b0);
                                                                            ug4.b(p3.toString());
                                                                            cn7Var2.Z0(str2);
                                                                            i3++;
                                                                            b = 4;
                                                                            b2 = 3;
                                                                            r13 = 1;
                                                                        }
                                                                    } catch (Throwable th6) {
                                                                        th = th6;
                                                                        thread2 = thread;
                                                                        synchronized (cn7Var2.Y) {
                                                                        }
                                                                    }
                                                                }
                                                                sb.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                                                sb.append("ms: ");
                                                                sb.append(message);
                                                                ug4.b(sb.toString());
                                                                synchronized (cn7Var2.Y) {
                                                                }
                                                            } catch (Throwable th7) {
                                                                th = th7;
                                                                th = th;
                                                                synchronized (cn7Var2.Y) {
                                                                    cn7Var2.Z = null;
                                                                }
                                                                if (thread2 != null) {
                                                                    thread2.interrupt();
                                                                }
                                                                if (sQLitePreparedStatement != null) {
                                                                    sQLitePreparedStatement.dispose();
                                                                }
                                                                if (sQLiteDatabase != null) {
                                                                    for (int i7 = 0; i7 < 20; i7++) {
                                                                        try {
                                                                            sQLitePreparedStatement2 = sQLiteDatabase.executeFast("ROLLBACK");
                                                                            try {
                                                                                sQLitePreparedStatement2.step();
                                                                            } catch (Throwable th8) {
                                                                                th = th8;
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
                                                                        } catch (Throwable th9) {
                                                                            th = th9;
                                                                            sQLitePreparedStatement2 = null;
                                                                        }
                                                                        sQLitePreparedStatement2.dispose();
                                                                    }
                                                                }
                                                                try {
                                                                    cn7Var2.b.setInterruptOnBusy(null);
                                                                } catch (Throwable unused2) {
                                                                }
                                                                if (sQLiteDatabase != null) {
                                                                    sQLiteDatabase.close();
                                                                }
                                                                cn7.w0.set(false);
                                                                throw th;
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
                                                    z3 = cn7Var2.s0(str2);
                                                    synchronized (cn7Var2.Y) {
                                                        cn7Var2.Z = null;
                                                    }
                                                    thread.interrupt();
                                                    if (!z3) {
                                                        for (int i8 = 0; i8 < 20; i8++) {
                                                            try {
                                                                sQLitePreparedStatement4 = sQLiteDatabase.executeFast("ROLLBACK");
                                                            } catch (Throwable th11) {
                                                                th = th11;
                                                                sQLitePreparedStatement4 = null;
                                                            }
                                                            try {
                                                                sQLitePreparedStatement4.step();
                                                            } catch (Throwable th12) {
                                                                th = th12;
                                                                try {
                                                                    String message4 = th.getMessage();
                                                                    if (message4 != null && message4.contains("no transaction")) {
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
                                                        }
                                                    }
                                                    try {
                                                        cn7Var2.b.setInterruptOnBusy(null);
                                                    } catch (Throwable unused3) {
                                                    }
                                                    sQLiteDatabase.close();
                                                    cn7.w0.set(false);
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
                                    cn7Var2.c0 = r13;
                                    throw th15;
                                }
                            } catch (Throwable th16) {
                                th = th16;
                                sQLitePreparedStatement = null;
                                sQLiteDatabase = null;
                                thread = null;
                            }
                        }
                        i3++;
                        b = 4;
                        b2 = 3;
                        r13 = 1;
                    } catch (Exception e3) {
                        e = e3;
                        z = true;
                    }
                }
                break;
            case 2:
                cn7 cn7Var3 = this.b;
                if (cn7Var3.U) {
                    return;
                }
                cn7Var3.U = true;
                ex7.f(cn7Var3.currentAccount).k(ex7.b5, Boolean.TRUE);
                nm.i3(new rk7(cn7Var3, b), 15000L);
                return;
            case 3:
                cn7 cn7Var4 = this.b;
                try {
                    sp6 sp6Var = new sp6();
                    Map<String, ?> all = mk7.w1(cn7Var4.currentAccount).c4.getAll();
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
                                    sp6Var.k(Long.parseLong(replace), Long.valueOf(j));
                                } catch (Exception e4) {
                                    e4.printStackTrace();
                                }
                            }
                        }
                    }
                    try {
                        cn7Var4.b.beginTransaction();
                        SQLitePreparedStatement executeFast = cn7Var4.b.executeFast("REPLACE INTO dialog_settings VALUES(?, ?)");
                        while (i < sp6Var.m()) {
                            executeFast.requery();
                            executeFast.bindLong(1, sp6Var.j(i));
                            executeFast.bindLong(2, ((Long) sp6Var.n(i)).longValue());
                            executeFast.step();
                            i++;
                        }
                        executeFast.dispose();
                        cn7Var4.b.commitTransaction();
                        return;
                    } catch (Exception e5) {
                        cn7Var4.p(e5, true);
                        return;
                    }
                } catch (Throwable th17) {
                    cn7Var4.p(th17, true);
                    return;
                }
            case 4:
                cn7 cn7Var5 = this.b;
                cn7Var5.U = false;
                ex7.f(cn7Var5.currentAccount).k(ex7.b5, Boolean.FALSE);
                return;
            case 5:
                cn7 cn7Var6 = this.b;
                if (cn7Var6.U) {
                    cn7Var6.U = false;
                    ex7.f(cn7Var6.currentAccount).k(ex7.b5, Boolean.FALSE);
                    return;
                }
                return;
            case 6:
                ex7.f(this.b.currentAccount).k(ex7.j5, new Object[0]);
                return;
            case 7:
                cn7 cn7Var7 = this.b;
                cn7Var7.U = true;
                ex7.f(cn7Var7.currentAccount).k(ex7.b5, Boolean.TRUE);
                return;
            case 8:
                cn7 cn7Var8 = this.b;
                cn7Var8.U = false;
                ex7.f(cn7Var8.currentAccount).k(ex7.b5, Boolean.FALSE);
                return;
            case 9:
                try {
                    this.b.b.executeFast("DELETE FROM fact_checks WHERE expires > " + System.currentTimeMillis()).stepThis().dispose();
                    return;
                } catch (Exception e6) {
                    ug4.g(e6, true);
                    return;
                }
            case 10:
                cn7 cn7Var9 = this.b;
                ArrayList arrayList = cn7Var9.getMessagesController().L0;
                int size = arrayList.size();
                while (i < size) {
                    ((sj7) arrayList.get(i)).d = ((sj7) arrayList.get(i)).e;
                    i++;
                }
                cn7Var9.O = cn7Var9.Q;
                cn7Var9.P = cn7Var9.R;
                return;
            case 11:
                this.b.getMessagesController().Z0();
                return;
            case 12:
                cn7 cn7Var10 = this.b;
                for (int i9 = 0; i9 < 2; i9++) {
                    cn7Var10.getUserConfig().w(i9, 0, 0, 0L, 0L, 0L, 0L);
                    cn7Var10.getUserConfig().y(i9, 0);
                }
                t9f userConfig = cn7Var10.getUserConfig();
                userConfig.j().edit().remove("filtersLoaded").apply();
                userConfig.T = false;
                t9f userConfig2 = cn7Var10.getUserConfig();
                SharedPreferences.Editor edit = userConfig2.j().edit();
                for (String str3 : userConfig2.j().getAll().keySet()) {
                    if (str3.startsWith("2pinnedDialogsLoaded")) {
                        edit.remove(str3);
                    }
                }
                edit.apply();
                cn7Var10.getNotificationCenter().k(ex7.U4, new Object[0]);
                cn7Var10.getMediaDataController().I0(false, true, null);
                cn7Var10.getNotificationCenter().k(ex7.C5, new Object[0]);
                cn7Var10.getMessagesController().S1().p();
                return;
            case 13:
                this.b.b1(1);
                return;
            case 14:
                this.b.z1(true);
                return;
            case 15:
                cn7 cn7Var11 = this.b;
                try {
                    cn7Var11.b.executeFast("DELETE FROM sent_files_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e7) {
                    cn7Var11.p(e7, true);
                    return;
                }
            case 16:
                this.b.getNotificationCenter().k(ex7.H1, new Object[0]);
                return;
            case 17:
                cn7 cn7Var12 = this.b;
                try {
                    cn7Var12.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
                    return;
                } catch (Exception e8) {
                    cn7Var12.p(e8, true);
                    return;
                }
            case 18:
                cn7 cn7Var13 = this.b;
                try {
                    cn7Var13.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
                    return;
                } catch (Exception e9) {
                    cn7Var13.p(e9, true);
                    return;
                }
            case 19:
                cn7 cn7Var14 = this.b;
                cn7Var14.q(true);
                cn7Var14.t();
                cn7Var14.b1(1);
                nm.h3(new rk7(cn7Var14, (byte) 25));
                return;
            case 20:
                cn7 cn7Var15 = this.b;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int i10 = 1;
                try {
                    try {
                        queryFinalized = cn7Var15.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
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
                        zzb zzbVar = new zzb();
                        zzbVar.user_id = intValue;
                        zzbVar.mutual = queryFinalized.intValue(1) == 1;
                        arrayList2.add(zzbVar);
                        arrayList4.add(Long.valueOf(zzbVar.user_id));
                    }
                    queryFinalized.dispose();
                    if (!arrayList4.isEmpty()) {
                        cn7Var15.o0(arrayList4, arrayList3, false);
                    }
                } catch (Exception e11) {
                    e = e11;
                    sQLiteCursor = queryFinalized;
                    arrayList2.clear();
                    arrayList3.clear();
                    cn7Var15.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    jx2 contactsController = cn7Var15.getContactsController();
                    contactsController.getClass();
                    nm.h3(new yw2(contactsController, arrayList3, i10, arrayList2, (byte) 0));
                    return;
                } catch (Throwable th19) {
                    th = th19;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th;
                }
                jx2 contactsController2 = cn7Var15.getContactsController();
                contactsController2.getClass();
                nm.h3(new yw2(contactsController2, arrayList3, i10, arrayList2, (byte) 0));
                return;
            case 21:
                cn7 cn7Var16 = this.b;
                if (cn7Var16.a0 != null || cn7Var16.d0) {
                    return;
                }
                cn7Var16.b0 = 0;
                cn7Var16.K1(15000L);
                return;
            case 22:
                cn7 cn7Var17 = this.b;
                ArrayList arrayList5 = cn7Var17.getMessagesController().L0;
                int size2 = arrayList5.size();
                for (int i11 = 0; i11 < size2; i11++) {
                    ((sj7) arrayList5.get(i11)).d = ((sj7) arrayList5.get(i11)).e;
                }
                cn7Var17.O = cn7Var17.Q;
                cn7Var17.P = cn7Var17.R;
                ex7 notificationCenter = cn7Var17.getNotificationCenter();
                int i12 = mk7.A5;
                notificationCenter.k(2, 256);
                return;
            case 23:
                this.b.D0();
                return;
            case 24:
                this.b.getMessagesController().J1().a();
                return;
            case 25:
                cn7 cn7Var18 = this.b;
                cn7Var18.getNotificationCenter().k(ex7.C5, new Object[0]);
                cn7Var18.getNotificationCenter().k(ex7.U4, new Object[0]);
                cn7Var18.getMessagesController().J1().a();
                return;
            case 26:
                this.b.H0();
                return;
            case 27:
                this.b.G0();
                return;
            case 28:
                this.b.getNotificationCenter().k(ex7.C5, new Object[0]);
                return;
            default:
                cn7 cn7Var19 = this.b;
                ArrayList arrayList6 = cn7Var19.getMessagesController().L0;
                int size3 = arrayList6.size();
                for (int i13 = 0; i13 < size3; i13++) {
                    ((sj7) arrayList6.get(i13)).d = ((sj7) arrayList6.get(i13)).e;
                }
                cn7Var19.O = cn7Var19.Q;
                cn7Var19.P = cn7Var19.R;
                ex7 notificationCenter2 = cn7Var19.getNotificationCenter();
                int i14 = mk7.A5;
                notificationCenter2.k(2, 256);
                return;
        }
    }
}
