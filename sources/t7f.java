// default package

import android.util.Log;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-f069c76efe6fa88067db90a5f5388ce5cb8efcf425d7f39e938c5ff8331bfc70 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t7f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ t7f(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (r1.l != false) goto L23;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:53:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00bf  */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        r7f r7fVar;
        u8d u8dVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                u7f u7fVar = (u7f) obj;
                int i = u7fVar.a;
                long j = u7fVar.c;
                for (r7f r7fVar2 : v7f.a.values()) {
                    if (r7fVar2.b == i && !r7fVar2.k && r7fVar2.z != 0) {
                        if (j != 0) {
                            r7fVar = (r7fVar2.o && r7fVar2.n == j) ? r7fVar2 : null;
                        } else if (r7fVar2.l == u7fVar.b && r7fVar2.d > 0) {
                        }
                        if (r7fVar != null) {
                            v7f.E();
                            return;
                        }
                        int i2 = r7fVar.b;
                        if (j != 0) {
                            mxc mxcVar = new mxc();
                            mxcVar.bot = kq7.w1(i2).s1(j);
                            mxcVar.hash = u7fVar.d;
                            u8dVar = mxcVar;
                        } else {
                            u8d u8dVar2 = new u8d();
                            u8dVar2.peer = kq7.w1(i2).n1(r7fVar.c);
                            u8dVar2.msg_id = r7fVar.d;
                            u8dVar2.hash = u7fVar.d;
                            u8dVar = u8dVar2;
                        }
                        u7fVar.f = ConnectionsManager.getInstance(i).sendRequest(u8dVar, new sja(u7fVar, (byte) 28));
                        return;
                    }
                }
                if (r7fVar != null) {
                }
                break;
            case 1:
                y7f y7fVar = (y7f) obj;
                synchronized (y7fVar.H.a) {
                    if (!y7fVar.n && y7fVar.e <= 0) {
                        if (y7fVar.H.s() <= 1) {
                            x xVar = y7fVar.H;
                            if (xVar.k) {
                                break;
                            }
                        }
                        y7fVar.H.p(y7fVar);
                        y7fVar.H.w();
                        return;
                    }
                    return;
                }
            case 2:
                maf mafVar = (maf) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + mafVar.a.getAction() + " finishing.");
                mafVar.b.trySetResult(null);
                return;
            default:
                ira iraVar = (ira) obj;
                ((w9a) iraVar.e).i(new xxe(iraVar, (byte) 12));
                return;
        }
    }
}
