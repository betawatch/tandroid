// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes2.dex */
public final /* synthetic */ class fh7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ gj7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ fh7(gj7 gj7Var, long j, byte b) {
        this.a = b;
        this.b = gj7Var;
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
        gj7 gj7Var = this.b;
        switch (b) {
            case 0:
                yv7.f(gj7Var.currentAccount).k(yv7.N5, Long.valueOf(j));
                return;
            case 1:
                yv7.f(gj7Var.currentAccount).k(yv7.N5, Long.valueOf(j));
                return;
            case 2:
                yv7.f(gj7Var.currentAccount).k(yv7.N5, Long.valueOf(j));
                return;
            case 3:
                yv7.f(gj7Var.currentAccount).k(yv7.N5, Long.valueOf(j));
                return;
            case 4:
                yv7.f(gj7Var.currentAccount).k(yv7.N5, Long.valueOf(j));
                return;
            case 5:
                yv7.f(gj7Var.currentAccount).k(yv7.N5, Long.valueOf(j));
                return;
            case 6:
                gj7Var.j3(0, j, true);
                return;
            case 7:
                long j2 = -j;
                gj7Var.U0.delete(j2);
                gj7Var.v0.delete(j2);
                gj7Var.w0.e(j2);
                gj7Var.x0.delete(j2);
                gj7Var.y0.e(j2);
                return;
            case 8:
                gj7Var.getNotificationCenter().k(82, Long.valueOf(j));
                return;
            case 9:
                long j3 = this.c;
                gj7 gj7Var2 = this.b;
                SQLiteCursor sQLiteCursor2 = null;
                r1 = null;
                r1 = null;
                r1 = null;
                odd oddVar = null;
                try {
                    sQLiteCursor = gj7Var2.getMessagesStorage().b.queryFinalized("SELECT data FROM saved_reaction_tags WHERE topic_id = ?", Long.valueOf(j3));
                    try {
                        try {
                            if (sQLiteCursor.next() && (byteBufferValue = sQLiteCursor.byteBufferValue(0)) != null) {
                                oddVar = odd.a(byteBufferValue, byteBufferValue.readInt32(true), true);
                            }
                        } catch (Exception e) {
                            e = e;
                            tg4.g(e, true);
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
                nm.h3(new ti6((Object) gj7Var2, (Object) oddVar, j3, (byte) 5));
                return;
            case 10:
                gj7Var.j3(0, j, true);
                return;
            case 11:
                gj7Var.n.remove(Long.valueOf(j));
                return;
            case 12:
                gj7Var.getNotificationCenter().k(28, Long.valueOf(j));
                return;
            case 13:
                gj7Var.getNotificationCenter().k(256, Long.valueOf(j));
                return;
            case 14:
                gj7Var.j3(0, j, true);
                return;
            case 15:
                nm.h3(new fh7(gj7Var, j, (byte) 23));
                return;
            case 16:
                gj7Var.getNotificationCenter().k(yv7.g5, Long.valueOf(j), 0L);
                return;
            case 17:
                nm.h3(new fh7(gj7Var, j, b2));
                return;
            case 18:
                gj7Var.j3(0, j, true);
                return;
            case 19:
                gj7Var.j3(0, j, true);
                return;
            case 20:
                gj7Var.j3(0, j, true);
                return;
            case 21:
                gj7Var.j3(0, j, true);
                return;
            case 22:
                gj7Var.j3(0, j, true);
                return;
            default:
                gj7Var.getNotificationsController().N(j);
                return;
        }
    }
}
