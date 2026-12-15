// default package

import android.util.Base64;

/* compiled from: r8-map-id-dac5369749e7fe4d18f86a5cd0fe580b1836d8be99eaf1221de6994bfdb9c7e3 */
/* loaded from: classes3.dex */
public final /* synthetic */ class r9d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ u9d b;

    public /* synthetic */ r9d(u9d u9dVar, byte b) {
        this.a = b;
        this.b = u9dVar;
    }

    private final void a() {
        u9d u9dVar = this.b;
        u9dVar.g();
        synchronized (u9dVar.a) {
            if (u9dVar.u) {
                return;
            }
            bm.g3(new r9d(u9dVar, (byte) 2), 1000L);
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
                u9d u9dVar = this.b;
                q16 q16Var = u9dVar.p;
                if (q16Var != null) {
                    try {
                        if (!gad.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        q16Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                u9dVar.g();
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
                u9d u9dVar2 = this.b;
                while (true) {
                    synchronized (u9dVar2.a) {
                        q16 q16Var2 = u9dVar2.p;
                        if (!u9dVar2.u && q16Var2 != null && u9dVar2.r && !u9dVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) u9dVar2.n.removeFirst();
                            u9dVar2.w -= bArr.length;
                            try {
                                if (!u9dVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!gad.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    q16Var2.a.postMessage(str);
                                } else {
                                    if (!gad.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    q16Var2.a.postMessageWithPayload(new xz0(new x8d(bArr)));
                                }
                            } catch (Exception e) {
                                cg4.g(e, true);
                                u9dVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
