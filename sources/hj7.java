// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.SQLite.SQLiteDatabase;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class hj7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ int b;
    public final /* synthetic */ e c;

    public /* synthetic */ hj7(int i, e eVar, byte b) {
        this.a = b;
        this.b = i;
        this.c = eVar;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00d0  */
    /* JADX WARN: Type inference failed for: r7v1, types: [int] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        SQLiteCursor sQLiteCursor;
        ebd ebdVar;
        NativeByteBuffer byteBufferValue;
        SQLiteCursor sQLiteCursor2;
        wcd wcdVar;
        NativeByteBuffer byteBufferValue2;
        byte b = this.a;
        SQLiteCursor sQLiteCursor3 = null;
        e eVar = this.c;
        ?? r7 = this.b;
        switch (b) {
            case 0:
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase = cn7.c0(r7).b;
                        if (sQLiteDatabase != null) {
                            sQLiteCursor = sQLiteDatabase.queryFinalized("SELECT data FROM app_config", new Object[0]);
                            try {
                                if (!sQLiteCursor.next() || (byteBufferValue = sQLiteCursor.byteBufferValue(0)) == null) {
                                    ebdVar = null;
                                } else {
                                    ebdVar = ebd.a(byteBufferValue, byteBufferValue.readInt32(false), true);
                                    byteBufferValue.reuse();
                                }
                                if (ebdVar instanceof fbd) {
                                    eVar.a(Long.valueOf(r2.hash), (fbd) ebdVar);
                                } else {
                                    eVar.a(0L, null);
                                }
                                sQLiteCursor3 = sQLiteCursor;
                            } catch (Exception e) {
                                e = e;
                                ug4.g(e, true);
                                eVar.a(0L, null);
                                if (sQLiteCursor != null) {
                                    sQLiteCursor.dispose();
                                    return;
                                }
                                return;
                            }
                        }
                        if (sQLiteCursor3 != null) {
                            sQLiteCursor3.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th) {
                        th = th;
                        sQLiteCursor3 = r7;
                        if (sQLiteCursor3 != null) {
                            sQLiteCursor3.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = null;
                } catch (Throwable th2) {
                    th = th2;
                    if (sQLiteCursor3 != null) {
                    }
                    throw th;
                }
                break;
            default:
                try {
                    try {
                        SQLiteDatabase sQLiteDatabase2 = cn7.c0(r7).b;
                        if (sQLiteDatabase2 != null) {
                            sQLiteCursor2 = sQLiteDatabase2.queryFinalized("SELECT data FROM effects", new Object[0]);
                            try {
                                if (!sQLiteCursor2.next() || (byteBufferValue2 = sQLiteCursor2.byteBufferValue(0)) == null) {
                                    wcdVar = null;
                                } else {
                                    wcdVar = wcd.a(byteBufferValue2, byteBufferValue2.readInt32(false), true);
                                    byteBufferValue2.reuse();
                                }
                                if (wcdVar instanceof xcd) {
                                    eVar.a(Long.valueOf(r2.hash), (xcd) wcdVar);
                                } else {
                                    eVar.a(0L, null);
                                }
                                sQLiteCursor3 = sQLiteCursor2;
                            } catch (Exception e3) {
                                e = e3;
                                ug4.g(e, true);
                                eVar.a(0L, null);
                                if (sQLiteCursor2 != null) {
                                    sQLiteCursor2.dispose();
                                    return;
                                }
                                return;
                            }
                        }
                        if (sQLiteCursor3 != null) {
                            sQLiteCursor3.dispose();
                            return;
                        }
                        return;
                    } catch (Throwable th3) {
                        th = th3;
                        sQLiteCursor3 = r7;
                        if (sQLiteCursor3 != null) {
                            sQLiteCursor3.dispose();
                        }
                        throw th;
                    }
                } catch (Exception e4) {
                    e = e4;
                    sQLiteCursor2 = null;
                } catch (Throwable th4) {
                    th = th4;
                    if (sQLiteCursor3 != null) {
                    }
                    throw th;
                }
                break;
        }
    }
}
