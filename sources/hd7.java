// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes.dex */
public final /* synthetic */ class hd7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ hd7(gg7 gg7Var, ArrayList arrayList, long j, long j2, int i, int i2) {
        this.f = gg7Var;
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
        ux8 ux8Var;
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
                gg7 gg7Var = (gg7) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!arrayList.isEmpty()) {
                    gg7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j2), Boolean.FALSE);
                }
                ws7 notificationCenter = gg7Var.getNotificationCenter();
                Long valueOf = Long.valueOf(j3);
                int i3 = this.d;
                Integer valueOf2 = Integer.valueOf(i3);
                int i4 = this.e;
                long j4 = i4;
                notificationCenter.k(8, valueOf, valueOf2, Long.valueOf(j4));
                qub qubVar = (qub) gg7Var.W.f(j3);
                ArrayList arrayList2 = (ArrayList) gg7Var.X.f(j3);
                if (arrayList2 != null) {
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        z77 z77Var = (z77) arrayList2.get(i5);
                        if (z77Var != null && z77Var.j1() > 0 && z77Var.j1() <= i3 && (i4 == 0 || z77.j2(gg7Var.currentAccount, z77Var.k, gg7Var.z2(j3), false) == j4)) {
                            z77Var.Z = true;
                        }
                    }
                }
                if (i4 != 0) {
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    bm6 bm6Var = new bm6(1);
                    bm6Var.k(j3, arrayList);
                    gg7Var.getNotificationsController().P(bm6Var, false);
                    return;
                }
                if (i3 != Integer.MAX_VALUE) {
                    i2 = i3;
                    i = 0;
                } else if (qubVar != null) {
                    i = 0;
                    i2 = Math.max(0, qubVar.top_message);
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (i2 > 0) {
                    LongSparseIntArray longSparseIntArray = gg7Var.Z;
                    longSparseIntArray.put(j3, Math.max(longSparseIntArray.get(j3, i), i2));
                }
                LongSparseIntArray longSparseIntArray2 = new LongSparseIntArray(1);
                longSparseIntArray2.put(-j3, i3);
                vu7 notificationsController = gg7Var.getNotificationsController();
                notificationsController.getClass();
                vu7.o0.b(new ou7(notificationsController, longSparseIntArray2, new ArrayList(0), (byte) 1));
                return;
            case 1:
                ((wi7) obj2).h2(this.b, this.c, (Integer) obj, this.d, this.e, 0, 0);
                return;
            case 2:
                ((wi7) obj2).getMessagesController().B3(-j2, this.d, (c0c) obj, this.e, this.c, true);
                return;
            default:
                ux8 ux8Var2 = (ux8) obj2;
                final int i6 = this.d;
                final wi7 wi7Var = (wi7) obj;
                final long j5 = this.b;
                final ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = wi7Var.b;
                        if (i6 <= 0) {
                            ux8Var = ux8Var2;
                            try {
                                queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM messages_v2 WHERE uid = ? ORDER BY mid DESC LIMIT 10", Long.valueOf(-j5));
                                z2 = false;
                            } catch (Exception e) {
                                e = e;
                                z = true;
                                sQLiteCursor = null;
                                try {
                                    qe4.g(e, z);
                                    if (sQLiteCursor != null) {
                                    }
                                    final ux8 ux8Var3 = ux8Var;
                                    final int i7 = this.e;
                                    pm.h3(new Runnable() { // from class: tx8
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            ux8.this.d(i7, i6, j5, wi7Var, arrayList3);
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
                            ux8Var = ux8Var2;
                            try {
                                z2 = false;
                                queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM messages_v2 WHERE uid = ? AND mid <= ? ORDER BY mid DESC LIMIT 10", Long.valueOf(-j5), Integer.valueOf(i6));
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = null;
                                z = true;
                                qe4.g(e, z);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                final ux8 ux8Var32 = ux8Var;
                                final int i72 = this.e;
                                pm.h3(new Runnable() { // from class: tx8
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        ux8.this.d(i72, i6, j5, wi7Var, arrayList3);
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
                    ux8Var = ux8Var2;
                }
                try {
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    while (queryFinalized.next()) {
                        boolean z3 = z2;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(z3 ? 1 : 0);
                        if (byteBufferValue != null) {
                            fac TLdeserialize = fac.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z3), z3);
                            kvd.b(TLdeserialize, byteBufferValue, j3);
                            byteBufferValue.reuse();
                            TLdeserialize.id = queryFinalized.intValue(1);
                            j = j3;
                            TLdeserialize.dialog_id = -j5;
                            wi7.d(TLdeserialize, arrayList6, arrayList7, null);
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
                            wi7Var.o0(arrayList6, arrayList4, false);
                        }
                        if (!arrayList7.isEmpty()) {
                            wi7Var.T(TextUtils.join(",", arrayList7), arrayList5);
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e4) {
                    e = e4;
                    sQLiteCursor = queryFinalized;
                    z = true;
                    qe4.g(e, z);
                    if (sQLiteCursor != null) {
                    }
                    final ux8 ux8Var322 = ux8Var;
                    final int i722 = this.e;
                    pm.h3(new Runnable() { // from class: tx8
                        @Override // java.lang.Runnable
                        public final void run() {
                            ux8.this.d(i722, i6, j5, wi7Var, arrayList3);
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
                final ux8 ux8Var3222 = ux8Var;
                final int i7222 = this.e;
                pm.h3(new Runnable() { // from class: tx8
                    @Override // java.lang.Runnable
                    public final void run() {
                        ux8.this.d(i7222, i6, j5, wi7Var, arrayList3);
                    }
                });
                return;
        }
    }

    public /* synthetic */ hd7(wi7 wi7Var, long j, int i, c0c c0cVar, int i2, long j2) {
        this.f = wi7Var;
        this.b = j;
        this.d = i;
        this.h = c0cVar;
        this.e = i2;
        this.c = j2;
    }

    public /* synthetic */ hd7(wi7 wi7Var, long j, long j2, Integer num, int i, int i2) {
        this.f = wi7Var;
        this.b = j;
        this.c = j2;
        this.h = num;
        this.d = i;
        this.e = i2;
    }

    public /* synthetic */ hd7(ux8 ux8Var, int i, wi7 wi7Var, long j, long j2, int i2) {
        this.f = ux8Var;
        this.d = i;
        this.h = wi7Var;
        this.b = j;
        this.c = j2;
        this.e = i2;
    }
}
