// default package

import android.util.Base64;

/* compiled from: r8-map-id-0fa3f9ba74c9093ab231540653aba3c6426b165421133f82afcc28c1ac56dfa3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class akd implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ dkd b;

    public /* synthetic */ akd(dkd dkdVar, byte b) {
        this.a = b;
        this.b = dkdVar;
    }

    private final void a() {
        dkd dkdVar = this.b;
        dkdVar.g();
        synchronized (dkdVar.a) {
            if (dkdVar.u) {
                return;
            }
            cm.g3(new akd(dkdVar, (byte) 2), 1000L);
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
                dkd dkdVar = this.b;
                x66 x66Var = dkdVar.p;
                if (x66Var != null) {
                    try {
                        if (!pkd.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        x66Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                dkdVar.g();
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
                dkd dkdVar2 = this.b;
                while (true) {
                    synchronized (dkdVar2.a) {
                        x66 x66Var2 = dkdVar2.p;
                        if (!dkdVar2.u && x66Var2 != null && dkdVar2.r && !dkdVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) dkdVar2.n.removeFirst();
                            dkdVar2.w -= bArr.length;
                            try {
                                if (!dkdVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!pkd.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    x66Var2.a.postMessage(str);
                                } else {
                                    if (!pkd.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    x66Var2.a.postMessageWithPayload(new l01(new gjd(bArr)));
                                }
                            } catch (Exception e) {
                                pj4.g(e, true);
                                dkdVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
