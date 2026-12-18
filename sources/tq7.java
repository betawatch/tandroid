// default package

import android.os.SystemClock;
import android.util.SparseArray;
import java.util.HashMap;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.Utilities;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes.dex */
public final /* synthetic */ class tq7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ sr7 b;
    public final /* synthetic */ boolean c;

    public /* synthetic */ tq7(sr7 sr7Var, boolean z, byte b) {
        this.a = b;
        this.b = sr7Var;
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
                sr7 sr7Var = this.b;
                boolean z = this.c;
                int i5 = 6;
                try {
                    queryFinalized2 = sr7Var.b.queryFinalized("SELECT name FROM sqlite_master WHERE type='table' AND name='user_contacts_v6'", new Object[0]);
                    try {
                        next = queryFinalized2.next();
                        queryFinalized2.dispose();
                    } catch (Throwable th) {
                        th = th;
                        sQLiteCursor = queryFinalized2;
                        try {
                            sr7Var.p(th, true);
                            if (sQLiteCursor != null) {
                                sQLiteCursor.dispose();
                            }
                            try {
                                sQLiteCursor = sr7Var.b.queryFinalized("SELECT COUNT(key) FROM user_contacts_v7 WHERE 1", new Object[0]);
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
                                    SQLiteDatabase sQLiteDatabase = sr7Var.b;
                                    if (i4 == 0) {
                                    }
                                    sQLiteCursor = queryFinalized;
                                    while (sQLiteCursor.next()) {
                                    }
                                    sQLiteCursor.dispose();
                                } catch (Exception e) {
                                    hashMap.clear();
                                    sr7Var.p(e, true);
                                }
                                sr7Var.getContactsController().F(hashMap, true, true, false, false, !z, false);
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
                    SQLiteCursor queryFinalized3 = sr7Var.b.queryFinalized("SELECT COUNT(uid) FROM user_contacts_v6 WHERE 1", new Object[0]);
                    int min = queryFinalized3.next() ? Math.min(5000, queryFinalized3.intValue(0)) : 16;
                    queryFinalized3.dispose();
                    SparseArray sparseArray = new SparseArray(min);
                    queryFinalized2 = sr7Var.b.queryFinalized("SELECT us.uid, us.fname, us.sname, up.phone, up.sphone, up.deleted, us.imported FROM user_contacts_v6 as us LEFT JOIN user_phones_v6 as up ON us.uid = up.uid WHERE 1", new Object[0]);
                    while (queryFinalized2.next()) {
                        int intValue = queryFinalized2.intValue(0);
                        dz2 dz2Var = (dz2) sparseArray.get(intValue);
                        if (dz2Var == null) {
                            dz2Var = new dz2();
                            dz2Var.i = queryFinalized2.stringValue(1);
                            dz2Var.j = queryFinalized2.stringValue(2);
                            dz2Var.l = queryFinalized2.intValue(i5);
                            if (dz2Var.i == null) {
                                dz2Var.i = "";
                            }
                            if (dz2Var.j == null) {
                                dz2Var.j = "";
                            }
                            dz2Var.a = intValue;
                            sparseArray.put(intValue, dz2Var);
                        }
                        String stringValue = queryFinalized2.stringValue(3);
                        if (stringValue != null) {
                            dz2Var.e.add(stringValue);
                            String stringValue2 = queryFinalized2.stringValue(4);
                            if (stringValue2 == null) {
                                continue;
                            } else {
                                if (stringValue2.length() == 8 && stringValue.length() != 8) {
                                    stringValue2 = om8.i(stringValue, false);
                                }
                                dz2Var.g.add(stringValue2);
                                dz2Var.h.add(Integer.valueOf(queryFinalized2.intValue(5)));
                                dz2Var.f.add("");
                                if (sparseArray.size() == 5000) {
                                    queryFinalized2.dispose();
                                    gz2 contactsController = sr7Var.getContactsController();
                                    contactsController.getClass();
                                    Utilities.e.b(new xy2(contactsController, sparseArray, (byte) 0));
                                    return;
                                }
                                i5 = 6;
                            }
                        }
                    }
                    queryFinalized2.dispose();
                    gz2 contactsController2 = sr7Var.getContactsController();
                    contactsController2.getClass();
                    Utilities.e.b(new xy2(contactsController2, sparseArray, (byte) 0));
                    return;
                }
                sQLiteCursor = null;
                sQLiteCursor = sr7Var.b.queryFinalized("SELECT COUNT(key) FROM user_contacts_v7 WHERE 1", new Object[0]);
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
                            if (g31.a) {
                                pj4.b(sr7Var.currentAccount + " current cached contacts count = " + i);
                            }
                            i4 = i6;
                            i3 = min2;
                        } catch (Throwable th5) {
                            th = th5;
                            i2 = i6;
                            i3 = min2;
                            try {
                                sr7Var.p(th, true);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                i4 = i2;
                                hashMap = new HashMap(i3);
                                SQLiteDatabase sQLiteDatabase2 = sr7Var.b;
                                if (i4 == 0) {
                                }
                                sQLiteCursor = queryFinalized;
                                while (sQLiteCursor.next()) {
                                }
                                sQLiteCursor.dispose();
                                sr7Var.getContactsController().F(hashMap, true, true, false, false, !z, false);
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
                        sr7Var.p(th, true);
                        if (sQLiteCursor != null) {
                        }
                        i4 = i2;
                        hashMap = new HashMap(i3);
                        SQLiteDatabase sQLiteDatabase22 = sr7Var.b;
                        if (i4 == 0) {
                        }
                        sQLiteCursor = queryFinalized;
                        while (sQLiteCursor.next()) {
                        }
                        sQLiteCursor.dispose();
                        sr7Var.getContactsController().F(hashMap, true, true, false, false, !z, false);
                        return;
                    }
                }
                sQLiteCursor.dispose();
                hashMap = new HashMap(i3);
                SQLiteDatabase sQLiteDatabase222 = sr7Var.b;
                if (i4 == 0) {
                    queryFinalized = sQLiteDatabase222.queryFinalized("SELECT us.key, us.uid, us.fname, us.sname, up.phone, up.sphone, up.deleted, us.imported FROM user_contacts_v7 as us LEFT JOIN user_phones_v7 as up ON us.key = up.key WHERE 1 LIMIT 0," + i, new Object[0]);
                } else {
                    queryFinalized = sQLiteDatabase222.queryFinalized("SELECT us.key, us.uid, us.fname, us.sname, up.phone, up.sphone, up.deleted, us.imported FROM user_contacts_v7 as us LEFT JOIN user_phones_v7 as up ON us.key = up.key WHERE 1", new Object[0]);
                }
                sQLiteCursor = queryFinalized;
                while (sQLiteCursor.next()) {
                    String stringValue3 = sQLiteCursor.stringValue(0);
                    dz2 dz2Var2 = (dz2) hashMap.get(stringValue3);
                    if (dz2Var2 == null) {
                        dz2Var2 = new dz2();
                        dz2Var2.a = sQLiteCursor.intValue(1);
                        dz2Var2.i = sQLiteCursor.stringValue(2);
                        dz2Var2.j = sQLiteCursor.stringValue(3);
                        dz2Var2.l = sQLiteCursor.intValue(7);
                        if (dz2Var2.i == null) {
                            dz2Var2.i = "";
                        }
                        if (dz2Var2.j == null) {
                            dz2Var2.j = "";
                        }
                        hashMap.put(stringValue3, dz2Var2);
                    }
                    String stringValue4 = sQLiteCursor.stringValue(4);
                    if (stringValue4 != null) {
                        dz2Var2.e.add(stringValue4);
                        String stringValue5 = sQLiteCursor.stringValue(5);
                        if (stringValue5 == null) {
                            continue;
                        } else {
                            if (stringValue5.length() == 8 && stringValue4.length() != 8) {
                                stringValue5 = om8.i(stringValue4, false);
                            }
                            dz2Var2.g.add(stringValue5);
                            dz2Var2.h.add(Integer.valueOf(sQLiteCursor.intValue(6)));
                            dz2Var2.f.add("");
                            if (hashMap.size() == 5000) {
                                sQLiteCursor.dispose();
                                sr7Var.getContactsController().F(hashMap, true, true, false, false, !z, false);
                                return;
                            }
                        }
                    }
                }
                sQLiteCursor.dispose();
                sr7Var.getContactsController().F(hashMap, true, true, false, false, !z, false);
                return;
            case 1:
                sr7 sr7Var2 = this.b;
                boolean z2 = this.c;
                sr7Var2.q(true);
                sr7Var2.Z0(1);
                if (z2) {
                    Utilities.d.b(new qp7(sr7Var2, (byte) 11));
                    return;
                }
                return;
            default:
                sr7 sr7Var3 = this.b;
                boolean z3 = this.c;
                sr7Var3.d0 = false;
                if (!z3) {
                    sr7Var3.I1(60000L);
                    return;
                } else {
                    sr7Var3.e0 = SystemClock.elapsedRealtime();
                    sr7Var3.I1(0L);
                    return;
                }
        }
    }
}
