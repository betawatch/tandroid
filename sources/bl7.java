// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes.dex */
public final /* synthetic */ class bl7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kq7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ bl7(kq7 kq7Var, long j, byte b) {
        this.a = b;
        this.b = kq7Var;
        this.c = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cd, code lost:
    
        if (r6 == null) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [ii0, kq7] */
    /* JADX WARN: Type inference failed for: r6v10 */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v5, types: [org.telegram.SQLite.SQLiteCursor] */
    /* JADX WARN: Type inference failed for: r6v8 */
    /* JADX WARN: Type inference failed for: r6v9 */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        Throwable th;
        SQLiteCursor sQLiteCursor;
        byte b = this.a;
        long j = this.c;
        ?? r6 = this.b;
        switch (b) {
            case 0:
                e38.f(r6.currentAccount).k(e38.N5, Long.valueOf(j));
                return;
            case 1:
                e38.f(r6.currentAccount).k(e38.N5, Long.valueOf(j));
                return;
            case 2:
                e38.f(r6.currentAccount).k(e38.N5, Long.valueOf(j));
                return;
            case 3:
                e38.f(r6.currentAccount).k(e38.N5, Long.valueOf(j));
                return;
            case 4:
                e38.f(r6.currentAccount).k(e38.N5, Long.valueOf(j));
                return;
            case 5:
                e38.f(r6.currentAccount).k(e38.N5, Long.valueOf(j));
                return;
            case 6:
                r6.j3(0, j, true);
                return;
            case 7:
                long j2 = -j;
                r6.U0.delete(j2);
                r6.v0.delete(j2);
                r6.w0.e(j2);
                r6.x0.delete(j2);
                r6.y0.e(j2);
                return;
            case 8:
                r6.getNotificationCenter().k(82, Long.valueOf(j));
                return;
            case 9:
                long j3 = this.c;
                kq7 kq7Var = this.b;
                SQLiteCursor sQLiteCursor2 = null;
                r1 = null;
                r1 = null;
                r1 = null;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = null;
                try {
                    try {
                        sQLiteCursor = kq7Var.getMessagesStorage().b.queryFinalized("SELECT data FROM saved_reaction_tags WHERE topic_id = ?", Long.valueOf(j3));
                        try {
                            boolean next = sQLiteCursor.next();
                            r6 = sQLiteCursor;
                            if (next) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                r6 = sQLiteCursor;
                                if (byteBufferValue != null) {
                                    messages_savedreactiontags = TLRPC.messages_SavedReactionTags.TLdeserialize(byteBufferValue, byteBufferValue.readInt32(true), true);
                                    r6 = sQLiteCursor;
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                            mk4.g(e, true);
                            r6 = sQLiteCursor;
                            break;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        sQLiteCursor2 = r6;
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
                r6.dispose();
                an.h3(new zo6((Object) kq7Var, (Object) messages_savedreactiontags, j3, (byte) 5));
                return;
            case 10:
                r6.n.remove(Long.valueOf(j));
                return;
            case 11:
                r6.getNotificationCenter().k(28, Long.valueOf(j));
                return;
            case 12:
                r6.getNotificationCenter().k(256, Long.valueOf(j));
                return;
            case 13:
                r6.j3(0, j, true);
                return;
            case 14:
                r6.j3(0, j, true);
                return;
            case 15:
                an.h3(new bl7(r6, j, (byte) 5));
                return;
            case 16:
                r6.getNotificationCenter().k(e38.g5, Long.valueOf(j), 0L);
                return;
            case 17:
                r6.j3(0, j, true);
                return;
            case 18:
                an.h3(new bl7(r6, j, (byte) 23));
                return;
            case 19:
                r6.j3(0, j, true);
                return;
            case 20:
                r6.j3(0, j, true);
                return;
            case 21:
                r6.j3(0, j, true);
                return;
            case 22:
                r6.j3(0, j, true);
                return;
            default:
                r6.getNotificationsController().N(j);
                return;
        }
    }
}
