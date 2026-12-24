// default package

import android.util.Log;
import org.telegram.utils.twidget.x;

/* compiled from: r8-map-id-4cb0c18fe6334732d7a28c07233e4b13a3273b5fccfe02c50d361e0664a6c507 */
/* loaded from: classes.dex */
public final /* synthetic */ class rod implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ Object b;

    public /* synthetic */ rod(Object obj, byte b) {
        this.a = b;
        this.b = obj;
    }

    /* JADX WARN: Code restructure failed: missing block: B:20:0x005f, code lost:
    
        if (r1.l != false) goto L23;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        byte b = this.a;
        Object obj = this.b;
        switch (b) {
            case 0:
                sod sodVar = (sod) obj;
                synchronized (sodVar.H.a) {
                    if (!sodVar.n && sodVar.e <= 0) {
                        if (sodVar.H.s() <= 1) {
                            x xVar = sodVar.H;
                            if (xVar.k) {
                                break;
                            }
                        }
                        sodVar.H.p(sodVar);
                        sodVar.H.w();
                        return;
                    }
                    return;
                }
            case 1:
                hrd hrdVar = (hrd) obj;
                Log.w("FirebaseMessaging", "Service took too long to process intent: " + hrdVar.a.getAction() + " finishing.");
                hrdVar.b.trySetResult(null);
                return;
            default:
                omd omdVar = (omd) obj;
                ((daa) omdVar.e).i(new red(omdVar, (byte) 11));
                return;
        }
    }
}
