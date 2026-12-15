// default package

import android.util.Base64;

/* compiled from: r8-map-id-d9ebcb8261b4a1256e075ff356d25e51d1a67e83051ea42107e7b41ea7c633d4 */
/* loaded from: classes3.dex */
public final /* synthetic */ class p9d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ s9d b;

    public /* synthetic */ p9d(s9d s9dVar, byte b) {
        this.a = b;
        this.b = s9dVar;
    }

    private final void a() {
        s9d s9dVar = this.b;
        s9dVar.g();
        synchronized (s9dVar.a) {
            if (s9dVar.u) {
                return;
            }
            bm.g3(new p9d(s9dVar, (byte) 2), 1000L);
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
                s9d s9dVar = this.b;
                p16 p16Var = s9dVar.p;
                if (p16Var != null) {
                    try {
                        if (!ead.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        p16Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                s9dVar.g();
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
                s9d s9dVar2 = this.b;
                while (true) {
                    synchronized (s9dVar2.a) {
                        p16 p16Var2 = s9dVar2.p;
                        if (!s9dVar2.u && p16Var2 != null && s9dVar2.r && !s9dVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) s9dVar2.n.removeFirst();
                            s9dVar2.w -= bArr.length;
                            try {
                                if (!s9dVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!ead.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    p16Var2.a.postMessage(str);
                                } else {
                                    if (!ead.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    p16Var2.a.postMessageWithPayload(new xz0(new v8d(bArr)));
                                }
                            } catch (Exception e) {
                                bg4.g(e, true);
                                s9dVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
