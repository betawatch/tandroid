// default package

import android.util.Log;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-8d11167e69aa61ddc2aa942ea5ef67f850e8588cb98870b87415fa297053d644 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e6f implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ e6f(Object obj, byte b) {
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
        c6f c6fVar;
        k7d k7dVar;
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                f6f f6fVar = (f6f) obj;
                int i = f6fVar.a;
                long j = f6fVar.c;
                for (c6f c6fVar2 : g6f.a.values()) {
                    if (c6fVar2.b == i && !c6fVar2.k && c6fVar2.z != 0) {
                        if (j != 0) {
                            c6fVar = (c6fVar2.o && c6fVar2.n == j) ? c6fVar2 : null;
                        } else if (c6fVar2.l == f6fVar.b && c6fVar2.d > 0) {
                        }
                        if (c6fVar != null) {
                            g6f.E();
                            return;
                        }
                        int i2 = c6fVar.b;
                        if (j != 0) {
                            ewc ewcVar = new ewc();
                            ewcVar.bot = wp7.w1(i2).s1(j);
                            ewcVar.hash = f6fVar.d;
                            k7dVar = ewcVar;
                        } else {
                            k7d k7dVar2 = new k7d();
                            k7dVar2.peer = wp7.w1(i2).n1(c6fVar.c);
                            k7dVar2.msg_id = c6fVar.d;
                            k7dVar2.hash = f6fVar.d;
                            k7dVar = k7dVar2;
                        }
                        f6fVar.f = ConnectionsManager.getInstance(i).sendRequest(k7dVar, new sia(f6fVar, (byte) 28));
                        return;
                    }
                }
                if (c6fVar != null) {
                }
                break;
            case 1:
                j6f j6fVar = (j6f) obj;
                synchronized (j6fVar.H.a) {
                    if (!j6fVar.n && j6fVar.e <= 0) {
                        if (j6fVar.H.s() <= 1) {
                            x xVar = j6fVar.H;
                            if (xVar.k) {
                                break;
                            }
                        }
                        j6fVar.H.p(j6fVar);
                        j6fVar.H.w();
                        return;
                    }
                    return;
                }
            case 2:
                x8f x8fVar = (x8f) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + x8fVar.a.getAction() + " finishing.");
                x8fVar.b.trySetResult(null);
                return;
            default:
                jqa jqaVar = (jqa) obj;
                ((x8a) jqaVar.e).i(new eye(jqaVar, (byte) 10));
                return;
        }
    }
}
