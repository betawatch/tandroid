// default package

import android.util.Base64;

/* compiled from: r8-map-id-7bfe5b19638e8f1970d503d8f2e7d2c0354244465e818af8d3e4f652bc60daf6 */
/* loaded from: classes3.dex */
public final /* synthetic */ class d5d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ g5d b;

    public /* synthetic */ d5d(g5d g5dVar, byte b) {
        this.a = b;
        this.b = g5dVar;
    }

    private final void a() {
        g5d g5dVar = this.b;
        g5dVar.g();
        synchronized (g5dVar.a) {
            if (g5dVar.u) {
                return;
            }
            ol.e3(new d5d(g5dVar, (byte) 2), 1000L);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0087, code lost:
    
        return;
     */
    @Override // java.lang.Runnable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void run() {
        switch (this.a) {
            case 0:
                g5d g5dVar = this.b;
                yy5 yy5Var = g5dVar.p;
                if (yy5Var != null) {
                    try {
                        if (!s5d.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        yy5Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                g5dVar.g();
                return;
            case 1:
                this.b.c();
                return;
            case 2:
                this.b.e();
                return;
            case 3:
                a();
                return;
            default:
                g5d g5dVar2 = this.b;
                while (true) {
                    synchronized (g5dVar2.a) {
                        yy5 yy5Var2 = g5dVar2.p;
                        if (!g5dVar2.u && yy5Var2 != null && g5dVar2.r && !g5dVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) g5dVar2.n.removeFirst();
                            g5dVar2.w -= bArr.length;
                            try {
                                if (!g5dVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!s5d.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    yy5Var2.a.postMessage(str);
                                } else {
                                    if (!s5d.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    yy5Var2.a.postMessageWithPayload(new mz0(new j4d(bArr)));
                                }
                            } catch (Exception e) {
                                ue4.g(e, true);
                                g5dVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
