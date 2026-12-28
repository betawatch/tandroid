// default package

import android.util.Log;
import org.telegram.tgnet.ConnectionsManager;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-8a87bc017eeed04af95ad51efb3f0d66cc2f812b0060092cdc6c3379da2ffb56 */
/* loaded from: classes3.dex */
public final /* synthetic */ class uvf implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ uvf(Object obj, byte b) {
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
        cyf cyfVar;
        s0e s0eVar;
        byte b = this.a;
        byte b2 = 1;
        Object obj = this.b;
        switch (b) {
            case 0:
                ((wvf) obj).d(false, true);
                return;
            case 1:
                cwf cwfVar = (cwf) obj;
                nm.i3(new bwf(cwfVar.a, cwfVar.b, b2), 500L);
                return;
            case 2:
                fyf.s((cyf) obj);
                return;
            case 3:
                eyf eyfVar = (eyf) obj;
                int i = eyfVar.a;
                long j = eyfVar.c;
                for (cyf cyfVar2 : fyf.a.values()) {
                    if (cyfVar2.b == i && !cyfVar2.k && cyfVar2.z != 0) {
                        if (j != 0) {
                            cyfVar = (cyfVar2.o && cyfVar2.n == j) ? cyfVar2 : null;
                        } else if (cyfVar2.l == eyfVar.b && cyfVar2.d > 0) {
                        }
                        if (cyfVar != null) {
                            fyf.E();
                            return;
                        }
                        int i2 = cyfVar.b;
                        if (j != 0) {
                            ppd ppdVar = new ppd();
                            ppdVar.bot = gj7.w1(i2).s1(j);
                            ppdVar.hash = eyfVar.d;
                            s0eVar = ppdVar;
                        } else {
                            s0e s0eVar2 = new s0e();
                            s0eVar2.peer = gj7.w1(i2).n1(cyfVar.c);
                            s0eVar2.msg_id = cyfVar.d;
                            s0eVar2.hash = eyfVar.d;
                            s0eVar = s0eVar2;
                        }
                        eyfVar.f = ConnectionsManager.getInstance(i).sendRequest(s0eVar, new kpa(eyfVar, (byte) 27));
                        return;
                    }
                }
                if (cyfVar != null) {
                }
                break;
            case 4:
                iyf iyfVar = (iyf) obj;
                synchronized (iyfVar.H.a) {
                    if (!iyfVar.n && iyfVar.e <= 0) {
                        if (iyfVar.H.s() <= 1) {
                            x xVar = iyfVar.H;
                            if (xVar.k) {
                                break;
                            }
                        }
                        iyfVar.H.p(iyfVar);
                        iyfVar.H.w();
                        return;
                    }
                    return;
                }
            case 5:
                w0g w0gVar = (w0g) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + w0gVar.a.getAction() + " finishing.");
                w0gVar.b.trySetResult(null);
                return;
            default:
                ewf ewfVar = (ewf) obj;
                ((h0a) ewfVar.e).i(new fqf(ewfVar, (byte) 10));
                return;
        }
    }
}
