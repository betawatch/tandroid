// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-bcf06262cfde7327881513c3839b00e8b54d10f5809a1186296eb4ff90dac55e */
/* loaded from: classes2.dex */
public final /* synthetic */ class ce7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gg7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ ce7(gg7 gg7Var, long j, byte b) {
        this.a = b;
        this.b = gg7Var;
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
        gg7 gg7Var = this.b;
        switch (b) {
            case 0:
                ws7.f(gg7Var.currentAccount).k(ws7.N5, Long.valueOf(j));
                return;
            case 1:
                ws7.f(gg7Var.currentAccount).k(ws7.N5, Long.valueOf(j));
                return;
            case 2:
                ws7.f(gg7Var.currentAccount).k(ws7.N5, Long.valueOf(j));
                return;
            case 3:
                ws7.f(gg7Var.currentAccount).k(ws7.N5, Long.valueOf(j));
                return;
            case 4:
                ws7.f(gg7Var.currentAccount).k(ws7.N5, Long.valueOf(j));
                return;
            case 5:
                ws7.f(gg7Var.currentAccount).k(ws7.N5, Long.valueOf(j));
                return;
            case 6:
                gg7Var.h3(0, j, true);
                return;
            case 7:
                long j2 = -j;
                gg7Var.U0.delete(j2);
                gg7Var.v0.delete(j2);
                gg7Var.w0.e(j2);
                gg7Var.x0.delete(j2);
                gg7Var.y0.e(j2);
                return;
            case 8:
                gg7Var.getNotificationCenter().k(82, Long.valueOf(j));
                return;
            case 9:
                long j3 = this.c;
                gg7 gg7Var2 = this.b;
                SQLiteCursor sQLiteCursor2 = null;
                r1 = null;
                r1 = null;
                r1 = null;
                rod rodVar = null;
                try {
                    sQLiteCursor = gg7Var2.getMessagesStorage().b.queryFinalized("SELECT data FROM saved_reaction_tags WHERE topic_id = ?", Long.valueOf(j3));
                    try {
                        try {
                            if (sQLiteCursor.next() && (byteBufferValue = sQLiteCursor.byteBufferValue(0)) != null) {
                                rodVar = rod.a(byteBufferValue, byteBufferValue.readInt32(true), true);
                            }
                        } catch (Exception e) {
                            e = e;
                            qe4.g(e, true);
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
                pm.h3(new ag6((Object) gg7Var2, (Object) rodVar, j3, (byte) 5));
                return;
            case 10:
                gg7Var.n.remove(Long.valueOf(j));
                return;
            case 11:
                gg7Var.getNotificationCenter().k(28, Long.valueOf(j));
                return;
            case 12:
                gg7Var.getNotificationCenter().k(256, Long.valueOf(j));
                return;
            case 13:
                gg7Var.h3(0, j, true);
                return;
            case 14:
                gg7Var.h3(0, j, true);
                return;
            case 15:
                pm.h3(new ce7(gg7Var, j, (byte) 23));
                return;
            case 16:
                gg7Var.h3(0, j, true);
                return;
            case 17:
                gg7Var.getNotificationCenter().k(ws7.g5, Long.valueOf(j), 0L);
                return;
            case 18:
                pm.h3(new ce7(gg7Var, j, b2));
                return;
            case 19:
                gg7Var.h3(0, j, true);
                return;
            case 20:
                gg7Var.h3(0, j, true);
                return;
            case 21:
                gg7Var.h3(0, j, true);
                return;
            case 22:
                gg7Var.h3(0, j, true);
                return;
            default:
                gg7Var.getNotificationsController().Q(j);
                return;
        }
    }
}
