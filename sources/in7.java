// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.messenger.support.LongSparseIntArray;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-91fc5936baae86a6e7268a75c25593473f6f95633d1974227af35a8af3c87efe */
/* loaded from: classes.dex */
public final /* synthetic */ class in7 implements Runnable {
    public final /* synthetic */ byte a = 0;
    public final /* synthetic */ long b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ Object f;
    public final /* synthetic */ Object h;

    public /* synthetic */ in7(cq7 cq7Var, ArrayList arrayList, long j, long j2, int i, int i2) {
        this.f = cq7Var;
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
        f99 f99Var;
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
                cq7 cq7Var = (cq7) obj2;
                ArrayList arrayList = (ArrayList) obj;
                if (!arrayList.isEmpty()) {
                    cq7Var.getNotificationCenter().k(7, arrayList, Long.valueOf(j2), Boolean.FALSE);
                }
                v28 notificationCenter = cq7Var.getNotificationCenter();
                Long valueOf = Long.valueOf(j3);
                int i3 = this.d;
                Integer valueOf2 = Integer.valueOf(i3);
                int i4 = this.e;
                long j4 = i4;
                notificationCenter.k(8, valueOf, valueOf2, Long.valueOf(j4));
                TLRPC.Dialog dialog = (TLRPC.Dialog) cq7Var.W.f(j3);
                ArrayList arrayList2 = (ArrayList) cq7Var.X.f(j3);
                if (arrayList2 != null) {
                    for (int i5 = 0; i5 < arrayList2.size(); i5++) {
                        qh7 qh7Var = (qh7) arrayList2.get(i5);
                        if (qh7Var != null && qh7Var.i1() > 0 && qh7Var.i1() <= i3 && (i4 == 0 || qh7.i2(cq7Var.currentAccount, qh7Var.k, cq7Var.z2(j3), false) == j4)) {
                            qh7Var.Z = true;
                        }
                    }
                }
                if (i4 != 0) {
                    if (arrayList.isEmpty()) {
                        return;
                    }
                    jv6 jv6Var = new jv6(1);
                    jv6Var.k(j3, arrayList);
                    cq7Var.getNotificationsController().M(jv6Var, false);
                    return;
                }
                if (i3 != Integer.MAX_VALUE) {
                    i2 = i3;
                    i = 0;
                } else if (dialog != null) {
                    i = 0;
                    i2 = Math.max(0, dialog.top_message);
                } else {
                    i = 0;
                    i2 = 0;
                }
                if (i2 > 0) {
                    LongSparseIntArray longSparseIntArray = cq7Var.Z;
                    longSparseIntArray.put(j3, Math.max(longSparseIntArray.get(j3, i), i2));
                }
                LongSparseIntArray longSparseIntArray2 = new LongSparseIntArray(1);
                longSparseIntArray2.put(-j3, i3);
                t48 notificationsController = cq7Var.getNotificationsController();
                notificationsController.getClass();
                t48.o0.b(new m48(notificationsController, longSparseIntArray2, new ArrayList(0), (byte) 1));
                return;
            case 1:
                ((qs7) obj2).f2(this.b, this.c, (Integer) obj, this.d, this.e, 0, 0);
                return;
            case 2:
                ((qs7) obj2).getMessagesController().D3(-j2, this.d, (TLRPC.InputChannel) obj, this.e, this.c, true);
                return;
            default:
                f99 f99Var2 = (f99) obj2;
                final int i6 = this.d;
                final qs7 qs7Var = (qs7) obj;
                final long j5 = this.b;
                final ArrayList arrayList3 = new ArrayList();
                ArrayList arrayList4 = new ArrayList();
                ArrayList arrayList5 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = qs7Var.b;
                        if (i6 <= 0) {
                            f99Var = f99Var2;
                            try {
                                queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM messages_v2 WHERE uid = ? ORDER BY mid DESC LIMIT 10", Long.valueOf(-j5));
                                z2 = false;
                            } catch (Exception e) {
                                e = e;
                                z = true;
                                sQLiteCursor = null;
                                try {
                                    rk4.g(e, z);
                                    if (sQLiteCursor != null) {
                                    }
                                    final f99 f99Var3 = f99Var;
                                    final int i7 = this.e;
                                    cn.g3(new Runnable() { // from class: e99
                                        @Override // java.lang.Runnable
                                        public final void run() {
                                            f99.this.d(i7, i6, j5, qs7Var, arrayList3);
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
                            f99Var = f99Var2;
                            try {
                                z2 = false;
                                queryFinalized = sQLiteDatabase.queryFinalized("SELECT data, mid FROM messages_v2 WHERE uid = ? AND mid <= ? ORDER BY mid DESC LIMIT 10", Long.valueOf(-j5), Integer.valueOf(i6));
                            } catch (Exception e2) {
                                e = e2;
                                sQLiteCursor = null;
                                z = true;
                                rk4.g(e, z);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                final f99 f99Var32 = f99Var;
                                final int i72 = this.e;
                                cn.g3(new Runnable() { // from class: e99
                                    @Override // java.lang.Runnable
                                    public final void run() {
                                        f99.this.d(i72, i6, j5, qs7Var, arrayList3);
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
                    f99Var = f99Var2;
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
                            qs7.d(TLdeserialize, arrayList6, arrayList7, null);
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
                            qs7Var.m0(arrayList6, arrayList4, false);
                        }
                        if (!arrayList7.isEmpty()) {
                            qs7Var.R(TextUtils.join(",", arrayList7), arrayList5);
                        }
                    }
                    queryFinalized.dispose();
                } catch (Exception e4) {
                    e = e4;
                    sQLiteCursor = queryFinalized;
                    z = true;
                    rk4.g(e, z);
                    if (sQLiteCursor != null) {
                    }
                    final f99 f99Var322 = f99Var;
                    final int i722 = this.e;
                    cn.g3(new Runnable() { // from class: e99
                        @Override // java.lang.Runnable
                        public final void run() {
                            f99.this.d(i722, i6, j5, qs7Var, arrayList3);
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
                final f99 f99Var3222 = f99Var;
                final int i7222 = this.e;
                cn.g3(new Runnable() { // from class: e99
                    @Override // java.lang.Runnable
                    public final void run() {
                        f99.this.d(i7222, i6, j5, qs7Var, arrayList3);
                    }
                });
                return;
        }
    }

    public /* synthetic */ in7(qs7 qs7Var, long j, int i, TLRPC.InputChannel inputChannel, int i2, long j2) {
        this.f = qs7Var;
        this.b = j;
        this.d = i;
        this.h = inputChannel;
        this.e = i2;
        this.c = j2;
    }

    public /* synthetic */ in7(qs7 qs7Var, long j, long j2, Integer num, int i, int i2) {
        this.f = qs7Var;
        this.b = j;
        this.c = j2;
        this.h = num;
        this.d = i;
        this.e = i2;
    }

    public /* synthetic */ in7(f99 f99Var, int i, qs7 qs7Var, long j, long j2, int i2) {
        this.f = f99Var;
        this.d = i;
        this.h = qs7Var;
        this.b = j;
        this.c = j2;
        this.e = i2;
    }
}
