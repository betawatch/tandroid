// default package

import org.telegram.SQLite.SQLiteCursor;
import org.telegram.tgnet.NativeByteBuffer;

/* compiled from: r8-map-id-77ac2ea6ad6d1fadbddcf4a54042594262f6dbdf8070cb31f999344c8d64266c */
/* loaded from: classes2.dex */
public final /* synthetic */ class u77 implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ rd7 b;
    public final /* synthetic */ long c;

    public /* synthetic */ u77(rd7 rd7Var, long j, byte b) {
        this.a = b;
        this.b = rd7Var;
        this.c = j;
    }

    /* JADX WARN: Code restructure failed: missing block: B:49:0x00cd, code lost:
    
        if (r6 == null) goto L40;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:56:? A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r6v0, types: [ih0, rd7] */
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
                jq7.f(r6.currentAccount).k(jq7.N5, Long.valueOf(j));
                return;
            case 1:
                jq7.f(r6.currentAccount).k(jq7.N5, Long.valueOf(j));
                return;
            case 2:
                jq7.f(r6.currentAccount).k(jq7.N5, Long.valueOf(j));
                return;
            case 3:
                jq7.f(r6.currentAccount).k(jq7.N5, Long.valueOf(j));
                return;
            case 4:
                jq7.f(r6.currentAccount).k(jq7.N5, Long.valueOf(j));
                return;
            case 5:
                jq7.f(r6.currentAccount).k(jq7.N5, Long.valueOf(j));
                return;
            case 6:
                r6.h3(0, j, true);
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
                rd7 rd7Var = this.b;
                SQLiteCursor sQLiteCursor2 = null;
                r1 = null;
                r1 = null;
                r1 = null;
                wod wodVar = null;
                try {
                    try {
                        sQLiteCursor = rd7Var.getMessagesStorage().b.queryFinalized("SELECT data FROM saved_reaction_tags WHERE topic_id = ?", Long.valueOf(j3));
                        try {
                            boolean next = sQLiteCursor.next();
                            r6 = sQLiteCursor;
                            if (next) {
                                NativeByteBuffer byteBufferValue = sQLiteCursor.byteBufferValue(0);
                                r6 = sQLiteCursor;
                                if (byteBufferValue != null) {
                                    wodVar = wod.a(byteBufferValue, byteBufferValue.readInt32(true), true);
                                    r6 = sQLiteCursor;
                                }
                            }
                        } catch (Exception e) {
                            e = e;
                            xc4.g(e, true);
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
                pm.h3(new vd6((Object) rd7Var, (Object) wodVar, j3, (byte) 5));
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
                r6.h3(0, j, true);
                return;
            case 14:
                r6.h3(0, j, true);
                return;
            case 15:
                pm.h3(new u77(r6, j, (byte) 23));
                return;
            case 16:
                r6.h3(0, j, true);
                return;
            case 17:
                r6.getNotificationCenter().k(jq7.g5, Long.valueOf(j), 0L);
                return;
            case 18:
                pm.h3(new u77(r6, j, (byte) 4));
                return;
            case 19:
                r6.h3(0, j, true);
                return;
            case 20:
                r6.h3(0, j, true);
                return;
            case 21:
                r6.h3(0, j, true);
                return;
            case 22:
                r6.h3(0, j, true);
                return;
            default:
                r6.getNotificationsController().S(j);
                return;
        }
    }
}
