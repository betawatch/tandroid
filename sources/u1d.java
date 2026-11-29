// default package

import android.util.Base64;

/* compiled from: r8-map-id-1a46b3521d5945a76d6bd68a79ea490c1b2e54e2d391f8a8f1987de479b3e479 */
/* loaded from: classes.dex */
public final /* synthetic */ class u1d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x1d b;

    public /* synthetic */ u1d(x1d x1dVar, byte b) {
        this.a = b;
        this.b = x1dVar;
    }

    private final void a() {
        x1d x1dVar = this.b;
        x1dVar.g();
        synchronized (x1dVar.a) {
            if (x1dVar.u) {
                return;
            }
            hm.d3(new u1d(x1dVar, (byte) 2), 1000L);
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
                x1d x1dVar = this.b;
                yw5 yw5Var = x1dVar.p;
                if (yw5Var != null) {
                    try {
                        if (!j2d.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        yw5Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                x1dVar.g();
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
                x1d x1dVar2 = this.b;
                while (true) {
                    synchronized (x1dVar2.a) {
                        yw5 yw5Var2 = x1dVar2.p;
                        if (!x1dVar2.u && yw5Var2 != null && x1dVar2.r && !x1dVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) x1dVar2.n.removeFirst();
                            x1dVar2.w -= bArr.length;
                            try {
                                if (!x1dVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!j2d.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    yw5Var2.a.postMessage(str);
                                } else {
                                    if (!j2d.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    yw5Var2.a.postMessageWithPayload(new oz0(new a1d(bArr)));
                                }
                            } catch (Exception e) {
                                fd4.g(e, true);
                                x1dVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
