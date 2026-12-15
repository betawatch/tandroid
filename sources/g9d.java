// default package

import android.util.Base64;

/* compiled from: r8-map-id-de204de8e514c108ee2f6e7338b6926b5db625e9c88f7f03de09098394833d13 */
/* loaded from: classes3.dex */
public final /* synthetic */ class g9d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ j9d b;

    public /* synthetic */ g9d(j9d j9dVar, byte b) {
        this.a = b;
        this.b = j9dVar;
    }

    private final void a() {
        j9d j9dVar = this.b;
        j9dVar.g();
        synchronized (j9dVar.a) {
            if (j9dVar.u) {
                return;
            }
            bm.g3(new g9d(j9dVar, (byte) 2), 1000L);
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
                j9d j9dVar = this.b;
                n16 n16Var = j9dVar.p;
                if (n16Var != null) {
                    try {
                        if (!v9d.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        n16Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                j9dVar.g();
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
                j9d j9dVar2 = this.b;
                while (true) {
                    synchronized (j9dVar2.a) {
                        n16 n16Var2 = j9dVar2.p;
                        if (!j9dVar2.u && n16Var2 != null && j9dVar2.r && !j9dVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) j9dVar2.n.removeFirst();
                            j9dVar2.w -= bArr.length;
                            try {
                                if (!j9dVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!v9d.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    n16Var2.a.postMessage(str);
                                } else {
                                    if (!v9d.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    n16Var2.a.postMessageWithPayload(new xz0(new m8d(bArr)));
                                }
                            } catch (Exception e) {
                                zf4.g(e, true);
                                j9dVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
