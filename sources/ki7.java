// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-80f442ce48ae42fabd79fbd0d7a484445be3ed7e1c184def97fcdb339fcba78b */
/* loaded from: classes.dex */
public final /* synthetic */ class ki7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ mk7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ki7(mk7 mk7Var, long j, byte b) {
        this.a = b;
        this.b = mk7Var;
        this.c = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:48:0x00cc, code lost:
    
        if (r6 == null) goto L40;
     */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:55:? A[SYNTHETIC] */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Throwable th;
        SQLiteCursor sQLiteCursor;
        NativeByteBuffer byteBufferValue;
        byte b = this.a;
        byte b2 = 1;
        long j = this.c;
        mk7 mk7Var = this.b;
        switch (b) {
            case 0:
                ex7.f(mk7Var.currentAccount).k(ex7.N5, Long.valueOf(j));
                return;
            case 1:
                ex7.f(mk7Var.currentAccount).k(ex7.N5, Long.valueOf(j));
                return;
            case 2:
                ex7.f(mk7Var.currentAccount).k(ex7.N5, Long.valueOf(j));
                return;
            case 3:
                ex7.f(mk7Var.currentAccount).k(ex7.N5, Long.valueOf(j));
                return;
            case 4:
                ex7.f(mk7Var.currentAccount).k(ex7.N5, Long.valueOf(j));
                return;
            case 5:
                ex7.f(mk7Var.currentAccount).k(ex7.N5, Long.valueOf(j));
                return;
            case 6:
                mk7Var.h3(0, j, true);
                return;
            case 7:
                long j2 = -j;
                mk7Var.U0.delete(j2);
                mk7Var.v0.delete(j2);
                mk7Var.w0.e(j2);
                mk7Var.x0.delete(j2);
                mk7Var.y0.e(j2);
                return;
            case 8:
                mk7Var.getNotificationCenter().k(82, Long.valueOf(j));
                return;
            case 9:
                long j3 = this.c;
                mk7 mk7Var2 = this.b;
                SQLiteCursor sQLiteCursor2 = null;
                r1 = null;
                r1 = null;
                r1 = null;
                igd igdVar = null;
                try {
                    sQLiteCursor = mk7Var2.getMessagesStorage().b.queryFinalized("SELECT data FROM saved_reaction_tags WHERE topic_id = ?", Long.valueOf(j3));
                    try {
                        try {
                            if (sQLiteCursor.next() && (byteBufferValue = sQLiteCursor.byteBufferValue(0)) != null) {
                                igdVar = igd.a(byteBufferValue, byteBufferValue.readInt32(true), true);
                            }
                        } catch (Exception e) {
                            e = e;
                            ug4.g(e, true);
                            break;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor2 = sQLiteCursor;
                        if (sQLiteCursor2 != null) {
                            throw th;
                        }
                        sQLiteCursor2.dispose();
                        throw th;
                    }
                } catch (Exception e2) {
                    e = e2;
                    sQLiteCursor = null;
                } catch (Throwable th3) {
                    th = th3;
                    if (sQLiteCursor2 != null) {
                    }
                }
                sQLiteCursor.dispose();
                nm.h3(new oj6((Object) mk7Var2, (Object) igdVar, j3, (byte) 5));
                return;
            case 10:
                mk7Var.h3(0, j, true);
                return;
            case 11:
                mk7Var.n.remove(Long.valueOf(j));
                return;
            case 12:
                mk7Var.getNotificationCenter().k(28, Long.valueOf(j));
                return;
            case 13:
                mk7Var.getNotificationCenter().k(256, Long.valueOf(j));
                return;
            case 14:
                mk7Var.h3(0, j, true);
                return;
            case 15:
                nm.h3(new ki7(mk7Var, j, (byte) 23));
                return;
            case 16:
                mk7Var.getNotificationCenter().k(ex7.g5, Long.valueOf(j), 0L);
                return;
            case 17:
                nm.h3(new ki7(mk7Var, j, b2));
                return;
            case 18:
                mk7Var.h3(0, j, true);
                return;
            case 19:
                mk7Var.h3(0, j, true);
                return;
            case 20:
                mk7Var.h3(0, j, true);
                return;
            case 21:
                mk7Var.h3(0, j, true);
                return;
            case 22:
                mk7Var.h3(0, j, true);
                return;
            default:
                mk7Var.getNotificationsController().N(j);
                return;
        }
    }
}
