// default package

import android.util.Base64;

/* compiled from: r8-map-id-a1fbd2bd6d1f506293aad2a8b3024b9d8b92e90e827b38a0958e3a1a37fff2c9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class e5d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ h5d b;

    public /* synthetic */ e5d(h5d h5dVar, byte b) {
        this.a = b;
        this.b = h5dVar;
    }

    private final void a() {
        h5d h5dVar = this.b;
        h5dVar.g();
        synchronized (h5dVar.a) {
            if (h5dVar.u) {
                return;
            }
            ol.e3(new e5d(h5dVar, (byte) 2), 1000L);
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
                h5d h5dVar = this.b;
                zy5 zy5Var = h5dVar.p;
                if (zy5Var != null) {
                    try {
                        if (!t5d.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        zy5Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                h5dVar.g();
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
                h5d h5dVar2 = this.b;
                while (true) {
                    synchronized (h5dVar2.a) {
                        zy5 zy5Var2 = h5dVar2.p;
                        if (!h5dVar2.u && zy5Var2 != null && h5dVar2.r && !h5dVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) h5dVar2.n.removeFirst();
                            h5dVar2.w -= bArr.length;
                            try {
                                if (!h5dVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!t5d.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    zy5Var2.a.postMessage(str);
                                } else {
                                    if (!t5d.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    zy5Var2.a.postMessageWithPayload(new mz0(new k4d(bArr)));
                                }
                            } catch (Exception e) {
                                ve4.g(e, true);
                                h5dVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
