// default package

import android.util.Base64;

/* compiled from: r8-map-id-b7ab7978c5247e0ba4008a25dbc657d01230195c7ee0560c9ee47190a62151a4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e4d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h4d b;

    public /* synthetic */ e4d(h4d h4dVar, byte b) {
        this.a = b;
        this.b = h4dVar;
    }

    private final void a() {
        h4d h4dVar = this.b;
        h4dVar.g();
        synchronized (h4dVar.a) {
            if (h4dVar.u) {
                return;
            }
            gl.e3(new e4d(h4dVar, (byte) 2), 1000L);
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
                h4d h4dVar = this.b;
                fy5 fy5Var = h4dVar.p;
                if (fy5Var != null) {
                    try {
                        if (!t4d.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        fy5Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                h4dVar.g();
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
                h4d h4dVar2 = this.b;
                while (true) {
                    synchronized (h4dVar2.a) {
                        fy5 fy5Var2 = h4dVar2.p;
                        if (!h4dVar2.u && fy5Var2 != null && h4dVar2.r && !h4dVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) h4dVar2.n.removeFirst();
                            h4dVar2.w -= bArr.length;
                            try {
                                if (!h4dVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!t4d.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    fy5Var2.a.postMessage(str);
                                } else {
                                    if (!t4d.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    fy5Var2.a.postMessageWithPayload(new az0(new k3d(bArr)));
                                }
                            } catch (Exception e) {
                                ae4.g(e, true);
                                h4dVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
