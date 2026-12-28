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

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class lj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl7 b;

    public /* synthetic */ lj7(xl7 xl7Var, byte b) {
        this.a = b;
        this.b = xl7Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:311:0x06b0, code lost:
    
        if (r12 != null) goto L318;
     */
    /* JADX WARN: Code restructure failed: missing block: B:378:0x0759, code lost:
    
        if (r3 != null) goto L368;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r13v0 */
    /* JADX WARN: Type inference failed for: r13v1, types: [boolean, byte] */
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
        SQLitePreparedStatement sQLitePreparedStatement2;
        SQLitePreparedStatement sQLitePreparedStatement3;
        SQLitePreparedStatement sQLitePreparedStatement4;
        String str;
        SQLiteCursor queryFinalized;
        byte b = 4;
        int i = 3;
        SQLiteCursor sQLiteCursor = null;
        ?? r12 = 1;
        ?? r13 = 0;
        switch (this.a) {
            case 0:
                xl7 xl7Var = this.b;
                try {
                    xl7Var.b.executeFast("DELETE FROM widget_heights").stepThis().dispose();
                } catch (Exception e) {
                    xl7Var.p(e, true);
                }
                int i2 = xl7Var.currentAccount;
                ConcurrentHashMap concurrentHashMap = fyf.a;
                nm.h3(new wx0(i2, (byte) 18));
                return;
            case 1:
                xl7 xl7Var2 = this.b;
                xl7Var2.a0 = null;
                if (xl7Var2.b == null || xl7Var2.c == null || xl7Var2.c0 || !xl7Var2.getMessagesController().t3) {
                    return;
                }
                int i3 = 0;
                while (true) {
                    String[][] strArr = xl7.v0;
                    if (i3 >= b) {
                        return;
                    }
                    String str2 = strArr[i3][r13];
                    try {
                        if (xl7Var2.r0(str2)) {
                            try {
                                xl7Var2.Y0(str2);
                            } catch (Exception e2) {
                                e = e2;
                                z = r12;
                                tg4.g(e, z);
                                return;
                            }
                        } else {
                            if (xl7Var2.d0) {
                                return;
                            }
                            if (xl7Var2.b0 >= 20) {
                                StringBuilder p = vs8.p("deferred index ", str2, " given up for this launch after ");
                                p.append(xl7Var2.b0);
                                p.append(" attempts");
                                tg4.b(p.toString());
                                return;
                            }
                            if (!xl7Var2.j()) {
                                xl7Var2.J1(60000L);
                                return;
                            }
                            if (xl7Var2.c != null && xl7Var2.f0 < i && (xl7Var2.e0 == 0 || SystemClock.elapsedRealtime() - xl7Var2.e0 >= 60000)) {
                                long length = xl7Var2.c.length();
                                try {
                                    ActivityManager activityManager = (ActivityManager) a.b.getSystemService("activity");
                                    ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
                                    activityManager.getMemoryInfo(memoryInfo);
                                    if (length >= 67108864 && length <= memoryInfo.availMem / 2 && xl7.w0.compareAndSet(r13, r12)) {
                                        xl7Var2.d0 = r12;
                                        xl7Var2.f0 += r12;
                                        Thread thread2 = new Thread(new ti6((Object) xl7Var2, (Object) xl7Var2.c, length, (byte) 16), "deferredIndexPrewarm_" + xl7Var2.currentAccount);
                                        thread2.setPriority(r12);
                                        thread2.start();
                                        return;
                                    }
                                } catch (Throwable th) {
                                    tg4.g(th, r12);
                                }
                            }
                            if (!xl7.w0.compareAndSet(r13, r12)) {
                                xl7Var2.J1(20000L);
                                return;
                            }
                            long elapsedRealtime = SystemClock.elapsedRealtime();
                            StringBuilder p2 = vs8.p("deferred index ", str2, " build started, db size ");
                            p2.append(xl7Var2.c.length());
                            p2.append(", attempts before = ");
                            h50.q(xl7Var2.b0, p2);
                            try {
                                sQLiteDatabase = new SQLiteDatabase(xl7Var2.c.getPath());
                                try {
                                    sQLiteDatabase.interrupt();
                                    int tryTransactionState = xl7Var2.b.tryTransactionState();
                                    xl7Var2.b.setInterruptOnBusy(sQLiteDatabase);
                                    if (tryTransactionState != 0) {
                                        throw new SQLiteException("interrupted: the app's connection is in a transaction (" + tryTransactionState + ")");
                                    }
                                    try {
                                        sQLiteDatabase.executeFast("PRAGMA busy_timeout = 2000").stepThis().dispose();
                                        synchronized (xl7Var2.Y) {
                                            try {
                                                xl7Var2.Z = sQLiteDatabase;
                                            } finally {
                                            }
                                        }
                                        thread = new Thread(new yj7(xl7Var2, sQLiteDatabase, r13), "deferredIndexWatchdog_" + xl7Var2.currentAccount);
                                        try {
                                            thread.setPriority(5);
                                            thread.start();
                                            int i4 = r13;
                                            while (true) {
                                                String[] strArr2 = xl7.v0[i3];
                                                if (i4 <= strArr2.length) {
                                                    if (i4 == 0) {
                                                        str = "BEGIN IMMEDIATE";
                                                    } else if (i4 < strArr2.length) {
                                                        str = strArr2[i4];
                                                    } else {
                                                        if (xl7Var2.b.tryTransactionState() != 0) {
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
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        try {
                                                            String message = th.getMessage();
                                                            boolean z4 = (message == null || !message.contains("interrupt")) ? r13 : r12;
                                                            tg4.b("deferred index " + str2 + " not built after " + (SystemClock.elapsedRealtime() - elapsedRealtime) + "ms: " + message);
                                                            synchronized (xl7Var2.Y) {
                                                                xl7Var2.Z = null;
                                                            }
                                                            if (thread != null) {
                                                                thread.interrupt();
                                                            }
                                                            if (sQLitePreparedStatement != null) {
                                                                sQLitePreparedStatement.dispose();
                                                            }
                                                            if (sQLiteDatabase != null) {
                                                                for (int i5 = 0; i5 < 20; i5++) {
                                                                    try {
                                                                        sQLitePreparedStatement3 = sQLiteDatabase.executeFast("ROLLBACK");
                                                                    } catch (Throwable th3) {
                                                                        th = th3;
                                                                        sQLitePreparedStatement3 = null;
                                                                    }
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
                                                                    sQLitePreparedStatement3.dispose();
                                                                }
                                                            }
                                                            try {
                                                                xl7Var2.b.setInterruptOnBusy(null);
                                                            } catch (Throwable unused) {
                                                            }
                                                            if (sQLiteDatabase != null) {
                                                                sQLiteDatabase.close();
                                                            }
                                                            xl7.w0.set(false);
                                                            z3 = false;
                                                            z2 = z4;
                                                            if (!z3) {
                                                                if (xl7Var2.c0) {
                                                                    return;
                                                                }
                                                                int i6 = xl7Var2.b0 + (z2 ? 1 : 5);
                                                                xl7Var2.b0 = i6;
                                                                xl7Var2.J1(Math.min(600000L, i6 * 30000));
                                                                return;
                                                            }
                                                            StringBuilder p3 = vs8.p("deferred index ", str2, " built in ");
                                                            p3.append(SystemClock.elapsedRealtime() - elapsedRealtime);
                                                            p3.append("ms, attempts before = ");
                                                            p3.append(xl7Var2.b0);
                                                            tg4.b(p3.toString());
                                                            xl7Var2.Y0(str2);
                                                            i3++;
                                                            b = 4;
                                                            i = 3;
                                                            r12 = 1;
                                                            r13 = 0;
                                                        } catch (Throwable th5) {
                                                            synchronized (xl7Var2.Y) {
                                                                xl7Var2.Z = null;
                                                                if (thread != null) {
                                                                    thread.interrupt();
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
                                                                            } catch (Throwable th6) {
                                                                                th = th6;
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
                                                                        } catch (Throwable th7) {
                                                                            th = th7;
                                                                            sQLitePreparedStatement2 = null;
                                                                        }
                                                                        sQLitePreparedStatement2.dispose();
                                                                    }
                                                                }
                                                                try {
                                                                    xl7Var2.b.setInterruptOnBusy(null);
                                                                } catch (Throwable unused2) {
                                                                }
                                                                if (sQLiteDatabase != null) {
                                                                    sQLiteDatabase.close();
                                                                }
                                                                xl7.w0.set(false);
                                                                throw th5;
                                                            }
                                                        }
                                                    }
                                                } else {
                                                    z3 = xl7Var2.r0(str2);
                                                    synchronized (xl7Var2.Y) {
                                                        xl7Var2.Z = null;
                                                    }
                                                    thread.interrupt();
                                                    if (!z3) {
                                                        for (int i8 = r13; i8 < 20; i8++) {
                                                            try {
                                                                sQLitePreparedStatement4 = sQLiteDatabase.executeFast("ROLLBACK");
                                                                try {
                                                                    sQLitePreparedStatement4.step();
                                                                } catch (Throwable th8) {
                                                                    th = th8;
                                                                    try {
                                                                        String message4 = th.getMessage();
                                                                        if (message4 != null && message4.contains("no transaction")) {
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
                                                            } catch (Throwable th9) {
                                                                th = th9;
                                                                sQLitePreparedStatement4 = null;
                                                            }
                                                        }
                                                    }
                                                    try {
                                                        xl7Var2.b.setInterruptOnBusy(null);
                                                    } catch (Throwable unused3) {
                                                    }
                                                    sQLiteDatabase.close();
                                                    xl7.w0.set(r13);
                                                    z2 = r13;
                                                }
                                            }
                                        } catch (Throwable th10) {
                                            th = th10;
                                            sQLitePreparedStatement = null;
                                        }
                                    } catch (Throwable th11) {
                                        th = th11;
                                        sQLitePreparedStatement = null;
                                        thread = null;
                                    }
                                } catch (Throwable th12) {
                                    xl7Var2.c0 = r12;
                                    throw th12;
                                }
                            } catch (Throwable th13) {
                                th = th13;
                                sQLitePreparedStatement = null;
                                sQLiteDatabase = null;
                                thread = null;
                            }
                        }
                        i3++;
                        b = 4;
                        i = 3;
                        r12 = 1;
                        r13 = 0;
                    } catch (Exception e3) {
                        e = e3;
                        z = true;
                    }
                }
                break;
            case 2:
                xl7 xl7Var3 = this.b;
                if (xl7Var3.U) {
                    return;
                }
                xl7Var3.U = true;
                yv7.f(xl7Var3.currentAccount).k(yv7.b5, Boolean.TRUE);
                nm.i3(new lj7(xl7Var3, b), 15000L);
                return;
            case 3:
                xl7 xl7Var4 = this.b;
                try {
                    xo6 xo6Var = new xo6();
                    Map<String, ?> all = gj7.w1(xl7Var4.currentAccount).c4.getAll();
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
                                    xo6Var.k(Long.parseLong(replace), Long.valueOf(j));
                                } catch (Exception e4) {
                                    e4.printStackTrace();
                                }
                            }
                        }
                    }
                    try {
                        xl7Var4.b.beginTransaction();
                        SQLitePreparedStatement executeFast = xl7Var4.b.executeFast("REPLACE INTO dialog_settings VALUES(?, ?)");
                        for (int i9 = 0; i9 < xo6Var.m(); i9++) {
                            executeFast.requery();
                            executeFast.bindLong(1, xo6Var.j(i9));
                            executeFast.bindLong(2, ((Long) xo6Var.n(i9)).longValue());
                            executeFast.step();
                        }
                        executeFast.dispose();
                        xl7Var4.b.commitTransaction();
                        return;
                    } catch (Exception e5) {
                        xl7Var4.p(e5, true);
                        return;
                    }
                } catch (Throwable th14) {
                    xl7Var4.p(th14, true);
                    return;
                }
            case 4:
                xl7 xl7Var5 = this.b;
                xl7Var5.U = false;
                yv7.f(xl7Var5.currentAccount).k(yv7.b5, Boolean.FALSE);
                return;
            case 5:
                xl7 xl7Var6 = this.b;
                if (xl7Var6.U) {
                    xl7Var6.U = false;
                    yv7.f(xl7Var6.currentAccount).k(yv7.b5, Boolean.FALSE);
                    return;
                }
                return;
            case 6:
                yv7.f(this.b.currentAccount).k(yv7.j5, new Object[0]);
                return;
            case 7:
                xl7 xl7Var7 = this.b;
                xl7Var7.U = true;
                yv7.f(xl7Var7.currentAccount).k(yv7.b5, Boolean.TRUE);
                return;
            case 8:
                xl7 xl7Var8 = this.b;
                xl7Var8.U = false;
                yv7.f(xl7Var8.currentAccount).k(yv7.b5, Boolean.FALSE);
                return;
            case 9:
                try {
                    this.b.b.executeFast("DELETE FROM fact_checks WHERE expires > " + System.currentTimeMillis()).stepThis().dispose();
                    return;
                } catch (Exception e6) {
                    tg4.g(e6, true);
                    return;
                }
            case 10:
                xl7 xl7Var9 = this.b;
                ArrayList arrayList = xl7Var9.getMessagesController().L0;
                int size = arrayList.size();
                for (int i10 = 0; i10 < size; i10++) {
                    ((ni7) arrayList.get(i10)).d = ((ni7) arrayList.get(i10)).e;
                }
                xl7Var9.O = xl7Var9.Q;
                xl7Var9.P = xl7Var9.R;
                return;
            case 11:
                this.b.getMessagesController().Z0();
                return;
            case 12:
                xl7 xl7Var10 = this.b;
                for (int i11 = 0; i11 < 2; i11++) {
                    xl7Var10.getUserConfig().w(i11, 0, 0, 0L, 0L, 0L, 0L);
                    xl7Var10.getUserConfig().y(i11, 0);
                }
                b6f userConfig = xl7Var10.getUserConfig();
                userConfig.j().edit().remove("filtersLoaded").apply();
                userConfig.T = false;
                b6f userConfig2 = xl7Var10.getUserConfig();
                SharedPreferences.Editor edit = userConfig2.j().edit();
                for (String str3 : userConfig2.j().getAll().keySet()) {
                    if (str3.startsWith("2pinnedDialogsLoaded")) {
                        edit.remove(str3);
                    }
                }
                edit.apply();
                xl7Var10.getNotificationCenter().k(yv7.U4, new Object[0]);
                xl7Var10.getMediaDataController().I0(false, true, null);
                xl7Var10.getNotificationCenter().k(yv7.C5, new Object[0]);
                xl7Var10.getMessagesController().S1().p();
                return;
            case 13:
                this.b.a1(1);
                return;
            case 14:
                this.b.y1(true);
                return;
            case 15:
                xl7 xl7Var11 = this.b;
                try {
                    xl7Var11.b.executeFast("DELETE FROM sent_files_v2 WHERE 1").stepThis().dispose();
                    return;
                } catch (Exception e7) {
                    xl7Var11.p(e7, true);
                    return;
                }
            case 16:
                this.b.getNotificationCenter().k(yv7.H1, new Object[0]);
                return;
            case 17:
                xl7 xl7Var12 = this.b;
                try {
                    xl7Var12.b.executeFast("DELETE FROM story_pushes").stepThis().dispose();
                    return;
                } catch (Exception e8) {
                    xl7Var12.p(e8, true);
                    return;
                }
            case 18:
                xl7 xl7Var13 = this.b;
                try {
                    xl7Var13.b.executeFast("DELETE FROM unread_push_messages WHERE is_reaction = 2").stepThis().dispose();
                    return;
                } catch (Exception e9) {
                    xl7Var13.p(e9, true);
                    return;
                }
            case 19:
                xl7 xl7Var14 = this.b;
                xl7Var14.q(true);
                xl7Var14.t();
                xl7Var14.a1(1);
                nm.h3(new lj7(xl7Var14, (byte) 25));
                return;
            case 20:
                xl7 xl7Var15 = this.b;
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                int i12 = 1;
                try {
                    try {
                        queryFinalized = xl7Var15.b.queryFinalized("SELECT * FROM contacts WHERE 1", new Object[0]);
                    } catch (Throwable th15) {
                        th = th15;
                    }
                } catch (Exception e10) {
                    e = e10;
                }
                try {
                    ArrayList arrayList4 = new ArrayList();
                    while (queryFinalized.next()) {
                        long intValue = queryFinalized.intValue(0);
                        rxb rxbVar = new rxb();
                        rxbVar.user_id = intValue;
                        rxbVar.mutual = queryFinalized.intValue(1) == 1;
                        arrayList2.add(rxbVar);
                        arrayList4.add(Long.valueOf(rxbVar.user_id));
                    }
                    queryFinalized.dispose();
                    if (!arrayList4.isEmpty()) {
                        xl7Var15.n0(arrayList4, arrayList3, false);
                    }
                } catch (Exception e11) {
                    e = e11;
                    sQLiteCursor = queryFinalized;
                    arrayList2.clear();
                    arrayList3.clear();
                    xl7Var15.p(e, true);
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    hx2 contactsController = xl7Var15.getContactsController();
                    contactsController.getClass();
                    nm.h3(new xw2(contactsController, arrayList3, i12, arrayList2, (byte) 0));
                    return;
                } catch (Throwable th16) {
                    th = th16;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                        sQLiteCursor.dispose();
                    }
                    throw th;
                }
                hx2 contactsController2 = xl7Var15.getContactsController();
                contactsController2.getClass();
                nm.h3(new xw2(contactsController2, arrayList3, i12, arrayList2, (byte) 0));
                return;
            case 21:
                xl7 xl7Var16 = this.b;
                if (xl7Var16.a0 != null || xl7Var16.d0) {
                    return;
                }
                xl7Var16.b0 = 0;
                xl7Var16.J1(15000L);
                return;
            case 22:
                xl7 xl7Var17 = this.b;
                ArrayList arrayList5 = xl7Var17.getMessagesController().L0;
                int size2 = arrayList5.size();
                for (int i13 = 0; i13 < size2; i13++) {
                    ((ni7) arrayList5.get(i13)).d = ((ni7) arrayList5.get(i13)).e;
                }
                xl7Var17.O = xl7Var17.Q;
                xl7Var17.P = xl7Var17.R;
                yv7 notificationCenter = xl7Var17.getNotificationCenter();
                int i14 = gj7.A5;
                notificationCenter.k(2, 256);
                return;
            case 23:
                this.b.C0();
                return;
            case 24:
                this.b.getMessagesController().J1().a();
                return;
            case 25:
                xl7 xl7Var18 = this.b;
                xl7Var18.getNotificationCenter().k(yv7.C5, new Object[0]);
                xl7Var18.getNotificationCenter().k(yv7.U4, new Object[0]);
                xl7Var18.getMessagesController().J1().a();
                return;
            case 26:
                this.b.G0();
                return;
            case 27:
                this.b.F0();
                return;
            case 28:
                this.b.getNotificationCenter().k(yv7.C5, new Object[0]);
                return;
            default:
                xl7 xl7Var19 = this.b;
                ArrayList arrayList6 = xl7Var19.getMessagesController().L0;
                int size3 = arrayList6.size();
                for (int i15 = 0; i15 < size3; i15++) {
                    ((ni7) arrayList6.get(i15)).d = ((ni7) arrayList6.get(i15)).e;
                }
                xl7Var19.O = xl7Var19.Q;
                xl7Var19.P = xl7Var19.R;
                yv7 notificationCenter2 = xl7Var19.getNotificationCenter();
                int i16 = gj7.A5;
                notificationCenter2.k(2, 256);
                return;
        }
    }
}
