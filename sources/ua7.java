// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes.dex */
public final /* synthetic */ class ua7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ ua7(rd7 rd7Var, ArrayList arrayList, long j, long j2, int i, int i2) {
        this.f = rd7Var;
        this.h = arrayList;
        this.b = j;
        this.c = j2;
        this.d = i;
        this.e = i2;
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0106  */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        int i;
        int i2;
        mu8 mu8Var;
        SQLiteCursor sQLiteCursor;
        boolean z;
        boolean z2;
        SQLiteCursor queryFinalized;
        long j;
        byte b = this.a;
        long j2 = this.b;
        long j3 = this.c;
        Object obj = this.h;
        Object obj2 = this.f;
        switch (b) {
            case 0:
                rd7 rd7Var = (rd7) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!arrayList.isEmpty()) {
                    rd7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j2), Boolean.FALSE);
                }
                jq7 notificationCenter = rd7Var.getNotificationCenter();
                Long valueOf = Long.valueOf(j3);
                int i3 = this.d;
                Integer valueOf2 = Integer.valueOf(i3);
                int i4 = this.e;
                long j4 = i4;
                notificationCenter.k(8, valueOf, valueOf2, Long.valueOf(j4));
                krb krbVar = (krb) rd7Var.W.f(j3);
                ArrayList arrayList2 = (ArrayList) rd7Var.X.f(j3);
                if (arrayList2 != null) {
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        n57 n57Var = (n57) arrayList2.get(i5);
                        if (n57Var != null && n57Var.j1() > 0 && n57Var.j1() <= i3 && (i4 == 0 || n57.j2(rd7Var.currentAccount, n57Var.k, rd7Var.z2(j3), false) == j4)) {
                            n57Var.Z = true;
                        }
                    }
                }
                if (i4 != 0) {
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    xj6 xj6Var = new xj6(1);
                    xj6Var.k(j3, arrayList);
                    rd7Var.getNotificationsController().R(xj6Var, false);
                    return;
                }
                if (i3 != Integer.MAX_VALUE) {
                    i2 = i3;
                    i = 0;
                } else if (krbVar != null) {
                    i = 0;
                    i2 = Math.max(0, krbVar.top_message);
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (i2 > 0) {
                    LongSparseIntArray longSparseIntArray = rd7Var.Z;
                    longSparseIntArray.put(j3, Math.max(longSparseIntArray.get(j3, i), i2));
                }
                LongSparseIntArray longSparseIntArray2 = new LongSparseIntArray(1);
                longSparseIntArray2.put(-j3, i3);
                is7 notificationsController = rd7Var.getNotificationsController();
                notificationsController.getClass();
                is7.o0.b(new bs7(notificationsController, longSparseIntArray2, new ArrayList(0), (byte) 1));
                return;
            case 1:
                ((hg7) obj2).h2(this.b, this.c, (Integer) obj, this.d, this.e, 0, 0);
                return;
            case 2:
                ((hg7) obj2).getMessagesController().B3(-j2, this.d, (hyb) obj, this.e, this.c, true);
                return;
            default:
                mu8 mu8Var2 = (mu8) obj2;
                final int i6 = this.d;
                final hg7 hg7Var = (hg7) obj;
                final long j5 = this.b;
                final ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = hg7Var.b;
                        if (i6 <= 0) {
                            mu8Var = mu8Var2;
                            try {
                                queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM messages_v2 WHERE uid = ? ORDER BY mid DESC LIMIT 10", Long.valueOf(-j5));
                                z2 = false;
                            } catch (Exception e) {
                                e = e;
                                z = true;
                                sQLiteCursor = null;
                                try {
                                    xc4.g(e, z);
                                    if (sQLiteCursor != null) {
                                    }
                                    final mu8 mu8Var3 = mu8Var;
                                    final int i7 = this.e;
                                    pm.h3(new Runnable() { // from class: lu8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            mu8.this.d(i7, i6, j5, hg7Var, arrayList3);
                                        }
                                    });
                                    return;
                                } catch (Throwable th) {
                                    th = th;
                                    if (sQLiteCursor != null) {
                                        sQLiteCursor.dispose();
                                    }
                                    throw th;
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                sQLiteCursor = null;
                                if (sQLiteCursor != null) {
                                }
                                throw th;
                            }
                        } else {
                            mu8Var = mu8Var2;
                            try {
                                z2 = false;
                                queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM messages_v2 WHERE uid = ? AND mid <= ? ORDER BY mid DESC LIMIT 10", Long.valueOf(-j5), Integer.valueOf(i6));
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = null;
                                z = true;
                                xc4.g(e, z);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                final mu8 mu8Var32 = mu8Var;
                                final int i72 = this.e;
                                pm.h3(new Runnable() { // from class: lu8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        mu8.this.d(i72, i6, j5, hg7Var, arrayList3);
                                    }
                                });
                                return;
                            }
                        }
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor = null;
                    }
                } catch (Exception e3) {
                    e = e3;
                    mu8Var = mu8Var2;
                }
                try {
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    while (queryFinalized.next()) {
                        boolean z3 = z2;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(z3 ? 1 : 0);
                        if (byteBufferValue != null) {
                            a9c TLdeserialize = a9c.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z3), z3);
                            pvd.b(TLdeserialize, byteBufferValue, j3);
                            byteBufferValue.reuse();
                            TLdeserialize.id = queryFinalized.intValue(1);
                            j = j3;
                            TLdeserialize.dialog_id = -j5;
                            hg7.d(TLdeserialize, arrayList6, arrayList7, null);
                            arrayList3.add(TLdeserialize);
                        } else {
                            j = j3;
                        }
                        j3 = j;
                        z2 = false;
                    }
                    queryFinalized.dispose();
                    if (!arrayList3.isEmpty()) {
                        if (!arrayList6.isEmpty()) {
                            hg7Var.o0(arrayList6, arrayList4, false);
                        }
                        if (!arrayList7.isEmpty()) {
                            hg7Var.T(TextUtils.join(",", arrayList7), arrayList5);
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e4) {
                    e = e4;
                    sQLiteCursor = queryFinalized;
                    z = true;
                    xc4.g(e, z);
                    if (sQLiteCursor != null) {
                    }
                    final mu8 mu8Var322 = mu8Var;
                    final int i722 = this.e;
                    pm.h3(new Runnable() { // from class: lu8
                        @Override // java.lang.Runnable
                        public final void run() {
                            mu8.this.d(i722, i6, j5, hg7Var, arrayList3);
                        }
                    });
                    return;
                } catch (Throwable th4) {
                    th = th4;
                    sQLiteCursor = queryFinalized;
                    if (sQLiteCursor != null) {
                    }
                    throw th;
                }
                final mu8 mu8Var3222 = mu8Var;
                final int i7222 = this.e;
                pm.h3(new Runnable() { // from class: lu8
                    @Override // java.lang.Runnable
                    public final void run() {
                        mu8.this.d(i7222, i6, j5, hg7Var, arrayList3);
                    }
                });
                return;
        }
    }

    public /* synthetic */ ua7(hg7 hg7Var, long j, int i, hyb hybVar, int i2, long j2) {
        this.f = hg7Var;
        this.b = j;
        this.d = i;
        this.h = hybVar;
        this.e = i2;
        this.c = j2;
    }

    public /* synthetic */ ua7(hg7 hg7Var, long j, long j2, Integer num, int i, int i2) {
        this.f = hg7Var;
        this.b = j;
        this.c = j2;
        this.h = num;
        this.d = i;
        this.e = i2;
    }

    public /* synthetic */ ua7(mu8 mu8Var, int i, hg7 hg7Var, long j, long j2, int i2) {
        this.f = mu8Var;
        this.d = i;
        this.h = hg7Var;
        this.b = j;
        this.c = j2;
        this.e = i2;
    }
}
