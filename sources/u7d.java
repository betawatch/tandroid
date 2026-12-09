// default package

import android.util.Base64;

/* compiled from: r8-map-id-2882c56c2681cca8c5a942a8cc515cbd2f69c83239845e3cb1eab634ed9e4eb9 */
/* loaded from: classes3.dex */
public final /* synthetic */ class u7d implements Runnable {
    public final /* synthetic */ byte a;
    public final /* synthetic */ x7d b;

    public /* synthetic */ u7d(x7d x7dVar, byte b) {
        this.a = b;
        this.b = x7dVar;
    }

    private final void a() {
        x7d x7dVar = this.b;
        x7dVar.g();
        synchronized (x7dVar.a) {
            if (x7dVar.u) {
                return;
            }
            bm.g3(new u7d(x7dVar, (byte) 2), 1000L);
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
                x7d x7dVar = this.b;
                t06 t06Var = x7dVar.p;
                if (t06Var != null) {
                    try {
                        if (!j8d.c.b()) {
                            throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                        }
                        t06Var.a.postMessage("{\"t\":\"close\"}");
                    } catch (Exception unused) {
                    }
                }
                x7dVar.g();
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
                x7d x7dVar2 = this.b;
                while (true) {
                    synchronized (x7dVar2.a) {
                        t06 t06Var2 = x7dVar2.p;
                        if (!x7dVar2.u && t06Var2 != null && x7dVar2.r && !x7dVar2.n.isEmpty()) {
                            byte[] bArr = (byte[]) x7dVar2.n.removeFirst();
                            x7dVar2.w -= bArr.length;
                            try {
                                if (!x7dVar2.q) {
                                    String str = "tproxy-base64:" + Base64.encodeToString(bArr, 2);
                                    if (!j8d.c.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    t06Var2.a.postMessage(str);
                                } else {
                                    if (!j8d.a.b()) {
                                        throw new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
                                    }
                                    t06Var2.a.postMessageWithPayload(new xz0(new a7d(bArr)));
                                }
                            } catch (Exception e) {
                                mf4.g(e, true);
                                x7dVar2.h();
                                return;
                            }
                        }
                    }
                }
                break;
        }
    }
}
