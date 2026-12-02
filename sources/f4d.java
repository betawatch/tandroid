// default package

import android.util.Base64;

/* compiled from: r8-map-id-a161b403868ed48f4a165c6ecab334c922d57f4610ca63a79d4a4616207d1176 */
/* loaded from: classes3.dex */
public final /* synthetic */ class f4d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j4d b;

    public /* synthetic */ f4d(j4d j4dVar, byte b) {
        this.a = b;
        this.b = j4dVar;
    }

    private final void a() {
        j4d j4dVar = this.b;
        j4dVar.g();
        synchronized (j4dVar.a) {
            if (j4dVar.u) {
                return;
            }
            gl.e3(new f4d(j4dVar, (byte) 2), 1000L);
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
                j4d j4dVar = this.b;
                ey5 ey5Var = j4dVar.p;
                if (ey5Var != null) {
                    try {
                        if (!v4d.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        ey5Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                j4dVar.g();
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
                j4d j4dVar2 = this.b;
                while (true) {
                    synchronized (j4dVar2.a) {
                        ey5 ey5Var2 = j4dVar2.p;
                        if (!j4dVar2.u && ey5Var2 != null && j4dVar2.r && !j4dVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) j4dVar2.n.removeFirst();
                            j4dVar2.w -= bArr.length;
                            try {
                                if (!j4dVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!v4d.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    ey5Var2.a.postMessage(str);
                                } else {
                                    if (!v4d.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    ey5Var2.a.postMessageWithPayload(new az0(new l3d(bArr)));
                                }
                            } catch (Exception e) {
                                zd4.g(e, true);
                                j4dVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
