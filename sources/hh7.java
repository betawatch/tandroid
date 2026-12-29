// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class hh7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ hh7(mk7 mk7Var, ArrayList arrayList, long j, long j2, int i, int i2) {
        this.f = mk7Var;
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
        x29 x29Var;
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
                mk7 mk7Var = (mk7) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!arrayList.isEmpty()) {
                    mk7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j2), Boolean.FALSE);
                }
                ex7 notificationCenter = mk7Var.getNotificationCenter();
                Long valueOf = Long.valueOf(j3);
                int i3 = this.d;
                Integer valueOf2 = Integer.valueOf(i3);
                int i4 = this.e;
                long j4 = i4;
                notificationCenter.k(8, valueOf, valueOf2, Long.valueOf(j4));
                g0c g0cVar = (g0c) mk7Var.W.f(j3);
                ArrayList arrayList2 = (ArrayList) mk7Var.X.f(j3);
                if (arrayList2 != null) {
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        dc7 dc7Var = (dc7) arrayList2.get(i5);
                        if (dc7Var != null && dc7Var.j1() > 0 && dc7Var.j1() <= i3 && (i4 == 0 || dc7.j2(mk7Var.currentAccount, dc7Var.k, mk7Var.z2(j3), false) == j4)) {
                            dc7Var.Z = true;
                        }
                    }
                }
                if (i4 != 0) {
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    sp6 sp6Var = new sp6(1);
                    sp6Var.k(j3, arrayList);
                    mk7Var.getNotificationsController().M(sp6Var, false);
                    return;
                }
                if (i3 != Integer.MAX_VALUE) {
                    i2 = i3;
                    i = 0;
                } else if (g0cVar != null) {
                    i = 0;
                    i2 = Math.max(0, g0cVar.top_message);
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (i2 > 0) {
                    LongSparseIntArray longSparseIntArray = mk7Var.Z;
                    longSparseIntArray.put(j3, Math.max(longSparseIntArray.get(j3, i), i2));
                }
                LongSparseIntArray longSparseIntArray2 = new LongSparseIntArray(1);
                longSparseIntArray2.put(-j3, i3);
                dz7 notificationsController = mk7Var.getNotificationsController();
                notificationsController.getClass();
                dz7.o0.b(new wy7(notificationsController, longSparseIntArray2, new ArrayList(0), (byte) 1));
                return;
            case 1:
                ((cn7) obj2).h2(this.b, this.c, (Integer) obj, this.d, this.e, 0, 0);
                return;
            case 2:
                ((cn7) obj2).getMessagesController().B3(-j2, this.d, (y4c) obj, this.e, this.c, true);
                return;
            default:
                x29 x29Var2 = (x29) obj2;
                final int i6 = this.d;
                final cn7 cn7Var = (cn7) obj;
                final long j5 = this.b;
                final ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = cn7Var.b;
                        if (i6 <= 0) {
                            x29Var = x29Var2;
                            try {
                                queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM messages_v2 WHERE uid = ? ORDER BY mid DESC LIMIT 10", Long.valueOf(-j5));
                                z2 = false;
                            } catch (Exception e) {
                                e = e;
                                z = true;
                                sQLiteCursor = null;
                                try {
                                    ug4.g(e, z);
                                    if (sQLiteCursor != null) {
                                    }
                                    final x29 x29Var3 = x29Var;
                                    final int i7 = this.e;
                                    nm.h3(new Runnable() { // from class: w29
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            x29.this.d(i7, i6, j5, cn7Var, arrayList3);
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
                            x29Var = x29Var2;
                            try {
                                z2 = false;
                                queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM messages_v2 WHERE uid = ? AND mid <= ? ORDER BY mid DESC LIMIT 10", Long.valueOf(-j5), Integer.valueOf(i6));
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = null;
                                z = true;
                                ug4.g(e, z);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                final x29 x29Var32 = x29Var;
                                final int i72 = this.e;
                                nm.h3(new Runnable() { // from class: w29
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        x29.this.d(i72, i6, j5, cn7Var, arrayList3);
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
                    x29Var = x29Var2;
                }
                try {
                    ArrayList arrayList6 = new ArrayList();
                    ArrayList arrayList7 = new ArrayList();
                    while (queryFinalized.next()) {
                        boolean z3 = z2;
                        NativeByteBuffer byteBufferValue = queryFinalized.byteBufferValue(z3 ? 1 : 0);
                        if (byteBufferValue != null) {
                            TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z3), z3);
                            TLdeserialize.readAttachPath(byteBufferValue, j3);
                            byteBufferValue.reuse();
                            TLdeserialize.id = queryFinalized.intValue(1);
                            j = j3;
                            TLdeserialize.dialog_id = -j5;
                            cn7.d(TLdeserialize, arrayList6, arrayList7, null);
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
                            cn7Var.o0(arrayList6, arrayList4, false);
                        }
                        if (!arrayList7.isEmpty()) {
                            cn7Var.T(TextUtils.join(",", arrayList7), arrayList5);
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e4) {
                    e = e4;
                    sQLiteCursor = queryFinalized;
                    z = true;
                    ug4.g(e, z);
                    if (sQLiteCursor != null) {
                    }
                    final x29 x29Var322 = x29Var;
                    final int i722 = this.e;
                    nm.h3(new Runnable() { // from class: w29
                        @Override // java.lang.Runnable
                        public final void run() {
                            x29.this.d(i722, i6, j5, cn7Var, arrayList3);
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
                final x29 x29Var3222 = x29Var;
                final int i7222 = this.e;
                nm.h3(new Runnable() { // from class: w29
                    @Override // java.lang.Runnable
                    public final void run() {
                        x29.this.d(i7222, i6, j5, cn7Var, arrayList3);
                    }
                });
                return;
        }
    }

    public /* synthetic */ hh7(cn7 cn7Var, long j, int i, y4c y4cVar, int i2, long j2) {
        this.f = cn7Var;
        this.b = j;
        this.d = i;
        this.h = y4cVar;
        this.e = i2;
        this.c = j2;
    }

    public /* synthetic */ hh7(cn7 cn7Var, long j, long j2, Integer num, int i, int i2) {
        this.f = cn7Var;
        this.b = j;
        this.c = j2;
        this.h = num;
        this.d = i;
        this.e = i2;
    }

    public /* synthetic */ hh7(x29 x29Var, int i, cn7 cn7Var, long j, long j2, int i2) {
        this.f = x29Var;
        this.d = i;
        this.h = cn7Var;
        this.b = j;
        this.c = j2;
        this.e = i2;
    }
}
