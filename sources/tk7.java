// default package

import android.os.SystemClock;
import android.util.SparseArray;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes.dex */
public final /* synthetic */ class tk7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ xl7 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ tk7(xl7 xl7Var, boolean z, byte b) {
        this.a = b;
        this.b = xl7Var;
        this.c = z;
    }

    /* JADX WARN: Removed duplicated region for block: B:120:0x01b2 A[Catch: Exception -> 0x023f, all -> 0x0261, TryCatch #2 {Exception -> 0x023f, blocks: (B:82:0x0196, B:84:0x019a, B:86:0x01bb, B:88:0x01c1, B:90:0x01cd, B:92:0x01ef, B:93:0x01f1, B:95:0x01f5, B:96:0x01f7, B:97:0x01fa, B:100:0x0200, B:103:0x020b, B:105:0x0211, B:107:0x0217, B:108:0x021b, B:111:0x023b, B:120:0x01b2), top: B:81:0x0196, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:134:0x018d  */
    /* JADX WARN: Removed duplicated region for block: B:147:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x013f A[Catch: all -> 0x0184, TRY_LEAVE, TryCatch #4 {all -> 0x0184, blocks: (B:65:0x012f, B:67:0x013f), top: B:64:0x012f }] */
    /* JADX WARN: Removed duplicated region for block: B:84:0x019a A[Catch: Exception -> 0x023f, all -> 0x0261, TryCatch #2 {Exception -> 0x023f, blocks: (B:82:0x0196, B:84:0x019a, B:86:0x01bb, B:88:0x01c1, B:90:0x01cd, B:92:0x01ef, B:93:0x01f1, B:95:0x01f5, B:96:0x01f7, B:97:0x01fa, B:100:0x0200, B:103:0x020b, B:105:0x0211, B:107:0x0217, B:108:0x021b, B:111:0x023b, B:120:0x01b2), top: B:81:0x0196, outer: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01c1 A[Catch: Exception -> 0x023f, all -> 0x0261, TryCatch #2 {Exception -> 0x023f, blocks: (B:82:0x0196, B:84:0x019a, B:86:0x01bb, B:88:0x01c1, B:90:0x01cd, B:92:0x01ef, B:93:0x01f1, B:95:0x01f5, B:96:0x01f7, B:97:0x01fa, B:100:0x0200, B:103:0x020b, B:105:0x0211, B:107:0x0217, B:108:0x021b, B:111:0x023b, B:120:0x01b2), top: B:81:0x0196, outer: #1 }] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        int i;
        int i2;
        int i3;
        int i4;
        HashMap hashMap;
        SQLiteCursor queryFinalized;
        SQLiteCursor queryFinalized2;
        boolean next;
        switch (this.a) {
            case 0:
                xl7 xl7Var = this.b;
                boolean z = this.c;
                int i5 = 6;
                try {
                    queryFinalized2 = xl7Var.b.queryFinalized("SELECT name FROM sqlite_master WHERE type='table' AND name='user_contacts_v6'", new Object[0]);
                    try {
                        next = queryFinalized2.next();
                        queryFinalized2.dispose();
                    } catch (Throwable th) {
                        th = th;
                        sQLiteCursor = queryFinalized2;
                        try {
                            xl7Var.p(th, true);
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            try {
                                sQLiteCursor = xl7Var.b.queryFinalized("SELECT COUNT(key) FROM user_contacts_v7 WHERE 1", new Object[0]);
                                if (sQLiteCursor.next()) {
                                }
                                sQLiteCursor.dispose();
                            } catch (Throwable th2) {
                                th = th2;
                                i = 0;
                                i2 = 0;
                            }
                            hashMap = new HashMap(i3);
                            try {
                                try {
                                    SQLiteDatabase sQLiteDatabase = xl7Var.b;
                                    if (i4 == 0) {
                                    }
                                    sQLiteCursor = queryFinalized;
                                    while (sQLiteCursor.next()) {
                                    }
                                    sQLiteCursor.dispose();
                                } catch (Exception e) {
                                    hashMap.clear();
                                    xl7Var.p(e, true);
                                }
                                xl7Var.getContactsController().F(hashMap, true, true, false, false, !z, false);
                                return;
                            } catch (Throwable th3) {
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th3;
                            }
                        } finally {
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                        }
                    }
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteCursor = null;
                }
                if (next) {
                    SQLiteCursor queryFinalized3 = xl7Var.b.queryFinalized("SELECT COUNT(uid) FROM user_contacts_v6 WHERE 1", new Object[0]);
                    int min = queryFinalized3.next() ? Math.min(5000, queryFinalized3.intValue(0)) : 16;
                    queryFinalized3.dispose();
                    SparseArray sparseArray = new SparseArray(min);
                    queryFinalized2 = xl7Var.b.queryFinalized("SELECT us.uid, us.fname, us.sname, up.phone, up.sphone, up.deleted, us.imported FROM user_contacts_v6 as us LEFT JOIN user_phones_v6 as up ON us.uid = up.uid WHERE 1", new Object[0]);
                    while (queryFinalized2.next()) {
                        int intValue = queryFinalized2.intValue(0);
                        ex2 ex2Var = (ex2) sparseArray.get(intValue);
                        if (ex2Var == null) {
                            ex2Var = new ex2();
                            ex2Var.i = queryFinalized2.stringValue(1);
                            ex2Var.j = queryFinalized2.stringValue(2);
                            ex2Var.l = queryFinalized2.intValue(i5);
                            if (ex2Var.i == null) {
                                ex2Var.i = "";
                            }
                            if (ex2Var.j == null) {
                                ex2Var.j = "";
                            }
                            ex2Var.a = intValue;
                            sparseArray.put(intValue, ex2Var);
                        }
                        String stringValue = queryFinalized2.stringValue(3);
                        if (stringValue != null) {
                            ex2Var.e.add(stringValue);
                            String stringValue2 = queryFinalized2.stringValue(4);
                            if (stringValue2 == null) {
                                continue;
                            } else {
                                if (stringValue2.length() == 8 && stringValue.length() != 8) {
                                    stringValue2 = sf8.i(stringValue, false);
                                }
                                ex2Var.g.add(stringValue2);
                                ex2Var.h.add(Integer.valueOf(queryFinalized2.intValue(5)));
                                ex2Var.f.add("");
                                if (sparseArray.size() == 5000) {
                                    queryFinalized2.dispose();
                                    hx2 contactsController = xl7Var.getContactsController();
                                    contactsController.getClass();
                                    Utilities.e.b(new yw2(contactsController, sparseArray, (byte) 1));
                                    return;
                                }
                                i5 = 6;
                            }
                        }
                    }
                    queryFinalized2.dispose();
                    hx2 contactsController2 = xl7Var.getContactsController();
                    contactsController2.getClass();
                    Utilities.e.b(new yw2(contactsController2, sparseArray, (byte) 1));
                    return;
                }
                sQLiteCursor = null;
                sQLiteCursor = xl7Var.b.queryFinalized("SELECT COUNT(key) FROM user_contacts_v7 WHERE 1", new Object[0]);
                if (sQLiteCursor.next()) {
                    i4 = 0;
                    i = 0;
                    i3 = 16;
                } else {
                    i = sQLiteCursor.intValue(0);
                    try {
                        int min2 = Math.min(5000, i);
                        int i6 = i > 5000 ? i - 5000 : 0;
                        try {
                            if (y21.a) {
                                tg4.b(xl7Var.currentAccount + " current cached contacts count = " + i);
                            }
                            i4 = i6;
                            i3 = min2;
                        } catch (Throwable th5) {
                            th = th5;
                            i2 = i6;
                            i3 = min2;
                            try {
                                xl7Var.p(th, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                i4 = i2;
                                hashMap = new HashMap(i3);
                                SQLiteDatabase sQLiteDatabase2 = xl7Var.b;
                                if (i4 == 0) {
                                }
                                sQLiteCursor = queryFinalized;
                                while (sQLiteCursor.next()) {
                                }
                                sQLiteCursor.dispose();
                                xl7Var.getContactsController().F(hashMap, true, true, false, false, !z, false);
                                return;
                            } finally {
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                            }
                        }
                    } catch (Throwable th6) {
                        th = th6;
                        i2 = 0;
                        i3 = 16;
                        xl7Var.p(th, true);
                        if (sQLiteCursor != null) {
                        }
                        i4 = i2;
                        hashMap = new HashMap(i3);
                        SQLiteDatabase sQLiteDatabase22 = xl7Var.b;
                        if (i4 == 0) {
                        }
                        sQLiteCursor = queryFinalized;
                        while (sQLiteCursor.next()) {
                        }
                        sQLiteCursor.dispose();
                        xl7Var.getContactsController().F(hashMap, true, true, false, false, !z, false);
                        return;
                    }
                }
                sQLiteCursor.dispose();
                hashMap = new HashMap(i3);
                SQLiteDatabase sQLiteDatabase222 = xl7Var.b;
                if (i4 == 0) {
                    queryFinalized = sQLiteDatabase222.queryFinalized("SELECT us.key, us.uid, us.fname, us.sname, up.phone, up.sphone, up.deleted, us.imported FROM user_contacts_v7 as us LEFT JOIN user_phones_v7 as up ON us.key = up.key WHERE 1 LIMIT 0," + i, new Object[0]);
                } else {
                    queryFinalized = sQLiteDatabase222.queryFinalized("SELECT us.key, us.uid, us.fname, us.sname, up.phone, up.sphone, up.deleted, us.imported FROM user_contacts_v7 as us LEFT JOIN user_phones_v7 as up ON us.key = up.key WHERE 1", new Object[0]);
                }
                sQLiteCursor = queryFinalized;
                while (sQLiteCursor.next()) {
                    String stringValue3 = sQLiteCursor.stringValue(0);
                    ex2 ex2Var2 = (ex2) hashMap.get(stringValue3);
                    if (ex2Var2 == null) {
                        ex2Var2 = new ex2();
                        ex2Var2.a = sQLiteCursor.intValue(1);
                        ex2Var2.i = sQLiteCursor.stringValue(2);
                        ex2Var2.j = sQLiteCursor.stringValue(3);
                        ex2Var2.l = sQLiteCursor.intValue(7);
                        if (ex2Var2.i == null) {
                            ex2Var2.i = "";
                        }
                        if (ex2Var2.j == null) {
                            ex2Var2.j = "";
                        }
                        hashMap.put(stringValue3, ex2Var2);
                    }
                    String stringValue4 = sQLiteCursor.stringValue(4);
                    if (stringValue4 != null) {
                        ex2Var2.e.add(stringValue4);
                        String stringValue5 = sQLiteCursor.stringValue(5);
                        if (stringValue5 == null) {
                            continue;
                        } else {
                            if (stringValue5.length() == 8 && stringValue4.length() != 8) {
                                stringValue5 = sf8.i(stringValue4, false);
                            }
                            ex2Var2.g.add(stringValue5);
                            ex2Var2.h.add(Integer.valueOf(sQLiteCursor.intValue(6)));
                            ex2Var2.f.add("");
                            if (hashMap.size() == 5000) {
                                sQLiteCursor.dispose();
                                xl7Var.getContactsController().F(hashMap, true, true, false, false, !z, false);
                                return;
                            }
                        }
                    }
                }
                sQLiteCursor.dispose();
                xl7Var.getContactsController().F(hashMap, true, true, false, false, !z, false);
                return;
            case 1:
                xl7 xl7Var2 = this.b;
                boolean z2 = this.c;
                xl7Var2.q(true);
                xl7Var2.a1(1);
                if (z2) {
                    Utilities.d.b(new lj7(xl7Var2, (byte) 11));
                    return;
                }
                return;
            default:
                xl7 xl7Var3 = this.b;
                boolean z3 = this.c;
                xl7Var3.d0 = false;
                if (!z3) {
                    xl7Var3.J1(60000L);
                    return;
                } else {
                    xl7Var3.e0 = SystemClock.elapsedRealtime();
                    xl7Var3.J1(0L);
                    return;
                }
        }
    }
}
