// default package

import android.util.Base64;

/* compiled from: r8-map-id-e84016baf83ee6cb55ff22501fdcc2c2e94f3fd00bd2ab1c2437e097524e6461 */
/* loaded from: classes3.dex */
public final /* synthetic */ class t6d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ w6d b;

    public /* synthetic */ t6d(w6d w6dVar, byte b) {
        this.a = b;
        this.b = w6dVar;
    }

    private final void a() {
        w6d w6dVar = this.b;
        w6dVar.g();
        synchronized (w6dVar.a) {
            if (w6dVar.u) {
                return;
            }
            pl.f3(new t6d(w6dVar, (byte) 2), 1000L);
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
                w6d w6dVar = this.b;
                kz5 kz5Var = w6dVar.p;
                if (kz5Var != null) {
                    try {
                        if (!i7d.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        kz5Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                w6dVar.g();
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
                w6d w6dVar2 = this.b;
                while (true) {
                    synchronized (w6dVar2.a) {
                        kz5 kz5Var2 = w6dVar2.p;
                        if (!w6dVar2.u && kz5Var2 != null && w6dVar2.r && !w6dVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) w6dVar2.n.removeFirst();
                            w6dVar2.w -= bArr.length;
                            try {
                                if (!w6dVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!i7d.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    kz5Var2.a.postMessage(str);
                                } else {
                                    if (!i7d.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    kz5Var2.a.postMessageWithPayload(new nz0(new z5d(bArr)));
                                }
                            } catch (Exception e) {
                                ef4.g(e, true);
                                w6dVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
