// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;
import org.telegram.tgnet.TLRPC;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes.dex */
public final /* synthetic */ class hc7 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ kh7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ hc7(kh7 kh7Var, long j, byte b) {
        this.a = b;
        this.b = kh7Var;
        this.c = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cd, code lost:
    
        if (r6 == null) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [kh7, pg0] */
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
                rt7.f(r6.currentAccount).k(rt7.J5, Long.valueOf(j));
                return;
            case 1:
                rt7.f(r6.currentAccount).k(rt7.J5, Long.valueOf(j));
                return;
            case 2:
                rt7.f(r6.currentAccount).k(rt7.J5, Long.valueOf(j));
                return;
            case 3:
                rt7.f(r6.currentAccount).k(rt7.J5, Long.valueOf(j));
                return;
            case 4:
                rt7.f(r6.currentAccount).k(rt7.J5, Long.valueOf(j));
                return;
            case 5:
                rt7.f(r6.currentAccount).k(rt7.J5, Long.valueOf(j));
                return;
            case 6:
                r6.e3(0, j, true);
                return;
            case 7:
                long j2 = -j;
                r6.R0.delete(j2);
                r6.s0.delete(j2);
                r6.t0.e(j2);
                r6.u0.delete(j2);
                r6.v0.e(j2);
                return;
            case 8:
                r6.getNotificationCenter().k(82, Long.valueOf(j));
                return;
            case 9:
                long j3 = this.c;
                kh7 kh7Var = this.b;
                SQLiteCursor sQLiteCursor2 = null;
                r1 = null;
                r1 = null;
                r1 = null;
                TLRPC.messages_SavedReactionTags messages_savedreactiontags = null;
                try {
                    try {
                        sQLiteCursor = kh7Var.getMessagesStorage().b.queryFinalized("SELECT data FROM saved_reaction_tags WHERE topic_id = ?", Long.valueOf(j3));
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
                            ef4.g(e, true);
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
                pl.e3(new ku6((Object) kh7Var, (Object) messages_savedreactiontags, j3, (byte) 4));
                return;
            case 10:
                r6.n.remove(Long.valueOf(j));
                return;
            case 11:
                r6.getNotificationCenter().k(28, Long.valueOf(j));
                return;
            case 12:
                r6.getNotificationCenter().k(rt7.b4, Long.valueOf(j));
                return;
            case 13:
                r6.e3(0, j, true);
                return;
            case 14:
                r6.e3(0, j, true);
                return;
            case 15:
                pl.e3(new hc7(r6, j, (byte) 5));
                return;
            case 16:
                r6.getNotificationCenter().k(rt7.c5, Long.valueOf(j), 0L);
                return;
            case 17:
                r6.e3(0, j, true);
                return;
            case 18:
                pl.e3(new hc7(r6, j, (byte) 23));
                return;
            case 19:
                r6.e3(0, j, true);
                return;
            case 20:
                r6.e3(0, j, true);
                return;
            case 21:
                r6.e3(0, j, true);
                return;
            case 22:
                r6.e3(0, j, true);
                return;
            default:
                r6.getNotificationsController().N(j);
                return;
        }
    }
}
