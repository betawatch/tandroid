// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes2.dex */
public final /* synthetic */ class or7 implements Runnable {
    public final /* synthetic */ byte a = 2;
    public final /* synthetic */ et7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;
    public final /* synthetic */ Object h;

    public /* synthetic */ or7(et7 et7Var, long j, int i, TLRPC.InputChannel inputChannel, int i2, long j2) {
        this.b = et7Var;
        this.c = j;
        this.d = i;
        this.h = inputChannel;
        this.e = i2;
        this.f = j2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:24:0x00e8, code lost:
    
        if (r12 != null) goto L48;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        ea9 ea9Var;
        SQLiteCursor sQLiteCursor2;
        boolean z;
        int i;
        boolean z2;
        byte b = this.a;
        Object obj = this.h;
        switch (b) {
            case 0:
                this.b.f2(this.c, this.f, (Integer) obj, this.d, this.e, 0, 0);
                return;
            case 1:
                this.b.getMessagesController().C3(-this.c, this.d, (TLRPC.InputChannel) obj, this.e, this.f, true);
                return;
            default:
                ea9 ea9Var2 = (ea9) obj;
                final int i2 = this.d;
                final et7 et7Var = this.b;
                final long j = this.c;
                long j2 = this.f;
                final ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = et7Var.b;
                        if (i2 <= 0) {
                            try {
                                sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT data, mid FROM messages_v2 WHERE uid = ? ORDER BY mid DESC LIMIT 10", Long.valueOf(-j));
                                i = 1;
                                z2 = false;
                            } catch (Exception e) {
                                e = e;
                                ea9Var = ea9Var2;
                                z = true;
                                sQLiteCursor2 = null;
                                tk4.g(e, z);
                                break;
                            } catch (Throwable th) {
                                th = th;
                                sQLiteCursor = null;
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                }
                                throw th;
                            }
                        } else {
                            z2 = false;
                            i = 1;
                            sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT data, mid FROM messages_v2 WHERE uid = ? AND mid <= ? ORDER BY mid DESC LIMIT 10", Long.valueOf(-j), Integer.valueOf(i2));
                        }
                        try {
                            ArrayList arrayList4 = new ArrayList();
                            ArrayList arrayList5 = new ArrayList();
                            while (sQLiteCursor2.next()) {
                                boolean z3 = z2;
                                NativeByteBuffer byteBufferValue = sQLiteCursor2.byteBufferValue(z3 ? 1 : 0);
                                if (byteBufferValue != null) {
                                    ea9Var = ea9Var2;
                                    try {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z3), z3);
                                        TLdeserialize.readAttachPath(byteBufferValue, j2);
                                        byteBufferValue.reuse();
                                        TLdeserialize.id = sQLiteCursor2.intValue(i);
                                        TLdeserialize.dialog_id = -j;
                                        et7.d(TLdeserialize, arrayList4, arrayList5, null);
                                        arrayList.add(TLdeserialize);
                                    } catch (Exception e2) {
                                        e = e2;
                                        z = true;
                                        tk4.g(e, z);
                                    }
                                } else {
                                    ea9Var = ea9Var2;
                                }
                                ea9Var2 = ea9Var;
                                z2 = false;
                                i = 1;
                            }
                            ea9Var = ea9Var2;
                            sQLiteCursor2.dispose();
                            if (!arrayList.isEmpty()) {
                                if (!arrayList4.isEmpty()) {
                                    et7Var.m0(arrayList4, arrayList2, false);
                                }
                                if (!arrayList5.isEmpty()) {
                                    et7Var.R(TextUtils.join(",", arrayList5), arrayList3);
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            ea9Var = ea9Var2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e4) {
                    e = e4;
                    ea9Var = ea9Var2;
                    sQLiteCursor2 = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                }
                sQLiteCursor2.dispose();
                final int i3 = this.e;
                final ea9 ea9Var3 = ea9Var;
                cn.g3(new Runnable() { // from class: da9
                    @Override // java.lang.Runnable
                    public final void run() {
                        ea9.this.d(i3, i2, j, et7Var, arrayList);
                    }
                });
                return;
        }
    }

    public /* synthetic */ or7(et7 et7Var, long j, long j2, Integer num, int i, int i2) {
        this.b = et7Var;
        this.c = j;
        this.f = j2;
        this.h = num;
        this.d = i;
        this.e = i2;
    }

    public /* synthetic */ or7(ea9 ea9Var, int i, et7 et7Var, long j, long j2, int i2) {
        this.h = ea9Var;
        this.d = i;
        this.b = et7Var;
        this.c = j;
        this.f = j2;
        this.e = i2;
    }
}
