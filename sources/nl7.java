// default package

import android.text.TextUtils;
import java.util.ArrayList;
import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-908073ca2a9d63deab6b604e6889bbca1a2022a836363ee40f530e9ca6370017 */
/* loaded from: classes2.dex */
public final /* synthetic */ class nl7 implements Runnable {
    public final /* synthetic */ byte a = 1;
    public final /* synthetic */ en7 b;
    public final /* synthetic */ long c;
    public final /* synthetic */ int d;
    public final /* synthetic */ int e;
    public final /* synthetic */ long f;
    public final /* synthetic */ Object h;

    public /* synthetic */ nl7(en7 en7Var, long j, int i, TLRPC.InputChannel inputChannel, int i2, long j2) {
        this.b = en7Var;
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
        m39 m39Var;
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
                this.b.getMessagesController().A3(-this.c, this.d, (TLRPC.InputChannel) obj, this.e, this.f, true);
                return;
            default:
                m39 m39Var2 = (m39) obj;
                final int i2 = this.d;
                final en7 en7Var = this.b;
                final long j = this.c;
                long j2 = this.f;
                final ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                ArrayList arrayList3 = new ArrayList();
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = en7Var.b;
                        if (i2 <= 0) {
                            try {
                                sQLiteCursor2 = sQLiteDatabase.queryFinalized("SELECT data, mid FROM messages_v2 WHERE uid = ? ORDER BY mid DESC LIMIT 10", Long.valueOf(-j));
                                i = 1;
                                z2 = false;
                            } catch (Exception e) {
                                e = e;
                                m39Var = m39Var2;
                                z = true;
                                sQLiteCursor2 = null;
                                zf4.g(e, z);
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
                                    m39Var = m39Var2;
                                    try {
                                        TLRPC.Message TLdeserialize = TLRPC.Message.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(z3), z3);
                                        TLdeserialize.readAttachPath(byteBufferValue, j2);
                                        byteBufferValue.reuse();
                                        TLdeserialize.id = sQLiteCursor2.intValue(i);
                                        TLdeserialize.dialog_id = -j;
                                        en7.d(TLdeserialize, arrayList4, arrayList5, null);
                                        arrayList.add(TLdeserialize);
                                    } catch (Exception e2) {
                                        e = e2;
                                        z = true;
                                        zf4.g(e, z);
                                    }
                                } else {
                                    m39Var = m39Var2;
                                }
                                m39Var2 = m39Var;
                                z2 = false;
                                i = 1;
                            }
                            m39Var = m39Var2;
                            sQLiteCursor2.dispose();
                            if (!arrayList.isEmpty()) {
                                if (!arrayList4.isEmpty()) {
                                    en7Var.m0(arrayList4, arrayList2, false);
                                }
                                if (!arrayList5.isEmpty()) {
                                    en7Var.R(TextUtils.join(",", arrayList5), arrayList3);
                                }
                            }
                        } catch (Exception e3) {
                            e = e3;
                            m39Var = m39Var2;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                } catch (Exception e4) {
                    e = e4;
                    m39Var = m39Var2;
                    sQLiteCursor2 = null;
                } catch (Throwable th3) {
                    th = th3;
                    sQLiteCursor = null;
                }
                sQLiteCursor2.dispose();
                final int i3 = this.e;
                final m39 m39Var3 = m39Var;
                bm.g3(new Runnable() { // from class: l39
                    @Override // java.lang.Runnable
                    public final void run() {
                        m39.this.d(i3, i2, j, en7Var, arrayList);
                    }
                });
                return;
        }
    }

    public /* synthetic */ nl7(en7 en7Var, long j, long j2, Integer num, int i, int i2) {
        this.b = en7Var;
        this.c = j;
        this.f = j2;
        this.h = num;
        this.d = i;
        this.e = i2;
    }

    public /* synthetic */ nl7(m39 m39Var, int i, en7 en7Var, long j, long j2, int i2) {
        this.h = m39Var;
        this.d = i;
        this.b = en7Var;
        this.c = j;
        this.f = j2;
        this.e = i2;
    }
}
